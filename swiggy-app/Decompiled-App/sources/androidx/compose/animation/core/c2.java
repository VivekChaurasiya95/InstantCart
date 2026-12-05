package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f2498a;
    public o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f2499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f2500d;

    public c2(c0 c0Var) {
        this(new i.c(c0Var, 9));
    }

    @Override // androidx.compose.animation.core.y1
    public final long b(o oVar, o oVar2, o oVar3) {
        int iB = oVar.b();
        long jMax = 0;
        for (int i2 = 0; i2 < iB; i2++) {
            jMax = Math.max(jMax, this.f2498a.get(i2).e(oVar.a(i2), oVar2.a(i2), oVar3.a(i2)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.y1
    public final o d(o oVar, o oVar2, o oVar3) {
        if (this.f2500d == null) {
            this.f2500d = oVar3.c();
        }
        o oVar4 = this.f2500d;
        if (oVar4 == null) {
            Intrinsics.l("endVelocityVector");
            throw null;
        }
        int iB = oVar4.b();
        int i2 = 0;
        while (true) {
            o oVar5 = this.f2500d;
            if (i2 >= iB) {
                if (oVar5 != null) {
                    return oVar5;
                }
                Intrinsics.l("endVelocityVector");
                throw null;
            }
            if (oVar5 == null) {
                Intrinsics.l("endVelocityVector");
                throw null;
            }
            oVar5.e(this.f2498a.get(i2).b(oVar.a(i2), oVar2.a(i2), oVar3.a(i2)), i2);
            i2++;
        }
    }

    @Override // androidx.compose.animation.core.y1
    public final o f(long j2, o oVar, o oVar2, o oVar3) {
        if (this.f2499c == null) {
            this.f2499c = oVar3.c();
        }
        o oVar4 = this.f2499c;
        if (oVar4 == null) {
            Intrinsics.l("velocityVector");
            throw null;
        }
        int iB = oVar4.b();
        int i2 = 0;
        while (true) {
            o oVar5 = this.f2499c;
            if (i2 >= iB) {
                if (oVar5 != null) {
                    return oVar5;
                }
                Intrinsics.l("velocityVector");
                throw null;
            }
            if (oVar5 == null) {
                Intrinsics.l("velocityVector");
                throw null;
            }
            oVar5.e(this.f2498a.get(i2).c(oVar.a(i2), oVar2.a(i2), j2, oVar3.a(i2)), i2);
            i2++;
        }
    }

    @Override // androidx.compose.animation.core.y1
    public final o g(long j2, o oVar, o oVar2, o oVar3) {
        if (this.b == null) {
            this.b = oVar.c();
        }
        o oVar4 = this.b;
        if (oVar4 == null) {
            Intrinsics.l("valueVector");
            throw null;
        }
        int iB = oVar4.b();
        int i2 = 0;
        while (true) {
            o oVar5 = this.b;
            if (i2 >= iB) {
                if (oVar5 != null) {
                    return oVar5;
                }
                Intrinsics.l("valueVector");
                throw null;
            }
            if (oVar5 == null) {
                Intrinsics.l("valueVector");
                throw null;
            }
            oVar5.e(this.f2498a.get(i2).d(oVar.a(i2), oVar2.a(i2), j2, oVar3.a(i2)), i2);
            i2++;
        }
    }

    public c2(p pVar) {
        this.f2498a = pVar;
    }
}
