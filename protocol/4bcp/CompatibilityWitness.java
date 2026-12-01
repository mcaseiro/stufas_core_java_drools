// SPDX-License-Identifier: Apache-2.0
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HexFormat;

public final class CompatibilityWitness {
    public static void main(String[] args) throws Exception {
        if(args.length!=1) throw new IllegalArgumentException("decode or frame");
        var reader=new BufferedReader(new InputStreamReader(System.in));
        if(args[0].equals("decode")) {
            if(BoundedDecoder.decode(null).error()!=1) throw new AssertionError("null");
            for(String line;(line=reader.readLine())!=null;) System.out.println(BoundedDecoder.decode(HexFormat.of().parseHex(line)).row());
        } else if(args[0].equals("frame")) {
            MockFrameReader frame=new MockFrameReader(); int step=0;
            for(String line;(line=reader.readLine())!=null;) {
                String[] p=line.split(" ",-1);
                if(p[0].equals("reset")) { frame=new MockFrameReader(); step=0; System.out.println("RESET"); continue; }
                final int index=step++; long now=Long.parseLong(p[1]);
                java.util.function.Consumer<BoundedDecoder.Result> out=r->System.out.println(index+"\t"+r.row());
                switch(p[0]) {
                    case "feed" -> { for(byte b:HexFormat.of().parseHex(p[2])) frame.feed(b&255,now,out); }
                    case "tick" -> frame.tick(now,out);
                    case "abort" -> frame.abort(now,out);
                    default -> throw new IllegalArgumentException(line);
                }
            }
        } else throw new IllegalArgumentException(args[0]);
    }
}
