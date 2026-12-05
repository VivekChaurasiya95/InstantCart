package okio.internal;

import defpackage.w;
import java.io.IOException;
import okio.p0;
import okio.r;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f88851a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f88852c;

    public f(p0 p0Var, long j2, boolean z) {
        super(p0Var);
        this.f88851a = j2;
        this.b = z;
    }

    @Override // okio.r, okio.p0
    public final long read(okio.f fVar, long j2) throws IOException {
        fVar.getClass();
        long j3 = this.f88852c;
        long j4 = this.f88851a;
        if (j3 > j4) {
            j2 = 0;
        } else if (this.b) {
            long j5 = j4 - j3;
            if (j5 == 0) {
                return -1L;
            }
            j2 = Math.min(j2, j5);
        }
        long j6 = super.read(fVar, j2);
        if (j6 != -1) {
            this.f88852c += j6;
        }
        long j7 = this.f88852c;
        if ((j7 >= j4 || j6 != -1) && j7 <= j4) {
            return j6;
        }
        if (j6 > 0 && j7 > j4) {
            long j8 = fVar.b - (j7 - j4);
            okio.f fVar2 = new okio.f();
            fVar2.T(fVar);
            fVar.write(fVar2, j8);
            fVar2.a();
        }
        StringBuilder sbS = w.s(j4, "expected ", " bytes but got ");
        sbS.append(this.f88852c);
        throw new IOException(sbS.toString());
    }
}
