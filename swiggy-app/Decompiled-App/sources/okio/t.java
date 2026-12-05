package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f88899a;
    public final Deflater b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f88900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f88901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CRC32 f88902e;

    public t(g gVar) {
        gVar.getClass();
        i0 i0Var = new i0(gVar);
        this.f88899a = i0Var;
        Deflater deflater = new Deflater(-1, true);
        this.b = deflater;
        this.f88900c = new h(i0Var, deflater);
        this.f88902e = new CRC32();
        f fVar = i0Var.b;
        fVar.g0(8075);
        fVar.V(8);
        fVar.V(0);
        fVar.b0(0);
        fVar.V(0);
        fVar.V(0);
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.b;
        i0 i0Var = this.f88899a;
        if (this.f88901d) {
            return;
        }
        h hVar = this.f88900c;
        hVar.b.finish();
        hVar.a(false);
        i0Var.w0((int) this.f88902e.getValue());
        i0Var.w0((int) deflater.getBytesRead());
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            i0Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f88901d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.n0, java.io.Flushable
    public final void flush() throws IOException {
        this.f88900c.flush();
    }

    @Override // okio.n0
    public final s0 timeout() {
        return this.f88899a.f88839a.timeout();
    }

    @Override // okio.n0
    public final void write(f fVar, long j2) throws IOException {
        fVar.getClass();
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return;
        }
        if (j2 == 0) {
            return;
        }
        l0 l0Var = fVar.f88827a;
        l0Var.getClass();
        long j3 = j2;
        while (j3 > 0) {
            int iMin = (int) Math.min(j3, l0Var.f88891c - l0Var.b);
            this.f88902e.update(l0Var.f88890a, l0Var.b, iMin);
            j3 -= (long) iMin;
            l0Var = l0Var.f88894f;
            l0Var.getClass();
        }
        this.f88900c.write(fVar, j2);
    }
}
