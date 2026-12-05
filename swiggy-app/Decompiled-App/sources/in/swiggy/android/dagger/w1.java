package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplink.IDeepLinkProcessor;
import in.swiggy.android.deeplinks.processor.AppLinkProcessor;
import in.swiggy.android.deeplinks.processor.AppUpdateLinkProcessor;
import in.swiggy.android.deeplinks.processor.BookingListLinkProcessor;
import in.swiggy.android.deeplinks.processor.CartLinkProcessor;
import in.swiggy.android.deeplinks.processor.CategoryListingHalfCardProcessor;
import in.swiggy.android.deeplinks.processor.ChatBotScreenLinkProcessor;
import in.swiggy.android.deeplinks.processor.ChatLinkProcessor;
import in.swiggy.android.deeplinks.processor.CityGuideLinkProcessor;
import in.swiggy.android.deeplinks.processor.CityLinkProcessor;
import in.swiggy.android.deeplinks.processor.CityRestLinkProcessor;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.CombinedInventoryLinkProcessor;
import in.swiggy.android.deeplinks.processor.ComposeWidgetsLinkProcessor;
import in.swiggy.android.deeplinks.processor.CopyTextLinkProcessor;
import in.swiggy.android.deeplinks.processor.DailyDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.DialerLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutGalleryLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutGalleryLinkResolver;
import in.swiggy.android.deeplinks.processor.DineoutScenesLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutSeoLinkProcessor;
import in.swiggy.android.deeplinks.processor.DinersCartLinkProcessor;
import in.swiggy.android.deeplinks.processor.DinersLinkProcessor;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.deeplinks.processor.EdmLinkProcessor;
import in.swiggy.android.deeplinks.processor.EventsDetailLinkProcessor;
import in.swiggy.android.deeplinks.processor.ExploreLinkProcessor;
import in.swiggy.android.deeplinks.processor.FullScreenGalleryLinkProcessor;
import in.swiggy.android.deeplinks.processor.GiftCardOrdersProcessor;
import in.swiggy.android.deeplinks.processor.HdfcCreditCardLinkProcessor;
import in.swiggy.android.deeplinks.processor.HomeLinkProcessor;
import in.swiggy.android.deeplinks.processor.InsanelygoodLinkProcessor;
import in.swiggy.android.deeplinks.processor.InstaMaxLinkProcessor;
import in.swiggy.android.deeplinks.processor.IrctcLinkProcessor;
import in.swiggy.android.deeplinks.processor.LandingCollectionDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.ManageAddressLinkProcessor;
import in.swiggy.android.deeplinks.processor.MapsLinkProcessor;
import in.swiggy.android.deeplinks.processor.MenuRestInfoLinkProcessor;
import in.swiggy.android.deeplinks.processor.MovieBeamAddAddressLinkProcessor;
import in.swiggy.android.deeplinks.processor.MovieBeamQRScanLinkProcessor;
import in.swiggy.android.deeplinks.processor.NearMeLinkProcessor;
import in.swiggy.android.deeplinks.processor.OpenAppProcessor;
import in.swiggy.android.deeplinks.processor.OrderDetailLinkProcessor;
import in.swiggy.android.deeplinks.processor.PayBillDineoutLinkProcessor;
import in.swiggy.android.deeplinks.processor.PaymentDeepLinkProcessor;
import in.swiggy.android.deeplinks.processor.PrintDocumentLinkProcessor;
import in.swiggy.android.deeplinks.processor.PrintPageProcessor;
import in.swiggy.android.deeplinks.processor.RatingSampleDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.ReelsLinkProcessor;
import in.swiggy.android.deeplinks.processor.RefundsHistoryProcessor;
import in.swiggy.android.deeplinks.processor.ReorderOnSearchLinkProcessor;
import in.swiggy.android.deeplinks.processor.RequestAddressLinkProcessor;
import in.swiggy.android.deeplinks.processor.RestaurantListLinkProcessor;
import in.swiggy.android.deeplinks.processor.ScratchCardLinkProcessor;
import in.swiggy.android.deeplinks.processor.SelectAddressLinkProcessor;
import in.swiggy.android.deeplinks.processor.SeoCityOrderOnlineLinkProcessor;
import in.swiggy.android.deeplinks.processor.SeoDishCuisineLinkProcessor;
import in.swiggy.android.deeplinks.processor.SeoRestaurantLinkProcessor;
import in.swiggy.android.deeplinks.processor.SeoSearchLinkProcessor;
import in.swiggy.android.deeplinks.processor.SeoWebLinkProcessor;
import in.swiggy.android.deeplinks.processor.SettingLinkProcessor;
import in.swiggy.android.deeplinks.processor.ShareFeatureLinkProcessor;
import in.swiggy.android.deeplinks.processor.ShoppingListProcessor;
import in.swiggy.android.deeplinks.processor.ShoppingListSearchLinkProcessor;
import in.swiggy.android.deeplinks.processor.ShoppingListV2Processor;
import in.swiggy.android.deeplinks.processor.SubscriptionPurchaseProcessor;
import in.swiggy.android.deeplinks.processor.SuperLinkProcessor;
import in.swiggy.android.deeplinks.processor.SuperPlanHalfCardLinkProcessor;
import in.swiggy.android.deeplinks.processor.SuperV2LinkProcessor;
import in.swiggy.android.deeplinks.processor.SupportLinkProcessor;
import in.swiggy.android.deeplinks.processor.SwiggyRateAppDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.TimelineByUserTypeProcessor;
import in.swiggy.android.deeplinks.processor.TimelineLinkProcessor;
import in.swiggy.android.deeplinks.processor.TrackLinkOnWebViewProcessor;
import in.swiggy.android.deeplinks.processor.TrackLinkProcessor;
import in.swiggy.android.deeplinks.processor.UserPhoneConsentDeeplinkProcessor;
import in.swiggy.android.deeplinks.processor.WebLinkProcessor;
import in.swiggy.android.deeplinks.processor.WebLinkProcessorV2;
import in.swiggy.android.deeplinks.resolver.AppLinkResolver;
import in.swiggy.android.deeplinks.resolver.AppUpdateLinkResolver;
import in.swiggy.android.deeplinks.resolver.BookingListLinkResolver;
import in.swiggy.android.deeplinks.resolver.CategoryListingHalfCardResolver;
import in.swiggy.android.deeplinks.resolver.ChatBotScreenResolver;
import in.swiggy.android.deeplinks.resolver.ChatLinkResolver;
import in.swiggy.android.deeplinks.resolver.CityGuideLinkResolver;
import in.swiggy.android.deeplinks.resolver.CityLinkResolver;
import in.swiggy.android.deeplinks.resolver.CityRestLinkResolver;
import in.swiggy.android.deeplinks.resolver.CombinedInventoryLinkResolver;
import in.swiggy.android.deeplinks.resolver.ComposeWidgetsLinkResolver;
import in.swiggy.android.deeplinks.resolver.CopyTextLinkResolver;
import in.swiggy.android.deeplinks.resolver.DailyDeeplinkResolver;
import in.swiggy.android.deeplinks.resolver.DashWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.DialerLinkResolver;
import in.swiggy.android.deeplinks.resolver.DineoutScenesLinkResolver;
import in.swiggy.android.deeplinks.resolver.DineoutSeoLinkResolver;
import in.swiggy.android.deeplinks.resolver.DinersCartLinkResolver;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenLinkResolver;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.deeplinks.resolver.DynamicWidgetLinkResolver;
import in.swiggy.android.deeplinks.resolver.EditReceiverDetailsResolver;
import in.swiggy.android.deeplinks.resolver.EdmLinkResolver;
import in.swiggy.android.deeplinks.resolver.EventsDetailLinkResolver;
import in.swiggy.android.deeplinks.resolver.ExploreLinkResolver;
import in.swiggy.android.deeplinks.resolver.FullScreenGalleryLinkResolver;
import in.swiggy.android.deeplinks.resolver.GenieWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.GiftCardOrdersResolver;
import in.swiggy.android.deeplinks.resolver.HdfcCreditCardLinkResolver;
import in.swiggy.android.deeplinks.resolver.HomeLinkResolver;
import in.swiggy.android.deeplinks.resolver.InsanelyGoodLinkResolver;
import in.swiggy.android.deeplinks.resolver.InstaMaxLinkResolver;
import in.swiggy.android.deeplinks.resolver.InstamartWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.IrctcLinkResolver;
import in.swiggy.android.deeplinks.resolver.LandingCollectionDeeplinkResolver;
import in.swiggy.android.deeplinks.resolver.ManageAddressLinkResolver;
import in.swiggy.android.deeplinks.resolver.MapsLinkResolver;
import in.swiggy.android.deeplinks.resolver.MenuRestInfoLinkResolver;
import in.swiggy.android.deeplinks.resolver.MovieBeamAddAddressLinkResolver;
import in.swiggy.android.deeplinks.resolver.MovieBeamQRScanLinkResolver;
import in.swiggy.android.deeplinks.resolver.NearMeLinkResolver;
import in.swiggy.android.deeplinks.resolver.OpenAppResolver;
import in.swiggy.android.deeplinks.resolver.PayBillDineoutLinkResolver;
import in.swiggy.android.deeplinks.resolver.PaymentDeepLinkResolverImpl;
import in.swiggy.android.deeplinks.resolver.PrintDocumentLinkResolver;
import in.swiggy.android.deeplinks.resolver.PrintPageResolver;
import in.swiggy.android.deeplinks.resolver.RatingSampleResolver;
import in.swiggy.android.deeplinks.resolver.ReelsLinkResolver;
import in.swiggy.android.deeplinks.resolver.RefundsHistoryLinkResolver;
import in.swiggy.android.deeplinks.resolver.ReorderOnSearchLinkResolver;
import in.swiggy.android.deeplinks.resolver.RequestAddressLinkResolver;
import in.swiggy.android.deeplinks.resolver.RestaurantListLinkResolver;
import in.swiggy.android.deeplinks.resolver.ScratchCardLinkResolver;
import in.swiggy.android.deeplinks.resolver.SelectAddressLinkResolver;
import in.swiggy.android.deeplinks.resolver.SeoCityOrderOnlineLinkResolver;
import in.swiggy.android.deeplinks.resolver.SeoDishCuisineLinkResolver;
import in.swiggy.android.deeplinks.resolver.SeoRestaurantLinkResolver;
import in.swiggy.android.deeplinks.resolver.SeoSearchLinkResolver;
import in.swiggy.android.deeplinks.resolver.SeoWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.SettingLinkResolver;
import in.swiggy.android.deeplinks.resolver.ShareFeatureDeeplinkResolver;
import in.swiggy.android.deeplinks.resolver.ShoppingListResolver;
import in.swiggy.android.deeplinks.resolver.ShoppingListSearchResolver;
import in.swiggy.android.deeplinks.resolver.ShoppingListV2Resolver;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.deeplinks.resolver.SuperLinkResolver;
import in.swiggy.android.deeplinks.resolver.SuperPlanHalfCardDeeplinkResolver;
import in.swiggy.android.deeplinks.resolver.SuperV2LinkResolver;
import in.swiggy.android.deeplinks.resolver.SupportLinkResolver;
import in.swiggy.android.deeplinks.resolver.SwiggyRateAppDeeplinkResolver;
import in.swiggy.android.deeplinks.resolver.TimelineByUserTypeResolver;
import in.swiggy.android.deeplinks.resolver.TimelineLinkResolver;
import in.swiggy.android.deeplinks.resolver.TrackLinkOnWebViewResolver;
import in.swiggy.android.deeplinks.resolver.TrackLinkResolver;
import in.swiggy.android.deeplinks.resolver.UserPhoneConsentDeeplinkResolver;
import in.swiggy.android.deeplinks.resolver.WebLinkResolver;
import in.swiggy.android.deeplinks.resolver.WebLinkResolverV2;
import in.swiggy.android.deeplinks.resolver.interfaces.ICollectionLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.IDinersLinkResolver;
import in.swiggy.android.dodigitalmenu.deeplink.DineoutDigitalMenuResolver;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.foodcart.deeplinks.resolver.CartLinkResolver;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.MvvmSwiggyBottomSheetFragment;
import in.swiggy.android.imOverlay.deeplink.MiniOverlayLinkProcessor;
import in.swiggy.android.imOverlay.deeplink.MiniOverlayLinkResolver;
import in.swiggy.android.imPdp.deeplink.GiftCardCustomizeProcessor;
import in.swiggy.android.imPdp.deeplink.GiftCardCustomizeResolver;
import in.swiggy.android.imPdp.deeplink.NativePDPProcessor;
import in.swiggy.android.imPdp.deeplink.NativePDPResolver;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderLinkProcessor;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderLinkResolver;
import in.swiggy.android.instamartcommons.imReels.deeplink.ImReelsLinkLinkResolver;
import in.swiggy.android.instamartcommons.imReels.deeplink.ImReelsLinkProcessor;
import in.swiggy.android.menupage.deeplinks.processor.MenuLinkProcessor;
import in.swiggy.android.menupage.deeplinks.processor.RestLinkProcessor;
import in.swiggy.android.menupage.deeplinks.resolver.MenuLinkResolver;
import in.swiggy.android.menupage.deeplinks.resolver.RestLinkResolver;
import in.swiggy.android.orderdetails.deeplinks.resolver.OrderDetailLinkResolver;
import in.swiggy.android.ratingpage.deeplink.processors.RatingDeeplinkProcessor;
import in.swiggy.android.ratingpage.deeplink.resolvers.RatingLinkResolver;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.suggesterpage.deeplinks.processor.SuggesterLinkProcessor;
import in.swiggy.android.suggesterpage.deeplinks.resolver.SuggesterLinkResolver;
import in.swiggy.android.tejas.apiinterface.ICheckoutClientCartApi;
import in.swiggy.android.tejas.deliveryInstructions.api.IEditOrderApi;
import in.swiggy.android.tejas.deliveryInstructions.api.ISingleOrderApi;
import in.swiggy.android.tejas.feature.aggregratedEntity.IAggregatedEntityAPI;
import in.swiggy.android.tejas.feature.listing.doubleverifytracker.interfaces.IThirdPartyAdsTrackerApi;
import in.swiggy.android.tejas.feature.menu.outletselector.IOldOutletSelectorApi;
import in.swiggy.android.tejas.feature.menu.outletselector.IOutletSelectorApi;
import in.swiggy.android.tejas.feature.recommends.IKmmRecommendsApi;
import in.swiggy.android.tejas.feature.recommends.IRecommendsApi;
import in.swiggy.android.tejas.feature.scratchcards.api.IRewardOfferApi;
import in.swiggy.android.tejas.ozone.api.IInAppUPIApi;
import in.swiggy.android.tejas.ozone.api.IOzoneApi;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class w1 implements i {
    public final dagger.internal.e A;
    public final dagger.internal.a A0;
    public final dagger.internal.e A1;
    public final dagger.internal.e A2;
    public final v1 A3;
    public final v1 A4;
    public final dagger.internal.c A5;
    public dagger.internal.e A6;
    public dagger.internal.e A7;
    public v1 A8;
    public dagger.internal.e A9;
    public dagger.internal.e Aa;
    public dagger.internal.e Ab;
    public final dagger.internal.e B;
    public final dagger.internal.e B2;
    public final dagger.internal.e B3;
    public final v1 B4;
    public final v1 B5;
    public v1 B6;
    public dagger.internal.e B7;
    public dagger.internal.e B8;
    public dagger.internal.e B9;
    public dagger.internal.e Ba;
    public dagger.internal.e Bb;
    public final dagger.internal.e C;
    public final dagger.internal.e C0;
    public final dagger.internal.e C1;
    public final v1 C2;
    public final dagger.internal.e C3;
    public final v1 C4;
    public final v1 C5;
    public dagger.internal.e C6;
    public dagger.internal.e C7;
    public dagger.internal.e C8;
    public dagger.internal.e C9;
    public dagger.internal.e Ca;
    public dagger.internal.e Cb;
    public final dagger.internal.e D;
    public final v1 D2;
    public final v1 D3;
    public final v1 D4;
    public final dagger.internal.e D5;
    public dagger.internal.e D6;
    public dagger.internal.e D7;
    public dagger.internal.e D8;
    public v1 D9;
    public dagger.internal.e Da;
    public v1 Db;
    public final dagger.internal.e E;
    public final dagger.internal.e E2;
    public final dagger.internal.e E3;
    public final v1 E4;
    public final dagger.internal.e E5;
    public dagger.internal.e E6;
    public dagger.internal.e E7;
    public dagger.internal.e E8;
    public dagger.internal.e E9;
    public dagger.internal.e Ea;
    public dagger.internal.e Eb;
    public final v1 F;
    public final dagger.internal.e F2;
    public final v1 F3;
    public final v1 F4;
    public final v1 F5;
    public dagger.internal.e F6;
    public dagger.internal.c F7;
    public dagger.internal.e F8;
    public dagger.internal.e F9;
    public dagger.internal.e Fa;
    public dagger.internal.e Fb;
    public final dagger.internal.e G;
    public final dagger.internal.e G2;
    public final dagger.internal.e G3;
    public final v1 G4;
    public final v1 G5;
    public dagger.internal.e G6;
    public dagger.internal.e G7;
    public dagger.internal.e G8;
    public dagger.internal.e G9;
    public dagger.internal.e Ga;
    public v1 Gb;
    public final dagger.internal.e H;
    public final dagger.internal.e H2;
    public final dagger.internal.e H3;
    public final v1 H4;
    public final dagger.internal.e H5;
    public dagger.internal.e H6;
    public dagger.internal.e H7;
    public dagger.internal.e H8;
    public dagger.internal.e H9;
    public dagger.internal.e Ha;
    public dagger.internal.e Hb;
    public final dagger.internal.e I;
    public final dagger.internal.e I2;
    public final v1 I3;
    public final v1 I4;
    public final dagger.internal.e I5;
    public dagger.internal.e I6;
    public dagger.internal.c I7;
    public dagger.internal.e I8;
    public dagger.internal.e I9;
    public dagger.internal.e Ia;
    public dagger.internal.e Ib;
    public final dagger.internal.e J;
    public final v1 J2;
    public final v1 J3;
    public final v1 J4;
    public final dagger.internal.e J5;
    public dagger.internal.e J6;
    public dagger.internal.e J7;
    public v1 J8;
    public dagger.internal.e J9;
    public dagger.internal.e Ja;
    public dagger.internal.e Jb;
    public final dagger.internal.e K;
    public final dagger.internal.e K2;
    public final v1 K3;
    public final v1 K4;
    public final v1 K5;
    public dagger.internal.e K6;
    public v1 K7;
    public v1 K8;
    public dagger.internal.e K9;
    public v1 Ka;
    public dagger.internal.e Kb;
    public final dagger.internal.e L;
    public final v1 L2;
    public final v1 L3;
    public final v1 L4;
    public final dagger.internal.e L5;
    public dagger.internal.e L6;
    public v1 L7;
    public v1 L8;
    public dagger.internal.e L9;
    public v1 La;
    public v1 Lb;
    public final dagger.internal.e M;
    public final v1 M2;
    public final v1 M3;
    public final v1 M4;
    public final dagger.internal.e M5;
    public dagger.internal.e M6;
    public v1 M7;
    public v1 M8;
    public v1 M9;
    public dagger.internal.e Ma;
    public dagger.internal.e Mb;
    public final dagger.internal.a N;
    public final dagger.internal.e N2;
    public final v1 N3;
    public final v1 N4;
    public final dagger.internal.e N5;
    public dagger.internal.e N6;
    public dagger.internal.c N7;
    public dagger.internal.e N8;
    public dagger.internal.e N9;
    public dagger.internal.e Na;
    public dagger.internal.e Nb;
    public final v1 O;
    public final v1 O2;
    public final v1 O3;
    public final v1 O4;
    public final dagger.internal.e O5;
    public dagger.internal.e O6;
    public dagger.internal.e O7;
    public dagger.internal.e O8;
    public dagger.internal.e O9;
    public v1 Oa;
    public dagger.internal.e Ob;
    public final dagger.internal.e P;
    public final dagger.internal.e P2;
    public final v1 P3;
    public final v1 P4;
    public final dagger.internal.e P5;
    public dagger.internal.e P6;
    public dagger.internal.e P7;
    public dagger.internal.e P8;
    public dagger.internal.e P9;
    public v1 Pa;
    public dagger.internal.e Pb;
    public final dagger.internal.e Q;
    public final dagger.internal.e Q2;
    public final v1 Q3;
    public final v1 Q4;
    public final dagger.internal.e Q5;
    public dagger.internal.e Q6;
    public v1 Q7;
    public dagger.internal.e Q8;
    public dagger.internal.e Q9;
    public v1 Qa;
    public v1 Qb;
    public final dagger.internal.e R;
    public final v1 R2;
    public final v1 R3;
    public final v1 R4;
    public final dagger.internal.e R5;
    public dagger.internal.e R6;
    public dagger.internal.e R7;
    public dagger.internal.e R8;
    public dagger.internal.e R9;
    public v1 Ra;
    public v1 Rb;
    public final dagger.internal.e S;
    public final v1 S2;
    public final v1 S3;
    public final v1 S4;
    public final dagger.internal.e S5;
    public dagger.internal.e S6;
    public dagger.internal.e S7;
    public dagger.internal.e S8;
    public dagger.internal.e S9;
    public v1 Sa;
    public dagger.internal.e Sb;
    public final dagger.internal.e T;
    public final v1 T1;
    public final v1 T2;
    public final v1 T3;
    public final v1 T4;
    public final v1 T5;
    public dagger.internal.e T6;
    public v1 T7;
    public dagger.internal.e T8;
    public dagger.internal.e T9;
    public v1 Ta;
    public v1 Tb;
    public final dagger.internal.e U;
    public final v1 U1;
    public final v1 U2;
    public final v1 U3;
    public final v1 U4;
    public final dagger.internal.e U5;
    public dagger.internal.e U6;
    public v1 U7;
    public dagger.internal.e U8;
    public dagger.internal.e U9;
    public dagger.internal.e Ua;
    public dagger.internal.e Ub;
    public final dagger.internal.a V;
    public final dagger.internal.e V1;
    public final dagger.internal.e V2;
    public final v1 V3;
    public final v1 V4;
    public final v1 V5;
    public dagger.internal.e V6;
    public dagger.internal.e V7;
    public dagger.internal.e V8;
    public v1 V9;
    public dagger.internal.e Va;
    public final dagger.internal.e W;
    public final v1 W1;
    public final v1 W2;
    public final v1 W3;
    public final v1 W4;
    public final v1 W5;
    public dagger.internal.e W6;
    public dagger.internal.e W7;
    public dagger.internal.e W8;
    public v1 W9;
    public dagger.internal.e Wa;
    public final dagger.internal.e X;
    public final dagger.internal.a X1;
    public final dagger.internal.e X2;
    public final v1 X3;
    public final v1 X4;
    public final dagger.internal.e X5;
    public dagger.internal.e X6;
    public v1 X7;
    public dagger.internal.e X8;
    public dagger.internal.e X9;
    public dagger.internal.e Xa;
    public final dagger.internal.e Y;
    public final dagger.internal.e Y1;
    public final dagger.internal.e Y2;
    public final v1 Y3;
    public final v1 Y4;
    public final v1 Y5;
    public dagger.internal.e Y6;
    public dagger.internal.e Y7;
    public dagger.internal.e Y8;
    public dagger.internal.e Y9;
    public dagger.internal.e Ya;
    public final dagger.internal.a Z;
    public final dagger.internal.e Z1;
    public final dagger.internal.e Z2;
    public final v1 Z3;
    public final v1 Z4;
    public final v1 Z5;
    public dagger.internal.e Z6;
    public v1 Z7;
    public dagger.internal.e Z8;
    public dagger.internal.e Z9;
    public dagger.internal.e Za;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SwiggyApplication f40457a;
    public final dagger.internal.e a2;
    public final dagger.internal.e a3;
    public final v1 a4;
    public final v1 a5;
    public final dagger.internal.e a6;
    public dagger.internal.e a7;
    public dagger.internal.e a8;
    public dagger.internal.e a9;
    public dagger.internal.e aa;
    public v1 ab;
    public final dagger.internal.e b2;
    public final dagger.internal.e b3;
    public final v1 b4;
    public final v1 b5;
    public final v1 b6;
    public v1 b7;
    public dagger.internal.e b8;
    public v1 b9;
    public dagger.internal.e ba;
    public dagger.internal.e bb;
    public final dagger.internal.a c0;
    public final dagger.internal.e c1;
    public final dagger.internal.e c2;
    public final dagger.internal.e c3;
    public final v1 c4;
    public final v1 c5;
    public final dagger.internal.e c6;
    public v1 c7;
    public v1 c8;
    public dagger.internal.e c9;
    public dagger.internal.e ca;
    public dagger.internal.e cb;
    public final dagger.internal.e d2;
    public final v1 d3;
    public final v1 d4;
    public final v1 d5;
    public final dagger.internal.e d6;
    public dagger.internal.e d7;
    public dagger.internal.c d8;
    public dagger.internal.e d9;
    public dagger.internal.e da;
    public v1 db;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f40460e;
    public final v1 e1;
    public final dagger.internal.e e2;
    public final dagger.internal.e e3;
    public final v1 e4;
    public final v1 e5;
    public final dagger.internal.e e6;
    public dagger.internal.e e7;
    public dagger.internal.e e8;
    public v1 e9;
    public dagger.internal.e ea;
    public dagger.internal.e eb;
    public final dagger.internal.e f2;
    public final dagger.internal.e f3;
    public final v1 f4;
    public final v1 f5;
    public final dagger.internal.e f6;
    public v1 f7;
    public dagger.internal.c f8;
    public dagger.internal.e f9;
    public dagger.internal.e fa;
    public dagger.internal.e fb;
    public final dagger.internal.e g1;
    public final dagger.internal.e g2;
    public final dagger.internal.e g3;
    public final v1 g4;
    public final v1 g5;
    public final dagger.internal.e g6;
    public v1 g7;
    public v1 g8;
    public v1 g9;
    public dagger.internal.e ga;
    public dagger.internal.e gb;
    public final dagger.internal.e h2;
    public final dagger.internal.e h3;
    public final v1 h4;
    public final v1 h5;
    public final dagger.internal.e h6;
    public v1 h7;
    public dagger.internal.c h8;
    public dagger.internal.e h9;
    public dagger.internal.e ha;
    public dagger.internal.e hb;
    public final dagger.internal.e i2;
    public final v1 i3;
    public final v1 i4;
    public final v1 i5;
    public final dagger.internal.e i6;
    public v1 i7;
    public v1 i8;
    public v1 i9;
    public dagger.internal.e ia;
    public dagger.internal.e ib;
    public final dagger.internal.e j2;
    public final dagger.internal.a j3;
    public final v1 j4;
    public final v1 j5;
    public final dagger.internal.e j6;
    public v1 j7;
    public v1 j8;
    public dagger.internal.e j9;
    public dagger.internal.e ja;
    public v1 jb;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40466k;
    public final dagger.internal.e k2;
    public final dagger.internal.e k3;
    public final v1 k4;
    public final v1 k5;
    public final dagger.internal.e k6;
    public dagger.internal.e k7;
    public dagger.internal.e k8;
    public dagger.internal.e k9;
    public dagger.internal.e ka;
    public v1 kb;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v1 f40467l;
    public final dagger.internal.e l2;
    public final v1 l3;
    public final v1 l4;
    public final v1 l5;
    public final v1 l6;
    public dagger.internal.e l7;
    public dagger.internal.e l8;
    public dagger.internal.e l9;
    public dagger.internal.e la;
    public dagger.internal.e lb;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final v1 f40468m;
    public final v1 m2;
    public final v1 m3;
    public final v1 m4;
    public final v1 m5;
    public final v1 m6;
    public dagger.internal.e m7;
    public dagger.internal.e m8;
    public dagger.internal.e m9;
    public dagger.internal.e ma;
    public dagger.internal.e mb;
    public final dagger.internal.e n;
    public final dagger.internal.e n2;
    public final dagger.internal.e n3;
    public final v1 n4;
    public final v1 n5;
    public final v1 n6;
    public v1 n7;
    public v1 n8;
    public dagger.internal.e n9;
    public v1 na;
    public dagger.internal.e nb;
    public final dagger.internal.e o;
    public final dagger.internal.e o2;
    public final dagger.internal.e o3;
    public final v1 o4;
    public final v1 o5;
    public final dagger.internal.e o6;
    public dagger.internal.e o7;
    public dagger.internal.e o8;
    public v1 o9;
    public dagger.internal.e oa;
    public dagger.internal.e ob;
    public final dagger.internal.e p;
    public final dagger.internal.a p0;
    public final v1 p1;
    public final v1 p2;
    public final dagger.internal.e p3;
    public final v1 p4;
    public final v1 p5;
    public final dagger.internal.e p6;
    public v1 p7;
    public dagger.internal.e p8;
    public v1 p9;
    public dagger.internal.e pa;
    public v1 pb;
    public final dagger.internal.e q;
    public final dagger.internal.e q2;
    public final dagger.internal.e q3;
    public final v1 q4;
    public final dagger.internal.c q5;
    public final dagger.internal.e q6;
    public v1 q7;
    public dagger.internal.e q8;
    public dagger.internal.e q9;
    public dagger.internal.e qa;
    public v1 qb;
    public final v1 r;
    public final dagger.internal.e r2;
    public final v1 r3;
    public final v1 r4;
    public final v1 r5;
    public final dagger.internal.e r6;
    public v1 r7;
    public dagger.internal.e r8;
    public dagger.internal.e r9;
    public dagger.internal.e ra;
    public dagger.internal.e rb;
    public final dagger.internal.e s;
    public final dagger.internal.e s2;
    public final dagger.internal.e s3;
    public final v1 s4;
    public final v1 s5;
    public final dagger.internal.e s6;
    public dagger.internal.e s7;
    public dagger.internal.e s8;
    public dagger.internal.e s9;
    public dagger.internal.e sa;
    public dagger.internal.e sb;
    public final dagger.internal.e t;
    public final v1 t2;
    public final v1 t3;
    public final v1 t4;
    public final dagger.internal.c t5;
    public final dagger.internal.e t6;
    public dagger.internal.e t7;
    public dagger.internal.e t8;
    public dagger.internal.e t9;
    public dagger.internal.e ta;
    public dagger.internal.e tb;
    public final v1 u;
    public final v1 u2;
    public final v1 u3;
    public final v1 u4;
    public final v1 u5;
    public final dagger.internal.e u6;
    public dagger.internal.e u7;
    public v1 u8;
    public dagger.internal.e u9;
    public dagger.internal.e ua;
    public v1 ub;
    public final dagger.internal.e v;
    public final dagger.internal.e v2;
    public final v1 v3;
    public final v1 v4;
    public final dagger.internal.e v5;
    public final dagger.internal.e v6;
    public dagger.internal.e v7;
    public dagger.internal.e v8;
    public dagger.internal.e v9;
    public dagger.internal.e va;
    public dagger.internal.e vb;
    public final v1 w;
    public final dagger.internal.e w2;
    public final dagger.internal.e w3;
    public final v1 w4;
    public final dagger.internal.e w5;
    public final dagger.internal.e w6;
    public v1 w7;
    public v1 w8;
    public dagger.internal.e w9;
    public dagger.internal.e wa;
    public dagger.internal.c wb;
    public final dagger.internal.e x;
    public final dagger.internal.e x1;
    public final dagger.internal.e x2;
    public final v1 x3;
    public final v1 x4;
    public final v1 x5;
    public dagger.internal.e x6;
    public dagger.internal.c x7;
    public v1 x8;
    public dagger.internal.e x9;
    public v1 xa;
    public v1 xb;
    public final dagger.internal.e y;
    public final dagger.internal.e y1;
    public final dagger.internal.e y2;
    public final dagger.internal.e y3;
    public final v1 y4;
    public final v1 y5;
    public dagger.internal.e y6;
    public dagger.internal.e y7;
    public v1 y8;
    public dagger.internal.e y9;
    public dagger.internal.e ya;
    public v1 yb;
    public final dagger.internal.e z;
    public final v1 z2;
    public final dagger.internal.e z3;
    public final v1 z4;
    public final v1 z5;
    public dagger.internal.e z6;
    public dagger.internal.e z7;
    public v1 z8;
    public dagger.internal.e z9;
    public v1 za;
    public dagger.internal.e zb;
    public final w1 b = this;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1 f40458c = new v1(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40459d = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v1 f40461f = new v1(this, 5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40462g = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40463h = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.a f40464i = new dagger.internal.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40465j = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 10);

    public w1(in.swiggy.android.analytics.gtm.b bVar, in.swiggy.android.tejas.feature.tns.module.a aVar, SwiggyApplication swiggyApplication) {
        this.f40457a = swiggyApplication;
        this.f40460e = dagger.internal.c.a(swiggyApplication);
        dagger.internal.a.a(this.f40464i, dagger.internal.b.b(new v1(this, 9)));
        this.f40466k = dagger.internal.b.b(new v1(this, 11));
        this.f40467l = new v1(this, 8);
        this.f40468m = new v1(this, 14);
        this.n = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 13);
        this.o = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 12);
        this.p = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 18);
        this.q = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 19);
        this.r = new v1(this, 21);
        this.s = dagger.internal.f.a(new v1(this, 20));
        this.t = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 17);
        this.u = new v1(this, 23);
        this.v = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 24);
        this.w = new v1(this, 25);
        this.x = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 30);
        this.y = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 31);
        this.z = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 29);
        this.A = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 35);
        this.B = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 34);
        this.C = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 33);
        this.D = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 32);
        this.E = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 36);
        this.F = new v1(this, 38);
        this.G = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 39);
        this.H = dagger.internal.b.b(new v1(this, 37));
        this.I = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 40);
        this.J = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 42);
        this.K = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 41);
        this.L = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 44);
        this.M = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 46);
        this.N = new dagger.internal.a();
        this.O = new v1(this, 45);
        this.P = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 47);
        this.Q = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 43);
        this.R = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 51);
        this.S = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 53);
        this.T = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 52);
        this.U = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 50);
        this.V = new dagger.internal.a();
        this.W = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 55);
        this.X = dagger.internal.b.b(new v1(this, 57));
        this.Y = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 58);
        this.Z = new dagger.internal.a();
        this.c0 = new dagger.internal.a();
        this.p0 = new dagger.internal.a();
        this.A0 = new dagger.internal.a();
        this.C0 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 62);
        this.c1 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 61);
        this.e1 = new v1(this, 63);
        this.g1 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 64);
        this.p1 = new v1(this, 66);
        this.x1 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 65);
        this.y1 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 67);
        this.A1 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 68);
        this.C1 = dagger.internal.b.b(new v1(this, 70));
        this.T1 = new v1(this, 69);
        this.U1 = new v1(this, 60);
        this.V1 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 71);
        this.W1 = new v1(this, 59);
        this.X1 = new dagger.internal.a();
        dagger.internal.a.a(this.c0, new v1(this, 56));
        this.Y1 = dagger.internal.b.b(new v1(this, 72));
        this.Z1 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 73);
        this.a2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 74);
        this.b2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 75);
        this.c2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 76);
        dagger.internal.a.a(this.X1, dagger.internal.b.b(new v1(this, 54)));
        dagger.internal.a.a(this.p0, dagger.internal.b.b(new v1(this, 49)));
        dagger.internal.a.a(this.A0, dagger.internal.b.b(new v1(this, 48)));
        this.d2 = dagger.internal.b.b(new v1(this, 77));
        this.e2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 78);
        this.f2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 81);
        this.g2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 82);
        this.h2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 84);
        this.i2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 83);
        this.j2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 85);
        this.k2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 88);
        this.l2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 91);
        this.m2 = new v1(this, 90);
        this.n2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 89);
        this.o2 = dagger.internal.b.b(new v1(this, 87));
        this.p2 = new v1(this, 92);
        this.q2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 86);
        this.r2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 80);
        this.s2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 79);
        this.t2 = new v1(this, 93);
        this.u2 = new v1(this, 94);
        this.v2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 95);
        this.w2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 97);
        this.x2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 96);
        this.y2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 98);
        v1 v1Var = new v1(this, 99);
        this.z2 = v1Var;
        this.A2 = dagger.internal.b.b(v1Var);
        this.B2 = dagger.internal.b.b(new v1(this, 100));
        this.C2 = new v1(this, 101);
        this.D2 = new v1(this, 102);
        this.E2 = dagger.internal.b.b(new v1(this, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE));
        this.F2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        this.G2 = dagger.internal.b.b(new v1(this, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        this.H2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        this.I2 = dagger.internal.b.b(new v1(this, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE));
        dagger.internal.a.a(this.V, dagger.internal.b.b(new v1(this, 28)));
        this.J2 = new v1(this, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        this.K2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 27);
        this.L2 = new v1(this, 26);
        dagger.internal.a.a(this.N, dagger.internal.b.b(new v1(this, 22)));
        this.M2 = new v1(this, 110);
        this.N2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 109);
        this.O2 = new v1(this, 113);
        this.P2 = dagger.internal.b.b(new v1(this, Ed448PrivateKeyParameters.SIGNATURE_SIZE));
        this.Q2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 112);
        this.R2 = new v1(this, 116);
        this.S2 = new v1(this, 118);
        this.T2 = new v1(this, 119);
        this.U2 = new v1(this, 117);
        this.V2 = dagger.internal.b.b(new v1(this, 115));
        this.W2 = new v1(this, 111);
        dagger.internal.a.a(this.Z, dagger.internal.b.b(new v1(this, 16)));
        this.X2 = dagger.internal.b.b(new v1(this, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU));
        this.Y2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 124);
        this.Z2 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, ModuleDescriptor.MODULE_VERSION);
        this.a3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 121);
        this.b3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 126);
        this.c3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 125);
        this.d3 = new v1(this, 120);
        this.e3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 129);
        this.f3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 128);
        this.g3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 130);
        this.h3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 127);
        this.i3 = new v1(this, 15);
        this.j3 = new dagger.internal.a();
        this.k3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 132);
        this.l3 = new v1(this, 131);
        this.m3 = new v1(this, 134);
        this.n3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 136);
        this.o3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 137);
        this.p3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 135);
        this.q3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 133);
        this.r3 = new v1(this, 138);
        this.s3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 139);
        this.t3 = new v1(this, 140);
        this.u3 = new v1(this, 141);
        this.v3 = new v1(this, 143);
        this.w3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 142);
        this.x3 = new v1(this, 144);
        this.y3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 147);
        this.z3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 146);
        this.A3 = new v1(this, 148);
        this.B3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 149);
        this.C3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 150);
        this.D3 = new v1(this, 151);
        this.E3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 145);
        dagger.internal.a.a(this.j3, new v1(this, 7));
        this.F3 = new v1(this, 6);
        this.G3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 153);
        this.H3 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 152);
        this.I3 = new v1(this, 155);
        this.J3 = new v1(this, 156);
        this.K3 = new v1(this, 157);
        this.L3 = new v1(this, 158);
        this.M3 = new v1(this, 159);
        this.N3 = new v1(this, 160);
        this.O3 = new v1(this, 161);
        this.P3 = new v1(this, 162);
        this.Q3 = new v1(this, 163);
        this.R3 = new v1(this, 164);
        this.S3 = new v1(this, 165);
        this.T3 = new v1(this, 166);
        this.U3 = new v1(this, 167);
        this.V3 = new v1(this, 168);
        this.W3 = new v1(this, 169);
        this.X3 = new v1(this, 170);
        this.Y3 = new v1(this, 171);
        this.Z3 = new v1(this, 172);
        this.a4 = new v1(this, 173);
        this.b4 = new v1(this, 174);
        this.c4 = new v1(this, 175);
        this.d4 = new v1(this, 176);
        this.e4 = new v1(this, 177);
        this.f4 = new v1(this, 178);
        this.g4 = new v1(this, 179);
        this.h4 = new v1(this, 180);
        this.i4 = new v1(this, 181);
        this.j4 = new v1(this, 182);
        this.k4 = new v1(this, 183);
        this.l4 = new v1(this, 184);
        this.m4 = new v1(this, 185);
        this.n4 = new v1(this, 186);
        this.o4 = new v1(this, 187);
        this.p4 = new v1(this, 188);
        this.q4 = new v1(this, 189);
        this.r4 = new v1(this, 190);
        this.s4 = new v1(this, 191);
        this.t4 = new v1(this, 192);
        this.u4 = new v1(this, 193);
        this.v4 = new v1(this, 194);
        this.w4 = new v1(this, 195);
        this.x4 = new v1(this, 196);
        this.y4 = new v1(this, 197);
        this.z4 = new v1(this, 198);
        this.A4 = new v1(this, 199);
        this.B4 = new v1(this, 200);
        this.C4 = new v1(this, MlKitException.CODE_SCANNER_CANCELLED);
        this.D4 = new v1(this, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED);
        this.E4 = new v1(this, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE);
        this.F4 = new v1(this, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS);
        this.G4 = new v1(this, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
        this.H4 = new v1(this, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR);
        this.I4 = new v1(this, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD);
        this.J4 = new v1(this, 208);
        this.K4 = new v1(this, 209);
        this.L4 = new v1(this, 210);
        this.M4 = new v1(this, 211);
        this.N4 = new v1(this, 212);
        this.O4 = new v1(this, 213);
        this.P4 = new v1(this, 214);
        this.Q4 = new v1(this, 215);
        this.R4 = new v1(this, 216);
        this.S4 = new v1(this, 217);
        this.T4 = new v1(this, 218);
        this.U4 = new v1(this, 219);
        this.V4 = new v1(this, 220);
        this.W4 = new v1(this, 221);
        this.X4 = new v1(this, 222);
        this.Y4 = new v1(this, 223);
        this.Z4 = new v1(this, 224);
        this.a5 = new v1(this, 225);
        this.b5 = new v1(this, 226);
        this.c5 = new v1(this, 227);
        this.d5 = new v1(this, 228);
        this.e5 = new v1(this, 229);
        this.f5 = new v1(this, 230);
        this.g5 = new v1(this, 231);
        this.h5 = new v1(this, 232);
        this.i5 = new v1(this, 233);
        this.j5 = new v1(this, 234);
        this.k5 = new v1(this, 235);
        this.l5 = new v1(this, 236);
        this.m5 = new v1(this, 237);
        this.n5 = new v1(this, 238);
        v1 v1Var2 = new v1(this, 154);
        this.o5 = v1Var2;
        v1 v1Var3 = new v1(this, 239);
        this.p5 = v1Var3;
        this.q5 = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g(v1Var2, v1Var3, this.N, this.r, 1));
        this.r5 = new v1(this, 240);
        v1 v1Var4 = new v1(this, 241);
        this.s5 = v1Var4;
        this.t5 = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(this.o5, v1Var4, this.t, this.j3, this.N, 0));
        this.u5 = new v1(this, 243);
        this.v5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 246);
        this.w5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 245);
        this.x5 = new v1(this, 244);
        this.y5 = new v1(this, 247);
        v1 v1Var5 = new v1(this, 242);
        this.z5 = v1Var5;
        this.A5 = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(this.o5, v1Var5, this.r, this.f40467l, this.f40461f, 1));
        this.B5 = new v1(this, 1);
        this.C5 = new v1(this, 248);
        this.D5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 249);
        this.E5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, AnalyticsEvent.EVENT_TYPE_LIMIT);
        this.F5 = new v1(this, 251);
        this.G5 = new v1(this, 252);
        this.H5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 253);
        this.I5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 254);
        this.J5 = dagger.internal.b.b(new v1(this, 255));
        this.K5 = new v1(this, 256);
        this.L5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 259);
        this.M5 = dagger.internal.b.b(new v1(this, 260));
        this.N5 = r1.a(this, 258);
        this.O5 = r1.a(this, 261);
        this.P5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 263);
        this.Q5 = r1.a(this, 262);
        this.R5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 267);
        this.S5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 266);
        this.T5 = new v1(this, 268);
        this.U5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 270);
        this.V5 = new v1(this, 269);
        this.W5 = new v1(this, 271);
        this.X5 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 273);
        this.Y5 = new v1(this, 272);
        this.Z5 = new v1(this, 276);
        this.a6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 275);
        this.b6 = new v1(this, 274);
        this.c6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 278);
        this.d6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 277);
        this.e6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 279);
        this.f6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 265);
        this.g6 = r1.a(this, 264);
        this.h6 = r1.a(this, 280);
        this.i6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 283);
        this.j6 = dagger.internal.f.a(new v1(this, 284));
        this.k6 = r1.a(this, 282);
        this.l6 = new v1(this, 285);
        this.m6 = new v1(this, 286);
        this.n6 = new v1(this, 287);
        this.o6 = r1.a(this, 281);
        this.p6 = r1.a(this, 288);
        this.q6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 290);
        this.r6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 291);
        this.s6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 292);
        this.t6 = r1.a(this, 289);
        this.u6 = r1.a(this, 293);
        this.v6 = r1.a(this, 294);
        this.w6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(this, 296);
        w1 w1Var = this.b;
        this.x6 = dagger.internal.b.b(new v1(w1Var, 297));
        this.y6 = r1.a(w1Var, 295);
        this.z6 = r1.a(w1Var, 298);
        this.A6 = r1.a(w1Var, 299);
        this.B6 = new v1(w1Var, 302);
        this.C6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE);
        this.D6 = r1.a(w1Var, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.E6 = r1.a(w1Var, 303);
        this.F6 = r1.a(w1Var, 304);
        this.G6 = r1.a(w1Var, 305);
        this.H6 = r1.a(w1Var, 306);
        this.I6 = r1.a(w1Var, 307);
        this.J6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 309);
        this.K6 = r1.a(w1Var, 308);
        this.L6 = r1.a(w1Var, 310);
        this.M6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 312);
        this.N6 = r1.a(w1Var, 311);
        this.O6 = r1.a(w1Var, 313);
        this.P6 = r1.a(w1Var, 314);
        this.Q6 = r1.a(w1Var, 315);
        this.R6 = r1.a(w1Var, 316);
        this.S6 = r1.a(w1Var, 317);
        this.T6 = r1.a(w1Var, 318);
        this.U6 = r1.a(w1Var, 319);
        this.V6 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 321);
        w1 w1Var2 = this.b;
        this.W6 = dagger.internal.f.a(new v1(w1Var2, 320));
        this.X6 = r1.a(w1Var2, 322);
        this.Y6 = r1.a(w1Var2, 323);
        this.Z6 = r1.a(w1Var2, 324);
        this.a7 = r1.a(w1Var2, 325);
        this.b7 = new v1(w1Var2, 257);
        this.c7 = new v1(w1Var2, 326);
        this.d7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 327);
        this.e7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 328);
        this.f7 = new v1(w1Var2, 330);
        this.g7 = new v1(w1Var2, 331);
        this.h7 = new v1(w1Var2, 332);
        this.i7 = new v1(w1Var2, 333);
        this.j7 = new v1(w1Var2, 334);
        this.k7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 335);
        this.l7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 336);
        this.m7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 337);
        this.n7 = new v1(w1Var2, 338);
        this.o7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 339);
        this.p7 = new v1(w1Var2, 329);
        this.q7 = new v1(w1Var2, 341);
        this.r7 = new v1(w1Var2, 340);
        this.s7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 342);
        this.t7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 343);
        this.u7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var2, 344);
        w1 w1Var3 = this.b;
        this.v7 = dagger.internal.b.b(new v1(w1Var3, 345));
        v1 v1Var6 = new v1(w1Var3, 346);
        this.w7 = v1Var6;
        dagger.internal.e eVar = this.v;
        dagger.internal.e eVar2 = this.x1;
        v1 v1Var7 = this.m3;
        dagger.internal.e eVar3 = this.I5;
        dagger.internal.e eVar4 = this.o;
        dagger.internal.e eVar5 = this.f40459d;
        v1 v1Var8 = this.r;
        dagger.internal.a aVar2 = this.N;
        dagger.internal.e eVar6 = this.t;
        int i2 = 0;
        this.x7 = dagger.internal.c.a(new in.swiggy.android.base.i(eVar, v1Var6, eVar2, v1Var7, eVar3, eVar4, eVar5, v1Var8, v1Var8, aVar2, eVar6, eVar6, this.f40466k, this.Q, this.f40465j, this.u5, i2));
        this.y7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 348);
        this.z7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 347);
        this.A7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 349);
        this.B7 = dagger.internal.b.b(new v1(w1Var3, 350));
        this.C7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 351);
        this.D7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 352);
        dagger.internal.e eVarA = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 353);
        this.E7 = eVarA;
        this.F7 = dagger.internal.c.a(new in.swiggy.android.fragments.d(eVarA, this.r, this.f40459d, 1));
        this.G7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 354);
        this.H7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 355);
        dagger.internal.e eVar7 = this.v;
        v1 v1Var9 = this.w7;
        dagger.internal.e eVar8 = this.x1;
        v1 v1Var10 = this.m3;
        dagger.internal.e eVar9 = this.I5;
        dagger.internal.e eVar10 = this.o;
        dagger.internal.e eVar11 = this.f40459d;
        v1 v1Var11 = this.r;
        dagger.internal.a aVar3 = this.N;
        dagger.internal.e eVar12 = this.t;
        this.I7 = dagger.internal.c.a(new in.swiggy.android.base.i(eVar7, v1Var9, eVar8, v1Var10, eVar9, eVar10, eVar11, v1Var11, v1Var11, aVar3, eVar12, eVar12, this.f40466k, this.Q, this.f40465j, this.u5, i2));
        this.J7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 356);
        this.K7 = new v1(w1Var3, 357);
        this.L7 = new v1(w1Var3, 358);
        v1 v1Var12 = new v1(w1Var3, 359);
        this.M7 = v1Var12;
        dagger.internal.c.a(new in.swiggy.android.fragments.d(this.o5, v1Var12, this.J6, 0));
        this.N7 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.home.swiggyonenba.e(this.N, 1));
        this.O7 = dagger.internal.b.b(new v1(w1Var3, 360));
        this.P7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var3, 361);
        this.Q7 = new v1(w1Var3, 363);
        O();
        P();
        Q();
        R();
        S();
        T();
        U();
        V();
        W();
    }

    public static void b(w1 w1Var, in.swiggy.android.commonapp.navigator.b bVar) {
        w1Var.getClass();
        dagger.android.support.a.t(bVar, Optional.of(new in.swiggy.android.commonapp.navigator.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get())));
        in.swiggy.android.commonapp.navigator.c cVarD = in.swiggy.android.analytics_sdk.b.d(dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.d2), dagger.internal.b.a(w1Var.H3));
        dagger.android.support.a.L(cVarD, (dagger.b) w1Var.q5.f27364a);
        dagger.android.support.a.B(cVarD, dagger.internal.b.a(w1Var.i3));
        dagger.android.support.a.D(cVarD, (in.swiggy.android.imOverlay.multivariant.a) w1Var.r5.get());
        dagger.android.support.a.V(cVarD, (dagger.b) w1Var.t5.f27364a);
        dagger.android.support.a.M(cVarD, (dagger.b) w1Var.A5.f27364a);
        dagger.android.support.a.h(bVar, Optional.of(cVarD));
        dagger.android.support.a.C(bVar, Optional.of(w1Var.q0()));
        dagger.android.support.a.f0(bVar, Optional.of(new in.swiggy.android.commonapp.navigator.o()));
        dagger.android.support.a.c0(bVar, Optional.of(new in.swiggy.android.commonapp.navigator.n()));
        dagger.android.support.a.H(bVar, Optional.of(new in.swiggy.android.commonapp.navigator.i((in.swiggy.android.differentialapps.b) w1Var.s.get())));
        dagger.android.support.a.X(bVar, Optional.of(new in.swiggy.android.commonapp.navigator.m()));
        Optional.of(new in.swiggy.android.commonapp.navigator.a(1));
    }

    public static void c(w1 w1Var, in.swiggy.android.config.c cVar) {
        cVar.f39044e = dagger.internal.b.a(w1Var.f40465j);
    }

    public static ImmutableMap m0() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(7);
        n0VarA.b(in.swiggy.android.tejas.feature.address.v2.api.transformer.c.class, new in.swiggy.android.tejas.feature.address.v2.api.transformer.c());
        n0VarA.b(in.swiggy.android.tejas.feature.address.v2.api.transformer.f.class, new in.swiggy.android.tejas.feature.address.v2.api.transformer.f());
        n0VarA.b(in.swiggy.android.tejas.feature.address.v2.api.transformer.h.class, new in.swiggy.android.tejas.feature.address.v2.api.transformer.h());
        n0VarA.b(in.swiggy.android.tejas.feature.address.v2.api.transformer.e.class, new in.swiggy.android.tejas.feature.address.v2.api.transformer.e());
        n0VarA.b(in.swiggy.android.tejas.feature.address.v2.api.transformer.g.class, new in.swiggy.android.tejas.feature.address.v2.api.transformer.g());
        n0VarA.b(in.swiggy.android.tejas.deliveryInstructions.transformers.a.class, new in.swiggy.android.tejas.deliveryInstructions.transformers.a());
        n0VarA.b(in.swiggy.android.tejas.deliveryInstructions.transformers.b.class, new in.swiggy.android.tejas.deliveryInstructions.transformers.b());
        return n0VarA.a();
    }

    public static in.swiggy.android.mxn.feature.dineout.entityTile.ui.g r0() {
        return in.swiggy.android.dagger.gifting.a.d(new com.moengage.core.internal.repository.e());
    }

    public final com.google.android.play.core.integrity.d A() {
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) this.v.get();
        bVar.getClass();
        return new com.google.android.play.core.integrity.d(bVar);
    }

    public final in.swiggy.android.tejas.print.repository.b A0() {
        return new in.swiggy.android.tejas.print.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.w((Retrofit) this.k2.get()), in.swiggy.android.tejas.feature.trackv3.b.A((Retrofit) this.f9.get()));
    }

    public final in.swiggy.android.feature.location.a B() {
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f40463h.get();
        iFeatureFlags.getClass();
        return new in.swiggy.android.feature.location.a(iFeatureFlags);
    }

    public final in.swiggy.android.feature.rating.b B0() {
        in.swiggy.android.feature.rating.b bVar = new in.swiggy.android.feature.rating.b((SharedPreferences) this.f40459d.get(), (in.swiggy.android.commoninterfaces.a) this.f40458c.get());
        bVar.b = (in.swiggy.android.differentialapps.b) this.s.get();
        return bVar;
    }

    public final in.swiggy.android.tejas.c C() {
        return in.swiggy.android.food.pageviewmodels.a0.o((Retrofit) this.c6.get());
    }

    public final in.swiggy.android.tejas.feature.recommends.b C0() {
        Retrofit retrofit = (Retrofit) this.n3.get();
        in.swiggy.android.tejas.s.INSTANCE.getClass();
        retrofit.getClass();
        Object objCreate = retrofit.create(IRecommendsApi.class);
        objCreate.getClass();
        return new in.swiggy.android.tejas.feature.recommends.b((IRecommendsApi) objCreate, (IKmmRecommendsApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) this.o3.get(), IKmmRecommendsApi.class));
    }

    public final in.swiggy.android.feature.featureFlags.impl.a D() {
        in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) this.f40461f.get();
        dVar.getClass();
        return new in.swiggy.android.feature.featureFlags.impl.a(dVar);
    }

    public final Retrofit.Builder D0() {
        OkHttpClient okHttpClient = (OkHttpClient) this.V.get();
        in.swiggy.android.tejas.network.retrofit.di.g.INSTANCE.getClass();
        okHttpClient.getClass();
        Retrofit.Builder builderClient = in.swiggy.android.tejas.network.utils.i.i().client(okHttpClient);
        builderClient.getClass();
        return builderClient;
    }

    public final in.swiggy.android.dineout.api.b E() {
        return k9.c((Retrofit) this.Z2.get());
    }

    public final Retrofit.Builder E0() {
        Retrofit.Builder builderClient;
        OkHttpClient okHttpClient = (OkHttpClient) this.X2.get();
        OkHttpClient okHttpClient2 = (OkHttpClient) this.Y2.get();
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        in.swiggy.android.tejas.network.retrofit.di.g.INSTANCE.getClass();
        okHttpClient.getClass();
        okHttpClient2.getClass();
        aVar.getClass();
        Retrofit.Builder builderM = in.swiggy.android.tejas.network.utils.i.m();
        builderM.converterFactories().clear();
        if (((in.swiggy.android.dependencyconfig.d) aVar).g()) {
            builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.j());
            builderClient = builderM.client(okHttpClient2);
        } else {
            builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.k());
            builderClient = builderM.client(okHttpClient);
        }
        builderClient.getClass();
        return builderClient;
    }

    public final IEditOrderApi F() {
        return in.swiggy.android.food.pageviewmodels.a0.t((Retrofit) this.W.get());
    }

    public final Retrofit.Builder F0() {
        OkHttpClient okHttpClient = (OkHttpClient) this.V.get();
        in.swiggy.android.tejas.network.retrofit.di.g.INSTANCE.getClass();
        okHttpClient.getClass();
        Retrofit.Builder builderClient = in.swiggy.android.tejas.network.utils.i.m().client(okHttpClient);
        builderClient.getClass();
        return builderClient;
    }

    public final in.swiggy.android.instamart.api.b G() {
        return in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) this.Z2.get());
    }

    public final in.swiggy.android.tejas.feature.home.grid.service.b G0() {
        return in.swiggy.android.analytics_sdk.b.A(in.swiggy.android.food.pageviewmodels.a0.B((OkHttpClient) this.Na.get()));
    }

    public final in.swiggy.android.discovery.usecases.i1 H() {
        in.swiggy.android.discovery.usecases.i1 i1Var = (in.swiggy.android.discovery.usecases.i1) this.Ga.get();
        in.swiggy.android.analytics_sdk.b.n(i1Var);
        return i1Var;
    }

    public final in.swiggy.android.screenshotcapture.internal.store.i H0() {
        in.swiggy.android.screenshotcapture.internal.store.db.c cVar = (in.swiggy.android.screenshotcapture.internal.store.db.c) this.i2.get();
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f((Application) this.f40460e.f27364a);
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        return new in.swiggy.android.screenshotcapture.internal.store.i(cVar, fVar);
    }

    public final IOldOutletSelectorApi I() {
        return in.swiggy.android.food.pageviewmodels.a0.m((Retrofit) this.k2.get());
    }

    public final in.swiggy.android.commonapp.search.compose.routing.c I0() {
        return new in.swiggy.android.commonapp.search.compose.routing.c(this.f40457a, (in.swiggy.android.commons.utils.a) this.f40467l.get(), new in.swiggy.android.commonapp.search.compose.routing.d(), (IFeatureFlags) this.f40463h.get());
    }

    public final IOutletSelectorApi J() {
        return in.swiggy.android.launchApi.aggregated.b.j((Retrofit) this.Z2.get());
    }

    public final in.swiggy.android.imCart.y J0() {
        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) this.E3.get();
        k9.n(yVar);
        return yVar;
    }

    public final in.swiggy.android.tejas.feature.scratchcards.repository.b K() {
        Retrofit retrofit = (Retrofit) this.Z2.get();
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        retrofit.getClass();
        aVar.getClass();
        Object objCreate = retrofit.create(IRewardOfferApi.class);
        objCreate.getClass();
        return new in.swiggy.android.tejas.feature.scratchcards.repository.b((IRewardOfferApi) objCreate, aVar, new in.swiggy.android.tejas.feature.scratchcards.d(new in.swiggy.android.tejas.feature.scratchcards.c()), new in.swiggy.android.tejas.feature.scratchcards.b(new in.swiggy.android.tejas.feature.scratchcards.c()));
    }

    public final in.swiggy.android.dependencyconfig.g K0() {
        return new in.swiggy.android.dependencyconfig.g((LocationManager) this.g1.get(), new com.moengage.core.internal.repository.e(), (SharedPreferences) this.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) this.o.get(), (IMroCartService) this.p0.get(), (in.swiggy.android.repositories.cart.interfaces.f) this.X1.get(), (IFoodCartMetadataService) this.a2.get(), (IInstamartCartOperationsService) this.U8.get(), (in.swiggy.koordinates.compass.core.b) this.v.get(), (in.swiggy.android.utils.w) this.Y1.get(), (in.swiggy.android.tejas.feature.irctc.a) this.Z1.get(), (IFeatureFlags) this.f40463h.get(), u0(), (in.swiggy.android.instamart.repository.i) this.y2.get(), new in.swiggy.android.track.addressUpdate.m(new in.swiggy.android.track.addressUpdate.usecase.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.q((Retrofit) this.V8.get()), in.swiggy.android.tejas.feature.trackv3.b.v((Retrofit) this.V8.get()), (in.swiggy.android.commons.utils.a) this.f40467l.get())));
    }

    public final ISingleOrderApi L() {
        return in.swiggy.android.launchApi.aggregated.b.C((Retrofit) this.W.get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final OkHttpClient.Builder L0() {
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        OkHttpClient.Builder builderW = w();
        in.swiggy.android.tejas.network.retrofit.di.c.INSTANCE.getClass();
        aVar.getClass();
        ImmutableMap immutableMapL0 = l0();
        immutableMapL0.getClass();
        builderW.retryOnConnectionFailure(true);
        in.swiggy.android.tejas.network.utils.m mVar = in.swiggy.android.tejas.network.utils.m.INSTANCE;
        Interceptor[] interceptorArr = {immutableMapL0.get(in.swiggy.android.network.interceptors.y.class), immutableMapL0.get(in.swiggy.android.network.interceptors.p.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.s.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.g.class), immutableMapL0.get(in.swiggy.android.feature.cache.d.class), immutableMapL0.get(in.swiggy.android.network.interceptors.f.class), immutableMapL0.get(in.swiggy.android.network.interceptors.z.class), immutableMapL0.get(in.swiggy.android.network.interceptors.o.class), immutableMapL0.get(in.swiggy.android.network.interceptors.l.class), immutableMapL0.get(in.swiggy.android.network.interceptors.u.class)};
        for (int i2 = 0; i2 < 10; i2++) {
            in.swiggy.android.mobile_toolkit.c cVar = interceptorArr[i2];
            in.swiggy.android.tejas.network.utils.m mVar2 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
            if (cVar != 0) {
                try {
                    builderW.addInterceptor(cVar);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.tejas.network.utils.m.TAG, e2);
                }
            }
        }
        return builderW;
    }

    public final IThirdPartyAdsTrackerApi M() {
        return in.swiggy.android.tejas.feature.trackv3.b.C((Retrofit) this.V7.get());
    }

    public final in.swiggy.android.commons.room.f M0() {
        SwiggyApplication swiggyApplication = this.f40457a;
        swiggyApplication.getClass();
        in.swiggy.android.commons.room.f fVarB = in.swiggy.android.commons.room.f.b(swiggyApplication);
        fVarB.getClass();
        return fVarB;
    }

    public final in.swiggy.android.tejas.feature.inappupi.repository.b N() {
        Retrofit retrofit = (Retrofit) this.W.get();
        in.swiggy.android.tejas.feature.inappupi.module.b.Dependencies.getClass();
        retrofit.getClass();
        IInAppUPIApi iInAppUPIApi = (IInAppUPIApi) retrofit.create(IInAppUPIApi.class);
        com.facebook.appevents.internal.e.i(iInAppUPIApi);
        return new in.swiggy.android.tejas.feature.inappupi.repository.b(iInAppUPIApi);
    }

    public final in.swiggy.android.menupage.utils.cart.m N0() {
        Retrofit retrofit = (Retrofit) this.W.get();
        in.swiggy.android.tejas.a aVar = in.swiggy.android.tejas.a.INSTANCE;
        return new in.swiggy.android.menupage.utils.cart.m((ICheckoutClientCartApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ICheckoutClientCartApi.class), dagger.internal.b.a(this.c0), (Context) this.f40460e.f27364a, (in.swiggy.android.feature.payment.services.interfaces.a) this.U1.get(), (in.swiggy.android.commons.utils.contextservice.c) this.t.get(), (SharedPreferences) this.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) this.o.get(), (IFeatureFlags) this.f40463h.get());
    }

    public final void O() {
        this.R7 = dagger.internal.b.b(this.Q7);
        w1 w1Var = this.b;
        this.S7 = dagger.internal.b.b(new v1(w1Var, 362));
        this.T7 = new v1(w1Var, 365);
        this.U7 = new v1(w1Var, 364);
        this.V7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 367);
        this.W7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 366);
        this.X7 = new v1(w1Var, 368);
        this.Y7 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 369);
        this.Z7 = new v1(w1Var, 370);
        this.a8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 372);
        this.b8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 373);
        this.c8 = new v1(w1Var, 371);
        this.d8 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.home.swiggyonenba.e(this.f40460e, 0));
        this.e8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 376);
        this.f8 = dagger.internal.c.a(new in.swiggy.android.feature.themedrop.b(new v1(w1Var, 375), this.N, this.o, this.f40459d, this.f40465j, 2));
        this.g8 = new v1(w1Var, 374);
        this.h8 = dagger.internal.c.a(dagger.internal.d.a());
        this.i8 = new v1(w1Var, 377);
        this.j8 = new v1(w1Var, 378);
        this.k8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 379);
        this.l8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 380);
        this.m8 = dagger.internal.b.b(new v1(w1Var, 382));
        this.n8 = new v1(w1Var, 383);
    }

    public final in.swiggy.android.tejas.im.userPrefrence.k O0() {
        return new in.swiggy.android.tejas.im.userPrefrence.k(in.swiggy.android.tejas.feature.trackv3.b.D((Retrofit) this.k2.get()));
    }

    public final void P() {
        this.o8 = dagger.internal.b.b(this.n8);
        w1 w1Var = this.b;
        this.p8 = dagger.internal.b.b(new v1(w1Var, 384));
        this.q8 = dagger.internal.b.b(new v1(w1Var, 381));
        this.r8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 385);
        this.s8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 386);
        this.t8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 387);
        this.u8 = new v1(w1Var, 388);
        this.v8 = dagger.internal.b.b(new v1(w1Var, 389));
        this.w8 = new v1(w1Var, 390);
        this.x8 = new v1(w1Var, 391);
        this.y8 = new v1(w1Var, 392);
        this.z8 = new v1(w1Var, 393);
        this.A8 = new v1(w1Var, 394);
        this.B8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 395);
        this.C8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 396);
        this.D8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 397);
        this.E8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 398);
        this.F8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 399);
        this.G8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN);
        this.H8 = r1.a(w1Var, 402);
        this.I8 = r1.a(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST);
        this.J8 = new v1(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL_SECONDARY);
    }

    public final in.swiggy.android.instamart.usecase.c P0() {
        return new in.swiggy.android.instamart.usecase.c(O0());
    }

    public final void Q() {
        w1 w1Var = this.b;
        this.K8 = new v1(w1Var, 404);
        this.L8 = new v1(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_LANDING_FAILURE);
        this.M8 = new v1(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_VALIDATION_FAILURE);
        this.N8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 407);
        this.O8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 410);
        this.P8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 409);
        this.Q8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_REQUEST_TIMEOUT);
        this.R8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 411);
        this.S8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 412);
        this.T8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 413);
        this.U8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 414);
        this.V8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 415);
        this.W8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 416);
        this.X8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 417);
        this.Y8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 418);
        this.Z8 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 420);
        this.a9 = dagger.internal.b.b(new v1(w1Var, 419));
        this.b9 = new v1(w1Var, 421);
        this.c9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_UNPROCESSABLE_CONTENT);
        this.d9 = dagger.internal.b.b(new v1(w1Var, 423));
        this.e9 = new v1(w1Var, 424);
        this.f9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 426);
        this.g9 = new v1(w1Var, 425);
    }

    public final in.swiggy.android.tejas.feature.user.z Q0() {
        return new in.swiggy.android.tejas.feature.user.z((SharedPreferences) this.f40459d.get(), in.swiggy.android.tejas.dinersone.feature.dineout.a.x((Retrofit) this.G3.get()), in.swiggy.android.tejas.dinersone.feature.dineout.a.y((Retrofit) this.L5.get()));
    }

    public final void R() {
        this.h9 = dagger.internal.b.b(this.g9);
        w1 w1Var = this.b;
        this.i9 = new v1(w1Var, 427);
        this.j9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 428);
        this.k9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 431);
        this.l9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 430);
        this.m9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE);
        this.n9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 432);
        this.o9 = new v1(w1Var, 433);
        this.p9 = new v1(w1Var, 434);
        this.q9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 435);
        this.r9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 436);
        this.s9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 437);
        this.t9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 438);
        this.u9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 439);
        this.v9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 440);
        this.w9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 442);
        this.x9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 441);
        this.y9 = r1.a(w1Var, 443);
        this.z9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 446);
        this.A9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 445);
        this.B9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 444);
        this.C9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 447);
        this.D9 = new v1(w1Var, 451);
        this.E9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 450);
        this.F9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 449);
    }

    public final WebLinkProcessorV2 R0() {
        WebLinkProcessorV2 webLinkProcessorV2 = new WebLinkProcessorV2(this.f40457a, new WebLinkResolverV2(), (in.swiggy.android.apputils.swiggymoneywallet.d) this.u3.get(), (in.swiggy.android.repositories.interfaces.a) this.o.get(), (in.swiggy.android.feature.payment.services.interfaces.a) this.U1.get(), (SharedPreferences) this.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) this.f40466k.get(), (IFoodCartMetadataService) this.a2.get(), (in.swiggy.grouporder.m) this.w3.get(), (in.swiggy.android.analytics.interfaces.a) this.N.get(), (in.swiggy.android.analytics.newrelic.b) this.f40465j.get(), (in.swiggy.android.apputils.bottombar.c) this.O2.get(), (in.swiggy.android.commoninterfaces.a) this.f40458c.get(), (in.swiggy.android.commoninterfaces.d) this.f40461f.get(), (in.swiggy.android.repositories.cart.interfaces.c) this.W1.get(), (IFeatureFlags) this.f40463h.get());
        webLinkProcessorV2.themeManager = dagger.internal.b.a(this.l3);
        return webLinkProcessorV2;
    }

    public final void S() {
        w1 w1Var = this.b;
        this.G9 = dagger.internal.b.b(new v1(w1Var, 448));
        this.H9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 452);
        this.I9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 453);
        this.J9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 454);
        this.K9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 455);
        this.L9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 456);
        this.M9 = new v1(w1Var, 457);
        this.N9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 458);
        this.O9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 459);
        this.P9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 460);
        this.Q9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 462);
        this.R9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 461);
        this.S9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 464);
        this.T9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 463);
        this.U9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 465);
        this.V9 = new v1(w1Var, 466);
        this.W9 = new v1(w1Var, 467);
        this.X9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 468);
        this.Y9 = dagger.internal.b.b(new v1(w1Var, 469));
        this.Z9 = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 470);
        this.aa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 472);
        this.ba = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 473);
        this.ca = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 471);
        this.da = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 475);
    }

    public final OkHttpClient.Builder S0() {
        OkHttpClient okHttpClient = (OkHttpClient) this.C.get();
        in.swiggy.android.tejas.network.retrofit.interceptors.t tVar = new in.swiggy.android.tejas.network.retrofit.interceptors.t();
        in.swiggy.android.tejas.network.retrofit.di.c.INSTANCE.getClass();
        okHttpClient.getClass();
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        builderNewBuilder.addInterceptor(tVar);
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builderNewBuilder.connectTimeout(10L, timeUnit);
        builderNewBuilder.writeTimeout(10L, timeUnit);
        OkHttpClient.Builder timeout = builderNewBuilder.readTimeout(10L, timeUnit);
        com.facebook.appevents.internal.e.i(timeout);
        return timeout;
    }

    public final void T() {
        w1 w1Var = this.b;
        this.ea = dagger.internal.b.b(new v1(w1Var, 476));
        this.fa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 474);
        this.ga = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 477);
        this.ha = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 478);
        this.ia = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 479);
        this.ja = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 480);
        this.ka = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 482);
        this.la = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 481);
        this.ma = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 483);
        this.na = new v1(w1Var, 484);
        this.oa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 485);
        this.pa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 486);
        this.qa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 487);
        this.ra = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 489);
        this.sa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 488);
        this.ta = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 490);
        this.ua = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 491);
        this.va = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 492);
        this.wa = dagger.internal.b.b(new v1(w1Var, 493));
        this.xa = new v1(w1Var, 494);
        this.ya = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 495);
        this.za = new v1(w1Var, 496);
        this.Aa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 497);
        this.Ba = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 498);
    }

    public final void U() {
        w1 w1Var = this.b;
        this.Ca = dagger.internal.b.b(new v1(w1Var, 499));
        this.Da = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 500);
        this.Ea = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_BAD_GATEWAY);
        this.Fa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE);
        this.Ga = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL);
        this.Ha = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 505);
        this.Ia = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 504);
        this.Ja = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 506);
        this.Ka = new v1(w1Var, 507);
        this.La = new v1(w1Var, 508);
        this.Ma = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 510);
        this.Na = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 509);
        this.Oa = new v1(w1Var, 511);
        this.Pa = new v1(w1Var, 512);
        this.Qa = new v1(w1Var, 513);
        this.Ra = new v1(w1Var, 514);
        this.Sa = new v1(w1Var, 515);
        this.Ta = new v1(w1Var, 516);
        this.Ua = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 518);
        this.Va = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 517);
        this.Wa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 520);
        this.Xa = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 522);
        this.Ya = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 521);
        this.Za = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 519);
        this.ab = new v1(w1Var, 523);
    }

    public final void V() {
        w1 w1Var = this.b;
        this.bb = dagger.internal.b.b(new v1(w1Var, 524));
        this.cb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 525);
        this.db = new v1(w1Var, 526);
        this.eb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 527);
        this.fb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 528);
        this.gb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 530);
        this.hb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 531);
        this.ib = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 529);
        this.jb = new v1(w1Var, 533);
        this.kb = new v1(w1Var, 532);
        this.lb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 534);
        this.mb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 535);
        this.nb = dagger.internal.b.b(new v1(w1Var, 536));
        this.ob = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 537);
        this.pb = new v1(w1Var, 538);
        v1 v1Var = new v1(w1Var, 539);
        this.qb = v1Var;
        this.rb = dagger.internal.b.b(v1Var);
        this.sb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 540);
        this.tb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 541);
        this.ub = new v1(w1Var, 542);
        this.vb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 543);
        this.wb = dagger.internal.c.a(new in.swiggy.android.base.i(this.L, this.t, this.Y1, this.N, this.f40465j, this.Q, this.J7, this.y1, this.g1, this.m3, this.f40466k, this.F8, this.u3, this.Y, this.f40463h, this.r9, 1));
        this.xb = new v1(w1Var, 544);
        this.yb = new v1(w1Var, 545);
    }

    public final void W() {
        w1 w1Var = this.b;
        this.zb = dagger.internal.b.b(new v1(w1Var, 546));
        this.Ab = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 547);
        this.Bb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 549);
        this.Cb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 548);
        this.Db = new v1(w1Var, 550);
        this.Eb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 551);
        this.Fb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 552);
        this.Gb = new v1(w1Var, 553);
        this.Hb = dagger.internal.f.a(new v1(w1Var, 555));
        this.Ib = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 554);
        this.Jb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 556);
        this.Kb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 557);
        this.Lb = new v1(w1Var, 558);
        this.Mb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 560);
        this.Nb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 559);
        this.Ob = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 561);
        this.Pb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 562);
        this.Qb = new v1(w1Var, 563);
        this.Rb = new v1(w1Var, 564);
        this.Sb = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 565);
        this.Tb = new v1(w1Var, 566);
        this.Ub = com.google.android.gms.internal.mlkit_genai_prompt.a.a(w1Var, 567);
    }

    public final void X(androidx.work.impl.model.j jVar) {
        jVar.b = (in.swiggy.android.analytics.newrelic.b) this.f40465j.get();
        jVar.f12630c = (IFeatureFlags) this.f40463h.get();
        jVar.f12631d = (in.swiggy.android.commons.utils.a) this.f40467l.get();
    }

    @Override // dagger.android.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final void inject(SwiggyApplication swiggyApplication) {
        dagger.internal.b.a(this.f40458c);
        swiggyApplication.getClass();
        swiggyApplication.f29216a = dagger.internal.b.a(this.B5);
        swiggyApplication.b = dagger.internal.b.a(this.w);
        swiggyApplication.f29217c = dagger.internal.b.a(this.C5);
        swiggyApplication.f29218d = dagger.internal.b.a(this.D5);
        swiggyApplication.f29219e = dagger.internal.b.a(this.E5);
        swiggyApplication.f29220f = dagger.internal.b.a(this.o);
        swiggyApplication.f29221g = dagger.internal.b.a(this.F5);
        swiggyApplication.f29222h = dagger.internal.b.a(this.f40467l);
        swiggyApplication.f29223i = dagger.internal.b.a(this.v);
        swiggyApplication.f29224j = dagger.internal.b.a(this.f40459d);
        swiggyApplication.f29225k = dagger.internal.b.a(this.N);
        v1 v1Var = this.G5;
        swiggyApplication.f29226l = dagger.internal.b.a(v1Var);
        swiggyApplication.f29227m = dagger.internal.b.a(this.A0);
        swiggyApplication.n = dagger.internal.b.a(this.E3);
        swiggyApplication.o = dagger.internal.b.a(this.H5);
        swiggyApplication.p = dagger.internal.b.a(this.I5);
        swiggyApplication.q = dagger.internal.b.a(this.J5);
        swiggyApplication.r = dagger.internal.b.a(this.K5);
        swiggyApplication.s = dagger.internal.b.a(this.Z);
        swiggyApplication.t = dagger.internal.b.a(this.F);
        swiggyApplication.u = dagger.internal.b.a(this.u);
        swiggyApplication.v = dagger.internal.b.a(this.f40464i);
        swiggyApplication.w = dagger.internal.b.a(this.b7);
        swiggyApplication.x = dagger.internal.b.a(this.D2);
        dagger.internal.b.a(this.z2);
        swiggyApplication.y = dagger.internal.b.a(this.c7);
        swiggyApplication.z = dagger.internal.b.a(this.Z5);
        swiggyApplication.A = dagger.internal.b.a(this.d7);
        swiggyApplication.B = dagger.internal.b.a(this.Y1);
        dagger.internal.b.a(this.m2);
        swiggyApplication.C = dagger.internal.b.a(this.e7);
        swiggyApplication.D = dagger.internal.b.a(this.t);
        swiggyApplication.E = dagger.internal.b.a(this.M5);
        swiggyApplication.F = dagger.internal.b.a(this.y);
        swiggyApplication.G = dagger.internal.b.a(this.p7);
        dagger.internal.b.a(this.x2);
        swiggyApplication.H = dagger.internal.b.a(this.V6);
        swiggyApplication.I = dagger.internal.b.a(this.C2);
        swiggyApplication.J = dagger.internal.b.a(this.f40463h);
        swiggyApplication.K = dagger.internal.b.a(this.r7);
        swiggyApplication.L = dagger.internal.b.a(this.l3);
        swiggyApplication.M = dagger.internal.b.a(this.f40461f);
        swiggyApplication.N = dagger.internal.b.a(this.s7);
        swiggyApplication.O = ImmutableSet.p((in.swiggy.android.notificationkit.router.a) this.t7.get());
        swiggyApplication.X = dagger.internal.b.a(this.u7);
        swiggyApplication.Y = dagger.internal.b.a(this.v7);
        swiggyApplication.A0 = (dagger.android.c) this.o5.get();
        swiggyApplication.C0 = dagger.internal.b.a(v1Var);
    }

    public final void Z(in.swiggy.android.base.h hVar) {
        hVar.f30499g = (in.swiggy.koordinates.compass.core.b) this.v.get();
        B();
        hVar.f30500h = (in.swiggy.android.compass.defaulting.d) this.x1.get();
        hVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) this.I5.get();
        hVar.f30502j = (in.swiggy.android.repositories.interfaces.a) this.o.get();
        hVar.f30503k = (SharedPreferences) this.f40459d.get();
        v1 v1Var = this.r;
        hVar.f30504l = (in.swiggy.android.mvvm.services.k) v1Var.get();
        hVar.f30505m = (in.swiggy.android.mvvm.services.k) v1Var.get();
        hVar.n = (in.swiggy.android.analytics.interfaces.a) this.N.get();
        dagger.internal.e eVar = this.t;
        hVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
        hVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
        hVar.q = (in.swiggy.android.repositories.interfaces.b) this.f40466k.get();
        hVar.r = (in.swiggy.android.analytics.impl.a) this.Q.get();
        hVar.s = (in.swiggy.android.analytics.newrelic.b) this.f40465j.get();
        hVar.t = (in.swiggy.android.commonsui.view.fonts.d) this.u5.get();
    }

    public final void a0(DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment) {
        dagger.android.support.a.d(directionsToReachBottomDialogFragment, (dagger.android.c) this.o5.get());
        dagger.android.support.a.d0(directionsToReachBottomDialogFragment, this.g8);
        in.swiggy.android.discovery.utils.cache.e.X(directionsToReachBottomDialogFragment, (dagger.b) this.h8.f27364a);
        in.swiggy.android.discovery.utils.cache.e.H(directionsToReachBottomDialogFragment, (in.swiggy.android.analytics.newrelic.b) this.f40465j.get());
    }

    public final void b0(MvvmSwiggyBottomSheetFragment mvvmSwiggyBottomSheetFragment) {
    }

    public final void c0(in.swiggy.android.menu.componentviewmodel.pop.b bVar) {
        bVar.f30499g = (in.swiggy.koordinates.compass.core.b) this.v.get();
        B();
        bVar.f30500h = (in.swiggy.android.compass.defaulting.d) this.x1.get();
        bVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) this.I5.get();
        bVar.f30502j = (in.swiggy.android.repositories.interfaces.a) this.o.get();
        bVar.f30503k = (SharedPreferences) this.f40459d.get();
        v1 v1Var = this.r;
        bVar.f30504l = (in.swiggy.android.mvvm.services.k) v1Var.get();
        bVar.f30505m = (in.swiggy.android.mvvm.services.k) v1Var.get();
        bVar.n = (in.swiggy.android.analytics.interfaces.a) this.N.get();
        dagger.internal.e eVar = this.t;
        bVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
        bVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
        bVar.q = (in.swiggy.android.repositories.interfaces.b) this.f40466k.get();
        bVar.r = (in.swiggy.android.analytics.impl.a) this.Q.get();
        bVar.s = (in.swiggy.android.analytics.newrelic.b) this.f40465j.get();
        bVar.t = (in.swiggy.android.commonsui.view.fonts.d) this.u5.get();
        bVar.I = dagger.internal.b.a(this.f40463h);
        bVar.J = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        bVar.K = (IMroCartService) this.p0.get();
    }

    public final in.swiggy.android.tejas.feature.address.v2.repository.c d() {
        ImmutableMap immutableMapM0 = m0();
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        dagger.internal.e eVar = this.w5;
        return new in.swiggy.android.tejas.feature.address.v2.repository.c(new in.swiggy.android.tejas.feature.address.v2.repository.a(immutableMapM0, aVar, in.swiggy.android.launchApi.aggregated.b.o((Retrofit) eVar.get()), in.swiggy.android.tejas.dinersone.feature.dineout.a.m((Retrofit) eVar.get())));
    }

    public final void d0(in.swiggy.android.mvvm.viewmodels.k kVar) {
        kVar.f30499g = (in.swiggy.koordinates.compass.core.b) this.v.get();
        B();
        kVar.f30500h = (in.swiggy.android.compass.defaulting.d) this.x1.get();
        kVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) this.I5.get();
        kVar.f30502j = (in.swiggy.android.repositories.interfaces.a) this.o.get();
        kVar.f30503k = (SharedPreferences) this.f40459d.get();
        v1 v1Var = this.r;
        kVar.f30504l = (in.swiggy.android.mvvm.services.k) v1Var.get();
        kVar.f30505m = (in.swiggy.android.mvvm.services.k) v1Var.get();
        kVar.n = (in.swiggy.android.analytics.interfaces.a) this.N.get();
        dagger.internal.e eVar = this.t;
        kVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
        kVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
        kVar.q = (in.swiggy.android.repositories.interfaces.b) this.f40466k.get();
        kVar.r = (in.swiggy.android.analytics.impl.a) this.Q.get();
        kVar.s = (in.swiggy.android.analytics.newrelic.b) this.f40465j.get();
        kVar.t = (in.swiggy.android.commonsui.view.fonts.d) this.u5.get();
        in.swiggy.android.discovery.utils.cache.e.F(kVar, new in.swiggy.android.commonapp.navigator.e(15));
        in.swiggy.android.discovery.utils.cache.e.s(kVar, (in.swiggy.grouporder.a) this.V1.get());
        in.swiggy.android.discovery.utils.cache.e.m(kVar, (IFeatureFlags) this.f40463h.get());
        in.swiggy.android.discovery.utils.cache.e.c(kVar, (in.swiggy.android.commons.utils.a) this.f40467l.get());
    }

    public final com.google.android.material.snackbar.e e() {
        return new com.google.android.material.snackbar.e(ImmutableSet.r(new in.swiggy.android.services.precache.handlers.impl.a(), new in.swiggy.android.services.precache.handlers.impl.b((in.swiggy.android.analytics.newrelic.b) this.f40465j.get()), new in.swiggy.android.services.precache.handlers.impl.c()));
    }

    public final com.google.android.play.core.integrity.d e0() {
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.N.get();
        aVar.getClass();
        return new com.google.android.play.core.integrity.d(aVar);
    }

    public final androidx.camera.core.imagecapture.k f() {
        androidx.camera.core.imagecapture.k kVarA = in.swiggy.android.analytics_sdk.b.a();
        dagger.android.support.a.J(kVarA, (in.swiggy.android.mvvm.services.k) this.r.get());
        dagger.android.support.a.P(kVarA, (SharedPreferences) this.f40459d.get());
        dagger.android.support.a.T(kVarA, (in.swiggy.android.analytics.interfaces.a) this.N.get());
        dagger.android.support.a.Z(kVarA, (in.swiggy.android.repositories.interfaces.a) this.o.get());
        dagger.android.support.a.n(kVarA, (IFeatureFlags) this.f40463h.get());
        x();
        return kVarA;
    }

    public final LandingCollectionDeeplinkProcessor f0() {
        return new LandingCollectionDeeplinkProcessor(this.f40457a, new LandingCollectionDeeplinkResolver(), dagger.internal.b.a(this.s3), dagger.internal.b.a(this.f40463h), new in.swiggy.android.deeplinkactivity.d(dagger.internal.b.a(this.f40463h)), (in.swiggy.android.commoninterfaces.d) this.f40461f.get());
    }

    public final in.swiggy.android.screenshotcapture.internal.config.a g() {
        return new in.swiggy.android.screenshotcapture.internal.config.a(dagger.internal.b.a(this.f40463h));
    }

    public final in.swiggy.android.tejas.feature.landing.d g0() {
        return new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) this.Z2.get()), (in.swiggy.android.commons.utils.a) this.f40467l.get());
    }

    public final com.google.android.play.core.integrity.d h() {
        dagger.a aVarA = dagger.internal.b.a(this.f40465j);
        aVarA.getClass();
        com.google.android.play.core.integrity.d dVar = new com.google.android.play.core.integrity.d();
        dVar.f22678a = aVarA;
        return dVar;
    }

    public final in.swiggy.android.feature.logout.b h0() {
        return new in.swiggy.android.feature.logout.b((in.swiggy.android.repositories.interfaces.a) this.o.get(), (SharedPreferences) this.f40459d.get(), dagger.internal.b.a(this.I), dagger.internal.b.a(this.K), (in.swiggy.android.analytics.impl.a) this.Q.get(), (ICartOperationsService) this.A0.get(), this.W1, dagger.internal.b.a(this.X1), (in.swiggy.koordinates.compass.core.b) this.v.get(), (in.swiggy.android.feature.address.dormantNudges.a) this.d2.get(), (Application) this.f40460e.f27364a, (in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a) this.A1.get(), (in.swiggy.android.feature.ozone.a) this.X.get(), dagger.internal.b.a(this.P), (IFeatureFlags) this.f40463h.get(), dagger.internal.b.a(this.e2), dagger.internal.b.a(this.s2));
    }

    public final in.swiggy.android.menupage.utils.cart.e i() {
        return new in.swiggy.android.menupage.utils.cart.e(N0(), (SharedPreferences) this.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) this.o.get(), (in.swiggy.grouporder.a) this.V1.get(), (IFeatureFlags) this.f40463h.get(), (IMroCartService) this.p0.get());
    }

    public final in.swiggy.android.commonsui.utils.p i0() {
        return new in.swiggy.android.commonsui.utils.p((IFeatureFlags) this.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) this.t.get());
    }

    public final CollectionLinkProcessor j() {
        ICollectionLinkResolver iCollectionLinkResolver = (ICollectionLinkResolver) this.x3.get();
        in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) this.f40466k.get();
        in.swiggy.android.commoninterfaces.a aVar = (in.swiggy.android.commoninterfaces.a) this.f40458c.get();
        dagger.internal.e eVar = this.f40463h;
        return new CollectionLinkProcessor(this.f40457a, iCollectionLinkResolver, bVar, aVar, dagger.internal.b.a(eVar), ImmutableSet.p(new in.swiggy.android.deeplinks.processor.j0(this.f40457a, dagger.internal.b.a(eVar), new in.swiggy.android.deeplinkactivity.d(dagger.internal.b.a(eVar)))));
    }

    public final in.swiggy.android.commonsui.utils.w j0() {
        return new in.swiggy.android.commonsui.utils.w((IFeatureFlags) this.f40463h.get(), (in.swiggy.android.mvvm.services.k) this.r.get());
    }

    public final com.google.net.cronet.okhttptransport.b k() {
        return new com.google.net.cronet.okhttptransport.b((in.swiggy.android.feature.crosspollination.a) this.a8.get(), (in.swiggy.android.feature.dbbpopup.datamanager.d) this.N8.get());
    }

    public final in.swiggy.android.feature.featureFlags.v2.validation.c k0() {
        return new in.swiggy.android.feature.featureFlags.v2.validation.c((in.swiggy.android.analytics.newrelic.b) this.f40465j.get(), 1);
    }

    public final DashWebLinkResolver l() {
        return new DashWebLinkResolver(new InstamartWebLinkResolver(), new GenieWebLinkResolver(), (in.swiggy.android.differentialapps.b) this.s.get());
    }

    public final ImmutableMap l0() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(42);
        n0VarA.b(HttpLoggingInterceptor.class, this.E.get());
        in.swiggy.android.tejas.network.retrofit.interceptors.m mVar = in.swiggy.android.tejas.network.retrofit.interceptors.n.Companion;
        mVar.getClass();
        in.swiggy.android.tejas.network.retrofit.interceptors.t tVarO = in.swiggy.android.tejas.network.utils.i.o();
        com.facebook.appevents.internal.e.i(tVarO);
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.t.class, tVarO);
        mVar.getClass();
        in.swiggy.android.tejas.network.retrofit.interceptors.o oVarH = in.swiggy.android.tejas.network.utils.i.h();
        com.facebook.appevents.internal.e.i(oVarH);
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.o.class, oVarH);
        n0VarA.b(in.swiggy.android.network.interceptors.e.class, new in.swiggy.android.network.interceptors.d());
        n0VarA.b(in.swiggy.android.network.interceptors.y.class, this.H.get());
        dagger.internal.c cVar = this.f40460e;
        Context context = (Context) cVar.f27364a;
        dagger.internal.e eVar = this.o;
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) eVar.get();
        in.swiggy.android.feature.logout.b bVarH0 = h0();
        in.swiggy.android.repositories.address.a aVar2 = (in.swiggy.android.repositories.address.a) this.n.get();
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) this.v.get();
        dagger.internal.e eVar2 = this.f40463h;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) eVar2.get();
        dagger.a aVarA = dagger.internal.b.a(this.t2);
        dagger.internal.e eVar3 = this.f40465j;
        in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) eVar3.get();
        in.swiggy.android.feature.loyalty.a aVar3 = (in.swiggy.android.feature.loyalty.a) this.G.get();
        v1 v1Var = this.f40467l;
        in.swiggy.android.commons.utils.a aVar4 = (in.swiggy.android.commons.utils.a) v1Var.get();
        v1 v1Var2 = this.e1;
        n0VarA.b(in.swiggy.android.network.interceptors.b0.class, new in.swiggy.android.network.interceptors.b0(context, aVar, bVarH0, aVar2, bVar, iFeatureFlags, aVarA, bVar2, aVar3, aVar4, (in.swiggy.android.commoninterfaces.l) v1Var2.get(), dagger.internal.b.a(this.u2)));
        n0VarA.b(in.swiggy.android.network.interceptors.b.class, new in.swiggy.android.network.interceptors.b((in.swiggy.android.repositories.interfaces.a) eVar.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.w.class, new in.swiggy.android.network.interceptors.w((Context) cVar.f27364a, (in.swiggy.android.repositories.interfaces.a) eVar.get(), h0(), (IFeatureFlags) eVar2.get(), (in.swiggy.android.analytics.newrelic.b) eVar3.get(), (in.swiggy.android.commoninterfaces.l) v1Var2.get()));
        in.swiggy.android.commoninterfaces.e eVar4 = (in.swiggy.android.commoninterfaces.e) this.f40464i.get();
        in.swiggy.android.commons.utils.a aVar5 = (in.swiggy.android.commons.utils.a) v1Var.get();
        dagger.internal.e eVar5 = this.f40459d;
        n0VarA.b(in.swiggy.android.network.interceptors.s.class, new in.swiggy.android.network.interceptors.s(eVar4, aVar5, (SharedPreferences) eVar5.get(), (in.swiggy.android.commoninterfaces.d) this.f40461f.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.p.class, new in.swiggy.android.network.interceptors.p((in.swiggy.android.repositories.interfaces.a) eVar.get(), (in.swiggy.android.feature.ozone.a) this.X.get()));
        n0VarA.b(in.swiggy.android.feature.cache.d.class, new in.swiggy.android.feature.cache.d((SharedPreferences) eVar5.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.f.class, new in.swiggy.android.network.interceptors.f((in.swiggy.android.discovery.pageskeleton.datamanager.b) this.Z.get(), (in.swiggy.android.analytics.interfaces.a) this.N.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.l.class, new in.swiggy.android.network.interceptors.l((in.swiggy.android.instamart.repository.k) this.Y.get(), (IFeatureFlags) eVar2.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.a.class, new in.swiggy.android.network.interceptors.a((Context) cVar.f27364a));
        n0VarA.b(in.swiggy.android.network.interceptors.o.class, new in.swiggy.android.network.interceptors.o((in.swiggy.android.tejas.feature.irctc.a) this.Z1.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.r.class, this.v2.get());
        n0VarA.b(in.swiggy.android.network.cronet.d.class, this.x2.get());
        n0VarA.b(in.swiggy.android.network.interceptors.j.class, new in.swiggy.android.network.interceptors.j((in.swiggy.android.repositories.interfaces.a) eVar.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.k.class, new in.swiggy.android.network.interceptors.k((in.swiggy.android.instamart.repository.i) this.y2.get(), (IFeatureFlags) eVar2.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.n.class, new in.swiggy.android.network.interceptors.n((IFeatureFlags) eVar2.get()));
        n0VarA.b(in.swiggy.android.mobile_toolkit.a.class, this.A2.get());
        n0VarA.b(in.swiggy.android.mobile_toolkit.c.class, this.B2.get());
        n0VarA.b(in.swiggy.android.network.interceptors.u.class, new in.swiggy.android.network.interceptors.u((in.swiggy.android.commons.utils.a) v1Var.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.q.class, this.C2.get());
        n0VarA.b(in.swiggy.android.network.interceptors.i.class, this.D2.get());
        n0VarA.b(in.swiggy.android.network.interceptors.z.class, new in.swiggy.android.network.interceptors.z());
        n0VarA.b(in.swiggy.android.commons.breadcrumb.network.a.class, new in.swiggy.android.commons.breadcrumb.network.a((in.swiggy.android.commons.breadcrumb.a) this.E2.get()));
        n0VarA.b(in.swiggy.android.network.interceptors.c.class, this.G2.get());
        n0VarA.b(in.swiggy.android.feature.network.a.class, this.H2.get());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.k.class, new in.swiggy.android.tejas.network.retrofit.interceptors.k());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.d.class, new in.swiggy.android.tejas.network.retrofit.interceptors.d((IFeatureFlags) eVar2.get(), (in.swiggy.android.commons.utils.a) v1Var.get()));
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.a.class, new in.swiggy.android.tejas.network.retrofit.interceptors.a());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.c.class, new in.swiggy.android.tejas.network.retrofit.interceptors.c((IFeatureFlags) eVar2.get(), (in.swiggy.android.commons.utils.a) v1Var.get()));
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.i.class, this.I2.get());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.s.class, new in.swiggy.android.tejas.network.retrofit.interceptors.s());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.g.class, new in.swiggy.android.tejas.network.retrofit.interceptors.g((Application) cVar.f27364a));
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.q.class, new in.swiggy.android.tejas.network.retrofit.interceptors.q());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.u.class, new in.swiggy.android.tejas.network.retrofit.interceptors.u());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.f.class, new in.swiggy.android.tejas.network.retrofit.interceptors.f(new in.swiggy.android.tejas.network.utils.f((Context) cVar.f27364a)));
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.l.class, new in.swiggy.android.tejas.network.retrofit.interceptors.l());
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.p.class, new in.swiggy.android.tejas.network.retrofit.interceptors.p(new in.swiggy.android.tejas.network.utils.f((Context) cVar.f27364a)));
        n0VarA.b(in.swiggy.android.tejas.network.retrofit.interceptors.r.class, new in.swiggy.android.tejas.network.retrofit.interceptors.r((in.swiggy.android.commons.utils.a) v1Var.get()));
        return n0VarA.a();
    }

    public final in.swiggy.android.deeplink.a m() {
        ReorderOnSearchLinkResolver reorderOnSearchLinkResolver = new ReorderOnSearchLinkResolver();
        SwiggyApplication swiggyApplication = this.f40457a;
        ReorderOnSearchLinkProcessor reorderOnSearchLinkProcessor = new ReorderOnSearchLinkProcessor(swiggyApplication, reorderOnSearchLinkResolver);
        CityLinkResolver cityLinkResolver = new CityLinkResolver();
        in.swiggy.android.deeplinkactivity.i iVarO0 = o0();
        dagger.internal.e eVar = this.f40463h;
        CityLinkProcessor cityLinkProcessor = new CityLinkProcessor(swiggyApplication, cityLinkResolver, iVarO0, dagger.internal.b.a(eVar));
        TimelineLinkProcessor timelineLinkProcessor = new TimelineLinkProcessor(swiggyApplication, new TimelineLinkResolver());
        SuperLinkProcessor superLinkProcessor = new SuperLinkProcessor(swiggyApplication, new SuperLinkResolver());
        ShoppingListSearchLinkProcessor shoppingListSearchLinkProcessor = new ShoppingListSearchLinkProcessor(swiggyApplication, new ShoppingListSearchResolver());
        ShoppingListV2Processor shoppingListV2Processor = new ShoppingListV2Processor(swiggyApplication, new ShoppingListV2Resolver());
        dagger.internal.c cVar = this.f40460e;
        Application application = (Application) cVar.f27364a;
        RestLinkResolver restLinkResolver = new RestLinkResolver();
        dagger.internal.e eVar2 = this.o;
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) eVar2.get();
        v1 v1Var = this.f40458c;
        RestLinkProcessor restLinkProcessor = new RestLinkProcessor(application, restLinkResolver, aVar, (in.swiggy.android.commoninterfaces.a) v1Var.get(), o0(), dagger.internal.b.a(this.i3), Optional.of(dagger.internal.b.a(this.h3)), dagger.internal.b.a(eVar));
        DailyDeeplinkProcessor dailyDeeplinkProcessor = new DailyDeeplinkProcessor(swiggyApplication, new DailyDeeplinkResolver());
        MenuRestInfoLinkProcessor menuRestInfoLinkProcessor = new MenuRestInfoLinkProcessor(swiggyApplication, new MenuRestInfoLinkResolver());
        TimelineByUserTypeProcessor timelineByUserTypeProcessor = new TimelineByUserTypeProcessor(swiggyApplication, new TimelineByUserTypeResolver());
        MenuLinkProcessor menuLinkProcessorP0 = p0();
        RestaurantListLinkProcessor restaurantListLinkProcessor = new RestaurantListLinkProcessor(swiggyApplication, new RestaurantListLinkResolver());
        RatingDeeplinkProcessor ratingDeeplinkProcessor = new RatingDeeplinkProcessor((Application) cVar.f27364a, new RatingLinkResolver());
        SuperV2LinkResolver superV2LinkResolver = new SuperV2LinkResolver();
        v1 v1Var2 = this.F;
        SuperV2LinkProcessor superV2LinkProcessor = new SuperV2LinkProcessor(swiggyApplication, superV2LinkResolver, dagger.internal.b.a(v1Var2));
        SuggesterLinkProcessor suggesterLinkProcessor = new SuggesterLinkProcessor((Application) cVar.f27364a, new SuggesterLinkResolver());
        IrctcLinkProcessor irctcLinkProcessor = new IrctcLinkProcessor(swiggyApplication, (in.swiggy.android.repositories.interfaces.a) eVar2.get(), (IFeatureFlags) eVar.get(), new IrctcLinkResolver());
        HdfcCreditCardLinkResolver hdfcCreditCardLinkResolver = new HdfcCreditCardLinkResolver();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) eVar.get();
        dagger.internal.a aVar2 = this.j3;
        HdfcCreditCardLinkProcessor hdfcCreditCardLinkProcessor = new HdfcCreditCardLinkProcessor(swiggyApplication, hdfcCreditCardLinkResolver, iFeatureFlags, dagger.internal.b.a(aVar2));
        CartLinkProcessor cartLinkProcessor = new CartLinkProcessor((Application) cVar.f27364a, new CartLinkResolver());
        DinersLinkProcessor dinersLinkProcessor = new DinersLinkProcessor(swiggyApplication, (IDinersLinkResolver) this.R2.get());
        dinersLinkProcessor.featureFlags = dagger.internal.b.a(eVar);
        DineoutSeoLinkResolver dineoutSeoLinkResolver = new DineoutSeoLinkResolver();
        v1 v1Var3 = this.U2;
        DineoutSeoLinkProcessor dineoutSeoLinkProcessor = new DineoutSeoLinkProcessor(swiggyApplication, dineoutSeoLinkResolver, (in.swiggy.android.deeplink.interfaces.b) v1Var3.get());
        InstaMaxLinkResolver instaMaxLinkResolver = new InstaMaxLinkResolver();
        in.swiggy.android.tejas.api.a aVar3 = (in.swiggy.android.tejas.api.a) v1Var2.get();
        dagger.internal.e eVar3 = this.v;
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) eVar3.get();
        dagger.internal.e eVar4 = this.f40459d;
        InstaMaxLinkProcessor instaMaxLinkProcessor = new InstaMaxLinkProcessor(this.f40457a, instaMaxLinkResolver, aVar3, bVar, (SharedPreferences) eVar4.get());
        InsanelygoodLinkProcessor insanelygoodLinkProcessor = new InsanelygoodLinkProcessor(this.f40457a, new InsanelyGoodLinkResolver(), (in.swiggy.android.tejas.api.a) v1Var2.get(), (in.swiggy.koordinates.compass.core.b) eVar3.get(), (SharedPreferences) eVar4.get());
        CombinedInventoryLinkProcessor combinedInventoryLinkProcessor = new CombinedInventoryLinkProcessor(swiggyApplication, new CombinedInventoryLinkResolver());
        DineoutScenesLinkProcessor dineoutScenesLinkProcessor = new DineoutScenesLinkProcessor(swiggyApplication, new DineoutScenesLinkResolver((IFeatureFlags) eVar.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) this.Z.get()));
        FullScreenGalleryLinkProcessor fullScreenGalleryLinkProcessor = new FullScreenGalleryLinkProcessor(swiggyApplication, new FullScreenGalleryLinkResolver(), new in.swiggy.android.analytics.gtm.b(6));
        DinersCartLinkResolver dinersCartLinkResolver = new DinersCartLinkResolver();
        SharedPreferences sharedPreferences = (SharedPreferences) eVar4.get();
        dagger.a aVarA = dagger.internal.b.a(this.S);
        dagger.internal.e eVar5 = this.f40465j;
        DinersCartLinkProcessor dinersCartLinkProcessor = new DinersCartLinkProcessor(this.f40457a, dinersCartLinkResolver, sharedPreferences, aVarA, dagger.internal.b.a(eVar5));
        dinersCartLinkProcessor.featureFlags = dagger.internal.b.a(eVar);
        dinersCartLinkProcessor.mUser = (in.swiggy.android.repositories.interfaces.a) eVar2.get();
        v1 v1Var4 = this.f40467l;
        dinersCartLinkProcessor.appBuildDetails = dagger.internal.b.a(v1Var4);
        dinersCartLinkProcessor.themeManager = (in.swiggy.android.apputils.d0) this.l3.get();
        SuperPlanHalfCardLinkProcessor superPlanHalfCardLinkProcessor = new SuperPlanHalfCardLinkProcessor(swiggyApplication, new SuperPlanHalfCardDeeplinkResolver());
        BookingListLinkProcessor bookingListLinkProcessor = new BookingListLinkProcessor(swiggyApplication, new BookingListLinkResolver());
        EventsDetailLinkProcessor eventsDetailLinkProcessor = new EventsDetailLinkProcessor(swiggyApplication, new EventsDetailLinkResolver());
        CityGuideLinkProcessor cityGuideLinkProcessor = new CityGuideLinkProcessor(swiggyApplication, new CityGuideLinkResolver());
        CityRestLinkResolver cityRestLinkResolver = new CityRestLinkResolver();
        dagger.internal.e eVar6 = this.q3;
        CityRestLinkProcessor cityRestLinkProcessor = new CityRestLinkProcessor(this.f40457a, cityRestLinkResolver, (in.swiggy.android.deeplinks.utils.a) eVar6.get(), o0(), dagger.internal.b.a(eVar));
        SeoCityOrderOnlineLinkProcessor seoCityOrderOnlineLinkProcessor = new SeoCityOrderOnlineLinkProcessor(swiggyApplication, new SeoCityOrderOnlineLinkResolver(), (in.swiggy.android.deeplinks.utils.a) eVar6.get());
        SeoDishCuisineLinkProcessor seoDishCuisineLinkProcessor = new SeoDishCuisineLinkProcessor(swiggyApplication, new SeoDishCuisineLinkResolver(), (in.swiggy.android.deeplinks.utils.a) eVar6.get(), Optional.of(I0()));
        SeoSearchLinkProcessor seoSearchLinkProcessor = new SeoSearchLinkProcessor(swiggyApplication, new SeoSearchLinkResolver(), (in.swiggy.android.deeplinks.utils.a) eVar6.get(), Optional.of(I0()));
        SeoRestaurantLinkProcessor seoRestaurantLinkProcessor = new SeoRestaurantLinkProcessor(this.f40457a, new SeoRestaurantLinkResolver(), (in.swiggy.android.deeplinks.utils.a) eVar6.get(), o0(), dagger.internal.b.a(eVar));
        UserPhoneConsentDeeplinkProcessor userPhoneConsentDeeplinkProcessor = new UserPhoneConsentDeeplinkProcessor(swiggyApplication, new UserPhoneConsentDeeplinkResolver());
        ReelsLinkProcessor reelsLinkProcessor = new ReelsLinkProcessor(swiggyApplication, new ReelsLinkResolver());
        DineoutGalleryLinkProcessor dineoutGalleryLinkProcessor = new DineoutGalleryLinkProcessor(swiggyApplication, new DineoutGalleryLinkResolver(), new com.moengage.core.internal.repository.e());
        DineoutDigitalMenuDeeplinkProcessor dineoutDigitalMenuDeeplinkProcessor = new DineoutDigitalMenuDeeplinkProcessor(swiggyApplication, new DineoutDigitalMenuResolver());
        dagger.internal.e eVar7 = this.s;
        ShoppingListProcessor shoppingListProcessor = new ShoppingListProcessor(swiggyApplication, new ShoppingListResolver((in.swiggy.android.differentialapps.b) eVar7.get()));
        NativePDPProcessor nativePDPProcessor = new NativePDPProcessor((Application) cVar.f27364a, new NativePDPResolver(), (in.swiggy.android.commoninterfaces.a) v1Var.get(), dagger.internal.b.a(eVar), dagger.internal.b.a(this.r3));
        GiftCardCustomizeProcessor giftCardCustomizeProcessor = new GiftCardCustomizeProcessor(swiggyApplication, new GiftCardCustomizeResolver());
        MiniOverlayLinkProcessor miniOverlayLinkProcessor = new MiniOverlayLinkProcessor((Application) cVar.f27364a, new MiniOverlayLinkResolver());
        NearMeLinkProcessor nearMeLinkProcessor = new NearMeLinkProcessor(swiggyApplication, new NearMeLinkResolver(), Optional.of(I0()));
        ChatBotScreenLinkProcessor chatBotScreenLinkProcessor = new ChatBotScreenLinkProcessor(swiggyApplication, new ChatBotScreenResolver(), new in.swiggy.android.apps.swiggy.a(5));
        MovieBeamQRScanLinkProcessor movieBeamQRScanLinkProcessor = new MovieBeamQRScanLinkProcessor(swiggyApplication, new MovieBeamQRScanLinkResolver());
        MovieBeamAddAddressLinkProcessor movieBeamAddAddressLinkProcessor = new MovieBeamAddAddressLinkProcessor(swiggyApplication, new MovieBeamAddAddressLinkResolver(), (in.swiggy.android.swiggylocation.base.a) this.f40468m.get());
        CopyTextLinkProcessor copyTextLinkProcessor = new CopyTextLinkProcessor(swiggyApplication, new CopyTextLinkResolver());
        LandingCollectionDeeplinkProcessor landingCollectionDeeplinkProcessorF0 = f0();
        SeoWebLinkProcessor seoWebLinkProcessor = new SeoWebLinkProcessor(swiggyApplication, new SeoWebLinkResolver());
        ImReelsLinkProcessor imReelsLinkProcessor = new ImReelsLinkProcessor((Application) cVar.f27364a, new ImReelsLinkLinkResolver((in.swiggy.android.commoninterfaces.a) v1Var.get()));
        ImBlockingLoaderLinkProcessor imBlockingLoaderLinkProcessor = new ImBlockingLoaderLinkProcessor((Application) cVar.f27364a, new ImBlockingLoaderLinkResolver());
        ComposeWidgetsLinkProcessor composeWidgetsLinkProcessor = new ComposeWidgetsLinkProcessor(swiggyApplication, new ComposeWidgetsLinkResolver());
        AppLinkProcessor appLinkProcessor = new AppLinkProcessor(swiggyApplication, new AppLinkResolver((in.swiggy.android.commons.utils.a) v1Var4.get()), ImmutableSet.p(new in.swiggy.android.deeplinks.processor.j0(swiggyApplication, dagger.internal.b.a(eVar), new in.swiggy.android.deeplinkactivity.d(dagger.internal.b.a(eVar)))));
        SupportLinkProcessor supportLinkProcessor = new SupportLinkProcessor(swiggyApplication, new SupportLinkResolver());
        ChatLinkProcessor chatLinkProcessor = new ChatLinkProcessor(swiggyApplication, new ChatLinkResolver());
        TrackLinkProcessor trackLinkProcessor = new TrackLinkProcessor(swiggyApplication, new TrackLinkResolver());
        IDeepLinkProcessor iDeepLinkProcessor = (IDeepLinkProcessor) this.t3.get();
        WebLinkResolver webLinkResolver = new WebLinkResolver();
        dagger.internal.a aVar4 = this.N;
        WebLinkProcessor webLinkProcessor = new WebLinkProcessor(swiggyApplication, webLinkResolver, (in.swiggy.android.analytics.interfaces.a) aVar4.get(), (in.swiggy.android.analytics.newrelic.b) eVar5.get());
        webLinkProcessor.featureFlags = dagger.internal.b.a(eVar);
        WebLinkProcessorV2 webLinkProcessorV2R0 = R0();
        CollectionLinkProcessor collectionLinkProcessorJ = j();
        ExploreLinkProcessor exploreLinkProcessor = new ExploreLinkProcessor(swiggyApplication, new ExploreLinkResolver(), dagger.internal.b.a(eVar), Optional.of(I0()));
        dagger.a aVarA2 = dagger.internal.b.a(this.u3);
        PaymentDeepLinkResolverImpl paymentDeepLinkResolverImpl = new PaymentDeepLinkResolverImpl();
        v1 v1Var5 = this.e1;
        PaymentDeepLinkProcessor paymentDeepLinkProcessor = new PaymentDeepLinkProcessor(swiggyApplication, aVarA2, paymentDeepLinkResolverImpl, dagger.internal.b.a(v1Var5));
        AppUpdateLinkProcessor appUpdateLinkProcessor = new AppUpdateLinkProcessor(swiggyApplication, new AppUpdateLinkResolver());
        OrderDetailLinkProcessor orderDetailLinkProcessor = new OrderDetailLinkProcessor(swiggyApplication, new OrderDetailLinkResolver());
        RefundsHistoryProcessor refundsHistoryProcessor = new RefundsHistoryProcessor(swiggyApplication, new RefundsHistoryLinkResolver(), (in.swiggy.android.commoninterfaces.l) v1Var5.get());
        HomeLinkProcessor homeLinkProcessor = new HomeLinkProcessor(swiggyApplication, new HomeLinkResolver());
        TrackLinkOnWebViewProcessor trackLinkOnWebViewProcessor = new TrackLinkOnWebViewProcessor(swiggyApplication, new TrackLinkOnWebViewResolver());
        DynamicWidgetLinkResolver dynamicWidgetLinkResolver = new DynamicWidgetLinkResolver();
        dagger.internal.e eVar8 = this.V2;
        DynamicWidgetProcessor dynamicWidgetProcessor = new DynamicWidgetProcessor(swiggyApplication, dynamicWidgetLinkResolver, (in.swiggy.android.deeplink.interfaces.a) eVar8.get());
        dynamicWidgetProcessor.sharedPreferences = (SharedPreferences) eVar4.get();
        dynamicWidgetProcessor.mSwiggyEventHandler = (in.swiggy.android.analytics.interfaces.a) aVar4.get();
        ShareFeatureLinkProcessor shareFeatureLinkProcessor = new ShareFeatureLinkProcessor(swiggyApplication, new ShareFeatureDeeplinkResolver());
        shareFeatureLinkProcessor.mSwiggyEventHandler = (in.swiggy.android.analytics.interfaces.a) aVar4.get();
        return new in.swiggy.android.deeplink.a(ImmutableSet.u(reorderOnSearchLinkProcessor, cityLinkProcessor, timelineLinkProcessor, superLinkProcessor, shoppingListSearchLinkProcessor, shoppingListV2Processor, restLinkProcessor, dailyDeeplinkProcessor, menuRestInfoLinkProcessor, timelineByUserTypeProcessor, menuLinkProcessorP0, restaurantListLinkProcessor, ratingDeeplinkProcessor, superV2LinkProcessor, suggesterLinkProcessor, irctcLinkProcessor, hdfcCreditCardLinkProcessor, cartLinkProcessor, dinersLinkProcessor, dineoutSeoLinkProcessor, instaMaxLinkProcessor, insanelygoodLinkProcessor, combinedInventoryLinkProcessor, dineoutScenesLinkProcessor, fullScreenGalleryLinkProcessor, dinersCartLinkProcessor, superPlanHalfCardLinkProcessor, bookingListLinkProcessor, eventsDetailLinkProcessor, cityGuideLinkProcessor, cityRestLinkProcessor, seoCityOrderOnlineLinkProcessor, seoDishCuisineLinkProcessor, seoSearchLinkProcessor, seoRestaurantLinkProcessor, userPhoneConsentDeeplinkProcessor, reelsLinkProcessor, dineoutGalleryLinkProcessor, dineoutDigitalMenuDeeplinkProcessor, shoppingListProcessor, nativePDPProcessor, giftCardCustomizeProcessor, miniOverlayLinkProcessor, nearMeLinkProcessor, chatBotScreenLinkProcessor, movieBeamQRScanLinkProcessor, movieBeamAddAddressLinkProcessor, copyTextLinkProcessor, landingCollectionDeeplinkProcessorF0, seoWebLinkProcessor, imReelsLinkProcessor, imBlockingLoaderLinkProcessor, composeWidgetsLinkProcessor, appLinkProcessor, supportLinkProcessor, chatLinkProcessor, trackLinkProcessor, iDeepLinkProcessor, webLinkProcessor, webLinkProcessorV2R0, collectionLinkProcessorJ, exploreLinkProcessor, paymentDeepLinkProcessor, appUpdateLinkProcessor, orderDetailLinkProcessor, refundsHistoryProcessor, homeLinkProcessor, trackLinkOnWebViewProcessor, dynamicWidgetProcessor, shareFeatureLinkProcessor, new OpenAppProcessor(swiggyApplication, new OpenAppResolver(), dagger.internal.b.a(aVar2)), new SwiggyRateAppDeeplinkProcessor(swiggyApplication, new SwiggyRateAppDeeplinkResolver(), (in.swiggy.android.differentialapps.b) eVar7.get()), new SettingLinkProcessor(swiggyApplication, new SettingLinkResolver(), (in.swiggy.android.repositories.interfaces.a) eVar2.get()), p(), new MapsLinkProcessor(new MapsLinkResolver(), swiggyApplication), new DialerLinkProcessor(new DialerLinkResolver(), swiggyApplication), new SubscriptionPurchaseProcessor(swiggyApplication, new SubscriptionPurchaseResolver(), (SharedPreferences) eVar4.get()), new RequestAddressLinkProcessor(swiggyApplication, new RequestAddressLinkResolver(), (in.swiggy.android.repositories.interfaces.a) eVar2.get()), new ManageAddressLinkProcessor(swiggyApplication, new ManageAddressLinkResolver((in.swiggy.android.repositories.interfaces.a) eVar2.get())), new SelectAddressLinkProcessor(swiggyApplication, new SelectAddressLinkResolver()), new ScratchCardLinkProcessor(swiggyApplication, new ScratchCardLinkResolver()), new EditReceiverDetailsProcessor(swiggyApplication, new EditReceiverDetailsResolver()), new PrintPageProcessor(this.f40457a, new PrintPageResolver(), dagger.internal.b.a(this.E3), (in.swiggy.android.commoninterfaces.a) v1Var.get(), dagger.internal.b.a(eVar)), new GiftCardOrdersProcessor(swiggyApplication, new GiftCardOrdersResolver()), new PrintDocumentLinkProcessor(swiggyApplication, new PrintDocumentLinkResolver(), (in.swiggy.android.commoninterfaces.a) v1Var.get(), dagger.internal.b.a(eVar)), new CategoryListingHalfCardProcessor((Application) cVar.f27364a, new CategoryListingHalfCardResolver(), dagger.internal.b.a(eVar)), new EdmLinkProcessor(this.f40457a, new EdmLinkResolver(), (SharedPreferences) eVar4.get(), (IFeatureFlags) eVar.get(), (in.swiggy.android.commoninterfaces.a) v1Var.get()), new RatingSampleDeeplinkProcessor(swiggyApplication, new RatingSampleResolver()), new PayBillDineoutLinkProcessor(swiggyApplication, new PayBillDineoutLinkResolver())), (in.swiggy.android.deeplink.interfaces.a) eVar8.get(), (in.swiggy.android.deeplink.interfaces.b) v1Var3.get(), (in.swiggy.android.analytics.interfaces.a) aVar4.get(), (IFeatureFlags) eVar.get());
    }

    public final in.swiggy.android.deeplinks.a n() {
        in.swiggy.android.deeplinks.a aVar = new in.swiggy.android.deeplinks.a(dagger.internal.b.a(this.Z), dagger.internal.b.a(this.S2), dagger.internal.b.a(this.T2), dagger.internal.b.a(this.s), dagger.internal.b.a(this.f40467l));
        aVar.f41434f = (IFeatureFlags) this.f40463h.get();
        return aVar;
    }

    public final in.swiggy.android.imCart.y n0() {
        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) this.E3.get();
        k9.j(yVar);
        return yVar;
    }

    public final com.google.android.play.core.integrity.d o() {
        dagger.internal.e eVar = this.Q2;
        in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a aVar = new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a((in.swiggy.android.apputils.bottombar.d) eVar.get(), 2);
        in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a aVar2 = new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a((in.swiggy.android.apputils.bottombar.d) eVar.get(), 4);
        in.swiggy.android.apputils.bottombar.d dVar = (in.swiggy.android.apputils.bottombar.d) eVar.get();
        DashWebLinkResolver dashWebLinkResolverL = l();
        in.swiggy.android.apputils.bottombar.c cVar = (in.swiggy.android.apputils.bottombar.c) this.O2.get();
        dagger.internal.a aVar3 = this.Z;
        in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.d dVar2 = new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.d(dVar, dashWebLinkResolverL, cVar, (in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar3.get());
        in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.e eVar2 = new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.e(new WebLinkResolverV2(), (in.swiggy.android.apputils.bottombar.d) eVar.get());
        in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a aVar4 = new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a((in.swiggy.android.apputils.bottombar.d) eVar.get(), 3);
        in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a aVar5 = new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a((in.swiggy.android.apputils.bottombar.d) eVar.get(), 0);
        IDinersLinkResolver iDinersLinkResolver = (IDinersLinkResolver) this.R2.get();
        in.swiggy.android.apputils.bottombar.d dVar3 = (in.swiggy.android.apputils.bottombar.d) eVar.get();
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = (in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar3.get();
        dagger.internal.e eVar3 = this.f40463h;
        ImmutableSet immutableSetU = ImmutableSet.u(aVar, aVar2, dVar2, eVar2, aVar4, aVar5, new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.b(iDinersLinkResolver, dVar3, bVar, (IFeatureFlags) eVar3.get()), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.c(r(), (in.swiggy.android.apputils.bottombar.d) eVar.get(), (in.swiggy.android.deeplink.interfaces.b) this.U2.get(), (IFeatureFlags) eVar3.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar3.get(), dagger.internal.b.a(this.f40467l)), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a((in.swiggy.android.apputils.bottombar.d) eVar.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar3.get()));
        immutableSetU.getClass();
        com.google.android.play.core.integrity.d dVar4 = new com.google.android.play.core.integrity.d();
        dVar4.f22678a = immutableSetU;
        return dVar4;
    }

    public final in.swiggy.android.deeplinkactivity.i o0() {
        return new in.swiggy.android.deeplinkactivity.i(dagger.internal.b.a(this.f40463h), (in.swiggy.android.commons.utils.a) this.f40467l.get());
    }

    public final DiscoveryScreenLinkProcessor p() {
        return new DiscoveryScreenLinkProcessor(this.f40457a, r(), (in.swiggy.android.repositories.interfaces.b) this.f40466k.get(), (in.swiggy.android.apputils.bottombar.d) this.Q2.get(), dagger.internal.b.a(this.f40463h), (in.swiggy.android.commoninterfaces.a) this.f40458c.get(), (in.swiggy.android.commoninterfaces.d) this.f40461f.get());
    }

    public final MenuLinkProcessor p0() {
        return new MenuLinkProcessor((Application) this.f40460e.f27364a, new MenuLinkResolver((in.swiggy.android.differentialapps.b) this.s.get()), (in.swiggy.android.menupage.d) this.i3.get(), (in.swiggy.android.repositories.interfaces.a) this.o.get(), (in.swiggy.android.commoninterfaces.a) this.f40458c.get(), o0(), Optional.of(dagger.internal.b.a(this.h3)), dagger.internal.b.a(this.f40463h));
    }

    public final DiscoveryScreenLinkResolver q() {
        return new DiscoveryScreenLinkResolver((IFeatureFlags) this.f40463h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) this.Z.get(), dagger.internal.b.a(this.f40467l));
    }

    public final in.swiggy.android.menupage.navigator.b q0() {
        return new in.swiggy.android.menupage.navigator.b(dagger.internal.b.a(this.i3));
    }

    public final DiscoveryScreenResolver r() {
        return new DiscoveryScreenResolver((IFeatureFlags) this.f40463h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) this.Z.get(), dagger.internal.b.a(this.f40467l));
    }

    public final in.swiggy.android.tejas.feature.dynamicwidget.network.api.a s() {
        return in.swiggy.android.analytics_sdk.b.v((Retrofit) this.m9.get(), (Retrofit) this.a6.get(), (in.swiggy.android.tejas.network.retrofit.utils.d) this.y.get());
    }

    public final String s0() {
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        aVar.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        if (com.bumptech.glide.d.c0(dVar.a())) {
            return "im-an";
        }
        return com.bumptech.glide.d.Z(dVar.a()) ? "do-an" : "an";
    }

    public final in.swiggy.android.viewmodelfactoryutils.b t() {
        return new in.swiggy.android.viewmodelfactoryutils.b((in.swiggy.android.analytics.newrelic.b) this.f40465j.get(), (in.swiggy.android.commons.utils.a) this.f40467l.get(), (in.swiggy.android.commoninterfaces.e) this.f40464i.get());
    }

    public final void t0() {
        k9.f((in.swiggy.android.commoninterfaces.d) this.f40461f.get());
    }

    public final FilterUiType u() {
        return k9.t(new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) this.f40463h.get(), (in.swiggy.android.commons.utils.a) this.f40467l.get()));
    }

    public final androidx.camera.view.c u0() {
        return new androidx.camera.view.c((in.swiggy.android.discovery.pageskeleton.datamanager.b) this.Z.get(), dagger.internal.b.a(this.E3), dagger.internal.b.a(this.A3), (in.swiggy.android.instamart.repository.k) this.Y.get(), (in.swiggy.android.imCart.shipment.a) this.B3.get(), dagger.internal.b.a(this.y2));
    }

    public final in.swiggy.android.tejas.feature.address.v2.usecase.e v() {
        return new in.swiggy.android.tejas.feature.address.v2.usecase.e(d());
    }

    public final in.swiggy.android.tejas.feature.offers.a v0() {
        return new in.swiggy.android.tejas.feature.offers.a(in.swiggy.android.launchApi.aggregated.b.i((Retrofit) this.k2.get()), new in.swiggy.android.tejas.e());
    }

    public final OkHttpClient.Builder w() {
        OkHttpClient okHttpClient = (OkHttpClient) this.D.get();
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        in.swiggy.android.tejas.network.retrofit.di.c.INSTANCE.getClass();
        okHttpClient.getClass();
        aVar.getClass();
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        long jG = ((in.swiggy.android.dependencyconfig.d) aVar).d().g();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (jG > 0) {
            builderNewBuilder.pingInterval(jG, timeUnit);
        }
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        builderNewBuilder.getClass();
        builderNewBuilder.connectTimeout(10L, timeUnit);
        builderNewBuilder.writeTimeout(10L, timeUnit);
        OkHttpClient.Builder timeout = builderNewBuilder.readTimeout(10L, timeUnit);
        com.facebook.appevents.internal.e.i(timeout);
        return timeout;
    }

    public final in.swiggy.android.tejas.ozone.repository.b w0() {
        Retrofit retrofit = (Retrofit) this.k2.get();
        in.swiggy.android.tejas.ozone.module.b.Dependencies.getClass();
        retrofit.getClass();
        IOzoneApi iOzoneApi = (IOzoneApi) retrofit.create(IOzoneApi.class);
        com.facebook.appevents.internal.e.i(iOzoneApi);
        return new in.swiggy.android.tejas.ozone.repository.b(iOzoneApi);
    }

    public final in.swiggy.android.analytics.gtm.e x() {
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f40467l.get();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) this.o.get();
        com.google.android.play.core.integrity.d dVarA = A();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) this.t.get();
        String strS0 = s0();
        aVar.getClass();
        aVar2.getClass();
        cVar.getClass();
        return new in.swiggy.android.analytics.gtm.e(aVar, aVar2, dVarA, cVar, strS0);
    }

    public final androidx.work.impl.model.c x0() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f40459d.get();
        in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) this.f40461f.get();
        sharedPreferences.getClass();
        dVar.getClass();
        androidx.work.impl.model.c cVar = new androidx.work.impl.model.c();
        cVar.f12620a = sharedPreferences;
        cVar.b = dVar;
        return cVar;
    }

    public final androidx.compose.ui.node.c1 y() {
        androidx.compose.ui.node.c1 c1Var = new androidx.compose.ui.node.c1(dagger.internal.b.a(this.t3), Optional.of(I0()), dagger.internal.b.a(this.f40463h));
        c1Var.f7781e = dagger.internal.b.a(this.i3);
        c1Var.f7782f = (in.swiggy.android.repositories.interfaces.b) this.f40466k.get();
        c1Var.f7783g = (SharedPreferences) this.f40459d.get();
        c1Var.f7784h = dagger.internal.b.a(this.F3);
        c1Var.f7785i = dagger.internal.b.a(this.e1);
        c1Var.f7786j = dagger.internal.b.a(this.na);
        c1Var.f7787k = dagger.internal.b.a(this.s);
        return c1Var;
    }

    public final in.swiggy.android.discovery.datamanager.d y0() {
        in.swiggy.android.discovery.datamanager.d dVar = new in.swiggy.android.discovery.datamanager.d();
        dVar.f55574a = "page_skeleton_error";
        dVar.b = dagger.internal.b.a(this.f40465j);
        dVar.f55575c = (in.swiggy.android.commons.utils.contextservice.c) this.t.get();
        return dVar;
    }

    public final IAggregatedEntityAPI z() {
        return in.swiggy.android.launchApi.aggregated.b.e((Retrofit) this.Z2.get());
    }

    public final com.moengage.core.internal.repository.e z0() {
        ((in.swiggy.android.commons.utils.a) this.f40467l.get()).getClass();
        return new com.moengage.core.internal.repository.e();
    }
}
