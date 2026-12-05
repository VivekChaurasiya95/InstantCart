package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b2;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f2732a;
    public final long b;

    public a0(b2 b2Var, long j2) {
        this.f2732a = b2Var;
        this.b = j2;
    }

    @Override // androidx.compose.animation.core.y1
    public final long b(androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2, androidx.compose.animation.core.o oVar3) {
        return this.b;
    }

    @Override // androidx.compose.animation.core.y1
    public final androidx.compose.animation.core.o f(long j2, androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2, androidx.compose.animation.core.o oVar3) {
        androidx.compose.animation.core.o oVarF = this.f2732a.f(this.b - j2, oVar2, oVar, oVar3);
        if (oVarF instanceof androidx.compose.animation.core.k) {
            return new androidx.compose.animation.core.k(((androidx.compose.animation.core.k) oVarF).f2585a * (-1.0f));
        }
        if (oVarF instanceof androidx.compose.animation.core.l) {
            androidx.compose.animation.core.l lVar = (androidx.compose.animation.core.l) oVarF;
            return new androidx.compose.animation.core.l(lVar.f2590a * (-1.0f), lVar.b * (-1.0f));
        }
        if (oVarF instanceof androidx.compose.animation.core.m) {
            androidx.compose.animation.core.m mVar = (androidx.compose.animation.core.m) oVarF;
            return new androidx.compose.animation.core.m(mVar.f2592a * (-1.0f), mVar.b * (-1.0f), mVar.f2593c * (-1.0f));
        }
        if (oVarF instanceof androidx.compose.animation.core.n) {
            androidx.compose.animation.core.n nVar = (androidx.compose.animation.core.n) oVarF;
            return new androidx.compose.animation.core.n(nVar.f2596a * (-1.0f), nVar.b * (-1.0f), nVar.f2597c * (-1.0f), nVar.f2598d * (-1.0f));
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // androidx.compose.animation.core.y1
    public final androidx.compose.animation.core.o g(long j2, androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2, androidx.compose.animation.core.o oVar3) {
        return this.f2732a.g(this.b - j2, oVar2, oVar, oVar3);
    }
}
