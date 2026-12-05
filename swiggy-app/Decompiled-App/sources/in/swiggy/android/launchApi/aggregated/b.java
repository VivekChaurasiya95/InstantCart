package in.swiggy.android.launchApi.aggregated;

import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.lottieloader.k;
import in.swiggy.android.mvvm.viewmodels.address.g;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.deliveryInstructions.api.ISingleOrderApi;
import in.swiggy.android.tejas.feature.address.v2.api.IAddressMapsProtoApi;
import in.swiggy.android.tejas.feature.aggregratedEntity.IAggregatedEntityAPI;
import in.swiggy.android.tejas.feature.auth.api.IShellLoginApi;
import in.swiggy.android.tejas.feature.dataplatform.api.IMessageApi;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.IPageSkeletonAPI;
import in.swiggy.android.tejas.feature.home.IDiscoveryJsonApi;
import in.swiggy.android.tejas.feature.locationbased.ILocationBasedFeatureAPI;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.android.tejas.feature.menu.outletselector.IOutletSelectorApi;
import in.swiggy.android.tejas.feature.moneta.IMonetaAPI;
import in.swiggy.android.tejas.feature.offers.IOffersApi;
import in.swiggy.android.tejas.feature.order.refund.api.IDashRefundDetailsApi;
import in.swiggy.android.tejas.feature.relayvendor.api.IRelayVendorApi;
import in.swiggy.android.tejas.feature.relevance.IRelevanceAPI;
import in.swiggy.android.tejas.network.utils.i;
import in.swiggy.android.tejas.payment.IRefundsAPI;
import in.swiggy.android.tejas.s;
import in.swiggy.android.tejas.shareaddress.api.IAddressDeepLinkApi;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements dagger.internal.e {
    public static IRelevanceAPI A(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.home.e.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IRelevanceAPI.class);
        objCreate.getClass();
        return (IRelevanceAPI) objCreate;
    }

    public static in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a B() {
        return new in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a();
    }

    public static ISingleOrderApi C(Retrofit retrofit) {
        in.swiggy.android.tejas.deliveryInstructions.b.Dependencies.getClass();
        retrofit.getClass();
        ISingleOrderApi iSingleOrderApi = (ISingleOrderApi) retrofit.create(ISingleOrderApi.class);
        com.facebook.appevents.internal.e.i(iSingleOrderApi);
        return iSingleOrderApi;
    }

    public static IShellLoginApi D(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.auth.di.b.Companion.getClass();
        retrofit.getClass();
        IShellLoginApi iShellLoginApi = (IShellLoginApi) retrofit.create(IShellLoginApi.class);
        com.facebook.appevents.internal.e.i(iShellLoginApi);
        return iShellLoginApi;
    }

    public static k a(in.swiggy.android.commons.utils.contextservice.c cVar) {
        return new k(cVar);
    }

    public static g b(androidx.camera.core.imagecapture.k kVar) {
        return new g(kVar);
    }

    public static in.swiggy.android.mvvm.viewmodels.settings.b c() {
        return new in.swiggy.android.mvvm.viewmodels.settings.b();
    }

    public static in.swiggy.android.suggesterpage.viewmodel.d d(in.swiggy.android.suggesterpage.services.a aVar, in.swiggy.android.searchsuggestion.usecases.a aVar2, in.swiggy.android.commons.utils.a aVar3, c0 c0Var) {
        return new in.swiggy.android.suggesterpage.viewmodel.d(aVar, aVar2, aVar3, c0Var);
    }

    public static IAggregatedEntityAPI e(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.aggregratedEntity.a.INSTANCE.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IAggregatedEntityAPI.class);
        objCreate.getClass();
        return (IAggregatedEntityAPI) objCreate;
    }

    public static in.swiggy.android.menupage.menuclickservice.a f(MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment, in.swiggy.android.deeplink.c cVar, in.swiggy.android.commoninterfaces.a aVar) {
        menuItemDetailsBottomSheetV4Fragment.getClass();
        cVar.getClass();
        aVar.getClass();
        return new in.swiggy.android.menupage.menuclickservice.a(menuItemDetailsBottomSheetV4Fragment, cVar, aVar);
    }

    public static IInstamartCartOperationsService g(IMroCartService iMroCartService) {
        com.facebook.appevents.internal.e.i(iMroCartService);
        return iMroCartService;
    }

    public static IMenuListingAPI h(Retrofit retrofit) {
        return (IMenuListingAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IMenuListingAPI.class);
    }

    public static IOffersApi i(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IOffersApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IOffersApi.class);
    }

    public static IOutletSelectorApi j(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IOutletSelectorApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IOutletSelectorApi.class);
    }

    public static IPageSkeletonAPI k(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.discovery.pageskeleton.b.Companion.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IPageSkeletonAPI.class);
        objCreate.getClass();
        return (IPageSkeletonAPI) objCreate;
    }

    public static in.swiggy.android.pnrscan.network.a l(Retrofit retrofit) {
        retrofit.getClass();
        in.swiggy.android.pnrscan.network.a aVar = (in.swiggy.android.pnrscan.network.a) retrofit.create(in.swiggy.android.pnrscan.network.a.class);
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static in.swiggy.android.swiggylynx.network.b m(OkHttpClient okHttpClient, IFeatureFlags iFeatureFlags) {
        okHttpClient.getClass();
        iFeatureFlags.getClass();
        return new in.swiggy.android.swiggylynx.network.b(okHttpClient, iFeatureFlags);
    }

    public static IAddressDeepLinkApi n(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.address.v2.di.b.Dependencies.getClass();
        retrofit.getClass();
        IAddressDeepLinkApi iAddressDeepLinkApi = (IAddressDeepLinkApi) retrofit.create(IAddressDeepLinkApi.class);
        com.facebook.appevents.internal.e.i(iAddressDeepLinkApi);
        return iAddressDeepLinkApi;
    }

    public static IAddressMapsProtoApi o(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.address.v2.di.b.Dependencies.getClass();
        retrofit.getClass();
        IAddressMapsProtoApi iAddressMapsProtoApi = (IAddressMapsProtoApi) retrofit.create(IAddressMapsProtoApi.class);
        com.facebook.appevents.internal.e.i(iAddressMapsProtoApi);
        return iAddressMapsProtoApi;
    }

    public static e p(Retrofit retrofit) {
        return (e) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, e.class);
    }

    public static Retrofit q(OkHttpClient okHttpClient, in.swiggy.android.tejas.api.a aVar) {
        s.INSTANCE.getClass();
        okHttpClient.getClass();
        aVar.getClass();
        Retrofit.Builder builderM = i.m();
        builderM.converterFactories().clear();
        builderM.addConverterFactory(i.k());
        return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar).b, builderM.client(okHttpClient), "https://tns.swiggy.com/");
    }

    public static IDashRefundDetailsApi r(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IDashRefundDetailsApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IDashRefundDetailsApi.class);
    }

    public static Retrofit s(OkHttpClient okHttpClient) {
        s.INSTANCE.getClass();
        okHttpClient.getClass();
        Retrofit.Builder builderM = i.m();
        builderM.client(okHttpClient);
        builderM.baseUrl("https://media-assets.swiggy.com");
        Retrofit retrofitBuild = builderM.build();
        retrofitBuild.getClass();
        return retrofitBuild;
    }

    public static IDiscoveryJsonApi t(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.home.a aVar = in.swiggy.android.tejas.feature.home.a.INSTANCE;
        return (IDiscoveryJsonApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IDiscoveryJsonApi.class);
    }

    public static ILocationBasedFeatureAPI u(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.locationbased.c cVar = in.swiggy.android.tejas.feature.locationbased.c.INSTANCE;
        return (ILocationBasedFeatureAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ILocationBasedFeatureAPI.class);
    }

    public static IMessageApi v(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.dataplatform.c cVar = in.swiggy.android.tejas.feature.dataplatform.c.INSTANCE;
        return (IMessageApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IMessageApi.class);
    }

    public static IMonetaAPI w(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IMonetaAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IMonetaAPI.class);
    }

    public static in.swiggy.android.nudgeFramework.network.api.a x(Retrofit retrofit) {
        retrofit.getClass();
        in.swiggy.android.nudgeFramework.network.api.a aVar = (in.swiggy.android.nudgeFramework.network.api.a) retrofit.create(in.swiggy.android.nudgeFramework.network.api.a.class);
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static IRefundsAPI y(Retrofit retrofit) {
        s.INSTANCE.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IRefundsAPI.class);
        objCreate.getClass();
        return (IRefundsAPI) objCreate;
    }

    public static IRelayVendorApi z(Retrofit retrofit) {
        in.swiggy.android.tejas.feature.relayvendor.module.a aVar = in.swiggy.android.tejas.feature.relayvendor.module.a.INSTANCE;
        retrofit.getClass();
        IRelayVendorApi iRelayVendorApi = (IRelayVendorApi) retrofit.create(IRelayVendorApi.class);
        com.facebook.appevents.internal.e.i(iRelayVendorApi);
        return iRelayVendorApi;
    }
}
