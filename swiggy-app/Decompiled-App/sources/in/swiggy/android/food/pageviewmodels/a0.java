package in.swiggy.android.food.pageviewmodels;

import android.content.SharedPreferences;
import android.location.LocationManager;
import com.google.common.collect.ImmutableMap;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.deliveryInstructions.api.IEditOrderApi;
import in.swiggy.android.tejas.feature.chathead.api.IChatV2Api;
import in.swiggy.android.tejas.feature.menu.outletselector.IOldOutletSelectorApi;
import in.swiggy.android.tejas.feature.order.refund.api.IRefundDetailsApi;
import in.swiggy.android.tejas.feature.otpverification.IOtpVerificationApi;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 implements dagger.internal.e {
    public static in.swiggy.android.repositories.listing.d A() {
        return new in.swiggy.android.repositories.listing.d();
    }

    public static Retrofit B(OkHttpClient okHttpClient) {
        in.swiggy.android.tejas.s.INSTANCE.getClass();
        okHttpClient.getClass();
        Retrofit.Builder builderM = in.swiggy.android.tejas.network.utils.i.m();
        builderM.client(okHttpClient);
        builderM.baseUrl("https://media-assets.swiggy.com");
        Retrofit retrofitBuild = builderM.build();
        retrofitBuild.getClass();
        return retrofitBuild;
    }

    public static in.swiggy.android.screenshotcapture.internal.upload.o C(Retrofit retrofit) {
        return (in.swiggy.android.screenshotcapture.internal.upload.o) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, in.swiggy.android.screenshotcapture.internal.upload.o.class);
    }

    public static in.swiggy.android.mxn.analytics.d D(String str, String str2, String str3, in.swiggy.android.mxn.analytics.c cVar, SharedPreferences sharedPreferences) {
        str.getClass();
        sharedPreferences.getClass();
        return new in.swiggy.android.mxn.analytics.d(str, str2, str3, cVar, sharedPreferences);
    }

    public static in.swiggy.android.imOverlay.dagger.screenNavigation.a a() {
        return new in.swiggy.android.imOverlay.dagger.screenNavigation.a();
    }

    public static y b(SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.compass.defaulting.d dVar, in.swiggy.android.feature.address.dormantNudges.a aVar, in.swiggy.android.nudgeFramework.d dVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.models.d dVar3, in.swiggy.android.differentialapps.b bVar2, f0 f0Var, FilterUiType filterUiType, in.swiggy.android.food.behaviour.b bVar3, in.swiggy.android.food.interfaces.a aVar2, in.swiggy.android.discovery.dynamicbottombar.d dVar4, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.splashcommon.b bVar4) {
        return new y(sharedPreferences, kVar, bVar, dVar, aVar, dVar2, iFeatureFlags, dVar3, bVar2, f0Var, filterUiType, bVar3, aVar2, dVar4, aVar3, bVar4);
    }

    public static in.swiggy.android.instamart.store.j c(in.swiggy.android.instamart.api.b bVar, IFeatureFlags iFeatureFlags) {
        return new in.swiggy.android.instamart.store.j(bVar, iFeatureFlags);
    }

    public static in.swiggy.android.irctc.fragment.d d(SharedPreferences sharedPreferences, com.google.android.play.core.integrity.d dVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar, in.swiggy.android.feature.address.dormantNudges.a aVar2, in.swiggy.android.nudgeFramework.d dVar2, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.commons.utils.a aVar3) {
        return new in.swiggy.android.irctc.fragment.d(sharedPreferences, dVar, aVar, aVar2, dVar2, kVar, aVar3);
    }

    public static in.swiggy.android.mvvm.viewmodels.f0 e(androidx.camera.core.imagecapture.k kVar) {
        return new in.swiggy.android.mvvm.viewmodels.f0(kVar);
    }

    public static ICartPageLifecycleObserver f(IMroCartService iMroCartService) {
        com.facebook.appevents.internal.e.i(iMroCartService);
        return iMroCartService;
    }

    public static IChatV2Api g(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IChatV2Api) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IChatV2Api.class);
    }

    public static in.swiggy.android.dish.impl.a h() {
        return new in.swiggy.android.dish.impl.a();
    }

    public static in.swiggy.android.gridsectionfactory.b i(ImmutableMap immutableMap) {
        immutableMap.getClass();
        return new in.swiggy.android.gridsectionfactory.b(immutableMap);
    }

    public static in.swiggy.android.instamart.api.a j(Retrofit retrofit) {
        retrofit.getClass();
        in.swiggy.android.instamart.api.a aVar = (in.swiggy.android.instamart.api.a) retrofit.create(in.swiggy.android.instamart.api.a.class);
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static in.swiggy.android.gridsectionfactory.reverse.c k() {
        return new in.swiggy.android.gridsectionfactory.reverse.c(kotlin.collections.a0.j(new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.oos_layout, "oos_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.inline_banner_layout, "inline_banner_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.info_widget_layout, "info_widget_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.action_card_layout, "action_card_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.description_text, "description_text"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.description_image, "description_image"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.info_layout, "info_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.external_info_layout, "external_info_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.table_layout, "table_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.table_row_item, "table_row_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.layout_im_pdp_offer_panels, "layout_im_pdp_offer_panels"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.layout_offer_panel_item, "layout_offer_panel_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.layout_product_details_cta, "layout_product_details_cta"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets_kit.d.layout_rx_desc, "layout_rx_desc"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.srp_shimmer_layout_ai, "srp_shimmer_layout_ai"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.layout_cross_sell_item, "layout_cross_sell_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.layout_im_feedback, "layout_im_feedback"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.search_no_filter_items, "search_no_filter_items"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.color_variant_layout, "color_variant_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.color_variant_item, "color_variant_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.image_variant_layout, "image_variant_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.image_variant_item, "image_variant_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.quantity_variant_layout, "quantity_variant_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.quantity_variant_item, "quantity_variant_item"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.size_variant_layout, "size_variant_layout"), new in.swiggy.android.gridsectionfactory.reverse.a(in.swiggy.android.instamart_widgets.f.size_variant_item, "size_variant_item")));
    }

    public static in.swiggy.android.fragmentservices.impl.e l(SplitPageOverlayFragment splitPageOverlayFragment, in.swiggy.koordinates.compass.core.b bVar, LocationManager locationManager, in.swiggy.android.analytics.interfaces.a aVar) {
        splitPageOverlayFragment.getClass();
        bVar.getClass();
        locationManager.getClass();
        aVar.getClass();
        return new in.swiggy.android.fragmentservices.impl.e(splitPageOverlayFragment, bVar, locationManager, aVar);
    }

    public static IOldOutletSelectorApi m(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IOldOutletSelectorApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IOldOutletSelectorApi.class);
    }

    public static in.swiggy.android.launchApi.aggregated.f n(Retrofit retrofit) {
        return (in.swiggy.android.launchApi.aggregated.f) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, in.swiggy.android.launchApi.aggregated.f.class);
    }

    public static in.swiggy.android.tejas.c o(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (in.swiggy.android.tejas.c) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, in.swiggy.android.tejas.c.class);
    }

    public static in.swiggy.android.discovery.services.d p(String str) {
        return n0.u(str, str);
    }

    public static io.reactivex.disposables.a q(IrctcFragment irctcFragment) {
        irctcFragment.getClass();
        io.reactivex.disposables.a aVar = ((in.swiggy.android.irctc.fragment.d) irctcFragment.u1()).a2;
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public static void r(in.swiggy.android.swiggylynx.network.dns.e eVar) {
        eVar.getClass();
    }

    public static void s(Retrofit retrofit) {
        in.swiggy.android.tejas.s.INSTANCE.getClass();
        retrofit.getClass();
    }

    public static IEditOrderApi t(Retrofit retrofit) {
        in.swiggy.android.tejas.deliveryInstructions.b.Dependencies.getClass();
        retrofit.getClass();
        IEditOrderApi iEditOrderApi = (IEditOrderApi) retrofit.create(IEditOrderApi.class);
        com.facebook.appevents.internal.e.i(iEditOrderApi);
        return iEditOrderApi;
    }

    public static IRefundDetailsApi u(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IRefundDetailsApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IRefundDetailsApi.class);
    }

    public static io.reactivex.processors.c v() {
        return new io.reactivex.processors.c();
    }

    public static void w(Retrofit retrofit) {
        in.swiggy.android.tejas.s.INSTANCE.getClass();
        retrofit.getClass();
    }

    public static in.swiggy.android.feature.search.collections.e x(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static in.swiggy.android.feature.search.collections.e y(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.p.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
    }

    public static IOtpVerificationApi z(Retrofit retrofit) {
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return (IOtpVerificationApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IOtpVerificationApi.class);
    }
}
