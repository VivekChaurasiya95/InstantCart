package in.swiggy.android.composer.feature.shoppingList.ui;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.z0;
import com.facebook.internal.x;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.restaurant.card.compose.e0;
import in.swiggy.android.widget.restaurant.card.compose.x0;
import in.swiggy.android.widget.restaurant.card.compose.y0;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38927a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38928c;

    public /* synthetic */ f(List list, Function1 function1, int i2) {
        this.f38927a = i2;
        this.b = list;
        this.f38928c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Integer numValueOf;
        in.swiggy.android.dls.icon.compose.b bVar;
        boolean z;
        int i2 = this.f38927a;
        int i3 = 2;
        boolean z2 = false;
        Function1 function1 = this.f38928c;
        List list = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                b.b(list, function1, (m) obj, androidx.compose.runtime.j.t(55));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.listingkit.e.g(list, function1, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    y0.g(list, function1, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    z0 z0VarE = l.E(i0Var2);
                    b1 b1VarF = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_REGULAR, i0Var2);
                    List list2 = list;
                    Iterator it = list2.iterator();
                    if (it.hasNext()) {
                        numValueOf = Integer.valueOf((int) (z0.a(z0VarE, ((e0) it.next()).b, b1VarF, 0, 1, 0L, null, RibbonData.CONTENT_MODE_TEXT).f8701c >> 32));
                        while (it.hasNext()) {
                            Integer numValueOf2 = Integer.valueOf((int) (z0.a(z0VarE, ((e0) it.next()).b, b1VarF, 0, 1, 0L, null, RibbonData.CONTENT_MODE_TEXT).f8701c >> 32));
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                    } else {
                        numValueOf = null;
                    }
                    float f2 = ((androidx.compose.ui.unit.g) r.g(new androidx.compose.ui.unit.g(dVar.n0(numValueOf != null ? numValueOf.intValue() : 0) + 16.0f + 8.0f + 24.0f), new androidx.compose.ui.unit.g(112.0f), new androidx.compose.ui.unit.g(280.0f))).f8729a;
                    n nVar = n.b;
                    q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, n2.s(nVar, f2), i0Var2, 468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    long jQ1 = wVar.Q1();
                    u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    q qVarD = p.d(qVarI, jQ1, u0Var);
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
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
                    i0Var2.j0(1550770121);
                    int i4 = 0;
                    for (Object obj3 : list2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        e0 e0Var = (e0) obj3;
                        q qVarE = n2.e(n2.g(nVar, 40.0f), 1.0f);
                        boolean zG = i0Var2.g(function1) | i0Var2.g(e0Var);
                        Object objU = i0Var2.U();
                        if (zG || objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.menu.filter.badge.compose.b(8, function1, e0Var);
                            i0Var2.t0(objU);
                        }
                        q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3, in.swiggy.android.widget.compose.kit.e.c(qVarE, (Function0) objU));
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarM);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function2 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function2);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                        int i6 = x0.f77142a[e0Var.f76829a.ordinal()];
                        if (i6 == 1) {
                            bVar = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.f78018c;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_smlt_16dp);
                                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.f78018c = bVar;
                            }
                        } else if (i6 == i3) {
                            bVar = in.swiggy.android.widget.multisizemxn.item.n.f75965a;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_heart_unfilled_16dp);
                                in.swiggy.android.widget.multisizemxn.item.n.f75965a = bVar;
                            }
                        } else if (i6 == 3) {
                            bVar = s.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp);
                                s.b = bVar;
                            }
                        } else if (i6 == 4) {
                            bVar = in.swiggy.android.notificationkit.processors.b.f60402a;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_hide_16dp);
                                in.swiggy.android.notificationkit.processors.b.f60402a = bVar;
                            }
                        } else {
                            if (i6 != 5) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            bVar = in.swiggy.android.nux.fragments.b.f60594a;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_unhide_16dp);
                                in.swiggy.android.nux.fragments.b.f60594a = bVar;
                            }
                        }
                        u0 u0Var2 = u0Var;
                        n nVar2 = nVar;
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, e0Var.f76830c, n2.o(nVar, 16.0f), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var2, 3456, 16);
                        n1.a(i0Var2, n2.s(nVar2, 8.0f));
                        i0 i0Var3 = i0Var2;
                        x.g(e0Var.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8104);
                        i0Var2 = i0Var3;
                        i0Var2.s(true);
                        if (i4 != kotlin.collections.a0.i(list)) {
                            i0Var2.j0(-1263199548);
                            q qVarG = n2.g(n2.e(nVar2, 1.0f), 1.0f);
                            i0Var2.j0(468356887);
                            w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z = false;
                            i0Var2.s(false);
                            n1.a(i0Var2, p.d(qVarG, wVar2.w1(), u0Var2));
                        } else {
                            z = false;
                            i0Var2.j0(-1274458097);
                        }
                        i0Var2.s(z);
                        u0Var = u0Var2;
                        z2 = z;
                        i4 = i5;
                        nVar = nVar2;
                        i3 = 2;
                    }
                    i0Var2.s(z2);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(List list, Function1 function1, int i2, int i3) {
        this.f38927a = i3;
        this.b = list;
        this.f38928c = function1;
    }
}
