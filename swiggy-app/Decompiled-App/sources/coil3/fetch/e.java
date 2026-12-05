package coil3.fetch;

import java.nio.ByteBuffer;
import okio.p0;
import okio.s0;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f13600a;
    public final int b;

    public e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.f13600a = byteBufferSlice;
        this.b = byteBufferSlice.capacity();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // okio.p0
    public final long read(okio.f fVar, long j2) {
        ByteBuffer byteBuffer = this.f13600a;
        int iPosition = byteBuffer.position();
        int i2 = this.b;
        if (iPosition == i2) {
            return -1L;
        }
        int iPosition2 = (int) (((long) byteBuffer.position()) + j2);
        if (iPosition2 <= i2) {
            i2 = iPosition2;
        }
        byteBuffer.limit(i2);
        return fVar.write(byteBuffer);
    }

    @Override // okio.p0
    public final s0 timeout() {
        return s0.NONE;
    }
}
