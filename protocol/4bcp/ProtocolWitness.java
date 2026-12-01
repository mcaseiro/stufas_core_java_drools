// SPDX-License-Identifier: Apache-2.0
// Standalone offline Java witness, no Maven/Drools dependencies or network.
import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Locale;
public final class ProtocolWitness {
    static long id(String s) {
        if (!s.matches("0xFFFF[0-9A-F]{4}")) throw new IllegalArgumentException(s);
        long n=Long.parseLong(s.substring(2),16);
        if (n<0 || n>0xffffffffL || !String.format(Locale.ROOT,"0x%08X",n).equals(s)) throw new IllegalArgumentException(s);
        return n;
    }
    static void word(ByteArrayOutputStream b,long n,int width) {
        for(int i=width-1;i>=0;i--) b.write((int)(n >>> (8*i)) & 255);
    }
    static void identifier(ByteArrayOutputStream b,long n){b.write(0xce);word(b,n,4);}
    static void state(ByteArrayOutputStream b,boolean on){identifier(b,0xfffff001L);b.write(on?0xc3:0xc2);}
    static void duration(ByteArrayOutputStream b,long n,int width){identifier(b,0xfffff002L);if(width!=0)b.write(width==1?0xcc:width==2?0xcd:0xce);word(b,n,width==0?1:width);}
    static String packet(String cmd,String ops){
        String[] list=ops.isEmpty()?new String[0]:ops.split(";");
        ByteArrayOutputStream b=new ByteArrayOutputStream();b.write(0x82+list.length);identifier(b,0xffff0001L);identifier(b,id(cmd));
        for(String op:list){String[] a=op.split(",");identifier(b,id(a[0]));b.write(0x82);boolean on=a[1].equals("1");long n=Long.parseLong(a[2]);int w=Integer.parseInt(a[3]);if(a[4].equals("1")){duration(b,n,w);state(b,on);}else{state(b,on);duration(b,n,w);}}
        identifier(b,0xffff0013L);b.write(0xc3);
        StringBuilder h=new StringBuilder();for(byte x:b.toByteArray())h.append(String.format(Locale.ROOT,"%02X",x&255));return h.toString();
    }
    public static void main(String[] args)throws Exception{
        int ids=0,packets=0;
        for(String line:Files.readAllLines(Paths.get(args[0]))){String[] a=line.split("\t",-1);if(a[0].equals("ID")){id(a[1]);ids++;}else if(a[0].equals("PACKET")){if(!packet(a[1],a[2]).equals(a[3]))throw new AssertionError(line);packets++;}else throw new AssertionError(line);}
        if(ids!=28||packets!=9)throw new AssertionError("counts");System.out.println("PASS Java long ID round-trip: 28; positive binary encoding: 9");
    }
}
