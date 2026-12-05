package in.swiggy.android.analytics_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Looper;
import androidx.camera.core.imagecapture.k;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.q;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.analytics.gtm.h;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.i3;
import in.swiggy.android.compose.screen.host.k0;
import in.swiggy.android.compose.screen.host.od;
import in.swiggy.android.compose.screen.host.v;
import in.swiggy.android.dagger.e7;
import in.swiggy.android.dagger.k7;
import in.swiggy.android.discovery.usecases.i1;
import in.swiggy.android.imCart.u;
import in.swiggy.android.repositories.cart.services.CartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import kotlinx.coroutines.d0;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements dagger.internal.e {
    public static in.swiggy.android.tejas.feature.home.grid.service.b A(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.home.grid.service.b bVar = (in.swiggy.android.tejas.feature.home.grid.service.b) retrofit.create(in.swiggy.android.tejas.feature.home.grid.service.b.class);
        com.facebook.appevents.internal.e.i(bVar);
        return bVar;
    }

    public static h B(CommonAppApplication commonAppApplication, in.swiggy.android.dependencyconfig.a aVar, in.swiggy.android.commons.utils.a aVar2, SharedPreferences sharedPreferences, SwiggylyticsConfigManager swiggylyticsConfigManager, in.swiggy.android.swiggylytics.a aVar3) {
        commonAppApplication.getClass();
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        swiggylyticsConfigManager.getClass();
        aVar3.getClass();
        h hVarB = h.b(commonAppApplication, aVar, aVar2, sharedPreferences, swiggylyticsConfigManager, aVar3.a());
        hVarB.getClass();
        return hVarB;
    }

    public static k7 C(in.swiggy.android.clusterwidget.usecase.a aVar, v vVar, k0 k0Var, i3 i3Var, od odVar, in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        i3Var.getClass();
        k0Var.getClass();
        vVar.getClass();
        aVar.getClass();
        return new k7(aVar, vVar, k0Var, i3Var, odVar, bVar);
    }

    public static k a() {
        return new k(17);
    }

    public static a b() {
        return new a();
    }

    public static in.swiggy.android.commonapp.navigator.b c() {
        return new in.swiggy.android.commonapp.navigator.b();
    }

    public static in.swiggy.android.commonapp.navigator.c d(dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        return new in.swiggy.android.commonapp.navigator.c(aVar, aVar2, aVar3);
    }

    public static in.swiggy.android.utils.audio.b e(CommonAppApplication commonAppApplication) {
        commonAppApplication.getClass();
        Object systemService = commonAppApplication.getSystemService("audio");
        systemService.getClass();
        return new in.swiggy.android.utils.audio.b((AudioManager) systemService);
    }

    public static void f(u uVar) {
        uVar.getClass();
    }

    public static CartServiceProvider g(IMroCartService iMroCartService) {
        iMroCartService.getClass();
        return new CartServiceProvider(iMroCartService);
    }

    public static in.swiggy.android.swiggylynx.plugin.dinersCart.a h() {
        return new in.swiggy.android.swiggylynx.plugin.dinersCart.a();
    }

    public static in.swiggy.android.mxn.feature.dineout.viewModels.services.c i(in.swiggy.android.tejas.commons.feature.dineout.favourite.b bVar, in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        return new in.swiggy.android.mxn.feature.dineout.viewModels.services.c(bVar, aVar);
    }

    public static in.swiggy.android.commonsui.exoplayerpool.d j(in.swiggy.android.commonsui.exoplayerpool.e eVar) {
        eVar.getClass();
        return new in.swiggy.android.commonsui.exoplayerpool.d(eVar);
    }

    public static in.swiggy.android.commonsui.exoplayerpool.e k(CommonAppApplication commonAppApplication, IFeatureFlags iFeatureFlags) {
        commonAppApplication.getClass();
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("gifting_exoplayer_pool_size");
        int i2 = value != null ? Integer.parseInt(value) : 2;
        Context applicationContext = commonAppApplication.getApplicationContext();
        applicationContext.getClass();
        return new in.swiggy.android.commonsui.exoplayerpool.e(applicationContext, i2, new com.squareup.wire.a(8));
    }

    public static in.swiggy.android.mxn.ads.c l(CommonAppApplication commonAppApplication, IFeatureFlags iFeatureFlags, dagger.a aVar, in.swiggy.android.commons.utils.a aVar2) {
        commonAppApplication.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        Context applicationContext = commonAppApplication.getApplicationContext();
        applicationContext.getClass();
        Object obj = aVar.get();
        obj.getClass();
        return new in.swiggy.android.mxn.ads.c(applicationContext, iFeatureFlags, (in.swiggy.android.analytics.newrelic.b) obj, aVar2);
    }

    public static in.swiggy.android.dovoucher.api.a m(Retrofit retrofit) {
        return (in.swiggy.android.dovoucher.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, in.swiggy.android.dovoucher.api.a.class);
    }

    public static void n(i1 i1Var) {
        i1Var.getClass();
    }

    public static IMenuListingAPI o(Retrofit retrofit) {
        return (IMenuListingAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IMenuListingAPI.class);
    }

    public static in.swiggy.android.networkutils.c p(in.swiggy.android.commonsFeature.b bVar, in.swiggy.android.tejas.network.b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        return new in.swiggy.android.networkutils.c(bVar, bVar2);
    }

    public static void q(in.swiggy.android.imCart.shipment.a aVar) {
        aVar.getClass();
    }

    public static e0 r(Context context) {
        context.getClass();
        q qVar = new q(context);
        Looper mainLooper = Looper.getMainLooper();
        com.google.android.exoplayer2.util.c.i(!qVar.s);
        qVar.f18109i = mainLooper;
        return qVar.a();
    }

    public static in.swiggy.android.widget.instamart.item.kit.analytics.b s(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        return new in.swiggy.android.widget.instamart.item.kit.analytics.b(aVar);
    }

    public static in.swiggy.android.dineout.cart.b t(g gVar) {
        gVar.getClass();
        return new in.swiggy.android.dineout.cart.b(gVar);
    }

    public static d0 u() {
        d0 d0Var = (d0) CommonAppApplication.p0.getF87262a();
        com.facebook.appevents.internal.e.i(d0Var);
        return d0Var;
    }

    public static in.swiggy.android.tejas.feature.dynamicwidget.network.api.a v(Retrofit retrofit, Retrofit retrofit3, in.swiggy.android.tejas.network.retrofit.utils.d dVar) {
        retrofit.getClass();
        retrofit3.getClass();
        dVar.getClass();
        in.swiggy.android.tejas.feature.dynamicwidget.network.api.a aVar = dVar.l() ? (in.swiggy.android.tejas.feature.dynamicwidget.network.api.a) retrofit.create(in.swiggy.android.tejas.feature.dynamicwidget.network.api.a.class) : (in.swiggy.android.tejas.feature.dynamicwidget.network.api.a) retrofit3.create(in.swiggy.android.tejas.feature.dynamicwidget.network.api.a.class);
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static in.swiggy.android.analytics.gtm.b w() {
        if (in.swiggy.android.analytics.gtm.b.f30013e == null) {
            in.swiggy.android.analytics.gtm.b.f30013e = new in.swiggy.android.analytics.gtm.b(0);
        }
        in.swiggy.android.analytics.gtm.b bVar = in.swiggy.android.analytics.gtm.b.f30013e;
        bVar.getClass();
        return bVar;
    }

    public static e7 x(String str) {
        str.getClass();
        return new e7(str, 0);
    }

    public static in.swiggy.android.analytics_sdk.event.senders.kmm.e y(javax.inject.a aVar) {
        aVar.getClass();
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.analytics_sdk.event.senders.kmm.e) obj;
    }

    public static in.swiggy.android.tejas.feature.overlay.a z() {
        return new in.swiggy.android.tejas.feature.overlay.a();
    }
}
