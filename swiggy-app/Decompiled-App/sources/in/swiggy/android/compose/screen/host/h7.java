package in.swiggy.android.compose.screen.host;

import in.swiggy.android.widget.menu.header.compose.kit.MenuClosingTimerSeverity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h7 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35002a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35003c;

    public /* synthetic */ h7(int i2, Object obj, Object obj2) {
        this.f35002a = i2;
        this.b = obj;
        this.f35003c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35002a;
        int i3 = 2;
        Object obj3 = this.f35003c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w((kotlinx.coroutines.d0) obj4, null, null, new LandingCollectionScreenKt$LandingCollectionScreen$5$1$1$1((androidx.compose.foundation.lazy.grid.y) obj3, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), null), 3);
                break;
            case 1:
                pb pbVar = (pb) obj4;
                androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bg bgVar = (bg) y2Var.getValue();
                    boolean zI = i0Var.i(pbVar);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        MenuComposeScreenKt$MenuComposeScreen$7$14$8$2$2$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$8$2$2$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$8$2$2$1$1(0, pbVar, pb.class, "onBackPressed", "onBackPressed()V", 0);
                        i0Var.t0(menuComposeScreenKt$MenuComposeScreen$7$14$8$2$2$1$1);
                        objU = menuComposeScreenKt$MenuComposeScreen$7$14$8$2$2$1$1;
                    }
                    Function0 function0 = (Function0) ((kotlin.reflect.f) objU);
                    boolean zI2 = i0Var.i(pbVar);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new la(pbVar, i3);
                        i0Var.t0(objU2);
                    }
                    ag.g(bgVar, function0, (Function0) objU2, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                e.a((j1) obj4, (androidx.compose.ui.c) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                i5.a((m5) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                j1 j1Var = (j1) obj4;
                androidx.compose.runtime.y2 y2Var2 = (androidx.compose.runtime.y2) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (!i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var2.c0();
                } else if (((in.swiggy.android.compose.mrocart.t) y2Var2.getValue()).f33806a) {
                    i0Var2.j0(-1870772467);
                    in.swiggy.android.compose.mrocart.c.a(j1Var.F, null, i0Var2, 8);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-1870638764);
                    m5 m5Var = j1Var.E;
                    i0Var2.j0(1043118094);
                    androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var), 1043118094, z2Var);
                    i0Var2.s(false);
                    d0Var.getClass();
                    i5.a(m5Var, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5), i0Var2, 0);
                    i0Var2.s(false);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                j7.i((in.swiggy.android.widget.compose.kit.h0) obj4, (in.swiggy.android.widget.compose.factory.a) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(65));
                break;
            case 6:
                ((Integer) obj2).getClass();
                l7.a((MenuClosingTimerSeverity) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                ((fe) obj4).a((MenuRoute) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
            case 8:
                g2 g2Var = (g2) obj4;
                MenuRoute menuRoute = (MenuRoute) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    fe feVar = (fe) g2Var.f34949a;
                    lf lfVar = MenuRoute.Companion;
                    feVar.a(menuRoute, i0Var3, 8);
                } else {
                    i0Var3.c0();
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                s0.s((ve) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                s0.p((se) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                s0.o((re) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                s0.m((xe) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                s0.r((ue) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                s0.q((te) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                uf.b(iT, (androidx.compose.runtime.m) obj, (androidx.compose.ui.q) obj3, (String) obj4);
                break;
            default:
                ((Integer) obj2).getClass();
                zg.a((in.swiggy.android.widget.compose.kit.s1) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h7(Object obj, Object obj2, int i2, int i3) {
        this.f35002a = i3;
        this.b = obj;
        this.f35003c = obj2;
    }
}
