// SPDX-License-Identifier: Apache-2.0
// Offline request framing model. Caller supplies monotonic modulo-2^32 timestamps.
import java.util.function.Consumer;

public final class MockFrameReader {
    private final byte[] payload=new byte[BoundedDecoder.MAX_BYTES];
    private int phase, length, used;
    private long last;
    private void reset() { phase=length=used=0; }
    private static void time(long now) { if(now<0||now>0xFFFFFFFFL) throw new IllegalArgumentException("uint32 time required"); }
    public void tick(long now,Consumer<BoundedDecoder.Result> out) {
        time(now);
        if(phase!=0&&((now-last)&0xFFFFFFFFL)>=500) {
            boolean discard=phase==5; reset();
            if(!discard) out.accept(BoundedDecoder.failure(7));
        }
    }
    public void abort(long now,Consumer<BoundedDecoder.Result> out) {
        time(now); reset(); phase=5; last=now; out.accept(BoundedDecoder.failure(2));
    }
    public void feed(int b,long now,Consumer<BoundedDecoder.Result> out) {
        if(b<0||b>255) throw new IllegalArgumentException("byte required");
        tick(now,out); last=now;
        switch(phase) {
            case 0 -> { if(b==0x53) phase=1; }
            case 1 -> phase=b==0x34?2:b==0x53?1:0;
            case 2 -> { length=b<<8; phase=3; }
            case 3 -> { length|=b; used=0; if(length==0||length>payload.length) { phase=5; out.accept(BoundedDecoder.failure(1)); } else phase=4; }
            case 4 -> { payload[used++]=(byte)b; if(used==length) { var result=BoundedDecoder.decode(payload,length); reset(); out.accept(result); } }
            case 5 -> { /* discard until idle */ }
            default -> throw new IllegalStateException();
        }
    }
}
