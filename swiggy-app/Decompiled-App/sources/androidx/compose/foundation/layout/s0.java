package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3643a;
    public final /* synthetic */ androidx.compose.runtime.internal.f b;

    public /* synthetic */ s0(androidx.compose.runtime.internal.f fVar, int i2) {
        this.f3643a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f3643a;
        androidx.compose.runtime.internal.f fVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    fVar.invoke(a1.f3539a, i0Var, 6);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                androidx.compose.material.j.c(fVar, mVar, androidx.compose.runtime.j.t(439));
                break;
            case 2:
                int iIntValue2 = num.intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.material.l.f(fVar, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 3:
                num.getClass();
                androidx.compose.material.l.f(fVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                int iIntValue3 = num.intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                    int iJ = androidx.compose.runtime.t.j(i0Var3);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, androidx.compose.ui.n.b);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function0);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var3.S || !Intrinsics.e(i0Var3.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var3, iJ, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVar.invoke(b0.f3543a, i0Var3, 6);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
            case 5:
                num.getClass();
                androidx.compose.material.l.j(fVar, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 6:
                int iIntValue4 = num.intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    fVar.invoke(i0Var4, 6);
                } else {
                    i0Var4.c0();
                }
                break;
            case 7:
                num.getClass();
                in.swiggy.android.composer.common.g.j(fVar, mVar, androidx.compose.runtime.j.t(7));
                break;
            case 8:
                int iIntValue5 = num.intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    fVar.invoke(i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                break;
            case 9:
                num.getClass();
                in.swiggy.android.menupage.fragment.g.c(fVar, mVar, androidx.compose.runtime.j.t(7));
                break;
            case 10:
                int iIntValue6 = num.intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    fVar.invoke(i0Var6, 0);
                } else {
                    i0Var6.c0();
                }
                break;
            case 11:
                num.getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.g(fVar, mVar, androidx.compose.runtime.j.t(7));
                break;
            case 12:
                int iIntValue7 = num.intValue();
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
                if (i0Var7.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    fVar.invoke(i0Var7, 6);
                } else {
                    i0Var7.c0();
                }
                break;
            case 13:
                int iIntValue8 = num.intValue();
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
                if (i0Var8.Z(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    fVar.invoke(i0Var8, 0);
                } else {
                    i0Var8.c0();
                }
                break;
            case 14:
                int iIntValue9 = num.intValue();
                androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar;
                if (i0Var9.Z(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    fVar.invoke(i0Var9, 6);
                } else {
                    i0Var9.c0();
                }
                break;
            case 15:
                int iIntValue10 = num.intValue();
                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar;
                if (i0Var10.Z(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    fVar.invoke(i0Var10, 6);
                } else {
                    i0Var10.c0();
                }
                break;
            default:
                num.getClass();
                com.google.android.gms.ads.y.e(fVar, mVar, androidx.compose.runtime.j.t(7));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ s0(androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.f3643a = i3;
        this.b = fVar;
    }
}
