package in.swiggy.address.searchLocation.ui;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.z0;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.network.interceptors.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28843a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ k(boolean z, int i2) {
        this.f28843a = i2;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jN;
        int i2 = this.f28843a;
        boolean z = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                k0 k0Var = n2.f3607c;
                if (z) {
                    i0 i0Var = (i0) mVar;
                    i0Var.j0(704968347);
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jN = wVar.j0();
                    i0Var.s(false);
                } else {
                    i0 i0Var2 = (i0) mVar;
                    i0Var2.j0(705054341);
                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.address.a.white_50);
                    i0Var2.s(false);
                }
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var, jN, androidx.compose.ui.graphics.i0.b);
                i0 i0Var3 = (i0) mVar;
                Object objU = i0Var3.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new com.swiggy.sand.badges.v1.a(23);
                    i0Var3.t0(objU);
                }
                r.a(v.v(qVarD, (Function0) objU), i0Var3, 0);
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.layout.v) obj).getClass();
                i0 i0Var4 = (i0) mVar2;
                if (i0Var4.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function0);
                    } else {
                        i0Var4.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var4, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
                    androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, nVar), androidx.compose.ui.b.f6882e);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var4, 48);
                    int iHashCode2 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarA);
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function0);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
                    androidx.compose.runtime.j.r(i0Var4, qVarD3, function5);
                    x.g("View all", TextStyleV2.BODY2_NEUTRAL_BOLD, z ? TextColor.COLOR_PRIMARY : TextColor.SPECIAL_BUTTON_TEXT, null, 0, null, 0, false, null, false, null, null, null, i0Var4, 54, 0, 8184);
                    n1.a(i0Var4, n2.s(nVar, 4.0f));
                    in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.o.f12124c;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                        androidx.transition.o.f12124c = bVar;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "View All", null, z ? IconColor.COLOR_PRIMARY : IconColor.SPECIAL_BUTTON_TEXT, false, i0Var4, 48, 20);
                    i0Var4.s(true);
                    i0Var4.s(true);
                } else {
                    i0Var4.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
