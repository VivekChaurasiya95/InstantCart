package in.swiggy.android.commonapp.search.compose.result;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f31667a;
    public final IMroCartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f31668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f31669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.x f31670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.searchlandingkit.repository.a f31671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f31672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.compose.search.cart.a f31674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f31675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f31676k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f31677l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f31678m;
    public final Object n;
    public final IdentityHashMap o;
    public final Lazy p;

    public p(ICartServiceProvider iCartServiceProvider, IMroCartService iMroCartService, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.listingkit.interfaces.x xVar, in.swiggy.android.searchlandingkit.repository.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.compose.search.cart.a aVar4, g gVar) {
        iCartServiceProvider.getClass();
        iMroCartService.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        xVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        gVar.getClass();
        this.f31667a = iCartServiceProvider;
        this.b = iMroCartService;
        this.f31668c = iFeatureFlags;
        this.f31669d = bVar;
        this.f31670e = xVar;
        this.f31671f = aVar;
        this.f31672g = aVar2;
        this.f31673h = aVar3;
        this.f31674i = aVar4;
        this.f31675j = gVar;
        this.f31676k = "";
        this.f31677l = new LinkedHashMap();
        this.n = new Object();
        this.o = new IdentityHashMap();
        this.p = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 14));
    }

    public static final boolean a(p pVar, kotlinx.coroutines.d0 d0Var, n nVar, Function0 function0) {
        boolean z;
        g1 g1Var = (g1) d0Var.getCoroutineContext().get(kotlinx.coroutines.a0.b);
        if (!((g1Var == null || g1Var.a()) ? false : true)) {
            synchronized (pVar.n) {
                z = pVar.o.get(d0Var) == nVar && nVar.f31594a;
            }
            if (z && ((Boolean) function0.invoke()).booleanValue() && pVar.f31670e.a()) {
                return true;
            }
        }
        return false;
    }

    public final o b(kotlinx.coroutines.d0 d0Var, Function0 function0, Map map) {
        d0Var.getClass();
        map.getClass();
        return new o(this, d0Var, function0, kotlin.collections.p0.o(map));
    }

    public final void c(kotlinx.coroutines.d0 d0Var, n nVar, MenuItemV2Entity menuItemV2Entity, Map map, Function0 function0) {
        g1 g1Var = (g1) d0Var.getCoroutineContext().get(kotlinx.coroutines.a0.b);
        boolean z = false;
        if (g1Var != null && !g1Var.a()) {
            z = true;
        }
        if (z) {
            return;
        }
        u1 u1VarW = kotlinx.coroutines.n.w(d0Var, null, null, new SearchResultEntityActionHandler$launchMenuNavigation$navigationJob$1(this, d0Var, nVar, function0, menuItemV2Entity, map, null), 3);
        synchronized (this.n) {
            try {
                if (this.o.get(d0Var) == nVar && nVar.f31594a) {
                    nVar.b = u1VarW;
                } else {
                    u1VarW.e(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        LinkedHashMap linkedHashMap;
        String str;
        if (this.f31678m) {
            return;
        }
        ICartServiceProvider iCartServiceProvider = this.f31667a;
        Iterator<T> it = iCartServiceProvider.getActiveCartEntries().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.f31677l;
            if (!zHasNext) {
                break;
            }
            MroCartEntry mroCartEntry = (MroCartEntry) it.next();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = mroCartEntry.getCart();
            String restaurantId = mroCartEntry.getContext().getRestaurantId();
            str = StringsKt.T(restaurantId) ? null : restaurantId;
            if (str != null) {
                linkedHashMap.put(str, Integer.valueOf(cart.S()));
            }
        }
        MroCartContext lastInteractedCartContext$default = IFoodCartMetadataService.getLastInteractedCartContext$default(this.b, null, 1, null);
        if (lastInteractedCartContext$default != null) {
            String restaurantId2 = lastInteractedCartContext$default.getRestaurantId();
            str = StringsKt.T(restaurantId2) ? null : restaurantId2;
            if (str != null) {
                linkedHashMap.put(str, Integer.valueOf(iCartServiceProvider.getCartService(new CartServiceProviderContext(str, lastInteractedCartContext$default.getScope())).getCart().S()));
                if (StringsKt.T(this.f31676k)) {
                    this.f31676k = str;
                }
            }
        }
        this.f31678m = true;
    }

    public final void e(MenuItemV2Entity menuItemV2Entity, boolean z) {
        if (z) {
            return;
        }
        in.swiggy.android.compose.search.cart.a aVar = this.f31674i;
        if (aVar.b.f87960a.getValue() != null) {
            return;
        }
        Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
        String str = restaurant.mId;
        str.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(this.f31667a, str).getCart();
        Double dF = restaurant.f();
        MovComputationType movComputationTypeE = restaurant.e();
        movComputationTypeE.getClass();
        if (in.swiggy.android.restaurantlistingpage.repeatitems.e.I(cart, dF, movComputationTypeE)) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f62872e = true;
            String strG0 = cart.g0();
            double dDoubleValue = dF != null ? dF.doubleValue() : 0.0d;
            double dI0 = cart.i0();
            boolean z2 = dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("threshold_amount", String.valueOf(dDoubleValue));
            linkedHashMap.put("cart_amount", String.valueOf(dI0));
            linkedHashMap.put("is_extra_offer", String.valueOf(z2));
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f31673h;
            aVar2.a(aVar2.v(9999, "explore", "impression-offer-unlocked-nudge-halfcard", strG0, linkedHashMap));
            String strN = in.swiggy.android.restaurantlistingpage.repeatitems.e.n(this.f31672g, this.f31668c);
            kotlinx.coroutines.flow.q0 q0Var = aVar.f36021a;
            q0Var.getClass();
            q0Var.l(null, strN);
        }
    }
}
