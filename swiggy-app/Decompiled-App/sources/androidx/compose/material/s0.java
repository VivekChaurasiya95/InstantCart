package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5972a;
    public final /* synthetic */ u0 b;

    public /* synthetic */ s0(u0 u0Var, int i2) {
        this.f5972a = i2;
        this.b = u0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f5972a;
        u0 u0Var = this.b;
        switch (i2) {
            case 0:
                x2 x2Var = (x2) androidx.compose.ui.node.c0.a(u0Var, y2.f6084a);
                androidx.compose.material.ripple.a aVar = u0Var.u;
                if (x2Var == null) {
                    if (aVar != null) {
                        u0Var.b1(aVar);
                    }
                    u0Var.u = null;
                } else if (aVar == null) {
                    t0 t0Var = new t0(u0Var, 0);
                    s0 s0Var = new s0(u0Var, 1);
                    androidx.compose.foundation.interaction.l lVar = u0Var.q;
                    boolean z = u0Var.r;
                    float f2 = u0Var.s;
                    androidx.compose.animation.core.w1 w1Var = androidx.compose.material.ripple.f.f5958a;
                    androidx.compose.material.ripple.a aVar2 = new androidx.compose.material.ripple.a(lVar, z, f2, t0Var, s0Var);
                    u0Var.a1(aVar2);
                    u0Var.u = aVar2;
                }
                return Unit.f87273a;
            default:
                long j2 = ((androidx.compose.ui.graphics.a0) androidx.compose.ui.node.c0.a(u0Var, i0.f5646a)).f7017a;
                if (((c0) androidx.compose.ui.node.c0.a(u0Var, d0.f5512a)).h()) {
                    return ((double) androidx.compose.ui.graphics.i0.l(j2)) > 0.5d ? y2.f6086d : y2.f6087e;
                }
                return y2.f6088f;
        }
    }
}
