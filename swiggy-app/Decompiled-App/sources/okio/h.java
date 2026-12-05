package okio;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f88834a;
    public final Deflater b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f88835c;

    public h(i0 i0Var, Deflater deflater) {
        this.f88834a = i0Var;
        this.b = deflater;
    }

    public final void a(boolean z) throws IOException {
        l0 l0VarS;
        int iDeflate;
        i0 i0Var = this.f88834a;
        f fVar = i0Var.b;
        while (true) {
            l0VarS = fVar.S(1);
            byte[] bArr = l0VarS.f88890a;
            int i2 = l0VarS.f88891c;
            Deflater deflater = this.b;
            if (z) {
                try {
                    iDeflate = deflater.deflate(bArr, i2, 8192 - i2, 2);
                } catch (IllegalStateException e2) {
                    throw new IOException("Deflater already closed", e2);
                } catch (NullPointerException e3) {
                    throw new IOException("Deflater already closed", e3);
                }
            } else {
                iDeflate = deflater.deflate(bArr, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                l0VarS.f88891c += iDeflate;
                fVar.b += (long) iDeflate;
                i0Var.x();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (l0VarS.b == l0VarS.f88891c) {
            fVar.f88827a = l0VarS.a();
            m0.a(l0VarS);
        }
    }

    @Override // okio.n0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.b;
        if (this.f88835c) {
            return;
        }
        deflater.finish();
        a(false);
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f88834a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f88835c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.n0, java.io.Flushable
    public final void flush() throws IOException {
        a(true);
        this.f88834a.flush();
    }

    @Override // okio.n0
    public final s0 timeout() {
        return this.f88834a.f88839a.timeout();
    }

    public final String toString() {
        return "DeflaterSink(" + this.f88834a + ')';
    }

    @Override // okio.n0
    public final void write(f fVar, long j2) throws IOException {
        fVar.getClass();
        com.facebook.appevents.j.n(fVar.b, 0L, j2);
        while (true) {
            Deflater deflater = this.b;
            if (j2 <= 0) {
                deflater.setInput(okio.internal.l.f88874a, 0, 0);
                return;
            }
            l0 l0Var = fVar.f88827a;
            l0Var.getClass();
            int iMin = (int) Math.min(j2, l0Var.f88891c - l0Var.b);
            deflater.setInput(l0Var.f88890a, l0Var.b, iMin);
            a(false);
            long j3 = iMin;
            fVar.b -= j3;
            int i2 = l0Var.b + iMin;
            l0Var.b = i2;
            if (i2 == l0Var.f88891c) {
                fVar.f88827a = l0Var.a();
                m0.a(l0Var);
            }
            j2 -= j3;
        }
    }
}
