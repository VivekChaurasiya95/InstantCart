package okio;

import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f88911a;
    public final Inflater b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f88912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f88913d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(p0 p0Var, Inflater inflater) {
        this(new k0(p0Var), inflater);
        p0Var.getClass();
    }

    public final long a(f fVar, long j2) throws IOException {
        Inflater inflater = this.b;
        fVar.getClass();
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return 0L;
        }
        if (this.f88913d) {
            defpackage.e.f("closed");
            return 0L;
        }
        if (j2 != 0) {
            try {
                l0 l0VarS = fVar.S(1);
                int iMin = (int) Math.min(j2, 8192 - l0VarS.f88891c);
                boolean zNeedsInput = inflater.needsInput();
                k0 k0Var = this.f88911a;
                if (zNeedsInput && !k0Var.g()) {
                    l0 l0Var = k0Var.b.f88827a;
                    l0Var.getClass();
                    int i2 = l0Var.f88891c;
                    int i3 = l0Var.b;
                    int i4 = i2 - i3;
                    this.f88912c = i4;
                    inflater.setInput(l0Var.f88890a, i3, i4);
                }
                int iInflate = inflater.inflate(l0VarS.f88890a, l0VarS.f88891c, iMin);
                int i5 = this.f88912c;
                if (i5 != 0) {
                    int remaining = i5 - inflater.getRemaining();
                    this.f88912c -= remaining;
                    k0Var.skip(remaining);
                }
                if (iInflate > 0) {
                    l0VarS.f88891c += iInflate;
                    long j3 = iInflate;
                    fVar.b += j3;
                    return j3;
                }
                if (l0VarS.b == l0VarS.f88891c) {
                    fVar.f88827a = l0VarS.a();
                    m0.a(l0VarS);
                }
            } catch (DataFormatException e2) {
                throw new IOException(e2);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f88913d) {
            return;
        }
        this.b.end();
        this.f88913d = true;
        this.f88911a.close();
    }

    @Override // okio.p0
    public final long read(f fVar, long j2) {
        fVar.getClass();
        do {
            long jA = a(fVar, j2);
            if (jA > 0) {
                return jA;
            }
            Inflater inflater = this.b;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f88911a.g());
        com.google.gson.internal.c.v("source exhausted prematurely");
        return 0L;
    }

    @Override // okio.p0
    public final s0 timeout() {
        return this.f88911a.f88881a.timeout();
    }

    public w(k0 k0Var, Inflater inflater) {
        this.f88911a = k0Var;
        this.b = inflater;
    }
}
