package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class q8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f35452a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f35453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f35454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f35455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dagger.l8 f35456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z7 f35457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f35458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f35459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Restaurant f35460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f35461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public oc f35463m;
    public kotlinx.coroutines.d0 n;
    public kotlinx.coroutines.u1 o;
    public kotlinx.coroutines.u1 p;
    public boolean q;
    public boolean r;
    public String s;
    public String t;

    public q8(MenuRoute menuRoute, ICartServiceProvider iCartServiceProvider, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.dagger.l8 l8Var, z7 z7Var) {
        menuRoute.getClass();
        iCartServiceProvider.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        l8Var.getClass();
        this.f35452a = menuRoute;
        this.b = iCartServiceProvider;
        this.f35453c = aVar;
        this.f35454d = bVar;
        this.f35455e = aVar2;
        this.f35456f = l8Var;
        this.f35457g = z7Var;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(i9.f35055a);
        this.f35458h = q0VarA;
        this.f35459i = kotlinx.coroutines.flow.i.d(q0VarA);
        String strD = s0.D(menuRoute);
        this.f35461k = strD == null ? "" : strD;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    public static void g(q8 q8Var, String str, List list, int i2) {
        double dI0;
        MroCartContext context;
        String str2 = (i2 & 2) != 0 ? "-" : "checkout-all";
        boolean z = (i2 & 4) == 0;
        q8Var.getClass();
        MroCartScope.Companion companion = MroCartScope.INSTANCE;
        MroCartEntry mroCartEntry = (MroCartEntry) CollectionsKt.firstOrNull(list);
        MroCartScope mroCartScopeFromScopeValue = companion.fromScopeValue((mroCartEntry == null || (context = mroCartEntry.getContext()) == null) ? null : context.getScope());
        if (list.size() <= 1 || (mroCartScopeFromScopeValue != MroCartScope.MRO && mroCartScopeFromScopeValue != MroCartScope.AIP)) {
            list = null;
        }
        if (list == null) {
            list = EmptyList.f87280a;
        }
        if (list.size() <= 1) {
            return;
        }
        MroCartScope mroCartScopeFromScopeValue2 = companion.fromScopeValue(((MroCartEntry) CollectionsKt.U(list)).getContext().getScope());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        double d2 = 0.0d;
        while (it.hasNext()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((MroCartEntry) it.next()).getCart();
            in.swiggy.android.tejas.oldapi.models.cart.v0 v0VarJ0 = cart.j0();
            if (v0VarJ0 != null) {
                double d3 = v0VarJ0.mOrderTotal;
                Double dValueOf = Double.valueOf(d3);
                if (d3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    dValueOf = null;
                }
                if (dValueOf != null) {
                    dI0 = dValueOf.doubleValue();
                } else {
                    dI0 = cart.i0();
                }
            } else {
                dI0 = cart.i0();
            }
            d2 += dI0;
        }
        kotlinx.serialization.json.d0 d0VarB = kotlinx.serialization.json.m.b(Double.valueOf(d2));
        d0VarB.getClass();
        in.swiggy.android.analytics.gtm.c cVarF = q8Var.f35455e.f(9999, "menu", str, str2, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap));
        in.swiggy.android.analytics.interfaces.a aVar = q8Var.f35455e;
        if (z) {
            aVar.a(cVarF);
        } else {
            aVar.d(cVarF);
        }
    }

    public final ArrayList a() {
        List<MroCartEntry> activeCartEntries = this.b.getActiveCartEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : activeCartEntries) {
            MroCartEntry mroCartEntry = (MroCartEntry) obj;
            if (!mroCartEntry.getCart().isEmpty() && mroCartEntry.getCart().u() == this.f35452a.Q) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void b() {
        kotlinx.coroutines.d0 d0Var = this.n;
        if (d0Var == null) {
            return;
        }
        ICartService iCartServiceC = c();
        kotlinx.coroutines.u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.u1 u1Var2 = this.p;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.o = kotlinx.coroutines.n.w(d0Var, null, null, new MenuCartFooterController$bindCartService$1(iCartServiceC, this, null), 3);
        this.p = kotlinx.coroutines.n.w(d0Var, null, null, new MenuCartFooterController$bindCartService$2(iCartServiceC, this, null), 3);
    }

    public final ICartService c() {
        return this.b.getCartService(new CartServiceProviderContext(this.f35461k, null, 2, null));
    }

    public final boolean d(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner;
        Long value;
        Restaurant restaurant = this.f35460j;
        if (restaurant != null && (cartOrderabilityNudgeBanner = restaurant.cartOrderabilityNudge) != null && (value = cartOrderabilityNudgeBanner.getValue()) != null) {
            long jLongValue = value.longValue();
            if (Intrinsics.e(restaurant.mId, aVar.g0()) && aVar.l() < jLongValue) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        ICartService iCartServiceC = c();
        n8 n8Var = new n8(this, 1);
        iCartServiceC.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceC.getCart();
        if (cart == null) {
            iCartServiceC.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceC, new com.moengage.pushbase.internal.action.b(iCartServiceC, n8Var, false, 29), 0));
        } else {
            n8Var.invoke(cart);
        }
    }

    public final void f() {
        String str;
        Object h9Var;
        kotlinx.coroutines.flow.e0 e0Var;
        oc ocVar = this.f35463m;
        pc pcVar = (ocVar == null || (e0Var = ocVar.n) == null) ? null : (pc) e0Var.f87960a.getValue();
        if (pcVar == null || (str = pcVar.f35386f) == null || StringsKt.T(str)) {
            str = null;
        }
        Object value = this.f35457g.f35979l.f87960a.getValue();
        l9 l9Var = value instanceof l9 ? (l9) value : null;
        kotlinx.coroutines.flow.q0 q0Var = this.f35458h;
        if (l9Var != null) {
            this.s = null;
            this.t = null;
            g9 g9Var = new g9(l9Var.f35206a, l9Var.b, l9Var.f35207c, l9Var.f35208d, l9Var.f35209e);
            q0Var.getClass();
            q0Var.l(null, g9Var);
            return;
        }
        int i2 = 0;
        if (ocVar == null || pcVar == null || !pcVar.f35383c) {
            ICartService iCartServiceC = c();
            n8 n8Var = new n8(this, i2);
            iCartServiceC.getClass();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceC.getCart();
            if (cart == null) {
                iCartServiceC.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceC, new com.moengage.pushbase.internal.action.b(iCartServiceC, n8Var, false, 29), 0));
                return;
            } else {
                n8Var.invoke(cart);
                return;
            }
        }
        this.s = null;
        this.t = null;
        if (str != null) {
            int i3 = pcVar.f35387g;
            in.swiggy.grouporder.data.config.u uVarE = ocVar.b.e();
            in.swiggy.grouporder.data.config.j0 j0Var = uVarE != null ? uVarE.f84469j : null;
            String str2 = j0Var != null ? j0Var.f84432c : null;
            if (str2 == null) {
                str2 = "";
            }
            String strT = kotlin.text.x.t(str2, "<item_count>", String.valueOf(i3), false);
            String str3 = j0Var != null ? j0Var.b : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = j0Var != null ? j0Var.f84431a : null;
            h9Var = new h9(strT, str3, str4 != null ? str4 : "", str);
        } else {
            h9Var = i9.f35055a;
        }
        q0Var.getClass();
        q0Var.l(null, h9Var);
    }

    public final void h(Restaurant restaurant) {
        String str;
        String str2 = this.f35461k;
        this.f35460j = restaurant;
        if (restaurant != null && (str = restaurant.mId) != null) {
            this.f35461k = str;
        }
        this.f35457g.p(restaurant);
        if (!Intrinsics.e(str2, this.f35461k)) {
            b();
        }
        f();
    }
}
