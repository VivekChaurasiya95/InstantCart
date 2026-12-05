package in.swiggy.android.tejas.dinersone.feature.dineout;

import android.content.Context;
import android.location.LocationManager;
import dagger.internal.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.model.PreInflationPriority;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.tejas.apiServices.g;
import in.swiggy.android.tejas.apiServices.i;
import in.swiggy.android.tejas.commons.feature.dineout.favourite.IDineoutFavouriteApi;
import in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsJsonApi;
import in.swiggy.android.tejas.feature.auth.api.IOtpVerifyApi;
import in.swiggy.android.tejas.feature.home.IDiscoveryAPI;
import in.swiggy.android.tejas.feature.home.signal.ISignalAPI;
import in.swiggy.android.tejas.feature.menu.IFavouriteAPI;
import in.swiggy.android.tejas.feature.menu.explicitsignals.IDislikeApi;
import in.swiggy.android.tejas.feature.menu.swiggydirect.api.IBrandApi;
import in.swiggy.android.tejas.feature.referral.api.IReferralApi;
import in.swiggy.android.tejas.feature.settings.api.ISettingsApi;
import in.swiggy.android.tejas.feature.user.IProfileApi;
import in.swiggy.android.tejas.feature.user.x;
import in.swiggy.android.tejas.im.preselect.IPreSelectApi;
import in.swiggy.android.tejas.im.preselect.PreSelectApiModule;
import in.swiggy.android.tejas.oldapi.b;
import in.swiggy.android.tejas.print.api.IPrintApi;
import in.swiggy.android.tejas.rating.IRatingApi;
import in.swiggy.android.tejas.transformer.c;
import in.swiggy.android.widget.clustercard.y;
import in.swiggy.android.widget.rxcards.f;
import java.io.File;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.z;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import org.apache.commons.io.FileUtils;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements e {
    public static ISignalAPI A(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.home.e.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(ISignalAPI.class);
        objCreate.getClass();
        return (ISignalAPI) objCreate;
    }

    public static void B(Retrofit retrofit) {
        b.Companion.getClass();
        retrofit.getClass();
        retrofit.create(i.class).getClass();
        throw new ClassCastException();
    }

    public static in.swiggy.android.track.viewmodels.v3.directions.api.a C(OkHttpClient okHttpClient, in.swiggy.android.tejas.api.a aVar) {
        okHttpClient.getClass();
        aVar.getClass();
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.client(okHttpClient);
        in.swiggy.android.tejas.network.kotlinxSerialization.a.Companion.getClass();
        builder.addConverterFactory(new in.swiggy.android.tejas.network.kotlinxSerialization.a(0));
        ((in.swiggy.android.dependencyconfig.b) aVar).b.getClass();
        builder.baseUrl("https://maps.swiggy.com/");
        Retrofit retrofitBuild = builder.build();
        retrofitBuild.getClass();
        in.swiggy.android.track.viewmodels.v3.directions.api.a aVar2 = (in.swiggy.android.track.viewmodels.v3.directions.api.a) retrofitBuild.create(in.swiggy.android.track.viewmodels.v3.directions.api.a.class);
        com.facebook.appevents.internal.e.i(aVar2);
        return aVar2;
    }

    public static IReferralApi D(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.referral.di.b.Companion.getClass();
        retrofit.getClass();
        IReferralApi iReferralApi = (IReferralApi) retrofit.create(IReferralApi.class);
        com.facebook.appevents.internal.e.i(iReferralApi);
        return iReferralApi;
    }

    public static in.swiggy.android.utils.locationdefaulting.a a(Context context, LocationManager locationManager, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar, d dVar, in.swiggy.android.commoninterfaces.d dVar2, IFeatureFlags iFeatureFlags) {
        return new in.swiggy.android.utils.locationdefaulting.a(context, locationManager, aVar, dVar, dVar2, iFeatureFlags);
    }

    public static IOtpVerifyApi b(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.auth.di.b.Companion.getClass();
        retrofit.getClass();
        IOtpVerifyApi iOtpVerifyApi = (IOtpVerifyApi) retrofit.create(IOtpVerifyApi.class);
        com.facebook.appevents.internal.e.i(iOtpVerifyApi);
        return iOtpVerifyApi;
    }

    public static in.swiggy.android.utils.appupdates.b c(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, in.swiggy.android.commons.utils.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        int i2 = in.swiggy.android.utils.appupdates.a.f67990a[((in.swiggy.android.dependencyconfig.d) aVar4).a().ordinal()];
        if (i2 == 1) {
            Object obj = aVar2.get();
            obj.getClass();
            return (in.swiggy.android.utils.appupdates.b) obj;
        }
        if (i2 != 2) {
            Object obj2 = aVar.get();
            obj2.getClass();
            return (in.swiggy.android.utils.appupdates.b) obj2;
        }
        Object obj3 = aVar3.get();
        obj3.getClass();
        return (in.swiggy.android.utils.appupdates.b) obj3;
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b d() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.BOLT_COLLECTION_PARENT, a0.j(new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.item_rdg_layout, new in.swiggy.android.commonsui.model.a(0, 2)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(f.item_horizontal_restaurant_dish_layout, new in.swiggy.android.commonsui.model.a(0, 6))));
    }

    public static IBrandApi e(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.menu.swiggydirect.di.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IBrandApi.class);
        objCreate.getClass();
        return (IBrandApi) objCreate;
    }

    public static Cache f(Context context) {
        in.swiggy.android.tejas.network.retrofit.di.a.INSTANCE.getClass();
        context.getClass();
        return new Cache(new File(context.getCacheDir(), "dynamic_widget_okhttp_cache"), FileUtils.ONE_MB);
    }

    public static in.swiggy.android.tejas.feature.crosspollination.a g(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.crosspollination.module.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(in.swiggy.android.tejas.feature.crosspollination.a.class);
        objCreate.getClass();
        return (in.swiggy.android.tejas.feature.crosspollination.a) objCreate;
    }

    public static in.swiggy.android.gridsectionfactory.di.prefetch.b h(in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_HOME_LAUNCH, ((in.swiggy.android.repositories.saveablecontexts.f) aVar).T() ? z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(y.grid_item_widget, new in.swiggy.android.commonsui.model.a(0, 7, PreInflationPriority.FIRST_FOLD))) : EmptyList.f87280a);
    }

    public static c i(in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.d dVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.e eVar) {
        in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.c.INSTANCE.getClass();
        return new c(dVar, eVar);
    }

    public static Cache j(Context context) {
        in.swiggy.android.tejas.network.retrofit.di.a.INSTANCE.getClass();
        context.getClass();
        return new Cache(new File(context.getCacheDir(), "rive_okhttp_cache"), 10485760L);
    }

    public static ISettingsApi k(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.settings.di.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(ISettingsApi.class);
        objCreate.getClass();
        return (ISettingsApi) objCreate;
    }

    public static IDiscoveryAPI l(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.home.a aVar = in.swiggy.android.tejas.feature.home.a.INSTANCE;
        return (IDiscoveryAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IDiscoveryAPI.class);
    }

    public static IAddressMapsJsonApi m(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.address.v2.di.b.Dependencies.getClass();
        retrofit.getClass();
        IAddressMapsJsonApi iAddressMapsJsonApi = (IAddressMapsJsonApi) retrofit.create(IAddressMapsJsonApi.class);
        com.facebook.appevents.internal.e.i(iAddressMapsJsonApi);
        return iAddressMapsJsonApi;
    }

    public static in.swiggy.android.tejas.apiServices.b n(Retrofit retrofit) {
        b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(in.swiggy.android.tejas.apiServices.b.class);
        objCreate.getClass();
        return (in.swiggy.android.tejas.apiServices.b) objCreate;
    }

    public static IDislikeApi o(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.menu.explicitsignals.b.INSTANCE.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IDislikeApi.class);
        objCreate.getClass();
        return (IDislikeApi) objCreate;
    }

    public static in.swiggy.android.tejas.apiServices.d p(Retrofit retrofit) {
        b.Companion.getClass();
        Object objCreate = retrofit.create(in.swiggy.android.tejas.apiServices.d.class);
        objCreate.getClass();
        return (in.swiggy.android.tejas.apiServices.d) objCreate;
    }

    public static in.swiggy.android.track.addressUpdate.api.a q(Retrofit retrofit) {
        retrofit.getClass();
        in.swiggy.android.track.addressUpdate.api.a aVar = (in.swiggy.android.track.addressUpdate.api.a) retrofit.create(in.swiggy.android.track.addressUpdate.api.a.class);
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static in.swiggy.android.track.addressUpdate.api.c r(Retrofit retrofit) {
        in.swiggy.android.track.addressUpdate.api.c cVar = (in.swiggy.android.track.addressUpdate.api.c) retrofit.create(in.swiggy.android.track.addressUpdate.api.c.class);
        com.facebook.appevents.internal.e.i(cVar);
        return cVar;
    }

    public static IDineoutFavouriteApi s(Retrofit retrofit) {
        IDineoutFavouriteApi iDineoutFavouriteApiProvidesFavouriteAPI = DineoutFavouriteApiModule.providesFavouriteAPI(retrofit);
        com.facebook.appevents.internal.e.i(iDineoutFavouriteApiProvidesFavouriteAPI);
        return iDineoutFavouriteApiProvidesFavouriteAPI;
    }

    public static IFavouriteAPI t(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.menu.a aVar = in.swiggy.android.tejas.feature.menu.a.INSTANCE;
        return (IFavouriteAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IFavouriteAPI.class);
    }

    public static g u(Retrofit retrofit) {
        b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(g.class);
        objCreate.getClass();
        return (g) objCreate;
    }

    public static IPreSelectApi v(Retrofit retrofit) {
        IPreSelectApi iPreSelectApiProvidesPreSelectApi = PreSelectApiModule.providesPreSelectApi(retrofit);
        com.facebook.appevents.internal.e.i(iPreSelectApiProvidesPreSelectApi);
        return iPreSelectApiProvidesPreSelectApi;
    }

    public static IPrintApi w(Retrofit retrofit) {
        in.swiggy.android.tejas.print.module.b.Dependencies.getClass();
        retrofit.getClass();
        IPrintApi iPrintApi = (IPrintApi) retrofit.create(IPrintApi.class);
        com.facebook.appevents.internal.e.i(iPrintApi);
        return iPrintApi;
    }

    public static IProfileApi x(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.address.v2.di.b.Dependencies.getClass();
        retrofit.getClass();
        IProfileApi iProfileApi = (IProfileApi) retrofit.create(IProfileApi.class);
        com.facebook.appevents.internal.e.i(iProfileApi);
        return iProfileApi;
    }

    public static IProfileApi y(Retrofit retrofit) {
        x.Dependencies.getClass();
        retrofit.getClass();
        IProfileApi iProfileApi = (IProfileApi) retrofit.create(IProfileApi.class);
        com.facebook.appevents.internal.e.i(iProfileApi);
        return iProfileApi;
    }

    public static IRatingApi z(Retrofit retrofit) {
        in.swiggy.android.tejas.rating.module.b.Dependencies.getClass();
        retrofit.getClass();
        IRatingApi iRatingApi = (IRatingApi) retrofit.create(IRatingApi.class);
        com.facebook.appevents.internal.e.i(iRatingApi);
        return iRatingApi;
    }
}
