package androidx.compose.material;

import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i5 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5663a;

    public /* synthetic */ i5(int i2) {
        this.f5663a = i2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object w1Var;
        switch (this.f5663a) {
            case 0:
                androidx.compose.animation.core.l1 l1Var = (androidx.compose.animation.core.l1) obj;
                ((Integer) obj3).getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(1849239065);
                InputPhase inputPhase = InputPhase.Focused;
                InputPhase inputPhase2 = InputPhase.UnfocusedEmpty;
                if (l1Var.c(inputPhase, inputPhase2)) {
                    w1Var = androidx.compose.animation.core.c.i(67, 0, androidx.compose.animation.core.a0.f2464d, 2);
                } else {
                    w1Var = (l1Var.c(inputPhase2, inputPhase) || l1Var.c(InputPhase.UnfocusedNotEmpty, inputPhase2)) ? new androidx.compose.animation.core.w1(83, 67, androidx.compose.animation.core.a0.f2464d) : androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
                }
                i0Var.s(false);
                return w1Var;
            case 1:
                q3 q3Var = (q3) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).g(q3Var) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    f0.l(q3Var, null, null, i0Var2, iIntValue & 14, 6);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                q3 q3Var2 = (q3) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).g(q3Var2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    f0.l(q3Var2, null, null, i0Var3, iIntValue2 & 14, 6);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                p3 p3Var = (p3) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((androidx.compose.runtime.i0) mVar3).g(p3Var) : ((androidx.compose.runtime.i0) mVar3).i(p3Var) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    l.h(p3Var, null, null, 0L, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var4, iIntValue3 & 14);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj;
                int iS = b1Var.S(10.0f);
                long j2 = ((androidx.compose.ui.unit.b) obj3).f8722a;
                int i2 = iS * 2;
                androidx.compose.ui.layout.t1 t1VarR = ((androidx.compose.ui.layout.y0) obj2).R(androidx.compose.ui.unit.c.i(0, i2, j2));
                return b1Var.c0(t1VarR.f7711a, t1VarR.b - i2, kotlin.collections.p0.c(), new s2(iS, 0, t1VarR));
        }
    }
}
