package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.address.formV2.AddressFormActivityV2;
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
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.datasharing.DataShareActivity;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoActivity;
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
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.nux.loginsignup.notificationpermission.fragment.NotificationPermissionFragment;
import in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentV3;
import in.swiggy.android.nux.loginsignup.sharedlogin.SharedLoginOnboardingFragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.nux.loginsignup.ui.username.SignUpFragmentV3;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.payment.PaymentSource;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.receiver.AppUpdateBroadcastReceiver;
import in.swiggy.android.reels.activity.ReelsActivity;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.feature.chathead.api.IChatApi;
import in.swiggy.android.tejas.feature.giftreveal.postsignup.IGiftRevealPostSignupApi;
import in.swiggy.android.tejas.feature.giftreveal.reward.IGiftRevealRewardApi;
import in.swiggy.android.tejas.feature.launch.prelaunch.IPreLaunchAPI;
import in.swiggy.android.tejas.feature.otprequest.api.IRequestOtpApi;
import in.swiggy.android.tejas.payment.IDashPaymentApi;
import in.swiggy.android.tejas.payment.IPaymentApi;
import in.swiggy.android.tejas.payment.IPaymentV2Api;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class l3 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39880a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f39882d;

    public /* synthetic */ l3(w1 w1Var, dagger.android.b bVar, int i2, int i3) {
        this.f39880a = i3;
        this.b = w1Var;
        this.f39882d = bVar;
        this.f39881c = i2;
    }

    private final Object a() {
        JSONArray jSONArray;
        int i2 = this.f39881c;
        int i3 = i2 / 100;
        if (i3 == 0) {
            return b();
        }
        int i4 = 1;
        if (i3 != 1) {
            defpackage.e.d(i2);
            return null;
        }
        m3 m3Var = (m3) this.f39882d;
        int i5 = 0;
        w1 w1Var = this.b;
        switch (i2) {
            case 100:
                return da.a((fa) w1Var.r8.get());
            case 101:
                return new in.swiggy.android.discovery.datamanager.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 102:
                return new in.swiggy.android.aggregate.seeders.a(new in.swiggy.android.tejas.feature.listing.error.a(), (Map) m3Var.Q2.get());
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                return da.d((fa) w1Var.r8.get());
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) m3Var.f39975c.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                w1 w1Var2 = m3Var.f39975c;
                in.swiggy.android.launchApi.aggregated.e eVarP = in.swiggy.android.launchApi.aggregated.b.p((Retrofit) w1Var2.Z2.get());
                in.swiggy.android.launchApi.aggregated.f fVarN = in.swiggy.android.food.pageviewmodels.a0.n((Retrofit) w1Var2.k2.get());
                in.swiggy.android.launchApi.aggregated.transformers.error.a aVar = new in.swiggy.android.launchApi.aggregated.transformers.error.a();
                int i6 = 2;
                in.swiggy.android.accounts.order.c cVar = new in.swiggy.android.accounts.order.c(new in.swiggy.android.launchApi.aggregated.transformers.abuse.a(5), new in.swiggy.android.accounts.order.b(new in.swiggy.android.launchApi.aggregated.transformers.abuse.a(4), i6), i6);
                int i7 = 3;
                in.swiggy.android.launchApi.aggregated.c cVar2 = new in.swiggy.android.launchApi.aggregated.c(eVarP, fVarN, aVar, new in.swiggy.android.launchApi.aggregated.transformers.a(new in.swiggy.android.accounts.order.b(cVar, i7), new in.swiggy.android.accounts.order.b(new in.swiggy.android.launchApi.aggregated.transformers.abuse.a(i6), i4), new in.swiggy.android.launchApi.aggregated.transformers.abuse.a(i5), new in.swiggy.android.launchApi.aggregated.transformers.abuse.a(6), new in.swiggy.android.launchApi.aggregated.transformers.abuse.a(i4)), new in.swiggy.android.launchApi.aggregated.transformers.abuse.a(i7));
                w1 w1Var3 = m3Var.f39975c;
                return new in.swiggy.android.launchApi.aggregated.a(cVar2, new in.swiggy.android.imshoppinglist.databinding.f(ImmutableSet.q((in.swiggy.android.launchApi.a) w1Var3.R9.get(), (in.swiggy.android.launchApi.a) w1Var3.T9.get())), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                return new in.swiggy.android.track.v4.usecase.a(dagger.internal.b.a(w1Var.f40459d), dagger.internal.b.a(w1Var.f40463h), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                return new in.swiggy.android.tejas.feature.referee.b(new in.swiggy.android.tejas.feature.referee.repository.c(g.c((Retrofit) m3Var.f39975c.G3.get())));
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                return new in.swiggy.android.feature.launch.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 109:
                return new in.swiggy.android.payment.services.eligibility.f((in.swiggy.android.payment.services.eligibility.d) m3Var.j3.get(), (WeakReference) m3Var.X2.get(), (in.swiggy.android.payment.services.eligibility.d) m3Var.k3.get());
            case 110:
                return new in.swiggy.android.payment.services.eligibility.e((in.swiggy.android.payment.utility.juspay.b) m3Var.h3.get(), w1Var.z0(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.payment.services.interfaces.a) w1Var.V9.get(), (in.swiggy.android.payment.services.interfaces.a) w1Var.W9.get());
            case 111:
                in.swiggy.android.payment.utility.juspay.b bVar = new in.swiggy.android.payment.utility.juspay.b((WeakReference) m3Var.X2.get(), dagger.internal.b.a(m3Var.i3), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), w1Var.z0());
                w1 w1Var4 = m3Var.f39975c;
                bVar.w = (SharedPreferences) w1Var4.f40459d.get();
                bVar.x = w1Var4.e0();
                bVar.y = (in.swiggy.android.payment.utility.inappupi.a) w1Var4.a9.get();
                try {
                    SharedPreferences sharedPreferences = bVar.w;
                    if (sharedPreferences == null) {
                        Intrinsics.l("preferences");
                        throw null;
                    }
                    jSONArray = new JSONArray(sharedPreferences.getString("android_juspay_allowed_keys", "[\"action\",\"status\",\"errorCode\",\"event\",\"error\",\"clientId\",\"merchantId\",\"authType\",\"endUrls\",\"requestId\",\"isEligible\",\"isEmi\",\"emiTenure\",\"emiType\"]"));
                    bVar.A = jSONArray;
                    return bVar;
                } catch (Exception unused) {
                    jSONArray = new JSONArray();
                }
                break;
            case 112:
                AppCompatActivity appCompatActivity = (AppCompatActivity) m3Var.u2.get();
                appCompatActivity.getClass();
                return new WeakReference(appCompatActivity);
            case 113:
                return new in.swiggy.android.payment.utility.placeorder.f((in.swiggy.android.tejas.payment.manager.c) m3Var.d3.get(), (in.swiggy.android.tejas.network.providers.d) m3Var.e3.get(), (io.reactivex.disposables.a) m3Var.f3.get(), (WeakReference) m3Var.X2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.payment.utility.paymentservice.service.a) m3Var.g3.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.payment.utility.juspay.b) m3Var.h3.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                Retrofit retrofit = (Retrofit) w1Var.Z8.get();
                in.swiggy.android.tejas.s sVar = in.swiggy.android.tejas.s.INSTANCE;
                sVar.getClass();
                retrofit.getClass();
                Object objCreate = retrofit.create(IPaymentV2Api.class);
                objCreate.getClass();
                IPaymentV2Api iPaymentV2Api = (IPaymentV2Api) objCreate;
                Retrofit retrofit3 = (Retrofit) w1Var.W.get();
                sVar.getClass();
                retrofit3.getClass();
                Object objCreate2 = retrofit3.create(IPaymentApi.class);
                objCreate2.getClass();
                IDashPaymentApi iDashPaymentApi = (IDashPaymentApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.c6.get(), IDashPaymentApi.class);
                sVar.getClass();
                return new in.swiggy.android.tejas.payment.manager.c((IPaymentApi) objCreate2, iPaymentV2Api, iDashPaymentApi, new in.swiggy.android.tejas.api.d(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.b3.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.c3.get());
            case 115:
                return new in.swiggy.android.tejas.mock.a((Context) m3Var.f39975c.f40460e.f27364a);
            case 116:
                return new in.swiggy.android.tejas.payment.transformer.c((in.swiggy.android.tejas.commons.transformers.c) m3Var.a3.get());
            case 117:
                in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) m3Var.Z2.get();
                cVar3.getClass();
                return new in.swiggy.android.tejas.payment.transformer.b(cVar3);
            case 118:
                return new in.swiggy.android.tejas.payment.transformer.a();
            case 119:
                return new in.swiggy.android.tejas.transformer.a();
            case 120:
                WeakReference weakReference = (WeakReference) m3Var.X2.get();
                in.swiggy.android.commons.utils.a aVar2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.apps.swiggy.a aVar3 = new in.swiggy.android.apps.swiggy.a(10);
                weakReference.getClass();
                aVar2.getClass();
                return new in.swiggy.android.tejas.network.providers.d(new in.swiggy.android.payment.dagger.a(weakReference, aVar2, aVar3));
            case 121:
                return new io.reactivex.disposables.a();
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                in.swiggy.android.payment.utility.paymentservice.b bVar2 = new in.swiggy.android.payment.utility.paymentservice.b();
                bVar2.f61800a = PaymentSource.REGULAR;
                return bVar2;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                return new in.swiggy.android.payment.services.eligibility.g((in.swiggy.android.payment.utility.juspay.b) m3Var.h3.get(), w1Var.z0(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.payment.utility.inappupi.a) w1Var.a9.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 124:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) m3Var.f39975c.G3.get())));
            case 125:
                return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 126:
                return new in.swiggy.grouporder.data.usecase.b((in.swiggy.grouporder.data.repository.a) w1Var.v3.get());
            case 127:
                return in.swiggy.android.tejas.feature.trackv3.b.k((SharedPreferences) w1Var.f40459d.get());
            case 128:
                in.swiggy.android.discovery.utils.cache.i iVarC = in.swiggy.android.dagger.appanalytics.b.c((in.swiggy.android.mndutils.f) w1Var.ga.get(), (in.swiggy.android.mndutils.e) m3Var.X1.get(), (in.swiggy.android.mndutils.g) w1Var.ha.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.tejas.feature.discovery.homev2.d) w1Var.ia.get());
                in.swiggy.android.discovery.utils.cache.e.y(iVarC, (in.swiggy.android.mndutils.locationintelligence.a) m3Var.f39975c.I9.get());
                return iVarC;
            case 129:
                return new in.swiggy.android.mvvm.home.b(dagger.internal.b.a(w1Var.ja), dagger.internal.b.a(w1Var.N), dagger.internal.b.a(w1Var.f40459d), (io.reactivex.processors.a) w1Var.s8.get());
            case 130:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 131:
                return new in.swiggy.android.feature.dineout.loyalty.e();
            case 132:
                return new in.swiggy.android.services.devicedetails.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), w1Var.s0());
            case 133:
                com.moengage.core.internal.repository.e eVar = m3Var.b;
                return new in.swiggy.android.commonsui.rv.b();
            case 134:
                return new in.swiggy.android.dataencryption.userdetails.a(dagger.internal.b.a(w1Var.P));
            case 135:
                return new in.swiggy.android.mvvm.home.j1(dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(w1Var.f40459d));
            case 136:
                return new in.swiggy.android.networkutils.c((in.swiggy.android.commonsFeature.b) m3Var.z3.get(), (in.swiggy.android.tejas.network.b) w1Var.f6.get());
            case 137:
                return new in.swiggy.android.mvvm.home.services.j(m3Var.f39974a, dagger.internal.b.a(m3Var.B3), dagger.internal.b.a(m3Var.C3), dagger.internal.b.a(w1Var.Q2), dagger.internal.b.a(w1Var.V2), dagger.internal.b.a(w1Var.Y7), dagger.internal.b.a(w1Var.J6), dagger.internal.b.a(w1Var.U7), dagger.internal.b.a(w1Var.U2), dagger.internal.b.a(w1Var.f40459d), (in.swiggy.android.splashcommon.b) m3Var.C1.get(), dagger.internal.b.a(w1Var.f40463h));
            case 138:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.d((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 139:
                return new in.swiggy.android.discovery.backToTop.b((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 140:
                com.moengage.core.internal.repository.e eVar2 = m3Var.b;
                return new in.swiggy.android.commonsui.rv.c();
            case 141:
                m3Var.getClass();
                return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.o()), m3Var.b(), (IFeatureFlags) w1Var.f40463h.get());
            case 142:
                return new in.swiggy.android.feature.landing.c();
            case 143:
                dagger.internal.e eVar3 = m3Var.u2;
                w1 w1Var5 = m3Var.f39975c;
                in.swiggy.android.mvvm.home.services.o oVar = new in.swiggy.android.mvvm.home.services.o((AppCompatActivity) eVar3.get(), (in.swiggy.android.mvvm.home.services.j) m3Var.D3.get(), dagger.internal.b.a(m3Var.H3), (in.swiggy.android.fragmentservices.impl.d) m3Var.I3.get());
                oVar.f57677e = dagger.internal.b.a(m3Var.J3);
                oVar.f57678f = dagger.internal.b.a(w1Var5.Z);
                oVar.f57679g = dagger.internal.b.a(w1Var5.j3);
                oVar.f57680h = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                oVar.f57681i = w1Var5.y();
                oVar.f57682j = ImmutableMap.l("buydeal", new in.swiggy.android.docamerapaybill.navigation.a(1), "pay", new in.swiggy.android.docamerapaybill.navigation.a(0));
                oVar.f57683k = (in.swiggy.android.analytics.impl.a) w1Var5.Q.get();
                oVar.f57684l = (in.swiggy.android.commonapp.helper.a) w1Var5.F5.get();
                oVar.f57685m = (in.swiggy.android.splashcommon.b) m3Var.C1.get();
                oVar.n = (in.swiggy.android.differentialapps.b) w1Var5.s.get();
                oVar.o = dagger.internal.b.a(w1Var5.U1);
                oVar.p = (in.swiggy.android.deeplink.interfaces.b) w1Var5.U2.get();
                dagger.internal.b.a(w1Var5.H5);
                oVar.q = new in.swiggy.android.apps.swiggy.a(9);
                oVar.r = (in.swiggy.android.commoninterfaces.d) w1Var5.f40461f.get();
                oVar.s = dagger.internal.b.a(w1Var5.v);
                dagger.internal.b.a(w1Var5.x1);
                oVar.t = (in.swiggy.android.commonapp.worker.a) w1Var5.T1.get();
                oVar.u = (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get();
                oVar.v = (io.reactivex.processors.a) w1Var5.M.get();
                oVar.w = dagger.internal.b.a(w1Var5.e1);
                oVar.x = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                oVar.y = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                oVar.z = dagger.internal.b.a(m3Var.K3);
                oVar.A = dagger.internal.b.a(w1Var5.I9);
                oVar.B = dagger.internal.b.a(w1Var5.K5);
                dagger.internal.b.a(w1Var5.ra);
                oVar.C = dagger.internal.b.a(w1Var5.q9);
                oVar.D = dagger.internal.b.a(w1Var5.K8);
                oVar.E = (in.swiggy.android.apputils.bottombar.c) w1Var5.O2.get();
                oVar.F = dagger.internal.b.a(w1Var5.F);
                dagger.internal.b.a(w1Var5.s7);
                oVar.G = dagger.internal.b.a(w1Var5.F3);
                oVar.H = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                oVar.I = dagger.internal.b.a(w1Var5.V2);
                oVar.J = dagger.internal.b.a(m3Var.W2);
                dagger.internal.b.a(m3Var.U1);
                oVar.K = dagger.internal.b.a(w1Var5.Y7);
                oVar.L = dagger.internal.b.a(w1Var5.Q2);
                oVar.M = dagger.internal.b.a(m3Var.i3);
                oVar.N = (LocationManager) w1Var5.g1.get();
                oVar.O = dagger.internal.b.a(m3Var.L3);
                oVar.P = dagger.internal.b.a(w1Var5.u3);
                oVar.Q = dagger.internal.b.a(w1Var5.f40463h);
                oVar.R = dagger.internal.b.a(w1Var5.J6);
                oVar.S = (SharedPreferences) w1Var5.f40459d.get();
                oVar.T = dagger.internal.b.a(w1Var5.R2);
                dagger.internal.b.a(w1Var5.U7);
                oVar.U = (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get();
                oVar.V = dagger.internal.b.a(w1Var5.b9);
                oVar.W = dagger.internal.b.a(w1Var5.R7);
                oVar.X = dagger.internal.b.a(w1Var5.t8);
                oVar.Y = dagger.internal.b.a(w1Var5.N2);
                oVar.Z = new in.swiggy.android.discovery.utils.k((IFeatureFlags) w1Var5.f40463h.get());
                oVar.c0 = dagger.internal.b.a(w1Var5.d9);
                oVar.p0 = dagger.internal.b.a(w1Var5.ta);
                oVar.A0 = (in.swiggy.android.donetwork.repositories.a) w1Var5.ua.get();
                oVar.C0 = (in.swiggy.android.donetwork.repositories.b) w1Var5.va.get();
                oVar.c1 = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                return oVar;
            case 144:
                return in.swiggy.android.analytics_sdk.b.p((in.swiggy.android.commonsFeature.b) m3Var.z3.get(), (in.swiggy.android.tejas.network.b) w1Var.f6.get());
            case 145:
                return new in.swiggy.android.splashrevamped.b(dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(w1Var.f40463h), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 146:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.a((in.swiggy.android.discovery.timetracker.a) w1Var.oa.get(), (in.swiggy.android.discovery.trackers.b) w1Var.pa.get(), (in.swiggy.android.discovery.trackers.a) w1Var.qa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get());
            case 147:
                in.swiggy.android.navigation.a aVar4 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var6 = m3Var.f39975c;
                aVar4.o = dagger.internal.b.a(w1Var6.V2);
                aVar4.p = (io.reactivex.processors.a) w1Var6.M.get();
                return aVar4;
            case 148:
                return in.swiggy.android.dagger.appanalytics.b.e((in.swiggy.android.navigation.a) m3Var.L3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 149:
                return in.swiggy.android.dagger.appanalytics.b.l((in.swiggy.android.navigation.a) m3Var.L3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 150:
                return in.swiggy.android.dagger.gifting.a.i((in.swiggy.android.navigation.a) m3Var.L3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 151:
                return new in.swiggy.android.dynamicwidget.a();
            case 152:
                return new in.swiggy.android.commonapp.providers.a((ICartServiceProvider) m3Var.w2.get());
            case 153:
                return Boolean.FALSE;
            case 154:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) m3Var.T3.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) m3Var.U3.get());
            case 155:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) m3Var.u2.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), i9.k(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 156:
                return i9.e((AppCompatActivity) m3Var.u2.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 157:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 158:
                return in.swiggy.android.dagger.appanalytics.b.j((AppCompatActivity) m3Var.u2.get(), (in.swiggy.android.giftingCart.d) m3Var.V3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) m3Var.b4.f27364a);
            case 159:
                return new in.swiggy.android.discovery.utils.k((IFeatureFlags) w1Var.f40463h.get());
            case 160:
                return k9.i((Retrofit) w1Var.Z2.get());
            case 161:
                return in.swiggy.android.analytics_sdk.b.m((Retrofit) w1Var.Z2.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    public Object b() {
        m3 m3Var = (m3) this.f39882d;
        int i2 = 12;
        int i3 = 18;
        int i4 = 20;
        int i5 = 19;
        int i6 = 17;
        int i7 = 4;
        int i8 = 9;
        int i9 = 10;
        int i10 = 8;
        int i11 = 0;
        int i12 = 2;
        int i13 = 3;
        int i14 = 1;
        w1 w1Var = this.b;
        int i15 = this.f39881c;
        switch (i15) {
            case 0:
                return new dagger.android.c(m3Var.i(), ImmutableMap.k());
            case 1:
                return new j3(w1Var, m3Var, 7);
            case 2:
                return new j3(w1Var, m3Var, 15);
            case 3:
                return new j3(w1Var, m3Var, 13);
            case 4:
                return new j3(w1Var, m3Var, 14);
            case 5:
                return new j3(w1Var, m3Var, 6);
            case 6:
                return new j3(w1Var, m3Var, 11);
            case 7:
                return new b1(w1Var, m3Var, i11);
            case 8:
                return new b1(w1Var, m3Var, 13);
            case 9:
                return new b1(w1Var, m3Var, i13);
            case 10:
                return new j3(w1Var, m3Var, 16);
            case 11:
                return new b1(w1Var, m3Var, i6);
            case 12:
                return new j3(w1Var, m3Var, i12);
            case 13:
                return new b1(w1Var, m3Var, 7);
            case 14:
                return new j3(w1Var, m3Var, 5);
            case 15:
                return new b1(w1Var, m3Var, 22);
            case 16:
                return new b1(w1Var, m3Var, i7);
            case 17:
                return new b1(w1Var, m3Var, 15);
            case 18:
                return new b1(w1Var, m3Var, 27);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new b1(w1Var, m3Var, 14);
            case 20:
                return new b1(w1Var, m3Var, i8);
            case 21:
                return new b1(w1Var, m3Var, 11);
            case 22:
                return new b1(w1Var, m3Var, i2);
            case 23:
                return new b1(w1Var, m3Var, i9);
            case 24:
                return new j3(w1Var, m3Var, i14);
            case 25:
                return new b1(w1Var, m3Var, i10);
            case 26:
                return new b1(w1Var, m3Var, 21);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new b1(w1Var, m3Var, 24);
            case 28:
                return new b1(w1Var, m3Var, i4);
            case 29:
                return new b1(w1Var, m3Var, i14);
            case 30:
                return new b1(w1Var, m3Var, 5);
            case 31:
                return new j3(w1Var, m3Var, i11);
            case 32:
                return new b1(w1Var, m3Var, i5);
            case 33:
                return new j3(w1Var, m3Var, i13);
            case 34:
                return new j3(w1Var, m3Var, i8);
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new j3(w1Var, m3Var, i10);
            case 36:
                return new b1(w1Var, m3Var, i3);
            case 37:
                return new b1(w1Var, m3Var, 6);
            case 38:
                return new b1(w1Var, m3Var, 16);
            case 39:
                return new j3(w1Var, m3Var, i2);
            case 40:
                return new j3(w1Var, m3Var, i9);
            case RequestError.NO_DEV_KEY /* 41 */:
                return new b1(w1Var, m3Var, i12);
            case 42:
                return new j3(w1Var, m3Var, i3);
            case 43:
                return new j3(w1Var, m3Var, i4);
            case 44:
                return new j3(w1Var, m3Var, i5);
            case 45:
                return new j3(w1Var, m3Var, i6);
            case 46:
                return new h3();
            case 47:
                return new b1(w1Var, m3Var, 25);
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new b1(w1Var, m3Var, 29);
            case 49:
                return new b1(w1Var, m3Var, 28);
            case 50:
                return new b1(w1Var, m3Var, 26);
            case 51:
                return new b1(w1Var, m3Var, 23);
            case 52:
                return new j3(w1Var, m3Var, i7);
            case 53:
                w1 w1Var2 = m3Var.f39975c;
                w1 w1Var3 = m3Var.f39975c;
                in.swiggy.android.nux.utils.c cVar = new in.swiggy.android.nux.utils.c((Application) w1Var2.f40460e.f27364a, dagger.internal.b.a(w1Var2.f40459d), dagger.internal.b.a(w1Var2.f40463h), dagger.internal.b.a(w1Var2.f40465j));
                Application application = (Application) w1Var3.f40460e.f27364a;
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var3.f40459d.get();
                application.getClass();
                sharedPreferences.getClass();
                androidx.work.impl.model.c cVar2 = new androidx.work.impl.model.c();
                cVar2.f12620a = application;
                cVar2.b = sharedPreferences;
                in.swiggy.android.mvvm.home.viewmodel.w wVar = new in.swiggy.android.mvvm.home.viewmodel.w(cVar, cVar2, (Application) w1Var.f40460e.f27364a, dagger.internal.b.a(w1Var.B9), dagger.internal.b.a(w1Var.A9), dagger.internal.b.a(m3Var.c1), dagger.internal.b.a(m3Var.e1), dagger.internal.b.a(w1Var.q7), ImmutableSet.l((Collection) w1Var.f40462g.get()), dagger.internal.b.a(m3Var.y1), dagger.internal.b.a(m3Var.A1));
                wVar.B = dagger.internal.b.a(w1Var3.I5);
                wVar.C = new in.swiggy.android.apps.swiggy.a(i10);
                wVar.D = new in.swiggy.android.feature.bottombar.a();
                wVar.E = new in.swiggy.android.feature.bottombar.a();
                wVar.F = (in.swiggy.android.splashcommon.b) m3Var.C1.get();
                wVar.G = dagger.internal.b.a(w1Var3.C9);
                wVar.I = dagger.internal.b.a(w1Var3.G9);
                wVar.J = dagger.internal.b.a(w1Var3.O2);
                wVar.K = (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get();
                wVar.L = dagger.internal.b.a(w1Var3.Z);
                wVar.M = dagger.internal.b.a(w1Var3.N);
                wVar.N = dagger.internal.b.a(m3Var.T1);
                wVar.O = new in.swiggy.android.analytics.gtm.b(i9);
                wVar.P = new in.swiggy.android.analytics.gtm.b(i8);
                wVar.Q = dagger.internal.b.a(m3Var.V1);
                wVar.R = dagger.internal.b.a(m3Var.W1);
                wVar.S = dagger.internal.b.a(w1Var3.I9);
                wVar.T = dagger.internal.b.a(w1Var3.i9);
                wVar.U = (in.swiggy.android.commonapp.helper.a) w1Var3.F5.get();
                wVar.V = dagger.internal.b.a(w1Var3.J5);
                wVar.W = (in.swiggy.android.discovery.utils.cache.f) w1Var3.C8.get();
                wVar.X = dagger.internal.b.a(m3Var.Y1);
                wVar.Y = dagger.internal.b.a(w1Var3.W2);
                wVar.Z = dagger.internal.b.a(w1Var3.e2);
                wVar.c0 = dagger.internal.b.a(m3Var.f2);
                wVar.p0 = dagger.internal.b.a(m3Var.j2);
                wVar.A0 = dagger.internal.b.a(m3Var.l2);
                wVar.C0 = dagger.internal.b.a(w1Var3.k8);
                wVar.c1 = dagger.internal.b.a(w1Var3.I);
                wVar.g1 = dagger.internal.b.a(m3Var.m2);
                wVar.p1 = (in.swiggy.android.dodineoutwidgets.viewmodels.h) m3Var.p2.get();
                wVar.x1 = dagger.internal.b.a(m3Var.q2);
                wVar.y1 = dagger.internal.b.a(w1Var3.w6);
                wVar.A1 = dagger.internal.b.a(m3Var.r2);
                wVar.C1 = dagger.internal.b.a(w1Var3.K8);
                wVar.T1 = dagger.internal.b.a(m3Var.s2);
                wVar.U1 = dagger.internal.b.a(w1Var3.c0);
                wVar.V1 = dagger.internal.b.a(w1Var3.L9);
                wVar.W1 = dagger.internal.b.a(w1Var3.V2);
                wVar.X1 = dagger.internal.b.a(w1Var3.M5);
                wVar.Y1 = dagger.internal.b.a(m3Var.z2);
                wVar.Z1 = dagger.internal.b.a(m3Var.A2);
                wVar.a2 = dagger.internal.b.a(m3Var.B2);
                wVar.b2 = dagger.internal.b.a(m3Var.D2);
                wVar.c2 = dagger.internal.b.a(m3Var.E2);
                wVar.d2 = dagger.internal.b.a(m3Var.F2);
                wVar.e2 = dagger.internal.b.a(m3Var.G2);
                dagger.internal.b.a(w1Var3.H5);
                wVar.f2 = dagger.internal.b.a(m3Var.P2);
                wVar.g2 = dagger.internal.b.a(m3Var.R2);
                wVar.h2 = dagger.internal.b.a(m3Var.S2);
                wVar.i2 = dagger.internal.b.a(m3Var.T2);
                wVar.j2 = (in.swiggy.android.apputils.bottombar.d) w1Var3.Q2.get();
                wVar.k2 = (in.swiggy.android.utils.launcher.a) w1Var3.U9.get();
                wVar.l2 = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                wVar.n2 = dagger.internal.b.a(w1Var3.R9);
                wVar.o2 = dagger.internal.b.a(w1Var3.V6);
                wVar.p2 = dagger.internal.b.a(m3Var.U2);
                wVar.q2 = dagger.internal.b.a(w1Var3.f40467l);
                wVar.x2 = dagger.internal.b.a(m3Var.V2);
                in.swiggy.android.view.snowfall.d dVar = new in.swiggy.android.view.snowfall.d();
                dVar.f68330a = (IFeatureFlags) w1Var3.f40463h.get();
                dVar.b = (SharedPreferences) w1Var3.f40459d.get();
                dVar.f68331c = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                dVar.f68332d = (in.swiggy.android.apputils.bottombar.d) w1Var3.Q2.get();
                wVar.E2 = dVar;
                wVar.F2 = dagger.internal.b.a(m3Var.W2);
                dagger.internal.b.a(w1Var3.s7);
                wVar.G2 = dagger.internal.b.a(w1Var3.V9);
                wVar.H2 = dagger.internal.b.a(w1Var3.W9);
                wVar.I2 = dagger.internal.b.a(w1Var3.a9);
                wVar.J2 = dagger.internal.b.a(m3Var.l3);
                wVar.K2 = dagger.internal.b.a(w1Var3.N8);
                wVar.L2 = (in.swiggy.android.overlay.handler.b) w1Var3.J6.get();
                wVar.M2 = new in.swiggy.android.feature.home.bookinghud.j(dagger.internal.b.a(w1Var3.V2), (in.swiggy.android.deeplink.interfaces.b) w1Var3.U2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                wVar.N2 = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                wVar.O2 = dagger.internal.b.a(w1Var3.A7);
                wVar.P2 = dagger.internal.b.a(w1Var3.C7);
                wVar.Q2 = dagger.internal.b.a(w1Var3.d2);
                wVar.R2 = dagger.internal.b.a(m3Var.m3);
                wVar.S2 = dagger.internal.b.a(w1Var3.H3);
                wVar.T2 = dagger.internal.b.a(w1Var3.K7);
                wVar.U2 = dagger.internal.b.a(w1Var3.L7);
                wVar.V2 = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                wVar.W2 = dagger.internal.b.a(w1Var3.X9);
                wVar.X2 = dagger.internal.b.a(w1Var3.w3);
                wVar.Y2 = dagger.internal.b.a(m3Var.n3);
                wVar.Z2 = dagger.internal.b.a(m3Var.o3);
                wVar.a3 = dagger.internal.b.a(w1Var3.l8);
                dagger.internal.b.a(w1Var3.l6);
                wVar.b3 = dagger.internal.b.a(w1Var3.m6);
                wVar.c3 = dagger.internal.b.a(w1Var3.n6);
                wVar.d3 = dagger.internal.b.a(w1Var3.Y9);
                wVar.e3 = dagger.internal.b.a(w1Var3.Z9);
                wVar.f3 = dagger.internal.b.a(w1Var3.ca);
                wVar.o3 = dagger.internal.b.a(w1Var3.v9);
                wVar.p3 = (in.swiggy.android.systemcheck.g) w1Var3.q8.get();
                wVar.q3 = in.swiggy.android.config.e.m();
                wVar.r3 = (in.swiggy.android.differentialapps.b) w1Var3.s.get();
                wVar.s3 = (in.swiggy.android.commoninterfaces.d) w1Var3.f40461f.get();
                wVar.F4 = dagger.internal.b.a(w1Var3.Y7);
                wVar.G4 = dagger.internal.b.a(m3Var.w2);
                wVar.H4 = dagger.internal.b.a(w1Var3.A0);
                wVar.I4 = dagger.internal.b.a(w1Var3.fa);
                wVar.J4 = dagger.internal.b.a(w1Var3.Y1);
                wVar.K4 = dagger.internal.b.a(w1Var3.f40464i);
                wVar.L4 = (SharedPreferences) w1Var3.f40459d.get();
                wVar.M4 = dagger.internal.b.a(m3Var.p3);
                wVar.N4 = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                wVar.O4 = dagger.internal.b.a(w1Var3.Q);
                wVar.P4 = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                wVar.Q4 = dagger.internal.b.a(w1Var3.v);
                wVar.R4 = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                wVar.S4 = dagger.internal.b.a(m3Var.o2);
                wVar.T4 = dagger.internal.b.a(m3Var.q3);
                wVar.U4 = (in.swiggy.android.mndutils.f) w1Var3.ga.get();
                wVar.V4 = (in.swiggy.android.commoninterfaces.l) w1Var3.e1.get();
                wVar.W4 = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                wVar.X4 = (IFeatureFlags) w1Var3.f40463h.get();
                wVar.Y4 = (in.swiggy.android.swiggyats.a) w1Var3.R7.get();
                wVar.Z4 = dagger.internal.b.a(w1Var3.u9);
                dagger.internal.b.a(w1Var3.A1);
                wVar.a5 = dagger.internal.b.a(w1Var3.t8);
                wVar.b5 = (in.swiggy.android.mxn.launch.a) w1Var3.S7.get();
                wVar.c5 = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var3.y1.get();
                wVar.d5 = (in.swiggy.android.repositories.saveablecontexts.g) w1Var3.m3.get();
                wVar.e5 = dagger.internal.b.a(w1Var3.p1);
                wVar.f5 = dagger.internal.b.a(m3Var.r3);
                wVar.g5 = (in.swiggy.android.deeplink.interfaces.b) w1Var3.U2.get();
                wVar.h5 = dagger.internal.b.a(m3Var.a2);
                wVar.i5 = dagger.internal.b.a(w1Var3.la);
                wVar.j5 = dagger.internal.b.a(w1Var3.p3);
                dagger.internal.b.a(w1Var3.v8);
                return wVar;
            case 54:
                in.swiggy.android.overlays.c cVar3 = (in.swiggy.android.overlays.c) w1Var.A9.get();
                cVar3.getClass();
                return new in.swiggy.android.overlays.groupOrderCrouton.store.b(cVar3);
            case 55:
                in.swiggy.android.overlays.c cVar4 = (in.swiggy.android.overlays.c) w1Var.A9.get();
                cVar4.getClass();
                return new in.swiggy.android.overlays.groupOrderCrouton.store.e(cVar4);
            case 56:
                return in.swiggy.android.tejas.dinersone.feature.dineout.a.c(dagger.internal.b.a(m3Var.g1), dagger.internal.b.a(m3Var.p1), dagger.internal.b.a(m3Var.x1), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 57:
                return new in.swiggy.android.utils.appupdates.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get(), 1);
            case 58:
                return new in.swiggy.android.utils.appupdates.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get(), 0);
            case 59:
                return new in.swiggy.android.utils.appupdates.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get(), 2);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.splashrevamped.helper.d((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (Context) w1Var.f40460e.f27364a, (in.swiggy.android.differentialapps.b) w1Var.s.get(), in.swiggy.android.analytics_sdk.b.u());
            case 61:
                return new in.swiggy.android.splashcommon.b(dagger.internal.b.a(w1Var.s));
            case 62:
                return new in.swiggy.android.utils.croutons.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                in.swiggy.android.feature.home.helpers.c cVarG = in.swiggy.android.discovery.utils.cache.k.g();
                w1 w1Var4 = m3Var.f39975c;
                in.swiggy.android.discovery.utils.cache.e.E(cVarG, new in.swiggy.android.tejas.feature.locationbased.f(in.swiggy.android.launchApi.aggregated.b.u((Retrofit) w1Var4.k2.get()), new in.swiggy.android.tejas.feature.locationbased.g(new in.swiggy.android.tejas.feature.locationbased.e(new in.swiggy.android.tejas.feature.locationbased.dash.c(), new in.swiggy.android.tejas.feature.locationbased.select.network.f(in.swiggy.android.config.e.k())))));
                in.swiggy.android.discovery.utils.cache.e.g(cVarG, (io.reactivex.processors.a) w1Var4.H9.get());
                in.swiggy.android.discovery.utils.cache.e.N(cVarG, (SharedPreferences) w1Var4.f40459d.get());
                in.swiggy.android.discovery.utils.cache.e.x(cVarG, (in.swiggy.koordinates.compass.core.b) w1Var4.v.get());
                in.swiggy.android.discovery.utils.cache.e.n(cVarG, (in.swiggy.android.analytics.firebase.b) w1Var4.L.get());
                in.swiggy.android.discovery.utils.cache.e.C(cVarG, (in.swiggy.android.analytics.impl.a) w1Var4.Q.get());
                in.swiggy.android.discovery.utils.cache.e.Q(cVarG, (in.swiggy.android.feature.splash.a) m3Var.U1.get());
                in.swiggy.android.discovery.utils.cache.e.I(cVarG, (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get());
                in.swiggy.android.discovery.utils.cache.e.R(cVarG, (in.swiggy.android.apputils.c0) w1Var4.s3.get());
                return cVarG;
            case 64:
                in.swiggy.android.feature.splash.a aVarD = in.swiggy.android.feature.collection.module.a.d((SharedPreferences) w1Var.f40459d.get());
                return aVarD;
            case 65:
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar.getClass();
                return new in.swiggy.android.utils.croutons.b(aVar);
            case 66:
                in.swiggy.android.discovery.utils.cache.d dVarB = in.swiggy.android.dagger.appanalytics.b.b((in.swiggy.android.discovery.utils.cache.f) w1Var.C8.get(), (in.swiggy.android.mndutils.e) m3Var.X1.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get(), (in.swiggy.android.discovery.utils.cache.n) w1Var.W2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), dagger.internal.b.a(w1Var.s3), dagger.internal.b.a(w1Var.e2));
                in.swiggy.android.discovery.utils.cache.e.q(dVarB, (in.swiggy.android.tejas.feature.discovery.food.d) m3Var.f39975c.J9.get());
                return dVarB;
            case 67:
                return new in.swiggy.android.mndutils.e((SharedPreferences) w1Var.f40459d.get());
            case 68:
                in.swiggy.android.discovery.utils.cache.j jVarB = in.swiggy.android.discovery.utils.cache.k.b(dagger.internal.b.a(m3Var.X1), dagger.internal.b.a(m3Var.Z1), dagger.internal.b.a(m3Var.a2), dagger.internal.b.a(m3Var.d2), dagger.internal.b.a(w1Var.s3));
                in.swiggy.android.discovery.utils.cache.e.u(jVarB, (in.swiggy.android.instamart.store.d) m3Var.e2.get());
                return jVarB;
            case 69:
                return new in.swiggy.android.instamart.utils.f();
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.instamart.store.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get());
            case 71:
                return new in.swiggy.android.instamart.repository.e(w1Var.G(), m3Var.h(), (in.swiggy.android.tejas.api.c) m3Var.c2.get(), m3Var.g(), new in.swiggy.android.dodigitalmenu.transformers.c(i13), (IFeatureFlags) w1Var.f40463h.get());
            case 72:
                return da.b((fa) w1Var.r8.get());
            case 73:
                return i9.h((fa) w1Var.r8.get());
            case 74:
                return new in.swiggy.android.instamart.store.d(w1Var.G(), (in.swiggy.android.instamart.store.f) m3Var.a2.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 75:
                return new in.swiggy.android.discovery.utils.cache.b((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.dosceneshome.repository.a) m3Var.i2.get(), dagger.internal.b.a(w1Var.Z), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(w1Var.W2), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(w1Var.s3));
            case 76:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(i14), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 77:
                return i9.j((fa) w1Var.r8.get());
            case 78:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 79:
                return new in.swiggy.android.discovery.utils.cache.h((IFeatureFlags) w1Var.f40463h.get(), m3Var.d(), dagger.internal.b.a(w1Var.v), (in.swiggy.android.discovery.utils.cache.n) w1Var.W2.get(), dagger.internal.b.a(w1Var.s3));
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return g.f((fa) w1Var.r8.get());
            case 81:
                return new in.swiggy.android.tejas.feature.moneta.a(in.swiggy.android.launchApi.aggregated.b.w((Retrofit) w1Var.R5.get()));
            case 82:
                in.swiggy.android.dodineoutwidgets.viewmodels.h hVar = new in.swiggy.android.dodineoutwidgets.viewmodels.h(dagger.internal.b.a(w1Var.f40459d), dagger.internal.b.a(w1Var.N), dagger.internal.b.a(w1Var.f40463h));
                hVar.f46793d = dagger.internal.b.a(m3Var.o2);
                w1 w1Var5 = m3Var.f39975c;
                hVar.f46794e = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                hVar.f46795f = dagger.internal.b.a(w1Var5.o);
                hVar.f46796g = dagger.internal.b.a(w1Var5.v9);
                return hVar;
            case 83:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get());
            case 84:
                HomeActivity homeActivity = m3Var.f39974a;
                homeActivity.getClass();
                in.swiggy.android.discovery.navigation.b bVar = (in.swiggy.android.discovery.navigation.b) homeActivity.v1().D2.getF87262a();
                com.facebook.appevents.internal.e.i(bVar);
                return bVar;
            case 85:
                return new in.swiggy.android.tejas.feature.feedback.a(w1Var.C());
            case 86:
                return new in.swiggy.android.ratingkit.a((SharedPreferences) w1Var.f40459d.get());
            case 87:
                m3Var.getClass();
                Retrofit retrofit = (Retrofit) m3Var.f39975c.U5.get();
                in.swiggy.android.tejas.a aVar2 = in.swiggy.android.tejas.a.INSTANCE;
                return new in.swiggy.android.chat.polling.a(new in.swiggy.android.tejas.feature.chathead.polling.b(new in.swiggy.android.tejas.coroutines.coroutinespolling.b(new in.swiggy.android.tejas.feature.chathead.d((IChatApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IChatApi.class)))));
            case 88:
                return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) m3Var.v2.get());
            case 89:
                return g.b((AppCompatActivity) m3Var.u2.get());
            case 90:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) m3Var.u2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) m3Var.x2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) m3Var.w2.get());
                w1 w1Var6 = m3Var.f39975c;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var6.X1.get();
                gVar.q = w1Var6.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var6.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var6.w3.get();
                return gVar;
            case 91:
                HomeActivity homeActivity2 = m3Var.f39974a;
                homeActivity2.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(homeActivity2);
            case 92:
                Retrofit retrofit3 = (Retrofit) m3Var.f39975c.G3.get();
                in.swiggy.android.tejas.feature.launch.prelaunch.b bVar2 = in.swiggy.android.tejas.feature.launch.prelaunch.b.INSTANCE;
                return new in.swiggy.android.tejas.feature.launch.prelaunch.c((IPreLaunchAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit3, IPreLaunchAPI.class));
            case 93:
                return in.swiggy.android.tejas.feature.trackv3.b.p(in.swiggy.android.launchApi.aggregated.b.y((Retrofit) w1Var.P9.get()));
            case 94:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a(m3Var.N2), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(m3Var.O2));
            case 95:
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(m3Var.k(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(m3Var.l(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(m3Var.l()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 96:
                return new in.swiggy.android.tejas.feature.listing.accessibility.transformers.a();
            case 97:
                return new DimensionTransformer();
            case 98:
                return new FontTransformer();
            case 99:
                return new in.swiggy.android.tejas.feature.home.transformers.e();
            default:
                defpackage.e.d(i15);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f39880a;
        int i3 = this.f39881c;
        w1 w1Var = this.b;
        dagger.android.b bVar = this.f39882d;
        switch (i2) {
            case 0:
                return a();
            case 1:
                e4 e4Var = (e4) bVar;
                switch (i3) {
                    case 0:
                        e4Var.getClass();
                        com.google.common.collect.n0 n0VarA = ImmutableMap.a(91);
                        w1 w1Var2 = e4Var.f39537a;
                        n0VarA.b(MultiVariantItemImageHalfCard.class, w1Var2.I3);
                        n0VarA.b(ChatBubbleService.class, w1Var2.J3);
                        n0VarA.b(ForgotPasswordOTPActivityV2.class, w1Var2.K3);
                        n0VarA.b(LoginActivity.class, w1Var2.L3);
                        n0VarA.b(AddressActivityV5.class, w1Var2.M3);
                        n0VarA.b(SearchLocationActivityV3.class, w1Var2.N3);
                        n0VarA.b(RequestAddressActivity.class, w1Var2.O3);
                        n0VarA.b(AddressFormActivityV2.class, w1Var2.P3);
                        n0VarA.b(OrderDetailsActivity.class, w1Var2.Q3);
                        n0VarA.b(SignUpActivityV2.class, w1Var2.R3);
                        n0VarA.b(SettingsActivity.class, w1Var2.S3);
                        n0VarA.b(LoginLimitErrorActivity.class, w1Var2.T3);
                        n0VarA.b(WebviewActivity.class, w1Var2.U3);
                        n0VarA.b(MultiChatActivity.class, w1Var2.V3);
                        n0VarA.b(DeepLinkActivity.class, w1Var2.W3);
                        n0VarA.b(ForceUpdateActivity.class, w1Var2.X3);
                        n0VarA.b(FullScreenVideoActivityV2.class, w1Var2.Y3);
                        n0VarA.b(AccountContainerActivity.class, w1Var2.Z3);
                        n0VarA.b(DynamicWidgetFragment.class, w1Var2.a4);
                        n0VarA.b(IndividualItemsBottomSheet.class, w1Var2.b4);
                        n0VarA.b(SystemCheckActivity.class, w1Var2.c4);
                        n0VarA.b(SettingsUpdateActivity.class, w1Var2.d4);
                        n0VarA.b(AddressActivityV2.class, w1Var2.e4);
                        n0VarA.b(EditReceiverDetailsFragment.class, w1Var2.f4);
                        n0VarA.b(PrintActivity.class, w1Var2.g4);
                        n0VarA.b(PrintDocumentActivity.class, w1Var2.h4);
                        n0VarA.b(RatingSampleHalfCardFragment.class, w1Var2.i4);
                        n0VarA.b(LoginActivityV2.class, w1Var2.j4);
                        n0VarA.b(SearchOnReorderActivity.class, w1Var2.k4);
                        n0VarA.b(FiltersActivityV3.class, w1Var2.l4);
                        n0VarA.b(ReelsActivity.class, w1Var2.m4);
                        n0VarA.b(HomeActivity.class, w1Var2.n4);
                        n0VarA.b(ViewCartLynxActivity.class, w1Var2.o4);
                        n0VarA.b(TrackOrderActivity.class, w1Var2.p4);
                        n0VarA.b(CombinedInventoryActivity.class, w1Var2.q4);
                        n0VarA.b(DineoutScenesActivity.class, w1Var2.r4);
                        n0VarA.b(InstamartRatingActivity.class, w1Var2.s4);
                        n0VarA.b(RatingActivity.class, w1Var2.t4);
                        n0VarA.b(DashActivity.class, w1Var2.u4);
                        n0VarA.b(FullScreenVideoActivity.class, w1Var2.v4);
                        n0VarA.b(FullScreenPortraitVideoActivity.class, w1Var2.w4);
                        n0VarA.b(IMLauncherActivity.class, w1Var2.x4);
                        n0VarA.b(LandingCollectionListingActivity.class, w1Var2.y4);
                        n0VarA.b(CollectionActivity.class, w1Var2.z4);
                        n0VarA.b(IrctcActivity.class, w1Var2.A4);
                        n0VarA.b(LynxActivity.class, w1Var2.B4);
                        n0VarA.b(LynxActivityTransparent.class, w1Var2.C4);
                        n0VarA.b(SearchActivity.class, w1Var2.D4);
                        n0VarA.b(SeoDeeplinkCoordinatorActivity.class, w1Var2.E4);
                        n0VarA.b(InstamartProductDescriptionActivity.class, w1Var2.F4);
                        n0VarA.b(MenuV2Activity.class, w1Var2.G4);
                        n0VarA.b(SuggesterActivity.class, w1Var2.H4);
                        n0VarA.b(FileStorageListingActivity.class, w1Var2.I4);
                        n0VarA.b(ScratchCardsActivity.class, w1Var2.J4);
                        n0VarA.b(UserPhoneNumberConsentActivity.class, w1Var2.K4);
                        n0VarA.b(ThemeDropPopupDialog.class, w1Var2.L4);
                        n0VarA.b(FtuePopupDialog.class, w1Var2.M4);
                        n0VarA.b(ReferralActivity.class, w1Var2.N4);
                        n0VarA.b(ReferralXMLActivity.class, w1Var2.O4);
                        n0VarA.b(ReferralSearchActivity.class, w1Var2.P4);
                        n0VarA.b(LatLngCorrectionActivity.class, w1Var2.Q4);
                        n0VarA.b(BookingCardListActivity.class, w1Var2.R4);
                        n0VarA.b(ShoppingListActivity.class, w1Var2.S4);
                        n0VarA.b(QuickOverlayActivity.class, w1Var2.T4);
                        n0VarA.b(IMPdpActivity.class, w1Var2.U4);
                        n0VarA.b(DataShareActivity.class, w1Var2.V4);
                        n0VarA.b(MiniOverlayWrapperActivity.class, w1Var2.W4);
                        n0VarA.b(ShoppingListSearchActivity.class, w1Var2.X4);
                        n0VarA.b(ShoppingListV2Activity.class, w1Var2.Y4);
                        n0VarA.b(ImReelsActivity.class, w1Var2.Z4);
                        n0VarA.b(ImBlockingLoaderActivity.class, w1Var2.a5);
                        n0VarA.b(ComposeHostActivity.class, w1Var2.b5);
                        n0VarA.b(InstamartPrintComposeHostActivity.class, w1Var2.c5);
                        n0VarA.b(DineoutMenuActivity.class, w1Var2.d5);
                        n0VarA.b(DineoutGalleryActivity.class, w1Var2.e5);
                        n0VarA.b(ChatBotScreenActivity.class, w1Var2.f5);
                        n0VarA.b(PayBillDineoutActivity.class, w1Var2.g5);
                        n0VarA.b(DineoutRestaurantDetailActivity.class, w1Var2.h5);
                        n0VarA.b(EventsDetailActivity.class, w1Var2.i5);
                        n0VarA.b(ContactPickerActivity.class, w1Var2.j5);
                        n0VarA.b(DoDigitalMenuActivity.class, w1Var2.k5);
                        n0VarA.b(AppUpdateBroadcastReceiver.class, w1Var2.l5);
                        n0VarA.b(ChatNotificationReplyReceiver.class, w1Var2.m5);
                        n0VarA.b(MenuSharedReceiver.class, w1Var2.n5);
                        n0VarA.b(PhoneNumberFragmentV3.class, e4Var.b);
                        n0VarA.b(OtpFragmentV3.class, e4Var.f39538c);
                        n0VarA.b(SignUpFragmentV3.class, e4Var.f39539d);
                        n0VarA.b(NotificationPermissionFragment.class, e4Var.f39540e);
                        n0VarA.b(GiftRevealFragment.class, e4Var.f39541f);
                        n0VarA.b(SharedLoginOnboardingFragment.class, e4Var.f39542g);
                        n0VarA.b(GiftIntrigueFragment.class, e4Var.f39543h);
                        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
                    case 1:
                        return new b3(w1Var, e4Var, 4);
                    case 2:
                        return new b3(w1Var, e4Var, 3);
                    case 3:
                        return new b3(w1Var, e4Var, 6);
                    case 4:
                        return new b3(w1Var, e4Var, 2);
                    case 5:
                        return new b3(w1Var, e4Var, 1);
                    case 6:
                        return new b3(w1Var, e4Var, 5);
                    case 7:
                        return new b3(w1Var, e4Var, 0);
                    case 8:
                        return new in.swiggy.android.tejas.feature.referee.b(new in.swiggy.android.tejas.feature.referee.repository.c(g.c((Retrofit) e4Var.f39537a.G3.get())));
                    case 9:
                        Retrofit retrofit = (Retrofit) e4Var.f39537a.G3.get();
                        in.swiggy.android.tejas.feature.giftreveal.reward.b.Companion.getClass();
                        retrofit.getClass();
                        IGiftRevealRewardApi iGiftRevealRewardApi = (IGiftRevealRewardApi) retrofit.create(IGiftRevealRewardApi.class);
                        com.facebook.appevents.internal.e.i(iGiftRevealRewardApi);
                        return new in.swiggy.android.tejas.feature.giftreveal.b(new in.swiggy.android.tejas.feature.giftreveal.reward.c(iGiftRevealRewardApi));
                    case 10:
                        Retrofit retrofit3 = (Retrofit) e4Var.f39537a.k2.get();
                        in.swiggy.android.tejas.feature.giftreveal.postsignup.b.Companion.getClass();
                        retrofit3.getClass();
                        IGiftRevealPostSignupApi iGiftRevealPostSignupApi = (IGiftRevealPostSignupApi) retrofit3.create(IGiftRevealPostSignupApi.class);
                        com.facebook.appevents.internal.e.i(iGiftRevealPostSignupApi);
                        return new in.swiggy.android.tejas.feature.giftreveal.a(new in.swiggy.android.tejas.feature.giftreveal.postsignup.c(iGiftRevealPostSignupApi));
                    case 11:
                        return new in.swiggy.android.tejas.feature.listing.accessibility.transformers.a();
                    case 12:
                        return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
                    case 13:
                        return g.f((fa) w1Var.r8.get());
                    case 14:
                        return new in.swiggy.android.commonapp.providers.b((in.swiggy.android.systemcheck.b) w1Var.C1.get());
                    case 15:
                        in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        w1 w1Var3 = e4Var.f39537a;
                        aVar.o = dagger.internal.b.a(w1Var3.V2);
                        aVar.p = (io.reactivex.processors.a) w1Var3.M.get();
                        return aVar;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
            default:
                w4 w4Var = (w4) bVar;
                switch (i3) {
                    case 0:
                        dagger.internal.e eVar = w4Var.f40495d;
                        w1 w1Var4 = w4Var.b;
                        in.swiggy.android.tejas.apiServices.f fVar = (in.swiggy.android.tejas.apiServices.f) eVar.get();
                        in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar2 = (in.swiggy.android.nux.loginsignup.analytics.loginsingup.a) w4Var.f40496e.get();
                        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                        Retrofit retrofit4 = (Retrofit) w1Var4.G3.get();
                        in.swiggy.android.tejas.feature.otprequest.di.a aVar3 = in.swiggy.android.tejas.feature.otprequest.di.b.Companion;
                        aVar3.getClass();
                        retrofit4.getClass();
                        IRequestOtpApi iRequestOtpApi = (IRequestOtpApi) retrofit4.create(IRequestOtpApi.class);
                        com.facebook.appevents.internal.e.i(iRequestOtpApi);
                        in.swiggy.android.tejas.feature.otprequest.usecase.c cVar = new in.swiggy.android.tejas.feature.otprequest.usecase.c(new in.swiggy.android.tejas.feature.otprequest.repository.b(iRequestOtpApi));
                        Retrofit retrofit5 = (Retrofit) w1Var4.G3.get();
                        aVar3.getClass();
                        retrofit5.getClass();
                        IRequestOtpApi iRequestOtpApi2 = (IRequestOtpApi) retrofit5.create(IRequestOtpApi.class);
                        com.facebook.appevents.internal.e.i(iRequestOtpApi2);
                        in.swiggy.android.tejas.feature.otprequest.usecase.d dVar = new in.swiggy.android.tejas.feature.otprequest.usecase.d(new in.swiggy.android.tejas.feature.otprequest.repository.b(iRequestOtpApi2));
                        in.swiggy.android.differentialapps.b bVar2 = (in.swiggy.android.differentialapps.b) w1Var4.s.get();
                        in.swiggy.android.commons.utils.a aVar4 = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                        dagger.a aVarA = dagger.internal.b.a(w1Var4.f40463h);
                        fVar.getClass();
                        aVar2.getClass();
                        kVar.getClass();
                        bVar2.getClass();
                        aVar4.getClass();
                        aVarA.getClass();
                        in.swiggy.android.nux.loginsignup.phonenumber.a aVar5 = new in.swiggy.android.nux.loginsignup.phonenumber.a(fVar, aVar2, kVar, cVar, dVar, bVar2, aVar4, aVarA, 1);
                        aVar5.f60791j = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                        aVar5.f60792k = (in.swiggy.android.compass.defaulting.d) w1Var4.x1.get();
                        aVar5.f60793l = (in.swiggy.android.fragmentservices.impl.e) w4Var.f40497f.get();
                        aVar5.f60794m = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                        aVar5.n = (SharedPreferences) w1Var4.f40459d.get();
                        aVar5.o = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
                        aVar5.p = (io.reactivex.processors.a) w1Var4.M.get();
                        aVar5.q = w1Var4.B();
                        aVar5.r = (in.swiggy.koordinates.compass.core.b) w1Var4.v.get();
                        aVar5.s = (SharedPreferences) w1Var4.f40459d.get();
                        aVar5.t = (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get();
                        aVar5.u = (in.swiggy.android.discovery.pageskeleton.request.b) w4Var.n.get();
                        aVar5.v = (in.swiggy.android.eventMigration.b) w1Var4.t8.get();
                        aVar5.w = (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get();
                        aVar5.x = (in.swiggy.android.tejas.feature.home.launchconfig.d) w4Var.o.get();
                        aVar5.y = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var4.l8.get();
                        aVar5.Y = (in.swiggy.android.commoninterfaces.l) w1Var4.e1.get();
                        in.swiggy.android.tejas.apiServices.f fVar2 = (in.swiggy.android.tejas.apiServices.f) w4Var.f40495d.get();
                        in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar6 = (in.swiggy.android.nux.loginsignup.analytics.loginsingup.a) w4Var.f40496e.get();
                        in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                        Retrofit retrofit6 = (Retrofit) w1Var4.G3.get();
                        aVar3.getClass();
                        retrofit6.getClass();
                        IRequestOtpApi iRequestOtpApi3 = (IRequestOtpApi) retrofit6.create(IRequestOtpApi.class);
                        com.facebook.appevents.internal.e.i(iRequestOtpApi3);
                        in.swiggy.android.tejas.feature.otprequest.usecase.c cVar2 = new in.swiggy.android.tejas.feature.otprequest.usecase.c(new in.swiggy.android.tejas.feature.otprequest.repository.b(iRequestOtpApi3));
                        Retrofit retrofit7 = (Retrofit) w1Var4.G3.get();
                        aVar3.getClass();
                        retrofit7.getClass();
                        IRequestOtpApi iRequestOtpApi4 = (IRequestOtpApi) retrofit7.create(IRequestOtpApi.class);
                        com.facebook.appevents.internal.e.i(iRequestOtpApi4);
                        in.swiggy.android.tejas.feature.otprequest.usecase.d dVar2 = new in.swiggy.android.tejas.feature.otprequest.usecase.d(new in.swiggy.android.tejas.feature.otprequest.repository.b(iRequestOtpApi4));
                        in.swiggy.android.differentialapps.b bVar3 = (in.swiggy.android.differentialapps.b) w1Var4.s.get();
                        in.swiggy.android.commons.utils.a aVar7 = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                        dagger.a aVarA2 = dagger.internal.b.a(w1Var4.f40463h);
                        fVar2.getClass();
                        aVar6.getClass();
                        kVar2.getClass();
                        bVar3.getClass();
                        aVar7.getClass();
                        aVarA2.getClass();
                        in.swiggy.android.nux.loginsignup.phonenumber.a aVar8 = new in.swiggy.android.nux.loginsignup.phonenumber.a(fVar2, aVar6, kVar2, cVar2, dVar2, bVar3, aVar7, aVarA2, 0);
                        aVar8.f60791j = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                        aVar8.f60792k = (in.swiggy.android.compass.defaulting.d) w1Var4.x1.get();
                        aVar8.f60793l = (in.swiggy.android.fragmentservices.impl.e) w4Var.f40497f.get();
                        aVar8.f60794m = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                        aVar8.n = (SharedPreferences) w1Var4.f40459d.get();
                        aVar8.o = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
                        aVar8.p = (io.reactivex.processors.a) w1Var4.M.get();
                        aVar8.q = w1Var4.B();
                        aVar8.r = (in.swiggy.koordinates.compass.core.b) w1Var4.v.get();
                        aVar8.s = (SharedPreferences) w1Var4.f40459d.get();
                        aVar8.t = (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get();
                        aVar8.u = (in.swiggy.android.discovery.pageskeleton.request.b) w4Var.n.get();
                        aVar8.v = (in.swiggy.android.eventMigration.b) w1Var4.t8.get();
                        aVar8.w = (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get();
                        aVar8.x = (in.swiggy.android.tejas.feature.home.launchconfig.d) w4Var.o.get();
                        aVar8.y = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var4.l8.get();
                        aVar8.Y = (in.swiggy.android.commoninterfaces.l) w1Var4.e1.get();
                        in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) w4Var.f40495d.get();
                        in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar9 = (in.swiggy.android.nux.loginsignup.analytics.loginsingup.a) w4Var.f40496e.get();
                        in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                        Retrofit retrofit8 = (Retrofit) w1Var4.G3.get();
                        aVar3.getClass();
                        retrofit8.getClass();
                        IRequestOtpApi iRequestOtpApi5 = (IRequestOtpApi) retrofit8.create(IRequestOtpApi.class);
                        com.facebook.appevents.internal.e.i(iRequestOtpApi5);
                        in.swiggy.android.tejas.feature.otprequest.usecase.c cVar3 = new in.swiggy.android.tejas.feature.otprequest.usecase.c(new in.swiggy.android.tejas.feature.otprequest.repository.b(iRequestOtpApi5));
                        Retrofit retrofit9 = (Retrofit) w1Var4.G3.get();
                        aVar3.getClass();
                        retrofit9.getClass();
                        IRequestOtpApi iRequestOtpApi6 = (IRequestOtpApi) retrofit9.create(IRequestOtpApi.class);
                        com.facebook.appevents.internal.e.i(iRequestOtpApi6);
                        in.swiggy.android.tejas.feature.otprequest.usecase.d dVar3 = new in.swiggy.android.tejas.feature.otprequest.usecase.d(new in.swiggy.android.tejas.feature.otprequest.repository.b(iRequestOtpApi6));
                        in.swiggy.android.differentialapps.b bVar4 = (in.swiggy.android.differentialapps.b) w1Var4.s.get();
                        in.swiggy.android.commons.utils.a aVar10 = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
                        dagger.a aVarA3 = dagger.internal.b.a(w1Var4.f40463h);
                        fVar3.getClass();
                        aVar9.getClass();
                        kVar3.getClass();
                        bVar4.getClass();
                        aVar10.getClass();
                        aVarA3.getClass();
                        in.swiggy.android.nux.loginsignup.phonenumber.p pVar = new in.swiggy.android.nux.loginsignup.phonenumber.p(fVar3, aVar9, kVar3, cVar3, dVar3, bVar4, aVar10, aVarA3);
                        pVar.f60791j = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                        pVar.f60792k = (in.swiggy.android.compass.defaulting.d) w1Var4.x1.get();
                        pVar.f60793l = (in.swiggy.android.fragmentservices.impl.e) w4Var.f40497f.get();
                        pVar.f60794m = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                        pVar.n = (SharedPreferences) w1Var4.f40459d.get();
                        pVar.o = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
                        pVar.p = (io.reactivex.processors.a) w1Var4.M.get();
                        pVar.q = w1Var4.B();
                        pVar.r = (in.swiggy.koordinates.compass.core.b) w1Var4.v.get();
                        pVar.s = (SharedPreferences) w1Var4.f40459d.get();
                        pVar.t = (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get();
                        pVar.u = (in.swiggy.android.discovery.pageskeleton.request.b) w4Var.n.get();
                        pVar.v = (in.swiggy.android.eventMigration.b) w1Var4.t8.get();
                        pVar.w = (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get();
                        pVar.x = (in.swiggy.android.tejas.feature.home.launchconfig.d) w4Var.o.get();
                        pVar.y = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var4.l8.get();
                        pVar.Y = (in.swiggy.android.commoninterfaces.l) w1Var4.e1.get();
                        in.swiggy.android.commons.utils.a aVar11 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                        aVar11.getClass();
                        in.swiggy.android.dependencyconfig.d dVar4 = (in.swiggy.android.dependencyconfig.d) aVar11;
                        if (com.bumptech.glide.d.c0(dVar4.a())) {
                            return aVar8;
                        }
                        return com.bumptech.glide.d.h0(dVar4.a()) ? pVar : aVar5;
                    case 1:
                        PhoneNumberFragmentV3 phoneNumberFragmentV3 = w4Var.f40493a;
                        in.swiggy.android.tejas.network.b bVar5 = (in.swiggy.android.tejas.network.b) w1Var.f6.get();
                        phoneNumberFragmentV3.getClass();
                        bVar5.getClass();
                        return new in.swiggy.android.networkutils.c(phoneNumberFragmentV3, bVar5);
                    case 2:
                        in.swiggy.android.analytics.interfaces.a aVar12 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        aVar12.getClass();
                        return new in.swiggy.android.nux.loginsignup.analytics.loginsingup.a(aVar12, in.swiggy.android.constants.h.a("PhoneNumberFragmentV3"));
                    case 3:
                        PhoneNumberFragmentV3 phoneNumberFragmentV4 = w4Var.f40493a;
                        in.swiggy.koordinates.compass.core.b bVar6 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                        LocationManager locationManager = (LocationManager) w1Var.g1.get();
                        in.swiggy.android.analytics.interfaces.a aVar13 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        phoneNumberFragmentV4.getClass();
                        bVar6.getClass();
                        locationManager.getClass();
                        aVar13.getClass();
                        return new in.swiggy.android.fragmentservices.impl.e(phoneNumberFragmentV4, bVar6, locationManager, aVar13);
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar14 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        aVar14.getClass();
                        return new in.swiggy.android.nux.loginsignup.analytics.locationpermission.a(aVar14, "onboarding-screen");
                    case 5:
                        return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a(w4Var.f40503l), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(w4Var.f40504m));
                    case 6:
                        w1 w1Var5 = w4Var.b;
                        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(new in.swiggy.android.tejas.feature.discovery.pageskeleton.c(in.swiggy.android.launchApi.aggregated.b.k((Retrofit) w1Var5.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(w4Var.b(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(w4Var.b()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                    case 7:
                        return new DimensionTransformer();
                    case 8:
                        return new FontTransformer();
                    case 9:
                        return new in.swiggy.android.tejas.feature.home.transformers.e();
                    case 10:
                        return da.a((fa) w1Var.r8.get());
                    case 11:
                        return new in.swiggy.android.discovery.datamanager.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case 12:
                        return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) w4Var.f40494c.f39537a.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
                    case 13:
                        in.swiggy.android.nux.onboarding.services.b bVar7 = (in.swiggy.android.nux.onboarding.services.b) w4Var.r.get();
                        bVar7.getClass();
                        return bVar7.f60894a;
                    case 14:
                        in.swiggy.android.nux.onboarding.services.c cVarA = g.a((Fragment) w4Var.q.get());
                        cVarA.b = new in.swiggy.android.apps.swiggy.a(13);
                        w1 w1Var6 = w4Var.b;
                        cVarA.f60896c = (SharedPreferences) w1Var6.f40459d.get();
                        cVarA.f60897d = new in.swiggy.android.worker.a();
                        cVarA.f60898e = (in.swiggy.android.navigation.a) w4Var.f40494c.o.get();
                        cVarA.f60899f = (in.swiggy.android.commons.ozone.a) w1Var6.M5.get();
                        cVarA.f60900g = dagger.internal.b.a(w1Var6.P);
                        cVarA.f60901h = dagger.internal.b.a(w1Var6.f40463h);
                        cVarA.f60902i = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var6.i9.get();
                        cVarA.f60904k = (io.reactivex.processors.a) w1Var6.s8.get();
                        return new in.swiggy.android.nux.onboarding.services.b(cVarA, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                    case 15:
                        PhoneNumberFragmentV3 phoneNumberFragmentV5 = w4Var.f40493a;
                        phoneNumberFragmentV5.getClass();
                        return phoneNumberFragmentV5;
                    case 16:
                        in.swiggy.android.nux.loginsignup.phonenumber.f fVar4 = new in.swiggy.android.nux.loginsignup.phonenumber.f(w4Var.f40493a);
                        return fVar4;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
        }
    }
}
