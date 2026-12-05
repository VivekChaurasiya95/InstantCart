package in.swiggy.android.dagger;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.feature.featureFlags.impl.LockOptimisedFeatureFlags;
import in.swiggy.android.tejas.feature.home.launchconfig.ILaunchConfigAPI;
import in.swiggy.android.tejas.feature.referee.api.IGiftRevealApi;
import java.util.Iterator;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements dagger.internal.e {
    public static in.swiggy.android.nux.onboarding.services.c a(Fragment fragment) {
        fragment.getClass();
        return new in.swiggy.android.nux.onboarding.services.c(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a b(AppCompatActivity appCompatActivity) {
        appCompatActivity.getClass();
        in.swiggy.android.deeplink.interfaces.e eVar = appCompatActivity instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) appCompatActivity : null;
        return new a(eVar != null ? eVar.getScope() : null);
    }

    public static IGiftRevealApi c(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.referee.di.d.Companion.getClass();
        retrofit.getClass();
        IGiftRevealApi iGiftRevealApi = (IGiftRevealApi) retrofit.create(IGiftRevealApi.class);
        com.facebook.appevents.internal.e.i(iGiftRevealApi);
        return iGiftRevealApi;
    }

    public static com.moengage.core.internal.repository.e d() {
        return new com.moengage.core.internal.repository.e();
    }

    public static IFeatureFlags e(SharedPreferences sharedPreferences, ImmutableSet immutableSet) {
        sharedPreferences.getClass();
        immutableSet.getClass();
        String string = sharedPreferences.getString("android_lock_free_feature_flags_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        if (com.facebook.appevents.j.O(string, false)) {
            Iterator<E> it = immutableSet.iterator();
            while (it.hasNext()) {
                IFeatureFlags iFeatureFlags = (IFeatureFlags) it.next();
                if (iFeatureFlags instanceof LockOptimisedFeatureFlags) {
                    return iFeatureFlags;
                }
            }
            com.google.gson.internal.c.u("Collection contains no element matching the predicate.");
            return null;
        }
        Iterator<E> it2 = immutableSet.iterator();
        while (it2.hasNext()) {
            IFeatureFlags iFeatureFlags2 = (IFeatureFlags) it2.next();
            if (iFeatureFlags2 instanceof LaunchSafeFeatureFlags) {
                return iFeatureFlags2;
            }
        }
        com.google.gson.internal.c.u("Collection contains no element matching the predicate.");
        return null;
    }

    public static in.swiggy.android.tejas.feature.listing.error.b f(fa faVar) {
        faVar.getClass();
        return new in.swiggy.android.tejas.feature.listing.error.b();
    }

    public static in.swiggy.android.repositories.saveablecontexts.h g(SwiggyApplication swiggyApplication) {
        swiggyApplication.getClass();
        return new in.swiggy.android.repositories.saveablecontexts.h(swiggyApplication);
    }

    public static ILaunchConfigAPI h(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.home.launchconfig.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(ILaunchConfigAPI.class);
        objCreate.getClass();
        return (ILaunchConfigAPI) objCreate;
    }

    public static in.swiggy.android.repositories.address.a i(Application application, IFeatureFlags iFeatureFlags, in.swiggy.android.swiggylocation.base.a aVar) {
        return new in.swiggy.android.repositories.address.a(application, iFeatureFlags, aVar);
    }

    public static in.swiggy.android.analytics.newrelic.b j(SwiggyApplication swiggyApplication, in.swiggy.android.commoninterfaces.e eVar, dagger.a aVar, in.swiggy.android.commoninterfaces.d dVar) {
        swiggyApplication.getClass();
        eVar.getClass();
        aVar.getClass();
        dVar.getClass();
        in.swiggy.android.config.c cVar = (in.swiggy.android.config.c) eVar;
        final in.swiggy.android.analytics.newrelic.b aVar2 = !cVar.a("android_newrelic_enabled", true) ? new in.swiggy.android.feature.newrelic.a() : new in.swiggy.android.analytics.newrelic.l(swiggyApplication, cVar.a("android_newrelic_logging_fix_enabled", false));
        cVar.f39044e = new dagger.a() { // from class: in.swiggy.android.dagger.d
            @Override // dagger.a
            public final Object get() {
                return aVar2;
            }
        };
        return aVar2;
    }
}
