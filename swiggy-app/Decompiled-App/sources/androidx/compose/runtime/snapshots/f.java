package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.text.v0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f6716a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6718d;

    public f(long j2, j jVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.f6716a = jVar;
        this.b = j2;
        v0 v0Var = m.f6748a;
        if (j2 != 0) {
            j jVarD = d();
            long j3 = jVarD.f6738c;
            long[] jArr = jVarD.f6739d;
            if (jArr != null) {
                j2 = jArr[0];
            } else {
                long j4 = jVarD.b;
                if (j4 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                } else {
                    long j5 = jVarD.f6737a;
                    if (j5 != 0) {
                        j3 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j5);
                    }
                }
                j2 = ((long) iNumberOfTrailingZeros) + j3;
            }
            synchronized (m.f6749c) {
                iA = m.f6752f.a(j2);
            }
        } else {
            iA = -1;
        }
        this.f6718d = iA;
    }

    public static void q(f fVar) {
        m.b.M(fVar);
    }

    public final void a() {
        synchronized (m.f6749c) {
            b();
            p();
        }
    }

    public void b() {
        m.f6750d = m.f6750d.b(g());
    }

    public abstract void c();

    public j d() {
        return this.f6716a;
    }

    public abstract Function1 e();

    public abstract boolean f();

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public abstract Function1 i();

    public final f j() {
        androidx.work.impl.model.z zVar = m.b;
        f fVar = (f) zVar.j();
        zVar.M(this);
        return fVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(c0 c0Var);

    public final void o() {
        int i2 = this.f6718d;
        if (i2 >= 0) {
            m.u(i2);
            this.f6718d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(j jVar) {
        this.f6716a = jVar;
    }

    public void s(long j2) {
        this.b = j2;
    }

    public void t(int i2) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract f u(Function1 function1);
}
