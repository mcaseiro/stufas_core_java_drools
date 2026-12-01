// SPDX-License-Identifier: Apache-2.0
// Offline mock-profile consumer; not a gateway or a device driver.
import java.util.List;
import java.util.ArrayList;

public final class BoundedDecoder {
    public static final int MAX_BYTES = 220;
    public static final long GET = 0xFFFF0021L, SET = 0xFFFF0801L;
    public record Operation(int slot, boolean on, long durationMs) {}
    public record Result(int error, long command, List<Operation> operations) {
        public Result { operations = List.copyOf(operations); }
        public String row() {
            StringBuilder s = new StringBuilder(error+" "+command+" "+operations.size());
            for (Operation op : operations) s.append(' ').append(op.slot()).append(',').append(op.on()?1:0).append(',').append(op.durationMs());
            return s.toString();
        }
    }
    static Result failure(int code) { return new Result(code,0,List.of()); }
    private static final class Rejected extends Exception {
        private static final long serialVersionUID = 1L;
        final int code;
        Rejected(int code) { super(null,null,false,false); this.code=code; }
    }
    private static void need(boolean condition,int error) throws Rejected { if (!condition) throw new Rejected(error); }
    private static final class Cursor {
        final byte[] bytes; final int length; int pos;
        Cursor(byte[] bytes,int length) { this.bytes=bytes; this.length=length; }
        int take() throws Rejected { need(pos<length,2); return bytes[pos++]&255; }
        long word(int n) throws Rejected { long value=0; while(n-->0) value=(value<<8)|take(); return value; }
        long id() throws Rejected { need(take()==0xCE,2); return word(4); }
        int map() throws Rejected { int b=take(); need((b&0xF0)==0x80,2); return b&15; }
        boolean bool() throws Rejected { int b=take(); need(b==0xC2||b==0xC3,2); return b==0xC3; }
        long unsigned() throws Rejected {
            int b=take(); if (b<=127) return b;
            return switch(b) { case 0xCC -> word(1); case 0xCD -> word(2); case 0xCE -> word(4); default -> throw new Rejected(2); };
        }
    }
    public static Result decode(byte[] bytes) { return decode(bytes,bytes==null?0:bytes.length); }
    static Result decode(byte[] bytes,int length) {
        if(bytes==null||length<1||length>MAX_BYTES||length>bytes.length) return failure(1);
        Cursor c=new Cursor(bytes,length);
        try {
            int count=c.map(); need(count>=2&&c.id()==0xFFFF0001L,2);
            long command=c.id(); need(command==GET||command==SET,3);
            List<Operation> ops=new ArrayList<>(3);
            if(command==GET) need(count==2,2);
            else {
                need(count>=3&&count<=5,2); int seen=0;
                for(int i=2;i<count;i++) {
                    long target=c.id(); need(target>=0xFFFF2001L&&target<=0xFFFF2003L,4);
                    int slot=(int)(target-0xFFFF2001L); int bit=1<<slot;
                    need((seen&bit)==0,5); seen|=bit;
                    need(c.map()==2,2); int fields=0; boolean on=false; long duration=0;
                    for(int j=0;j<2;j++) {
                        long key=c.id();
                        if(key==0xFFFFF001L) { need((fields&1)==0,5); on=c.bool(); fields|=1; }
                        else if(key==0xFFFFF002L) { need((fields&2)==0,5); duration=c.unsigned(); fields|=2; }
                        else throw new Rejected(2);
                    }
                    need(fields==3,2); need(duration<=600000&&(!on||duration!=0),6);
                    ops.add(new Operation(slot,on,duration));
                }
            }
            need(c.id()==0xFFFF0013L&&c.take()==0xC3&&c.pos==length,2);
            return new Result(0,command,ops);
        } catch(Rejected e) { return failure(e.code); }
    }
}
