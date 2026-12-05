package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import androidx.appcompat.widget.a1;
import androidx.camera.core.b0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.h;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.p;
import androidx.compose.foundation.pager.x;
import androidx.compose.material.f0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.appevents.iap.t;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.feature.restaurant.model.k;
import in.swiggy.android.tejas.feature.restaurant.model.l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37944a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f37945c;

    public /* synthetic */ f(k kVar, ArrayList arrayList, int i2) {
        this.f37944a = i2;
        this.b = kVar;
        this.f37945c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.ui.e eVar;
        androidx.compose.ui.e eVar2;
        i0 i0Var;
        boolean z;
        float f2;
        boolean z2;
        int i2 = this.f37944a;
        ArrayList arrayList = this.f37945c;
        k kVar = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = 1;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    f0.c(androidx.compose.ui.layout.f0.g(androidx.compose.foundation.layout.k.k(n2.e(n.b, 1.0f), 16.0f), "card_benefit_tracker"), androidx.compose.foundation.shape.g.b(16.0f), 0L, null, 10.0f, androidx.compose.runtime.internal.g.d(695360963, new f(kVar, arrayList, i3), i0Var2), i0Var2, 1769478, 28);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
                androidx.compose.ui.e eVar4 = androidx.compose.ui.b.n;
                i0 i0Var3 = (i0) mVar2;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    a0 a0VarI = in.swiggy.android.instamart_widgets.di.b.I(kVar.a());
                    long j2 = a0VarI != null ? a0VarI.f7017a : in.swiggy.android.composer.feature.deliveryInstructions.a.b;
                    n nVar = n.b;
                    u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    q qVarD = p.d(nVar, j2, u0Var);
                    androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar3, i0Var3, 0);
                    int iHashCode = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    q qVarD2 = j.d(i0Var3, qVarD);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function0);
                    } else {
                        i0Var3.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var3, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, function5);
                    if (kVar.b().size() == 1) {
                        i0Var3.j0(-1346478099);
                        q qVarE = n2.e(nVar, 1.0f);
                        com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                        q qVarG = androidx.compose.ui.layout.f0.g(androidx.compose.foundation.layout.k.n(qVarE, 16.0f, 16.0f, 16.0f, 2.0f), "horizontal_benefit_tracker_one_item");
                        androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar4, i0Var3, 48);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        q qVarD3 = j.d(i0Var3, qVarG);
                        i0Var3.n0();
                        eVar = eVar3;
                        if (i0Var3.S) {
                            i0Var3.l(function0);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, a0VarA2, function2);
                        androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
                        androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function1);
                        androidx.compose.runtime.j.r(i0Var3, qVarD3, function5);
                        Object obj3 = arrayList.get(0);
                        obj3.getClass();
                        d.c(null, (l) obj3, i0Var3, 0);
                        i0Var3.s(true);
                        i0Var3.s(false);
                        i0Var = i0Var3;
                        eVar2 = eVar4;
                    } else {
                        eVar = eVar3;
                        i0Var3.j0(-1345722009);
                        q qVarE2 = n2.e(nVar, 1.0f);
                        i0Var3.j0(1043118094);
                        d0 d0Var = (d0) i0Var3.k(e0.f44707a);
                        i0Var3.s(false);
                        d0Var.getClass();
                        q qVarG2 = androidx.compose.ui.layout.f0.g(androidx.compose.foundation.layout.k.k(qVarE2, 16.0f), "list_benefit_tracker");
                        eVar2 = eVar4;
                        h hVar = new h(arrayList.size() > 2 ? 20.0f : 40.0f, true, new b0(eVar2, 5));
                        boolean zI = i0Var3.i(arrayList);
                        Object objU = i0Var3.U();
                        if (zI || objU == androidx.compose.runtime.l.f6605a) {
                            objU = new x(4, arrayList);
                            i0Var3.t0(objU);
                        }
                        s.c(qVarG2, null, null, hVar, null, null, false, null, (Function1) objU, i0Var3, 0, 494);
                        i0Var = i0Var3;
                        i0Var.s(false);
                    }
                    if (kVar.c().isEmpty()) {
                        z = true;
                        i0Var.j0(-1349464267);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1344479870);
                        q qVarE3 = n2.e(nVar, 1.0f);
                        a0 a0VarI2 = in.swiggy.android.instamart_widgets.di.b.I(kVar.d());
                        q qVarD4 = p.d(qVarE3, a0VarI2 != null ? a0VarI2.f7017a : a0.f7007c, u0Var);
                        i0Var.j0(1043118094);
                        d0 d0Var2 = (d0) i0Var.k(e0.f44707a);
                        i0Var.s(false);
                        d0Var2.getClass();
                        q qVarG3 = androidx.compose.ui.layout.f0.g(androidx.compose.foundation.layout.k.o(qVarD4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "notes_list");
                        androidx.compose.foundation.layout.a0 a0VarA3 = z.a(dVar, eVar2, i0Var, 48);
                        int iHashCode3 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                        q qVarD5 = j.d(i0Var, qVarG3);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, a0VarA3, function2);
                        androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                        androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                        androidx.compose.runtime.j.r(i0Var, qVarD5, function5);
                        i0Var.j0(1596914416);
                        Iterator it = kVar.c().iterator();
                        int i4 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            String str = (String) next;
                            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                            q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
                            androidx.compose.ui.e eVar5 = eVar;
                            androidx.compose.foundation.layout.a0 a0VarA4 = z.a(dVar, eVar5, i0Var, 0);
                            int iHashCode4 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                            q qVarD6 = j.d(i0Var, qVarO);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function6 = androidx.compose.ui.node.f.b;
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function6);
                            } else {
                                i0Var.w0();
                            }
                            Function2 function7 = androidx.compose.ui.node.f.f7797g;
                            androidx.compose.runtime.j.r(i0Var, a0VarA4, function7);
                            Function2 function8 = androidx.compose.ui.node.f.f7796f;
                            androidx.compose.runtime.j.r(i0Var, kVarM4, function8);
                            Integer numValueOf2 = Integer.valueOf(iHashCode4);
                            Function2 function9 = androidx.compose.ui.node.f.f7800j;
                            androidx.compose.runtime.j.r(i0Var, numValueOf2, function9);
                            Function1 function10 = androidx.compose.ui.node.f.f7801k;
                            androidx.compose.runtime.j.q(i0Var, function10);
                            Function2 function11 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var, qVarD6, function11);
                            q qVarE4 = n2.e(nVar, 1.0f);
                            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                            q qVarO2 = androidx.compose.foundation.layout.k.o(qVarE4, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                            androidx.compose.foundation.layout.d dVar2 = dVar;
                            Iterator it2 = it;
                            i2 i2VarA = g2.a(new h(4.0f, true, new b0(eVar5, 5)), androidx.compose.ui.b.f6887j, i0Var, 54);
                            int iHashCode5 = Long.hashCode(i0Var.T);
                            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                            q qVarD7 = j.d(i0Var, qVarO2);
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function6);
                            } else {
                                i0Var.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var, i2VarA, function7);
                            androidx.compose.runtime.j.r(i0Var, kVarM5, function8);
                            androidx.activity.a.u(iHashCode5, i0Var, function9, i0Var, function10);
                            androidx.compose.runtime.j.r(i0Var, qVarD7, function11);
                            in.swiggy.android.dls.icon.compose.b bVar = t.f16117a;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_info_filled_16dp);
                                t.f16117a = bVar;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Info Icon", androidx.compose.ui.layout.f0.g(nVar, "notes_item_info_image"), IconColor.COLOR_POSITIVE, false, i0Var, 3504, 16);
                            if (i4 < kotlin.collections.a0.i(kVar.c())) {
                                i0Var.j0(35997002);
                                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                                i0Var.s(false);
                                f2 = 12.0f;
                            } else {
                                i0Var.j0(35998951);
                                i0Var.s(false);
                                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            com.facebook.internal.x.f(str, TextStyle.BODY3_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.ui.layout.f0.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7), "notes_item_info_text"), 0, null, 0, false, null, false, i0Var, 432, 1008);
                            i0Var.s(true);
                            if (i4 < kotlin.collections.a0.i(kVar.c())) {
                                i0Var.j0(1833272322);
                                in.swiggy.android.notificationkit.processors.b.b(null, 0L, null, i0Var, 0);
                                z2 = false;
                            } else {
                                z2 = false;
                                i0Var.j0(1825619321);
                            }
                            i0Var.s(z2);
                            i0Var.s(true);
                            it = it2;
                            eVar = eVar5;
                            dVar = dVar2;
                            i4 = i5;
                        }
                        z = true;
                        a1.x(i0Var, false, true, false);
                    }
                    i0Var.s(z);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }
}
