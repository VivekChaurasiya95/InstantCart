package in.swiggy.android.compose.screen.host.prefetch;

import android.os.SystemClock;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.s0;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.smart_filters.f;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.HashMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f35416a;
    public final in.swiggy.android.menucommons.prefetch.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IMroCartService f35417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f35418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f35419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f35420f;

    public b(c cVar, in.swiggy.android.menucommons.prefetch.a aVar, IMroCartService iMroCartService, f fVar, in.swiggy.koordinates.compass.core.b bVar, IFeatureFlags iFeatureFlags) {
        cVar.getClass();
        aVar.getClass();
        iMroCartService.getClass();
        fVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        this.f35416a = cVar;
        this.b = aVar;
        this.f35417c = iMroCartService;
        this.f35418d = fVar;
        this.f35419e = bVar;
        this.f35420f = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        MenuComposeListingPrefetcher$consumeRaw$1 menuComposeListingPrefetcher$consumeRaw$1;
        if (continuationImpl instanceof MenuComposeListingPrefetcher$consumeRaw$1) {
            menuComposeListingPrefetcher$consumeRaw$1 = (MenuComposeListingPrefetcher$consumeRaw$1) continuationImpl;
            int i2 = menuComposeListingPrefetcher$consumeRaw$1.f35407d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuComposeListingPrefetcher$consumeRaw$1.f35407d = i2 - Integer.MIN_VALUE;
            } else {
                menuComposeListingPrefetcher$consumeRaw$1 = new MenuComposeListingPrefetcher$consumeRaw$1(this, continuationImpl);
            }
        } else {
            menuComposeListingPrefetcher$consumeRaw$1 = new MenuComposeListingPrefetcher$consumeRaw$1(this, continuationImpl);
        }
        Object objA = menuComposeListingPrefetcher$consumeRaw$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuComposeListingPrefetcher$consumeRaw$1.f35407d;
        if (i3 == 0) {
            l.b(objA);
            if (!com.airbnb.lottie.compose.a.C(this.f35420f, "menu_prefetch_enabled", false)) {
                w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_CONSUME key=" + str + " reason=flag_off");
                return null;
            }
            menuComposeListingPrefetcher$consumeRaw$1.f35405a = str;
            menuComposeListingPrefetcher$consumeRaw$1.f35407d = 1;
            objA = this.b.a(str, menuComposeListingPrefetcher$consumeRaw$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = menuComposeListingPrefetcher$consumeRaw$1.f35405a;
            l.b(objA);
        }
        Response response = (Response) objA;
        String str2 = response == null ? "null" : "parked";
        Integer num = response != null ? new Integer(response.code()) : null;
        long jUptimeMillis = SystemClock.uptimeMillis();
        StringBuilder sbW = defpackage.w.w("MENU_PREFETCH_CONSUME key=", str, " outcome=", str2, " httpCode=");
        sbW.append(num);
        sbW.append(" uptime=");
        sbW.append(jUptimeMillis);
        w.e("MenuPrefetchMeasurement", sbW.toString());
        return response;
    }

    public final String b(MenuRoute menuRoute) {
        String strH0;
        String strS;
        menuRoute.getClass();
        if (!com.airbnb.lottie.compose.a.C(this.f35420f, "menu_prefetch_enabled", false)) {
            w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_SKIPPED source=compose reason=flag_off");
            return null;
        }
        String str = menuRoute.V;
        String str2 = menuRoute.U;
        String str3 = menuRoute.T;
        String str4 = menuRoute.f34498d;
        boolean z = menuRoute.R;
        String str5 = menuRoute.S;
        if ((str4 != null && !StringsKt.T(str4)) || ((str5 != null && !StringsKt.T(str5)) || z || ((str3 != null && !StringsKt.T(str3)) || ((str2 != null && !StringsKt.T(str2)) || (str != null && !StringsKt.T(str)))))) {
            StringBuilder sbR = com.airbnb.lottie.compose.a.r("MENU_PREFETCH_SKIPPED source=compose reason=ineligible_route slug=", str4, " seo=", z, " resolve=");
            androidx.compose.ui.unit.a.z(sbR, str5, " fixture=", str3, " crossSellFixture=");
            sbR.append(str2);
            sbR.append(" fixtureId=");
            sbR.append(str);
            w.e("MenuPrefetchMeasurement", sbR.toString());
            return null;
        }
        String strD = s0.D(menuRoute);
        if (strD == null || StringsKt.T(strD)) {
            w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_SKIPPED source=compose reason=no_restaurant_id");
            return null;
        }
        w.e("MenuPrefetchMeasurement", "MENU_CLICK source=compose restaurant=" + strD + " uptime=" + SystemClock.uptimeMillis());
        in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) this.f35419e).f85010f.getValue()).f84864a;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartService(this.f35417c, new CartServiceProviderContext(strD, null, 2, null)).getCart();
        String strG0 = cart != null ? cart.g0() : null;
        f fVar = this.f35418d;
        fVar.getClass();
        PostableMenuRequest postableMenuRequestB = androidx.camera.core.c.B(menuRoute);
        String str6 = menuRoute.f34503i;
        boolean z2 = menuRoute.J;
        postableMenuRequestB.Z(str6);
        if (z && (str5 == null || str5.length() == 0)) {
            postableMenuRequestB.K();
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (!Intrinsics.e(str6, "faster-outlet") && !Intrinsics.e(str6, "store-selector")) {
            str6 = null;
        }
        if (str6 == null) {
            str6 = "";
        }
        com.google.android.play.core.splitinstall.l.c0(postableMenuRequestB, strG0, boolValueOf, str6, null);
        HashMap map = fVar.f64441a;
        if (!fVar.f64445f) {
            map = null;
        }
        com.google.android.play.core.splitinstall.l.e0(postableMenuRequestB, map);
        com.google.android.play.core.splitinstall.l.d0(postableMenuRequestB, fVar.b);
        if (cart != null && cart.S() > 0 && (strH0 = cart.h0()) != null && strH0.length() != 0 && (strS = cart.s()) != null && strS.length() != 0) {
            postableMenuRequestB.L(cart.h0());
            postableMenuRequestB.J(cart.s());
        }
        a aVar = new a(strD, eVar.f85061a, eVar.b, postableMenuRequestB, menuRoute.v, androidx.camera.core.c.z(menuRoute));
        String strConcat = "compose_menu:".concat(strD);
        long jUptimeMillis = SystemClock.uptimeMillis();
        StringBuilder sbW = defpackage.w.w("MENU_API_START source=compose_prefetch restaurant=", strD, " key=", strConcat, " uptime=");
        sbW.append(jUptimeMillis);
        w.e("MenuPrefetchMeasurement", sbW.toString());
        this.b.b(strConcat, new MenuComposeListingPrefetcher$prefetch$1(this, aVar, strD, null));
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        StringBuilder sbW2 = defpackage.w.w("MENU_PREFETCH_QUEUED source=compose restaurant=", strD, " key=", strConcat, " ttlMillis=5000 uptime=");
        sbW2.append(jUptimeMillis2);
        w.e("MenuPrefetchMeasurement", sbW2.toString());
        return strConcat;
    }
}
