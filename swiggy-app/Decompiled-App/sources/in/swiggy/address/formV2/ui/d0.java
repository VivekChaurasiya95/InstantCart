package in.swiggy.address.formV2.ui;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28232a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28235e;

    public /* synthetic */ d0(in.swiggy.address.formV2.statemanagers.a aVar, boolean z, Function0 function0, boolean z2, int i2) {
        this.f28234d = aVar;
        this.b = z;
        this.f28235e = function0;
        this.f28233c = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        i0 i0Var;
        androidx.compose.ui.n nVar;
        boolean z;
        float f2;
        boolean z2;
        in.swiggy.android.dls.icon.compose.b bVar;
        int i2 = this.f28232a;
        Object obj3 = this.f28235e;
        Object obj4 = this.f28234d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                w.b((in.swiggy.address.formV2.statemanagers.a) obj4, this.b, (Function0) obj3, this.f28233c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.address.v5.ui.map.c.d((in.swiggy.address.v5.ui.k) obj4, (in.swiggy.address.v5.actionHandler.a) obj3, this.b, this.f28233c, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                in.swiggy.android.compose.instamart.giftcard.orders.data.h hVar = (in.swiggy.android.compose.instamart.giftcard.orders.data.h) obj4;
                String str = hVar.b;
                String str2 = hVar.f33396a;
                Function2 function2 = (Function2) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 1, n2.e(nVar2, 1.0f));
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    if (StringsKt.T(str2)) {
                        i0Var = i0Var2;
                        nVar = nVar2;
                        z = false;
                        f2 = 1.0f;
                        i0Var.j0(-221720306);
                    } else {
                        i0Var2.j0(-213111916);
                        z = false;
                        nVar = nVar2;
                        f2 = 1.0f;
                        com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8184);
                        i0Var = i0Var2;
                        n1.a(i0Var, j2.a(nVar, 1.0f));
                    }
                    i0Var.s(z);
                    boolean zT = StringsKt.T(str);
                    boolean z3 = this.b;
                    if (zT) {
                        z2 = z3;
                        i0Var.j0(-221720306);
                    } else {
                        i0Var.j0(-212762918);
                        androidx.compose.ui.q qVarA = j2.a(nVar, f2);
                        i0 i0Var3 = i0Var;
                        z2 = z3;
                        com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, z3 ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS, qVarA, 1, new androidx.compose.ui.text.style.j(2), 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8064);
                        i0Var = i0Var3;
                    }
                    i0Var.s(z);
                    if (z2) {
                        x0.t(i0Var, -212199803, nVar, 2.0f, i0Var);
                        in.swiggy.android.dls.icon.compose.b bVar2 = androidx.transition.h.f12101d;
                        if (bVar2 == null) {
                            bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                            androidx.transition.h.f12101d = bVar2;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, null, IconColor.COLOR_PRIMARY, false, i0Var, 3120, 20);
                        i0Var.s(z);
                    } else {
                        if (hVar.f33398d.equals("COPY_TEXT")) {
                            x0.t(i0Var, -211863329, nVar, 8.0f, i0Var);
                            if (this.f28233c) {
                                bVar = in.swiggy.android.orderdetails.utils.b.b;
                                if (bVar == null) {
                                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_tick_16dp);
                                    in.swiggy.android.orderdetails.utils.b.b = bVar;
                                }
                            } else {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.compose.instamart.giftcard.orders.c.ic_copy);
                            }
                            IconColor iconColor = IconColor.TEXT_COLOR_HIGH_EMPHASIS;
                            boolean zG = i0Var.g(function2) | i0Var.g(hVar);
                            Object objU = i0Var.U();
                            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                objU = new in.swiggy.android.commonapp.search.compose.result.r(4, function2, hVar);
                                i0Var.t0(objU);
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.foundation.p.k(nVar, false, null, null, null, (Function0) objU, 15), iconColor, false, i0Var, 3120, 16);
                        } else {
                            i0Var.j0(-221720306);
                        }
                        i0Var.s(z);
                    }
                    i0Var.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart.discovery.landing.compose.screen.r.a((in.swiggy.android.instamart.discovery.landing.compose.screen.e) obj4, this.b, this.f28233c, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d0(in.swiggy.address.v5.ui.k kVar, in.swiggy.address.v5.actionHandler.a aVar, boolean z, boolean z2, int i2) {
        this.f28234d = kVar;
        this.f28235e = aVar;
        this.b = z;
        this.f28233c = z2;
    }

    public /* synthetic */ d0(in.swiggy.android.compose.instamart.giftcard.orders.data.h hVar, boolean z, boolean z2, Function2 function2) {
        this.f28234d = hVar;
        this.b = z;
        this.f28233c = z2;
        this.f28235e = function2;
    }

    public /* synthetic */ d0(in.swiggy.android.instamart.discovery.landing.compose.screen.e eVar, boolean z, boolean z2, Function0 function0, int i2) {
        this.f28234d = eVar;
        this.b = z;
        this.f28233c = z2;
        this.f28235e = function0;
    }
}
