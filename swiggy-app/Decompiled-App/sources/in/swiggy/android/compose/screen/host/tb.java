package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f35634a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.landing.a f35635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f35636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f35637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f35638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.d0 f35639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Restaurant f35640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kotlinx.coroutines.u1 f35641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public kotlinx.coroutines.u1 f35642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f35643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f35644l;

    public tb(MenuRoute menuRoute, ICartServiceProvider iCartServiceProvider, in.swiggy.android.feature.landing.a aVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        menuRoute.getClass();
        iCartServiceProvider.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f35634a = menuRoute;
        this.b = iCartServiceProvider;
        this.f35635c = aVar;
        this.f35636d = aVar2;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f35637e = q0VarA;
        this.f35638f = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public static final void a(tb tbVar) {
        Restaurant restaurant;
        kotlinx.coroutines.flow.q0 q0Var = tbVar.f35637e;
        if (q0Var.getValue() == null && (restaurant = tbVar.f35640h) != null) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = tbVar.b().getCart();
            if (Intrinsics.e(cart.g0(), restaurant.mId)) {
                Double dF = restaurant.f();
                in.swiggy.android.feature.landing.a aVar = tbVar.f35635c;
                MovComputationType movComputationTypeE = restaurant.e();
                movComputationTypeE.getClass();
                String strA = aVar.a(cart, dF, movComputationTypeE, false);
                if (strA == null) {
                    return;
                }
                q0Var.l(null, strA);
                in.swiggy.android.analytics.interfaces.a aVar2 = tbVar.f35636d;
                String strG0 = cart.g0();
                double dDoubleValue = dF != null ? dF.doubleValue() : 0.0d;
                double dI0 = cart.i0();
                boolean z = dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("threshold_amount", String.valueOf(dDoubleValue));
                linkedHashMap.put("cart_amount", String.valueOf(dI0));
                linkedHashMap.put("is_extra_offer", String.valueOf(z));
                aVar2.a(aVar2.v(9999, "menu", "impression-offer-unlocked-nudge-halfcard", strG0, linkedHashMap));
            }
        }
    }

    public final ICartService b() {
        String strD;
        Restaurant restaurant = this.f35640h;
        if ((restaurant == null || (strD = restaurant.mId) == null) && (strD = s0.D(this.f35634a)) == null) {
            strD = "";
        }
        return this.b.getCartService(new CartServiceProviderContext(strD, null, 2, null));
    }

    public final void c() {
        kotlinx.coroutines.d0 d0Var;
        String str = this.f35634a.r;
        if (str == null || StringsKt.T(str) || this.f35643k || (d0Var = this.f35639g) == null) {
            return;
        }
        this.f35643k = true;
        this.f35642j = kotlinx.coroutines.n.w(d0Var, null, null, new MenuEoUnlockAnimationController$onInitialMenuLoaded$1(this, null), 3);
    }

    public final void d() {
        kotlinx.coroutines.d0 d0Var;
        if (this.f35644l && (d0Var = this.f35639g) != null) {
            kotlinx.coroutines.u1 u1Var = this.f35641i;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.f35641i = kotlinx.coroutines.n.w(d0Var, null, null, new MenuEoUnlockAnimationController$scheduleCartChangeCheck$1(this, null), 3);
        }
    }
}
