package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.z0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69209a;
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f69210c;

    public /* synthetic */ n(in.swiggy.android.widget.cart.crouton.compose.kit.e eVar, androidx.compose.ui.q qVar, int i2) {
        this.f69209a = 1;
        this.b = eVar;
        this.f69210c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69209a;
        int i3 = 2;
        in.swiggy.android.widget.cart.crouton.compose.kit.e eVar = this.b;
        androidx.compose.ui.q qVar = this.f69210c;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1107775206, new n(qVar, eVar, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                androidx.transition.h.g(eVar, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.q qVarI = n2.i(d.q, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(qVar, 1.0f));
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarI, wVar.d1(), androidx.compose.foundation.shape.g.b(d.o)), d.r, d.s);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    com.facebook.internal.x.g(eVar.f69177a, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, n2.e(androidx.compose.ui.n.b, 1.0f), 2, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n(androidx.compose.ui.q qVar, in.swiggy.android.widget.cart.crouton.compose.kit.e eVar, int i2) {
        this.f69209a = i2;
        this.f69210c = qVar;
        this.b = eVar;
    }
}
