package okio;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes3.dex */
public interface g extends n0, WritableByteChannel {
    g L(String str);

    g Q0(long j2);

    long T(p0 p0Var);

    g U0(int i2, int i3, String str);

    g a0(int i2, byte[] bArr, int i3);

    f c();

    g e0(long j2);

    @Override // okio.n0, java.io.Flushable
    void flush();

    g h1(ByteString byteString);

    g m(int i2);

    g n(long j2);

    g w0(int i2);

    g write(byte[] bArr);

    g writeByte(int i2);

    g writeInt(int i2);

    g writeShort(int i2);

    g x();
}
