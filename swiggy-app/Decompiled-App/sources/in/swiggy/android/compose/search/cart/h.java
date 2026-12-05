package in.swiggy.android.compose.search.cart;

import androidx.navigation.p0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.w;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dagger.aa;
import in.swiggy.android.dagger.g7;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.dls.componentkit.basecrouton.models.m;
import in.swiggy.dls.componentkit.basecrouton.models.v;
import in.swiggy.dls.componentkit.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements in.swiggy.android.repositories.cart.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f36030a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.croutonFramework.a f36031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f36032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f36033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aa f36034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f36035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f36036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f36037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f36038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.disposables.a f36039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashSet f36040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f36041m;
    public boolean n;
    public String o;

    public h(ICartServiceProvider iCartServiceProvider, k kVar, in.swiggy.android.croutonFramework.a aVar, i iVar, j jVar, aa aaVar, in.swiggy.android.analytics.interfaces.a aVar2, IFeatureFlags iFeatureFlags) {
        iCartServiceProvider.getClass();
        kVar.getClass();
        aVar.getClass();
        iVar.getClass();
        jVar.getClass();
        aaVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f36030a = iCartServiceProvider;
        this.b = kVar;
        this.f36031c = aVar;
        this.f36032d = iVar;
        this.f36033e = jVar;
        this.f36034f = aaVar;
        this.f36035g = aVar2;
        this.f36036h = iFeatureFlags;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new e(false, (in.swiggy.dls.componentkit.basecrouton.models.i) null, (String) null, 15));
        this.f36037i = q0VarA;
        this.f36038j = kotlinx.coroutines.flow.i.d(q0VarA);
        io.reactivex.disposables.a aVar3 = new io.reactivex.disposables.a();
        this.f36039k = aVar3;
        this.f36040l = new LinkedHashSet();
        aVar3.b(iCartServiceProvider.subscribeActiveCartServiceChanges().l(new in.swiggy.android.commonsui.utils.dls.f(new f(this, 2), 2), new in.swiggy.android.commonsui.utils.dls.f(new f(this, 3), 3)));
        d();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    public final void a() {
        String str = this.o;
        if (str == null) {
            str = "explore";
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                str = "explore";
            }
        }
        this.f36035g.k(new in.swiggy.android.analytics.attribution.b("explore", "cart_crouton", (String) null, "cart_crouton", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str, null, null, null, null, null, null, null, null, 16351), 36));
    }

    public final void b(String str, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, boolean z) {
        String strG0 = aVar.g0();
        String strValueOf = String.valueOf(aVar.N());
        strValueOf.getClass();
        in.swiggy.android.analytics.gtm.c cVarV = this.f36035g.v(9999, "explore", str, strG0, androidx.compose.ui.unit.a.q("category", in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("PH", strValueOf)))));
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f36035g;
        if (z) {
            aVar2.d(cVarV);
        } else {
            aVar2.a(cVarV);
        }
    }

    public final void c(String str, String str2, boolean z) {
        in.swiggy.android.analytics.gtm.c cVarF = this.f36035g.f(9999, "explore", z ? "impression-popup" : "click-popup", str2, str);
        in.swiggy.android.analytics.interfaces.a aVar = this.f36035g;
        if (z) {
            aVar.a(cVarF);
        } else {
            aVar.d(cVarF);
        }
    }

    public final void d() {
        Object next;
        boolean z;
        final int i2;
        Iterator<T> it = this.f36030a.getActiveCartServices().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) next).getCart();
            if (cart != null && this.f36041m && !cart.isEmpty() && cart.u() == com.facebook.appevents.f.b) {
                break;
            }
        }
        ICartService iCartService = (ICartService) next;
        LinkedHashSet<ICartService> linkedHashSet = this.f36040l;
        for (ICartService iCartService2 : linkedHashSet) {
            if (iCartService2 != iCartService) {
                iCartService2.removeOnCartChangedListener(this);
            }
        }
        linkedHashSet.getClass();
        Iterator it2 = linkedHashSet.iterator();
        while (true) {
            z = true;
            i2 = 0;
            if (!it2.hasNext()) {
                break;
            }
            ICartService iCartService3 = (ICartService) it2.next();
            iCartService3.getClass();
            if ((iCartService3 != iCartService ? (char) 0 : (char) 1) == 0) {
                it2.remove();
            }
        }
        if (iCartService != null && linkedHashSet.add(iCartService)) {
            iCartService.setOnCartChangedListener(this);
        }
        final in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService != null ? iCartService.getCart() : null;
        q0 q0Var = this.f36037i;
        if (cart2 == null || !this.f36041m || this.n) {
            e eVarA = e.a((e) q0Var.getValue(), 12);
            q0Var.getClass();
            q0Var.l(null, eVarA);
            return;
        }
        int i3 = in.swiggy.android.compose.cart.crouton.a.cart_item_count;
        int iS = cart2.S();
        Object[] objArr = {Integer.valueOf(cart2.S())};
        k kVar = this.b;
        String strG = kVar.g(objArr, i3, iS);
        double dI0 = cart2.i0();
        Double dValueOf = Double.valueOf(dI0);
        if (dI0 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            dValueOf = null;
        }
        String strQ = dValueOf != null ? s.q(dValueOf.doubleValue()) : null;
        if (strQ == null) {
            strQ = "";
        }
        List listJ = a0.j(strG, strQ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList, w.D(" ", kVar.getString(l.dls_ck_line_separator), " "), null, null, null, 62);
        String strF0 = cart2.f0();
        String str = strF0 == null ? "" : strF0;
        String string = kVar.getString(l.dls_ck_food_cart_subtitle_text);
        String strF = cart2.f();
        if (strF == null) {
            strF = "";
        }
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, j.b(this.f36033e, false, null, null, false, false, 511), i.c(this.f36032d, com.bumptech.glide.d.Q(), false, null, false, 30));
        int iQ = com.bumptech.glide.d.Q();
        v vVar = v.f80159c;
        String string2 = (cart2.N() && g0.f(this.f36036h)) ? kVar.getString(l.dls_ck_pocket_hero_offer_text) : null;
        String string3 = kVar.getString(l.dls_ck_food_cart_checkout_text);
        Function0 function0 = new Function0(this) { // from class: in.swiggy.android.compose.search.cart.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = cart2;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        aa aaVar = hVar.f36034f;
                        String strF1 = aVar.f0();
                        if (strF1 == null) {
                            strF1 = "";
                        }
                        String strG0 = aVar.g0();
                        strG0.getClass();
                        f fVar = new f(hVar, 0);
                        f fVar2 = new f(hVar, 1);
                        p0 p0Var = new p0(24, hVar, aVar);
                        aaVar.getClass();
                        in.swiggy.android.listingkit.interfaces.k.v(aaVar.f39330c, "clear_cart_popup", null, kotlin.collections.p0.e(new Pair("clear_cart_callback", new g7(strF1, fVar, strG0, fVar2, p0Var, 1))), 2);
                        hVar.b("click-delete-cart", aVar, true);
                        break;
                    case 1:
                        hVar.a();
                        aa aaVar2 = hVar.f36034f;
                        String strG1 = aVar.g0();
                        strG1.getClass();
                        boolean zG = aVar.G();
                        aaVar2.getClass();
                        in.swiggy.android.menupage.d.e(aaVar2.f39329a, aaVar2.b, strG1, Boolean.valueOf(zG), "explore", null, null, null, null, 0L, null, null, 3624);
                        hVar.b("click-view-full-menu", aVar, true);
                        break;
                    default:
                        hVar.a();
                        aa aaVar3 = hVar.f36034f;
                        aaVar3.f39331d.edit().remove("MenuProgressBarCacheData").apply();
                        in.swiggy.android.feature.menuprogressbar.a.b();
                        in.swiggy.android.listingkit.interfaces.k.v(aaVar3.f39330c, "web_cart", null, kotlin.collections.p0.e(new Pair("cartSource", "Search"), new Pair("cartEntry", "Cart_Crouton_Searchpage"), new Pair("selected_restaurant_id", aVar.g0())), 2);
                        hVar.b("click-checkout-cart", aVar, true);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = z ? 1 : 0;
        final int i5 = 2;
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA = this.f36031c.a(new m(str, string, vVar, function0, new Function0(this) { // from class: in.swiggy.android.compose.search.cart.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i4;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = cart2;
                h hVar = this.b;
                switch (i6) {
                    case 0:
                        aa aaVar = hVar.f36034f;
                        String strF1 = aVar.f0();
                        if (strF1 == null) {
                            strF1 = "";
                        }
                        String strG0 = aVar.g0();
                        strG0.getClass();
                        f fVar = new f(hVar, 0);
                        f fVar2 = new f(hVar, 1);
                        p0 p0Var = new p0(24, hVar, aVar);
                        aaVar.getClass();
                        in.swiggy.android.listingkit.interfaces.k.v(aaVar.f39330c, "clear_cart_popup", null, kotlin.collections.p0.e(new Pair("clear_cart_callback", new g7(strF1, fVar, strG0, fVar2, p0Var, 1))), 2);
                        hVar.b("click-delete-cart", aVar, true);
                        break;
                    case 1:
                        hVar.a();
                        aa aaVar2 = hVar.f36034f;
                        String strG1 = aVar.g0();
                        strG1.getClass();
                        boolean zG = aVar.G();
                        aaVar2.getClass();
                        in.swiggy.android.menupage.d.e(aaVar2.f39329a, aaVar2.b, strG1, Boolean.valueOf(zG), "explore", null, null, null, null, 0L, null, null, 3624);
                        hVar.b("click-view-full-menu", aVar, true);
                        break;
                    default:
                        hVar.a();
                        aa aaVar3 = hVar.f36034f;
                        aaVar3.f39331d.edit().remove("MenuProgressBarCacheData").apply();
                        in.swiggy.android.feature.menuprogressbar.a.b();
                        in.swiggy.android.listingkit.interfaces.k.v(aaVar3.f39330c, "web_cart", null, kotlin.collections.p0.e(new Pair("cartSource", "Search"), new Pair("cartEntry", "Cart_Crouton_Searchpage"), new Pair("selected_restaurant_id", aVar.g0())), 2);
                        hVar.b("click-checkout-cart", aVar, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function0(this) { // from class: in.swiggy.android.compose.search.cart.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = cart2;
                h hVar = this.b;
                switch (i6) {
                    case 0:
                        aa aaVar = hVar.f36034f;
                        String strF1 = aVar.f0();
                        if (strF1 == null) {
                            strF1 = "";
                        }
                        String strG0 = aVar.g0();
                        strG0.getClass();
                        f fVar = new f(hVar, 0);
                        f fVar2 = new f(hVar, 1);
                        p0 p0Var = new p0(24, hVar, aVar);
                        aaVar.getClass();
                        in.swiggy.android.listingkit.interfaces.k.v(aaVar.f39330c, "clear_cart_popup", null, kotlin.collections.p0.e(new Pair("clear_cart_callback", new g7(strF1, fVar, strG0, fVar2, p0Var, 1))), 2);
                        hVar.b("click-delete-cart", aVar, true);
                        break;
                    case 1:
                        hVar.a();
                        aa aaVar2 = hVar.f36034f;
                        String strG1 = aVar.g0();
                        strG1.getClass();
                        boolean zG = aVar.G();
                        aaVar2.getClass();
                        in.swiggy.android.menupage.d.e(aaVar2.f39329a, aaVar2.b, strG1, Boolean.valueOf(zG), "explore", null, null, null, null, 0L, null, null, 3624);
                        hVar.b("click-view-full-menu", aVar, true);
                        break;
                    default:
                        hVar.a();
                        aa aaVar3 = hVar.f36034f;
                        aaVar3.f39331d.edit().remove("MenuProgressBarCacheData").apply();
                        in.swiggy.android.feature.menuprogressbar.a.b();
                        in.swiggy.android.listingkit.interfaces.k.v(aaVar3.f39330c, "web_cart", null, kotlin.collections.p0.e(new Pair("cartSource", "Search"), new Pair("cartEntry", "Cart_Crouton_Searchpage"), new Pair("selected_restaurant_id", aVar.g0())), 2);
                        hVar.b("click-checkout-cart", aVar, true);
                        break;
                }
                return Unit.f87273a;
            }
        }, eVar, Integer.valueOf(iQ), string2, strB0, string3));
        z = iVarA != null;
        int i6 = in.swiggy.android.compose.cart.crouton.b.cart_crouton_accessibility;
        String strF1 = cart2.f0();
        e eVar2 = new e(z, iVarA, kVar.d(i6, strG, strF1 != null ? strF1 : "", strQ), 8);
        q0Var.getClass();
        q0Var.l(null, eVar2);
        if (iVarA != null) {
            b("impression-cart", cart2, false);
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        d();
    }
}
