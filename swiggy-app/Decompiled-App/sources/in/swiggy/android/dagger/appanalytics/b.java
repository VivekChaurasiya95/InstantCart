package in.swiggy.android.dagger.appanalytics;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import dagger.internal.e;
import in.swiggy.android.cappingsdk.ILogger$Level;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerScreen;
import in.swiggy.android.dagger.m0;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.discovery.utils.cache.d;
import in.swiggy.android.discovery.utils.cache.i;
import in.swiggy.android.discovery.utils.cache.n;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.android.feature.landing.analytics.c;
import in.swiggy.android.feature.listing.factories.f;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.foodcartcommons.services.CartRoutingMode;
import in.swiggy.android.mndutils.g;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.repositories.cart.services.CartIOService;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.repositories.cart.services.CartServiceProvider;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMCartIOService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements e {
    public static MutableLiveData A() {
        return new MutableLiveData();
    }

    public static c B(String str) {
        str.getClass();
        return new c(str, 0);
    }

    public static c C(String str) {
        str.getClass();
        return new c(str, 2);
    }

    public static c D(String str) {
        return m0.z(str, str);
    }

    public static void a(f fVar, in.swiggy.android.cartkit.interfaces.a aVar, in.swiggy.android.mxn.feature.reels.analytics.b bVar, FoodDiscoveryFragment foodDiscoveryFragment) {
        aVar.getClass();
        bVar.getClass();
        foodDiscoveryFragment.getClass();
        fVar.g0 = aVar;
        fVar.h0 = bVar;
        WeakReference weakReference = new WeakReference(foodDiscoveryFragment);
        fVar.i0 = new in.swiggy.android.discovery.dagger.a(weakReference, 0);
        fVar.j0 = new in.swiggy.android.discovery.dagger.a(weakReference, 1);
    }

    public static d b(in.swiggy.android.discovery.utils.cache.f fVar, in.swiggy.android.mndutils.e eVar, in.swiggy.android.apputils.bottombar.d dVar, in.swiggy.android.mndutils.locationintelligence.a aVar, n nVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, dagger.a aVar2, dagger.a aVar3) {
        return new d(fVar, eVar, dVar, aVar, nVar, bVar, aVar2, aVar3);
    }

    public static i c(in.swiggy.android.mndutils.f fVar, in.swiggy.android.mndutils.e eVar, g gVar, SharedPreferences sharedPreferences, in.swiggy.android.tejas.feature.discovery.homev2.d dVar) {
        return new i(fVar, eVar, gVar, sharedPreferences, dVar);
    }

    public static in.swiggy.android.cappingsdk.config.a d(SharedPreferences sharedPreferences, Retrofit retrofit, in.swiggy.android.commons.utils.a aVar) {
        sharedPreferences.getClass();
        retrofit.getClass();
        aVar.getClass();
        ILogger$Level iLogger$Level = ILogger$Level.NONE;
        boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar).g();
        boolean zT = v.t(sharedPreferences, "enable_frequency_capping", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        ILogger$Level iLogger$Level2 = ILogger$Level.BASIC;
        iLogger$Level2.getClass();
        String string = sharedPreferences.getString("capping_config", "");
        return new in.swiggy.android.cappingsdk.config.a(iLogger$Level2, retrofit, string == null ? "" : string, zG, zT);
    }

    public static in.swiggy.android.dash.postorder.a e(in.swiggy.android.navigation.a aVar, SharedPreferences sharedPreferences, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.compass.defaulting.d dVar) {
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        dVar.getClass();
        return new in.swiggy.android.dash.postorder.a(aVar, sharedPreferences, bVar, dVar);
    }

    public static in.swiggy.android.dish.impl.a f() {
        return new in.swiggy.android.dish.impl.a();
    }

    public static in.swiggy.android.mvvm.services.g g(AppCompatActivity appCompatActivity, ICartService iCartService, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.impl.a aVar2, SharedPreferences sharedPreferences, in.swiggy.android.customisationsheets.cart.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.differentialapps.b bVar3, in.swiggy.android.repositories.cart.interfaces.c cVar, IMroCartService iMroCartService) {
        appCompatActivity.getClass();
        iCartService.getClass();
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        bVar3.getClass();
        cVar.getClass();
        iMroCartService.getClass();
        in.swiggy.android.apputils.f fVar = new in.swiggy.android.apputils.f();
        fVar.f30324a = iCartService;
        in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g(appCompatActivity, iCartService, aVar, aVar2, sharedPreferences, bVar, iFeatureFlags, bVar2, new in.swiggy.android.activities.activitywrapper.a(appCompatActivity), bVar3, cVar, new CartServiceProvider(iMroCartService));
        CartRoutingMode cartRoutingMode = CartRoutingMode.PROVIDED_CART_ONLY;
        cartRoutingMode.getClass();
        gVar.s = cartRoutingMode;
        gVar.t = "gifting";
        gVar.u = fVar;
        return gVar;
    }

    public static CartService h(Application application, SharedPreferences sharedPreferences, in.swiggy.android.repositories.saveablecontexts.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        application.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        return new CartService(new CartIOService(application, aVar, bVar, aVar2), new IMCartIOService(aVar), sharedPreferences);
    }

    public static in.swiggy.android.giftingCart.f i(k kVar) {
        kVar.getClass();
        return new in.swiggy.android.giftingCart.f(kVar);
    }

    public static in.swiggy.android.discovery.gifting.f j(AppCompatActivity appCompatActivity, in.swiggy.android.giftingCart.d dVar, j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, dagger.b bVar2) {
        appCompatActivity.getClass();
        dVar.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        aVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        in.swiggy.android.discovery.gifting.f fVar = new in.swiggy.android.discovery.gifting.f(dVar, jVar, iVar, kVar, aVar, bVar, new in.swiggy.android.activities.activitywrapper.a(appCompatActivity), sharedPreferences, iFeatureFlags);
        bVar2.injectMembers(fVar);
        return fVar;
    }

    public static in.swiggy.android.imCart.data.persistance.b k(Application application) {
        application.getClass();
        return new in.swiggy.android.imCart.data.persistance.b(application, true);
    }

    public static in.swiggy.android.dash.postorder.c l(in.swiggy.android.navigation.a aVar, SharedPreferences sharedPreferences, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.compass.defaulting.d dVar) {
        aVar.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        dVar.getClass();
        return new in.swiggy.android.dash.postorder.c(aVar, sharedPreferences, bVar, dVar);
    }

    public static in.swiggy.android.repositories.saveablecontexts.c m(Application application, IFeatureFlags iFeatureFlags) {
        application.getClass();
        iFeatureFlags.getClass();
        return new in.swiggy.android.repositories.saveablecontexts.c(application, iFeatureFlags, true, false);
    }

    public static BusinessLine n(ReelsFragment reelsFragment) {
        String strB;
        BusinessLine businessLine;
        reelsFragment.getClass();
        Bundle arguments = reelsFragment.getArguments();
        if (arguments == null || (strB = arguments.getString("business_line")) == null) {
            strB = in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE);
        }
        if (Intrinsics.e(strB, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE))) {
            businessLine = BusinessLine.Dineout;
        } else {
            businessLine = Intrinsics.e(strB, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE)) ? BusinessLine.Instamart : BusinessLine.Food;
        }
        com.facebook.appevents.internal.e.i(businessLine);
        return businessLine;
    }

    public static in.swiggy.android.feature.home.viewmodel.delegates.a o(p pVar) {
        pVar.getClass();
        return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
    }

    public static in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c p(in.swiggy.android.discovery.contextualtrigger.triggers.d dVar, in.swiggy.android.discovery.contextualtrigger.triggers.f fVar, in.swiggy.android.overlay.handler.b bVar, in.swiggy.android.discovery.contextualtrigger.triggers.c cVar, in.swiggy.android.discovery.contextualtrigger.triggers.g gVar, in.swiggy.android.commonapp.navigator.d dVar2, in.swiggy.android.commons.utils.contextservice.c cVar2, q qVar) {
        dVar.getClass();
        fVar.getClass();
        bVar.getClass();
        cVar.getClass();
        gVar.getClass();
        cVar2.getClass();
        qVar.getClass();
        return new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar, fVar, bVar, cVar, gVar, dVar2, cVar2, qVar.c() == BusinessLine.Dineout ? ContextualTriggerScreen.DINEOUT : ContextualTriggerScreen.DEFAULT, Boolean.valueOf(s.H(qVar)));
    }

    public static in.swiggy.android.discovery.services.d q(String str) {
        return n0.u(str, str);
    }

    public static in.swiggy.android.discovery.services.d r(String str) {
        return n0.u(str, str);
    }

    public static void s(io.reactivex.processors.b bVar) {
        bVar.getClass();
    }

    public static void t(io.reactivex.processors.b bVar) {
        bVar.getClass();
    }

    public static void u(ChatBotScreenFragment chatBotScreenFragment) {
        chatBotScreenFragment.getClass();
    }

    public static Handler v() {
        return new Handler(Looper.getMainLooper());
    }

    public static in.swiggy.android.feature.search.collections.e w(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static in.swiggy.android.feature.search.collections.e x(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static in.swiggy.android.discovery.models.d y(q qVar, IFeatureFlags iFeatureFlags) {
        boolean zBooleanValue;
        qVar.getClass();
        iFeatureFlags.getClass();
        Boolean bool = in.swiggy.android.discovery.helpers.c.f42003d;
        if (bool == null) {
            String value = iFeatureFlags.getValue("enable_keep_items_on_pull_to_refresh");
            if (value == null) {
                value = "true";
            }
            zBooleanValue = com.facebook.appevents.j.O(value, false);
            in.swiggy.android.discovery.helpers.c.f42003d = Boolean.valueOf(zBooleanValue);
        } else {
            zBooleanValue = bool.booleanValue();
        }
        if (zBooleanValue) {
            return in.swiggy.android.discovery.models.b.f42010a;
        }
        return s.O(qVar) ? new in.swiggy.android.discovery.models.c(new in.swiggy.android.discovery.loader.a(iFeatureFlags)) : in.swiggy.android.discovery.models.a.f42009a;
    }

    public static io.reactivex.disposables.a z() {
        return new io.reactivex.disposables.a();
    }
}
