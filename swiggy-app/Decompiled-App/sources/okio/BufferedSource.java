package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public interface BufferedSource extends p0, ReadableByteChannel {
    String L0(Charset charset);

    boolean O(long j2, ByteString byteString);

    ByteString S0();

    String Z();

    int Z0();

    f c();

    long c0();

    long c1(long j2, ByteString byteString);

    void f(long j2);

    boolean g();

    String i0(long j2);

    f l();

    ByteString m0(long j2);

    long p1(g gVar);

    k0 peek();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j2);

    void skip(long j2);

    void t(f fVar, long j2);

    long t1();

    byte[] v0();

    InputStream v1();

    long w(byte b, long j2, long j3);

    int w1(c0 c0Var);

    String z(long j2);

    long z0();
}
