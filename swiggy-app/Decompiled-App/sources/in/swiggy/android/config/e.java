package in.swiggy.android.config;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.y;
import androidx.work.impl.l;
import com.facebook.appevents.j;
import com.google.android.gms.internal.location.zzbp;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp.g;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.fa;
import in.swiggy.android.dagger.s9;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.feature.featureFlags.impl.LockOptimisedFeatureFlags;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.p;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.feature.landing.ILandingAPI;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.x;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements dagger.internal.e {
    public static c a(SwiggyApplication swiggyApplication, SharedPreferences sharedPreferences, in.swiggy.android.commoninterfaces.d dVar, in.swiggy.android.analytics.gtm.b bVar, dagger.a aVar) {
        return new c(swiggyApplication, sharedPreferences, dVar, bVar, aVar);
    }

    public static s9 b(IMroCartService iMroCartService, in.swiggy.android.dagger.c cVar) {
        iMroCartService.getClass();
        cVar.getClass();
        return new s9(iMroCartService, cVar);
    }

    public static in.swiggy.android.utils.deviceinfo.b c(Application application) {
        application.getClass();
        return new in.swiggy.android.utils.deviceinfo.b(application);
    }

    public static in.swiggy.android.tejas.feature.listing.error.a d(fa faVar) {
        faVar.getClass();
        return new in.swiggy.android.tejas.feature.listing.error.a();
    }

    public static in.swiggy.koordinates.compass.impl.c e(Application application, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.repositories.address.a aVar) {
        application.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        aVar.getClass();
        boolean zO = j.O(iFeatureFlags.getValue("enable_location_heuristics"), true);
        int i2 = com.google.android.gms.location.d.f21146a;
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(new zzbp(application));
        return zO ? new in.swiggy.koordinates.compass.impl.c(new in.swiggy.android.dagger.location.impl.f(fVar, sharedPreferences, iFeatureFlags, bVar, bVar2, application, aVar), application, sharedPreferences, com.facebook.appevents.c.x(sharedPreferences)) : new in.swiggy.koordinates.compass.impl.c(fVar, application, sharedPreferences, com.facebook.appevents.c.x(sharedPreferences));
    }

    public static l f(ImmutableSet immutableSet) {
        immutableSet.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<E> it = immutableSet.iterator();
        while (it.hasNext()) {
            in.swiggy.android.gridsectionfactory.di.prefetch.b bVar = (in.swiggy.android.gridsectionfactory.di.prefetch.b) it.next();
            PreFetchMapKey preFetchMapKeyB = bVar.b();
            Object linkedHashMap2 = linkedHashMap.get(preFetchMapKeyB);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap.put(preFetchMapKeyB, linkedHashMap2);
            }
            Map map = (Map) linkedHashMap2;
            for (in.swiggy.android.gridsectionfactory.di.prefetch.a aVar : bVar.a()) {
                map.put(Integer.valueOf(aVar.b()), aVar.a());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap3.put(entry.getKey(), p0.o((Map) entry.getValue()));
        }
        return new l(linkedHashMap3);
    }

    public static SharedPreferences g(SwiggyApplication swiggyApplication) {
        swiggyApplication.getClass();
        SharedPreferences sharedPreferencesF = in.swiggy.android.feature.logout.a.F(swiggyApplication);
        sharedPreferencesF.getClass();
        return sharedPreferencesF;
    }

    public static in.swiggy.android.dagger.appanalytics.a h(SharedPreferences sharedPreferences, com.google.android.play.core.integrity.d dVar, SwiggyApplication swiggyApplication, in.swiggy.android.analytics.gtm.e eVar, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dependencyconfig.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, SwiggylyticsConfigManager swiggylyticsConfigManager, String str, Set set) {
        bVar.getClass();
        swiggylyticsConfigManager.getClass();
        set.getClass();
        in.swiggy.android.dagger.appanalytics.a aVar4 = new in.swiggy.android.dagger.appanalytics.a(sharedPreferences, dVar, swiggyApplication, eVar, bVar, aVar, cVar, aVar2, aVar3, swiggylyticsConfigManager, str, set);
        aVar4.r = swiggyApplication;
        aVar4.s = j.O(sharedPreferences.getString("gifting_analytics_enabled", "true"), false);
        return aVar4;
    }

    public static in.swiggy.android.repositories.saveablecontexts.f i(Application application, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.repositories.address.a aVar2) {
        return new in.swiggy.android.repositories.saveablecontexts.f(application, aVar, aVar2);
    }

    public static in.swiggy.android.commons.utils.contextservice.b j(SwiggyApplication swiggyApplication, in.swiggy.android.commons.utils.j jVar, dagger.a aVar, dagger.a aVar2, SharedPreferences sharedPreferences, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5) {
        swiggyApplication.getClass();
        jVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        return new in.swiggy.android.commons.utils.contextservice.b(swiggyApplication, jVar, new y(9, sharedPreferences, aVar3), new b3(aVar2, 10), aVar4, new in.swiggy.android.dagger.e(aVar5, 0));
    }

    public static in.swiggy.android.commons.utils.gson.c k() {
        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        com.facebook.appevents.internal.e.i(dVarA);
        return dVarA;
    }

    public static ILandingAPI l(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.home.e.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(ILandingAPI.class);
        objCreate.getClass();
        return (ILandingAPI) objCreate;
    }

    public static in.swiggy.android.splashcommon.models.a m() {
        return new in.swiggy.android.splashcommon.models.a(p.splash_layer_color, AbstractC0233r.ic_swiggy_splash_icon_android_12_and_above_new, AbstractC0233r.splash_image_layer_with_white_background, AbstractC0233r.ic_swiggy_splash_android_11_and_below, AbstractC0233r.ic_swiggy_splash_icon_android_12_and_above, g.splash_image_layer, Integer.valueOf(AbstractC0233r.dummy_map));
    }

    public static Set n(SharedPreferences sharedPreferences, Context context, in.swiggy.android.feature.featureFlags.impl.a aVar, in.swiggy.android.commoninterfaces.d dVar) {
        sharedPreferences.getClass();
        context.getClass();
        dVar.getClass();
        Set setU = x.U(new IFeatureFlags[]{new LaunchSafeFeatureFlags(context, sharedPreferences, aVar, dVar), new LockOptimisedFeatureFlags(context, aVar, dVar)});
        com.facebook.appevents.internal.e.i(setU);
        return setU;
    }
}
