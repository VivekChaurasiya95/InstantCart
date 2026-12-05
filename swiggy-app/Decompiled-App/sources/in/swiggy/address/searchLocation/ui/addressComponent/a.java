package in.swiggy.address.searchLocation.ui.addressComponent;

import android.view.View;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28637a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.searchLocation.sources.data.a f28638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f28639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f28640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f28641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f28642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f28643h;

    public /* synthetic */ a(boolean z, in.swiggy.address.searchLocation.sources.data.a aVar, View view, Function0 function0, Function0 function1, Function0 function2, h1 h1Var, int i2) {
        this.f28637a = i2;
        this.b = z;
        this.f28638c = aVar;
        this.f28639d = view;
        this.f28640e = function0;
        this.f28641f = function1;
        this.f28642g = function2;
        this.f28643h = h1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jG0;
        switch (this.f28637a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    boolean z = this.b;
                    androidx.compose.runtime.internal.f fVarD = g.d(-1929943006, new a(z, this.f28638c, this.f28639d, this.f28640e, this.f28641f, this.f28642g, this.f28643h, 1), i0Var);
                    int i2 = 6;
                    if (z) {
                        i0Var.j0(-1720780879);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1720779718);
                        com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, g.d(944003275, new s0(fVarD, i2), i0Var), i0Var, 54);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    com.google.android.gms.dynamite.f.c0(i0Var2).getClass();
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
                    boolean z2 = this.b;
                    if (z2) {
                        i0Var2.j0(750652314);
                        jG0 = com.google.android.gms.dynamite.f.b0(i0Var2).d1();
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(750654908);
                        jG0 = com.google.android.gms.dynamite.f.b0(i0Var2).g0();
                        i0Var2.s(false);
                    }
                    q qVarF = n.b;
                    q qVarD = p.d(qVarF, jG0, fVarB);
                    if (z2) {
                        i0Var2.j0(1795634930);
                        qVarF = p.f(qVarF, 1.0f, com.google.android.gms.dynamite.f.b0(i0Var2).m(), fVarB);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(750664970);
                        i0Var2.s(false);
                    }
                    q qVarThen = qVarD.then(qVarF);
                    a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD2 = j.d(i0Var2, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i0Var2.j0(790878623);
                    in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79015d;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(i.dls_outlined_edit_16dp);
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79015d = bVar;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                    View view = this.f28639d;
                    boolean zI = i0Var2.i(view);
                    Function0 function1 = this.f28640e;
                    boolean zG = zI | i0Var2.g(function1);
                    Object objU = i0Var2.U();
                    h1 h1Var = this.f28643h;
                    w0 w0Var = l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = new b(view, function1, h1Var, 0);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.instamart_widgets.di.b.a(null, bVar2, "Edit", true, z2, (Function0) objU, i0Var2, 3456);
                    i0Var2.s(false);
                    if (this.f28638c.f28559a) {
                        i0Var2.j0(791532661);
                        in.swiggy.android.dls.icon.compose.b bVar3 = in.swiggy.android.menupage.fragment.g.f56306a;
                        if (bVar3 == null) {
                            bVar3 = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_share_variant_2_16dp);
                            in.swiggy.android.menupage.fragment.g.f56306a = bVar3;
                        }
                        in.swiggy.android.dls.icon.compose.b bVar4 = bVar3;
                        boolean zI2 = i0Var2.i(view);
                        Function0 function2 = this.f28641f;
                        boolean zG2 = zI2 | i0Var2.g(function2);
                        Object objU2 = i0Var2.U();
                        if (zG2 || objU2 == w0Var) {
                            objU2 = new b(view, function2, h1Var, 1);
                            i0Var2.t0(objU2);
                        }
                        in.swiggy.android.instamart_widgets.di.b.a(null, bVar4, "Share", true, z2, (Function0) objU2, i0Var2, 3456);
                    } else {
                        i0Var2.j0(784575734);
                    }
                    i0Var2.s(false);
                    i0Var2.j0(792197177);
                    in.swiggy.android.dls.icon.compose.b bVar5 = h0.f43565c;
                    if (bVar5 == null) {
                        bVar5 = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_delete_16dp);
                        h0.f43565c = bVar5;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar6 = bVar5;
                    boolean zI3 = i0Var2.i(view);
                    Function0 function3 = this.f28642g;
                    boolean zG3 = zI3 | i0Var2.g(function3);
                    Object objU3 = i0Var2.U();
                    if (zG3 || objU3 == w0Var) {
                        objU3 = new b(view, function3, h1Var, 2);
                        i0Var2.t0(objU3);
                    }
                    in.swiggy.android.instamart_widgets.di.b.a(null, bVar6, "Delete", false, z2, (Function0) objU3, i0Var2, 3456);
                    i0Var2.s(false);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
