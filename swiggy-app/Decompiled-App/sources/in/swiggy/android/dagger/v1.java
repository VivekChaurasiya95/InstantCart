package in.swiggy.android.dagger;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.address.formV2.AddressFormActivityV2;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.AddressActivityV2;
import in.swiggy.android.activities.AddressActivityV5;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.activities.InstamartProductDescriptionActivity;
import in.swiggy.android.activities.MultiChatActivity;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.activities.RequestAddressActivity;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.activities.SettingsUpdateActivity;
import in.swiggy.android.cachemanager.CacheCleanUpWorker;
import in.swiggy.android.cachemanager.CachePartitionLoggerWorker;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.backgroundjobs.RefundFeedbackWorker;
import in.swiggy.android.dash.feedback.DashFeedbackWorker;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutScenesLinkProcessor;
import in.swiggy.android.deeplinks.resolver.CollectionLinkResolver;
import in.swiggy.android.deeplinks.resolver.DineoutScenesLinkResolver;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.InstamartWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.LandingCollectionDeeplinkResolver;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.discovery.shortcuts.data.InstamartShortcutInfo;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.dodigitalmenu.liveupdate.DigitalMenuLiveTapActivity;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.feature.cache.ClearCacheWorker;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.datasharing.DataShareActivity;
import in.swiggy.android.feature.deviceId.DeviceIdWorker;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.dynamicAppIcon.AppIconSchedulerWorker;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.fingerprint.FingerprintEventWorker;
import in.swiggy.android.feature.fingerprint.TnsApiWorker;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoActivity;
import in.swiggy.android.feature.home.SyncAdIdWorker;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.notificationkit.chatnotification.worker.ChatNotificationReplyWorker;
import in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder;
import in.swiggy.android.notificationkit.services.KabootarDismissNotification;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.perfmetrics.startup.StartupConfig;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.receiver.AppUpdateBroadcastReceiver;
import in.swiggy.android.reels.activity.ReelsActivity;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.repositories.cart.services.CartIOService;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.repositories.cart.services.CartServiceFactory;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IMCartIOService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroUtils;
import in.swiggy.android.screenshotcapture.internal.store.db.ScreenshotDatabase;
import in.swiggy.android.screenshotcapture.internal.upload.ScreenshotUploadWorker;
import in.swiggy.android.searchlandingkit.db.RecentsDatabase;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.services.ClearCachePeriodicWorker;
import in.swiggy.android.services.EdmPostFeedbackWorker;
import in.swiggy.android.services.FetchUserAddressesWorker;
import in.swiggy.android.services.FetchUserProfileWorker;
import in.swiggy.android.services.ImRatingSubmitWorker;
import in.swiggy.android.services.ImageCachingUtilWorker;
import in.swiggy.android.services.OverlaysEventWorker;
import in.swiggy.android.services.RegistrationWorker;
import in.swiggy.android.services.SendFeedBackWorker;
import in.swiggy.android.services.SyncSettingsWorker;
import in.swiggy.android.services.UserLogoutWorker;
import in.swiggy.android.services.WebAssetBackupWorker;
import in.swiggy.android.services.WebResourceDownloadWorker;
import in.swiggy.android.services.devicedetails.DeviceDetailsPeriodicWorker;
import in.swiggy.android.services.devicedetails.DeviceDetailsWorker;
import in.swiggy.android.services.network.NetworkPreHeatWorker;
import in.swiggy.android.services.precache.AssetPreCacheWorker;
import in.swiggy.android.services.precache.NetworkAssetPreCacheWorker;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.systemcheck.tools.SystemHealthValidator;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.apiinterface.ICheckoutClientCartApi;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.feature.menu.IMenuListingAPI;
import in.swiggy.android.tejas.im.feature.IInstamartApi;
import in.swiggy.android.tejas.payment.IPaymentV2Api;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.utils.deviceinfo.DeviceInfoLoggerWorker;
import in.swiggy.android.utils.media.MediaCodecLoggerWorker;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import in.swiggy.swiggylytics.core.jobs.WorkManagerUtil;
import in.swiggy.swiggylytics.core.models.config.NetworkConfig;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptyList;
import okhttp3.Cache;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class v1 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f40412a;
    public final int b;

    public v1(w1 w1Var, int i2) {
        this.f40412a = w1Var;
        this.b = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object a() {
        Dns iVar;
        Object bVar;
        int i2 = 7;
        int i3 = 8;
        int i4 = 3;
        int i5 = 9;
        int i6 = 1;
        int i7 = 0;
        w1 w1Var = this.f40412a;
        int i8 = this.b;
        switch (i8) {
            case 0:
                return new in.swiggy.android.implementation.a();
            case 1:
                in.swiggy.android.commonapp.navigator.b bVarC = in.swiggy.android.analytics_sdk.b.c();
                w1.b(w1Var, bVarC);
                return bVarC;
            case 2:
                return g.e((SharedPreferences) w1Var.f40459d.get(), ImmutableSet.l((Collection) w1Var.f40462g.get()));
            case 3:
                return in.swiggy.android.config.e.g(w1Var.f40457a);
            case 4:
                return in.swiggy.android.config.e.n((SharedPreferences) w1Var.f40459d.get(), (Context) w1Var.f40460e.get(), w1Var.D(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 5:
                return new in.swiggy.android.feature.buildconfig.a();
            case 6:
                return new in.swiggy.android.apputils.e((in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
            case 7:
                return new in.swiggy.android.deeplink.b(w1Var.m(), new InstamartWebLinkResolver());
            case 8:
                return new in.swiggy.android.dependencyconfig.d(dagger.internal.b.a(w1Var.f40464i), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get(), w1Var.f40457a, (SharedPreferences) w1Var.f40459d.get(), dagger.internal.b.a(w1Var.f40466k));
            case 9:
                in.swiggy.android.config.c cVarA = in.swiggy.android.config.e.a(w1Var.f40457a, (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get(), new in.swiggy.android.analytics.gtm.b(i6), dagger.internal.b.a(w1Var.f40463h));
                w1.c(w1Var, cVarA);
                return cVarA;
            case 10:
                return g.j(w1Var.f40457a, (in.swiggy.android.commoninterfaces.e) w1Var.f40464i.get(), dagger.internal.b.a(w1Var.f40459d), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 11:
                return g.g(w1Var.f40457a);
            case 12:
                return in.swiggy.android.config.e.i((Application) w1Var.f40460e.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.repositories.address.a) w1Var.n.get());
            case 13:
                return g.i((Application) w1Var.f40460e.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get());
            case 14:
                return new in.swiggy.address.utils.c();
            case 15:
                return new in.swiggy.android.menupage.d((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get(), (IMroCartService) w1Var.p0.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.d3), Optional.of(dagger.internal.b.a(w1Var.h3)), w1Var.o0(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.g3));
            case 16:
                return new in.swiggy.android.discovery.datamanager.c((SharedPreferences) w1Var.f40459d.get(), in.swiggy.android.config.e.k(), w1Var.y0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.x0(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), dagger.internal.b.a(w1Var.N2), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.discovery.utils.cache.n) w1Var.W2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), g.d(), new in.swiggy.android.apps.swiggy.a(i7), w1Var.f40457a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 17:
                return in.swiggy.android.config.e.j(w1Var.f40457a, (in.swiggy.android.commons.utils.j) w1Var.p.get(), dagger.internal.b.a(w1Var.f40466k), dagger.internal.b.a(w1Var.f40465j), (SharedPreferences) w1Var.f40459d.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.q), dagger.internal.b.a(w1Var.s));
            case 18:
                return new in.swiggy.android.commons.utils.j((Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.utils.metadata.a((IFeatureFlags) w1Var.f40463h.get());
            case 20:
                in.swiggy.android.differentialapps.c cVar = new in.swiggy.android.differentialapps.c((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                cVar.f41487c = (SharedPreferences) w1Var.f40459d.get();
                return cVar;
            case 21:
                SwiggyApplication swiggyApplication = w1Var.f40457a;
                swiggyApplication.getClass();
                return new in.swiggy.android.mvvm.l(swiggyApplication);
            case 22:
                in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.dependencyconfig.a aVar2 = (in.swiggy.android.dependencyconfig.a) w1Var.u.get();
                return in.swiggy.android.config.e.h((SharedPreferences) w1Var.f40459d.get(), w1Var.A(), w1Var.f40457a, w1Var.x(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), aVar, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), aVar2, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SwiggylyticsConfigManager) w1Var.w.get(), w1Var.s0(), (Set) w1Var.L2.get());
            case 23:
                return new in.swiggy.android.dependencyconfig.a((Application) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 24:
                return in.swiggy.android.config.e.e((Application) w1Var.f40460e.f27364a, (IFeatureFlags) w1Var.f40463h.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.repositories.address.a) w1Var.n.get());
            case 25:
                return new in.swiggy.android.analytics.d((IFeatureFlags) w1Var.f40463h.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commoninterfaces.e) w1Var.f40464i.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 26:
                return ImmutableSet.p((EventHandler) w1Var.K2.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Context context = (Context) w1Var.f40460e.f27364a;
                dagger.a aVarA = dagger.internal.b.a(w1Var.V);
                in.swiggy.android.commons.utils.a aVar3 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                dagger.a aVarA2 = dagger.internal.b.a(w1Var.J2);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var.f40459d);
                context.getClass();
                aVarA.getClass();
                aVar3.getClass();
                aVarA2.getClass();
                aVarA3.getClass();
                return new in.swiggy.android.swiggylytics.eventHandlers.c(aVarA, context, new NetworkConfig(((in.swiggy.android.dependencyconfig.d) aVar3).d().d()), aVarA2, aVarA3);
            case 28:
                Dns dns = (Dns) w1Var.z.get();
                OkHttpClient.Builder builderL0 = w1Var.L0();
                ImmutableMap immutableMapL0 = w1Var.l0();
                in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                dns.getClass();
                immutableMapL0.getClass();
                dVar.getClass();
                in.swiggy.android.commons.utils.p.d(builderL0);
                in.swiggy.android.tejas.network.utils.m mVar = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                Interceptor[] interceptorArr = {in.swiggy.android.tejas.network.utils.i.l(), immutableMapL0.get(in.swiggy.android.network.interceptors.s.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.f.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.l.class), immutableMapL0.get(in.swiggy.android.network.interceptors.y.class), immutableMapL0.get(in.swiggy.android.network.interceptors.p.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.g.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.i.class), immutableMapL0.get(in.swiggy.android.network.interceptors.c.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.s.class), immutableMapL0.get(in.swiggy.android.network.interceptors.w.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.k.class), immutableMapL0.get(in.swiggy.android.feature.cache.d.class), immutableMapL0.get(in.swiggy.android.network.interceptors.f.class), immutableMapL0.get(in.swiggy.android.network.interceptors.z.class), immutableMapL0.get(in.swiggy.android.network.interceptors.o.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.c.class), immutableMapL0.get(in.swiggy.android.network.interceptors.r.class), immutableMapL0.get(in.swiggy.android.network.interceptors.a.class), immutableMapL0.get(in.swiggy.android.network.interceptors.l.class), immutableMapL0.get(in.swiggy.android.network.interceptors.u.class), immutableMapL0.get(in.swiggy.android.commons.breadcrumb.network.a.class), immutableMapL0.get(in.swiggy.android.feature.network.a.class)};
                for (int i9 = 0; i9 < 23; i9++) {
                    in.swiggy.android.mobile_toolkit.c cVar2 = interceptorArr[i9];
                    in.swiggy.android.tejas.network.utils.m mVar2 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                    if (cVar2 != 0) {
                        try {
                            builderL0.addInterceptor(cVar2);
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l(in.swiggy.android.tejas.network.utils.m.TAG, e2);
                        }
                    }
                }
                builderL0.networkInterceptors().add(in.swiggy.android.tejas.network.utils.i.s(false));
                builderL0.dns(dns);
                in.swiggy.android.tejas.network.utils.m.INSTANCE.getClass();
                in.swiggy.android.tejas.network.utils.m.a(builderL0);
                OkHttpClient okHttpClientBuild = builderL0.build();
                com.facebook.appevents.internal.e.i(okHttpClientBuild);
                return okHttpClientBuild;
            case 29:
                Dns dns2 = (in.swiggy.android.network.dns.a) w1Var.x.get();
                in.swiggy.android.network.dns.d dVar2 = new in.swiggy.android.network.dns.d((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                in.swiggy.android.network.dns.b bVar2 = new in.swiggy.android.network.dns.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get());
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.tejas.network.retrofit.utils.d dVar3 = (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get();
                dns2.getClass();
                sharedPreferences.getClass();
                dVar3.getClass();
                if (com.facebook.appevents.j.C(Boolean.valueOf(com.facebook.appevents.j.O(sharedPreferences.getString("android_custom_dns_resolution_enabled", "true"), false)))) {
                    dns2 = Dns.SYSTEM;
                } else if (dVar3.r()) {
                    dns2 = dVar2;
                } else if (dVar3.q()) {
                    dns2 = bVar2;
                }
                if (!dVar3.o()) {
                    if (dVar3.n()) {
                        iVar = new in.swiggy.android.tejas.dns.i(dns2);
                    }
                    com.facebook.appevents.internal.e.i(dns2);
                    return dns2;
                }
                iVar = new in.swiggy.android.tejas.dns.k(dns2);
                dns2 = iVar;
                com.facebook.appevents.internal.e.i(dns2);
                return dns2;
            case 30:
                return new in.swiggy.android.network.dns.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 31:
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.b bVar3 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                sharedPreferences2.getClass();
                bVar3.getClass();
                return new in.swiggy.android.tejas.network.retrofit.utils.d(sharedPreferences2, new androidx.compose.foundation.layout.b3(bVar3, i5));
            case 32:
                OkHttpClient okHttpClient = (OkHttpClient) w1Var.C.get();
                in.swiggy.android.tejas.network.retrofit.interceptors.k kVar = new in.swiggy.android.tejas.network.retrofit.interceptors.k();
                in.swiggy.android.tejas.network.retrofit.di.c.INSTANCE.getClass();
                okHttpClient.getClass();
                OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
                builderNewBuilder.addInterceptor(kVar);
                OkHttpClient okHttpClientBuild2 = builderNewBuilder.build();
                com.facebook.appevents.internal.e.i(okHttpClientBuild2);
                return okHttpClientBuild2;
            case 33:
                Dns dns3 = (Dns) w1Var.z.get();
                in.swiggy.android.tejas.network.retrofit.utils.d dVar4 = (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get();
                in.swiggy.android.tejas.network.retrofit.interceptors.i iVar2 = new in.swiggy.android.tejas.network.retrofit.interceptors.i((in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                EventListener.Factory factory = (EventListener.Factory) w1Var.B.get();
                in.swiggy.android.commons.utils.a aVar4 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.tejas.network.retrofit.di.c.INSTANCE.getClass();
                dns3.getClass();
                dVar4.getClass();
                factory.getClass();
                aVar4.getClass();
                iFeatureFlags.getClass();
                OkHttpClient.Builder builderE = in.swiggy.android.commons.utils.p.e(iFeatureFlags);
                in.swiggy.android.commons.utils.p.d(builderE);
                if (dVar4.m()) {
                    builderE.dns(dns3);
                }
                builderE.eventListenerFactory(factory);
                builderE.interceptors().add(iVar2);
                builderE.networkInterceptors().add(in.swiggy.android.tejas.network.utils.i.s(((in.swiggy.android.dependencyconfig.d) aVar4).f()));
                OkHttpClient okHttpClientBuild3 = builderE.build();
                com.facebook.appevents.internal.e.i(okHttpClientBuild3);
                return okHttpClientBuild3;
            case 34:
                in.swiggy.android.tejas.network.retrofit.utils.b bVar4 = (in.swiggy.android.tejas.network.retrofit.utils.b) w1Var.A.get();
                in.swiggy.android.tejas.network.retrofit.di.b.INSTANCE.getClass();
                bVar4.getClass();
                return new in.swiggy.android.tejas.network.retrofit.listeners.c(bVar4);
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                in.swiggy.android.tejas.network.retrofit.utils.d dVar5 = (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get();
                sharedPreferences3.getClass();
                bVar5.getClass();
                dVar5.getClass();
                return new in.swiggy.android.network.c(sharedPreferences3, bVar5, dVar5);
            case 36:
                in.swiggy.android.commons.utils.a aVar5 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.tejas.network.retrofit.interceptors.n.Companion.getClass();
                aVar5.getClass();
                return in.swiggy.android.tejas.network.utils.i.s(((in.swiggy.android.dependencyconfig.d) aVar5).f());
            case 37:
                return new in.swiggy.android.network.interceptors.y((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.tejas.api.a) w1Var.F.get(), (in.swiggy.android.repositories.address.a) w1Var.n.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.feature.loyalty.a) w1Var.G.get());
            case 38:
                return new in.swiggy.android.dependencyconfig.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 39:
                Context context2 = (Context) w1Var.f40460e.f27364a;
                context2.getClass();
                return new in.swiggy.android.feature.loyalty.a(context2);
            case 40:
                SwiggyApplication swiggyApplication2 = w1Var.f40457a;
                swiggyApplication2.getClass();
                SharedPreferences sharedPreferences4 = swiggyApplication2.getSharedPreferences("core.plugin.data.storage", 0);
                sharedPreferences4.getClass();
                return sharedPreferences4;
            case RequestError.NO_DEV_KEY /* 41 */:
                return in.swiggy.android.tejas.feature.trackv3.b.o((in.swiggy.android.tejas.network.d) w1Var.J.get());
            case 42:
                return in.swiggy.android.tejas.feature.trackv3.b.B((Context) w1Var.f40460e.f27364a);
            case 43:
                in.swiggy.android.dependencyconfig.a aVar6 = (in.swiggy.android.dependencyconfig.a) w1Var.u.get();
                in.swiggy.android.commons.utils.a aVar7 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                SharedPreferences sharedPreferences5 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.analytics.firebase.b bVar6 = (in.swiggy.android.analytics.firebase.b) w1Var.L.get();
                in.swiggy.android.repositories.interfaces.a aVar8 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                Application application = (Application) w1Var.f40460e.f27364a;
                AppsFlyerConversionListener appsFlyerConversionListener = (AppsFlyerConversionListener) w1Var.O.get();
                dagger.a aVarA4 = dagger.internal.b.a(w1Var.P);
                aVarA4.getClass();
                return new in.swiggy.android.analytics.impl.a(aVar6, aVar7, application, sharedPreferences5, aVar8, bVar6, appsFlyerConversionListener, new in.swiggy.android.dataencryption.userdetails.a(aVarA4), new in.swiggy.android.analytics.gtm.b(i2));
            case 44:
                in.swiggy.android.dependencyconfig.a aVar9 = (in.swiggy.android.dependencyconfig.a) w1Var.u.get();
                in.swiggy.android.repositories.interfaces.a aVar10 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.commons.utils.a aVar11 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                Context context3 = (Context) w1Var.f40460e.f27364a;
                String value = ((in.swiggy.android.differentialapps.c) aVar9.f41463c).b.getValue("food_firebase_analytics_enabled");
                boolean zO = com.facebook.appevents.j.O(value != null ? value : "true", true);
                in.swiggy.android.analytics.firebase.b bVar7 = new in.swiggy.android.analytics.firebase.b();
                bVar7.b = context3;
                bVar7.f29999a = aVar10;
                bVar7.f30000c = zO;
                bVar7.f30001d = aVar11;
                return bVar7;
            case 45:
                return new in.swiggy.android.nux.feature.appsflyer.a((io.reactivex.processors.a) w1Var.M.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 46:
                return new io.reactivex.processors.a();
            case 47:
                return new in.swiggy.android.dataencryption.userdetails.g(dagger.internal.b.a(w1Var.o), dagger.internal.b.a(w1Var.f40460e), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.f40465j));
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                IMroCartService iMroCartService = (IMroCartService) w1Var.p0.get();
                com.facebook.appevents.internal.e.i(iMroCartService);
                return iMroCartService;
            case 49:
                return new MroCartService((ICartService) w1Var.U.get(), new CartServiceFactory((Application) w1Var.f40460e.f27364a, (in.swiggy.android.repositories.saveablecontexts.a) w1Var.R.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.repositories.cart.b) w1Var.T.get()), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.saveablecontexts.a) w1Var.R.get(), dagger.internal.b.a(w1Var.X1), (MroUtils) w1Var.c2.get(), (SharedPreferences) w1Var.f40459d.get());
            case 50:
                Application application2 = (Application) w1Var.f40460e.f27364a;
                in.swiggy.android.repositories.saveablecontexts.a aVar12 = (in.swiggy.android.repositories.saveablecontexts.a) w1Var.R.get();
                return new CartService(new CartIOService(application2, aVar12, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get()), new IMCartIOService(aVar12), (in.swiggy.android.repositories.cart.b) w1Var.T.get(), (SharedPreferences) w1Var.f40459d.get());
            case 51:
                return new in.swiggy.android.repositories.saveablecontexts.c((Application) w1Var.f40460e.f27364a, (IFeatureFlags) w1Var.f40463h.get(), false, false);
            case 52:
                in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get();
                gVar.getClass();
                return new in.swiggy.android.docart.cart.b(gVar);
            case 53:
                SwiggyApplication swiggyApplication3 = w1Var.f40457a;
                in.swiggy.android.analytics.newrelic.b bVar8 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                swiggyApplication3.getClass();
                bVar8.getClass();
                return new in.swiggy.android.docart.persistance.a(swiggyApplication3, bVar8);
            case 54:
                Retrofit retrofit = (Retrofit) w1Var.W.get();
                in.swiggy.android.tejas.a aVar13 = in.swiggy.android.tejas.a.INSTANCE;
                return new in.swiggy.android.menupage.utils.cart.k(new in.swiggy.android.menupage.utils.cart.l((ICheckoutClientCartApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ICheckoutClientCartApi.class), dagger.internal.b.a(w1Var.c0), (Context) w1Var.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.utils.w) w1Var.Y1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get(), (IFoodCartMetadataService) w1Var.a2.get()), new com.moengage.core.internal.utils.f((in.swiggy.android.tejas.apiServices.a) w1Var.b2.get()), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (IFeatureFlags) w1Var.f40463h.get(), (MroUtils) w1Var.c2.get());
            case 55:
                Retrofit.Builder builderF0 = w1Var.F0();
                in.swiggy.android.tejas.api.a aVar14 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar14.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar14).b, builderF0, "https://chkout.swiggy.com");
            case 56:
                return new in.swiggy.android.swiggylynx.headers.b((in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.feature.ozone.a) w1Var.X.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), in.swiggy.android.config.e.k(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.address.a) w1Var.n.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get());
            case 57:
                return new in.swiggy.android.feature.ozone.a(dagger.internal.b.a(w1Var.f40459d));
            case 58:
                return new in.swiggy.android.instamart.repository.k((SharedPreferences) w1Var.f40459d.get());
            case 59:
                return new in.swiggy.android.menupage.utils.cart.e(w1Var.N0(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (IFeatureFlags) w1Var.f40463h.get(), (IMroCartService) w1Var.p0.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.feature.payment.services.a((IMroCartService) w1Var.p0.get(), (ICartOperationsService) w1Var.A0.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.repositories.nps.service.a) w1Var.c1.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commoninterfaces.l) w1Var.e1.get(), (LocationManager) w1Var.g1.get(), new com.moengage.core.internal.utils.f((in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get()), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a) w1Var.A1.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.P), (in.swiggy.android.commonapp.worker.a) w1Var.T1.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 61:
                in.swiggy.android.repositories.nps.repository.a aVar15 = (in.swiggy.android.repositories.nps.repository.a) w1Var.C0.get();
                aVar15.getClass();
                in.swiggy.android.repositories.nps.service.a aVar16 = new in.swiggy.android.repositories.nps.service.a();
                aVar16.f62814a = aVar15;
                return aVar16;
            case 62:
                SharedPreferences sharedPreferences6 = (SharedPreferences) w1Var.f40459d.get();
                sharedPreferences6.getClass();
                in.swiggy.android.repositories.nps.repository.a aVar17 = new in.swiggy.android.repositories.nps.repository.a();
                aVar17.f62813a = sharedPreferences6;
                return aVar17;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.feature.web.a((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 64:
                SwiggyApplication swiggyApplication4 = w1Var.f40457a;
                swiggyApplication4.getClass();
                Object systemService = swiggyApplication4.getSystemService(FirebaseAnalytics.Param.LOCATION);
                systemService.getClass();
                return (LocationManager) systemService;
            case 65:
                return new in.swiggy.android.compass.defaulting.d((Context) w1Var.f40460e.f27364a, (LocationManager) w1Var.g1.get(), (SharedPreferences) w1Var.f40459d.get(), w1Var.B(), (in.swiggy.koordinates.addressDefaulting.a) w1Var.p1.get());
            case 66:
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                SharedPreferences sharedPreferences7 = (SharedPreferences) w1Var.f40459d.get();
                iFeatureFlags2.getClass();
                sharedPreferences7.getClass();
                i6 = (com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_new_defaulting_enabled"), false) && com.facebook.appevents.j.O(iFeatureFlags2.getValue("new_defaulting_logic"), false)) ? 1 : 0;
                com.moengage.core.internal.repository.e eVar = new com.moengage.core.internal.repository.e();
                if (i6 != 0) {
                    String string = sharedPreferences7.getString("android_location_address_config_v3", "{\"innerRadius1\":100,\"innerRadius2\":300,\"outerRadius\":500}");
                    in.swiggy.koordinates.addressDefaulting.models.b bVar9 = new in.swiggy.koordinates.addressDefaulting.models.b(100.0d, 300.0d, 500.0d);
                    if (string != null) {
                        try {
                            in.swiggy.android.compass.defaulting.b bVar10 = (in.swiggy.android.compass.defaulting.b) kotlinx.serialization.json.s.a(new in.swiggy.android.analytics.newrelic.h(i3)).b(string, in.swiggy.android.compass.defaulting.b.INSTANCE.serializer());
                            bVar9 = new in.swiggy.koordinates.addressDefaulting.models.b(bVar10.getInnerRadius1(), bVar10.getInnerRadius2(), bVar10.getOuterRadius());
                        } catch (Exception unused) {
                        }
                    }
                    bVar = new in.swiggy.koordinates.addressDefaulting.impl.d(eVar, bVar9);
                } else {
                    in.swiggy.koordinates.core.b bVar11 = new in.swiggy.koordinates.core.b(sharedPreferences7.getFloat("address_location_sorting_weights", 0.9f), sharedPreferences7.getFloat("address_recency_sorting_weights", 0.1f));
                    String string2 = sharedPreferences7.getString("android_location_address_config_v2", "{\"outerRadius\":\"500\",\"innerRadius\":\"100\",\"activeAddress\":\"100\",\"recentAddress\":\"49\",\"cartAddressRadius\":\"500\"}");
                    in.swiggy.koordinates.addressDefaulting.models.a aVar18 = new in.swiggy.koordinates.addressDefaulting.models.a(100.0d, 500.0d, 100, 25);
                    if (string2 != null) {
                        try {
                            in.swiggy.android.compass.defaulting.a aVar19 = (in.swiggy.android.compass.defaulting.a) kotlinx.serialization.json.s.a(new in.swiggy.android.analytics.newrelic.h(i5)).b(string2, in.swiggy.android.compass.defaulting.a.INSTANCE.serializer());
                            aVar18 = new in.swiggy.koordinates.addressDefaulting.models.a(aVar19.getInnerRadius(), aVar19.getOuterRadius(), aVar19.getActiveAddressUpperBound(), aVar19.getRecentActiveRadiusUpperBound());
                        } catch (Exception unused2) {
                        }
                    }
                    bVar = new in.swiggy.koordinates.addressDefaulting.impl.b(eVar, bVar11, aVar18);
                }
                return bVar;
            case 67:
                in.swiggy.android.swiggylocation.utils.eventmanager.c cVar3 = new in.swiggy.android.swiggylocation.utils.eventmanager.c();
                cVar3.f64827i = "null";
                return cVar3;
            case 68:
                SharedPreferences sharedPreferences8 = (SharedPreferences) w1Var.f40459d.get();
                sharedPreferences8.getClass();
                return new in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a(new com.facebook.b(sharedPreferences8));
            case 69:
                return new in.swiggy.android.commonapp.worker.a((in.swiggy.android.systemcheck.b) w1Var.C1.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.systemcheck.b();
            case 71:
                in.swiggy.grouporder.a aVar20 = new in.swiggy.grouporder.a();
                aVar20.f84373a = new ObservableBoolean(false);
                aVar20.b = new ObservableBoolean(false);
                aVar20.f84374c = new ObservableField("");
                return aVar20;
            case 72:
                in.swiggy.android.utils.w wVar = new in.swiggy.android.utils.w();
                wVar.f68110a = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                wVar.b = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                wVar.f68111c = (SharedPreferences) w1Var.f40459d.get();
                wVar.f68112d = dagger.internal.b.a(w1Var.P);
                return wVar;
            case 73:
                return new in.swiggy.android.tejas.feature.irctc.a();
            case 74:
                IMroCartService iMroCartService2 = (IMroCartService) w1Var.p0.get();
                com.facebook.appevents.internal.e.i(iMroCartService2);
                return iMroCartService2;
            case 75:
                Retrofit retrofit3 = (Retrofit) w1Var.W.get();
                in.swiggy.android.tejas.oldapi.b.Companion.getClass();
                retrofit3.getClass();
                Object objCreate = retrofit3.create(in.swiggy.android.tejas.apiServices.a.class);
                objCreate.getClass();
                return (in.swiggy.android.tejas.apiServices.a) objCreate;
            case 76:
                return new MroUtils((IFeatureFlags) w1Var.f40463h.get());
            case 77:
                return new in.swiggy.android.feature.address.dormantNudges.a((SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 78:
                return new in.swiggy.android.blpathways.b(dagger.internal.b.a(w1Var.f40459d), (IFeatureFlags) w1Var.f40463h.get());
            case 79:
                return new in.swiggy.android.screenshotcapture.internal.recording.d(dagger.internal.b.a(w1Var.r2), (in.swiggy.android.screenshotcapture.internal.a) w1Var.f2.get(), w1Var.g());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                in.swiggy.android.screenshotcapture.internal.config.a aVarG = w1Var.g();
                in.swiggy.android.screenshotcapture.internal.a aVar21 = (in.swiggy.android.screenshotcapture.internal.a) w1Var.f2.get();
                in.swiggy.android.mxn_common.helpers.b bVar12 = new in.swiggy.android.mxn_common.helpers.b(i4);
                in.swiggy.android.commons.utils.e eVar2 = in.swiggy.android.commons.utils.e.f31961a;
                return new in.swiggy.android.screenshotcapture.internal.b(aVarG, aVar21, new in.swiggy.android.screenshotcapture.internal.capture.l(bVar12, w1Var.h()), new in.swiggy.android.screenshotcapture.internal.capture.a(), new in.swiggy.android.accounts.fragmentservices.impl.e((Application) w1Var.f40460e.f27364a, dagger.internal.b.a(w1Var.t), dagger.internal.b.a(w1Var.f40461f), dagger.internal.b.a(w1Var.o)), new in.swiggy.android.screenshotcapture.internal.image.c(), (in.swiggy.android.screenshotcapture.internal.network.a) w1Var.g2.get(), w1Var.H0(), (in.swiggy.android.screenshotcapture.internal.f) w1Var.j2.get(), w1Var.h(), dagger.internal.b.a(w1Var.q2), dagger.internal.b.a(w1Var.o));
            case 81:
                return new in.swiggy.android.screenshotcapture.internal.a((Application) w1Var.f40460e.f27364a);
            case 82:
                return new in.swiggy.android.screenshotcapture.internal.network.a((Application) w1Var.f40460e.f27364a);
            case 83:
                ScreenshotDatabase screenshotDatabase = (ScreenshotDatabase) w1Var.h2.get();
                screenshotDatabase.getClass();
                in.swiggy.android.screenshotcapture.internal.store.db.c cVarX = screenshotDatabase.x();
                com.facebook.appevents.internal.e.i(cVarX);
                return cVarX;
            case 84:
                Application application3 = (Application) w1Var.f40460e.f27364a;
                application3.getClass();
                Context applicationContext = application3.getApplicationContext();
                applicationContext.getClass();
                androidx.room.t tVarD = androidx.room.b.d(applicationContext, ScreenshotDatabase.class, "swiggy_screenshot_queue.db");
                tVarD.p = false;
                tVarD.q = true;
                return (ScreenshotDatabase) tVarD.b();
            case 85:
                return new in.swiggy.android.screenshotcapture.internal.f((Application) w1Var.f40460e.f27364a);
            case 86:
                in.swiggy.android.screenshotcapture.internal.upload.b bVar13 = new in.swiggy.android.screenshotcapture.internal.upload.b();
                in.swiggy.android.screenshotcapture.internal.store.i iVarH0 = w1Var.H0();
                in.swiggy.android.screenshotcapture.internal.upload.p pVar = (in.swiggy.android.screenshotcapture.internal.upload.p) w1Var.o2.get();
                in.swiggy.android.screenshotcapture.internal.config.a aVarG2 = w1Var.g();
                in.swiggy.android.screenshotcapture.internal.upload.s sVar = new in.swiggy.android.screenshotcapture.internal.upload.s();
                dagger.a aVarA5 = dagger.internal.b.a(w1Var.p2);
                in.swiggy.android.commons.utils.e eVar3 = in.swiggy.android.commons.utils.e.f31961a;
                return new in.swiggy.android.screenshotcapture.internal.upload.n(bVar13, iVarH0, pVar, aVarG2, sVar, aVarA5);
            case 87:
                in.swiggy.android.screenshotcapture.internal.upload.o oVarC = in.swiggy.android.food.pageviewmodels.a0.C((Retrofit) w1Var.k2.get());
                in.swiggy.android.commons.utils.e eVar4 = in.swiggy.android.commons.utils.e.f31961a;
                return new in.swiggy.android.screenshotcapture.internal.upload.p(oVarC, new in.swiggy.android.screenshotcapture.internal.upload.k(), dagger.internal.b.a(w1Var.n2), w1Var.h());
            case 88:
                Retrofit.Builder builderF1 = w1Var.F0();
                in.swiggy.android.tejas.api.a aVar22 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar22.getClass();
                ((in.swiggy.android.dependencyconfig.b) aVar22).a();
                builderF1.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT);
                Retrofit retrofitBuild = builderF1.build();
                retrofitBuild.getClass();
                return retrofitBuild;
            case 89:
                return new in.swiggy.android.screenshotcapture.internal.dataplatform.b((in.swiggy.android.tejas.feature.dataplatform.b) w1Var.m2.get(), new in.swiggy.android.accounts.fragmentservices.impl.e((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), w1Var.A()), w1Var.h());
            case 90:
                return new in.swiggy.android.tejas.feature.dataplatform.b(in.swiggy.android.launchApi.aggregated.b.v((Retrofit) w1Var.l2.get()));
            case 91:
                return in.swiggy.android.tejas.u.a(w1Var.D0(), (in.swiggy.android.tejas.api.a) w1Var.F.get());
            case 92:
                return new in.swiggy.android.screenshotcapture.internal.upload.q((Application) w1Var.f40460e.f27364a, dagger.internal.b.a(w1Var.f40463h));
            case 93:
                return new in.swiggy.android.network.a();
            case 94:
                return new in.swiggy.android.tejas.utils.k();
            case 95:
                return new in.swiggy.android.network.interceptors.r((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.tejas.api.a) w1Var.F.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 96:
                return new in.swiggy.android.network.cronet.d((in.swiggy.android.network.cronet.c) w1Var.w2.get());
            case 97:
                return new in.swiggy.android.network.cronet.c((Context) w1Var.f40460e.f27364a, (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get());
            case 98:
                return new in.swiggy.android.instamart.repository.i(dagger.internal.b.a(w1Var.f40459d));
            case 99:
                return new in.swiggy.android.mobile_toolkit.a();
            default:
                defpackage.e.d(i8);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v142, types: [okhttp3.Interceptor] */
    /* JADX WARN: Type inference failed for: r0v242, types: [okhttp3.Interceptor] */
    /* JADX WARN: Type inference failed for: r0v99, types: [okhttp3.Interceptor] */
    /* JADX WARN: Type inference failed for: r14v3, types: [okhttp3.Interceptor[]] */
    /* JADX WARN: Type inference failed for: r14v7, types: [okhttp3.Interceptor[]] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r2v33, types: [okhttp3.OkHttpClient$Builder] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37, types: [okhttp3.OkHttpClient$Builder] */
    /* JADX WARN: Type inference failed for: r2v60, types: [okhttp3.OkHttpClient$Builder] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64, types: [okhttp3.OkHttpClient$Builder] */
    /* JADX WARN: Type inference failed for: r39v1 */
    /* JADX WARN: Type inference failed for: r39v2 */
    /* JADX WARN: Type inference failed for: r39v3 */
    /* JADX WARN: Type inference failed for: r3v23, types: [okhttp3.OkHttpClient$Builder] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [okhttp3.OkHttpClient$Builder] */
    /* JADX WARN: Type inference failed for: r6v10, types: [okhttp3.Interceptor[]] */
    public final Object b() {
        in.swiggy.android.swiggylytics.config.c cVar;
        ?? r3;
        ?? r2;
        ?? r4;
        String str = in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT;
        w1 w1Var = this.f40412a;
        int i2 = this.b;
        switch (i2) {
            case 100:
                return new in.swiggy.android.mobile_toolkit.c();
            case 101:
                return new in.swiggy.android.network.interceptors.q((in.swiggy.android.utils.metadata.a) w1Var.q.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 102:
                return new in.swiggy.android.network.interceptors.i((in.swiggy.android.utils.metadata.a) w1Var.q.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                return new in.swiggy.android.commons.breadcrumb.a(w1Var.f40463h, (Context) w1Var.f40460e.f27364a);
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return new in.swiggy.android.network.interceptors.c((in.swiggy.android.network.waf.d) w1Var.F2.get());
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                SwiggyApplication swiggyApplication = w1Var.f40457a;
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                swiggyApplication.getClass();
                iFeatureFlags.getClass();
                bVar.getClass();
                dVar.getClass();
                aVar.getClass();
                aVar2.getClass();
                sharedPreferences.getClass();
                Context applicationContext = swiggyApplication.getApplicationContext();
                applicationContext.getClass();
                return new in.swiggy.android.network.waf.d(applicationContext, iFeatureFlags, bVar, dVar, aVar, aVar2, sharedPreferences);
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                return new in.swiggy.android.feature.network.a();
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                return new in.swiggy.android.tejas.network.retrofit.interceptors.i((in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                iFeatureFlags2.getClass();
                try {
                    kotlinx.serialization.json.r rVar = in.swiggy.android.swiggylytics.config.d.f66120a;
                    String value = iFeatureFlags2.getValue("high_priority_events_config");
                    if (value == null) {
                        value = "\n{\"maxLiableLimit\":10,\"batchSize\":1,\"backgroundBatchSize\":2,\"maxFailureCount\":3,\"maxEventsList\":2000,\"pollingDurationForTimer\":5000,\"eventsList\":[\"impression-swiggy-bites-video\", \"realtime_deeplink_instrumentation\"],\"isEnabled\":true, \"schemaVersion\": \"1.0.1\"}\n    ";
                    }
                    rVar.getClass();
                    cVar = (in.swiggy.android.swiggylytics.config.c) rVar.b(value, in.swiggy.android.swiggylytics.config.c.Companion.serializer());
                    break;
                } catch (Exception unused) {
                    in.swiggy.android.swiggylytics.config.c.Companion.getClass();
                    cVar = new in.swiggy.android.swiggylytics.config.c(EmptyList.f87280a);
                }
                com.facebook.appevents.internal.e.i(cVar);
                return cVar;
            case 109:
                return new in.swiggy.android.discovery.shimmercomms.d(dagger.internal.b.a(w1Var.M2), dagger.internal.b.a(w1Var.Z), dagger.internal.b.a(w1Var.t), dagger.internal.b.a(w1Var.r), dagger.internal.b.a(w1Var.f40460e), dagger.internal.b.a(w1Var.f40459d), dagger.internal.b.a(w1Var.f40463h));
            case 110:
                in.swiggy.android.lottieloader.k kVarA = in.swiggy.android.launchApi.aggregated.b.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                in.swiggy.android.discovery.utils.cache.e.l(kVarA, (IFeatureFlags) w1Var.f40463h.get());
                return kVarA;
            case 111:
                return new in.swiggy.android.discovery.utils.cache.n((IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.Z), dagger.internal.b.a(w1Var.Q2), dagger.internal.b.a(w1Var.V2), dagger.internal.b.a(w1Var.f40467l));
            case 112:
                return new in.swiggy.android.apputils.bottombar.d(dagger.internal.b.a(w1Var.Z), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(w1Var.O2), dagger.internal.b.a(w1Var.f40463h), (in.swiggy.android.apputils.bottombar.a) w1Var.P2.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 113:
                return new in.swiggy.android.apputils.bottombar.c();
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                return new in.swiggy.android.apputils.bottombar.b(dagger.internal.b.a(w1Var.Z));
            case 115:
                return new in.swiggy.android.discovery.dynamicbottombar.b(w1Var.o());
            case 116:
                DinersLinkResolver dinersLinkResolver = new DinersLinkResolver((in.swiggy.android.differentialapps.b) w1Var.s.get());
                dinersLinkResolver.featureFlags = (IFeatureFlags) w1Var.f40463h.get();
                dinersLinkResolver.appBuildDetails = dagger.internal.b.a(w1Var.f40467l);
                return dinersLinkResolver;
            case 117:
                in.swiggy.android.deeplinks.a aVar3 = new in.swiggy.android.deeplinks.a(dagger.internal.b.a(w1Var.Z), dagger.internal.b.a(w1Var.S2), dagger.internal.b.a(w1Var.T2), dagger.internal.b.a(w1Var.s), dagger.internal.b.a(w1Var.f40467l));
                aVar3.f41434f = (IFeatureFlags) w1Var.f40463h.get();
                return aVar3;
            case 118:
                in.swiggy.android.instamart.deeplink.a aVarA = in.swiggy.android.feature.suggester.fragment.a.a((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.bottombar.c) w1Var.O2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                in.swiggy.android.discovery.utils.cache.e.k(aVarA, dagger.internal.b.a(w1Var.f40463h));
                return aVarA;
            case 119:
                return new in.swiggy.android.feature.dineoutShell.a();
            case 120:
                return new in.swiggy.android.menupage.prefetch.c(new in.swiggy.android.dochatbot.databinding.b((IMenuListingAPI) w1Var.a3.get()), (in.swiggy.android.menucommons.prefetch.a) w1Var.c3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 121:
                return in.swiggy.android.launchApi.aggregated.b.h((Retrofit) w1Var.Z2.get());
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                Retrofit.Builder builderE0 = w1Var.E0();
                in.swiggy.android.tejas.api.a aVar4 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar4.getClass();
                ((in.swiggy.android.dependencyconfig.b) aVar4).a();
                builderE0.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT);
                Retrofit retrofitBuild = builderE0.build();
                retrofitBuild.getClass();
                return retrofitBuild;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                OkHttpClient.Builder builderL0 = w1Var.L0();
                ImmutableMap immutableMapL0 = w1Var.l0();
                in.swiggy.android.tejas.network.retrofit.utils.d dVar2 = (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get();
                in.swiggy.android.commoninterfaces.d dVar3 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                immutableMapL0.getClass();
                dVar2.getClass();
                dVar3.getClass();
                in.swiggy.android.commons.utils.p.d(builderL0);
                in.swiggy.android.tejas.network.utils.m mVar = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                ?? r39 = builderL0;
                ?? r6 = {in.swiggy.android.tejas.network.utils.i.l(), immutableMapL0.get(in.swiggy.android.network.interceptors.y.class), immutableMapL0.get(in.swiggy.android.network.interceptors.p.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.g.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.k.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.i.class), immutableMapL0.get(in.swiggy.android.network.interceptors.c.class), immutableMapL0.get(in.swiggy.android.network.interceptors.b0.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.s.class), immutableMapL0.get(in.swiggy.android.network.interceptors.s.class), immutableMapL0.get(in.swiggy.android.feature.cache.d.class), immutableMapL0.get(in.swiggy.android.network.interceptors.f.class), immutableMapL0.get(in.swiggy.android.network.interceptors.z.class), immutableMapL0.get(in.swiggy.android.network.interceptors.o.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.c.class), immutableMapL0.get(in.swiggy.android.network.interceptors.r.class), immutableMapL0.get(in.swiggy.android.network.interceptors.l.class), immutableMapL0.get(in.swiggy.android.network.interceptors.n.class), immutableMapL0.get(in.swiggy.android.network.interceptors.u.class), immutableMapL0.get(in.swiggy.android.feature.network.a.class), immutableMapL0.get(in.swiggy.android.tejas.network.retrofit.interceptors.l.class)};
                int i3 = 0;
                while (i3 < 21) {
                    ?? r0 = r6[i3];
                    in.swiggy.android.tejas.network.utils.m mVar2 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                    if (r0 != 0) {
                        r3 = r39;
                        try {
                            r3.addInterceptor(r0);
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l(in.swiggy.android.tejas.network.utils.m.TAG, e2);
                        }
                    } else {
                        r3 = r39;
                    }
                    i3++;
                    r39 = r3;
                }
                ?? r5 = r39;
                r5.networkInterceptors().add(in.swiggy.android.tejas.network.utils.i.s(false));
                Interceptor interceptor = (Interceptor) immutableMapL0.get(in.swiggy.android.network.interceptors.e.class);
                if (interceptor != null) {
                    r5.networkInterceptors().add(interceptor);
                }
                in.swiggy.android.tejas.network.utils.m.INSTANCE.getClass();
                in.swiggy.android.tejas.network.utils.m.a(r5);
                OkHttpClient okHttpClientBuild = r5.build();
                com.facebook.appevents.internal.e.i(okHttpClientBuild);
                return okHttpClientBuild;
            case 124:
                Dns dns = (Dns) w1Var.z.get();
                OkHttpClient.Builder builderL1 = w1Var.L0();
                ImmutableMap immutableMapL1 = w1Var.l0();
                in.swiggy.android.tejas.network.retrofit.utils.d dVar4 = (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var.y.get();
                in.swiggy.android.commoninterfaces.d dVar5 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                dns.getClass();
                immutableMapL1.getClass();
                dVar4.getClass();
                dVar5.getClass();
                in.swiggy.android.commons.utils.p.d(builderL1);
                in.swiggy.android.tejas.network.utils.m mVar3 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                ?? r23 = builderL1;
                ?? r14 = {in.swiggy.android.tejas.network.utils.i.l(), immutableMapL1.get(in.swiggy.android.network.interceptors.y.class), immutableMapL1.get(in.swiggy.android.network.interceptors.p.class), immutableMapL1.get(in.swiggy.android.tejas.network.retrofit.interceptors.g.class), immutableMapL1.get(in.swiggy.android.tejas.network.retrofit.interceptors.k.class), immutableMapL1.get(in.swiggy.android.tejas.network.retrofit.interceptors.i.class), immutableMapL1.get(in.swiggy.android.network.interceptors.c.class), immutableMapL1.get(in.swiggy.android.network.interceptors.b0.class), immutableMapL1.get(in.swiggy.android.tejas.network.retrofit.interceptors.s.class), immutableMapL1.get(in.swiggy.android.network.interceptors.s.class), immutableMapL1.get(in.swiggy.android.feature.cache.d.class), immutableMapL1.get(in.swiggy.android.network.interceptors.z.class), immutableMapL1.get(in.swiggy.android.network.interceptors.f.class), immutableMapL1.get(in.swiggy.android.network.interceptors.o.class), immutableMapL1.get(in.swiggy.android.tejas.network.retrofit.interceptors.d.class), immutableMapL1.get(in.swiggy.android.network.interceptors.r.class), immutableMapL1.get(in.swiggy.android.network.interceptors.l.class), immutableMapL1.get(in.swiggy.android.network.interceptors.n.class), immutableMapL1.get(in.swiggy.android.network.interceptors.u.class), immutableMapL1.get(in.swiggy.android.feature.network.a.class), immutableMapL1.get(in.swiggy.android.tejas.network.retrofit.interceptors.l.class)};
                int i4 = 0;
                while (i4 < 21) {
                    ?? r1 = r14[i4];
                    in.swiggy.android.tejas.network.utils.m mVar4 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                    if (r1 != 0) {
                        r2 = r23;
                        try {
                            r2.addInterceptor(r1);
                        } catch (Exception e3) {
                            in.swiggy.android.commons.utils.w.l(in.swiggy.android.tejas.network.utils.m.TAG, e3);
                        }
                    } else {
                        r2 = r23;
                    }
                    i4++;
                    r23 = r2;
                }
                ?? r7 = r23;
                r7.networkInterceptors().add(in.swiggy.android.tejas.network.utils.i.s(false));
                Interceptor interceptor2 = (Interceptor) immutableMapL1.get(in.swiggy.android.network.interceptors.e.class);
                if (interceptor2 != null) {
                    r7.networkInterceptors().add(interceptor2);
                }
                r7.dns(dns);
                in.swiggy.android.tejas.network.utils.m.INSTANCE.getClass();
                in.swiggy.android.tejas.network.utils.m.a(r7);
                OkHttpClient okHttpClientBuild2 = r7.build();
                com.facebook.appevents.internal.e.i(okHttpClientBuild2);
                return okHttpClientBuild2;
            case 125:
                return new in.swiggy.android.menucommons.prefetch.a((in.swiggy.android.menucommons.prefetch.e) w1Var.b3.get());
            case 126:
                return new in.swiggy.android.menucommons.prefetch.e();
            case 127:
                return new in.swiggy.android.compose.screen.host.prefetch.b((in.swiggy.android.compose.screen.host.prefetch.c) w1Var.f3.get(), (in.swiggy.android.menucommons.prefetch.a) w1Var.c3.get(), (IMroCartService) w1Var.p0.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 128:
                return new in.swiggy.android.compose.screen.host.prefetch.c((IMenuListingAPI) w1Var.e3.get());
            case 129:
                return in.swiggy.android.analytics_sdk.b.o((Retrofit) w1Var.Z2.get());
            case 130:
                return new in.swiggy.android.smart_filters.f();
            case 131:
                dagger.a aVarA2 = dagger.internal.b.a(w1Var.Z);
                IFeatureFlags iFeatureFlags3 = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.commons.utils.a aVar5 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.k3.get();
                aVarA2.getClass();
                iFeatureFlags3.getClass();
                aVar5.getClass();
                sharedPreferences2.getClass();
                return new in.swiggy.android.apputils.d0(aVarA2, iFeatureFlags3, aVar5, sharedPreferences2);
            case 132:
                SwiggyApplication swiggyApplication2 = w1Var.f40457a;
                swiggyApplication2.getClass();
                SharedPreferences sharedPreferencesU = com.facebook.appevents.cloudbridge.c.u(swiggyApplication2);
                com.facebook.appevents.internal.e.i(sharedPreferencesU);
                return sharedPreferencesU;
            case 133:
                return new in.swiggy.android.deeplinks.utils.a((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 134:
                return new in.swiggy.android.repositories.saveablecontexts.g((in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 135:
                return new in.swiggy.android.swiggylocation.reverseGeocode.a(w1Var.C0(), new in.swiggy.android.tejas.feature.swiggygoogle.googlePlacesSdk.a((Context) w1Var.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
            case 136:
                OkHttpClient okHttpClient = (OkHttpClient) w1Var.V.get();
                in.swiggy.android.tejas.network.retrofit.di.g.INSTANCE.getClass();
                okHttpClient.getClass();
                Retrofit.Builder builderM = in.swiggy.android.tejas.network.utils.i.m();
                builderM.converterFactories().clear();
                in.swiggy.android.tejas.network.retrofit.factory.b.Companion.getClass();
                builderM.addConverterFactory(new in.swiggy.android.tejas.network.retrofit.factory.b(0));
                builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.f());
                Retrofit.Builder builderClient = builderM.client(okHttpClient);
                builderClient.getClass();
                in.swiggy.android.tejas.api.a aVar6 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar6.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar6).b, builderClient, "https://maps.swiggy.com/");
            case 137:
                OkHttpClient okHttpClient2 = (OkHttpClient) w1Var.V.get();
                in.swiggy.android.tejas.network.retrofit.di.g.INSTANCE.getClass();
                okHttpClient2.getClass();
                Retrofit.Builder builderM2 = in.swiggy.android.tejas.network.utils.i.m();
                builderM2.converterFactories().clear();
                in.swiggy.android.tejas.network.kotlinxSerialization.a.Companion.getClass();
                builderM2.addConverterFactory(new in.swiggy.android.tejas.network.kotlinxSerialization.a(0));
                Retrofit.Builder builderClient2 = builderM2.client(okHttpClient2);
                builderClient2.getClass();
                in.swiggy.android.tejas.api.a aVar7 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar7.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar7).b, builderClient2, "https://maps.swiggy.com/");
            case 138:
                return in.swiggy.android.food.pageviewmodels.a0.a();
            case 139:
                in.swiggy.android.apputils.c0 c0Var = new in.swiggy.android.apputils.c0(dagger.internal.b.a(w1Var.Z));
                c0Var.f30299c = dagger.internal.b.a(w1Var.f40463h);
                c0Var.f30300d = dagger.internal.b.a(w1Var.f40467l);
                return c0Var;
            case 140:
                DashWebLinkProcessor dashWebLinkProcessor = new DashWebLinkProcessor(w1Var.f40457a, w1Var.l(), (SharedPreferences) w1Var.f40459d.get());
                dashWebLinkProcessor.dashWebLinkProcessorUtils = (in.swiggy.android.apputils.bottombar.c) w1Var.O2.get();
                dashWebLinkProcessor.appBuildDetails = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                dashWebLinkProcessor.dashLynxData = new in.swiggy.android.swiggylynx.lynxdata.b((in.swiggy.android.tejas.api.a) w1Var.F.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                dashWebLinkProcessor.featureFlags = dagger.internal.b.a(w1Var.f40463h);
                return dashWebLinkProcessor;
            case 141:
                in.swiggy.android.apputils.swiggymoneywallet.d dVar6 = new in.swiggy.android.apputils.swiggymoneywallet.d();
                dVar6.f30404a = (SharedPreferences) w1Var.f40459d.get();
                return dVar6;
            case 142:
                return new in.swiggy.grouporder.m(dagger.internal.b.a(w1Var.f40463h), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (IMroCartService) w1Var.p0.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), dagger.internal.b.a(w1Var.v3));
            case 143:
                return new in.swiggy.grouporder.data.repository.a(in.swiggy.android.widget.grid.rxcards.view.di.a.r((Retrofit) w1Var.W.get()));
            case 144:
                return new CollectionLinkResolver();
            case 145:
                IInstamartApi iInstamartApi = (IInstamartApi) w1Var.z3.get();
                in.swiggy.android.imCart.data.persistance.b bVar2 = (in.swiggy.android.imCart.data.persistance.b) w1Var.A3.get();
                in.swiggy.android.imCart.shipment.a aVar8 = (in.swiggy.android.imCart.shipment.a) w1Var.B3.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.analytics.newrelic.b bVar3 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                in.swiggy.android.imCart.shipment.a aVar9 = (in.swiggy.android.imCart.shipment.a) w1Var.B3.get();
                aVar9.getClass();
                in.swiggy.android.instamart.repository.k kVar2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                kVar.getClass();
                bVar3.getClass();
                kVar2.getClass();
                in.swiggy.android.imCart.validator.c cVar2 = new in.swiggy.android.imCart.validator.c(kVar, bVar3, aVar9, kVar2);
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.analytics.newrelic.b bVar4 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                in.swiggy.android.imCart.logger.a aVar10 = (in.swiggy.android.imCart.logger.a) w1Var.C3.get();
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.I.get();
                IFeatureFlags iFeatureFlags4 = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.repositories.interfaces.a aVar11 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.imCart.utils.c cVar3 = (in.swiggy.android.imCart.utils.c) w1Var.D3.get();
                in.swiggy.android.instamart.repository.i iVar = (in.swiggy.android.instamart.repository.i) w1Var.y2.get();
                in.swiggy.android.commons.utils.a aVar12 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.instamart.repository.k kVar4 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                iInstamartApi.getClass();
                bVar2.getClass();
                aVar8.getClass();
                kVar3.getClass();
                bVar4.getClass();
                aVar10.getClass();
                sharedPreferences3.getClass();
                iFeatureFlags4.getClass();
                aVar11.getClass();
                cVar3.getClass();
                iVar.getClass();
                aVar12.getClass();
                kVar4.getClass();
                String strValueOf = String.valueOf(((in.swiggy.android.dependencyconfig.d) aVar12).b());
                strValueOf.getClass();
                in.swiggy.android.imCart.data.persistance.a aVar13 = new in.swiggy.android.imCart.data.persistance.a(bVar2);
                return new in.swiggy.android.imCart.b0(new in.swiggy.android.imCart.data.a(new in.swiggy.android.imCart.data.network.a(iInstamartApi, strValueOf, aVar8, bVar4, sharedPreferences3, iFeatureFlags4, aVar11, cVar3, kVar4, iVar), aVar13, new in.swiggy.android.imCart.usecase.b(iFeatureFlags4, iVar, aVar13, bVar4)), cVar2, new androidx.compose.ui.text.font.n(kotlinx.coroutines.a0.f87708a, 6), kVar3, aVar10, cVar3, iVar, kVar4, iFeatureFlags4, sharedPreferences3);
            case 146:
                OkHttpClient okHttpClient3 = (OkHttpClient) w1Var.y3.get();
                in.swiggy.android.tejas.api.a aVar14 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                IFeatureFlags iFeatureFlags5 = (IFeatureFlags) w1Var.f40463h.get();
                okHttpClient3.getClass();
                aVar14.getClass();
                iFeatureFlags5.getClass();
                in.swiggy.android.dependencyconfig.b bVar5 = (in.swiggy.android.dependencyconfig.b) aVar14;
                if (com.facebook.appevents.j.O(iFeatureFlags5.getValue("im_cart_api_base_url_disc"), false)) {
                    bVar5.a();
                } else {
                    bVar5.b.getClass();
                    str = "https://dash.swiggy.com";
                }
                Retrofit.Builder builderG = in.swiggy.android.tejas.network.utils.i.g();
                builderG.client(okHttpClient3);
                builderG.baseUrl(str);
                Object objCreate = builderG.build().create(IInstamartApi.class);
                objCreate.getClass();
                return (IInstamartApi) objCreate;
            case 147:
                Dns dns2 = (Dns) w1Var.z.get();
                OkHttpClient.Builder builderL2 = w1Var.L0();
                in.swiggy.android.commoninterfaces.d dVar7 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                ImmutableMap immutableMapL2 = w1Var.l0();
                dns2.getClass();
                dVar7.getClass();
                immutableMapL2.getClass();
                in.swiggy.android.commons.utils.p.d(builderL2);
                in.swiggy.android.tejas.network.utils.m mVar5 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                ?? r19 = builderL2;
                ?? r15 = {in.swiggy.android.tejas.network.utils.i.l(), immutableMapL2.get(in.swiggy.android.network.interceptors.k.class), immutableMapL2.get(in.swiggy.android.tejas.network.retrofit.interceptors.f.class), immutableMapL2.get(in.swiggy.android.tejas.network.retrofit.interceptors.l.class), immutableMapL2.get(in.swiggy.android.network.interceptors.y.class), immutableMapL2.get(in.swiggy.android.tejas.network.retrofit.interceptors.g.class), immutableMapL2.get(in.swiggy.android.tejas.network.retrofit.interceptors.i.class), immutableMapL2.get(in.swiggy.android.network.interceptors.c.class), immutableMapL2.get(in.swiggy.android.tejas.network.retrofit.interceptors.s.class), immutableMapL2.get(in.swiggy.android.network.interceptors.w.class), immutableMapL2.get(in.swiggy.android.tejas.network.retrofit.interceptors.k.class), immutableMapL2.get(in.swiggy.android.feature.cache.d.class), immutableMapL2.get(in.swiggy.android.network.interceptors.o.class), immutableMapL2.get(in.swiggy.android.tejas.network.retrofit.interceptors.c.class), immutableMapL2.get(in.swiggy.android.network.interceptors.r.class), immutableMapL2.get(in.swiggy.android.network.interceptors.j.class), immutableMapL2.get(in.swiggy.android.network.interceptors.l.class), immutableMapL2.get(in.swiggy.android.network.interceptors.u.class), immutableMapL2.get(in.swiggy.android.commons.breadcrumb.network.a.class), immutableMapL2.get(in.swiggy.android.feature.network.a.class)};
                int i5 = 0;
                while (i5 < 20) {
                    ?? r8 = r15[i5];
                    in.swiggy.android.tejas.network.utils.m mVar6 = in.swiggy.android.tejas.network.utils.m.INSTANCE;
                    if (r8 != 0) {
                        r4 = r19;
                        try {
                            r4.addInterceptor(r8);
                        } catch (Exception e4) {
                            in.swiggy.android.commons.utils.w.l(in.swiggy.android.tejas.network.utils.m.TAG, e4);
                        }
                    } else {
                        r4 = r19;
                    }
                    i5++;
                    r19 = r4;
                }
                ?? r9 = r19;
                r9.networkInterceptors().add(in.swiggy.android.tejas.network.utils.i.s(false));
                r9.dns(dns2);
                in.swiggy.android.tejas.network.utils.m.INSTANCE.getClass();
                in.swiggy.android.tejas.network.utils.m.a(r9);
                OkHttpClient okHttpClientBuild3 = r9.build();
                com.facebook.appevents.internal.e.i(okHttpClientBuild3);
                return okHttpClientBuild3;
            case 148:
                SwiggyApplication swiggyApplication3 = w1Var.f40457a;
                swiggyApplication3.getClass();
                return new in.swiggy.android.imCart.data.persistance.b(swiggyApplication3, false);
            case 149:
                SharedPreferences sharedPreferences4 = (SharedPreferences) w1Var.f40459d.get();
                sharedPreferences4.getClass();
                return new in.swiggy.android.imCart.shipment.a(sharedPreferences4);
            case 150:
                in.swiggy.android.analytics.impl.a aVar15 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                in.swiggy.android.repositories.interfaces.a aVar16 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar15.getClass();
                aVar16.getClass();
                return new in.swiggy.android.imCart.logger.a(aVar15, aVar16);
            case 151:
                return new in.swiggy.android.imCart.utils.c((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get());
            case 152:
                int i6 = 1;
                return new in.swiggy.android.nudgeFramework.d(new in.swiggy.android.nudgeFramework.usecase.a(in.swiggy.android.launchApi.aggregated.b.x((Retrofit) w1Var.G3.get()), new in.swiggy.android.mxn.feature.floatingwidget.view.a(i6)), new in.swiggy.android.nudgeFramework.usecase.a(in.swiggy.android.launchApi.aggregated.b.x((Retrofit) w1Var.G3.get()), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(i6)), new in.swiggy.android.mxn.feature.floatingwidget.view.a(i6), (IFeatureFlags) w1Var.f40463h.get(), (SharedPreferences) w1Var.f40459d.get());
            case 153:
                Retrofit.Builder builderF0 = w1Var.F0();
                in.swiggy.android.tejas.api.a aVar17 = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar17.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar17).b, builderF0, "https://profile.swiggy.com");
            case 154:
                w1Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(84);
                n0VarA.b(MultiVariantItemImageHalfCard.class, w1Var.I3);
                n0VarA.b(ChatBubbleService.class, w1Var.J3);
                n0VarA.b(ForgotPasswordOTPActivityV2.class, w1Var.K3);
                n0VarA.b(LoginActivity.class, w1Var.L3);
                n0VarA.b(AddressActivityV5.class, w1Var.M3);
                n0VarA.b(SearchLocationActivityV3.class, w1Var.N3);
                n0VarA.b(RequestAddressActivity.class, w1Var.O3);
                n0VarA.b(AddressFormActivityV2.class, w1Var.P3);
                n0VarA.b(OrderDetailsActivity.class, w1Var.Q3);
                n0VarA.b(SignUpActivityV2.class, w1Var.R3);
                n0VarA.b(SettingsActivity.class, w1Var.S3);
                n0VarA.b(LoginLimitErrorActivity.class, w1Var.T3);
                n0VarA.b(WebviewActivity.class, w1Var.U3);
                n0VarA.b(MultiChatActivity.class, w1Var.V3);
                n0VarA.b(DeepLinkActivity.class, w1Var.W3);
                n0VarA.b(ForceUpdateActivity.class, w1Var.X3);
                n0VarA.b(FullScreenVideoActivityV2.class, w1Var.Y3);
                n0VarA.b(AccountContainerActivity.class, w1Var.Z3);
                n0VarA.b(DynamicWidgetFragment.class, w1Var.a4);
                n0VarA.b(IndividualItemsBottomSheet.class, w1Var.b4);
                n0VarA.b(SystemCheckActivity.class, w1Var.c4);
                n0VarA.b(SettingsUpdateActivity.class, w1Var.d4);
                n0VarA.b(AddressActivityV2.class, w1Var.e4);
                n0VarA.b(EditReceiverDetailsFragment.class, w1Var.f4);
                n0VarA.b(PrintActivity.class, w1Var.g4);
                n0VarA.b(PrintDocumentActivity.class, w1Var.h4);
                n0VarA.b(RatingSampleHalfCardFragment.class, w1Var.i4);
                n0VarA.b(LoginActivityV2.class, w1Var.j4);
                n0VarA.b(SearchOnReorderActivity.class, w1Var.k4);
                n0VarA.b(FiltersActivityV3.class, w1Var.l4);
                n0VarA.b(ReelsActivity.class, w1Var.m4);
                n0VarA.b(HomeActivity.class, w1Var.n4);
                n0VarA.b(ViewCartLynxActivity.class, w1Var.o4);
                n0VarA.b(TrackOrderActivity.class, w1Var.p4);
                n0VarA.b(CombinedInventoryActivity.class, w1Var.q4);
                n0VarA.b(DineoutScenesActivity.class, w1Var.r4);
                n0VarA.b(InstamartRatingActivity.class, w1Var.s4);
                n0VarA.b(RatingActivity.class, w1Var.t4);
                n0VarA.b(DashActivity.class, w1Var.u4);
                n0VarA.b(FullScreenVideoActivity.class, w1Var.v4);
                n0VarA.b(FullScreenPortraitVideoActivity.class, w1Var.w4);
                n0VarA.b(IMLauncherActivity.class, w1Var.x4);
                n0VarA.b(LandingCollectionListingActivity.class, w1Var.y4);
                n0VarA.b(CollectionActivity.class, w1Var.z4);
                n0VarA.b(IrctcActivity.class, w1Var.A4);
                n0VarA.b(LynxActivity.class, w1Var.B4);
                n0VarA.b(LynxActivityTransparent.class, w1Var.C4);
                n0VarA.b(SearchActivity.class, w1Var.D4);
                n0VarA.b(SeoDeeplinkCoordinatorActivity.class, w1Var.E4);
                n0VarA.b(InstamartProductDescriptionActivity.class, w1Var.F4);
                n0VarA.b(MenuV2Activity.class, w1Var.G4);
                n0VarA.b(SuggesterActivity.class, w1Var.H4);
                n0VarA.b(FileStorageListingActivity.class, w1Var.I4);
                n0VarA.b(ScratchCardsActivity.class, w1Var.J4);
                n0VarA.b(UserPhoneNumberConsentActivity.class, w1Var.K4);
                n0VarA.b(ThemeDropPopupDialog.class, w1Var.L4);
                n0VarA.b(FtuePopupDialog.class, w1Var.M4);
                n0VarA.b(ReferralActivity.class, w1Var.N4);
                n0VarA.b(ReferralXMLActivity.class, w1Var.O4);
                n0VarA.b(ReferralSearchActivity.class, w1Var.P4);
                n0VarA.b(LatLngCorrectionActivity.class, w1Var.Q4);
                n0VarA.b(BookingCardListActivity.class, w1Var.R4);
                n0VarA.b(ShoppingListActivity.class, w1Var.S4);
                n0VarA.b(QuickOverlayActivity.class, w1Var.T4);
                n0VarA.b(IMPdpActivity.class, w1Var.U4);
                n0VarA.b(DataShareActivity.class, w1Var.V4);
                n0VarA.b(MiniOverlayWrapperActivity.class, w1Var.W4);
                n0VarA.b(ShoppingListSearchActivity.class, w1Var.X4);
                n0VarA.b(ShoppingListV2Activity.class, w1Var.Y4);
                n0VarA.b(ImReelsActivity.class, w1Var.Z4);
                n0VarA.b(ImBlockingLoaderActivity.class, w1Var.a5);
                n0VarA.b(ComposeHostActivity.class, w1Var.b5);
                n0VarA.b(InstamartPrintComposeHostActivity.class, w1Var.c5);
                n0VarA.b(DineoutMenuActivity.class, w1Var.d5);
                n0VarA.b(DineoutGalleryActivity.class, w1Var.e5);
                n0VarA.b(ChatBotScreenActivity.class, w1Var.f5);
                n0VarA.b(PayBillDineoutActivity.class, w1Var.g5);
                n0VarA.b(DineoutRestaurantDetailActivity.class, w1Var.h5);
                n0VarA.b(EventsDetailActivity.class, w1Var.i5);
                n0VarA.b(ContactPickerActivity.class, w1Var.j5);
                n0VarA.b(DoDigitalMenuActivity.class, w1Var.k5);
                n0VarA.b(AppUpdateBroadcastReceiver.class, w1Var.l5);
                n0VarA.b(ChatNotificationReplyReceiver.class, w1Var.m5);
                n0VarA.b(MenuSharedReceiver.class, w1Var.n5);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 155:
                return new q2(w1Var, 23);
            case 156:
                return new j(w1Var, 7);
            case 157:
                return new j(w1Var, 27);
            case 158:
                return new q2(w1Var, 14);
            case 159:
                return new j(w1Var, 2);
            case 160:
                return new a5(w1Var, 8);
            case 161:
                return new a5(w1Var, 5);
            case 162:
                return new j(w1Var, 3);
            case 163:
                return new q2(w1Var, 24);
            case 164:
                return new a5(w1Var, 16);
            case 165:
                return new a5(w1Var, 11);
            case 166:
                return new q2(w1Var, 16);
            case 167:
                return new a5(w1Var, 23);
            case 168:
                return new q2(w1Var, 22);
            case 169:
                return new j(w1Var, 15);
            case 170:
                return new j(w1Var, 26);
            case 171:
                return new q2(w1Var, 1);
            case 172:
                return new j(w1Var, 0);
            case 173:
                return new j(w1Var, 21);
            case 174:
                return new q2(w1Var, 7);
            case 175:
                return new a5(w1Var, 18);
            case 176:
                return new a5(w1Var, 12);
            case 177:
                return new j(w1Var, 1);
            case 178:
                return new j(w1Var, 22);
            case 179:
                return new q2(w1Var, 26);
            case 180:
                return new q2(w1Var, 27);
            case 181:
                return new a5(w1Var, 0);
            case 182:
                return new q2(w1Var, 15);
            case 183:
                return new a5(w1Var, 9);
            case 184:
                return new j(w1Var, 25);
            case 185:
                return new a5(w1Var, 1);
            case 186:
                return new q2(w1Var, 2);
            case 187:
                return new a5(w1Var, 22);
            case 188:
                return new a5(w1Var, 20);
            case 189:
                return new j(w1Var, 10);
            case 190:
                return new j(w1Var, 19);
            case 191:
                return new q2(w1Var, 10);
            case 192:
                return new q2(w1Var, 29);
            case 193:
                return new j(w1Var, 13);
            case 194:
                return new q2(w1Var, 0);
            case 195:
                return new j(w1Var, 29);
            case 196:
                return new q2(w1Var, 3);
            case 197:
                return new q2(w1Var, 12);
            case 198:
                return new j(w1Var, 9);
            case 199:
                return new q2(w1Var, 11);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object c() {
        androidx.appcompat.app.v vVar;
        in.swiggy.android.apputils.appUpdate.e eVar;
        int i2 = this.b;
        int i3 = 18;
        int i4 = 8;
        int i5 = 19;
        int i6 = 10;
        int i7 = 24;
        int i8 = 25;
        int i9 = 6;
        int i10 = 20;
        int i11 = 28;
        int i12 = 1;
        int i13 = 3;
        int i14 = 4;
        int i15 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i16 = 2;
        switch (i2) {
            case 200:
                return new q2(this.f40412a, 17);
            case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                return new q2(this.f40412a, i3);
            case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
                return new a5(this.f40412a, 7);
            case MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE /* 203 */:
                return new a5(this.f40412a, i6);
            case MlKitException.CODE_SCANNER_TASK_IN_PROGRESS /* 204 */:
                return new q2(this.f40412a, 9);
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                return new q2(this.f40412a, i10);
            case MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR /* 206 */:
                return new a5(this.f40412a, 17);
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                return new j(this.f40412a, i7);
            case 208:
                return new a5(this.f40412a, i9);
            case 209:
                return new a5(this.f40412a, 21);
            case 210:
                return new a5(this.f40412a, i5);
            case 211:
                return new j(this.f40412a, i11);
            case 212:
                return new a5(this.f40412a, i16);
            case 213:
                return new a5(this.f40412a, i14);
            case 214:
                return new a5(this.f40412a, i13);
            case 215:
                return new q2(this.f40412a, 13);
            case 216:
                return new j(this.f40412a, 5);
            case 217:
                return new a5(this.f40412a, 13);
            case 218:
                return new q2(this.f40412a, i11);
            case 219:
                return new q2(this.f40412a, i14);
            case 220:
                return new j(this.f40412a, 14);
            case 221:
                return new q2(this.f40412a, 21);
            case 222:
                return new a5(this.f40412a, 14);
            case 223:
                return new a5(this.f40412a, 15);
            case 224:
                return new q2(this.f40412a, i9);
            case 225:
                return new q2(this.f40412a, 5);
            case 226:
                return new j(this.f40412a, 11);
            case 227:
                return new q2(this.f40412a, i4);
            case 228:
                return new j(this.f40412a, 17);
            case 229:
                return new j(this.f40412a, 16);
            case 230:
                return new j(this.f40412a, i9);
            case 231:
                return new q2(this.f40412a, i8);
            case 232:
                return new j(this.f40412a, i3);
            case 233:
                return new j(this.f40412a, 23);
            case 234:
                return new j(this.f40412a, 12);
            case 235:
                return new j(this.f40412a, i10);
            case 236:
                return new j(this.f40412a, i14);
            case 237:
                return new j(this.f40412a, i4);
            case 238:
                return new q2(this.f40412a, i5);
            case 239:
                return new in.swiggy.android.feature.explicitSignals.viewmodels.b((in.swiggy.android.mvvm.services.k) this.f40412a.r.get());
            case 240:
                return new in.swiggy.android.imOverlay.multivariant.a();
            case 241:
                return new in.swiggy.android.feature.themedrop.c((in.swiggy.android.commons.utils.contextservice.c) this.f40412a.t.get());
            case 242:
                w1 w1Var = this.f40412a;
                in.swiggy.android.mvvm.viewmodels.f0 f0VarE = in.swiggy.android.food.pageviewmodels.a0.e(w1Var.f());
                dagger.android.support.a.G(f0VarE, (in.swiggy.android.utils.w) w1Var.Y1.get());
                dagger.android.support.a.f(f0VarE, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                dagger.android.support.a.a0(f0VarE, dagger.internal.b.a(w1Var.P));
                dagger.android.support.a.Y(f0VarE, (in.swiggy.android.tejas.feature.address.v2.usecase.g) w1Var.x5.get());
                dagger.android.support.a.b(f0VarE, (in.swiggy.android.tejas.feature.address.v2.usecase.a) w1Var.y5.get());
                return f0VarE;
            case 243:
                SwiggyApplication swiggyApplication = this.f40412a.f40457a;
                swiggyApplication.getClass();
                return new in.swiggy.android.commonsui.view.fonts.d(swiggyApplication);
            case 244:
                return new in.swiggy.android.tejas.feature.address.v2.usecase.g(this.f40412a.d());
            case 245:
                w1 w1Var2 = this.f40412a;
                return in.swiggy.android.tejas.t.a(in.swiggy.android.tejas.network.retrofit.di.j.a((OkHttpClient) w1Var2.X2.get(), (OkHttpClient) w1Var2.v5.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get()), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 246:
                return n9.a((Dns) this.f40412a.z.get(), this.f40412a.L0(), (in.swiggy.android.commoninterfaces.d) this.f40412a.f40461f.get(), this.f40412a.l0());
            case 247:
                return new in.swiggy.android.tejas.feature.address.v2.usecase.a(this.f40412a.d());
            case 248:
                return new in.swiggy.android.analytics.i((in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 249:
                return new in.swiggy.android.analytics.h((in.swiggy.android.analytics.interfaces.a) this.f40412a.N.get());
            case AnalyticsEvent.EVENT_TYPE_LIMIT /* 250 */:
                return new in.swiggy.android.swiggylytics.a(dagger.internal.b.a(this.f40412a.L2), (IFeatureFlags) this.f40412a.f40463h.get());
            case 251:
                return new in.swiggy.android.commonapp.helper.a();
            case 252:
                w1 w1Var3 = this.f40412a;
                w1Var3.getClass();
                in.swiggy.android.mvvm.e eVar2 = new in.swiggy.android.mvvm.e();
                eVar2.f57536a = w1Var3;
                return eVar2;
            case 253:
                return new in.swiggy.android.apputils.f();
            case 254:
                return new in.swiggy.android.repositories.saveablecontexts.d((Application) this.f40412a.f40460e.f27364a);
            case 255:
                return new in.swiggy.android.mvvm.services.cred.b();
            case 256:
                w1 w1Var4 = this.f40412a;
                Context context = w1Var4.f40457a;
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) this.f40412a.f40461f.get();
                context.getClass();
                aVar.getClass();
                dVar.getClass();
                synchronized (com.google.android.play.core.appupdate.b.class) {
                    try {
                        if (com.google.android.play.core.appupdate.b.f22619a == null) {
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            com.google.android.play.core.appupdate.b.f22619a = new androidx.appcompat.app.v(new androidx.compose.ui.text.font.a(context, objArr == true ? 1 : 0));
                        }
                        vVar = com.google.android.play.core.appupdate.b.f22619a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                com.google.android.play.core.appupdate.e eVar3 = (com.google.android.play.core.appupdate.e) ((com.google.android.play.core.appupdate.internal.c) vVar.b).zza();
                eVar3.getClass();
                com.moengage.core.internal.repository.e eVar4 = in.swiggy.android.apputils.appUpdate.e.f30281e;
                in.swiggy.android.apputils.appUpdate.e eVar5 = in.swiggy.android.apputils.appUpdate.e.f30283g;
                if (eVar5 != null) {
                    return eVar5;
                }
                synchronized (eVar4) {
                    eVar = in.swiggy.android.apputils.appUpdate.e.f30283g;
                    if (eVar == null) {
                        eVar = new in.swiggy.android.apputils.appUpdate.e(eVar3, aVar);
                        in.swiggy.android.apputils.appUpdate.e.f30283g = eVar;
                    }
                    break;
                }
                return eVar;
            case 257:
                w1 w1Var5 = this.f40412a;
                w1Var5.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(33);
                n0VarA.b(FetchUserProfileWorker.class, w1Var5.N5);
                n0VarA.b(FetchUserAddressesWorker.class, w1Var5.O5);
                n0VarA.b(RegistrationWorker.class, w1Var5.Q5);
                n0VarA.b(KabootarDismissNotification.class, w1Var5.g6);
                n0VarA.b(SendFeedBackWorker.class, w1Var5.h6);
                n0VarA.b(SyncSettingsWorker.class, w1Var5.o6);
                n0VarA.b(UserLogoutWorker.class, w1Var5.p6);
                n0VarA.b(WebResourceDownloadWorker.class, w1Var5.t6);
                n0VarA.b(WebAssetBackupWorker.class, w1Var5.u6);
                n0VarA.b(RefundFeedbackWorker.class, w1Var5.v6);
                n0VarA.b(FingerprintEventWorker.class, w1Var5.y6);
                n0VarA.b(ClearCachePeriodicWorker.class, w1Var5.z6);
                n0VarA.b(ClearCacheWorker.class, w1Var5.A6);
                n0VarA.b(ChatNotificationReplyWorker.class, w1Var5.D6);
                n0VarA.b(AssetPreCacheWorker.class, w1Var5.E6);
                n0VarA.b(NetworkAssetPreCacheWorker.class, w1Var5.F6);
                n0VarA.b(NetworkPreHeatWorker.class, w1Var5.G6);
                n0VarA.b(EdmPostFeedbackWorker.class, w1Var5.H6);
                n0VarA.b(DashFeedbackWorker.class, w1Var5.I6);
                n0VarA.b(OverlaysEventWorker.class, w1Var5.K6);
                n0VarA.b(ImageCachingUtilWorker.class, w1Var5.L6);
                n0VarA.b(TnsApiWorker.class, w1Var5.N6);
                n0VarA.b(SyncAdIdWorker.class, w1Var5.O6);
                n0VarA.b(DeviceInfoLoggerWorker.class, w1Var5.P6);
                n0VarA.b(MediaCodecLoggerWorker.class, w1Var5.Q6);
                n0VarA.b(DeviceDetailsWorker.class, w1Var5.R6);
                n0VarA.b(DeviceDetailsPeriodicWorker.class, w1Var5.S6);
                n0VarA.b(DeviceIdWorker.class, w1Var5.T6);
                n0VarA.b(ImRatingSubmitWorker.class, w1Var5.U6);
                n0VarA.b(AppIconSchedulerWorker.class, w1Var5.W6);
                n0VarA.b(CachePartitionLoggerWorker.class, w1Var5.X6);
                n0VarA.b(CacheCleanUpWorker.class, w1Var5.Y6);
                n0VarA.b(ScreenshotUploadWorker.class, w1Var5.Z6);
                return new h(n0VarA.a(), (WorkManagerUtil.Factory) this.f40412a.a7.get());
            case 258:
                return new s1(this, i6);
            case 259:
                return in.swiggy.android.tejas.x.a(this.f40412a.D0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 260:
                return new in.swiggy.android.feature.ozone.c((in.swiggy.android.feature.ozone.a) this.f40412a.X.get(), new in.swiggy.android.tejas.ozone.usecase.b(this.f40412a.w0()), new in.swiggy.android.tejas.ozone.usecase.a(this.f40412a.w0()), (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get(), (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 261:
                return new s1(this, i10);
            case 262:
                return new t1(this, i16);
            case 263:
                Retrofit.Builder builderF0 = this.f40412a.F0();
                in.swiggy.android.tejas.api.a aVar2 = (in.swiggy.android.tejas.api.a) this.f40412a.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar2.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar2).b, builderF0, "https://spns.swiggy.com/");
            case 264:
                return new s1(this, i7);
            case 265:
                w1 w1Var6 = this.f40412a;
                in.swiggy.android.tejas.network.a aVar3 = new in.swiggy.android.tejas.network.a();
                aVar3.swiggyApiService = dagger.internal.b.a(w1Var6.S5);
                aVar3.checkoutApiService = dagger.internal.b.a(w1Var6.b2);
                aVar3.discoveryApiService = dagger.internal.b.a(w1Var6.T5);
                aVar3.posApiService = dagger.internal.b.a(w1Var6.V5);
                aVar3.profileApiService = dagger.internal.b.a(w1Var6.W5);
                aVar3.googleApiService = dagger.internal.b.a(w1Var6.Y5);
                aVar3.downloaderApiService = dagger.internal.b.a(w1Var6.b6);
                aVar3.dashApiService = dagger.internal.b.a(w1Var6.d6);
                aVar3.networkConnectionSampler = (in.swiggy.android.commons.utils.x) w1Var6.e6.get();
                aVar3.urlSigner = new in.swiggy.android.tejas.feature.google.signers.a();
                return aVar3;
            case 266:
                in.swiggy.android.tejas.dinersone.feature.dineout.a.B((Retrofit) this.f40412a.R5.get());
                throw null;
            case 267:
                return in.swiggy.android.tejas.z.a(this.f40412a.F0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 268:
                return in.swiggy.android.tejas.feature.trackv3.b.u((Retrofit) this.f40412a.k2.get());
            case 269:
                return in.swiggy.android.tejas.dinersone.feature.dineout.a.u((Retrofit) this.f40412a.U5.get());
            case 270:
                Retrofit.Builder builderF1 = this.f40412a.F0();
                in.swiggy.android.tejas.api.a aVar4 = (in.swiggy.android.tejas.api.a) this.f40412a.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar4.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar4).b, builderF1, "https://pos.swiggy.com");
            case 271:
                return in.swiggy.android.tejas.feature.trackv3.b.y((Retrofit) this.f40412a.G3.get());
            case 272:
                Retrofit retrofit = (Retrofit) this.f40412a.X5.get();
                in.swiggy.android.food.pageviewmodels.a0.w(retrofit);
                in.swiggy.android.tejas.feature.trackv3.b.w(retrofit);
                throw null;
            case 273:
                return in.swiggy.android.tejas.c0.a(in.swiggy.android.tejas.network.retrofit.di.m.a(this.f40412a.w()), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 274:
                Retrofit retrofit3 = (Retrofit) this.f40412a.a6.get();
                in.swiggy.android.food.pageviewmodels.a0.s(retrofit3);
                return in.swiggy.android.tejas.dinersone.feature.dineout.a.p(retrofit3);
            case 275:
                return in.swiggy.android.web.tejas.filedownload.d.a(in.swiggy.android.tejas.network.retrofit.di.i.a((OkHttpClient.Builder) this.f40412a.Z5.get()));
            case 276:
                OkHttpClient.Builder builderS0 = this.f40412a.S0();
                in.swiggy.android.tejas.network.retrofit.di.c.INSTANCE.getClass();
                OkHttpClient.Builder timeout = builderS0.readTimeout(120L, TimeUnit.SECONDS);
                com.facebook.appevents.internal.e.i(timeout);
                return timeout;
            case 277:
                return in.swiggy.android.tejas.dinersone.feature.dineout.a.n((Retrofit) this.f40412a.c6.get());
            case 278:
                Retrofit.Builder builderF2 = this.f40412a.F0();
                in.swiggy.android.tejas.api.a aVar5 = (in.swiggy.android.tejas.api.a) this.f40412a.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar5.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar5).b, builderF2, "https://dash.swiggy.com");
            case 279:
                return new in.swiggy.android.commons.utils.x();
            case 280:
                return new s1(this, i8);
            case 281:
                return new s1(this, 26);
            case 282:
                return new in.swiggy.android.tejas.feature.settings.repository.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.k((Retrofit) this.f40412a.i6.get()), (in.swiggy.android.tejas.commons.transformers.c) this.f40412a.j6.get());
            case 283:
                return in.swiggy.android.tejas.d0.a(this.f40412a.E0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 284:
                return new in.swiggy.android.tejas.feature.settings.transformers.a();
            case 285:
                in.swiggy.android.commons.utils.a aVar6 = (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get();
                aVar6.getClass();
                int i17 = in.swiggy.android.feature.featureFlags.v2.a.f48720a[((in.swiggy.android.dependencyconfig.d) aVar6).a().ordinal()];
                if (i17 == 1) {
                    return new in.swiggy.android.feature.featureFlags.v2.providers.b();
                }
                if (i17 == 2) {
                    return new in.swiggy.android.feature.featureFlags.v2.providers.a(i12);
                }
                if (i17 != 3) {
                    return i17 != 4 ? new in.swiggy.android.feature.featureFlags.v2.providers.b() : new in.swiggy.android.feature.featureFlags.v2.providers.a(i16);
                }
                return new in.swiggy.android.feature.featureFlags.v2.providers.a(objArr2 == true ? 1 : 0);
            case 286:
                w1 w1Var7 = this.f40412a;
                in.swiggy.android.feature.featureFlags.v2.d dVar2 = (in.swiggy.android.feature.featureFlags.v2.d) w1Var7.l6.get();
                w1 w1Var8 = this.f40412a;
                w1Var8.getClass();
                in.swiggy.android.feature.featureFlags.v2.usecase.a aVar7 = new in.swiggy.android.feature.featureFlags.v2.usecase.a(dVar2, new in.swiggy.android.feature.featureFlags.v2.validation.a(new in.swiggy.android.feature.featureFlags.v2.validation.c((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), 0)), (in.swiggy.android.commoninterfaces.d) this.f40412a.f40461f.get());
                aVar7.f48740d = dagger.internal.b.a(w1Var7.f40464i);
                aVar7.f48741e = (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get();
                return aVar7;
            case 287:
                return new in.swiggy.android.feature.featureFlags.v2.conflict.b((in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 288:
                return new s1(this, 27);
            case 289:
                return new s1(this, i11);
            case 290:
                w1 w1Var9 = this.f40412a;
                return in.swiggy.android.tejas.i0.a(in.swiggy.android.tejas.network.retrofit.di.n.a(w1Var9.S0(), (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var9.y.get()), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 291:
                w1 w1Var10 = this.f40412a;
                return in.swiggy.android.web.tejas.filedownload.c.a(in.swiggy.android.tejas.network.retrofit.di.h.a((OkHttpClient.Builder) w1Var10.Z5.get(), (in.swiggy.android.tejas.network.retrofit.utils.d) w1Var10.y.get()));
            case 292:
                w1 w1Var11 = this.f40412a;
                return new in.swiggy.android.web.utility.f((Context) w1Var11.f40460e.f27364a, (SharedPreferences) w1Var11.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) this.f40412a.f40466k.get(), in.swiggy.android.config.e.k(), (IFeatureFlags) this.f40412a.f40463h.get());
            case 293:
                return new s1(this, 29);
            case 294:
                return new s1(this, i15);
            case 295:
                return new s1(this, i12);
            case 296:
                w1 w1Var12 = this.f40412a;
                in.swiggy.android.feature.fingerprint.b bVarB = in.swiggy.android.feature.collection.module.a.b();
                dagger.android.support.a.Q(bVarB, (SharedPreferences) w1Var12.f40459d.get());
                return bVarB;
            case 297:
                return new in.swiggy.android.feature.fingerprint.a((SharedPreferences) this.f40412a.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 298:
                return new s1(this, i16);
            case 299:
                return new s1(this, i13);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    public final Object d() {
        int i2 = this.b;
        int i3 = 7;
        int i4 = 0;
        int i5 = 1;
        switch (i2) {
            case MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE /* 300 */:
                return new s1(this, 4);
            case MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE /* 301 */:
                w1 w1Var = this.f40412a;
                return new in.swiggy.android.notificationkit.chatnotification.utils.a((Context) w1Var.f40460e.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.notificationkit.utils.l) this.f40412a.B6.get(), new in.swiggy.android.utils.c());
            case 302:
                return new in.swiggy.android.notificationkit.utils.l((in.swiggy.android.mvvm.services.k) this.f40412a.r.get());
            case 303:
                return new s1(this, 5);
            case 304:
                return new s1(this, 6);
            case 305:
                return new s1(this, i3);
            case 306:
                return new s1(this, 8);
            case 307:
                return new s1(this, 9);
            case 308:
                return new s1(this, 11);
            case 309:
                return new in.swiggy.android.overlay.handler.b((SharedPreferences) this.f40412a.f40459d.get(), (in.swiggy.android.mvvm.services.k) this.f40412a.r.get(), dagger.internal.b.a(this.f40412a.f40463h));
            case 310:
                return new s1(this, 12);
            case 311:
                return new t1(this, i4);
            case 312:
                Retrofit.Builder builderD0 = this.f40412a.D0();
                in.swiggy.android.tejas.api.a aVar = (in.swiggy.android.tejas.api.a) this.f40412a.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar).b, builderD0, "https://fna.swiggy.com/");
            case 313:
                return new s1(this, 13);
            case 314:
                return new s1(this, 14);
            case 315:
                return new s1(this, 15);
            case 316:
                return new s1(this, 16);
            case 317:
                return new s1(this, 17);
            case 318:
                return new s1(this, 18);
            case 319:
                return new s1(this, 19);
            case 320:
                return new s1(this, 21);
            case 321:
                w1 w1Var2 = this.f40412a;
                return new in.swiggy.android.feature.dynamicAppIcon.d((Application) w1Var2.f40460e.f27364a, dagger.internal.b.a(w1Var2.f40463h), dagger.internal.b.a(this.f40412a.N), dagger.internal.b.a(this.f40412a.f40467l), dagger.internal.b.a(this.f40412a.f40459d), (in.swiggy.android.commoninterfaces.a) this.f40412a.f40458c.get());
            case 322:
                return new s1(this, 22);
            case 323:
                return new t1(this, i5);
            case 324:
                return new s1(this, 23);
            case 325:
                return new u1();
            case 326:
                return new in.swiggy.android.network.interceptors.h((SharedPreferences) this.f40412a.f40459d.get());
            case 327:
                w1 w1Var3 = this.f40412a;
                in.swiggy.android.apputils.location.a aVar2 = new in.swiggy.android.apputils.location.a((in.swiggy.android.compass.defaulting.d) w1Var3.x1.get());
                aVar2.b = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                aVar2.f30346c = (SharedPreferences) w1Var3.f40459d.get();
                aVar2.f30347d = (Context) w1Var3.f40460e.f27364a;
                aVar2.f30348e = (LocationManager) w1Var3.g1.get();
                return aVar2;
            case 328:
                return in.swiggy.android.dagger.appanalytics.b.d((SharedPreferences) this.f40412a.f40459d.get(), (Retrofit) this.f40412a.i6.get(), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get());
            case 329:
                w1 w1Var4 = this.f40412a;
                in.swiggy.android.application.b bVar = new in.swiggy.android.application.b((Application) w1Var4.f40460e.f27364a, (LocationManager) w1Var4.g1.get());
                bVar.f30173c = (SharedPreferences) w1Var4.f40459d.get();
                bVar.f30174d = dagger.internal.b.a(w1Var4.o);
                bVar.f30175e = dagger.internal.b.a(w1Var4.f7);
                bVar.f30176f = dagger.internal.b.a(w1Var4.N);
                bVar.f30177g = dagger.internal.b.a(w1Var4.Q);
                bVar.f30178h = dagger.internal.b.a(w1Var4.u);
                bVar.f30179i = dagger.internal.b.a(w1Var4.f40461f);
                bVar.f30180j = dagger.internal.b.a(w1Var4.O);
                bVar.f30181k = dagger.internal.b.a(w1Var4.g7);
                bVar.f30182l = dagger.internal.b.a(w1Var4.v);
                dagger.internal.b.a(w1Var4.g1);
                dagger.internal.b.a(w1Var4.m3);
                bVar.f30183m = dagger.internal.b.a(w1Var4.h7);
                bVar.n = dagger.internal.b.a(w1Var4.L);
                bVar.o = dagger.internal.b.a(w1Var4.i7);
                bVar.p = dagger.internal.b.a(w1Var4.f40463h);
                bVar.q = dagger.internal.b.a(w1Var4.j7);
                bVar.r = dagger.internal.b.a(w1Var4.Y1);
                bVar.s = dagger.internal.b.a(w1Var4.k7);
                bVar.t = (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get();
                bVar.u = dagger.internal.b.a(w1Var4.q);
                bVar.v = dagger.internal.b.a(w1Var4.f40467l);
                bVar.w = dagger.internal.b.a(w1Var4.l7);
                bVar.x = dagger.internal.b.a(w1Var4.P);
                dagger.internal.b.a(w1Var4.m7);
                bVar.y = dagger.internal.b.a(w1Var4.f40466k);
                bVar.z = dagger.internal.b.a(w1Var4.F2);
                bVar.A = dagger.internal.b.a(w1Var4.t);
                bVar.B = dagger.internal.b.a(w1Var4.n7);
                bVar.C = dagger.internal.b.a(w1Var4.o7);
                return bVar;
            case 330:
                return new in.swiggy.android.commonapp.impl.b();
            case 331:
                return new in.swiggy.android.utils.appsflyer.b((io.reactivex.processors.a) this.f40412a.M.get());
            case 332:
                return new in.swiggy.android.feature.logging.a((in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get(), (in.swiggy.android.commoninterfaces.e) this.f40412a.f40464i.get());
            case 333:
                return new in.swiggy.android.feature.superv2.a((SharedPreferences) this.f40412a.f40459d.get());
            case 334:
                return new in.swiggy.android.commonapp.impl.a();
            case 335:
                in.swiggy.android.tejas.network.retrofit.utils.d dVar = (in.swiggy.android.tejas.network.retrofit.utils.d) this.f40412a.y.get();
                com.airbnb.lottie.network.c cVar = new in.swiggy.android.network.lottie.c(new in.swiggy.android.apputils.o((SharedPreferences) this.f40412a.f40459d.get()));
                w1 w1Var5 = this.f40412a;
                in.swiggy.android.network.lottie.e eVar = new in.swiggy.android.network.lottie.e(new in.swiggy.android.apputils.o((SharedPreferences) w1Var5.f40459d.get()), (OkHttpClient.Builder) w1Var5.Z5.get());
                in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get();
                dVar.getClass();
                bVar2.getClass();
                if (dVar.p()) {
                    cVar = eVar;
                }
                return new in.swiggy.android.network.lottie.b(cVar, bVar2, dVar.t());
            case 336:
                w1 w1Var6 = this.f40412a;
                return new in.swiggy.android.feature.scratchCards.b((Application) w1Var6.f40460e.f27364a, w1Var6.K(), (IFeatureFlags) this.f40412a.f40463h.get());
            case 337:
                w1 w1Var7 = this.f40412a;
                return in.swiggy.android.analytics_sdk.b.l(w1Var7.f40457a, (IFeatureFlags) w1Var7.f40463h.get(), dagger.internal.b.a(this.f40412a.f40465j), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get());
            case 338:
                return new in.swiggy.android.mndutils.b((Context) this.f40412a.f40460e.f27364a);
            case 339:
                Retrofit retrofit = (Retrofit) this.f40412a.l2.get();
                w1 w1Var8 = this.f40412a;
                return new in.swiggy.android.services.perfprofiling.b(retrofit, new in.swiggy.android.mvvm.services.f((SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), (in.swiggy.android.commons.utils.a) w1Var8.f40467l.get(), w1Var8.s0()));
            case 340:
                dagger.a aVarA = dagger.internal.b.a(this.f40412a.f40465j);
                dagger.a aVarA2 = dagger.internal.b.a(this.f40412a.f40463h);
                dagger.a aVarA3 = dagger.internal.b.a(this.f40412a.q7);
                w1 w1Var9 = this.f40412a;
                return new in.swiggy.android.perfkit.perfkit.g(aVarA, aVarA2, aVarA3, (Application) w1Var9.f40460e.f27364a, dagger.internal.b.a(w1Var9.s3));
            case 341:
                return new StartupConfig((Context) this.f40412a.f40460e.f27364a);
            case 342:
                return new in.swiggy.android.feature.launch.b(dagger.internal.b.a(this.f40412a.f40465j));
            case 343:
                Application application = (Application) this.f40412a.f40460e.f27364a;
                application.getClass();
                com.facebook.appevents.f.f16030c = in.swiggy.android.swiggylynx.liveupdate.a.f64848a;
                in.swiggy.android.dodigitalmenu.liveupdate.f fVar = in.swiggy.android.dodigitalmenu.liveupdate.f.f45934a;
                if (!in.swiggy.android.dodigitalmenu.liveupdate.f.f45935c) {
                    synchronized (fVar) {
                        if (!in.swiggy.android.dodigitalmenu.liveupdate.f.f45935c) {
                            application.registerActivityLifecycleCallbacks(fVar);
                            in.swiggy.android.dodigitalmenu.liveupdate.f.f45935c = true;
                        }
                        break;
                    }
                }
                ComponentName componentName = new ComponentName(application, (Class<?>) DigitalMenuLiveTapActivity.class);
                String string = application.getString(in.swiggy.dls.dodigitalmenu.f.dm_live_channel_name);
                string.getClass();
                String string2 = application.getString(in.swiggy.dls.dodigitalmenu.f.dm_live_channel_description);
                string2.getClass();
                return new in.swiggy.android.notificationkit.router.a(componentName, string, string2);
            case 344:
                w1 w1Var10 = this.f40412a;
                in.swiggy.android.utils.locationdefaulting.a aVarA4 = in.swiggy.android.tejas.dinersone.feature.dineout.a.a((Context) w1Var10.f40460e.f27364a, (LocationManager) w1Var10.g1.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) this.f40412a.y1.get(), (in.swiggy.android.compass.defaulting.d) this.f40412a.x1.get(), (in.swiggy.android.commoninterfaces.d) this.f40412a.f40461f.get(), (IFeatureFlags) this.f40412a.f40463h.get());
                dagger.android.support.a.v(aVarA4, dagger.internal.b.a(w1Var10.v));
                dagger.android.support.a.R(aVarA4, dagger.internal.b.a(w1Var10.f40459d));
                dagger.android.support.a.z(aVarA4, dagger.internal.b.a(w1Var10.o));
                dagger.android.support.a.c(aVarA4, dagger.internal.b.a(w1Var10.p1));
                dagger.android.support.a.b0(aVarA4, dagger.internal.b.a(w1Var10.m3));
                dagger.android.support.a.y(aVarA4, dagger.internal.b.a(w1Var10.N));
                return aVarA4;
            case 345:
                w1 w1Var11 = this.f40412a;
                return new IconShortcutsBuilder((Context) w1Var11.f40460e.f27364a, new in.swiggy.android.utils.c(), dagger.internal.b.a(w1Var11.N));
            case 346:
                IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f40412a.f40463h.get();
                iFeatureFlags.getClass();
                return new in.swiggy.android.feature.location.a(iFeatureFlags);
            case 347:
                w1 w1Var12 = this.f40412a;
                in.swiggy.android.feature.chatbubble.v2.manager.f fVar2 = new in.swiggy.android.feature.chatbubble.v2.manager.f(dagger.internal.b.a(w1Var12.y7));
                return fVar2;
            case 348:
                return new in.swiggy.android.feature.chatbubble.v2.manager.d(dagger.internal.b.a(this.f40412a.f40460e));
            case 349:
                return new in.swiggy.android.commonsFeature.notification.c();
            case 350:
                w1 w1Var13 = this.f40412a;
                return new in.swiggy.android.aod.a((Context) w1Var13.f40460e.f27364a, (SharedPreferences) w1Var13.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 351:
                return new in.swiggy.android.commonsFeature.notification.a();
            case 352:
                return new in.swiggy.android.payment.utility.paymentservice.a();
            case 353:
                return new in.swiggy.android.commonsui.view.illustration.o();
            case 354:
                return in.swiggy.android.food.pageviewmodels.a0.A();
            case 355:
                return new in.swiggy.android.instamart.repository.g();
            case 356:
                return in.swiggy.android.launchApi.aggregated.b.B();
            case 357:
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) this.f40412a.t.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) this.f40412a.t.get();
                cVar3.getClass();
                return new in.swiggy.android.commonsui.utils.dls.j(cVar2, new com.moengage.core.internal.utils.f(cVar3));
            case 358:
                SharedPreferences sharedPreferences = (SharedPreferences) this.f40412a.f40459d.get();
                w1 w1Var14 = this.f40412a;
                return new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences, (Context) w1Var14.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var14.t.get());
            case 359:
                return new in.swiggy.android.mvvm.viewmodels.w(this.f40412a.f());
            case 360:
                return new in.swiggy.android.dovoucher.fragments.c();
            case 361:
                return new in.swiggy.android.mxn.feature.menu.a();
            case 362:
                return new in.swiggy.android.mxn.launch.a((in.swiggy.android.swiggyats.a) this.f40412a.R7.get(), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get());
            case 363:
                return new in.swiggy.android.swiggyats.a(dagger.internal.b.a(this.f40412a.o), dagger.internal.b.a(this.f40412a.f40459d), dagger.internal.b.a(this.f40412a.v), dagger.internal.b.a(this.f40412a.P));
            case 364:
                return new in.swiggy.android.cappingsdk.b((in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get(), dagger.internal.b.a(this.f40412a.T7), (SharedPreferences) this.f40412a.f40459d.get());
            case 365:
                return i9.a((Context) this.f40412a.f40460e.f27364a);
            case 366:
                return new in.swiggy.android.mxn_common.helpers.d(this.f40412a.M(), new com.google.android.material.snackbar.e(dagger.internal.b.a(this.f40412a.N)));
            case 367:
                return in.swiggy.android.tejas.f0.a(this.f40412a.F0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 368:
                return new in.swiggy.android.bottombar.i();
            case 369:
                w1 w1Var15 = this.f40412a;
                com.google.android.play.core.integrity.d dVarO = w1Var15.o();
                in.swiggy.android.apputils.bottombar.d dVar2 = (in.swiggy.android.apputils.bottombar.d) this.f40412a.Q2.get();
                w1 w1Var16 = this.f40412a;
                w1Var16.getClass();
                in.swiggy.android.discovery.dynamicbottombar.d dVar3 = new in.swiggy.android.discovery.dynamicbottombar.d(dVarO, dVar2, ImmutableSet.u(new in.swiggy.android.discovery.dynamicbottombar.mapper.e(i4), new in.swiggy.android.discovery.dynamicbottombar.mapper.e(i5), new in.swiggy.android.discovery.dynamicbottombar.mapper.f((DashWebLinkProcessor) w1Var16.t3.get(), w1Var16.l()), new in.swiggy.android.discovery.dynamicbottombar.mapper.g(w1Var16.R0()), new in.swiggy.android.discovery.dynamicbottombar.mapper.a(w1Var16.j(), (CollectionLinkResolver) w1Var16.x3.get()), new in.swiggy.android.discovery.dynamicbottombar.mapper.a(new DineoutScenesLinkProcessor(w1Var16.f40457a, new DineoutScenesLinkResolver((IFeatureFlags) w1Var16.f40463h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var16.Z.get())), new DineoutScenesLinkResolver((IFeatureFlags) w1Var16.f40463h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var16.Z.get()), i5), new in.swiggy.android.discovery.dynamicbottombar.mapper.b(w1Var16.p(), w1Var16.q()), new in.swiggy.android.discovery.dynamicbottombar.mapper.a(w1Var16.f0(), new LandingCollectionDeeplinkResolver(), 2), new in.swiggy.android.discovery.dynamicbottombar.mapper.c(w1Var16.r(), dagger.internal.b.a(w1Var16.f40463h), Optional.of(new in.swiggy.android.commonapp.fragmentprovider.a()))));
                return dVar3;
            case 370:
                return new in.swiggy.android.mvvm.viewmodels.address.c((in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get());
            case 371:
                return new in.swiggy.android.fragments.p004dynamicwidget.k((SharedPreferences) this.f40412a.f40459d.get(), (in.swiggy.android.cappingsdk.b) this.f40412a.U7.get(), (in.swiggy.android.feature.crosspollination.a) this.f40412a.a8.get(), (in.swiggy.android.cappingsdk.f) this.f40412a.b8.get());
            case 372:
                return new in.swiggy.android.feature.crosspollination.a((SharedPreferences) this.f40412a.f40459d.get());
            case 373:
                return new in.swiggy.android.cappingsdk.f((SharedPreferences) this.f40412a.f40459d.get());
            case 374:
                w1 w1Var17 = this.f40412a;
                in.swiggy.android.mvvm.viewmodels.address.g gVarB = in.swiggy.android.launchApi.aggregated.b.b(w1Var17.f());
                in.swiggy.android.discovery.utils.cache.e.a(gVarB, (in.swiggy.android.swiggylocation.base.a) w1Var17.f40468m.get());
                in.swiggy.android.discovery.utils.cache.e.Y(gVarB, (dagger.b) w1Var17.f8.f27364a);
                in.swiggy.android.discovery.utils.cache.e.V(gVarB, (in.swiggy.android.tejas.feature.address.v2.usecase.g) w1Var17.x5.get());
                in.swiggy.android.discovery.utils.cache.e.D(gVarB, (in.swiggy.android.repositories.interfaces.a) w1Var17.o.get());
                in.swiggy.android.discovery.utils.cache.e.p(gVarB, (IFoodCartMetadataService) w1Var17.a2.get());
                in.swiggy.android.discovery.utils.cache.e.d(gVarB, (in.swiggy.android.commons.utils.a) w1Var17.f40467l.get());
                return gVarB;
            case 375:
                return new in.swiggy.android.tejas.feature.voiceDirections.useCase.a(new in.swiggy.android.tejas.feature.voiceDirections.repository.b(in.swiggy.android.tejas.feature.trackv3.b.s((Retrofit) this.f40412a.e8.get())));
            case 376:
                return in.swiggy.android.tejas.h0.a(this.f40412a.F0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 377:
                w1 w1Var18 = this.f40412a;
                in.swiggy.android.feature.chatbubble.v2.viewmodel.b bVarF = in.swiggy.android.discovery.utils.cache.k.f();
                in.swiggy.android.discovery.utils.cache.e.f(bVarF, dagger.internal.b.a(w1Var18.z7));
                in.swiggy.android.discovery.utils.cache.e.S(bVarF, dagger.internal.b.a(w1Var18.N));
                dagger.internal.b.a(w1Var18.e1);
                return bVarF;
            case 378:
                return new in.swiggy.android.worker.a();
            case 379:
                new in.swiggy.android.apps.swiggy.a(i3);
                in.swiggy.android.discovery.shortcuts.a aVar3 = new in.swiggy.android.discovery.shortcuts.a();
                aVar3.f42467a = InstamartShortcutInfo.Unknown;
                return aVar3;
            case 380:
                w1 w1Var19 = this.f40412a;
                Application application2 = (Application) w1Var19.f40460e.f27364a;
                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var19.o.get();
                in.swiggy.android.analytics.newrelic.b bVar3 = (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get();
                in.swiggy.android.commoninterfaces.d dVar4 = (in.swiggy.android.commoninterfaces.d) this.f40412a.f40461f.get();
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) this.f40412a.f40463h.get();
                application2.getClass();
                aVar4.getClass();
                bVar3.getClass();
                dVar4.getClass();
                iFeatureFlags2.getClass();
                return new in.swiggy.android.feature.fingerprint.bureau.a(application2, aVar4, bVar3, dVar4, iFeatureFlags2);
            case 381:
                return new in.swiggy.android.systemcheck.g((in.swiggy.android.systemcheck.tools.a) this.f40412a.m8.get(), (in.swiggy.android.systemcheck.tools.a) this.f40412a.o8.get(), dagger.internal.b.a(this.f40412a.p8), (IFeatureFlags) this.f40412a.f40463h.get(), (in.swiggy.android.systemcheck.b) this.f40412a.C1.get());
            case 382:
                w1 w1Var20 = this.f40412a;
                return new in.swiggy.android.systemcheck.tools.b((Context) w1Var20.f40460e.f27364a, (in.swiggy.android.analytics.newrelic.b) w1Var20.f40465j.get());
            case 383:
                return new SystemHealthValidator((in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get(), (IFeatureFlags) this.f40412a.f40463h.get());
            case 384:
                return new in.swiggy.android.systemcheck.tools.d((in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 385:
                dagger.a aVarA5 = dagger.internal.b.a(this.f40412a.f40463h);
                in.swiggy.android.commons.utils.contextservice.c cVar4 = (in.swiggy.android.commons.utils.contextservice.c) this.f40412a.t.get();
                aVarA5.getClass();
                cVar4.getClass();
                return new o6(new u6(aVarA5), cVar4);
            case 386:
                return new io.reactivex.processors.a();
            case 387:
                return new in.swiggy.android.eventMigration.b((IFeatureFlags) this.f40412a.f40463h.get());
            case 388:
                return new in.swiggy.android.tejas.feature.order.refund.c(in.swiggy.android.food.pageviewmodels.a0.u((Retrofit) this.f40412a.W.get()), in.swiggy.android.launchApi.aggregated.b.r((Retrofit) this.f40412a.c6.get()));
            case 389:
                return new in.swiggy.android.flavour.asset.a();
            case 390:
                return new in.swiggy.android.tejas.feature.user.h(this.f40412a.Q0());
            case 391:
                return new in.swiggy.android.tejas.feature.user.l(this.f40412a.Q0());
            case 392:
                return new in.swiggy.android.tejas.feature.user.r(this.f40412a.Q0());
            case 393:
                w1 w1Var21 = this.f40412a;
                in.swiggy.android.mvvm.viewmodels.settings.b bVarC = in.swiggy.android.launchApi.aggregated.b.c();
                in.swiggy.android.discovery.utils.cache.e.B(bVarC, (in.swiggy.android.analytics.interfaces.a) w1Var21.N.get());
                return bVarC;
            case 394:
                in.swiggy.android.repositories.interfaces.a aVar5 = (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) this.f40412a.f40459d.get();
                dagger.a aVarA6 = dagger.internal.b.a(this.f40412a.I);
                dagger.a aVarA7 = dagger.internal.b.a(this.f40412a.K);
                in.swiggy.android.analytics.impl.a aVar6 = (in.swiggy.android.analytics.impl.a) this.f40412a.Q.get();
                ICartOperationsService iCartOperationsService = (ICartOperationsService) this.f40412a.A0.get();
                w1 w1Var22 = this.f40412a;
                v1 v1Var = w1Var22.W1;
                dagger.a aVarA8 = dagger.internal.b.a(w1Var22.X1);
                in.swiggy.koordinates.compass.core.b bVar4 = (in.swiggy.koordinates.compass.core.b) this.f40412a.v.get();
                in.swiggy.android.feature.address.dormantNudges.a aVar7 = (in.swiggy.android.feature.address.dormantNudges.a) this.f40412a.d2.get();
                w1 w1Var23 = this.f40412a;
                return new in.swiggy.android.feature.logout.b(aVar5, sharedPreferences2, aVarA6, aVarA7, aVar6, iCartOperationsService, v1Var, aVarA8, bVar4, aVar7, (Application) w1Var23.f40460e.f27364a, (in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a) w1Var23.A1.get(), (in.swiggy.android.feature.ozone.a) this.f40412a.X.get(), dagger.internal.b.a(this.f40412a.P), (IFeatureFlags) this.f40412a.f40463h.get(), dagger.internal.b.a(this.f40412a.e2), dagger.internal.b.a(this.f40412a.s2));
            case 395:
                return k9.v();
            case 396:
                w1 w1Var24 = this.f40412a;
                in.swiggy.android.discovery.utils.cache.f fVar3 = new in.swiggy.android.discovery.utils.cache.f((SharedPreferences) w1Var24.f40459d.get());
                fVar3.f43144g = dagger.internal.b.a(w1Var24.Z);
                return fVar3;
            case 397:
                return new in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a(new in.swiggy.android.tejas.feature.menu.swiggydirect.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.e((Retrofit) this.f40412a.k2.get()), new in.swiggy.android.tejas.feature.menu.swiggydirect.error.a(), new in.swiggy.android.tejas.feature.menu.swiggydirect.error.b(), new in.swiggy.android.tejas.feature.menu.swiggydirect.error.c()));
            case 398:
                dagger.internal.b.a(this.f40412a.f40467l).getClass();
                return new in.swiggy.android.logincommon.sharedLogin.a();
            case 399:
                return new io.reactivex.processors.a();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        Retrofit.Builder builderClient;
        in.swiggy.android.cappingsdk.periodic.sdk.a aVar;
        int i2 = this.b;
        int i3 = i2 / 100;
        if (i3 == 0) {
            return a();
        }
        if (i3 == 1) {
            return b();
        }
        if (i3 == 2) {
            return c();
        }
        if (i3 == 3) {
            return d();
        }
        if (i3 != 4) {
            if (i3 != 5) {
                defpackage.e.d(i2);
                return null;
            }
            w1 w1Var = this.f40412a;
            switch (i2) {
                case 500:
                    return in.swiggy.android.analytics_sdk.b.s((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                case GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE /* 501 */:
                    return in.swiggy.android.analytics_sdk.b.j((in.swiggy.android.commonsui.exoplayerpool.e) w1Var.Ea.get());
                case in.swiggy.android.tejas.r.ERROR_CODE_BAD_GATEWAY /* 502 */:
                    return k9.e(w1Var.f40457a, (IFeatureFlags) w1Var.f40463h.get());
                case in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL /* 503 */:
                    return new in.swiggy.android.discovery.usecases.i1(new in.swiggy.android.discovery.usecases.a(new in.swiggy.android.tejas.im.activatePass.h(in.swiggy.android.tejas.im.activatePass.f.a((Retrofit) w1Var.k2.get())), (in.swiggy.koordinates.compass.core.b) w1Var.v.get()));
                case 504:
                    in.swiggy.android.imCart.u uVar = (in.swiggy.android.imCart.u) w1Var.Ha.get();
                    in.swiggy.android.analytics_sdk.b.f(uVar);
                    return uVar;
                case 505:
                    return new in.swiggy.android.imCart.u((in.swiggy.android.imCart.y) w1Var.E3.get(), (SharedPreferences) w1Var.f40459d.get());
                case 506:
                    return new in.swiggy.android.widget.instamart.item.kit.helpers.l(new in.swiggy.android.instamart.usecase.c(new in.swiggy.android.tejas.im.preselect.c(in.swiggy.android.tejas.dinersone.feature.dineout.a.v((Retrofit) w1Var.k2.get()))), dagger.internal.b.a(w1Var.v));
                case 507:
                    return new in.swiggy.android.imCart.listeners.p();
                case 508:
                    return new in.swiggy.android.imCart.listeners.l();
                case 509:
                    return in.swiggy.android.tejas.network.retrofit.di.e.a((Dns) w1Var.z.get(), (Cache) w1Var.Ma.get(), (OkHttpClient.Builder) w1Var.Z5.get());
                case 510:
                    return in.swiggy.android.tejas.dinersone.feature.dineout.a.j((Context) w1Var.f40460e.f27364a);
                case 511:
                    return new in.swiggy.android.discovery.usecases.n1();
                case 512:
                    return new in.swiggy.android.utils.d0();
                case 513:
                    return new in.swiggy.android.viewmodelfactoryutils.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.e) w1Var.f40464i.get());
                case 514:
                    return new in.swiggy.android.commonsui.utils.w((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 515:
                    return new in.swiggy.android.commonsui.utils.p((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 516:
                    return da.c(w1Var);
                case 517:
                    return k9.g((in.swiggy.android.commonsui.exoplayerpool.e) w1Var.Ua.get());
                case 518:
                    return in.swiggy.android.analytics_sdk.b.k(w1Var.f40457a, (IFeatureFlags) w1Var.f40463h.get());
                case 519:
                    return new in.swiggy.android.dovoucher.usecase.b((in.swiggy.android.dineout.cart.b) w1Var.Wa.get(), (in.swiggy.android.dineout.cart.a) w1Var.Ya.get());
                case 520:
                    return in.swiggy.android.analytics_sdk.b.t((in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get());
                case 521:
                    in.swiggy.android.dineout.cart.a aVarA = in.swiggy.android.dagger.gifting.a.a((in.swiggy.android.dineout.api.c) w1Var.Xa.get(), (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
                    dagger.android.support.a.o(aVarA, (IFeatureFlags) w1Var.f40463h.get());
                    dagger.android.support.a.F(aVarA, (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    return aVarA;
                case 522:
                    return v6.a(w1Var.F0());
                case 523:
                    return new in.swiggy.android.dochatbot.events.f((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), 1);
                case 524:
                    return new in.swiggy.android.widget.instamart.item.component.reels.c((Application) w1Var.f40460e.f27364a);
                case 525:
                    return new in.swiggy.android.instamart.repository.d();
                case 526:
                    return k9.a();
                case 527:
                    return new in.swiggy.android.landingkit.b();
                case 528:
                    return new in.swiggy.android.mndutils.d((SharedPreferences) w1Var.f40459d.get());
                case 529:
                    in.swiggy.matchhours.data.a aVarB = in.swiggy.android.widget.grid.rxcards.view.di.a.b(in.swiggy.android.tejas.feature.matchhour.b.a(w1Var.L0(), w1Var.l0(), (Dns) w1Var.z.get(), (in.swiggy.android.tejas.api.a) w1Var.F.get()));
                    dagger.android.support.a.A(aVarB, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
                    return new in.swiggy.matchhours.domain.b(aVarB, (in.swiggy.matchhours.state.c) w1Var.gb.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.matchhours.utils.c) w1Var.hb.get());
                case 530:
                    return new in.swiggy.matchhours.state.c();
                case 531:
                    return new in.swiggy.matchhours.utils.c();
                case 532:
                    return new in.swiggy.matchhours.analytics.b(dagger.internal.b.a(w1Var.jb));
                case 533:
                    in.swiggy.android.analytics_sdk.a aVarB2 = in.swiggy.android.analytics_sdk.b.b();
                    dagger.android.support.a.a(aVarB2, new com.google.android.material.internal.l((in.swiggy.android.analytics_sdk.d) w1Var.I8.get()));
                    dagger.android.support.a.s(aVarB2, in.swiggy.android.analytics_sdk.b.y(w1Var.J8));
                    return aVarB2;
                case 534:
                    return new in.swiggy.android.instamart.repository.a();
                case 535:
                    return k9.h((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get());
                case 536:
                    return new in.swiggy.android.foodcart.overlay.a();
                case 537:
                    IMroCartService iMroCartService = (IMroCartService) w1Var.p0.get();
                    in.swiggy.android.food.pageviewmodels.a0.f(iMroCartService);
                    return iMroCartService;
                case 538:
                    return k9.t(new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()));
                case 539:
                    in.swiggy.android.dovoucher.usecase.d dVarE = in.swiggy.android.discovery.utils.cache.k.e((in.swiggy.android.dovoucher.usecase.b) w1Var.Za.get());
                    in.swiggy.android.discovery.utils.cache.e.Z(dVarE, new in.swiggy.android.dovoucher.usecase.f());
                    return dVarE;
                case 540:
                    return new in.swiggy.android.feature.instamart.usecase.b((in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get());
                case 541:
                    in.swiggy.android.instamart.store.j jVarC = in.swiggy.android.food.pageviewmodels.a0.c(w1Var.G(), (IFeatureFlags) w1Var.f40463h.get());
                    dagger.android.support.a.e(jVarC, dagger.internal.b.a(w1Var.f40467l));
                    dagger.android.support.a.u(jVarC, dagger.internal.b.a(w1Var.v));
                    return jVarC;
                case 542:
                    return new in.swiggy.android.dovoucher.usecase.f();
                case 543:
                    return in.swiggy.android.launchApi.aggregated.b.q((OkHttpClient) w1Var.X2.get(), (in.swiggy.android.tejas.api.a) w1Var.F.get());
                case 544:
                    return new in.swiggy.android.discovery.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(w1Var.f40459d), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), dagger.internal.b.a(w1Var.p3), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), dagger.internal.b.a(w1Var.d2), dagger.internal.b.a(w1Var.H3), dagger.internal.b.a(w1Var.x1), (dagger.b) w1Var.wb.f27364a, dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(w1Var.f40468m));
                case 545:
                    return new in.swiggy.android.pnrscan.network.d(in.swiggy.android.launchApi.aggregated.b.l((Retrofit) w1Var.k2.get()));
                case 546:
                    return in.swiggy.android.tejas.v.a(w1Var.F0(), (in.swiggy.android.tejas.api.a) w1Var.F.get());
                case 547:
                    return in.swiggy.android.tejas.b0.a(w1Var.E0(), (in.swiggy.android.tejas.api.a) w1Var.F.get());
                case 548:
                    return in.swiggy.android.tejas.dinersone.feature.dineout.a.C((OkHttpClient) w1Var.Bb.get(), (in.swiggy.android.tejas.api.a) w1Var.F.get());
                case 549:
                    return l9.a((Dns) w1Var.z.get(), w1Var.L0(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get(), w1Var.l0());
                case 550:
                    return k9.b();
                case 551:
                    return in.swiggy.android.tejas.w.a(in.swiggy.android.tejas.network.retrofit.di.l.a((OkHttpClient) w1Var.Bb.get()), (in.swiggy.android.tejas.api.a) w1Var.F.get());
                case 552:
                    return new in.swiggy.android.irctc.d();
                case 553:
                    return new in.swiggy.android.tejas.feature.relayvendor.repository.b(in.swiggy.android.launchApi.aggregated.b.z((Retrofit) w1Var.Ab.get()));
                case 554:
                    return in.swiggy.android.dagger.gifting.a.j((in.swiggy.android.overlays.c) w1Var.A9.get(), new in.swiggy.android.tejas.feature.themeDrop.a(new GridThemeTransformer(), (in.swiggy.android.tejas.commons.transformers.c) w1Var.Hb.get(), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.i()), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                case 555:
                    return new in.swiggy.android.tejas.feature.home.transformers.e();
                case 556:
                    return new in.swiggy.android.feature.search.screenname.a();
                case 557:
                    return new in.swiggy.android.feature.search.modular.provider.a();
                case 558:
                    return new in.swiggy.android.swiggylynx.lynxdata.b((in.swiggy.android.tejas.api.a) w1Var.F.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                case 559:
                    return in.swiggy.android.feature.collection.module.a.p((RecentsDatabase) w1Var.Mb.get());
                case 560:
                    return in.swiggy.android.discovery.utils.cache.k.s((Application) w1Var.f40460e.f27364a);
                case 561:
                    return new in.swiggy.android.services.appdebuglogs.a((in.swiggy.android.tejas.feature.dataplatform.b) w1Var.m2.get(), new androidx.camera.camera2.internal.f2((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), w1Var.s0()), (IFeatureFlags) w1Var.f40463h.get());
                case 562:
                    return new in.swiggy.android.referral.t();
                case 563:
                    return k9.u(w1Var.f40457a);
                case 564:
                    in.swiggy.android.imCart.shipment.a aVar2 = (in.swiggy.android.imCart.shipment.a) w1Var.B3.get();
                    in.swiggy.android.analytics_sdk.b.q(aVar2);
                    return aVar2;
                case 565:
                    return new in.swiggy.android.instamart.repository.c();
                case 566:
                    return in.swiggy.android.config.e.k();
                case 567:
                    return new in.swiggy.android.dodigitalmenu.mapper.c();
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        switch (i2) {
            case in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST /* 400 */:
                return new in.swiggy.android.analytics_sdk.d((in.swiggy.android.analytics.gtm.h) this.f40412a.G8.get(), (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get(), new com.google.android.exoplayer2.text.pgs.c((SharedPreferences) this.f40412a.f40459d.get()), (in.swiggy.android.analytics_sdk.f) this.f40412a.H8.get());
            case in.swiggy.android.tejas.r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN /* 401 */:
                w1 w1Var2 = this.f40412a;
                return in.swiggy.android.analytics_sdk.b.B(w1Var2.f40457a, (in.swiggy.android.dependencyconfig.a) w1Var2.u.get(), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get(), (SharedPreferences) this.f40412a.f40459d.get(), (SwiggylyticsConfigManager) this.f40412a.w.get(), (in.swiggy.android.swiggylytics.a) this.f40412a.E5.get());
            case 402:
                w1 w1Var3 = this.f40412a;
                in.swiggy.klytics.model.input.c cVarO = k9.o((in.swiggy.android.commons.utils.a) w1Var3.f40467l.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (Context) w1Var3.f40460e.f27364a, w1Var3.s0());
                w1 w1Var4 = this.f40412a;
                w1Var4.getClass();
                return new in.swiggy.android.analytics_sdk.f(cVarO, new in.swiggy.android.web.intentChooser.a(in.swiggy.android.analytics_sdk.b.w(), (in.swiggy.koordinates.compass.core.b) w1Var4.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get()), (SharedPreferences) this.f40412a.f40459d.get(), (Application) this.f40412a.f40460e.f27364a);
            case in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL_SECONDARY /* 403 */:
                return new in.swiggy.android.analytics_sdk.event.senders.kmm.e((in.swiggy.android.analytics_sdk.d) this.f40412a.I8.get());
            case 404:
                w1 w1Var5 = this.f40412a;
                in.swiggy.android.feature.rating.b bVar = new in.swiggy.android.feature.rating.b((SharedPreferences) w1Var5.f40459d.get(), (in.swiggy.android.commoninterfaces.a) this.f40412a.f40458c.get());
                bVar.b = (in.swiggy.android.differentialapps.b) w1Var5.s.get();
                return bVar;
            case in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_LANDING_FAILURE /* 405 */:
                in.swiggy.android.commons.utils.a aVar3 = (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get();
                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get();
                com.google.android.play.core.integrity.d dVarA = this.f40412a.A();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) this.f40412a.t.get();
                String strS0 = this.f40412a.s0();
                aVar3.getClass();
                aVar4.getClass();
                cVar.getClass();
                return new in.swiggy.android.analytics.gtm.e(aVar3, aVar4, dVarA, cVar, strS0);
            case in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_VALIDATION_FAILURE /* 406 */:
                return new in.swiggy.android.feature.navigator.a();
            case 407:
                return new in.swiggy.android.feature.dbbpopup.datamanager.d((SharedPreferences) this.f40412a.f40459d.get());
            case in.swiggy.android.tejas.r.ERROR_CODE_REQUEST_TIMEOUT /* 408 */:
                Dns dns = (Dns) this.f40412a.P8.get();
                w1 w1Var6 = this.f40412a;
                in.swiggy.android.commons.utils.a aVar5 = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                OkHttpClient.Builder builderW = w1Var6.w();
                in.swiggy.android.tejas.network.retrofit.di.c.INSTANCE.getClass();
                aVar5.getClass();
                return in.swiggy.android.swiggylynx.network.dns.c.a(dns, builderW);
            case 409:
                in.swiggy.android.swiggylynx.network.dns.e eVar = (in.swiggy.android.swiggylynx.network.dns.e) this.f40412a.O8.get();
                in.swiggy.android.food.pageviewmodels.a0.r(eVar);
                return eVar;
            case 410:
                return new in.swiggy.android.swiggylynx.network.dns.e((in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 411:
                w1 w1Var7 = this.f40412a;
                return k9.l(w1Var7.f40457a, (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get());
            case 412:
                return k9.d();
            case 413:
                return in.swiggy.android.analytics_sdk.b.h();
            case 414:
                IMroCartService iMroCartService2 = (IMroCartService) this.f40412a.p0.get();
                in.swiggy.android.launchApi.aggregated.b.g(iMroCartService2);
                return iMroCartService2;
            case 415:
                return in.swiggy.android.tejas.g0.a(this.f40412a.E0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 416:
                return k9.B();
            case 417:
                return k9.z();
            case 418:
                return k9.k();
            case 419:
                dagger.a aVarA2 = dagger.internal.b.a(this.f40412a.f40459d);
                dagger.a aVarA3 = dagger.internal.b.a(this.f40412a.f40466k);
                in.swiggy.android.tejas.feature.inappupi.usecase.b bVar2 = new in.swiggy.android.tejas.feature.inappupi.usecase.b(this.f40412a.N());
                in.swiggy.android.tejas.feature.inappupi.usecase.a aVar6 = new in.swiggy.android.tejas.feature.inappupi.usecase.a(this.f40412a.N());
                in.swiggy.android.analytics.newrelic.b bVar3 = (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get();
                in.swiggy.android.commons.utils.a aVar7 = (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get();
                Retrofit retrofit = (Retrofit) this.f40412a.Z8.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                retrofit.getClass();
                Object objCreate = retrofit.create(IPaymentV2Api.class);
                objCreate.getClass();
                return new in.swiggy.android.feature.inAppUpi.e(aVarA2, aVarA3, bVar2, aVar6, bVar3, aVar7, (IPaymentV2Api) objCreate);
            case 420:
                Retrofit.Builder builderF0 = this.f40412a.F0();
                in.swiggy.android.tejas.api.a aVar8 = (in.swiggy.android.tejas.api.a) this.f40412a.F.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                aVar8.getClass();
                return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar8).b, builderF0, "https://payments.swiggy.com");
            case 421:
                w1 w1Var8 = this.f40412a;
                return new in.swiggy.android.web.utility.a((Context) w1Var8.f40460e.f27364a, (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (IFeatureFlags) this.f40412a.f40463h.get());
            case in.swiggy.android.tejas.r.ERROR_CODE_UNPROCESSABLE_CONTENT /* 422 */:
                return in.swiggy.android.analytics_sdk.b.z();
            case 423:
                SharedPreferences sharedPreferences = (SharedPreferences) this.f40412a.f40459d.get();
                w1 w1Var9 = this.f40412a;
                return new in.swiggy.android.utils.s(sharedPreferences, (Context) w1Var9.f40460e.f27364a, (in.swiggy.android.commons.utils.a) w1Var9.f40467l.get(), (in.swiggy.android.commoninterfaces.a) this.f40412a.f40458c.get());
            case 424:
                return in.swiggy.android.launchApi.aggregated.b.m((OkHttpClient) this.f40412a.Q8.get(), (IFeatureFlags) this.f40412a.f40463h.get());
            case 425:
                in.swiggy.android.tejas.print.usecase.a aVar9 = new in.swiggy.android.tejas.print.usecase.a(this.f40412a.A0());
                in.swiggy.android.tejas.print.usecase.b bVar4 = new in.swiggy.android.tejas.print.usecase.b(this.f40412a.A0());
                w1 w1Var10 = this.f40412a;
                w1Var10.getClass();
                return new in.swiggy.android.instamart.print.b(aVar9, bVar4, new in.swiggy.android.tejas.print.usecase.e(w1Var10.A0()), (Context) this.f40412a.f40460e.f27364a);
            case 426:
                return in.swiggy.android.tejas.e0.a(in.swiggy.android.tejas.network.retrofit.di.k.a(in.swiggy.android.tejas.network.retrofit.di.f.a((OkHttpClient) this.f40412a.C.get())), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 427:
                w1 w1Var11 = this.f40412a;
                in.swiggy.android.discovery.permissions.pushnotification.c cVar2 = new in.swiggy.android.discovery.permissions.pushnotification.c();
                cVar2.f42288a = (in.swiggy.android.mvvm.services.k) w1Var11.r.get();
                cVar2.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                cVar2.f42289c = (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get();
                cVar2.f42290d = (in.swiggy.android.commons.utils.a) w1Var11.f40467l.get();
                cVar2.f42291e = (in.swiggy.android.cappingsdk.b) w1Var11.U7.get();
                return cVar2;
            case 428:
                return new in.swiggy.android.discovery.reorder.p(dagger.internal.b.a(this.f40412a.r));
            case in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE /* 429 */:
                return in.swiggy.android.launchApi.aggregated.b.s((OkHttpClient) this.f40412a.l9.get());
            case 430:
                return in.swiggy.android.tejas.network.retrofit.di.d.a((Dns) this.f40412a.z.get(), (Cache) this.f40412a.k9.get(), (OkHttpClient.Builder) this.f40412a.Z5.get());
            case 431:
                return in.swiggy.android.tejas.dinersone.feature.dineout.a.f((Context) this.f40412a.f40460e.f27364a);
            case 432:
                return in.swiggy.android.analytics_sdk.b.r((Context) this.f40412a.f40460e.f27364a);
            case 433:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.c();
            case 434:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.a((in.swiggy.android.analytics.interfaces.a) this.f40412a.N.get());
            case 435:
                return new in.swiggy.android.mndutils.h();
            case 436:
                return new in.swiggy.android.widget.restaurant.commons.services.i(new in.swiggy.android.tejas.feature.menu.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.t((Retrofit) this.f40412a.G3.get())), new in.swiggy.android.tejas.feature.menu.explicitsignals.c(in.swiggy.android.tejas.dinersone.feature.dineout.a.o((Retrofit) this.f40412a.L5.get()), new in.swiggy.android.tejas.feature.menu.explicitsignals.transformers.a()), (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get(), (SharedPreferences) this.f40412a.f40459d.get());
            case 437:
                return in.swiggy.android.analytics_sdk.b.e(this.f40412a.f40457a);
            case 438:
                return k9.m((Context) this.f40412a.f40460e.f27364a);
            case 439:
                return new in.swiggy.android.feature.landing.viewmodel.g((in.swiggy.android.deeplink.interfaces.a) this.f40412a.V2.get());
            case 440:
                return new in.swiggy.android.croutonFramework.a();
            case 441:
                return in.swiggy.android.analytics_sdk.b.i(new in.swiggy.android.tejas.commons.feature.dineout.favourite.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.s((Retrofit) this.f40412a.w9.get())), (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get());
            case 442:
                return in.swiggy.android.tejas.a0.a(this.f40412a.D0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 443:
                return new in.swiggy.android.exoplayer.b(dagger.internal.b.a(this.f40412a.f40465j));
            case 444:
                in.swiggy.android.overlays.c cVar3 = (in.swiggy.android.overlays.c) this.f40412a.A9.get();
                in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a aVar10 = (in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a) this.f40412a.A1.get();
                cVar3.getClass();
                aVar10.getClass();
                return new in.swiggy.android.overlays.trackCrouton.store.impl.b(cVar3, aVar10);
            case 445:
                in.swiggy.android.overlays.network.a aVar11 = (in.swiggy.android.overlays.network.a) this.f40412a.z9.get();
                aVar11.getClass();
                return new in.swiggy.android.overlays.impl.a(aVar11);
            case 446:
                OkHttpClient okHttpClient = (OkHttpClient) this.f40412a.X2.get();
                OkHttpClient okHttpClient2 = (OkHttpClient) this.f40412a.Y2.get();
                in.swiggy.android.tejas.api.a aVar12 = (in.swiggy.android.tejas.api.a) this.f40412a.F.get();
                in.swiggy.android.commons.utils.a aVar13 = (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get();
                okHttpClient.getClass();
                okHttpClient2.getClass();
                aVar12.getClass();
                aVar13.getClass();
                Retrofit.Builder builderM = in.swiggy.android.tejas.network.utils.i.m();
                builderM.converterFactories().clear();
                if (((in.swiggy.android.dependencyconfig.d) aVar13).g()) {
                    builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.j());
                    builderClient = builderM.client(okHttpClient2);
                } else {
                    builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.k());
                    builderClient = builderM.client(okHttpClient);
                }
                ((in.swiggy.android.dependencyconfig.b) aVar12).a();
                Object objCreate2 = builderClient.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT).build().create(in.swiggy.android.overlays.network.a.class);
                objCreate2.getClass();
                return (in.swiggy.android.overlays.network.a) objCreate2;
            case 447:
                return new in.swiggy.android.feature.landing.croutonbanner.b((in.swiggy.android.commonsui.utils.dls.j) this.f40412a.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) this.f40412a.L7.get(), (in.swiggy.android.cappingsdk.b) this.f40412a.U7.get(), (in.swiggy.android.analytics.interfaces.a) this.f40412a.N.get());
            case 448:
                in.swiggy.android.feature.header.d dVar = (in.swiggy.android.feature.header.d) this.f40412a.F9.get();
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) this.f40412a.s3.get();
                in.swiggy.android.commons.utils.a aVar14 = (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get();
                Context context = (Context) this.f40412a.f40460e.f27364a;
                dVar.getClass();
                c0Var.getClass();
                aVar14.getClass();
                context.getClass();
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                return new in.swiggy.android.feature.header.e(dVar, new androidx.work.impl.model.e(applicationContext), c0Var, aVar14);
            case 449:
                in.swiggy.android.commons.utils.a aVar15 = (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get();
                in.swiggy.android.feature.header.b bVar5 = (in.swiggy.android.feature.header.b) this.f40412a.E9.get();
                aVar15.getClass();
                bVar5.getClass();
                return new in.swiggy.android.feature.header.d(aVar15, bVar5);
            case 450:
                in.swiggy.android.cappingsdk.b bVar6 = (in.swiggy.android.cappingsdk.b) this.f40412a.U7.get();
                in.swiggy.android.cappingsdk.periodic.b bVar7 = (in.swiggy.android.cappingsdk.periodic.b) this.f40412a.D9.get();
                bVar6.getClass();
                bVar7.getClass();
                return new in.swiggy.android.feature.header.b(bVar6, bVar7);
            case 451:
                in.swiggy.android.repositories.interfaces.a aVar16 = (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get();
                Context context2 = (Context) this.f40412a.f40460e.f27364a;
                context2.getClass();
                in.swiggy.android.cappingsdk.periodic.sdk.a aVar17 = in.swiggy.android.cappingsdk.periodic.sdk.a.f31012h;
                if (aVar17 == null) {
                    synchronized (kotlin.jvm.internal.q.a(in.swiggy.android.cappingsdk.periodic.sdk.a.class)) {
                        aVar = in.swiggy.android.cappingsdk.periodic.sdk.a.f31012h;
                        if (aVar == null) {
                            aVar = new in.swiggy.android.cappingsdk.periodic.sdk.a();
                            aVar.a(context2);
                            in.swiggy.android.cappingsdk.periodic.sdk.a.f31012h = aVar;
                        }
                        break;
                    }
                    aVar17 = aVar;
                }
                return new in.swiggy.android.cappingsdk.periodic.b(aVar16, aVar17, (SharedPreferences) this.f40412a.f40459d.get());
            case 452:
                return k9.q();
            case 453:
                in.swiggy.koordinates.compass.core.b bVar8 = (in.swiggy.koordinates.compass.core.b) this.f40412a.v.get();
                w1 w1Var12 = this.f40412a;
                return new in.swiggy.android.mndutils.locationintelligence.a(bVar8, new in.swiggy.android.mndutils.n((Context) w1Var12.f40460e.f27364a, (LocationManager) w1Var12.g1.get()));
            case 454:
                return new in.swiggy.android.tejas.feature.discovery.food.d(in.swiggy.android.tejas.dinersone.feature.dineout.a.l((Retrofit) this.f40412a.Z2.get()), in.swiggy.android.launchApi.aggregated.b.t((Retrofit) this.f40412a.Z2.get()), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get(), (SharedPreferences) this.f40412a.f40459d.get());
            case 455:
                return w6.a(this.f40412a.F0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 456:
                return new in.swiggy.android.widget.commons.relevance.b((IFeatureFlags) this.f40412a.f40463h.get());
            case 457:
                return ImmutableSet.l((Collection) this.f40412a.f40462g.get());
            case 458:
                return new io.reactivex.processors.a();
            case 459:
                Boolean bool = Boolean.FALSE;
                io.reactivex.processors.a aVar18 = new io.reactivex.processors.a();
                aVar18.f86895e.lazySet(bool);
                return aVar18;
            case 460:
                return in.swiggy.android.tejas.y.a(this.f40412a.F0(), (in.swiggy.android.tejas.api.a) this.f40412a.F.get());
            case 461:
                w1 w1Var13 = this.f40412a;
                in.swiggy.android.launchApi.consumers.b bVar9 = new in.swiggy.android.launchApi.consumers.b(dagger.internal.b.a(w1Var13.r), dagger.internal.b.a(this.f40412a.K7), dagger.internal.b.a(this.f40412a.t), dagger.internal.b.a(this.f40412a.N), dagger.internal.b.a(this.f40412a.f40465j), (SharedPreferences) this.f40412a.f40459d.get(), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get(), (IFeatureFlags) this.f40412a.f40463h.get());
                bVar9.f55403i = Optional.of((in.swiggy.android.services.c) w1Var13.Q9.get());
                return bVar9;
            case 462:
                w1 w1Var14 = this.f40412a;
                return new in.swiggy.android.services.c((Context) w1Var14.f40460e.f27364a, (IFeatureFlags) w1Var14.f40463h.get());
            case 463:
                return new in.swiggy.android.launchApi.b(dagger.internal.b.a(this.f40412a.S9));
            case 464:
                return in.swiggy.android.feature.suggester.fragment.a.h((SharedPreferences) this.f40412a.f40459d.get(), dagger.internal.b.a(this.f40412a.f40464i));
            case 465:
                return new in.swiggy.android.utils.launcher.a();
            case 466:
                SharedPreferences sharedPreferences2 = (SharedPreferences) this.f40412a.f40459d.get();
                sharedPreferences2.getClass();
                return new in.swiggy.android.mvvm.services.cred.a(sharedPreferences2, "juspay_eligibility_cached", "cred_eligibility_last_made");
            case 467:
                SharedPreferences sharedPreferences3 = (SharedPreferences) this.f40412a.f40459d.get();
                sharedPreferences3.getClass();
                return new in.swiggy.android.mvvm.services.cred.a(sharedPreferences3, "juspay_eligibility_cached_im", "cred_eligibility_last_made_im");
            case 468:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.l();
            case 469:
                return new in.swiggy.android.giftingCart.e((Context) this.f40412a.f40460e.f27364a);
            case 470:
                return in.swiggy.android.dagger.appanalytics.b.k((Application) this.f40412a.f40460e.f27364a);
            case 471:
                return i9.d((in.swiggy.android.imCart.data.persistance.a) this.f40412a.aa.get(), (in.swiggy.android.imCart.validator.a) this.f40412a.ba.get(), (in.swiggy.android.mvvm.services.k) this.f40412a.r.get(), (in.swiggy.android.giftingCart.e) this.f40412a.Y9.get(), (in.swiggy.android.instamart.repository.k) this.f40412a.Y.get());
            case 472:
                return i9.b((in.swiggy.android.imCart.data.persistance.b) this.f40412a.Z9.get());
            case 473:
                return in.swiggy.android.dagger.appanalytics.b.i((in.swiggy.android.mvvm.services.k) this.f40412a.r.get());
            case 474:
                w1 w1Var15 = this.f40412a;
                return in.swiggy.android.dagger.appanalytics.b.h((Application) w1Var15.f40460e.f27364a, (SharedPreferences) w1Var15.da.get(), (in.swiggy.android.repositories.saveablecontexts.a) this.f40412a.ea.get(), (in.swiggy.koordinates.compass.core.b) this.f40412a.v.get(), (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get());
            case 475:
                return i9.f((Application) this.f40412a.f40460e.f27364a);
            case 476:
                w1 w1Var16 = this.f40412a;
                return in.swiggy.android.dagger.appanalytics.b.m((Application) w1Var16.f40460e.f27364a, (IFeatureFlags) w1Var16.f40463h.get());
            case 477:
                return new in.swiggy.android.mndutils.f((SharedPreferences) this.f40412a.f40459d.get());
            case 478:
                return new in.swiggy.android.mndutils.g((SharedPreferences) this.f40412a.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) this.f40412a.f40465j.get());
            case 479:
                return new in.swiggy.android.tejas.feature.discovery.homev2.d(in.swiggy.android.tejas.dinersone.feature.dineout.a.l((Retrofit) this.f40412a.Z2.get()), in.swiggy.android.launchApi.aggregated.b.t((Retrofit) this.f40412a.Z2.get()), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get(), (SharedPreferences) this.f40412a.f40459d.get());
            case 480:
                SwiggyApplication swiggyApplication = this.f40412a.f40457a;
                swiggyApplication.getClass();
                SharedPreferences sharedPreferences4 = swiggyApplication.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0);
                sharedPreferences4.getClass();
                return sharedPreferences4;
            case 481:
                return new in.swiggy.android.feature.chatbubble.v2.manager.g((in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get(), dagger.internal.b.a(this.f40412a.ka), (in.swiggy.android.feature.chatbubble.v2.manager.f) this.f40412a.z7.get());
            case 482:
                w1 w1Var17 = this.f40412a;
                w1Var17.getClass();
                return new in.swiggy.android.feature.chatbubble.v2.viewmodel.a(new in.swiggy.android.tejas.feature.chathead.repository.b(in.swiggy.android.food.pageviewmodels.a0.g((Retrofit) w1Var17.U5.get())));
            case 483:
                return new in.swiggy.android.application.h(dagger.internal.b.a(this.f40412a.f40459d), dagger.internal.b.a(this.f40412a.f40465j), (in.swiggy.android.commoninterfaces.d) this.f40412a.f40461f.get(), (in.swiggy.android.commons.utils.a) this.f40412a.f40467l.get(), dagger.internal.b.a(this.f40412a.f40463h));
            case 484:
                return new in.swiggy.android.feature.collection.m0((SharedPreferences) this.f40412a.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) this.f40412a.f40466k.get());
            case 485:
                return new in.swiggy.android.discovery.timetracker.a();
            case 486:
                return new in.swiggy.android.discovery.trackers.b();
            case 487:
                return new in.swiggy.android.discovery.trackers.a();
            case 488:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.c((in.swiggy.android.discovery.contextualtrigger.triggers.f) this.f40412a.ra.get(), (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((in.swiggy.android.discovery.timetracker.a) this.f40412a.oa.get()), (in.swiggy.android.discovery.trackers.a) this.f40412a.qa.get(), (in.swiggy.android.discovery.trackers.b) this.f40412a.pa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.l) this.f40412a.X9.get());
            case 489:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.f();
            case 490:
                return new in.swiggy.android.instamart.utils.g();
            case 491:
                return new in.swiggy.android.donetwork.repositories.a();
            case 492:
                return new in.swiggy.android.donetwork.repositories.b();
            case 493:
                return new in.swiggy.android.swiggylynx.state.b((SharedPreferences) this.f40412a.f40459d.get());
            case 494:
                return new in.swiggy.android.menupage.navigator.a((in.swiggy.android.menupage.d) this.f40412a.i3.get());
            case 495:
                return new in.swiggy.matchhours.state.b();
            case 496:
                return new in.swiggy.android.doutils.viewmodels.a();
            case 497:
                return new in.swiggy.android.widget.instamart.item.kit.pdp.a();
            case 498:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.k(this.f40412a.P0(), (in.swiggy.android.repositories.interfaces.a) this.f40412a.o.get(), (in.swiggy.android.mvvm.services.k) this.f40412a.r.get(), dagger.internal.b.a(this.f40412a.v));
            case 499:
                return new in.swiggy.android.instamart.provider.a();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }
}
