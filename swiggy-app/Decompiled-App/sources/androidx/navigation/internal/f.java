package androidx.navigation.internal;

import androidx.compose.ui.semantics.y;
import androidx.databinding.ObservableField;
import androidx.navigation.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.w;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.instamart.discovery.landing.compose.screen.b0;
import in.swiggy.android.instamart.discovery.landing.compose.screen.d0;
import in.swiggy.android.instamart.discovery.landing.compose.screen.t1;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.t;
import in.swiggy.android.widget.rig.compose.x;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.r;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11019a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11023f;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, boolean z, int i2) {
        this.f11019a = i2;
        this.f11020c = obj;
        this.f11021d = obj2;
        this.f11022e = obj3;
        this.f11023f = obj4;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        int i2 = this.f11019a;
        b0 b0Var = null;
        i = 0;
        int i3 = 0;
        boolean z = this.b;
        Object obj3 = this.f11023f;
        Object obj4 = this.f11022e;
        Object obj5 = this.f11021d;
        Object obj6 = this.f11020c;
        switch (i2) {
            case 0:
                l lVar = (l) obj;
                lVar.getClass();
                ((Ref$BooleanRef) obj6).f87424a = true;
                ((Ref$BooleanRef) obj5).f87424a = true;
                ((h) obj4).o(lVar, z, (r) obj3);
                return Unit.f87273a;
            case 1:
                String str = (String) obj4;
                Function0 function0 = (Function0) obj3;
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, (String) obj6);
                if (((in.swiggy.android.dls.compose.filterchip.dropdown.g) obj5).b && !z) {
                    y.e(b0Var2, str, new in.swiggy.android.composer.feature.voiceSearch.ui.f(15, function0));
                }
                return Unit.f87273a;
            case 2:
                Double d2 = (Double) obj6;
                MovComputationType movComputationType = (MovComputationType) obj5;
                k0 k0Var = (k0) obj4;
                String str2 = (String) obj3;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar.getClass();
                double dL = movComputationType == MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL ? aVar.l() : aVar.i0();
                if (d2 != null && d2.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && dL >= d2.doubleValue() && !in.swiggy.android.restaurantlistingpage.repeatitems.e.f62872e && !z && !k0Var.M2) {
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.f62872e = true;
                    k0Var.M2 = true;
                    double dDoubleValue = d2 != null ? d2.doubleValue() : 0.0d;
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) k0Var.w().get();
                    String strG0 = aVar.g0();
                    double dI0 = aVar.i0();
                    boolean z2 = dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("threshold_amount", String.valueOf(dDoubleValue));
                    linkedHashMap.put("cart_amount", String.valueOf(dI0));
                    linkedHashMap.put("is_extra_offer", String.valueOf(z2));
                    ((in.swiggy.android.analytics.interfaces.a) k0Var.w().get()).a(aVar2.v(9999, str2, "impression-offer-unlocked-nudge-halfcard", strG0, linkedHashMap));
                    k0.H(k0Var, true);
                }
                return Unit.f87273a;
            case 3:
                h0 h0Var = (h0) obj6;
                List list = (List) obj5;
                in.swiggy.android.widget.compose.factory.a aVar3 = (in.swiggy.android.widget.compose.factory.a) obj4;
                androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) obj3;
                androidx.compose.foundation.lazy.grid.h hVar = (androidx.compose.foundation.lazy.grid.h) obj;
                hVar.getClass();
                boolean z3 = this.b;
                if (h0Var != null) {
                    b0 b0Var3 = (b0) CollectionsKt.firstOrNull(list);
                    if (b0Var3 != null && b0Var3.f53632a == h0Var) {
                        b0Var = b0Var3;
                    }
                    String strK = b0Var != null ? b0Var.b : w.k("masthead_", h0Var.f69900m);
                    if (b0Var == null || (obj2 = b0Var.f53632a.n) == null) {
                        obj2 = h0Var.n;
                    }
                    androidx.compose.foundation.lazy.grid.h.m(hVar, strK, obj2, new androidx.compose.runtime.internal.f(new in.swiggy.address.searchLocation.ui.d(h0Var, aVar3, yVar, z3), true, -933896194));
                }
                t1.h(hVar, list, aVar3, yVar, z3, 1);
                return Unit.f87273a;
            case 4:
                androidx.compose.foundation.lazy.grid.h hVar2 = (androidx.compose.foundation.lazy.grid.h) obj;
                hVar2.getClass();
                t1.h(hVar2, (List) obj6, (in.swiggy.android.widget.compose.factory.a) obj5, (androidx.compose.foundation.lazy.grid.y) obj4, this.b, 0);
                if (((in.swiggy.android.instamart.discovery.landing.compose.screen.d) obj3).f53650f) {
                    androidx.compose.foundation.lazy.grid.h.m(hVar2, "category-listing-in-list-product-shimmer", "category-listing-in-list-product-shimmer", d0.b);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar = (in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e) obj6;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) obj5;
                LynxData lynxData = (LynxData) obj4;
                String str3 = (String) obj3;
                int iIntValue = ((Integer) obj).intValue();
                ObservableField observableField = eVar.q;
                if (iIntValue == 0 || (eVar.Y3() && eVar.y)) {
                    i3 = 8;
                }
                observableField.f(Integer.valueOf(i3));
                linkedHashMap2.put("hideBackButton", String.valueOf(eVar.w));
                linkedHashMap2.put("isQuicks", String.valueOf(eVar.z));
                eVar.G = lynxData.getPluginSet();
                if (linkedHashMap2.containsKey("x-web-checkout-flow")) {
                    String.valueOf(linkedHashMap2.get("x-web-checkout-flow"));
                }
                if (z) {
                    eVar.n.clear();
                    eVar.f66003l.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.swiggylynx.ui.fragment.eventhandler.a(new in.swiggy.android.referral.y(7, eVar, str3, linkedHashMap2))));
                } else {
                    eVar.e4(str3, true, linkedHashMap2, true, null);
                    if (eVar.f66001j == null) {
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    }
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.h hVar3 = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.h) obj5;
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.i iVar = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.i) obj3;
                t tVar = (t) obj;
                tVar.getClass();
                in.swiggy.android.imshoppinglist.databinding.f fVar = (in.swiggy.android.imshoppinglist.databinding.f) ((androidx.constraintlayout.core.motion.utils.f) obj6).f9036i;
                boolean zQ = ((in.swiggy.android.widget.horizontal.menu.item.compose.factory.j) obj4).b.q();
                ListBuilder listBuilderB = z.b();
                if (hVar3.f73152a && !tVar.f73226a) {
                    listBuilderB.add("menu tags");
                }
                if (hVar3.b && !tVar.b) {
                    listBuilderB.add("offer data");
                }
                if (hVar3.f73153c && !tVar.f73227c) {
                    listBuilderB.add("badge data");
                }
                if (hVar3.f73154d && !tVar.f73228d) {
                    listBuilderB.add("meta_info_data");
                }
                ListBuilder listBuilderA = z.a(listBuilderB);
                if (!listBuilderA.isEmpty() && zQ && z) {
                    ((in.swiggy.android.apputils.usecase.d) fVar.b).a(new in.swiggy.android.apputils.usecase.b(iVar.f73155a, iVar.b, iVar.f73156c, iVar.f73157d, iVar.f73158e, listBuilderA, iVar.f73159f, "HorizontalMenuItemViewModel"));
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.i iVar2 = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.i) obj5;
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.j jVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.j) obj3;
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.r rVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.r) obj;
                rVar.getClass();
                in.swiggy.android.dochatbot.databinding.b bVar = (in.swiggy.android.dochatbot.databinding.b) ((androidx.constraintlayout.core.motion.utils.f) obj6).f9036i;
                boolean zQ2 = ((in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.k) obj4).b.q();
                ListBuilder listBuilderB2 = z.b();
                if (iVar2.f73284a && !rVar.f73349a) {
                    listBuilderB2.add("menu tags");
                }
                if (iVar2.b && !rVar.b) {
                    listBuilderB2.add("offer data");
                }
                if (iVar2.f73285c && !rVar.f73350c) {
                    listBuilderB2.add("badge data");
                }
                if (iVar2.f73286d && !rVar.f73351d) {
                    listBuilderB2.add("meta_info_data");
                }
                ListBuilder listBuilderA2 = z.a(listBuilderB2);
                if (!listBuilderA2.isEmpty() && zQ2 && z) {
                    ((in.swiggy.android.apputils.usecase.d) bVar.b).a(new in.swiggy.android.apputils.usecase.b(jVar.f73287a, jVar.b, jVar.f73288c, jVar.f73289d, jVar.f73290e, listBuilderA2, jVar.f73291f, "HorizontalMenuItemViewModel"));
                }
                return Unit.f87273a;
            default:
                List list2 = (List) obj6;
                androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj;
                lVar2.getClass();
                lVar2.n(list2.size(), new x(4, list2, new in.swiggy.android.widget.grid.open.item.v4.compose.a(24)), new in.swiggy.address.ui.editaddressV2.j(list2, 24), new androidx.compose.runtime.internal.f(new in.swiggy.android.widget.stacked.widget.compose.r(list2, (String) obj5, (Function1) obj4, (Function1) obj3, this.b), true, 2039820996));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, boolean z, Object obj4, int i2) {
        this.f11019a = i2;
        this.f11020c = obj;
        this.f11021d = obj2;
        this.f11022e = obj3;
        this.b = z;
        this.f11023f = obj4;
    }

    public /* synthetic */ f(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i2) {
        this.f11019a = i2;
        this.f11020c = obj;
        this.f11021d = obj2;
        this.b = z;
        this.f11022e = obj3;
        this.f11023f = obj4;
    }
}
