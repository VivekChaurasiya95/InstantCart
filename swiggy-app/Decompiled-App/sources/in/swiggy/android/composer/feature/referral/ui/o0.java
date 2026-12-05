package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38483a = 0;
    public final /* synthetic */ a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f38484c;

    public /* synthetic */ o0(a1 a1Var, Function0 function0) {
        this.b = a1Var;
        this.f38484c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38483a;
        Function0 function0 = this.f38484c;
        a1 a1Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ArrayList<in.swiggy.android.composer.feature.referral.data.n> arrayList = a1Var != null ? a1Var.b : null;
                    if (arrayList == null) {
                        i0Var.j0(-1442995566);
                    } else {
                        i0Var.j0(-1442995565);
                        i0Var.j0(-1016378928);
                        for (in.swiggy.android.composer.feature.referral.data.n nVar : arrayList) {
                            boolean z = nVar.b;
                            String str = nVar.f38253a;
                            if (z) {
                                i0Var.j0(-2068388182);
                                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarI = n1.i(in.swiggy.android.composer.utils.a.d(nVar2, "secondary_link_btn_widget_highlighted_text"), IntrinsicSize.Max);
                                boolean zG = i0Var.g(function0);
                                Object objU = i0Var.U();
                                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(11, function0);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarI, false, null, null, null, (Function0) objU, 15);
                                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                                int iHashCode = Long.hashCode(i0Var.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function1 = androidx.compose.ui.node.f.b;
                                i0Var.n0();
                                if (i0Var.S) {
                                    i0Var.l(function1);
                                } else {
                                    i0Var.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                                androidx.compose.runtime.i0 i0Var2 = i0Var;
                                com.facebook.internal.x.f(str, TextStyle.BUTTON4_BOLD, TextColor.COLOR_PRIMARY, null, 0, null, 0, false, null, false, i0Var2, 432, 1016);
                                i0Var = i0Var2;
                                androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                                i0Var.j0(468356887);
                                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var.s(false);
                                e.d(qVarE, false, wVar.I(), i0Var, 6, 2);
                                i0Var.s(true);
                                i0Var.s(false);
                            } else {
                                i0Var.j0(-2067640462);
                                androidx.compose.runtime.i0 i0Var3 = i0Var;
                                com.facebook.internal.x.f(str, TextStyle.BODY2_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, i0Var3, 432, 1016);
                                i0Var = i0Var3;
                                i0Var.s(false);
                            }
                        }
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                e.w(a1Var, function0, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ o0(a1 a1Var, Function0 function0, int i2) {
        this.b = a1Var;
        this.f38484c = function0;
    }
}
