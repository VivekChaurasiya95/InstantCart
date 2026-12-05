package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class m5 implements in.swiggy.android.repositories.cart.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f35228a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.croutonFramework.a f35229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f35230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f35231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dagger.h7 f35232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f35233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i3 f35234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f35235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.feature.landing.a f35236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f35237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.reactivex.disposables.a f35238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashSet f35239m;
    public ICartService n;
    public final kotlinx.coroutines.flow.q0 o;
    public final kotlinx.coroutines.flow.e0 p;
    public boolean q;
    public boolean r;

    public m5(ICartServiceProvider iCartServiceProvider, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.croutonFramework.a aVar, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.dagger.h7 h7Var, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.apputils.f fVar, SharedPreferences sharedPreferences, i3 i3Var, String str, in.swiggy.android.feature.landing.a aVar3, IFeatureFlags iFeatureFlags) {
        iCartServiceProvider.getClass();
        kVar.getClass();
        aVar.getClass();
        bVar.getClass();
        iVar.getClass();
        jVar.getClass();
        h7Var.getClass();
        aVar2.getClass();
        fVar.getClass();
        sharedPreferences.getClass();
        i3Var.getClass();
        str.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        this.f35228a = iCartServiceProvider;
        this.b = kVar;
        this.f35229c = aVar;
        this.f35230d = iVar;
        this.f35231e = jVar;
        this.f35232f = h7Var;
        this.f35233g = aVar2;
        this.f35234h = i3Var;
        this.f35235i = str;
        this.f35236j = aVar3;
        this.f35237k = iFeatureFlags;
        io.reactivex.disposables.a aVar4 = new io.reactivex.disposables.a();
        this.f35238l = aVar4;
        this.f35239m = new LinkedHashSet();
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new j5(false, null, "", false, null));
        this.o = q0VarA;
        this.p = kotlinx.coroutines.flow.i.d(q0VarA);
        aVar4.b(iCartServiceProvider.subscribeActiveCartServiceChanges().l(new x0(new l5(this, 0), 3), new x0(new l5(this, 1), 4)));
        f();
    }

    public final void a() {
        this.f35233g.k(new in.swiggy.android.analytics.attribution.b(this.f35235i, "cart_crouton", (String) null, "cart_crouton", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, this.f35235i, null, null, null, null, null, null, null, null, 16351), 36));
    }

    public final ICartService b() {
        String str = this.f35234h.B;
        if (str == null) {
            str = "";
        }
        return this.f35228a.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    public final void c(String str, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, boolean z) {
        String strG0 = aVar.g0();
        String strValueOf = String.valueOf(aVar.N());
        strValueOf.getClass();
        in.swiggy.android.analytics.gtm.c cVarV = this.f35233g.v(9999, this.f35235i, str, strG0, androidx.compose.ui.unit.a.q("category", in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.o0.b(new Pair("PH", strValueOf)))));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f35233g;
        if (z) {
            aVar2.d(cVarV);
        } else {
            aVar2.a(cVarV);
        }
    }

    public final void d(String str, String str2, String str3, boolean z) {
        in.swiggy.android.analytics.gtm.c cVarF = this.f35233g.f(9999, this.f35235i, str, str2, str3);
        in.swiggy.android.analytics.interfaces.a aVar = this.f35233g;
        if (z) {
            aVar.a(cVarF);
        } else {
            aVar.d(cVarF);
        }
    }

    public final void e() {
        kotlinx.coroutines.flow.q0 q0Var = this.o;
        if (((j5) q0Var.getValue()).f35104e == null) {
            return;
        }
        j5 j5VarA = j5.a((j5) q0Var.getValue(), false, null, null, false, null, 15);
        q0Var.getClass();
        q0Var.l(null, j5VarA);
    }

    public final void f() {
        Object next;
        double dF;
        MenuItem menuItemM;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = this.f35228a.getActiveCartServices().iterator();
        while (it.hasNext()) {
            linkedHashSet.add((ICartService) it.next());
        }
        linkedHashSet.add(b());
        List listE0 = CollectionsKt.E0(linkedHashSet);
        List<ICartService> list = listE0;
        ArrayList<ICartService> arrayList = new ArrayList();
        LinkedHashSet linkedHashSet2 = this.f35239m;
        for (Object obj : linkedHashSet2) {
            if (!list.contains((ICartService) obj)) {
                arrayList.add(obj);
            }
        }
        for (ICartService iCartService : arrayList) {
            iCartService.removeOnCartChangedListener(this);
            linkedHashSet2.remove(iCartService);
        }
        for (ICartService iCartService2 : list) {
            if (linkedHashSet2.add(iCartService2)) {
                iCartService2.setOnCartChangedListener(this);
            }
        }
        Iterator it2 = listE0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) next).getCart();
            if (cart != null && !cart.isEmpty() && cart.u() == com.facebook.appevents.f.b) {
                break;
            }
        }
        ICartService iCartService3 = (ICartService) next;
        this.n = iCartService3;
        final in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService3 != null ? iCartService3.getCart() : null;
        kotlinx.coroutines.flow.q0 q0Var = this.o;
        if (iCartService3 == null || cart2 == null || !this.q || this.r || cart2.isEmpty() || cart2.u() != com.facebook.appevents.f.b) {
            j5 j5VarA = j5.a((j5) q0Var.getValue(), false, null, null, false, null, 28);
            q0Var.getClass();
            q0Var.l(null, j5VarA);
            return;
        }
        int i2 = in.swiggy.android.compose.landing.collection.b.cart_item_count;
        int iS = cart2.S();
        Object[] objArr = {Integer.valueOf(cart2.S())};
        in.swiggy.android.mvvm.services.k kVar = this.b;
        String strG = kVar.g(objArr, i2, iS);
        if (Intrinsics.e(iCartService3.getIsFromReorder(), Boolean.TRUE)) {
            ArrayList arrayListB = cart2.B();
            ArrayList<MenuItemInCart> arrayList2 = new ArrayList();
            for (Object obj2 : arrayListB) {
                MenuItemInCart menuItemInCart = (MenuItemInCart) obj2;
                if (menuItemInCart != null && (menuItemM = menuItemInCart.m()) != null && !menuItemM.z()) {
                    arrayList2.add(obj2);
                }
            }
            dF = 0.0d;
            for (MenuItemInCart menuItemInCart2 : arrayList2) {
                if (menuItemInCart2 == null) {
                    defpackage.e.f("Required value was null.");
                    return;
                }
                dF += (menuItemInCart2.m().x() && menuItemInCart2.m().variantsV2PriceInRupees == null) ? menuItemInCart2.f() : menuItemInCart2.e();
            }
        } else {
            dF = cart2.i0();
        }
        Double dValueOf = Double.valueOf(dF);
        if (dF <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            dValueOf = null;
        }
        String strQ = dValueOf != null ? in.swiggy.android.dish.dishviewmodels.s.q(dValueOf.doubleValue()) : null;
        if (strQ == null) {
            strQ = "";
        }
        List listJ = kotlin.collections.a0.j(strG, strQ);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listJ) {
            if (!StringsKt.T((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList3, defpackage.w.D(" ", kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_line_separator), " "), null, null, null, 62);
        String strF0 = cart2.f0();
        String str = strF0 == null ? "" : strF0;
        String string = kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_food_cart_subtitle_text);
        String strF = cart2.f();
        if (strF == null) {
            strF = "";
        }
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, in.swiggy.android.commonsui.utils.dls.j.b(this.f35231e, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f35230d, com.bumptech.glide.d.Q(), false, null, false, 30));
        int iQ = com.bumptech.glide.d.Q();
        in.swiggy.dls.componentkit.basecrouton.models.v vVar = in.swiggy.dls.componentkit.basecrouton.models.v.f80159c;
        String string2 = (cart2.N() && in.swiggy.android.apputils.g0.f(this.f35237k)) ? kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_pocket_hero_offer_text) : null;
        String string3 = kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_food_cart_checkout_text);
        final int i3 = 0;
        Function0 function0 = new Function0(this) { // from class: in.swiggy.android.compose.screen.host.k5
            public final /* synthetic */ m5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Pair pair;
                FlowContext flowContextT;
                int i4 = i3;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = cart2;
                m5 m5Var = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.dagger.h7 h7Var = m5Var.f35232f;
                        String strF1 = aVar.f0();
                        String str2 = strF1 == null ? "" : strF1;
                        String strG0 = aVar.g0();
                        strG0.getClass();
                        l5 l5Var = new l5(m5Var, 2);
                        l5 l5Var2 = new l5(m5Var, 3);
                        t7 t7Var = new t7(6, m5Var, aVar);
                        h7Var.getClass();
                        in.swiggy.android.listingkit.interfaces.k.v(h7Var.f39728e, "clear_cart_popup", null, kotlin.collections.p0.e(new Pair("clear_cart_callback", new in.swiggy.android.dagger.g7(str2, l5Var, strG0, l5Var2, t7Var, 0))), 2);
                        m5Var.c("click-delete-cart", aVar, true);
                        break;
                    case 1:
                        m5Var.a();
                        in.swiggy.android.dagger.h7 h7Var2 = m5Var.f35232f;
                        String strG1 = aVar.g0();
                        strG1.getClass();
                        boolean zG = aVar.G();
                        String str3 = m5Var.f35235i;
                        i3 i3Var = m5Var.f35234h;
                        long j2 = i3Var.G;
                        FlowContext flowContext = i3Var.F;
                        h7Var2.getClass();
                        str3.getClass();
                        in.swiggy.android.menupage.d.e(h7Var2.f39725a, h7Var2.b, strG1, Boolean.valueOf(zG), str3, null, null, null, null, j2, flowContext, h7Var2.f39726c.L, 40);
                        m5Var.c("click-view-full-menu", aVar, true);
                        break;
                    default:
                        in.swiggy.android.dagger.h7 h7Var3 = m5Var.f35232f;
                        m5Var.a();
                        i3 i3Var2 = m5Var.f35234h;
                        HashMap mapE = kotlin.collections.p0.e(new Pair("cartSource", ""), new Pair("cartEntry", ""));
                        String str4 = m5Var.f35235i;
                        if (Intrinsics.e(str4, CTAData.TYPE_FAVORITES)) {
                            pair = new Pair("Favourites_Accounts", "Favourites_Accounts");
                        } else if (Intrinsics.e(str4, "collection-hidden")) {
                            pair = new Pair("Collection_Hidden_Accounts", "Collection_Hidden_Accounts");
                        } else {
                            String str5 = i3Var2.f35035e;
                            pair = new Pair(str5 == null ? "" : str5, str5 != null ? str5 : "");
                        }
                        String str6 = (String) pair.f87263a;
                        String str7 = (String) pair.b;
                        if (!StringsKt.T(str6)) {
                            mapE.put("cartSource", str6);
                        }
                        if (!StringsKt.T(str7)) {
                            mapE.put("cartEntry", str7);
                        }
                        if (i3Var2.F != null && (flowContextT = aVar.T()) != null) {
                            mapE.put("flowContext", flowContextT);
                        }
                        h7Var3.b();
                        long j3 = i3Var2.G;
                        if (j3 > 0) {
                            in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO = aVar.o();
                            if ((m0VarO != null ? m0VarO.occasionDate : 0L) > 0) {
                                aVar.h(in.swiggy.android.tejas.oldapi.models.cart.m0.a(aVar.o(), j3));
                            }
                        }
                        h7Var3.c(mapE);
                        m5Var.c("click-checkout-cart", aVar, true);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 1;
        Function0 function1 = new Function0(this) { // from class: in.swiggy.android.compose.screen.host.k5
            public final /* synthetic */ m5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Pair pair;
                FlowContext flowContextT;
                int i5 = i4;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = cart2;
                m5 m5Var = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.dagger.h7 h7Var = m5Var.f35232f;
                        String strF1 = aVar.f0();
                        String str2 = strF1 == null ? "" : strF1;
                        String strG0 = aVar.g0();
                        strG0.getClass();
                        l5 l5Var = new l5(m5Var, 2);
                        l5 l5Var2 = new l5(m5Var, 3);
                        t7 t7Var = new t7(6, m5Var, aVar);
                        h7Var.getClass();
                        in.swiggy.android.listingkit.interfaces.k.v(h7Var.f39728e, "clear_cart_popup", null, kotlin.collections.p0.e(new Pair("clear_cart_callback", new in.swiggy.android.dagger.g7(str2, l5Var, strG0, l5Var2, t7Var, 0))), 2);
                        m5Var.c("click-delete-cart", aVar, true);
                        break;
                    case 1:
                        m5Var.a();
                        in.swiggy.android.dagger.h7 h7Var2 = m5Var.f35232f;
                        String strG1 = aVar.g0();
                        strG1.getClass();
                        boolean zG = aVar.G();
                        String str3 = m5Var.f35235i;
                        i3 i3Var = m5Var.f35234h;
                        long j2 = i3Var.G;
                        FlowContext flowContext = i3Var.F;
                        h7Var2.getClass();
                        str3.getClass();
                        in.swiggy.android.menupage.d.e(h7Var2.f39725a, h7Var2.b, strG1, Boolean.valueOf(zG), str3, null, null, null, null, j2, flowContext, h7Var2.f39726c.L, 40);
                        m5Var.c("click-view-full-menu", aVar, true);
                        break;
                    default:
                        in.swiggy.android.dagger.h7 h7Var3 = m5Var.f35232f;
                        m5Var.a();
                        i3 i3Var2 = m5Var.f35234h;
                        HashMap mapE = kotlin.collections.p0.e(new Pair("cartSource", ""), new Pair("cartEntry", ""));
                        String str4 = m5Var.f35235i;
                        if (Intrinsics.e(str4, CTAData.TYPE_FAVORITES)) {
                            pair = new Pair("Favourites_Accounts", "Favourites_Accounts");
                        } else if (Intrinsics.e(str4, "collection-hidden")) {
                            pair = new Pair("Collection_Hidden_Accounts", "Collection_Hidden_Accounts");
                        } else {
                            String str5 = i3Var2.f35035e;
                            pair = new Pair(str5 == null ? "" : str5, str5 != null ? str5 : "");
                        }
                        String str6 = (String) pair.f87263a;
                        String str7 = (String) pair.b;
                        if (!StringsKt.T(str6)) {
                            mapE.put("cartSource", str6);
                        }
                        if (!StringsKt.T(str7)) {
                            mapE.put("cartEntry", str7);
                        }
                        if (i3Var2.F != null && (flowContextT = aVar.T()) != null) {
                            mapE.put("flowContext", flowContextT);
                        }
                        h7Var3.b();
                        long j3 = i3Var2.G;
                        if (j3 > 0) {
                            in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO = aVar.o();
                            if ((m0VarO != null ? m0VarO.occasionDate : 0L) > 0) {
                                aVar.h(in.swiggy.android.tejas.oldapi.models.cart.m0.a(aVar.o(), j3));
                            }
                        }
                        h7Var3.c(mapE);
                        m5Var.c("click-checkout-cart", aVar, true);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i5 = 2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA = this.f35229c.a(new in.swiggy.dls.componentkit.basecrouton.models.m(str, string, vVar, function0, function1, new Function0(this) { // from class: in.swiggy.android.compose.screen.host.k5
            public final /* synthetic */ m5 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Pair pair;
                FlowContext flowContextT;
                int i6 = i5;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = cart2;
                m5 m5Var = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.dagger.h7 h7Var = m5Var.f35232f;
                        String strF1 = aVar.f0();
                        String str2 = strF1 == null ? "" : strF1;
                        String strG0 = aVar.g0();
                        strG0.getClass();
                        l5 l5Var = new l5(m5Var, 2);
                        l5 l5Var2 = new l5(m5Var, 3);
                        t7 t7Var = new t7(6, m5Var, aVar);
                        h7Var.getClass();
                        in.swiggy.android.listingkit.interfaces.k.v(h7Var.f39728e, "clear_cart_popup", null, kotlin.collections.p0.e(new Pair("clear_cart_callback", new in.swiggy.android.dagger.g7(str2, l5Var, strG0, l5Var2, t7Var, 0))), 2);
                        m5Var.c("click-delete-cart", aVar, true);
                        break;
                    case 1:
                        m5Var.a();
                        in.swiggy.android.dagger.h7 h7Var2 = m5Var.f35232f;
                        String strG1 = aVar.g0();
                        strG1.getClass();
                        boolean zG = aVar.G();
                        String str3 = m5Var.f35235i;
                        i3 i3Var = m5Var.f35234h;
                        long j2 = i3Var.G;
                        FlowContext flowContext = i3Var.F;
                        h7Var2.getClass();
                        str3.getClass();
                        in.swiggy.android.menupage.d.e(h7Var2.f39725a, h7Var2.b, strG1, Boolean.valueOf(zG), str3, null, null, null, null, j2, flowContext, h7Var2.f39726c.L, 40);
                        m5Var.c("click-view-full-menu", aVar, true);
                        break;
                    default:
                        in.swiggy.android.dagger.h7 h7Var3 = m5Var.f35232f;
                        m5Var.a();
                        i3 i3Var2 = m5Var.f35234h;
                        HashMap mapE = kotlin.collections.p0.e(new Pair("cartSource", ""), new Pair("cartEntry", ""));
                        String str4 = m5Var.f35235i;
                        if (Intrinsics.e(str4, CTAData.TYPE_FAVORITES)) {
                            pair = new Pair("Favourites_Accounts", "Favourites_Accounts");
                        } else if (Intrinsics.e(str4, "collection-hidden")) {
                            pair = new Pair("Collection_Hidden_Accounts", "Collection_Hidden_Accounts");
                        } else {
                            String str5 = i3Var2.f35035e;
                            pair = new Pair(str5 == null ? "" : str5, str5 != null ? str5 : "");
                        }
                        String str6 = (String) pair.f87263a;
                        String str7 = (String) pair.b;
                        if (!StringsKt.T(str6)) {
                            mapE.put("cartSource", str6);
                        }
                        if (!StringsKt.T(str7)) {
                            mapE.put("cartEntry", str7);
                        }
                        if (i3Var2.F != null && (flowContextT = aVar.T()) != null) {
                            mapE.put("flowContext", flowContextT);
                        }
                        h7Var3.b();
                        long j3 = i3Var2.G;
                        if (j3 > 0) {
                            in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO = aVar.o();
                            if ((m0VarO != null ? m0VarO.occasionDate : 0L) > 0) {
                                aVar.h(in.swiggy.android.tejas.oldapi.models.cart.m0.a(aVar.o(), j3));
                            }
                        }
                        h7Var3.c(mapE);
                        m5Var.c("click-checkout-cart", aVar, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, eVar, Integer.valueOf(iQ), string2, strB0, string3));
        j5 j5Var = (j5) q0Var.getValue();
        boolean z = iVarA != null;
        int i6 = in.swiggy.android.compose.landing.collection.c.cart_crouton_accessibility;
        String strF1 = cart2.f0();
        j5 j5VarA2 = j5.a(j5Var, z, iVarA, kVar.d(i6, strG, strF1 != null ? strF1 : "", strQ), false, null, 16);
        q0Var.getClass();
        q0Var.l(null, j5VarA2);
        if (iVarA != null) {
            c("impression-cart", cart2, false);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        f();
    }
}
