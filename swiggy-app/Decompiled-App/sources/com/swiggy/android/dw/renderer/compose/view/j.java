package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.i0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.unit.LayoutDirection;
import com.swiggy.android.dw.schema.model.v2.a1;
import in.swiggy.android.compose.screen.host.CornerRadius;
import in.swiggy.android.compose.screen.host.Header;
import in.swiggy.android.compose.screen.host.ThemeItemStyle;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.widget.grid.dish.first.compose.kit.c0;
import in.swiggy.android.widget.grid.dish.first.compose.l0;
import in.swiggy.android.widget.grid.dish.first.compose.s0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25617a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f25621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f25622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f25623h;

    public /* synthetic */ j(in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i2) {
        this.f25617a = 9;
        this.f25618c = kVar;
        this.b = qVar;
        this.f25619d = function0;
        this.f25620e = function1;
        this.f25621f = function2;
        this.f25622g = function3;
        this.f25623h = function4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.ui.q qVarC;
        boolean z;
        int i2 = this.f25617a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        Object obj3 = this.f25623h;
        Object obj4 = this.f25622g;
        Object obj5 = this.f25621f;
        Object obj6 = this.f25620e;
        Object obj7 = this.f25619d;
        Object obj8 = this.f25618c;
        Object obj9 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj9;
                a1 a1Var = (a1) obj8;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj7;
                androidx.compose.ui.g gVar = (androidx.compose.ui.g) obj6;
                com.swiggy.android.dw.renderer.compose.theme.typography.a aVar = (com.swiggy.android.dw.renderer.compose.theme.typography.a) obj5;
                com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) obj4;
                androidx.compose.ui.text.style.k kVar = (androidx.compose.ui.text.style.k) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    List list = a1Var.o;
                    Integer num = a1Var.f25996g;
                    boolean zIsEmpty = list.isEmpty();
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                    if (zIsEmpty) {
                        i0Var.j0(-737986521);
                        String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var.f25993d);
                        if (strM == null) {
                            strM = "";
                        }
                        if (a1Var.f26002m) {
                            strM = strM.toUpperCase(Locale.ROOT);
                            strM.getClass();
                        }
                        String str = strM;
                        androidx.compose.ui.q qVarA = wVar.a(nVar, gVar);
                        int i3 = 1;
                        boolean z2 = !((((b1) ref$ObjectRef.f87429a).b.f8385c & 1095216660480L) == 0);
                        if (aVar != null) {
                            qVarA = f0.f(qVarA, new androidx.compose.foundation.text.selection.h(aVar, z2, i3));
                        }
                        androidx.compose.ui.q qVar2 = qVarA;
                        long jB = in.swiggy.android.notificationkit.processors.b.B(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.p(a1Var.f25994e));
                        int iIntValue2 = num != null ? num.intValue() : Integer.MAX_VALUE;
                        Integer num2 = a1Var.f25997h;
                        androidx.compose.material3.l.a(str, qVar2, jB, 0L, 0L, kVar, 0L, a1Var.f26001l ? 2 : 1, false, iIntValue2, kotlin.ranges.r.d(num2 != null ? num2.intValue() : 1, 1, num != null ? num.intValue() : Integer.MAX_VALUE), a.g((b1) ref$ObjectRef.f87429a, i0Var), i0Var, 0, 0, 77304);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-738557510);
                        b1 b1Var = (b1) ref$ObjectRef.f87429a;
                        androidx.compose.ui.q qVarA2 = wVar.a(nVar, gVar);
                        int i4 = 1;
                        boolean z3 = !((((b1) ref$ObjectRef.f87429a).b.f8385c & 1095216660480L) == 0);
                        if (aVar != null) {
                            qVarA2 = f0.f(qVarA2, new androidx.compose.foundation.text.selection.h(aVar, z3, i4));
                        }
                        a.a(a1Var, hVar, b1Var, kVar, qVarA2, i0Var, 24576);
                        i0Var.s(false);
                    }
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.p((Header) obj9, (ArrayList) obj8, (String) obj7, (ThemeItemStyle) obj6, (CornerRadius) obj5, (in.swiggy.android.dls.imageloading.h) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.orders.ui.k.d((in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a) obj8, (d0) obj7, (Function1) obj6, (Function0) obj5, (Function1) obj4, (androidx.compose.foundation.lazy.staggeredgrid.t) obj3, (androidx.compose.ui.q) obj9, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.common.generictextfield.b.a((androidx.compose.ui.q) obj9, (in.swiggy.android.composer.common.generictextfield.data.a) obj8, (in.swiggy.android.dls.compose.inputfield.model.p) obj7, (Function1) obj6, (Function1) obj5, (Function1) obj4, (kotlin.jvm.functions.e) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1572871));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rig.h.k((in.swiggy.android.feature.userConsent.ui.c) obj9, (Function0) obj8, (Function1) obj7, (Function1) obj6, (Function0) obj5, (Function0) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 5:
                ThemeType themeType = (ThemeType) obj9;
                ArrayList arrayList = (ArrayList) obj8;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) obj7;
                Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) obj6;
                Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) obj5;
                Ref$ObjectRef ref$ObjectRef5 = (Ref$ObjectRef) obj4;
                AddressFragment addressFragment = (AddressFragment) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i5 = AddressFragment.C0;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.runtime.j.a(in.swiggy.android.composer.common.s.f37745a.a(themeType), androidx.compose.runtime.internal.g.d(-934490936, new in.swiggy.address.formV2.ui.f(arrayList, ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef4, ref$ObjectRef5, addressFragment, 8), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.J((in.swiggy.android.widget.dish.compose.kit.a0) obj9, (Function0) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            case 7:
                ((Integer) obj2).getClass();
                l0.c((in.swiggy.android.widget.grid.dish.first.compose.kit.z) obj9, (in.swiggy.android.dls.imageloading.a) obj8, (androidx.compose.foundation.interaction.l) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
            case 8:
                ((Integer) obj2).getClass();
                s0.d((c0) obj9, (in.swiggy.android.dls.imageloading.a) obj8, (androidx.compose.foundation.interaction.l) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.n((in.swiggy.android.widget.menu.combo.item.compose.kit.k) obj8, (androidx.compose.ui.q) obj9, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.p.g((in.swiggy.android.widget.menu.filter.badge.compose.kit.l) obj9, (in.swiggy.android.widget.menu.filter.badge.compose.kit.t) obj8, (in.swiggy.android.dls.imageloading.a) obj7, (Function1) obj6, (Function0) obj5, (Function1) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                in.swiggy.android.widget.searchsuggestion.itemnew.compose.l lVar = (in.swiggy.android.widget.searchsuggestion.itemnew.compose.l) obj9;
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) obj8;
                Function0 function1 = (Function0) obj7;
                String str2 = (String) obj6;
                String str3 = (String) obj5;
                LayoutDirection layoutDirection = (LayoutDirection) obj4;
                String str4 = (String) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.widget.searchsuggestion.itemnew.compose.b bVar = lVar.f78225k;
                    int i6 = bVar.b;
                    List list2 = bVar.f78174a;
                    if (i6 < 0) {
                        i6 = 0;
                    }
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(i6);
                    if (list2.isEmpty()) {
                        qVarC = nVar;
                    } else {
                        List list3 = list2;
                        ArrayList arrayList2 = new ArrayList(b0.q(list3, 10));
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Number) it.next()).intValue())));
                        }
                        qVarC = androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.z(arrayList2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), fVarB, 4);
                    }
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(n2.e(nVar, 1.0f).then(qVarC), lVar2, null, false, null, null, function1, 28);
                    boolean zG = i0Var3.g(str2) | i0Var3.g(str3) | i0Var3.g(function1);
                    Object objU = i0Var3.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.search.navigation.tabs.compose.h(3, str2, str3, function1);
                        i0Var3.t0(objU);
                    }
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU), "container");
                    in.swiggy.android.widget.searchsuggestion.itemnew.compose.g gVar2 = bVar.f78175c;
                    float f2 = gVar2.f78205a;
                    if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f2 = 0.0f;
                    }
                    float f3 = gVar2.b;
                    if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f3 = 0.0f;
                    }
                    float f4 = gVar2.f78206c;
                    if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f4 = 0.0f;
                    }
                    float f5 = gVar2.f78207d;
                    if (f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f5 = 0.0f;
                    }
                    androidx.compose.ui.q qVarI2 = n2.i(65.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.d(qVarJ, f2, f3, f4, f5));
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarI2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function2);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.p(lVar.f78219e, i0Var3, 0);
                    androidx.compose.runtime.j.a(i1.n.a(layoutDirection), androidx.compose.runtime.internal.g.d(1100265343, new in.swiggy.android.widget.restaurant.collection.header.compose.a(19, lVar, str4), i0Var3), i0Var3, 56);
                    in.swiggy.android.widget.searchsuggestion.itemnew.compose.e eVar = lVar.f78220f;
                    if (eVar == null) {
                        i0Var3.j0(-1181692868);
                        z = false;
                    } else {
                        z = false;
                        i0Var3.j0(-1181692867);
                        in.swiggy.android.widget.grid.rxcards.view.di.b.n(eVar, i0Var3, 0);
                    }
                    i0Var3.s(z);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a aVar, d0 d0Var, Function1 function1, Function0 function0, Function1 function2, androidx.compose.foundation.lazy.staggeredgrid.t tVar, androidx.compose.ui.q qVar, int i2) {
        this.f25617a = 2;
        this.f25618c = aVar;
        this.f25619d = d0Var;
        this.f25620e = function1;
        this.f25621f = function0;
        this.f25622g = function2;
        this.f25623h = tVar;
        this.b = qVar;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i2) {
        this.f25617a = i2;
        this.b = obj;
        this.f25618c = obj2;
        this.f25619d = obj3;
        this.f25620e = obj4;
        this.f25621f = obj5;
        this.f25622g = obj6;
        this.f25623h = obj7;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, kotlin.f fVar, int i2, int i3) {
        this.f25617a = i3;
        this.b = obj;
        this.f25618c = obj2;
        this.f25619d = obj3;
        this.f25620e = obj4;
        this.f25621f = obj5;
        this.f25622g = obj6;
        this.f25623h = fVar;
    }
}
