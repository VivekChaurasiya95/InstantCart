package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.appsflyer.attribution.RequestError;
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
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerScreen;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.deeplinks.resolver.WebLinkResolverV2;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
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
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.MiniMxnFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imOverlay.viewmodels.MiniMxnFragmentViewModel;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.egrigiouscart.EgregiousCartHalfCardFragment;
import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import in.swiggy.android.menupage.subpages.fasteroutletnudge.fragment.MenuFasterOutletNudgeFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.menupage.subpages.pockethero.PocketHeroOfferPopUpFragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;
import in.swiggy.android.print.FileUploadBottomSheetFragment;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.receiver.AppUpdateBroadcastReceiver;
import in.swiggy.android.reels.activity.ReelsActivity;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.searchresults.instamartoos.OutOfStockFragment;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.print.api.IPrintApi;
import in.swiggy.android.tejas.im.feature.IInstamartApi;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Optional;
import kotlin.Pair;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class f3 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39591a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.android.b f39592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.android.b f39594e;

    public /* synthetic */ f3(w1 w1Var, dagger.android.b bVar, dagger.android.b bVar2, int i2, int i3) {
        this.f39591a = i3;
        this.b = w1Var;
        this.f39592c = bVar;
        this.f39594e = bVar2;
        this.f39593d = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object a() {
        g3 g3Var = (g3) this.f39594e;
        int i2 = this.f39593d;
        int i3 = i2 / 100;
        int i4 = 1;
        w1 w1Var = this.b;
        if (i3 == 0) {
            m3 m3Var = (m3) this.f39592c;
            int i5 = 3;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            switch (i2) {
                case 0:
                    in.swiggy.android.feature.landing.viewmodel.u uVar = new in.swiggy.android.feature.landing.viewmodel.u((SharedPreferences) w1Var.f40459d.get(), w1Var.A(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), g3Var.t());
                    g3.c(g3Var, uVar);
                    return uVar;
                case 1:
                    return new in.swiggy.android.tejas.feature.relevance.b(g3Var.v(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
                case 2:
                    LandingCollectionFragment landingCollectionFragment = g3Var.f39642a;
                    landingCollectionFragment.getClass();
                    io.reactivex.disposables.a aVar = ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment.u1()).a2;
                    com.facebook.appevents.internal.e.i(aVar);
                    return aVar;
                case 3:
                    return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 4:
                    return new in.swiggy.android.viewmodelfactoryutils.l(g3Var.A(), g3Var.r(), w1Var.t(), (String) g3Var.f39652l.get());
                case 5:
                    in.swiggy.android.feature.listing.factories.f fVarH = in.swiggy.android.discovery.utils.cache.k.h((in.swiggy.android.listingkit.interfaces.e) g3Var.f39653m.get(), (in.swiggy.android.listingkit.interfaces.e) g3Var.n.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) g3Var.f39652l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) g3Var.o.get(), (dagger.b) g3Var.C.get(), (dagger.b) g3Var.B.get(), (dagger.b) g3Var.D.get(), (dagger.b) g3Var.E.get(), (dagger.b) g3Var.G.get(), (dagger.b) g3Var.H.get(), (dagger.b) g3Var.I.get(), (dagger.b) g3Var.V.get(), (dagger.b) g3Var.W.get(), (dagger.b) g3Var.X.get(), (dagger.b) g3Var.Y.get(), (dagger.b) g3Var.Z.get(), (dagger.b) g3Var.c0.get(), (dagger.b) g3Var.A0.get(), (dagger.b) g3Var.C0.get(), (dagger.b) g3Var.c1.get(), (dagger.b) g3Var.e1.get(), (dagger.b) g3Var.g1.get(), (dagger.b) g3Var.p1.get(), (dagger.b) g3Var.y1.get(), (dagger.b) g3Var.A1.get(), (dagger.b) g3Var.C1.get(), (dagger.b) g3Var.U1.get(), (dagger.b) g3Var.V1.get(), (dagger.b) g3Var.W1.get(), (dagger.b) g3Var.b2.get(), (dagger.b) g3Var.c2.get(), (dagger.b) g3Var.d2.get(), (dagger.b) g3Var.e2.get(), (dagger.b) g3Var.f2.get(), (dagger.b) g3Var.g2.get(), (dagger.b) g3Var.h2.get(), (dagger.b) g3Var.i2.get(), (dagger.b) g3Var.j2.get(), (dagger.b) g3Var.n2.get(), (dagger.b) g3Var.s2.get(), (dagger.b) g3Var.t2.get(), (dagger.b) g3Var.u2.get(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) g3Var.w2.get(), (dagger.b) g3Var.x2.get(), (dagger.b) g3Var.y2.get(), (dagger.b) g3Var.z2.get());
                    g3.e(g3Var, fVarH);
                    return fVarH;
                case 6:
                    String str = (String) g3Var.f39652l.get();
                    str.getClass();
                    return new in.swiggy.android.feature.landing.analytics.c(str, 0);
                case 7:
                    LandingCollectionFragment landingCollectionFragment2 = g3Var.f39642a;
                    in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                    landingCollectionFragment2.getClass();
                    bVar.getClass();
                    return defpackage.w.k("landing-page-", ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment2.u1()).s3);
                case 8:
                    String str2 = (String) g3Var.f39652l.get();
                    return m0.z(str2, str2);
                case 9:
                    return in.swiggy.android.discovery.utils.cache.k.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 10:
                    return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 11:
                    return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 12:
                    return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 13:
                    return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
                case 14:
                    return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 15:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
                case 16:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
                case 17:
                    return new io.reactivex.processors.c();
                case 18:
                    LandingCollectionFragment landingCollectionFragment3 = g3Var.f39642a;
                    landingCollectionFragment3.getClass();
                    return (in.swiggy.android.listingkit.handlers.a) landingCollectionFragment3.u1();
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    String str3 = (String) g3Var.f39652l.get();
                    return n0.u(str3, str3);
                case 20:
                    LandingCollectionFragment landingCollectionFragment4 = g3Var.f39642a;
                    landingCollectionFragment4.getClass();
                    return (in.swiggy.android.listingkit.handlers.c) landingCollectionFragment4.u1();
                case 21:
                    LandingCollectionFragment landingCollectionFragment5 = g3Var.f39642a;
                    landingCollectionFragment5.getClass();
                    return (in.swiggy.android.facets.a) landingCollectionFragment5.u1();
                case 22:
                    return new MutableLiveData();
                case 23:
                    io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) g3Var.w.get();
                    bVar2.getClass();
                    return bVar2;
                case 24:
                    LandingCollectionFragment landingCollectionFragment6 = g3Var.f39642a;
                    landingCollectionFragment6.getClass();
                    io.reactivex.disposables.a aVar2 = ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment6.u1()).a2;
                    aVar2.getClass();
                    return aVar2;
                case 25:
                    return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                case 26:
                    return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(g3Var.Y1), dagger.internal.b.a(g3Var.Z1));
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) g3Var.q());
                case 28:
                    return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) g3Var.B());
                case 29:
                    return new in.swiggy.android.dovoucher.utils.b();
                case 30:
                    in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                    w1 w1Var2 = g3Var.b;
                    return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) g3Var.f39652l.get(), (Handler) g3Var.l2.get());
                case 31:
                    return new Handler(Looper.getMainLooper());
                case 32:
                    return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 33:
                    return new in.swiggy.android.dish.impl.a();
                case 34:
                    LandingCollectionFragment landingCollectionFragment7 = g3Var.f39642a;
                    landingCollectionFragment7.getClass();
                    return (in.swiggy.android.dishkit.interfaces.a) landingCollectionFragment7.u1();
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    return g3Var.u();
                case 36:
                    in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) g3Var.x.get(), (io.reactivex.internal.disposables.a) g3Var.x1.get());
                    g3.d(g3Var, dVarA);
                    return dVarA;
                case 37:
                    return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) g3Var.Y1.get());
                case 38:
                    in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) g3Var.C2.get();
                    dagger.b bVar3 = (dagger.b) g3Var.D2.f27364a;
                    dagger.b bVar4 = (dagger.b) g3Var.F2.f27364a;
                    dagger.b bVar5 = (dagger.b) g3Var.G2.get();
                    dagger.b bVar6 = (dagger.b) g3Var.H2.get();
                    String str4 = (String) g3Var.f39652l.get();
                    in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                    in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                    in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                    in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                    in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
                    SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                    io.reactivex.internal.disposables.a aVar5 = (io.reactivex.internal.disposables.a) g3Var.x1.get();
                    String str5 = (String) g3Var.I2.get();
                    String str6 = (String) g3Var.J2.get();
                    dagger.b bVar7 = (dagger.b) g3Var.C3.get();
                    dagger.b bVar8 = (dagger.b) g3Var.D3.get();
                    dagger.b bVar9 = (dagger.b) g3Var.G3.get();
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar10 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    MutableLiveData mutableLiveData = (MutableLiveData) g3Var.T.get();
                    in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                    in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                    IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                    dagger.b bVar11 = (dagger.b) g3Var.A3.get();
                    dagger.b bVar12 = (dagger.b) g3Var.B3.get();
                    ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) g3Var.H3.f27364a));
                    ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) g3Var.I3.f27364a));
                    in.swiggy.android.dynamicwidget.common.theme.d dVarH = g3Var.h();
                    dagger.b bVar13 = (dagger.b) g3Var.J3.f27364a;
                    in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar6 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) g3Var.y3.get();
                    in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) g3Var.f39643c.o2.get();
                    in.swiggy.android.gridsectionfactory.view.a aVar7 = (in.swiggy.android.gridsectionfactory.view.a) g3Var.Y1.get();
                    w1 w1Var3 = g3Var.b;
                    in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar, bVar3, bVar4, bVar5, bVar6, str4, kVar, dVar, aVar3, eVar2, eVar3, cVar, aVar4, kVar2, pVar, sharedPreferences, aVar5, str5, str6, bVar7, bVar8, bVar9, bVar10, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar11, bVar12, immutableSetP, immutableSetP2, ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarH, bVar13, aVar6, kVar3, aVar7, dagger.internal.b.a(w1Var3.E3), dagger.internal.b.a(w1Var3.La), (SharedPreferences) w1Var3.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) g3Var.K3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) g3Var.L3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) g3Var.M3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) g3Var.P3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) g3Var.Q3.f27364a)), g3Var.w(), g3Var.x(), g3Var.y(), dagger.internal.b.a(g3Var.W3), (dagger.b) g3Var.X3.get(), (dagger.b) g3Var.Y3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), g3Var.z(), g3Var.o(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) g3Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(g3Var.n()));
                    g3.b(g3Var, cVarC);
                    return cVarC;
                case 39:
                    return new in.swiggy.android.mxn.analytics.c((String) g3Var.f39652l.get());
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 45:
                case 46:
                case 77:
                case 82:
                    break;
                case 43:
                    return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
                case 44:
                    return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 47:
                    return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) g3Var.p());
                case 49:
                    return new in.swiggy.android.widgetitem.dishfirst.kit.c();
                case 50:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.b();
                case 51:
                    return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 52:
                    return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 53:
                    g3Var.getClass();
                    com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
                    k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
                    k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                    k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                    in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                    in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                    in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                    k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                    in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                    k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                    return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
                case 54:
                    RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar14 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                    in.swiggy.android.discovery.utils.cache.e.M(bVar14, (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var.n3.get());
                    RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar15 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var.n3.get();
                    aVar8.getClass();
                    bVar15.b = aVar8;
                    return ImmutableMap.l(rxWidgetType, bVar14, rxWidgetType2, bVar15);
                case 55:
                    in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                    in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                    in.swiggy.android.analytics.interfaces.a aVar9 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    in.swiggy.android.cartkit.interfaces.a aVar10 = (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get();
                    in.swiggy.android.listingkit.interfaces.k kVar5 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar16 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    in.swiggy.android.repositories.interfaces.b bVar17 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                    SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.apputils.configurablerating.b bVar18 = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) g3Var.b.f40463h.get());
                    w1 w1Var4 = g3Var.b;
                    boolean z2 = false;
                    return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar4, cVar2, jVar, iVar, aVar9, aVar10, kVar5, bVar16, bVar17, sharedPreferences2, bVar18, (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) g3Var.y.get(), (in.swiggy.android.dishkit.interfaces.a) g3Var.q2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) g3Var.x1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var4.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var4.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) g3Var.R.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                case 56:
                    RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar11 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                    dagger.android.support.a.O(aVar11, (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var.n3.get());
                    RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                    dagger.android.support.a.N(aVar12, (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var.n3.get());
                    return ImmutableMap.l(rxWidgetType3, aVar11, rxWidgetType4, aVar12);
                case 57:
                    return Optional.of(dagger.internal.b.a(g3Var.s3));
                case 58:
                    in.swiggy.android.widget.grid.rxcards.factory.b bVar19 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) g3Var.q3.get(), (in.swiggy.android.listingkit.interfaces.e) g3Var.r3.get(), (in.swiggy.android.listingkit.handlers.c) g3Var.R.get(), (String) g3Var.f39652l.get(), (io.reactivex.internal.disposables.a) g3Var.x1.get(), ((Boolean) m3Var.S3.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                    g3Var.m(bVar19);
                    return bVar19;
                case 59:
                    String str7 = (String) g3Var.f39652l.get();
                    str7.getClass();
                    return new in.swiggy.android.feature.landing.analytics.c(str7, 7);
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    String str8 = (String) g3Var.f39652l.get();
                    str8.getClass();
                    return new in.swiggy.android.feature.landing.analytics.a(str8, null, "dish_view", 0);
                case 61:
                    g3Var.getClass();
                    com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                    Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                    g3 g3Var2 = g3Var.f39644d;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var2.n3.get();
                    aVar13.getClass();
                    cVar3.b = aVar13;
                    n0VarA2.b(obj, cVar3);
                    Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var2.n3.get();
                    aVar14.getClass();
                    cVar4.b = aVar14;
                    n0VarA2.b(obj2, cVar4);
                    k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                    Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var2.n3.get();
                    aVar15.getClass();
                    cVar5.b = aVar15;
                    n0VarA2.b(obj3, cVar5);
                    Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                    int i6 = 2;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var2.n3.get();
                    aVar16.getClass();
                    cVar6.b = aVar16;
                    n0VarA2.b(obj4, cVar6);
                    in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                    Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var2.n3.get();
                    aVar17.getClass();
                    cVar7.b = aVar17;
                    n0VarA2.b(obj5, cVar7);
                    return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) g3Var2.n3.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i6));
                case 62:
                    g3Var.getClass();
                    com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                    m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                    l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                    l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                    m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                    l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                    l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                    m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                    return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    in.swiggy.android.mxn.feature.floatingwidget.view.a aVar18 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                    w1 w1Var5 = g3Var.b;
                    return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar18, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var5.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), g3Var.x3, (IFeatureFlags) w1Var5.f40463h.get(), dagger.internal.b.a(w1Var5.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (SharedPreferences) w1Var5.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var5.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var5.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var5.Y.get(), g3Var.R, w1Var5.P0(), (in.swiggy.android.analytics.impl.a) w1Var5.Q.get(), w1Var5.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), dagger.internal.b.a(w1Var5.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) g3Var.e3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var5.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var5.Z.get(), w1Var5.n0(), w1Var5.H(), w1Var5.J0(), (in.swiggy.android.imCart.u) w1Var5.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) g3Var.f39643c.o2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var5.y9.get(), w1Var5.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get(), (in.swiggy.android.apputils.c0) w1Var5.s3.get()));
                case 64:
                    return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) g3Var.x1.get());
                case 65:
                    return new in.swiggy.android.listingkit.utils.f(g3Var.n());
                case 66:
                    return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 67:
                    return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 68:
                    return l0.a();
                case 69:
                    w1 w1Var6 = g3Var.b;
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var6.r.get()));
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 71:
                    in.swiggy.android.viewmodelfactories.c cVar8 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) g3Var.b4.get(), (in.swiggy.android.listingkit.interfaces.e) g3Var.c4.get(), (dagger.b) g3Var.d4.f27364a, (dagger.b) g3Var.e4.f27364a, (dagger.b) g3Var.f4.f27364a, (dagger.b) g3Var.g4.f27364a, (dagger.b) g3Var.h4.f27364a, (io.reactivex.internal.disposables.a) g3Var.x1.get(), (dagger.b) g3Var.i4.f27364a, (dagger.b) g3Var.j4.f27364a, (dagger.b) g3Var.k4.f27364a, (dagger.b) g3Var.m4.f27364a, (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get());
                    dagger.internal.b.a(g3Var.b.l3);
                    return cVar8;
                case 72:
                    return new in.swiggy.android.feature.landing.analytics.c((String) g3Var.f39652l.get(), 3);
                case 73:
                    String str9 = (String) g3Var.f39652l.get();
                    str9.getClass();
                    return new in.swiggy.android.feature.landing.analytics.a(str9, null, "dish_view", 1);
                case 74:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.a();
                case 75:
                    return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(g3Var.k3), dagger.internal.b.a(g3Var.r), dagger.internal.b.a(g3Var.v), dagger.internal.b.a(g3Var.s), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(g3Var.u), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
                case 76:
                    LandingCollectionFragment landingCollectionFragment8 = g3Var.f39642a;
                    landingCollectionFragment8.getClass();
                    return Long.valueOf(((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment8.u1()).b2);
                case 78:
                    String str10 = (String) g3Var.f39652l.get();
                    Map mapS = g3Var.s();
                    in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                    ImmutableMap immutableMap = (ImmutableMap) mapS;
                    str10.getClass();
                    immutableMap.getClass();
                    return new in.swiggy.android.listingkit.widgets.c(str10, immutableMap, bVarT);
                case 79:
                    g3Var.f39642a.getClass();
                    return null;
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    return new MutableLiveData();
                case 81:
                    BusinessLine businessLine = BusinessLine.Food;
                    com.facebook.appevents.internal.e.i(businessLine);
                    return businessLine;
                case 83:
                    in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar20 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) g3Var.B4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    g3Var.l(bVar20);
                    return bVar20;
                case 84:
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) g3Var.Z3.f27364a));
                case 85:
                    return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 86:
                    return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get());
                case 87:
                    return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 88:
                    return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 89:
                    return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 90:
                    return in.swiggy.android.discovery.utils.cache.k.k((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) g3Var.w4.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) g3Var.E4.get(), g3Var.f39642a, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
                case 91:
                    DiscoveryType discoveryType = DiscoveryType.COLLECTION_LANDING;
                    com.facebook.appevents.internal.e.i(discoveryType);
                    return discoveryType;
                case 92:
                    return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                case 93:
                    return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) g3Var.A2.get());
                case 94:
                    return new in.swiggy.android.widget.inlineFilters.utils.a();
                case 95:
                    return in.swiggy.android.feature.collection.module.a.g((in.swiggy.android.discovery.contextualtrigger.triggers.d) m3Var.B3.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.g) g3Var.M4.get(), new in.swiggy.android.commonapp.navigator.d(27), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 96:
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar21 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    bVar21.getClass();
                    return new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar21);
                case 97:
                    return new in.swiggy.android.feature.listing.mutator.c(ImmutableSet.p((in.swiggy.android.feature.listing.mutator.b) g3Var.O4.get()));
                case 98:
                    return new in.swiggy.android.feature.landing.mutator.a((String) g3Var.f39652l.get());
                case 99:
                    return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            switch (i2) {
                case 100:
                    in.swiggy.android.feature.header.location.b bVar22 = new in.swiggy.android.feature.header.location.b((Fragment) g3Var.R4.get());
                    w1 w1Var7 = g3Var.b;
                    bVar22.b = (in.swiggy.android.navigation.a) g3Var.f39643c.L3.get();
                    bVar22.f48932c = dagger.internal.b.a(w1Var7.f40463h);
                    return bVar22;
                case 101:
                    LandingCollectionFragment landingCollectionFragment9 = g3Var.f39642a;
                    landingCollectionFragment9.getClass();
                    return landingCollectionFragment9;
                case 102:
                    Fragment fragment = (Fragment) g3Var.R4.get();
                    in.swiggy.android.feature.landing.service.c cVar9 = new in.swiggy.android.feature.landing.service.c(g3Var.f39642a);
                    w1 w1Var8 = g3Var.b;
                    cVar9.b = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                    in.swiggy.android.feature.collection.service.g gVar = (in.swiggy.android.feature.collection.service.g) g3Var.U4.get();
                    in.swiggy.android.commonapp_kit.feature.header.location.a aVar19 = (in.swiggy.android.commonapp_kit.feature.header.location.a) g3Var.S4.get();
                    in.swiggy.android.feature.rating.b bVarB0 = w1Var8.B0();
                    m3 m3Var2 = g3Var.f39643c;
                    in.swiggy.android.feature.landing.service.g gVar2 = new in.swiggy.android.feature.landing.service.g(fragment, cVar9, gVar, aVar19, bVarB0, (in.swiggy.android.cartkit.interfaces.a) m3Var2.y2.get());
                    gVar2.f49312d = (SharedPreferences) w1Var8.f40459d.get();
                    gVar2.f49317i = (dagger.b) w1Var8.N7.f27364a;
                    gVar2.f49318j = (in.swiggy.android.commonsui.view.fonts.d) w1Var8.u5.get();
                    gVar2.f49319k = (in.swiggy.android.apputils.d0) w1Var8.l3.get();
                    gVar2.f49320l = (in.swiggy.android.menupage.d) w1Var8.i3.get();
                    gVar2.f49321m = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var8.U1.get();
                    gVar2.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get();
                    gVar2.o = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                    gVar2.p = (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get();
                    gVar2.q = (dagger.b) m3Var2.X3.f27364a;
                    gVar2.r = (in.swiggy.android.deeplink.c) w1Var8.j3.get();
                    gVar2.s = dagger.internal.b.a(w1Var8.O7);
                    gVar2.t = (IFeatureFlags) w1Var8.f40463h.get();
                    return gVar2;
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    break;
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    LandingCollectionFragment landingCollectionFragment10 = g3Var.f39642a;
                    in.swiggy.koordinates.compass.core.b bVar23 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                    LocationManager locationManager = (LocationManager) w1Var.g1.get();
                    in.swiggy.android.analytics.interfaces.a aVar20 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    landingCollectionFragment10.getClass();
                    bVar23.getClass();
                    locationManager.getClass();
                    aVar20.getClass();
                    return new in.swiggy.android.fragmentservices.impl.e(landingCollectionFragment10, bVar23, locationManager, aVar20);
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    in.swiggy.android.feature.web.a aVar21 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                    LandingCollectionFragment landingCollectionFragment11 = g3Var.f39642a;
                    in.swiggy.android.deeplink.c cVar10 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                    SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.repositories.interfaces.a aVar22 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    aVar21.getClass();
                    landingCollectionFragment11.getClass();
                    cVar10.getClass();
                    sharedPreferences3.getClass();
                    aVar22.getClass();
                    return new in.swiggy.android.discovery.services.a(aVar21, landingCollectionFragment11, cVar10, sharedPreferences3, "HomeDiscoveryFragment", aVar22);
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        return null;
    }

    private final Object b() {
        m3 m3Var = (m3) this.f39592c;
        i3 i3Var = (i3) this.f39594e;
        int i2 = 1;
        int i3 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(m3Var.n2), w1Var.u(), (IFeatureFlags) w1Var.f40463h.get());
                i3.b(i3Var, hVar);
                return hVar;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.s((in.swiggy.android.viewmodelfactoryutils.e) i3Var.N.get(), (in.swiggy.android.viewmodelfactoryutils.e) i3Var.Z2.get(), (in.swiggy.android.viewmodelfactoryutils.e) i3Var.f3.get(), (in.swiggy.android.viewmodelfactoryutils.e) i3Var.k4.get()), ImmutableMap.k(), w1Var.t(), (String) i3Var.f39755f.get());
            case 2:
                return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) i3Var.H.get(), (dagger.b) i3Var.I.get(), (dagger.b) i3Var.K.get(), (dagger.b) i3Var.M.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return new in.swiggy.android.listingkit.widgets.c((String) i3Var.f39755f.get(), i3Var.i(), w1Var.t());
            case 4:
                SplitPageOverlayFragment splitPageOverlayFragment = i3Var.f39751a;
                splitPageOverlayFragment.getClass();
                return splitPageOverlayFragment.j();
            case 5:
                io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) i3Var.f39756g.get();
                aVar.getClass();
                return aVar;
            case 6:
                return new io.reactivex.disposables.a();
            case 7:
                return new io.reactivex.processors.c();
            case 8:
                SplitPageOverlayFragment splitPageOverlayFragment2 = i3Var.f39751a;
                splitPageOverlayFragment2.getClass();
                return (in.swiggy.android.listingkit.handlers.a) splitPageOverlayFragment2.u1();
            case 9:
            case 29:
            case 30:
            case 43:
            case 45:
                return null;
            case 10:
                return new in.swiggy.android.menu.impl.a();
            case 11:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(i3Var.f39762m), dagger.internal.b.a(i3Var.n));
            case 12:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) i3Var.h());
            case 13:
                i3Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 14:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 15:
                in.swiggy.android.mxn.instamart.crossitems.b bVar = new in.swiggy.android.mxn.instamart.crossitems.b();
                i3.a(i3Var, bVar);
                return bVar;
            case 16:
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), i3Var.f());
            case 17:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) i3Var.f39757h.get());
            case 18:
                SplitPageOverlayFragment splitPageOverlayFragment3 = i3Var.f39751a;
                splitPageOverlayFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) splitPageOverlayFragment3.u1();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 20:
                return in.swiggy.android.feature.suggester.fragment.a.e((in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 21:
                return in.swiggy.android.feature.suggester.fragment.a.n((in.swiggy.android.feature.web.a) w1Var.e1.get(), i3Var.f39751a, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 22:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 23:
                return new in.swiggy.android.listingkit.utils.f(i3Var.e());
            case 24:
                return in.swiggy.android.feature.suggester.fragment.a.v(i3Var.f39751a);
            case 25:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) i3Var.f39762m.get());
            case 26:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) i3Var.f39758i.get();
                bVar2.getClass();
                return bVar2;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) i3Var.O.get();
                dagger.b bVar3 = (dagger.b) i3Var.P.get();
                dagger.b bVar4 = (dagger.b) i3Var.Q.get();
                dagger.b bVar5 = (dagger.b) i3Var.R.get();
                dagger.b bVar6 = (dagger.b) i3Var.S.get();
                String str = (String) i3Var.f39755f.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                io.reactivex.internal.disposables.a aVar4 = (io.reactivex.internal.disposables.a) i3Var.f39757h.get();
                String str2 = (String) i3Var.T.get();
                String str3 = (String) i3Var.U.get();
                dagger.b bVar7 = (dagger.b) i3Var.B2.get();
                dagger.b bVar8 = (dagger.b) i3Var.C2.get();
                dagger.b bVar9 = (dagger.b) i3Var.E2.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar10 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                MutableLiveData mutableLiveData = (MutableLiveData) i3Var.F2.get();
                in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                dagger.b bVar11 = (dagger.b) i3Var.z2.get();
                dagger.b bVar12 = (dagger.b) i3Var.A2.get();
                ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) i3Var.G2.f27364a));
                ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) i3Var.H2.f27364a));
                in.swiggy.android.dynamicwidget.common.theme.d dVarC = i3Var.c();
                dagger.b bVar13 = (dagger.b) i3Var.I2.f27364a;
                in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar5 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) i3Var.z.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) i3Var.f39752c.o2.get();
                in.swiggy.android.gridsectionfactory.view.a aVar6 = (in.swiggy.android.gridsectionfactory.view.a) i3Var.f39762m.get();
                w1 w1Var2 = i3Var.b;
                ImmutableSet immutableSetP3 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarC, bVar13, aVar5, kVar3, aVar6, dagger.internal.b.a(w1Var2.E3), dagger.internal.b.a(w1Var2.La), (SharedPreferences) w1Var2.I.get()));
                ImmutableSet immutableSetP4 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) i3Var.J2.f27364a));
                ImmutableSet immutableSetP5 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) i3Var.K2.f27364a));
                ImmutableSet immutableSetP6 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) i3Var.L2.f27364a));
                ImmutableSet immutableSetP7 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) i3Var.O2.f27364a));
                ImmutableSet immutableSetP8 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) i3Var.P2.f27364a));
                ImmutableSet immutableSetP9 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) i3Var.Q2.f27364a));
                w1 w1Var3 = i3Var.b;
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar, bVar3, bVar4, bVar5, bVar6, str, kVar, dVar, aVar2, eVar2, eVar3, cVar, aVar3, kVar2, pVar, sharedPreferences, aVar4, str2, str3, bVar7, bVar8, bVar9, bVar10, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar11, bVar12, immutableSetP, immutableSetP2, immutableSetP3, immutableSetP4, immutableSetP5, immutableSetP6, immutableSetP7, immutableSetP8, immutableSetP9, ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (dagger.b) i3Var.R2.f27364a, (dagger.b) i3Var.S2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) i3Var.T2.f27364a, (dagger.b) i3Var.U2.f27364a)), dagger.internal.b.a(i3Var.V2), (dagger.b) i3Var.W2.get(), (dagger.b) i3Var.X2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) i3Var.Y2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) i3Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) i3Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(i3Var.e()));
                cVarC.W = (in.swiggy.android.apputils.d0) i3Var.b.l3.get();
                return cVarC;
            case 28:
                return new in.swiggy.android.mxn.analytics.c((String) i3Var.f39755f.get());
            case 31:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 32:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 33:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 34:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 36:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 37:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 38:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 39:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 40:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 42:
                return new in.swiggy.android.dish.impl.a();
            case 44:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) i3Var.f39755f.get(), dagger.internal.b.a(i3Var.b.N), (String) i3Var.f39755f.get());
            case 46:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) i3Var.g());
            case 47:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 49:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 50:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 51:
                i3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 52:
                in.swiggy.android.widget.item.meals.d dVar2 = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) i3Var.e1.f27364a, (io.reactivex.internal.disposables.a) i3Var.f39757h.get());
                dVar2.f74521e = i3Var.c();
                dVar2.f74522f = (in.swiggy.android.dish.impl.a) i3Var.e2.get();
                w1 w1Var4 = i3Var.b;
                dVar2.f74523g = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                dVar2.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                dVar2.f74525i = (IFeatureFlags) w1Var4.f40463h.get();
                dVar2.f74526j = (SharedPreferences) w1Var4.f40459d.get();
                dVar2.f74527k = (in.swiggy.android.apputils.c0) w1Var4.s3.get();
                dVar2.f74520d = (in.swiggy.android.dishkit.interfaces.a) i3Var.f2.get();
                dVar2.f74528l = (in.swiggy.android.listingkit.handlers.c) i3Var.x.get();
                return dVar2;
            case 53:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar14 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var.s2.get();
                aVar7.getClass();
                bVar14.b = aVar7;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar15 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var.s2.get();
                aVar8.getClass();
                bVar15.b = aVar8;
                return ImmutableMap.l(rxWidgetType, bVar14, rxWidgetType2, bVar15);
            case 54:
                in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar9 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar10 = (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get();
                in.swiggy.android.listingkit.interfaces.k kVar5 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar16 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar17 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var5 = i3Var.b;
                w1 w1Var6 = i3Var.b;
                boolean z = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar4, cVar2, jVar, iVar, aVar9, aVar10, kVar5, bVar16, bVar17, sharedPreferences2, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var5.f40463h.get()), (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) i3Var.f39759j.get(), (in.swiggy.android.dishkit.interfaces.a) i3Var.f2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) i3Var.f39757h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) i3Var.x.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 55:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar11 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var.s2.get();
                aVar12.getClass();
                aVar11.b = aVar12;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar13 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var.s2.get();
                aVar14.getClass();
                aVar13.b = aVar14;
                return ImmutableMap.l(rxWidgetType3, aVar11, rxWidgetType4, aVar13);
            case 56:
                i3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                i3 i3Var2 = i3Var.f39753d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var2.s2.get();
                aVar15.getClass();
                cVar3.b = aVar15;
                n0VarA2.b(rxWidgetType5, cVar3);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var2.s2.get();
                aVar16.getClass();
                cVar4.b = aVar16;
                n0VarA2.b(rxWidgetType6, cVar4);
                k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var2.s2.get();
                aVar17.getClass();
                cVar5.b = aVar17;
                n0VarA2.b(rxWidgetType7, cVar5);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar18 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var2.s2.get();
                aVar18.getClass();
                cVar6.b = aVar18;
                n0VarA2.b(rxWidgetType8, cVar6);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar19 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var2.s2.get();
                aVar19.getClass();
                cVar7.b = aVar19;
                n0VarA2.b(rxWidgetType9, cVar7);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) i3Var2.s2.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 57:
                i3Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 58:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 59:
                return new MutableLiveData();
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 61:
                return l0.a();
            case 62:
                w1 w1Var7 = i3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get()));
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 64:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) i3Var.a3.f27364a, (dagger.b) i3Var.b3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) i3Var.c3.f27364a)), (dagger.b) i3Var.d3.f27364a, (dagger.b) i3Var.e3.f27364a, (String) i3Var.f39755f.get());
            case 65:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) i3Var.h3.get(), (in.swiggy.android.listingkit.interfaces.e) i3Var.i3.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) i3Var.f39755f.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) i3Var.j3.f27364a, (dagger.b) i3Var.y1.f27364a, (dagger.b) i3Var.x1.f27364a, (dagger.b) i3Var.k3.f27364a, (dagger.b) i3Var.l3.f27364a, (dagger.b) i3Var.n3.f27364a, (dagger.b) i3Var.o3.f27364a, (dagger.b) i3Var.p3.f27364a, (dagger.b) i3Var.A3.f27364a, (dagger.b) i3Var.B3.f27364a, (dagger.b) i3Var.C3.f27364a, (dagger.b) i3Var.D3.f27364a, (dagger.b) i3Var.E3.f27364a, (dagger.b) i3Var.F3.f27364a, (dagger.b) i3Var.G3.f27364a, (dagger.b) i3Var.H3.f27364a, (dagger.b) i3Var.I3.f27364a, (dagger.b) i3Var.J3.f27364a, (dagger.b) i3Var.K3.f27364a, (dagger.b) i3Var.L3.f27364a, (dagger.b) i3Var.M3.f27364a, (dagger.b) i3Var.N3.f27364a, (dagger.b) i3Var.O3.f27364a, (dagger.b) i3Var.P3.f27364a, (dagger.b) i3Var.Y.f27364a, (dagger.b) i3Var.Q3.f27364a, (dagger.b) i3Var.R3.f27364a, (dagger.b) i3Var.S3.f27364a, (dagger.b) i3Var.T3.f27364a, (dagger.b) i3Var.U3.f27364a, (dagger.b) i3Var.V3.f27364a, (dagger.b) i3Var.X3.f27364a, (dagger.b) i3Var.V.f27364a, (dagger.b) i3Var.Y3.f27364a, (dagger.b) i3Var.Z3.f27364a, (dagger.b) i3Var.d4.f27364a, (dagger.b) i3Var.h2.f27364a, (dagger.b) i3Var.e4.f27364a, (dagger.b) i3Var.f4.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) i3Var.g4.f27364a, (dagger.b) i3Var.h4.f27364a, (dagger.b) i3Var.i4.f27364a, (dagger.b) i3Var.j4.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) i3Var.J.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) i3Var.f39759j.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) i3Var.x.get();
                return fVar;
            case 66:
                return da.k((String) i3Var.f39755f.get(), (String) i3Var.g3.get(), (String) i3Var.T.get());
            case 67:
                return "";
            case 68:
                return i9.C((String) i3Var.f39755f.get());
            case 69:
                return in.swiggy.android.food.pageviewmodels.a0.x((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                String str4 = (String) i3Var.f39755f.get();
                return n0.u(str4, str4);
            case 71:
                return in.swiggy.android.notificationkit.processors.b.D(i3Var.f39751a);
            case 72:
                return new in.swiggy.android.dovoucher.utils.b();
            case 73:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) i3Var.b.G3.get())));
            case 74:
                in.swiggy.android.mndutils.h hVar2 = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var8 = i3Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar2, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (SharedPreferences) w1Var8.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) i3Var.f39755f.get(), (Handler) i3Var.b4.get());
            case 75:
                return new Handler(Looper.getMainLooper());
            case 76:
                return new in.swiggy.android.discovery.d((in.swiggy.android.discovery.collection.b) i3Var.m4.get(), m3Var.d(), new com.google.android.gms.dynamic.d((in.swiggy.koordinates.compass.core.b) i3Var.b.v.get(), (in.swiggy.android.tejas.feature.discovery.food.b) i3Var.n4.get()), (in.swiggy.android.dosceneshome.repository.a) m3Var.i2.get(), (in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.store.d) m3Var.e2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
            case 77:
                in.swiggy.android.tejas.feature.landing.d dVarG0 = i3Var.b.g0();
                m3 m3Var2 = i3Var.f39752c;
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(dVarG0, (in.swiggy.android.tejas.commons.transformers.c) m3Var2.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var2.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var2.k2.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 78:
                in.swiggy.android.tejas.feature.discovery.food.b bVar18 = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) m3Var.h2.get(), (Map) m3Var.Q2.get());
                bVar18.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) i3Var.b.J9.get();
                return bVar18;
            case 79:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) i3Var.q4.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(i3Var.f39752c.A2);
                w1 w1Var9 = i3Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var9.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var9.v9);
                return h1Var;
            case 81:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 82:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.repository.b) i3Var.v.get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) i3Var.D2.get(), (in.swiggy.android.dosceneshome.repository.a) m3Var.i2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 83:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) i3Var.B4.get(), (in.swiggy.android.mndutils.interfaces.r) i3Var.x4.get());
            case 84:
                Fragment fragment = (Fragment) i3Var.w4.get();
                dagger.a aVarA = dagger.internal.b.a(i3Var.x4);
                w1 w1Var10 = i3Var.b;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var10.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var10.H3);
                dagger.a aVarA4 = dagger.internal.b.a(i3Var.y4);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var10.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var10.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var10.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var10.Y);
                m3 m3Var3 = i3Var.f39752c;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(m3Var3.y2), (in.swiggy.android.apputils.c0) w1Var10.s3.get(), dagger.internal.b.a(w1Var10.Ga));
                oVar.f42419l = dagger.internal.b.a(i3Var.z4);
                oVar.f42420m = dagger.internal.b.a(w1Var10.j3);
                oVar.n = dagger.internal.b.a(w1Var10.T1);
                oVar.o = dagger.internal.b.a(w1Var10.N);
                oVar.p = dagger.internal.b.a(w1Var10.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var10.r);
                oVar.s = Optional.of(m3Var3.c());
                Optional.of(w1Var10.I0());
                oVar.t = dagger.internal.b.a(w1Var10.f40459d);
                oVar.u = (dagger.b) m3Var3.a4.f27364a;
                oVar.v = (MutableLiveData) i3Var.F2.get();
                oVar.w = dagger.internal.b.a(w1Var10.f40463h);
                dagger.internal.b.a(w1Var10.f40465j);
                oVar.x = dagger.internal.b.a(w1Var10.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var10.Z.get();
                dagger.internal.b.a(w1Var10.v);
                oVar.z = dagger.internal.b.a(w1Var10.db);
                oVar.C = dagger.internal.b.a(i3Var.A4);
                oVar.D = dagger.internal.b.a(w1Var10.O7);
                return oVar;
            case 85:
                SplitPageOverlayFragment splitPageOverlayFragment4 = i3Var.f39751a;
                splitPageOverlayFragment4.getClass();
                return splitPageOverlayFragment4;
            case 86:
                return new in.swiggy.android.imOverlay.b((Fragment) i3Var.w4.get());
            case 87:
                in.swiggy.android.feature.header.location.b bVar19 = new in.swiggy.android.feature.header.location.b((Fragment) i3Var.w4.get());
                w1 w1Var11 = i3Var.b;
                bVar19.b = (in.swiggy.android.navigation.a) i3Var.f39752c.L3.get();
                bVar19.f48932c = dagger.internal.b.a(w1Var11.f40463h);
                return bVar19;
            case 88:
                return in.swiggy.android.food.pageviewmodels.a0.l(i3Var.f39751a, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (LocationManager) w1Var.g1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 89:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) i3Var.w4.get());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object c() {
        m3 m3Var = (m3) this.f39592c;
        k3 k3Var = (k3) this.f39594e;
        int i2 = 1;
        int i3 = 2;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                w1 w1Var2 = k3Var.b;
                in.swiggy.android.fragments.scenesOnboarding.d dVar = new in.swiggy.android.fragments.scenesOnboarding.d(new in.swiggy.android.dinersone.viewmodel.scenes.a((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.dosceneshome.repository.a) k3Var.f39823c.i2.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get()), (String) k3Var.f39825e.get());
                k3Var.getClass();
                dVar.f51530i = new in.swiggy.android.doutils.viewmodels.a();
                dVar.f51531j = dagger.internal.b.a(k3Var.s3);
                dVar.f51532k = dagger.internal.b.a(k3Var.a4);
                w1 w1Var3 = k3Var.b;
                dVar.f51533l = dagger.internal.b.a(w1Var3.f40459d);
                dVar.f51534m = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                dVar.n = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                dVar.o = dagger.internal.b.a(k3Var.u3);
                return dVar;
            case 1:
                return "scenes_onboarding";
            case 2:
                ImmutableSet immutableSetQ = ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) k3Var.F2.get(), (in.swiggy.android.viewmodelfactoryutils.e) k3Var.P3.get());
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
                n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) k3Var.Q3.f27364a, (String) k3Var.f39825e.get(), 2));
                n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) k3Var.R3.f27364a, (String) k3Var.f39825e.get(), (in.swiggy.android.listingkit.interfaces.e) k3Var.I2.get()));
                dagger.b bVar = (dagger.b) k3Var.S3.f27364a;
                w1 w1Var4 = k3Var.b;
                n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar, (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (String) k3Var.f39825e.get()));
                n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) k3Var.U3.f27364a, (String) k3Var.f39825e.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) k3Var.V3.f27364a, (String) k3Var.f39825e.get(), 1));
                n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var4.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (dagger.b) k3Var.F.f27364a, (dagger.b) k3Var.H.f27364a, (dagger.b) k3Var.G.f27364a, (String) k3Var.f39825e.get()));
                n0VarA.b(DineoutRestaurantBigTileEntity.class, k3Var.a());
                n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (in.swiggy.android.listingkit.interfaces.k) k3Var.f39823c.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), k3Var.a(), k3Var.b()));
                n0VarA.b(DineoutRestaurantSmallTileEntity.class, k3Var.b());
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetQ, n0VarA.a(), w1Var.t(), (String) k3Var.f39825e.get());
            case 3:
                dagger.internal.e eVar = k3Var.f39826f;
                w1 w1Var5 = k3Var.b;
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) eVar.get(), (dagger.b) k3Var.f39832l.f27364a, (dagger.b) k3Var.o.f27364a, (dagger.b) k3Var.p.f27364a, (dagger.b) k3Var.q.f27364a, (String) k3Var.f39825e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) k3Var.r.get(), (String) k3Var.s.get(), (String) k3Var.t.get(), (dagger.b) k3Var.g2.f27364a, (dagger.b) k3Var.h2.f27364a, (dagger.b) k3Var.k2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) k3Var.l2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) k3Var.e2.f27364a, (dagger.b) k3Var.f2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) k3Var.m2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) k3Var.n2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(k3Var.c(), (dagger.b) k3Var.o2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) k3Var.d2.get(), (in.swiggy.android.listingkit.interfaces.k) k3Var.f39823c.o2.get(), (in.swiggy.android.gridsectionfactory.view.a) k3Var.f39829i.get(), dagger.internal.b.a(w1Var5.E3), dagger.internal.b.a(w1Var5.La), (SharedPreferences) w1Var5.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) k3Var.p2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) k3Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) k3Var.r2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) k3Var.u2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) k3Var.v2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) k3Var.w2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (dagger.b) k3Var.x2.f27364a, (dagger.b) k3Var.y2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) k3Var.z2.f27364a, (dagger.b) k3Var.A2.f27364a)), dagger.internal.b.a(k3Var.B2), (dagger.b) k3Var.C2.f27364a, (dagger.b) k3Var.D2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) k3Var.E2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.listingkit.utils.f(k3Var.g()));
                cVarC.W = (in.swiggy.android.apputils.d0) k3Var.b.l3.get();
                return cVarC;
            case 4:
                return new in.swiggy.android.mxn.analytics.c((String) k3Var.f39825e.get());
            case 5:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) k3Var.f39827g.get();
                bVar2.getClass();
                return bVar2;
            case 6:
                return new io.reactivex.processors.c();
            case 7:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) k3Var.f39829i.get());
            case 8:
                k3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(16);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA2.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA2.a());
            case 9:
                ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = k3Var.f39822a;
                scenesOnboardingDialogFragment.getClass();
                in.swiggy.android.fragments.scenesOnboarding.d dVar2 = (in.swiggy.android.fragments.scenesOnboarding.d) scenesOnboardingDialogFragment.v1();
                com.facebook.appevents.internal.e.i(dVar2);
                return dVar2;
            case 10:
            case 11:
            case 13:
            case 14:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 29:
            case 30:
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
            case 68:
            case 71:
            case 82:
                return null;
            case 12:
                return new io.reactivex.disposables.a();
            case 15:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 16:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 17:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 18:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 20:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 21:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 22:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 23:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 24:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 25:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 26:
                return new in.swiggy.android.dish.impl.a();
            case 28:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) k3Var.f39825e.get(), dagger.internal.b.a(k3Var.b.N), (String) k3Var.f39825e.get());
            case 31:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 32:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) k3Var.h());
            case 33:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 34:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 36:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 37:
                k3Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(10);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 38:
                in.swiggy.android.widget.item.meals.d dVar3 = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) k3Var.E.f27364a, (io.reactivex.internal.disposables.a) k3Var.r.get());
                dVar3.f74521e = k3Var.c();
                dVar3.f74522f = (in.swiggy.android.dish.impl.a) k3Var.X.get();
                w1 w1Var6 = k3Var.b;
                dVar3.f74523g = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                dVar3.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                dVar3.f74525i = (IFeatureFlags) w1Var6.f40463h.get();
                dVar3.f74526j = (SharedPreferences) w1Var6.f40459d.get();
                dVar3.f74527k = (in.swiggy.android.apputils.c0) w1Var6.s3.get();
                dVar3.f74520d = (in.swiggy.android.dishkit.interfaces.a) k3Var.Y.get();
                dVar3.f74528l = (in.swiggy.android.listingkit.handlers.c) k3Var.f39831k.get();
                return dVar3;
            case 39:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var.V1.get();
                aVar.getClass();
                bVar3.b = aVar;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var.V1.get();
                aVar2.getClass();
                bVar4.b = aVar2;
                return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
            case 40:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar4 = (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar6 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var7 = k3Var.b;
                w1 w1Var8 = k3Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar, jVar, iVar, aVar3, aVar4, kVar2, bVar5, bVar6, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var7.f40463h.get()), (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) k3Var.f39833m.get(), (in.swiggy.android.dishkit.interfaces.a) k3Var.Y.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) k3Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var8.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var8.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) k3Var.f39831k.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var.V1.get();
                aVar6.getClass();
                aVar5.b = aVar6;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var.V1.get();
                aVar8.getClass();
                aVar7.b = aVar8;
                return ImmutableMap.l(rxWidgetType3, aVar5, rxWidgetType4, aVar7);
            case 42:
                k3Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                k3 k3Var2 = k3Var.f39824d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var2.V1.get();
                aVar9.getClass();
                cVar2.b = aVar9;
                n0VarA4.b(obj, cVar2);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var2.V1.get();
                aVar10.getClass();
                cVar3.b = aVar10;
                n0VarA4.b(obj2, cVar3);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var2.V1.get();
                aVar11.getClass();
                cVar4.b = aVar11;
                n0VarA4.b(obj3, cVar4);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var2.V1.get();
                aVar12.getClass();
                cVar5.b = aVar12;
                n0VarA4.b(obj4, cVar5);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var2.V1.get();
                aVar13.getClass();
                cVar6.b = aVar13;
                n0VarA4.b(obj5, cVar6);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) k3Var2.V1.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i3));
            case 43:
                k3Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 44:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar14 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var9 = k3Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar14, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var9.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get(), k3Var.c2, (IFeatureFlags) w1Var9.f40463h.get(), dagger.internal.b.a(w1Var9.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var9.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get(), (SharedPreferences) w1Var9.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var9.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var9.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var9.Y.get(), k3Var.f39831k, w1Var9.P0(), (in.swiggy.android.analytics.impl.a) w1Var9.Q.get(), w1Var9.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get(), dagger.internal.b.a(w1Var9.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) k3Var.g1.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var9.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var9.Z.get(), w1Var9.n0(), w1Var9.H(), w1Var9.J0(), (in.swiggy.android.imCart.u) w1Var9.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) k3Var.f39823c.o2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var9.y9.get(), w1Var9.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var9.o.get(), (in.swiggy.android.apputils.c0) w1Var9.s3.get()));
            case 45:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) k3Var.r.get());
            case 46:
                return new in.swiggy.android.listingkit.utils.f(k3Var.g());
            case 47:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new MutableLiveData();
            case 49:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 50:
                return l0.a();
            case 51:
                w1 w1Var10 = k3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var10.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get()));
            case 52:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 53:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) k3Var.I2.get(), (in.swiggy.android.listingkit.interfaces.e) k3Var.J2.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) k3Var.f39825e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) k3Var.K2.f27364a, (dagger.b) k3Var.I.f27364a, (dagger.b) k3Var.H.f27364a, (dagger.b) k3Var.L2.f27364a, (dagger.b) k3Var.M2.f27364a, (dagger.b) k3Var.O2.f27364a, (dagger.b) k3Var.P2.f27364a, (dagger.b) k3Var.Q2.f27364a, (dagger.b) k3Var.b3.f27364a, (dagger.b) k3Var.c3.f27364a, (dagger.b) k3Var.d3.f27364a, (dagger.b) k3Var.e3.f27364a, (dagger.b) k3Var.f3.f27364a, (dagger.b) k3Var.g3.f27364a, (dagger.b) k3Var.h3.f27364a, (dagger.b) k3Var.i3.f27364a, (dagger.b) k3Var.j3.f27364a, (dagger.b) k3Var.k3.f27364a, (dagger.b) k3Var.l3.f27364a, (dagger.b) k3Var.m3.f27364a, (dagger.b) k3Var.n3.f27364a, (dagger.b) k3Var.o3.f27364a, (dagger.b) k3Var.p3.f27364a, (dagger.b) k3Var.q3.f27364a, (dagger.b) k3Var.x.f27364a, (dagger.b) k3Var.r3.f27364a, (dagger.b) k3Var.v3.f27364a, (dagger.b) k3Var.w3.f27364a, (dagger.b) k3Var.x3.f27364a, (dagger.b) k3Var.y3.f27364a, (dagger.b) k3Var.A3.f27364a, (dagger.b) k3Var.C3.f27364a, (dagger.b) k3Var.u.f27364a, (dagger.b) k3Var.D3.f27364a, (dagger.b) k3Var.E3.f27364a, (dagger.b) k3Var.I3.f27364a, (dagger.b) k3Var.c0.f27364a, (dagger.b) k3Var.J3.f27364a, (dagger.b) k3Var.K3.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) k3Var.L3.f27364a, (dagger.b) k3Var.M3.f27364a, (dagger.b) k3Var.N3.f27364a, (dagger.b) k3Var.O3.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) k3Var.f39830j.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) k3Var.f39833m.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) k3Var.f39831k.get();
                return fVar;
            case 54:
                return new in.swiggy.android.commonapp.search.compose.result.l0((String) k3Var.f39825e.get(), 2, (String) k3Var.H2.get(), (Map) k3Var.G2.get());
            case 55:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "dineout-scenes-native"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case 56:
                return "";
            case 57:
                String str = (String) k3Var.f39825e.get();
                return m0.z(str, str);
            case 58:
                return in.swiggy.android.discovery.utils.cache.k.q((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 59:
                return new in.swiggy.android.discovery.services.d((String) k3Var.f39825e.get());
            case 61:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(k3Var.f39829i), dagger.internal.b.a(k3Var.t3));
            case 62:
                k3Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.dovoucher.utils.b();
            case 64:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) k3Var.b.G3.get())));
            case 65:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var11 = k3Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var11.o.get(), (SharedPreferences) w1Var11.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) k3Var.f39825e.get(), (Handler) k3Var.G3.get());
            case 66:
                return new Handler(Looper.getMainLooper());
            case 67:
                String str2 = (String) k3Var.f39825e.get();
                Map mapI = k3Var.i();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                ImmutableMap immutableMap = (ImmutableMap) mapI;
                str2.getClass();
                immutableMap.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str2, immutableMap, bVarT);
            case 69:
                return new MutableLiveData();
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                BusinessLine businessLine = BusinessLine.Events;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 72:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar7 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) k3Var.d4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                k3Var.f(bVar7);
                return bVar7;
            case 73:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) k3Var.E2.f27364a));
            case 74:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 75:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get());
            case 76:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 77:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 78:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 79:
                return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) k3Var.Y3.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) k3Var.g4.get(), ((Boolean) k3Var.h4.get()).booleanValue(), (Boolean) k3Var.i4.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) k3Var.j4.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                DiscoveryType discoveryType = DiscoveryType.INVALID;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 81:
                return Boolean.FALSE;
            case 83:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 84:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 85:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) k3Var.f39830j.get());
            case 86:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object d() {
        e3 e3Var = (e3) this.f39594e;
        int i2 = this.f39593d;
        int i3 = i2 / 100;
        int i4 = 1;
        w1 w1Var = this.b;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            switch (i2) {
                case 100:
                    HomeDiscoveryFragment homeDiscoveryFragment = (HomeDiscoveryFragment) e3Var.V3;
                    homeDiscoveryFragment.getClass();
                    return homeDiscoveryFragment;
                case 101:
                    in.swiggy.android.discovery.services.a0 a0Var = new in.swiggy.android.discovery.services.a0((HomeDiscoveryFragment) e3Var.V3);
                    w1 w1Var2 = e3Var.b;
                    a0Var.b = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                    return a0Var;
                case 102:
                    in.swiggy.android.feature.header.location.b bVar = new in.swiggy.android.feature.header.location.b((Fragment) e3Var.O3.get());
                    w1 w1Var3 = e3Var.b;
                    bVar.b = (in.swiggy.android.navigation.a) e3Var.f39526c.L3.get();
                    bVar.f48932c = dagger.internal.b.a(w1Var3.f40463h);
                    return bVar;
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    HomeDiscoveryFragment homeDiscoveryFragment2 = (HomeDiscoveryFragment) e3Var.V3;
                    in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                    LocationManager locationManager = (LocationManager) w1Var.g1.get();
                    in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    homeDiscoveryFragment2.getClass();
                    bVar2.getClass();
                    locationManager.getClass();
                    aVar.getClass();
                    return new in.swiggy.android.fragmentservices.impl.e(homeDiscoveryFragment2, bVar2, locationManager, aVar);
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    HomeDiscoveryFragment homeDiscoveryFragment3 = (HomeDiscoveryFragment) e3Var.V3;
                    homeDiscoveryFragment3.getClass();
                    return new in.swiggy.android.clusterwidget.themedCluster.a(homeDiscoveryFragment3);
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                    HomeDiscoveryFragment homeDiscoveryFragment4 = (HomeDiscoveryFragment) e3Var.V3;
                    in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                    SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    aVar2.getClass();
                    homeDiscoveryFragment4.getClass();
                    cVar.getClass();
                    sharedPreferences.getClass();
                    aVar3.getClass();
                    return new in.swiggy.android.discovery.services.a(aVar2, homeDiscoveryFragment4, cVar, sharedPreferences, "HomeDiscoveryFragment", aVar3);
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        m3 m3Var = (m3) this.f39592c;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (i2) {
            case 0:
                in.swiggy.android.discovery.pageviewmodels.c0 c0VarB = in.swiggy.android.dagger.gifting.a.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), e3Var.y(), (in.swiggy.android.splashcommon.b) m3Var.C1.get());
                e3.c(e3Var, c0VarB);
                return c0VarB;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(e3Var.J(), ImmutableMap.k(), w1Var.t(), (String) e3Var.f39527d.get());
            case 2:
                in.swiggy.android.feature.listing.factories.f fVarH = in.swiggy.android.discovery.utils.cache.k.h((in.swiggy.android.listingkit.interfaces.e) e3Var.f39528e.get(), (in.swiggy.android.listingkit.interfaces.e) e3Var.f39529f.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) e3Var.f39527d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) e3Var.f39530g.get(), (dagger.b) e3Var.n.get(), (dagger.b) e3Var.f39536m.get(), (dagger.b) e3Var.o.get(), (dagger.b) e3Var.p.get(), (dagger.b) e3Var.r.get(), (dagger.b) e3Var.s.get(), (dagger.b) e3Var.t.get(), (dagger.b) e3Var.G.get(), (dagger.b) e3Var.H.get(), (dagger.b) e3Var.I.get(), (dagger.b) e3Var.J.get(), (dagger.b) e3Var.K.get(), (dagger.b) e3Var.L.get(), (dagger.b) e3Var.N.get(), (dagger.b) e3Var.O.get(), (dagger.b) e3Var.P.get(), (dagger.b) e3Var.Q.get(), (dagger.b) e3Var.R.get(), (dagger.b) e3Var.S.get(), (dagger.b) e3Var.V.get(), (dagger.b) e3Var.W.get(), (dagger.b) e3Var.X.get(), (dagger.b) e3Var.Y.get(), (dagger.b) e3Var.Z.get(), (dagger.b) e3Var.c0.get(), (dagger.b) e3Var.A0.get(), (dagger.b) e3Var.C0.get(), (dagger.b) e3Var.c1.get(), (dagger.b) e3Var.e1.get(), (dagger.b) e3Var.g1.get(), (dagger.b) e3Var.p1.get(), (dagger.b) e3Var.x1.get(), (dagger.b) e3Var.y1.get(), (dagger.b) e3Var.A1.get(), (dagger.b) e3Var.V1.get(), (dagger.b) e3Var.Z1.get(), (dagger.b) e3Var.a2.get(), (dagger.b) e3Var.b2.get(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) e3Var.c2.get(), (dagger.b) e3Var.d2.get(), (dagger.b) e3Var.e2.get(), (dagger.b) e3Var.f2.get());
                e3.e(e3Var, fVarH);
                return fVarH;
            case 3:
                return in.swiggy.android.dagger.appanalytics.b.B((String) e3Var.f39527d.get());
            case 4:
                return "ux4-home-page";
            case 5:
                return in.swiggy.android.dagger.gifting.a.B((String) e3Var.f39527d.get());
            case 6:
                return in.swiggy.android.dagger.gifting.a.v((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 7:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 8:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 9:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 10:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 11:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 12:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 13:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 14:
                return in.swiggy.android.dagger.gifting.a.u();
            case 15:
                HomeDiscoveryFragment homeDiscoveryFragment5 = (HomeDiscoveryFragment) e3Var.V3;
                homeDiscoveryFragment5.getClass();
                return (in.swiggy.android.listingkit.handlers.a) homeDiscoveryFragment5.u1();
            case 16:
                return in.swiggy.android.dagger.appanalytics.b.r((String) e3Var.f39527d.get());
            case 17:
                HomeDiscoveryFragment homeDiscoveryFragment6 = (HomeDiscoveryFragment) e3Var.V3;
                homeDiscoveryFragment6.getClass();
                return (in.swiggy.android.listingkit.handlers.c) homeDiscoveryFragment6.u1();
            case 18:
                HomeDiscoveryFragment homeDiscoveryFragment7 = (HomeDiscoveryFragment) e3Var.V3;
                homeDiscoveryFragment7.getClass();
                return (in.swiggy.android.facets.a) homeDiscoveryFragment7.u1();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return in.swiggy.android.dagger.gifting.a.y();
            case 20:
                io.reactivex.processors.b bVar3 = (io.reactivex.processors.b) e3Var.f39531h.get();
                in.swiggy.android.dagger.appanalytics.b.t(bVar3);
                return bVar3;
            case 21:
                io.reactivex.disposables.a aVar4 = (io.reactivex.disposables.a) e3Var.T.get();
                in.swiggy.android.dagger.gifting.a.s(aVar4);
                return aVar4;
            case 22:
                return in.swiggy.android.dagger.appanalytics.b.z();
            case 23:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 24:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((f3) e3Var.f4), dagger.internal.b.a((f3) e3Var.g4));
            case 25:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) e3Var.v());
            case 26:
                return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) e3Var.K());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.dovoucher.utils.b();
            case 28:
                return new in.swiggy.android.discovery.usecases.e((in.swiggy.android.mndutils.h) w1Var.q9.get(), e3Var.A(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) e3Var.f39527d.get(), (Handler) e3Var.T1.get());
            case 29:
                return in.swiggy.android.dagger.appanalytics.b.v();
            case 30:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 31:
                return in.swiggy.android.dagger.gifting.a.f();
            case 32:
            case 38:
            case 39:
            case 40:
            case 43:
            case 44:
            case 87:
                return null;
            case 33:
                return e3Var.z();
            case 34:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) e3Var.f39532i.get(), (io.reactivex.internal.disposables.a) e3Var.U.get());
                e3.d(e3Var, dVarA);
                return dVarA;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((f3) e3Var.f4).get());
            case 36:
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) e3Var.h2.get(), (dagger.b) e3Var.i2.get(), (dagger.b) e3Var.k2.get(), (dagger.b) e3Var.l2.get(), (dagger.b) e3Var.m2.get(), (String) e3Var.f39527d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) e3Var.U.get(), (String) e3Var.n2.get(), (String) e3Var.o2.get(), (dagger.b) e3Var.X2.get(), (dagger.b) e3Var.Y2.get(), (dagger.b) e3Var.Z2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) e3Var.E.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) e3Var.V2.get(), (dagger.b) e3Var.W2.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) e3Var.a3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) e3Var.b3.f27364a)), e3Var.D(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) e3Var.d3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) e3Var.e3.f27364a)), e3Var.B(), e3Var.H(), e3Var.E(), e3Var.C(), e3Var.F(), e3Var.G(), dagger.internal.b.a((f3) e3Var.z4), (dagger.b) e3Var.n3.get(), (dagger.b) e3Var.o3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), e3Var.I(), e3Var.t(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) e3Var.b.f40465j.get()), e3Var.q());
                e3.a(e3Var, cVarC);
                return cVarC;
            case 37:
                return new in.swiggy.android.mxn.analytics.c((String) e3Var.f39527d.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 42:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 45:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 46:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) e3Var.u());
            case 47:
                return new in.swiggy.android.dovoucher.usecase.f();
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                in.swiggy.android.dovoucher.usecase.d dVarE = in.swiggy.android.discovery.utils.cache.k.e((in.swiggy.android.dovoucher.usecase.b) w1Var.Za.get());
                e3Var.getClass();
                dVarE.b = new in.swiggy.android.dovoucher.usecase.f();
                return dVarE;
            case 49:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 50:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 51:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 52:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 53:
                e3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 54:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                e3Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var.q4).get();
                aVar5.getClass();
                bVar4.b = aVar5;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var.q4).get();
                aVar6.getClass();
                bVar5.b = aVar6;
                return ImmutableMap.l(rxWidgetType, bVar4, rxWidgetType2, bVar5);
            case 55:
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) e3Var.b.f40463h.get()), (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) e3Var.f39533j.get(), (in.swiggy.android.dishkit.interfaces.a) e3Var.X1.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) e3Var.b.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) e3Var.U.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) e3Var.b.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(0), new in.swiggy.android.mxn.feature.floatingwidget.view.a(28), new in.swiggy.android.mxn_common.helpers.b(29), new in.swiggy.android.mxn.feature.floatingwidget.view.a(29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) e3Var.b.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) e3Var.C.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) e3Var.b.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 56:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                e3Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var.q4).get();
                aVar8.getClass();
                aVar7.b = aVar8;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var.q4).get();
                aVar10.getClass();
                aVar9.b = aVar10;
                return ImmutableMap.l(rxWidgetType3, aVar7, rxWidgetType4, aVar9);
            case 57:
                return Optional.of(dagger.internal.b.a((f3) e3Var.r4));
            case 58:
                in.swiggy.android.widget.grid.rxcards.factory.b bVar6 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) e3Var.Q2.get(), (in.swiggy.android.listingkit.interfaces.e) e3Var.R2.get(), (in.swiggy.android.listingkit.handlers.c) e3Var.C.get(), (String) e3Var.f39527d.get(), (io.reactivex.internal.disposables.a) e3Var.U.get(), ((Boolean) m3Var.S3.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                e3Var.p(bVar6);
                return bVar6;
            case 59:
                String str = (String) e3Var.f39527d.get();
                str.getClass();
                return new in.swiggy.android.feature.landing.analytics.c(str, 7);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                String str2 = (String) e3Var.f39527d.get();
                str2.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str2, null, "dish_view", 0);
            case 61:
                e3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                e3 e3Var2 = (e3) e3Var.W3;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var2.q4).get();
                aVar11.getClass();
                cVar2.b = aVar11;
                n0VarA2.b(obj, cVar2);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var2.q4).get();
                aVar12.getClass();
                cVar3.b = aVar12;
                n0VarA2.b(obj2, cVar3);
                k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var2.q4).get();
                aVar13.getClass();
                cVar4.b = aVar13;
                n0VarA2.b(obj3, cVar4);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var2.q4).get();
                aVar14.getClass();
                cVar5.b = aVar14;
                n0VarA2.b(obj4, cVar5);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var2.q4).get();
                aVar15.getClass();
                cVar6.b = aVar15;
                n0VarA2.b(obj5, cVar6);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) e3Var2.q4).get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 62:
                e3Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar16 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var4 = e3Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar16, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var4.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (f3) e3Var.t4, (IFeatureFlags) w1Var4.f40463h.get(), dagger.internal.b.a(w1Var4.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (SharedPreferences) w1Var4.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var4.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var4.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var4.Y.get(), e3Var.C, w1Var4.P0(), (in.swiggy.android.analytics.impl.a) w1Var4.Q.get(), w1Var4.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), dagger.internal.b.a(w1Var4.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) ((f3) e3Var.n4).get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var4.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get(), w1Var4.n0(), w1Var4.H(), w1Var4.J0(), (in.swiggy.android.imCart.u) w1Var4.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) e3Var.f39526c.o2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var4.y9.get(), w1Var4.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get(), (in.swiggy.android.apputils.c0) w1Var4.s3.get()));
            case 64:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) e3Var.U.get());
            case 65:
                return new in.swiggy.android.listingkit.utils.f(e3Var.r());
            case 66:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 67:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 68:
                return l0.a();
            case 69:
                w1 w1Var5 = e3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()));
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 71:
                return new in.swiggy.android.listingkit.widgets.c((String) e3Var.f39527d.get(), e3Var.w(), w1Var.t());
            case 72:
                return new MutableLiveData();
            case 73:
                BusinessLine businessLine = BusinessLine.Food;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 74:
                HomeDiscoveryFragment homeDiscoveryFragment8 = (HomeDiscoveryFragment) e3Var.V3;
                homeDiscoveryFragment8.getClass();
                return (in.swiggy.android.listingkit.interfaces.v) homeDiscoveryFragment8.u1();
            case 75:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar7 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) e3Var.v3.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                e3Var.o(bVar7);
                return bVar7;
            case 76:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) e3Var.p3.f27364a));
            case 77:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 78:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get());
            case 79:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 81:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 82:
                in.swiggy.android.commons.utils.contextservice.c cVar7 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar8 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                BusinessLine businessLine2 = (BusinessLine) e3Var.s3.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                DiscoveryType discoveryType = (DiscoveryType) e3Var.y3.get();
                in.swiggy.android.commons.utils.a aVar17 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                cVar7.getClass();
                kVar.getClass();
                bVar8.getClass();
                businessLine2.getClass();
                sharedPreferences2.getClass();
                discoveryType.getClass();
                aVar17.getClass();
                c0Var.getClass();
                return new in.swiggy.android.clusterwidget.masthead.b(cVar7, kVar, bVar8, c0Var, businessLine2, sharedPreferences2, discoveryType, true, null, aVar17, null);
            case 83:
                DiscoveryType discoveryType2 = DiscoveryType.LANDING;
                com.facebook.appevents.internal.e.i(discoveryType2);
                return discoveryType2;
            case 84:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 85:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) ((f3) e3Var.l4).get());
            case 86:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            case 88:
                w1 w1Var6 = e3Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var6.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
            case 89:
                return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 90:
                return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
            case 91:
                return new in.swiggy.android.apputils.l((SharedPreferences) w1Var.f40459d.get());
            case 92:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a((f3) e3Var.F4), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(m3Var.O2));
            case 93:
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(e3Var.f39526c.k(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(e3Var.x(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(e3Var.x()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 94:
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar = (in.swiggy.android.discovery.contextualtrigger.triggers.d) m3Var.B3.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.f fVar = (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get();
                in.swiggy.android.overlay.handler.b bVar9 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.c cVar8 = (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.g gVar = (in.swiggy.android.discovery.contextualtrigger.triggers.g) e3Var.M3.get();
                in.swiggy.android.commonapp.navigator.d dVar2 = new in.swiggy.android.commonapp.navigator.d(27);
                in.swiggy.android.commons.utils.contextservice.c cVar9 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                dVar.getClass();
                fVar.getClass();
                bVar9.getClass();
                cVar8.getClass();
                gVar.getClass();
                cVar9.getClass();
                return new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar, fVar, bVar9, cVar8, gVar, dVar2, cVar9, ContextualTriggerScreen.HOME, null);
            case 95:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.g();
            case 96:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 97:
                in.swiggy.android.analytics_sdk.a aVar18 = new in.swiggy.android.analytics_sdk.a();
                w1 w1Var7 = e3Var.b;
                aVar18.f30142a = new com.google.android.material.internal.l((in.swiggy.android.analytics_sdk.d) w1Var7.I8.get());
                aVar18.b = in.swiggy.android.analytics_sdk.b.y(w1Var7.J8);
                return aVar18;
            case 98:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) e3Var.T3.get(), (in.swiggy.android.mndutils.interfaces.r) e3Var.P3.get());
            case 99:
                Fragment fragment = (Fragment) e3Var.O3.get();
                dagger.a aVarA = dagger.internal.b.a(e3Var.P3);
                w1 w1Var8 = e3Var.b;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var8.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var8.H3);
                dagger.a aVarA4 = dagger.internal.b.a(e3Var.Q3);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var8.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var8.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var8.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var8.Y);
                m3 m3Var2 = e3Var.f39526c;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(m3Var2.y2), (in.swiggy.android.apputils.c0) w1Var8.s3.get(), dagger.internal.b.a(w1Var8.Ga));
                oVar.f42419l = dagger.internal.b.a(e3Var.R3);
                oVar.f42420m = dagger.internal.b.a(w1Var8.j3);
                oVar.n = dagger.internal.b.a(w1Var8.T1);
                oVar.o = dagger.internal.b.a(w1Var8.N);
                oVar.p = dagger.internal.b.a(w1Var8.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var8.r);
                oVar.s = Optional.of(m3Var2.c());
                Optional.of(w1Var8.I0());
                oVar.t = dagger.internal.b.a(w1Var8.f40459d);
                oVar.u = (dagger.b) m3Var2.a4.f27364a;
                oVar.v = (MutableLiveData) e3Var.E.get();
                oVar.w = dagger.internal.b.a(w1Var8.f40463h);
                dagger.internal.b.a(w1Var8.f40465j);
                oVar.x = dagger.internal.b.a(w1Var8.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get();
                dagger.internal.b.a(w1Var8.v);
                oVar.z = dagger.internal.b.a(w1Var8.db);
                oVar.C = dagger.internal.b.a(e3Var.S3);
                oVar.D = dagger.internal.b.a(w1Var8.O7);
                return oVar;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object e() {
        s3 s3Var = (s3) this.f39592c;
        r3 r3Var = (r3) this.f39594e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(s3Var.r), w1Var.u(), (IFeatureFlags) w1Var.f40463h.get());
                r3.b(r3Var, hVar);
                return hVar;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(r3Var.H(), ImmutableMap.k(), w1Var.t(), (String) r3Var.f40229e.get());
            case 2:
                return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) r3Var.w.get(), (dagger.b) r3Var.x.get(), (dagger.b) r3Var.y.get(), (dagger.b) r3Var.A.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return new in.swiggy.android.listingkit.widgets.c((String) r3Var.f40229e.get(), r3Var.q(), w1Var.t());
            case 4:
                SplitPageOverlayFragment splitPageOverlayFragment = r3Var.b;
                splitPageOverlayFragment.getClass();
                return splitPageOverlayFragment.j();
            case 5:
                io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) r3Var.f40230f.get();
                aVar.getClass();
                return aVar;
            case 6:
                return new io.reactivex.disposables.a();
            case 7:
                return new io.reactivex.processors.c();
            case 8:
                SplitPageOverlayFragment splitPageOverlayFragment2 = r3Var.b;
                splitPageOverlayFragment2.getClass();
                return (in.swiggy.android.listingkit.handlers.a) splitPageOverlayFragment2.u1();
            case 9:
            case 31:
            case 32:
            case 44:
                return null;
            case 10:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((f3) r3Var.W3), dagger.internal.b.a((f3) r3Var.X3));
            case 11:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) r3Var.p());
            case 12:
                return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) r3Var.I());
            case 13:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 14:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar = r3Var.p;
                w1 w1Var2 = r3Var.f40227c;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) r3Var.q.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(i2), (IFeatureFlags) w1Var.f40463h.get());
            case 15:
                return da.b((fa) w1Var.r8.get());
            case 16:
                return i9.h((fa) w1Var.r8.get());
            case 17:
                in.swiggy.android.mxn.instamart.crossitems.b bVar = new in.swiggy.android.mxn.instamart.crossitems.b();
                w1 w1Var3 = r3Var.f40227c;
                in.swiggy.android.instamart.api.b bVarG2 = w1Var3.G();
                in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) r3Var.p.get();
                w1 w1Var4 = r3Var.f40227c;
                bVar.f59789a = new androidx.camera.core.imagecapture.k(bVarG2, new in.swiggy.android.instamart.transformers.b(cVar, (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.tejas.api.c) r3Var.q.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i2));
                bVar.b = (in.swiggy.android.imCart.y) w1Var3.E3.get();
                bVar.f59790c = (in.swiggy.android.instamart.repository.k) w1Var3.Y.get();
                bVar.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) r3Var.f40228d.get();
                bVar.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                bVar.f59793f = (IFeatureFlags) w1Var3.f40463h.get();
                bVar.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) r3Var.e4).get();
                bVar.f59795h = (String) r3Var.f40229e.get();
                return bVar;
            case 18:
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), r3Var.l());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get());
            case 20:
                SplitPageOverlayFragment splitPageOverlayFragment3 = r3Var.b;
                splitPageOverlayFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) splitPageOverlayFragment3.u1();
            case 21:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 22:
                return in.swiggy.android.feature.suggester.fragment.a.e((in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 23:
                return in.swiggy.android.feature.suggester.fragment.a.n((in.swiggy.android.feature.web.a) w1Var.e1.get(), r3Var.b, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 24:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 25:
                return new in.swiggy.android.listingkit.utils.f(r3Var.k());
            case 26:
                return in.swiggy.android.feature.suggester.fragment.a.v(r3Var.b);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((f3) r3Var.W3).get());
            case 28:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) r3Var.f40232h.get();
                bVar2.getClass();
                return bVar2;
            case 29:
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) r3Var.C.get(), (dagger.b) r3Var.D.get(), (dagger.b) r3Var.E.get(), (dagger.b) r3Var.F.get(), (dagger.b) r3Var.G.get(), (String) r3Var.f40229e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.mndutils.interfaces.p) s3Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get(), (String) r3Var.H.get(), (String) r3Var.I.get(), (dagger.b) r3Var.c2.get(), (dagger.b) r3Var.d2.get(), (dagger.b) r3Var.e2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) r3Var.f2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) r3Var.a2.get(), (dagger.b) r3Var.b2.get(), r3Var.w(), r3Var.B(), r3Var.y(), r3Var.D(), r3Var.A(), r3Var.v(), r3Var.F(), r3Var.z(), r3Var.x(), r3Var.C(), r3Var.E(), dagger.internal.b.a((f3) r3Var.w4), (dagger.b) r3Var.t2.get(), (dagger.b) r3Var.u2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), r3Var.G(), r3Var.m(), r3Var.n(), r3Var.j());
                cVarC.W = (in.swiggy.android.apputils.d0) r3Var.f40227c.l3.get();
                return cVarC;
            case 30:
                return r3Var.d();
            case 33:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 34:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 36:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 37:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 38:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 39:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 40:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 42:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 43:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 45:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) r3Var.o());
            case 46:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 47:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 49:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 50:
                return r3Var.r();
            case 51:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) r3Var.N.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get());
                dVarA.f74521e = r3Var.e();
                s3 s3Var2 = (s3) r3Var.U3;
                dVarA.f74522f = (in.swiggy.android.dish.impl.a) s3Var2.v.get();
                w1 w1Var5 = r3Var.f40227c;
                dVarA.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVarA.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVarA.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVarA.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVarA.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVarA.f74520d = (in.swiggy.android.dishkit.interfaces.a) s3Var2.w.get();
                dVarA.f74528l = (in.swiggy.android.listingkit.handlers.c) r3Var.r.get();
                return dVarA;
            case 52:
                return ImmutableMap.l(RxWidgetType.CHICLET, r3Var.t(), RxWidgetType.GRID_RESTAURANT, r3Var.u());
            case 53:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar3 = (in.swiggy.android.cartkit.interfaces.a) s3Var.D.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar4 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var6 = r3Var.f40227c;
                w1 w1Var7 = r3Var.f40227c;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar2, jVar, iVar, aVar2, aVar3, kVar2, bVar3, bVar4, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) s3Var.x.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) r3Var.f40233i.get(), (in.swiggy.android.dishkit.interfaces.a) s3Var.w.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), r3Var.s(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) r3Var.r.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), r3Var.J(), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 54:
                RxWidgetType rxWidgetType = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var.r4).get();
                aVar5.getClass();
                aVar4.b = aVar5;
                RxWidgetType rxWidgetType2 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var.r4).get();
                aVar7.getClass();
                aVar6.b = aVar7;
                return ImmutableMap.l(rxWidgetType, aVar4, rxWidgetType2, aVar6);
            case 55:
                r3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                r3 r3Var2 = (r3) r3Var.V3;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar8.getClass();
                cVar3.b = aVar8;
                n0VarA.b(obj, cVar3);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar9.getClass();
                cVar4.b = aVar9;
                n0VarA.b(obj2, cVar4);
                k0.s(n0VarA, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar10.getClass();
                cVar5.b = aVar10;
                n0VarA.b(obj3, cVar5);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar11.getClass();
                cVar6.b = aVar11;
                n0VarA.b(obj4, cVar6);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar12.getClass();
                cVar7.b = aVar12;
                n0VarA.b(obj5, cVar7);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get(), n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 56:
                r3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                m0.B(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA2, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA2, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA2, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 57:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 58:
                return new MutableLiveData();
            case 59:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return l0.a();
            case 61:
                w1 w1Var8 = r3Var.f40227c;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get()));
            case 62:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) r3Var.x2.f27364a, (dagger.b) r3Var.y2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) r3Var.z2.f27364a)), (dagger.b) r3Var.A2.f27364a, (dagger.b) r3Var.B2.f27364a, (String) r3Var.f40229e.get());
            case 64:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) r3Var.E2.get(), (in.swiggy.android.listingkit.interfaces.e) r3Var.F2.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) r3Var.f40229e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) r3Var.G2.f27364a, (dagger.b) r3Var.R.f27364a, (dagger.b) r3Var.Q.f27364a, (dagger.b) r3Var.H2.f27364a, (dagger.b) r3Var.I2.f27364a, (dagger.b) r3Var.K2.f27364a, (dagger.b) r3Var.L2.f27364a, (dagger.b) r3Var.M2.f27364a, (dagger.b) r3Var.X2.f27364a, (dagger.b) r3Var.Y2.f27364a, (dagger.b) r3Var.Z2.f27364a, (dagger.b) r3Var.a3.f27364a, (dagger.b) r3Var.b3.f27364a, (dagger.b) r3Var.c3.f27364a, (dagger.b) r3Var.d3.f27364a, (dagger.b) r3Var.e3.f27364a, (dagger.b) r3Var.f3.f27364a, (dagger.b) r3Var.g3.f27364a, (dagger.b) r3Var.h3.f27364a, (dagger.b) r3Var.i3.f27364a, (dagger.b) r3Var.j3.f27364a, (dagger.b) r3Var.k3.f27364a, (dagger.b) r3Var.l3.f27364a, (dagger.b) r3Var.m3.f27364a, (dagger.b) r3Var.L.f27364a, (dagger.b) r3Var.n3.f27364a, (dagger.b) r3Var.o3.f27364a, (dagger.b) r3Var.p3.f27364a, (dagger.b) r3Var.q3.f27364a, (dagger.b) r3Var.r3.f27364a, (dagger.b) r3Var.s3.f27364a, (dagger.b) r3Var.t3.f27364a, (dagger.b) r3Var.J.f27364a, (dagger.b) r3Var.u3.f27364a, (dagger.b) r3Var.v3.f27364a, (dagger.b) r3Var.y3.f27364a, (dagger.b) r3Var.c1.f27364a, (dagger.b) r3Var.z3.f27364a, (dagger.b) r3Var.A3.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) r3Var.B3.f27364a, (dagger.b) r3Var.C3.f27364a, (dagger.b) r3Var.D3.f27364a, (dagger.b) r3Var.E3.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) ((f3) r3Var.i4).get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) r3Var.f40233i.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) r3Var.r.get();
                return fVar;
            case 65:
                return da.k((String) r3Var.f40229e.get(), (String) r3Var.D2.get(), (String) r3Var.H.get());
            case 66:
                return "";
            case 67:
                return i9.C((String) r3Var.f40229e.get());
            case 68:
                return in.swiggy.android.food.pageviewmodels.a0.x((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 69:
                String str = (String) r3Var.f40229e.get();
                return n0.u(str, str);
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return in.swiggy.android.notificationkit.processors.b.D(r3Var.b);
            case 71:
                return new in.swiggy.android.dovoucher.utils.b();
            case 72:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) r3Var.f40227c.G3.get())));
            case 73:
                in.swiggy.android.mndutils.h hVar2 = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var9 = r3Var.f40227c;
                return new in.swiggy.android.discovery.usecases.e(hVar2, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var9.o.get(), (SharedPreferences) w1Var9.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) r3Var.f40229e.get(), (Handler) r3Var.x3.get());
            case 74:
                return new Handler(Looper.getMainLooper());
            case 75:
                f3 f3Var = (f3) r3Var.z4;
                w1 w1Var10 = r3Var.f40227c;
                return new in.swiggy.android.discovery.d((in.swiggy.android.discovery.collection.b) f3Var.get(), new in.swiggy.android.discovery.gifting.a(new in.swiggy.android.tejas.feature.aggregratedEntity.b(w1Var10.z(), (in.swiggy.android.commons.utils.a) w1Var10.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) r3Var.H3.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) r3Var.I3.get(), (in.swiggy.android.tejas.commons.transformers.c) r3Var.J3.get()), new com.google.android.gms.dynamic.d((in.swiggy.koordinates.compass.core.b) w1Var10.v.get(), (in.swiggy.android.tejas.feature.discovery.food.b) ((f3) r3Var.A4).get()), (in.swiggy.android.dosceneshome.repository.a) r3Var.L3.get(), (in.swiggy.android.instamart.repository.e) ((f3) r3Var.b4).get(), (in.swiggy.android.instamart.store.d) ((f3) r3Var.C4).get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
            case 76:
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(r3Var.f40227c.g0(), (in.swiggy.android.tejas.commons.transformers.c) r3Var.H3.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) r3Var.I3.get(), (in.swiggy.android.tejas.commons.transformers.c) r3Var.J3.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 77:
                return i9.j((fa) w1Var.r8.get());
            case 78:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 79:
                return g.f((fa) w1Var.r8.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                in.swiggy.android.tejas.feature.discovery.food.b bVar5 = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) r3Var.I3.get(), (Map) r3Var.K3.get());
                bVar5.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) r3Var.f40227c.J9.get();
                return bVar5;
            case 81:
                return da.d((fa) w1Var.r8.get());
            case 82:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) r3Var.H3.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) r3Var.I3.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i3), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 83:
                return new in.swiggy.android.instamart.store.d(w1Var.G(), (in.swiggy.android.instamart.store.f) ((f3) r3Var.B4).get(), (IFeatureFlags) w1Var.f40463h.get());
            case 84:
                return new in.swiggy.android.instamart.store.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get());
            case 85:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) ((f3) r3Var.b4).get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 86:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((f3) r3Var.F4).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(r3Var.M3);
                w1 w1Var11 = r3Var.f40227c;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var11.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var11.v9);
                return h1Var;
            case 87:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 88:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) ((f3) r3Var.b4).get(), (in.swiggy.android.instamart.repository.b) ((f3) r3Var.a4).get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) ((f3) r3Var.t4).get(), (in.swiggy.android.dosceneshome.repository.a) r3Var.L3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 89:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) r3Var.T3.get(), (in.swiggy.android.mndutils.interfaces.r) r3Var.Q3.get());
            case 90:
                Fragment fragment = (Fragment) r3Var.P3.get();
                dagger.a aVarA = dagger.internal.b.a(r3Var.Q3);
                w1 w1Var12 = r3Var.f40227c;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var12.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var12.H3);
                dagger.a aVarA4 = dagger.internal.b.a(r3Var.R3);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var12.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var12.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var12.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var12.Y);
                s3 s3Var3 = (s3) r3Var.U3;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(s3Var3.D), (in.swiggy.android.apputils.c0) w1Var12.s3.get(), dagger.internal.b.a(w1Var12.Ga));
                oVar.f42419l = dagger.internal.b.a(r3Var.S3);
                oVar.f42420m = dagger.internal.b.a(w1Var12.j3);
                oVar.n = dagger.internal.b.a(w1Var12.T1);
                oVar.o = dagger.internal.b.a(w1Var12.N);
                oVar.p = dagger.internal.b.a(w1Var12.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var12.r);
                w1 w1Var13 = s3Var3.b;
                in.swiggy.android.commonapp.navigator.c cVar8 = new in.swiggy.android.commonapp.navigator.c(dagger.internal.b.a(w1Var13.f40463h), dagger.internal.b.a(w1Var13.d2), dagger.internal.b.a(w1Var13.H3));
                cVar8.f31351c = (dagger.b) s3Var3.G.f27364a;
                cVar8.f31352d = dagger.internal.b.a(w1Var13.i3);
                cVar8.f31353e = (in.swiggy.android.imOverlay.multivariant.a) w1Var13.r5.get();
                cVar8.f31354f = (dagger.b) s3Var3.H.f27364a;
                cVar8.f31355g = (dagger.b) s3Var3.I.f27364a;
                oVar.s = Optional.of(cVar8);
                Optional.of(w1Var12.I0());
                oVar.t = dagger.internal.b.a(w1Var12.f40459d);
                oVar.u = (dagger.b) s3Var3.J.f27364a;
                oVar.v = (MutableLiveData) r3Var.f2.get();
                oVar.w = dagger.internal.b.a(w1Var12.f40463h);
                dagger.internal.b.a(w1Var12.f40465j);
                oVar.x = dagger.internal.b.a(w1Var12.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var12.Z.get();
                dagger.internal.b.a(w1Var12.v);
                oVar.z = dagger.internal.b.a(w1Var12.db);
                oVar.C = dagger.internal.b.a((f3) r3Var.J4);
                oVar.D = dagger.internal.b.a(w1Var12.O7);
                return oVar;
            case 91:
                SplitPageOverlayFragment splitPageOverlayFragment4 = r3Var.b;
                splitPageOverlayFragment4.getClass();
                return splitPageOverlayFragment4;
            case 92:
                return new in.swiggy.android.imOverlay.b((Fragment) r3Var.P3.get());
            case 93:
                in.swiggy.android.feature.header.location.b bVar6 = new in.swiggy.android.feature.header.location.b((Fragment) r3Var.P3.get());
                w1 w1Var14 = r3Var.f40227c;
                bVar6.b = (in.swiggy.android.navigation.a) ((s3) r3Var.U3).E.get();
                bVar6.f48932c = dagger.internal.b.a(w1Var14.f40463h);
                return bVar6;
            case 94:
                return in.swiggy.android.food.pageviewmodels.a0.l(r3Var.b, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (LocationManager) w1Var.g1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 95:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) r3Var.P3.get());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object f() {
        s3 s3Var = (s3) this.f39592c;
        t3 t3Var = (t3) this.f39594e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                in.swiggy.android.imPdp.viewmodels.h hVar = new in.swiggy.android.imPdp.viewmodels.h((in.swiggy.android.commonsui.lifecycle.a) t3Var.f40319e.get());
                w1 w1Var2 = t3Var.b;
                hVar.t = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                hVar.u = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                hVar.v = (dagger.b) t3Var.Y2.f27364a;
                hVar.w = (dagger.b) t3Var.Z2.f27364a;
                hVar.x = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
                hVar.y = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
                hVar.z = (in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var2.Aa.get();
                hVar.A = dagger.internal.b.a(t3Var.H2);
                hVar.B = dagger.internal.b.a(t3Var.f40317c.r);
                hVar.C = dagger.internal.b.a(t3Var.a3);
                hVar.D = dagger.internal.b.a(t3Var.f40323i);
                hVar.E = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                hVar.F = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
                hVar.G = (in.swiggy.android.imCart.y) w1Var2.E3.get();
                hVar.H = dagger.internal.b.a(t3Var.y);
                hVar.I = (in.swiggy.android.mxn.grid.nativemxn.j) t3Var.q.get();
                hVar.J = dagger.internal.b.a(t3Var.D2);
                hVar.K = dagger.internal.b.a(w1Var2.v);
                hVar.L = dagger.internal.b.a(t3Var.G2);
                hVar.M = (IFeatureFlags) w1Var2.f40463h.get();
                hVar.N = dagger.internal.b.a(w1Var2.o);
                hVar.O = dagger.internal.b.a(t3Var.g3);
                return hVar;
            case 1:
                IMPdpFragment iMPdpFragment = t3Var.f40316a;
                iMPdpFragment.getClass();
                in.swiggy.android.commonsui.lifecycle.a aVar = (in.swiggy.android.commonsui.lifecycle.a) iMPdpFragment.e2.getF87262a();
                com.facebook.appevents.internal.e.i(aVar);
                return aVar;
            case 2:
                return new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 3:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) t3Var.f40321g.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(t3Var.f40322h);
                w1 w1Var3 = t3Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var3.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var3.v9);
                return h1Var;
            case 4:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 5:
                in.swiggy.android.mxn.instamart.crossitems.c cVar = new in.swiggy.android.mxn.instamart.crossitems.c();
                in.swiggy.android.instamart.api.b bVarD = in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) t3Var.b.Z2.get());
                in.swiggy.android.instamart.transformers.b bVarC = t3Var.c();
                in.swiggy.android.tejas.api.c cVar2 = (in.swiggy.android.tejas.api.c) t3Var.f40325k.get();
                w1 w1Var4 = t3Var.b;
                cVar.f59801a = new androidx.camera.core.imagecapture.k(bVarD, bVarC, cVar2, new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i2));
                cVar.b = (in.swiggy.android.imCart.y) w1Var4.E3.get();
                cVar.f59802c = (in.swiggy.android.instamart.repository.k) w1Var4.Y.get();
                cVar.f59803d = (in.swiggy.android.viewmodelfactoryutils.l) t3Var.B2.get();
                cVar.f59804e = (in.swiggy.koordinates.compass.core.b) w1Var4.v.get();
                cVar.f59805f = (IFeatureFlags) w1Var4.f40463h.get();
                return cVar;
            case 6:
                return da.b((fa) w1Var.r8.get());
            case 7:
                return i9.h((fa) w1Var.r8.get());
            case 8:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.p((in.swiggy.android.viewmodelfactoryutils.e) t3Var.A2.get()), ImmutableMap.k(), w1Var.t(), (String) t3Var.f40326l.get());
            case 9:
                dagger.internal.e eVar = t3Var.f40327m;
                w1 w1Var5 = t3Var.b;
                in.swiggy.android.feature.listing.factories.c cVar3 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar.get(), (dagger.b) t3Var.s.f27364a, (dagger.b) t3Var.u.f27364a, (dagger.b) t3Var.v.f27364a, (dagger.b) t3Var.w.f27364a, (String) t3Var.f40326l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.mndutils.interfaces.p) s3Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) t3Var.y.get(), (String) t3Var.z.get(), (String) t3Var.A.get(), (dagger.b) t3Var.c2.f27364a, (dagger.b) t3Var.d2.f27364a, (dagger.b) t3Var.f2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) t3Var.g2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) t3Var.a2.f27364a, (dagger.b) t3Var.b2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) t3Var.h2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) t3Var.i2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(t3Var.a(), (dagger.b) t3Var.j2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), (in.swiggy.android.listingkit.interfaces.k) t3Var.f40317c.s.get(), (in.swiggy.android.gridsectionfactory.view.a) t3Var.p.get(), dagger.internal.b.a(w1Var5.E3), dagger.internal.b.a(w1Var5.La), (SharedPreferences) w1Var5.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) t3Var.k2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) t3Var.l2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) t3Var.m2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) t3Var.p2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) t3Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) t3Var.r2.f27364a)), ImmutableSet.p(t3Var.d()), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) t3Var.u2.f27364a, (dagger.b) t3Var.v2.f27364a)), dagger.internal.b.a(t3Var.w2), (dagger.b) t3Var.x2.f27364a, (dagger.b) t3Var.y2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) t3Var.z2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.listingkit.utils.f(t3Var.b()));
                cVar3.W = (in.swiggy.android.apputils.d0) w1Var5.l3.get();
                return cVar3;
            case 10:
                return new in.swiggy.android.mxn.analytics.c((String) t3Var.f40326l.get());
            case 11:
                return "store-item-view-instamart";
            case 12:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) t3Var.n.get();
                bVar.getClass();
                return bVar;
            case 13:
                return new io.reactivex.processors.c();
            case 14:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) t3Var.p.get());
            case 15:
                t3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 16:
                IMPdpFragment iMPdpFragment2 = t3Var.f40316a;
                iMPdpFragment2.getClass();
                in.swiggy.android.listingkit.handlers.c cVar4 = (in.swiggy.android.listingkit.handlers.c) iMPdpFragment2.u1();
                com.facebook.appevents.internal.e.i(cVar4);
                return cVar4;
            case 17:
            case 21:
            case 33:
                return null;
            case 18:
                io.reactivex.disposables.a aVar2 = (io.reactivex.disposables.a) t3Var.x.get();
                aVar2.getClass();
                return aVar2;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new io.reactivex.disposables.a();
            case 20:
                return "";
            case 22:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 23:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 24:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 25:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 26:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 28:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 29:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 30:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 31:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 32:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 34:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                t3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar3 = new in.swiggy.android.dovoucher.factory.a(0);
                aVar3.b = (dagger.b) t3Var.g1.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar3);
                bVarN.f73057c = (dagger.b) t3Var.x1.f27364a;
                w1 w1Var6 = t3Var.b;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar2 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get());
                bVar2.f72382c = (dagger.b) t3Var.y1.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA2, GridMealsSection.class, bVar2);
                aVarV.b = (dagger.b) t3Var.C1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) t3Var.T1.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) t3Var.V1.f27364a;
                aVarA.b = (dagger.b) t3Var.W1.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var6.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var6.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var6.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var6.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) t3Var.X1.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var6), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var6.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get(), da.c(w1Var6)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), 0));
                s3 s3Var2 = t3Var.f40317c;
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) s3Var2.s.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), t3Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var6.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get(), w1Var6.n0(), dagger.internal.b.a(w1Var6.Y), (in.swiggy.android.listingkit.interfaces.k) s3Var2.s.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), t3Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var6.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), (in.swiggy.android.instamart.repository.d) w1Var6.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(t3Var.a(), da.c(w1Var6), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t3Var.Z1.get(), (dagger.b) t3Var.J.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA2.a());
            case 36:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 37:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 38:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 39:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 40:
                t3Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(10);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case RequestError.NO_DEV_KEY /* 41 */:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) t3Var.J.f27364a, (io.reactivex.internal.disposables.a) t3Var.y.get());
                dVar.f74521e = t3Var.a();
                s3 s3Var3 = t3Var.f40317c;
                dVar.f74522f = (in.swiggy.android.dish.impl.a) s3Var3.v.get();
                w1 w1Var7 = t3Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var7.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var7.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var7.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) s3Var3.w.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) t3Var.r.get();
                return dVar;
            case 42:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var.A1.get();
                aVar4.getClass();
                bVar3.b = aVar4;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var.A1.get();
                aVar5.getClass();
                bVar4.b = aVar5;
                return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
            case 43:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar5 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar7 = (in.swiggy.android.cartkit.interfaces.a) s3Var.D.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar6 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var8 = t3Var.b;
                w1 w1Var9 = t3Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar5, jVar, iVar, aVar6, aVar7, kVar2, bVar5, bVar6, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var8.f40463h.get()), (ICartServiceProvider) s3Var.x.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) t3Var.t.get(), (in.swiggy.android.dishkit.interfaces.a) s3Var.w.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) t3Var.y.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var9.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var9.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) t3Var.r.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 44:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var.A1.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var.A1.get();
                aVar11.getClass();
                aVar10.b = aVar11;
                return ImmutableMap.l(rxWidgetType3, aVar8, rxWidgetType4, aVar10);
            case 45:
                t3Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                t3 t3Var2 = t3Var.f40318d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var2.A1.get();
                aVar12.getClass();
                cVar6.b = aVar12;
                n0VarA4.b(obj, cVar6);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var2.A1.get();
                aVar13.getClass();
                cVar7.b = aVar13;
                n0VarA4.b(obj2, cVar7);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var2.A1.get();
                aVar14.getClass();
                cVar8.b = aVar14;
                n0VarA4.b(obj3, cVar8);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var2.A1.get();
                aVar15.getClass();
                cVar9.b = aVar15;
                n0VarA4.b(obj4, cVar9);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var2.A1.get();
                aVar16.getClass();
                cVar10.b = aVar16;
                n0VarA4.b(obj5, cVar10);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) t3Var2.A1.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 46:
                t3Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 47:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar17 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                w1 w1Var10 = t3Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar17, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var10.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get(), t3Var.Y1, (IFeatureFlags) w1Var10.f40463h.get(), dagger.internal.b.a(w1Var10.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var10.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var10.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get(), (SharedPreferences) w1Var10.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var10.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var10.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var10.Y.get(), t3Var.r, w1Var10.P0(), (in.swiggy.android.analytics.impl.a) w1Var10.Q.get(), w1Var10.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get(), dagger.internal.b.a(w1Var10.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) t3Var.C0.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var10.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var10.Z.get(), w1Var10.n0(), w1Var10.H(), w1Var10.J0(), (in.swiggy.android.imCart.u) w1Var10.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) t3Var.f40317c.s.get(), (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var10.y9.get(), w1Var10.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get(), (in.swiggy.android.apputils.c0) w1Var10.s3.get()));
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) t3Var.y.get());
            case 49:
                return new in.swiggy.android.listingkit.utils.f(t3Var.b());
            case 50:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 51:
                return new MutableLiveData();
            case 52:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 53:
                return l0.a();
            case 54:
                w1 w1Var11 = t3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var11.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var11.r.get()));
            case 55:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) s3Var.s.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 56:
                return new in.swiggy.android.instamart.repository.f(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) t3Var.b.Z2.get()), t3Var.c(), (in.swiggy.android.tejas.api.c) t3Var.f40325k.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) t3Var.b.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(objArr4 == true ? 1 : 0, i2));
            case 57:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 58:
                return new in.swiggy.android.imPdp.clicknavigation.b();
            case 59:
                return ImmutableSet.p(t3Var.d());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) t3Var.u2.f27364a, (dagger.b) t3Var.v2.f27364a));
            case 61:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.productdetailscta.b((dagger.b) t3Var.K2.f27364a));
            case 62:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.colorvariant.c((dagger.b) t3Var.M2.f27364a));
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.imagevariant.c((dagger.b) t3Var.O2.f27364a));
            case 64:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.quantityvariant.c((dagger.b) t3Var.Q2.f27364a));
            case 65:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.sizevariant.c((dagger.b) t3Var.S2.f27364a));
            case 66:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(t3Var.p), dagger.internal.b.a(t3Var.U2));
            case 67:
                t3Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 68:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.multivariant.a((dagger.b) t3Var.W2.f27364a));
            case 69:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) t3Var.b3.get(), (in.swiggy.android.instamart.repository.b) t3Var.c3.get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) t3Var.e2.get(), (in.swiggy.android.dosceneshome.repository.a) t3Var.f3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.instamart.repository.e(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) t3Var.b.Z2.get()), t3Var.c(), (in.swiggy.android.tejas.api.c) t3Var.f40325k.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) t3Var.b.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(objArr5 == true ? 1 : 0, i2), (IFeatureFlags) w1Var.f40463h.get());
            case 71:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 72:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) t3Var.d3.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) t3Var.e3.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i3), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 73:
                return i9.j((fa) w1Var.r8.get());
            case 74:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 75:
                in.swiggy.android.feature.header.location.b bVar7 = new in.swiggy.android.feature.header.location.b((Fragment) t3Var.i3.get());
                w1 w1Var12 = t3Var.b;
                bVar7.b = (in.swiggy.android.navigation.a) t3Var.f40317c.E.get();
                bVar7.f48932c = dagger.internal.b.a(w1Var12.f40463h);
                return bVar7;
            case 76:
                IMPdpFragment iMPdpFragment3 = t3Var.f40316a;
                iMPdpFragment3.getClass();
                return iMPdpFragment3;
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object g() {
        w3 w3Var = (w3) this.f39592c;
        x3 x3Var = (x3) this.f39594e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                in.swiggy.android.instamartcommons.imReels.fragment.k kVar = new in.swiggy.android.instamartcommons.imReels.fragment.k((in.swiggy.android.instamart.repository.d) w1Var.cb.get());
                w1 w1Var2 = x3Var.b;
                kVar.f55168f = dagger.internal.b.a(w1Var2.t);
                kVar.f55169g = dagger.internal.b.a(x3Var.f40558h);
                kVar.f55170h = dagger.internal.b.a(w1Var2.v);
                kVar.f55171i = dagger.internal.b.a(w1Var2.r);
                kVar.f55172j = dagger.internal.b.a(w1Var2.K7);
                kVar.f55173k = dagger.internal.b.a(w1Var2.L7);
                kVar.f55174l = dagger.internal.b.a(w1Var2.Y);
                kVar.f55175m = dagger.internal.b.a(w1Var2.E3);
                kVar.n = dagger.internal.b.a(x3Var.f40561k);
                kVar.o = dagger.internal.b.a(w1Var2.N);
                kVar.p = (IFeatureFlags) w1Var2.f40463h.get();
                kVar.q = dagger.internal.b.a(w1Var2.f40465j);
                kVar.z = dagger.internal.b.a(x3Var.f40562l);
                return kVar;
            case 1:
                return new in.swiggy.android.instamartcommons.imReels.usecase.a((in.swiggy.android.instamart.repository.e) x3Var.f40557g.get(), w1Var.O0());
            case 2:
                w1 w1Var3 = x3Var.b;
                w1 w1Var4 = x3Var.b;
                return new in.swiggy.android.instamart.repository.e(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) w1Var3.Z2.get()), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) x3Var.f40555e.get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.tejas.api.c) x3Var.f40556f.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i2), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return da.b((fa) w1Var.r8.get());
            case 4:
                return i9.h((fa) w1Var.r8.get());
            case 5:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) x3Var.f40559i.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(x3Var.f40560j);
                w1 w1Var5 = x3Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var5.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var5.v9);
                return h1Var;
            case 6:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 7:
                return new in.swiggy.android.instamartcommons.imReels.player.d();
            case 8:
                return new in.swiggy.android.instamartcommons.imReels.factory.a((in.swiggy.android.feature.listing.factories.c) x3Var.A2.get());
            case 9:
                dagger.internal.e eVar = x3Var.o;
                w1 w1Var6 = x3Var.b;
                in.swiggy.android.feature.listing.factories.c cVar = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar.get(), (dagger.b) x3Var.v.f27364a, (dagger.b) x3Var.x.f27364a, (dagger.b) x3Var.y.f27364a, (dagger.b) x3Var.z.f27364a, (String) w3Var.f40487h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.mndutils.interfaces.p) w3Var.f40485f.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) w3Var.f40489j.get(), (String) x3Var.A.get(), (String) x3Var.B.get(), (dagger.b) x3Var.d2.f27364a, (dagger.b) x3Var.e2.f27364a, (dagger.b) x3Var.f2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) x3Var.g2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) x3Var.b2.f27364a, (dagger.b) x3Var.c2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) x3Var.h2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) x3Var.i2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(x3Var.a(), (dagger.b) x3Var.j2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), (in.swiggy.android.listingkit.interfaces.k) x3Var.f40553c.f40486g.get(), (in.swiggy.android.gridsectionfactory.view.a) x3Var.r.get(), dagger.internal.b.a(w1Var6.E3), dagger.internal.b.a(w1Var6.La), (SharedPreferences) w1Var6.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) x3Var.k2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) x3Var.l2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) x3Var.m2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) x3Var.p2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) x3Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) x3Var.r2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var6.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get(), (in.swiggy.android.mvvm.services.k) w1Var6.r.get(), (dagger.b) x3Var.s2.f27364a, (dagger.b) x3Var.t2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) x3Var.u2.f27364a, (dagger.b) x3Var.v2.f27364a)), dagger.internal.b.a(x3Var.w2), (dagger.b) x3Var.x2.f27364a, (dagger.b) x3Var.y2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) x3Var.z2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.listingkit.utils.f(x3Var.b()));
                cVar.W = (in.swiggy.android.apputils.d0) w1Var6.l3.get();
                return cVar;
            case 10:
                return new in.swiggy.android.mxn.analytics.c((String) x3Var.f40553c.f40487h.get());
            case 11:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) x3Var.p.get();
                bVar.getClass();
                return bVar;
            case 12:
                return new io.reactivex.processors.c();
            case 13:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) x3Var.r.get());
            case 14:
                x3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 15:
                return Boolean.FALSE;
            case 16:
                ImReelsFragment imReelsFragment = x3Var.f40552a;
                imReelsFragment.getClass();
                in.swiggy.android.listingkit.handlers.c cVar2 = (in.swiggy.android.listingkit.handlers.c) imReelsFragment.u1();
                com.facebook.appevents.internal.e.i(cVar2);
                return cVar2;
            case 17:
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 31:
                return null;
            case 18:
                return "";
            case 20:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 21:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 22:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 23:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 24:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 25:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 26:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 28:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 29:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 30:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 32:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 33:
                x3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
                aVar.b = (dagger.b) x3Var.p1.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar);
                bVarN.f73057c = (dagger.b) x3Var.y1.f27364a;
                w1 w1Var7 = x3Var.b;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar2 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get());
                bVar2.f72382c = (dagger.b) x3Var.A1.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA2, GridMealsSection.class, bVar2);
                aVarV.b = (dagger.b) x3Var.T1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) x3Var.U1.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) x3Var.W1.f27364a;
                aVarA.b = (dagger.b) x3Var.X1.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var7.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var7.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) x3Var.Y1.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var7), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), da.c(w1Var7)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), 0));
                w3 w3Var2 = x3Var.f40553c;
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) w3Var2.f40486g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), x3Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), w1Var7.n0(), dagger.internal.b.a(w1Var7.Y), (in.swiggy.android.listingkit.interfaces.k) w3Var2.f40486g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), x3Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var7.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), (in.swiggy.android.instamart.repository.d) w1Var7.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(x3Var.a(), da.c(w1Var7), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) x3Var.a2.get(), (dagger.b) x3Var.K.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA2.a());
            case 34:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 36:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 37:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 38:
                x3Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(10);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 39:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) x3Var.K.f27364a, (io.reactivex.internal.disposables.a) w3Var.f40489j.get());
                dVar.f74521e = x3Var.a();
                w3 w3Var3 = x3Var.f40553c;
                dVar.f74522f = (in.swiggy.android.dish.impl.a) w3Var3.f40490k.get();
                w1 w1Var8 = x3Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var8.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var8.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var8.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) w3Var3.f40491l.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) x3Var.u.get();
                return dVar;
            case 40:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var.C1.get();
                aVar2.getClass();
                bVar3.b = aVar2;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var.C1.get();
                aVar3.getClass();
                bVar4.b = aVar3;
                return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
            case RequestError.NO_DEV_KEY /* 41 */:
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar5 = (in.swiggy.android.cartkit.interfaces.a) w3Var.x.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar6 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var9 = x3Var.b;
                w1 w1Var10 = x3Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar2, cVar3, jVar, iVar, aVar4, aVar5, kVar3, bVar5, bVar6, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var9.f40463h.get()), (ICartServiceProvider) w3Var.f40492m.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) w3Var.f40488i.get(), (in.swiggy.android.dishkit.interfaces.a) w3Var.f40491l.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) w3Var.f40489j.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var10.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var10.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) x3Var.u.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 42:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var.C1.get();
                aVar7.getClass();
                aVar6.b = aVar7;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var.C1.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                return ImmutableMap.l(rxWidgetType3, aVar6, rxWidgetType4, aVar8);
            case 43:
                x3Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                x3 x3Var2 = x3Var.f40554d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var2.C1.get();
                aVar10.getClass();
                cVar4.b = aVar10;
                n0VarA4.b(obj, cVar4);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var2.C1.get();
                aVar11.getClass();
                cVar5.b = aVar11;
                n0VarA4.b(obj2, cVar5);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var2.C1.get();
                aVar12.getClass();
                cVar6.b = aVar12;
                n0VarA4.b(obj3, cVar6);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var2.C1.get();
                aVar13.getClass();
                cVar7.b = aVar13;
                n0VarA4.b(obj4, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var2.C1.get();
                aVar14.getClass();
                cVar8.b = aVar14;
                n0VarA4.b(obj5, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) x3Var2.C1.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 44:
                x3Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 45:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar15 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var11 = x3Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar15, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var11.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get(), x3Var.Z1, (IFeatureFlags) w1Var11.f40463h.get(), dagger.internal.b.a(w1Var11.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var11.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var11.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var11.r.get(), (SharedPreferences) w1Var11.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var11.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var11.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var11.Y.get(), x3Var.u, w1Var11.P0(), (in.swiggy.android.analytics.impl.a) w1Var11.Q.get(), w1Var11.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get(), dagger.internal.b.a(w1Var11.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) x3Var.c1.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var11.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var11.Z.get(), w1Var11.n0(), w1Var11.H(), w1Var11.J0(), (in.swiggy.android.imCart.u) w1Var11.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) x3Var.f40553c.f40486g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var11.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var11.y9.get(), w1Var11.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var11.o.get(), (in.swiggy.android.apputils.c0) w1Var11.s3.get()));
            case 46:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) w3Var.f40489j.get());
            case 47:
                return new in.swiggy.android.listingkit.utils.f(x3Var.b());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 49:
                return new MutableLiveData();
            case 50:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 51:
                return l0.a();
            case 52:
                w1 w1Var12 = x3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var12.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var12.r.get()));
            case 53:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 54:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) x3Var.I2.get(), (in.swiggy.android.mndutils.interfaces.r) x3Var.E2.get());
            case 55:
                Fragment fragment = (Fragment) x3Var.C2.get();
                dagger.a aVarA2 = dagger.internal.b.a(x3Var.E2);
                w1 w1Var13 = x3Var.b;
                dagger.a aVarA3 = dagger.internal.b.a(w1Var13.K8);
                dagger.a aVarA4 = dagger.internal.b.a(w1Var13.H3);
                dagger.a aVarA5 = dagger.internal.b.a(x3Var.F2);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var13.J6);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var13.N);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var13.E3);
                dagger.a aVarA9 = dagger.internal.b.a(w1Var13.Y);
                w3 w3Var4 = x3Var.f40553c;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, aVarA9, dagger.internal.b.a(w3Var4.x), (in.swiggy.android.apputils.c0) w1Var13.s3.get(), dagger.internal.b.a(w1Var13.Ga));
                oVar.f42419l = dagger.internal.b.a(x3Var.G2);
                oVar.f42420m = dagger.internal.b.a(w1Var13.j3);
                oVar.n = dagger.internal.b.a(w1Var13.T1);
                oVar.o = dagger.internal.b.a(w1Var13.N);
                oVar.p = dagger.internal.b.a(w1Var13.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var13.r);
                w1 w1Var14 = w3Var4.b;
                in.swiggy.android.commonapp.navigator.c cVar9 = new in.swiggy.android.commonapp.navigator.c(dagger.internal.b.a(w1Var14.f40463h), dagger.internal.b.a(w1Var14.d2), dagger.internal.b.a(w1Var14.H3));
                cVar9.f31351c = (dagger.b) w3Var4.t.f27364a;
                cVar9.f31352d = dagger.internal.b.a(w1Var14.i3);
                cVar9.f31353e = (in.swiggy.android.imOverlay.multivariant.a) w1Var14.r5.get();
                cVar9.f31354f = (dagger.b) w3Var4.u.f27364a;
                cVar9.f31355g = (dagger.b) w3Var4.v.f27364a;
                oVar.s = Optional.of(cVar9);
                Optional.of(w1Var13.I0());
                oVar.t = dagger.internal.b.a(w1Var13.f40459d);
                oVar.u = (dagger.b) w3Var4.w.f27364a;
                oVar.v = (MutableLiveData) x3Var.g2.get();
                oVar.w = dagger.internal.b.a(w1Var13.f40463h);
                dagger.internal.b.a(w1Var13.f40465j);
                oVar.x = dagger.internal.b.a(w1Var13.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var13.Z.get();
                dagger.internal.b.a(w1Var13.v);
                oVar.z = dagger.internal.b.a(w1Var13.db);
                oVar.C = dagger.internal.b.a(x3Var.H2);
                oVar.D = dagger.internal.b.a(w1Var13.O7);
                return oVar;
            case 56:
                ImReelsFragment imReelsFragment2 = x3Var.f40552a;
                imReelsFragment2.getClass();
                return imReelsFragment2;
            case 57:
                return new in.swiggy.android.imOverlay.b((WeakReference) x3Var.D2.get());
            case 58:
                ImReelsFragment imReelsFragment3 = x3Var.f40552a;
                imReelsFragment3.getClass();
                return new WeakReference(imReelsFragment3);
            case 59:
                in.swiggy.android.feature.header.location.b bVar7 = new in.swiggy.android.feature.header.location.b((Fragment) x3Var.C2.get());
                w1 w1Var15 = x3Var.b;
                bVar7.b = (in.swiggy.android.navigation.a) x3Var.f40553c.E.get();
                bVar7.f48932c = dagger.internal.b.a(w1Var15.f40463h);
                return bVar7;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                ImReelsFragment imReelsFragment4 = x3Var.f40552a;
                in.swiggy.koordinates.compass.core.b bVar8 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar16 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                imReelsFragment4.getClass();
                bVar8.getClass();
                locationManager.getClass();
                aVar16.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(imReelsFragment4, bVar8, locationManager, aVar16);
            case 61:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) x3Var.C2.get());
            case 62:
                in.swiggy.android.feature.web.a aVar17 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                ImReelsFragment imReelsFragment5 = x3Var.f40552a;
                in.swiggy.android.deeplink.c cVar10 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar18 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar17.getClass();
                imReelsFragment5.getClass();
                cVar10.getClass();
                sharedPreferences2.getClass();
                aVar18.getClass();
                return new in.swiggy.android.discovery.services.a(aVar17, imReelsFragment5, cVar10, sharedPreferences2, "", aVar18);
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object h() {
        a4 a4Var = (a4) this.f39594e;
        z3 z3Var = (z3) this.f39592c;
        int i2 = this.f39593d;
        int i3 = i2 / 100;
        int i4 = 1;
        w1 w1Var = this.b;
        if (i3 == 0) {
            int i5 = 3;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            switch (i2) {
                case 0:
                    in.swiggy.android.irctc.fragment.d dVarD = in.swiggy.android.food.pageviewmodels.a0.d((SharedPreferences) w1Var.f40459d.get(), w1Var.A(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                    a4.c(a4Var, dVarD);
                    return dVarD;
                case 1:
                    return new in.swiggy.android.ratingkit.a((SharedPreferences) w1Var.f40459d.get());
                case 2:
                    return i9.j((fa) w1Var.r8.get());
                case 3:
                    return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
                case 4:
                    return g.f((fa) w1Var.r8.get());
                case 5:
                    return new in.swiggy.android.tejas.feature.relevance.b(a4Var.t(), (in.swiggy.android.tejas.commons.transformers.c) a4Var.f39317j.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) a4Var.f39318k.get(), (in.swiggy.android.tejas.commons.transformers.c) a4Var.f39319l.get());
                case 6:
                    return in.swiggy.android.food.pageviewmodels.a0.q(a4Var.f39309a);
                case 7:
                    return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 8:
                    return new in.swiggy.android.viewmodelfactoryutils.l(a4Var.K(), ImmutableMap.k(), w1Var.t(), (String) a4Var.q.get());
                case 9:
                    in.swiggy.android.feature.listing.factories.f fVarH = in.swiggy.android.discovery.utils.cache.k.h((in.swiggy.android.listingkit.interfaces.e) a4Var.t.get(), (in.swiggy.android.listingkit.interfaces.e) a4Var.u.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) a4Var.q.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) a4Var.v.get(), (dagger.b) a4Var.J.get(), (dagger.b) a4Var.I.get(), (dagger.b) a4Var.K.get(), (dagger.b) a4Var.L.get(), (dagger.b) a4Var.N.get(), (dagger.b) a4Var.O.get(), (dagger.b) a4Var.P.get(), (dagger.b) a4Var.A0.get(), (dagger.b) a4Var.C0.get(), (dagger.b) a4Var.c1.get(), (dagger.b) a4Var.e1.get(), (dagger.b) a4Var.g1.get(), (dagger.b) a4Var.p1.get(), (dagger.b) a4Var.y1.get(), (dagger.b) a4Var.A1.get(), (dagger.b) a4Var.C1.get(), (dagger.b) a4Var.T1.get(), (dagger.b) a4Var.U1.get(), (dagger.b) a4Var.V1.get(), (dagger.b) a4Var.X1.get(), (dagger.b) a4Var.Y1.get(), (dagger.b) a4Var.Z1.get(), (dagger.b) a4Var.b2.get(), (dagger.b) a4Var.c2.get(), (dagger.b) a4Var.d2.get(), (dagger.b) a4Var.i2.get(), (dagger.b) a4Var.j2.get(), (dagger.b) a4Var.k2.get(), (dagger.b) a4Var.l2.get(), (dagger.b) a4Var.m2.get(), (dagger.b) a4Var.o2.get(), (dagger.b) a4Var.p2.get(), (dagger.b) a4Var.q2.get(), (dagger.b) a4Var.r2.get(), (dagger.b) a4Var.w2.get(), (dagger.b) a4Var.B2.get(), (dagger.b) a4Var.C2.get(), (dagger.b) a4Var.D2.get(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) a4Var.F2.get(), (dagger.b) a4Var.G2.get(), (dagger.b) a4Var.H2.get(), (dagger.b) a4Var.I2.get());
                    a4.e(a4Var, fVarH);
                    return fVarH;
                case 10:
                    return in.swiggy.android.food.pageviewmodels.a0.D((String) a4Var.q.get(), (String) a4Var.r.get(), (String) a4Var.s.get(), new in.swiggy.android.mxn.analytics.c((String) a4Var.q.get()), (SharedPreferences) w1Var.f40459d.get());
                case 11:
                    return "irctc_food_screen";
                case 12:
                    IrctcFragment irctcFragment = a4Var.f39309a;
                    irctcFragment.getClass();
                    return ((in.swiggy.android.irctc.fragment.d) irctcFragment.u1()).t3;
                case 13:
                    IrctcFragment irctcFragment2 = a4Var.f39309a;
                    irctcFragment2.getClass();
                    return ((in.swiggy.android.irctc.fragment.d) irctcFragment2.u1()).u3;
                case 14:
                    return in.swiggy.android.feature.suggester.fragment.a.z((String) a4Var.q.get());
                case 15:
                    return in.swiggy.android.food.pageviewmodels.a0.y((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 16:
                    return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 17:
                    return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 18:
                    return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
                case 20:
                    return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 21:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
                case 22:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
                case 23:
                    return in.swiggy.android.food.pageviewmodels.a0.v();
                case 24:
                    IrctcFragment irctcFragment3 = a4Var.f39309a;
                    irctcFragment3.getClass();
                    return (in.swiggy.android.listingkit.handlers.a) irctcFragment3.u1();
                case 25:
                    return in.swiggy.android.food.pageviewmodels.a0.p((String) a4Var.q.get());
                case 26:
                    IrctcFragment irctcFragment4 = a4Var.f39309a;
                    irctcFragment4.getClass();
                    return (in.swiggy.android.listingkit.handlers.c) irctcFragment4.u1();
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    IrctcFragment irctcFragment5 = a4Var.f39309a;
                    irctcFragment5.getClass();
                    return (in.swiggy.android.facets.a) irctcFragment5.u1();
                case 28:
                    return in.swiggy.android.feature.suggester.fragment.a.x();
                case 29:
                    io.reactivex.processors.b bVar = (io.reactivex.processors.b) a4Var.D.get();
                    in.swiggy.android.feature.suggester.fragment.a.r(bVar);
                    return bVar;
                case 30:
                    return in.swiggy.android.feature.suggester.fragment.a.p(a4Var.f39309a);
                case 31:
                    return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                case 32:
                    return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(a4Var.f2), dagger.internal.b.a(a4Var.g2));
                case 33:
                    return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) a4Var.p());
                case 34:
                    return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) a4Var.L());
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    return new in.swiggy.android.dovoucher.utils.b();
                case 36:
                    return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(a4Var.g());
                case 37:
                    return new in.swiggy.android.discovery.usecases.e((in.swiggy.android.mndutils.h) w1Var.q9.get(), a4Var.x(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) a4Var.q.get(), (Handler) a4Var.t2.get());
                case 38:
                    return in.swiggy.android.feature.suggester.fragment.a.t();
                case 39:
                    return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 40:
                    return in.swiggy.android.food.pageviewmodels.a0.h();
                case RequestError.NO_DEV_KEY /* 41 */:
                    IrctcFragment irctcFragment6 = a4Var.f39309a;
                    irctcFragment6.getClass();
                    return (in.swiggy.android.dishkit.interfaces.a) irctcFragment6.u1();
                case 42:
                    return a4Var.s();
                case 43:
                    in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) a4Var.E.get(), (io.reactivex.internal.disposables.a) a4Var.W1.get());
                    a4.d(a4Var, dVarA);
                    return dVarA;
                case 44:
                    return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) a4Var.f2.get());
                case 45:
                    in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) a4Var.L2.get(), (dagger.b) a4Var.M2.get(), (dagger.b) a4Var.O2.get(), (dagger.b) a4Var.P2.get(), (dagger.b) a4Var.Q2.get(), (String) a4Var.q.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) a4Var.W1.get(), (String) a4Var.s.get(), (String) a4Var.R2.get(), (dagger.b) a4Var.K3.get(), (dagger.b) a4Var.L3.get(), (dagger.b) a4Var.O3.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) a4Var.c0.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) a4Var.I3.get(), (dagger.b) a4Var.J3.get(), a4Var.z(), a4Var.E(), a4Var.B(), a4Var.G(), a4Var.D(), a4Var.y(), a4Var.I(), a4Var.C(), a4Var.A(), a4Var.F(), a4Var.H(), dagger.internal.b.a(a4Var.f4), (dagger.b) a4Var.g4.get(), (dagger.b) a4Var.h4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), a4Var.J(), a4Var.n(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) a4Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(a4Var.m()));
                    a4.b(a4Var, cVarC);
                    return cVarC;
                case 46:
                    return in.swiggy.android.feature.suggester.fragment.a.k((String) a4Var.q.get(), (String) a4Var.r.get(), (String) a4Var.s.get(), new in.swiggy.android.mxn.analytics.c((String) a4Var.q.get()), (SharedPreferences) w1Var.f40459d.get());
                case 47:
                case 51:
                case 52:
                case 83:
                case 88:
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    IrctcFragment irctcFragment7 = a4Var.f39309a;
                    irctcFragment7.getClass();
                    return ((in.swiggy.android.irctc.fragment.d) irctcFragment7.u1()).t3;
                case 49:
                    return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
                case 50:
                    return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 53:
                    return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
                case 54:
                    return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) a4Var.o());
                case 55:
                    return new in.swiggy.android.widgetitem.dishfirst.kit.c();
                case 56:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.b();
                case 57:
                    return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 58:
                    return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 59:
                    return a4Var.r();
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    return ImmutableMap.l(RxWidgetType.CHICLET, a4Var.v(), RxWidgetType.GRID_RESTAURANT, a4Var.w());
                case 61:
                    return new in.swiggy.android.widget.grid.rxcards.dependencies.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cartkit.interfaces.a) z3Var.f40697m.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) a4Var.b.f40463h.get()), (ICartServiceProvider) z3Var.f40695k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) a4Var.F.get(), (in.swiggy.android.dishkit.interfaces.a) a4Var.z2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) a4Var.b.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) a4Var.W1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) a4Var.b.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(0), new in.swiggy.android.mxn.feature.floatingwidget.view.a(28), new in.swiggy.android.mxn_common.helpers.b(29), new in.swiggy.android.mxn.feature.floatingwidget.view.a(29), w1Var.j0(), w1Var.i0(), a4Var.u(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) a4Var.Y.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), a4Var.M(), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                case 62:
                    RxWidgetType rxWidgetType = RxWidgetType.RESTAURANT_COLLECTION;
                    a4Var.getClass();
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var.v3.get();
                    aVar2.getClass();
                    aVar.b = aVar2;
                    RxWidgetType rxWidgetType2 = RxWidgetType.SIMILAR_CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var.v3.get();
                    aVar4.getClass();
                    aVar3.b = aVar4;
                    return ImmutableMap.l(rxWidgetType, aVar, rxWidgetType2, aVar3);
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    return Optional.of(dagger.internal.b.a(a4Var.A3));
                case 64:
                    in.swiggy.android.widget.grid.rxcards.factory.b bVar2 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) a4Var.y3.get(), (in.swiggy.android.listingkit.interfaces.e) a4Var.z3.get(), (in.swiggy.android.listingkit.handlers.c) a4Var.Y.get(), (String) a4Var.q.get(), (io.reactivex.internal.disposables.a) a4Var.W1.get(), ((Boolean) z3Var.n.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                    a4Var.l(bVar2);
                    return bVar2;
                case 65:
                    String str = (String) a4Var.q.get();
                    String str2 = (String) a4Var.r.get();
                    String str3 = (String) a4Var.s.get();
                    in.swiggy.android.mxn.analytics.c cVar = new in.swiggy.android.mxn.analytics.c((String) a4Var.q.get());
                    SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                    str.getClass();
                    sharedPreferences.getClass();
                    return new in.swiggy.android.mxn.analytics.d(str, str2, str3, cVar, sharedPreferences);
                case 66:
                    String str4 = (String) a4Var.q.get();
                    in.swiggy.android.repositories.listing.d dVar = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
                    String str5 = (String) a4Var.r.get();
                    str4.getClass();
                    dVar.getClass();
                    return new in.swiggy.android.feature.landing.analytics.a(str4, dVar, str5);
                case 67:
                    a4Var.getClass();
                    com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
                    Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                    a4 a4Var2 = a4Var.f39311d;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var2.v3.get();
                    aVar5.getClass();
                    cVar2.b = aVar5;
                    n0VarA.b(obj, cVar2);
                    Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var2.v3.get();
                    aVar6.getClass();
                    cVar3.b = aVar6;
                    n0VarA.b(obj2, cVar3);
                    k0.s(n0VarA, RxWidgetType.FAVOURITE_DLS_CHICLET);
                    Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var2.v3.get();
                    aVar7.getClass();
                    cVar4.b = aVar7;
                    n0VarA.b(obj3, cVar4);
                    Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                    int i6 = 2;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var2.v3.get();
                    aVar8.getClass();
                    cVar5.b = aVar8;
                    n0VarA.b(obj4, cVar5);
                    in.swiggy.android.compose.screen.host.o6.v(n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                    Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var2.v3.get();
                    aVar9.getClass();
                    cVar6.b = aVar9;
                    n0VarA.b(obj5, cVar6);
                    return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) a4Var2.v3.get(), n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i6));
                case 68:
                    a4Var.getClass();
                    com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                    m0.B(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                    l0.C(n0VarA2, DinersoneRestaurantType.MINIATURE);
                    l0.y(n0VarA2, DinersoneRestaurantType.FEATURED);
                    m0.C(n0VarA2, DinersoneRestaurantType.NEARBY);
                    l0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX);
                    l0.D(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                    m0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                    return m0.a(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
                case 69:
                    in.swiggy.android.mxn.feature.floatingwidget.view.a aVar10 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                    w1 w1Var2 = a4Var.b;
                    return in.swiggy.android.widget.grid.rxcards.view.di.a.a(aVar10, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var2.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), a4Var.G3, (IFeatureFlags) w1Var2.f40463h.get(), dagger.internal.b.a(w1Var2.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var2.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var2.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), a4Var.Y, w1Var2.P0(), (in.swiggy.android.analytics.impl.a) w1Var2.Q.get(), w1Var2.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), dagger.internal.b.a(w1Var2.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) a4Var.m3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var2.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var2.Z.get(), w1Var2.n0(), w1Var2.H(), w1Var2.J0(), (in.swiggy.android.imCart.u) w1Var2.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) a4Var.f39310c.f40692h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var2.y9.get(), w1Var2.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.apputils.c0) w1Var2.s3.get()));
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) a4Var.W1.get());
                case 71:
                    return new in.swiggy.android.listingkit.utils.f(a4Var.m());
                case 72:
                    return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 73:
                    return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 74:
                    return l0.a();
                case 75:
                    w1 w1Var3 = a4Var.b;
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get()));
                case 76:
                    return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 77:
                    in.swiggy.android.viewmodelfactories.c cVar7 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) a4Var.k4.get(), (in.swiggy.android.listingkit.interfaces.e) a4Var.l4.get(), (dagger.b) a4Var.m4.f27364a, (dagger.b) a4Var.n4.f27364a, (dagger.b) a4Var.o4.f27364a, (dagger.b) a4Var.p4.f27364a, (dagger.b) a4Var.q4.f27364a, (io.reactivex.internal.disposables.a) a4Var.W1.get(), (dagger.b) a4Var.r4.f27364a, (dagger.b) a4Var.s4.f27364a, (dagger.b) a4Var.v4.f27364a, (dagger.b) a4Var.x4.f27364a, (ICartServiceProvider) z3Var.f40695k.get(), (IFeatureFlags) w1Var.f40463h.get());
                    dagger.internal.b.a(a4Var.b.l3);
                    return cVar7;
                case 78:
                    return new in.swiggy.android.feature.landing.analytics.c((String) a4Var.q.get(), 3);
                case 79:
                    String str6 = (String) a4Var.q.get();
                    str6.getClass();
                    return new in.swiggy.android.feature.landing.analytics.a(str6, null, "dish_view", 1);
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.a();
                case 81:
                    return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(a4Var.s3), dagger.internal.b.a(a4Var.y), dagger.internal.b.a(a4Var.C), dagger.internal.b.a(a4Var.z), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(a4Var.B), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
                case 82:
                    IrctcFragment irctcFragment8 = a4Var.f39309a;
                    irctcFragment8.getClass();
                    return Long.valueOf(((in.swiggy.android.irctc.fragment.d) irctcFragment8.u1()).b2);
                case 84:
                    String str7 = (String) a4Var.q.get();
                    Map mapQ = a4Var.q();
                    in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                    str7.getClass();
                    mapQ.getClass();
                    return new in.swiggy.android.listingkit.widgets.c(str7, mapQ, bVarT);
                case 85:
                    a4Var.f39309a.getClass();
                    return null;
                case 86:
                    return new MutableLiveData();
                case 87:
                    BusinessLine businessLine = BusinessLine.Food;
                    com.facebook.appevents.internal.e.i(businessLine);
                    return businessLine;
                case 89:
                    in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar3 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) a4Var.J4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    a4Var.k(bVar3);
                    return bVar3;
                case 90:
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) a4Var.i4.f27364a));
                case 91:
                    return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) a4Var.H4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 92:
                    in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                    dagger.internal.e eVar = a4Var.F4;
                    w1 w1Var4 = a4Var.b;
                    return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.tejas.api.c) a4Var.G4.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i5), (IFeatureFlags) w1Var.f40463h.get());
                case 93:
                    return da.b((fa) w1Var.r8.get());
                case 94:
                    return i9.h((fa) w1Var.r8.get());
                case 95:
                    return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) a4Var.H4.get());
                case 96:
                    return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 97:
                    return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 98:
                    return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 99:
                    in.swiggy.android.commons.utils.contextservice.c cVar8 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    BusinessLine businessLine2 = (BusinessLine) a4Var.B4.get();
                    SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                    DiscoveryType discoveryType = (DiscoveryType) a4Var.R4.get();
                    boolean zBooleanValue = ((Boolean) a4Var.S4.get()).booleanValue();
                    in.swiggy.android.commons.utils.a aVar11 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                    in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                    cVar8.getClass();
                    kVar.getClass();
                    bVar4.getClass();
                    businessLine2.getClass();
                    sharedPreferences2.getClass();
                    discoveryType.getClass();
                    aVar11.getClass();
                    c0Var.getClass();
                    return new in.swiggy.android.clusterwidget.masthead.b(cVar8, kVar, bVar4, c0Var, businessLine2, sharedPreferences2, discoveryType, zBooleanValue, null, aVar11, null);
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            switch (i2) {
                case 100:
                    DiscoveryType discoveryType2 = DiscoveryType.COLLECTION;
                    com.facebook.appevents.internal.e.i(discoveryType2);
                    return discoveryType2;
                case 101:
                    IrctcFragment irctcFragment9 = a4Var.f39309a;
                    irctcFragment9.getClass();
                    return Boolean.valueOf(irctcFragment9.getActivity() instanceof HomeActivity);
                case 102:
                    return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) a4Var.H4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) a4Var.J2.get());
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    return new in.swiggy.android.widget.inlineFilters.utils.a();
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    in.swiggy.android.discovery.contextualtrigger.triggers.d dVar2 = (in.swiggy.android.discovery.contextualtrigger.triggers.d) z3Var.s.get();
                    in.swiggy.android.discovery.contextualtrigger.triggers.f fVar = (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get();
                    in.swiggy.android.overlay.handler.b bVar5 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                    in.swiggy.android.discovery.contextualtrigger.triggers.c cVar9 = (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get();
                    in.swiggy.android.discovery.contextualtrigger.triggers.g gVar = (in.swiggy.android.discovery.contextualtrigger.triggers.g) a4Var.b5.get();
                    in.swiggy.android.commonapp.navigator.d dVar3 = new in.swiggy.android.commonapp.navigator.d(27);
                    in.swiggy.android.commons.utils.contextservice.c cVar10 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    dVar2.getClass();
                    fVar.getClass();
                    bVar5.getClass();
                    cVar9.getClass();
                    gVar.getClass();
                    cVar10.getClass();
                    return new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar2, fVar, bVar5, cVar9, gVar, dVar3, cVar10, ContextualTriggerScreen.IRCTC, null);
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar6 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    bVar6.getClass();
                    return new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar6);
                case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                    return new in.swiggy.android.feature.listing.mutator.c(ImmutableSet.p((in.swiggy.android.feature.listing.mutator.b) a4Var.d5.get()));
                case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    return new in.swiggy.android.feature.listing.mutator.a();
                case 109:
                    return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                case 110:
                case 116:
                case 117:
                    break;
                case 111:
                    return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
                case 112:
                    in.swiggy.android.discovery.backToTop.b bVar7 = (in.swiggy.android.discovery.backToTop.b) z3Var.u.get();
                    in.swiggy.android.discovery.backToTop.a aVar12 = (in.swiggy.android.discovery.backToTop.a) a4Var.i5.get();
                    in.swiggy.android.commons.utils.contextservice.c cVar11 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    w1 w1Var5 = a4Var.b;
                    return new in.swiggy.android.discovery.backToTop.c(bVar7, aVar12, cVar11, kVar2, new androidx.appcompat.app.t0((in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var5.v.get()), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
                case 113:
                    return new in.swiggy.android.discovery.backToTop.a((in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                    Fragment fragment = (Fragment) a4Var.n5.get();
                    in.swiggy.android.feature.landing.service.c cVar12 = (in.swiggy.android.feature.landing.service.c) a4Var.o5.get();
                    in.swiggy.android.feature.collection.service.g gVar2 = (in.swiggy.android.feature.collection.service.g) a4Var.p5.get();
                    in.swiggy.android.commonapp_kit.feature.header.location.a aVar13 = (in.swiggy.android.commonapp_kit.feature.header.location.a) a4Var.g5.get();
                    w1 w1Var6 = a4Var.b;
                    in.swiggy.android.feature.rating.b bVarB0 = w1Var6.B0();
                    z3 z3Var2 = a4Var.f39310c;
                    in.swiggy.android.feature.landing.service.g gVar3 = new in.swiggy.android.feature.landing.service.g(fragment, cVar12, gVar2, aVar13, bVarB0, (in.swiggy.android.cartkit.interfaces.a) z3Var2.f40697m.get());
                    gVar3.f49312d = (SharedPreferences) w1Var6.f40459d.get();
                    gVar3.f49317i = (dagger.b) w1Var6.N7.f27364a;
                    gVar3.f49318j = (in.swiggy.android.commonsui.view.fonts.d) w1Var6.u5.get();
                    gVar3.f49319k = (in.swiggy.android.apputils.d0) w1Var6.l3.get();
                    gVar3.f49320l = (in.swiggy.android.menupage.d) w1Var6.i3.get();
                    gVar3.f49321m = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var6.U1.get();
                    gVar3.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                    gVar3.o = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                    gVar3.p = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                    gVar3.q = (dagger.b) z3Var2.x.f27364a;
                    gVar3.r = (in.swiggy.android.deeplink.c) w1Var6.j3.get();
                    gVar3.s = dagger.internal.b.a(w1Var6.O7);
                    gVar3.t = (IFeatureFlags) w1Var6.f40463h.get();
                    return gVar3;
                case 115:
                    IrctcFragment irctcFragment10 = a4Var.f39309a;
                    irctcFragment10.getClass();
                    return irctcFragment10;
                case 118:
                    in.swiggy.android.feature.web.a aVar14 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                    IrctcFragment irctcFragment11 = a4Var.f39309a;
                    in.swiggy.android.deeplink.c cVar13 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                    SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.repositories.interfaces.a aVar15 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    aVar14.getClass();
                    irctcFragment11.getClass();
                    cVar13.getClass();
                    sharedPreferences3.getClass();
                    aVar15.getClass();
                    return new in.swiggy.android.discovery.services.a(aVar14, irctcFragment11, cVar13, sharedPreferences3, "HomeDiscoveryFragment", aVar15);
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object i() {
        z3 z3Var = (z3) this.f39592c;
        d4 d4Var = (d4) this.f39594e;
        int i2 = this.f39593d;
        int i3 = i2 / 100;
        int i4 = 1;
        w1 w1Var = this.b;
        if (i3 == 0) {
            int i5 = 3;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            switch (i2) {
                case 0:
                    in.swiggy.android.feature.landing.viewmodel.u uVar = new in.swiggy.android.feature.landing.viewmodel.u((SharedPreferences) w1Var.f40459d.get(), w1Var.A(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), d4Var.t());
                    d4.c(d4Var, uVar);
                    return uVar;
                case 1:
                    return new in.swiggy.android.ratingkit.a((SharedPreferences) w1Var.f40459d.get());
                case 2:
                    return i9.j((fa) w1Var.r8.get());
                case 3:
                    return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
                case 4:
                    return g.f((fa) w1Var.r8.get());
                case 5:
                    return new in.swiggy.android.tejas.feature.relevance.b(d4Var.v(), (in.swiggy.android.tejas.commons.transformers.c) d4Var.f39463j.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) d4Var.f39464k.get(), (in.swiggy.android.tejas.commons.transformers.c) d4Var.f39465l.get());
                case 6:
                    LandingCollectionFragment landingCollectionFragment = d4Var.f39455a;
                    landingCollectionFragment.getClass();
                    io.reactivex.disposables.a aVar = ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment.u1()).a2;
                    com.facebook.appevents.internal.e.i(aVar);
                    return aVar;
                case 7:
                    return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 8:
                    return new in.swiggy.android.viewmodelfactoryutils.l(d4Var.G(), d4Var.r(), w1Var.t(), (String) d4Var.q.get());
                case 9:
                    in.swiggy.android.feature.listing.factories.f fVarH = in.swiggy.android.discovery.utils.cache.k.h((in.swiggy.android.listingkit.interfaces.e) d4Var.r.get(), (in.swiggy.android.listingkit.interfaces.e) d4Var.s.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) d4Var.q.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) d4Var.t.get(), (dagger.b) d4Var.H.get(), (dagger.b) d4Var.G.get(), (dagger.b) d4Var.I.get(), (dagger.b) d4Var.J.get(), (dagger.b) d4Var.L.get(), (dagger.b) d4Var.M.get(), (dagger.b) d4Var.N.get(), (dagger.b) d4Var.c0.get(), (dagger.b) d4Var.p0.get(), (dagger.b) d4Var.A0.get(), (dagger.b) d4Var.C0.get(), (dagger.b) d4Var.c1.get(), (dagger.b) d4Var.e1.get(), (dagger.b) d4Var.p1.get(), (dagger.b) d4Var.x1.get(), (dagger.b) d4Var.y1.get(), (dagger.b) d4Var.A1.get(), (dagger.b) d4Var.C1.get(), (dagger.b) d4Var.T1.get(), (dagger.b) d4Var.V1.get(), (dagger.b) d4Var.W1.get(), (dagger.b) d4Var.X1.get(), (dagger.b) d4Var.Z1.get(), (dagger.b) d4Var.a2.get(), (dagger.b) d4Var.b2.get(), (dagger.b) d4Var.g2.get(), (dagger.b) d4Var.h2.get(), (dagger.b) d4Var.i2.get(), (dagger.b) d4Var.j2.get(), (dagger.b) d4Var.k2.get(), (dagger.b) d4Var.m2.get(), (dagger.b) d4Var.n2.get(), (dagger.b) d4Var.o2.get(), (dagger.b) d4Var.p2.get(), (dagger.b) d4Var.t2.get(), (dagger.b) d4Var.y2.get(), (dagger.b) d4Var.z2.get(), (dagger.b) d4Var.A2.get(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) d4Var.C2.get(), (dagger.b) d4Var.D2.get(), (dagger.b) d4Var.E2.get(), (dagger.b) d4Var.F2.get());
                    d4.e(d4Var, fVarH);
                    return fVarH;
                case 10:
                    String str = (String) d4Var.q.get();
                    str.getClass();
                    return new in.swiggy.android.feature.landing.analytics.c(str, 0);
                case 11:
                    LandingCollectionFragment landingCollectionFragment2 = d4Var.f39455a;
                    in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                    landingCollectionFragment2.getClass();
                    bVar.getClass();
                    return defpackage.w.k("landing-page-", ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment2.u1()).s3);
                case 12:
                    String str2 = (String) d4Var.q.get();
                    return m0.z(str2, str2);
                case 13:
                    return in.swiggy.android.discovery.utils.cache.k.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 14:
                    return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 15:
                    return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 16:
                    return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 17:
                    return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
                case 18:
                    return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
                case 20:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
                case 21:
                    return new io.reactivex.processors.c();
                case 22:
                    LandingCollectionFragment landingCollectionFragment3 = d4Var.f39455a;
                    landingCollectionFragment3.getClass();
                    return (in.swiggy.android.listingkit.handlers.a) landingCollectionFragment3.u1();
                case 23:
                    String str3 = (String) d4Var.q.get();
                    return n0.u(str3, str3);
                case 24:
                    LandingCollectionFragment landingCollectionFragment4 = d4Var.f39455a;
                    landingCollectionFragment4.getClass();
                    return (in.swiggy.android.listingkit.handlers.c) landingCollectionFragment4.u1();
                case 25:
                    LandingCollectionFragment landingCollectionFragment5 = d4Var.f39455a;
                    landingCollectionFragment5.getClass();
                    return (in.swiggy.android.facets.a) landingCollectionFragment5.u1();
                case 26:
                    return new MutableLiveData();
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) d4Var.B.get();
                    bVar2.getClass();
                    return bVar2;
                case 28:
                    LandingCollectionFragment landingCollectionFragment6 = d4Var.f39455a;
                    landingCollectionFragment6.getClass();
                    io.reactivex.disposables.a aVar2 = ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment6.u1()).a2;
                    aVar2.getClass();
                    return aVar2;
                case 29:
                    return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                case 30:
                    return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(d4Var.d2), dagger.internal.b.a(d4Var.e2));
                case 31:
                    return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) d4Var.q());
                case 32:
                    return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) d4Var.H());
                case 33:
                    return new in.swiggy.android.dovoucher.utils.b();
                case 34:
                    return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(z3Var.a());
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                    w1 w1Var2 = d4Var.b;
                    return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) d4Var.q.get(), (Handler) d4Var.r2.get());
                case 36:
                    return new Handler(Looper.getMainLooper());
                case 37:
                    return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 38:
                    return new in.swiggy.android.dish.impl.a();
                case 39:
                    LandingCollectionFragment landingCollectionFragment7 = d4Var.f39455a;
                    landingCollectionFragment7.getClass();
                    return (in.swiggy.android.dishkit.interfaces.a) landingCollectionFragment7.u1();
                case 40:
                    return d4Var.u();
                case RequestError.NO_DEV_KEY /* 41 */:
                    in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) d4Var.C.get(), (io.reactivex.internal.disposables.a) d4Var.U1.get());
                    d4.d(d4Var, dVarA);
                    return dVarA;
                case 42:
                    return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) d4Var.d2.get());
                case 43:
                    in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) d4Var.I2.get(), (dagger.b) d4Var.J2.get(), (dagger.b) d4Var.L2.get(), (dagger.b) d4Var.M2.get(), (dagger.b) d4Var.N2.get(), (String) d4Var.q.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) d4Var.U1.get(), (String) d4Var.O2.get(), (String) d4Var.P2.get(), (dagger.b) d4Var.H3.get(), (dagger.b) d4Var.I3.get(), (dagger.b) d4Var.L3.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) d4Var.Y.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) d4Var.F3.get(), (dagger.b) d4Var.G3.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) d4Var.M3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) d4Var.N3.f27364a)), d4Var.y(), d4Var.C(), d4Var.A(), d4Var.w(), d4Var.E(), d4Var.z(), d4Var.x(), d4Var.B(), d4Var.D(), dagger.internal.b.a(d4Var.b4), (dagger.b) d4Var.c4.get(), (dagger.b) d4Var.d4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), d4Var.F(), d4Var.o(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) d4Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(d4Var.n()));
                    d4.b(d4Var, cVarC);
                    return cVarC;
                case 44:
                    return new in.swiggy.android.mxn.analytics.c((String) d4Var.q.get());
                case 45:
                case 46:
                case 47:
                case 50:
                case 51:
                case 82:
                case 87:
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
                case 49:
                    return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 52:
                    return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
                case 53:
                    return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) d4Var.p());
                case 54:
                    return new in.swiggy.android.widgetitem.dishfirst.kit.c();
                case 55:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.b();
                case 56:
                    return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 57:
                    return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 58:
                    d4Var.getClass();
                    com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
                    k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
                    k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                    k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                    in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                    in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                    in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                    k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                    in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                    k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                    return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
                case 59:
                    RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                    in.swiggy.android.discovery.utils.cache.e.M(bVar3, (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var.t3.get());
                    RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var.t3.get();
                    aVar3.getClass();
                    bVar4.b = aVar3;
                    return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                    in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                    in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    in.swiggy.android.cartkit.interfaces.a aVar5 = (in.swiggy.android.cartkit.interfaces.a) z3Var.f40697m.get();
                    in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get();
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    in.swiggy.android.repositories.interfaces.b bVar6 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                    SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.apputils.configurablerating.b bVar7 = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) d4Var.b.f40463h.get());
                    w1 w1Var3 = d4Var.b;
                    boolean z2 = false;
                    return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar, jVar, iVar, aVar4, aVar5, kVar2, bVar5, bVar6, sharedPreferences, bVar7, (ICartServiceProvider) z3Var.f40695k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) d4Var.D.get(), (in.swiggy.android.dishkit.interfaces.a) d4Var.w2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) d4Var.U1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var3.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var3.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) d4Var.W.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                case 61:
                    RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                    dagger.android.support.a.O(aVar6, (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var.t3.get());
                    RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                    dagger.android.support.a.N(aVar7, (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var.t3.get());
                    return ImmutableMap.l(rxWidgetType3, aVar6, rxWidgetType4, aVar7);
                case 62:
                    return Optional.of(dagger.internal.b.a(d4Var.y3));
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    in.swiggy.android.widget.grid.rxcards.factory.b bVar8 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) d4Var.w3.get(), (in.swiggy.android.listingkit.interfaces.e) d4Var.x3.get(), (in.swiggy.android.listingkit.handlers.c) d4Var.W.get(), (String) d4Var.q.get(), (io.reactivex.internal.disposables.a) d4Var.U1.get(), ((Boolean) z3Var.n.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                    d4Var.m(bVar8);
                    return bVar8;
                case 64:
                    String str4 = (String) d4Var.q.get();
                    str4.getClass();
                    return new in.swiggy.android.feature.landing.analytics.c(str4, 7);
                case 65:
                    String str5 = (String) d4Var.q.get();
                    str5.getClass();
                    return new in.swiggy.android.feature.landing.analytics.a(str5, null, "dish_view", 0);
                case 66:
                    d4Var.getClass();
                    com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                    Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                    d4 d4Var2 = d4Var.f39457d;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var2.t3.get();
                    aVar8.getClass();
                    cVar2.b = aVar8;
                    n0VarA2.b(obj, cVar2);
                    Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var2.t3.get();
                    aVar9.getClass();
                    cVar3.b = aVar9;
                    n0VarA2.b(obj2, cVar3);
                    k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                    Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var2.t3.get();
                    aVar10.getClass();
                    cVar4.b = aVar10;
                    n0VarA2.b(obj3, cVar4);
                    Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                    int i6 = 2;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var2.t3.get();
                    aVar11.getClass();
                    cVar5.b = aVar11;
                    n0VarA2.b(obj4, cVar5);
                    in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                    Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var2.t3.get();
                    aVar12.getClass();
                    cVar6.b = aVar12;
                    n0VarA2.b(obj5, cVar6);
                    return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) d4Var2.t3.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i6));
                case 67:
                    d4Var.getClass();
                    com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                    m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                    l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                    l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                    m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                    l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                    l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                    m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                    return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
                case 68:
                    in.swiggy.android.mxn.feature.floatingwidget.view.a aVar13 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                    w1 w1Var4 = d4Var.b;
                    return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar13, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var4.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), d4Var.D3, (IFeatureFlags) w1Var4.f40463h.get(), dagger.internal.b.a(w1Var4.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (SharedPreferences) w1Var4.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var4.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var4.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var4.Y.get(), d4Var.W, w1Var4.P0(), (in.swiggy.android.analytics.impl.a) w1Var4.Q.get(), w1Var4.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), dagger.internal.b.a(w1Var4.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) d4Var.k3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var4.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get(), w1Var4.n0(), w1Var4.H(), w1Var4.J0(), (in.swiggy.android.imCart.u) w1Var4.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) d4Var.f39456c.f40692h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var4.y9.get(), w1Var4.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get(), (in.swiggy.android.apputils.c0) w1Var4.s3.get()));
                case 69:
                    return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) d4Var.U1.get());
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    return new in.swiggy.android.listingkit.utils.f(d4Var.n());
                case 71:
                    return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 72:
                    return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 73:
                    return l0.a();
                case 74:
                    w1 w1Var5 = d4Var.b;
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()));
                case 75:
                    return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 76:
                    in.swiggy.android.viewmodelfactories.c cVar7 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) d4Var.g4.get(), (in.swiggy.android.listingkit.interfaces.e) d4Var.h4.get(), (dagger.b) d4Var.i4.f27364a, (dagger.b) d4Var.j4.f27364a, (dagger.b) d4Var.k4.f27364a, (dagger.b) d4Var.l4.f27364a, (dagger.b) d4Var.m4.f27364a, (io.reactivex.internal.disposables.a) d4Var.U1.get(), (dagger.b) d4Var.n4.f27364a, (dagger.b) d4Var.o4.f27364a, (dagger.b) d4Var.p4.f27364a, (dagger.b) d4Var.r4.f27364a, (ICartServiceProvider) z3Var.f40695k.get(), (IFeatureFlags) w1Var.f40463h.get());
                    dagger.internal.b.a(d4Var.b.l3);
                    return cVar7;
                case 77:
                    return new in.swiggy.android.feature.landing.analytics.c((String) d4Var.q.get(), 3);
                case 78:
                    String str6 = (String) d4Var.q.get();
                    str6.getClass();
                    return new in.swiggy.android.feature.landing.analytics.a(str6, null, "dish_view", 1);
                case 79:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.a();
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(d4Var.q3), dagger.internal.b.a(d4Var.w), dagger.internal.b.a(d4Var.A), dagger.internal.b.a(d4Var.x), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(d4Var.z), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
                case 81:
                    LandingCollectionFragment landingCollectionFragment8 = d4Var.f39455a;
                    landingCollectionFragment8.getClass();
                    return Long.valueOf(((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment8.u1()).b2);
                case 83:
                    String str7 = (String) d4Var.q.get();
                    Map mapS = d4Var.s();
                    in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                    ImmutableMap immutableMap = (ImmutableMap) mapS;
                    str7.getClass();
                    immutableMap.getClass();
                    return new in.swiggy.android.listingkit.widgets.c(str7, immutableMap, bVarT);
                case 84:
                    d4Var.f39455a.getClass();
                    return null;
                case 85:
                    return new MutableLiveData();
                case 86:
                    BusinessLine businessLine = BusinessLine.Food;
                    com.facebook.appevents.internal.e.i(businessLine);
                    return businessLine;
                case 88:
                    in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar9 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) d4Var.J4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    d4Var.l(bVar9);
                    return bVar9;
                case 89:
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) d4Var.e4.f27364a));
                case 90:
                    return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) d4Var.H4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 91:
                    in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                    dagger.internal.e eVar = d4Var.F4;
                    w1 w1Var6 = d4Var.b;
                    return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.tejas.api.c) d4Var.G4.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i5), (IFeatureFlags) w1Var.f40463h.get());
                case 92:
                    return da.b((fa) w1Var.r8.get());
                case 93:
                    return i9.h((fa) w1Var.r8.get());
                case 94:
                    return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) d4Var.H4.get());
                case 95:
                    return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 96:
                    return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 97:
                    return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 98:
                    return in.swiggy.android.discovery.utils.cache.k.k((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) d4Var.B4.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) d4Var.M4.get(), d4Var.f39455a, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
                case 99:
                    DiscoveryType discoveryType = DiscoveryType.COLLECTION_LANDING;
                    com.facebook.appevents.internal.e.i(discoveryType);
                    return discoveryType;
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            switch (i2) {
                case 100:
                    return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) d4Var.H4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                case 101:
                    return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) d4Var.G2.get());
                case 102:
                    return new in.swiggy.android.widget.inlineFilters.utils.a();
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    return in.swiggy.android.feature.collection.module.a.g((in.swiggy.android.discovery.contextualtrigger.triggers.d) z3Var.s.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.g) d4Var.U4.get(), new in.swiggy.android.commonapp.navigator.d(27), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar10 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    bVar10.getClass();
                    return new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar10);
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    return new in.swiggy.android.feature.listing.mutator.c(ImmutableSet.p((in.swiggy.android.feature.listing.mutator.b) d4Var.W4.get()));
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    return new in.swiggy.android.feature.landing.mutator.a((String) d4Var.q.get());
                case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                    return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    in.swiggy.android.feature.header.location.b bVar11 = new in.swiggy.android.feature.header.location.b((Fragment) d4Var.Z4.get());
                    w1 w1Var7 = d4Var.b;
                    bVar11.b = (in.swiggy.android.navigation.a) d4Var.f39456c.u.get();
                    bVar11.f48932c = dagger.internal.b.a(w1Var7.f40463h);
                    return bVar11;
                case 109:
                    LandingCollectionFragment landingCollectionFragment9 = d4Var.f39455a;
                    landingCollectionFragment9.getClass();
                    return landingCollectionFragment9;
                case 110:
                    Fragment fragment = (Fragment) d4Var.Z4.get();
                    in.swiggy.android.feature.landing.service.c cVar8 = new in.swiggy.android.feature.landing.service.c(d4Var.f39455a);
                    w1 w1Var8 = d4Var.b;
                    cVar8.b = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                    in.swiggy.android.feature.collection.service.g gVar = (in.swiggy.android.feature.collection.service.g) d4Var.c5.get();
                    in.swiggy.android.commonapp_kit.feature.header.location.a aVar14 = (in.swiggy.android.commonapp_kit.feature.header.location.a) d4Var.a5.get();
                    in.swiggy.android.feature.rating.b bVarB0 = w1Var8.B0();
                    z3 z3Var2 = d4Var.f39456c;
                    in.swiggy.android.feature.landing.service.g gVar2 = new in.swiggy.android.feature.landing.service.g(fragment, cVar8, gVar, aVar14, bVarB0, (in.swiggy.android.cartkit.interfaces.a) z3Var2.f40697m.get());
                    gVar2.f49312d = (SharedPreferences) w1Var8.f40459d.get();
                    gVar2.f49317i = (dagger.b) w1Var8.N7.f27364a;
                    gVar2.f49318j = (in.swiggy.android.commonsui.view.fonts.d) w1Var8.u5.get();
                    gVar2.f49319k = (in.swiggy.android.apputils.d0) w1Var8.l3.get();
                    gVar2.f49320l = (in.swiggy.android.menupage.d) w1Var8.i3.get();
                    gVar2.f49321m = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var8.U1.get();
                    gVar2.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get();
                    gVar2.o = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                    gVar2.p = (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get();
                    gVar2.q = (dagger.b) z3Var2.x.f27364a;
                    gVar2.r = (in.swiggy.android.deeplink.c) w1Var8.j3.get();
                    gVar2.s = dagger.internal.b.a(w1Var8.O7);
                    gVar2.t = (IFeatureFlags) w1Var8.f40463h.get();
                    return gVar2;
                case 111:
                    break;
                case 112:
                    LandingCollectionFragment landingCollectionFragment10 = d4Var.f39455a;
                    in.swiggy.koordinates.compass.core.b bVar12 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                    LocationManager locationManager = (LocationManager) w1Var.g1.get();
                    in.swiggy.android.analytics.interfaces.a aVar15 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    landingCollectionFragment10.getClass();
                    bVar12.getClass();
                    locationManager.getClass();
                    aVar15.getClass();
                    return new in.swiggy.android.fragmentservices.impl.e(landingCollectionFragment10, bVar12, locationManager, aVar15);
                case 113:
                    in.swiggy.android.feature.web.a aVar16 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                    LandingCollectionFragment landingCollectionFragment11 = d4Var.f39455a;
                    in.swiggy.android.deeplink.c cVar9 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                    SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.repositories.interfaces.a aVar17 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    aVar16.getClass();
                    landingCollectionFragment11.getClass();
                    cVar9.getClass();
                    sharedPreferences2.getClass();
                    aVar17.getClass();
                    return new in.swiggy.android.discovery.services.a(aVar16, landingCollectionFragment11, cVar9, sharedPreferences2, "HomeDiscoveryFragment", aVar17);
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object j() {
        w3 w3Var = (w3) this.f39592c;
        r3 r3Var = (r3) this.f39594e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(w3Var.f40485f), w1Var.u(), (IFeatureFlags) w1Var.f40463h.get());
                r3.c(r3Var, hVar);
                return hVar;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(r3Var.H(), ImmutableMap.k(), w1Var.t(), (String) r3Var.f40229e.get());
            case 2:
                return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) r3Var.w.get(), (dagger.b) r3Var.x.get(), (dagger.b) r3Var.y.get(), (dagger.b) r3Var.A.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return new in.swiggy.android.listingkit.widgets.c((String) r3Var.f40229e.get(), r3Var.q(), w1Var.t());
            case 4:
                SplitPageOverlayFragment splitPageOverlayFragment = r3Var.b;
                splitPageOverlayFragment.getClass();
                return splitPageOverlayFragment.j();
            case 5:
                io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) r3Var.f40230f.get();
                aVar.getClass();
                return aVar;
            case 6:
                return new io.reactivex.disposables.a();
            case 7:
                return new io.reactivex.processors.c();
            case 8:
                SplitPageOverlayFragment splitPageOverlayFragment2 = r3Var.b;
                splitPageOverlayFragment2.getClass();
                return (in.swiggy.android.listingkit.handlers.a) splitPageOverlayFragment2.u1();
            case 9:
            case 31:
            case 32:
            case 44:
                return null;
            case 10:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((f3) r3Var.W3), dagger.internal.b.a((f3) r3Var.X3));
            case 11:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) r3Var.p());
            case 12:
                return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) r3Var.I());
            case 13:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 14:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar = r3Var.p;
                w1 w1Var2 = r3Var.f40227c;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) r3Var.q.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(i2), (IFeatureFlags) w1Var.f40463h.get());
            case 15:
                return da.b((fa) w1Var.r8.get());
            case 16:
                return i9.h((fa) w1Var.r8.get());
            case 17:
                in.swiggy.android.mxn.instamart.crossitems.b bVar = new in.swiggy.android.mxn.instamart.crossitems.b();
                w1 w1Var3 = r3Var.f40227c;
                in.swiggy.android.instamart.api.b bVarG2 = w1Var3.G();
                in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) r3Var.p.get();
                w1 w1Var4 = r3Var.f40227c;
                bVar.f59789a = new androidx.camera.core.imagecapture.k(bVarG2, new in.swiggy.android.instamart.transformers.b(cVar, (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.tejas.api.c) r3Var.q.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i2));
                bVar.b = (in.swiggy.android.imCart.y) w1Var3.E3.get();
                bVar.f59790c = (in.swiggy.android.instamart.repository.k) w1Var3.Y.get();
                bVar.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) r3Var.f40228d.get();
                bVar.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                bVar.f59793f = (IFeatureFlags) w1Var3.f40463h.get();
                bVar.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) r3Var.e4).get();
                bVar.f59795h = (String) r3Var.f40229e.get();
                return bVar;
            case 18:
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), r3Var.l());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get());
            case 20:
                SplitPageOverlayFragment splitPageOverlayFragment3 = r3Var.b;
                splitPageOverlayFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) splitPageOverlayFragment3.u1();
            case 21:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 22:
                return in.swiggy.android.feature.suggester.fragment.a.e((in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 23:
                return in.swiggy.android.feature.suggester.fragment.a.n((in.swiggy.android.feature.web.a) w1Var.e1.get(), r3Var.b, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 24:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 25:
                return new in.swiggy.android.listingkit.utils.f(r3Var.k());
            case 26:
                return in.swiggy.android.feature.suggester.fragment.a.v(r3Var.b);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((f3) r3Var.W3).get());
            case 28:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) r3Var.f40232h.get();
                bVar2.getClass();
                return bVar2;
            case 29:
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) r3Var.C.get(), (dagger.b) r3Var.D.get(), (dagger.b) r3Var.E.get(), (dagger.b) r3Var.F.get(), (dagger.b) r3Var.G.get(), (String) r3Var.f40229e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.mndutils.interfaces.p) w3Var.f40485f.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get(), (String) r3Var.H.get(), (String) r3Var.I.get(), (dagger.b) r3Var.c2.get(), (dagger.b) r3Var.d2.get(), (dagger.b) r3Var.e2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) r3Var.f2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) r3Var.a2.get(), (dagger.b) r3Var.b2.get(), r3Var.w(), r3Var.B(), r3Var.y(), r3Var.D(), r3Var.A(), r3Var.v(), r3Var.F(), r3Var.z(), r3Var.x(), r3Var.C(), r3Var.E(), dagger.internal.b.a((f3) r3Var.w4), (dagger.b) r3Var.t2.get(), (dagger.b) r3Var.u2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), r3Var.G(), r3Var.m(), r3Var.n(), r3Var.j());
                cVarC.W = (in.swiggy.android.apputils.d0) r3Var.f40227c.l3.get();
                return cVarC;
            case 30:
                return r3Var.d();
            case 33:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 34:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 36:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 37:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 38:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 39:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 40:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 42:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 43:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 45:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) r3Var.o());
            case 46:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 47:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 49:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 50:
                return r3Var.r();
            case 51:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) r3Var.N.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get());
                dVarA.f74521e = r3Var.e();
                w3 w3Var2 = (w3) r3Var.U3;
                dVarA.f74522f = (in.swiggy.android.dish.impl.a) w3Var2.f40488i.get();
                w1 w1Var5 = r3Var.f40227c;
                dVarA.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVarA.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVarA.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVarA.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVarA.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVarA.f74520d = (in.swiggy.android.dishkit.interfaces.a) w3Var2.f40489j.get();
                dVarA.f74528l = (in.swiggy.android.listingkit.handlers.c) r3Var.r.get();
                return dVarA;
            case 52:
                return ImmutableMap.l(RxWidgetType.CHICLET, r3Var.t(), RxWidgetType.GRID_RESTAURANT, r3Var.u());
            case 53:
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cartkit.interfaces.a) w3Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) r3Var.f40227c.f40463h.get()), (ICartServiceProvider) w3Var.f40490k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) r3Var.f40233i.get(), (in.swiggy.android.dishkit.interfaces.a) w3Var.f40489j.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) r3Var.f40227c.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) r3Var.f40231g.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) r3Var.f40227c.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(0), new in.swiggy.android.mxn.feature.floatingwidget.view.a(28), new in.swiggy.android.mxn_common.helpers.b(29), new in.swiggy.android.mxn.feature.floatingwidget.view.a(29), w1Var.j0(), w1Var.i0(), r3Var.s(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) r3Var.r.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), r3Var.J(), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 54:
                RxWidgetType rxWidgetType = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var.r4).get();
                aVar3.getClass();
                aVar2.b = aVar3;
                RxWidgetType rxWidgetType2 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var.r4).get();
                aVar5.getClass();
                aVar4.b = aVar5;
                return ImmutableMap.l(rxWidgetType, aVar2, rxWidgetType2, aVar4);
            case 55:
                r3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                r3 r3Var2 = (r3) r3Var.V3;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar6.getClass();
                cVar2.b = aVar6;
                n0VarA.b(obj, cVar2);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar7.getClass();
                cVar3.b = aVar7;
                n0VarA.b(obj2, cVar3);
                k0.s(n0VarA, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar8.getClass();
                cVar4.b = aVar8;
                n0VarA.b(obj3, cVar4);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar9.getClass();
                cVar5.b = aVar9;
                n0VarA.b(obj4, cVar5);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get();
                aVar10.getClass();
                cVar6.b = aVar10;
                n0VarA.b(obj5, cVar6);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) r3Var2.r4).get(), n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 56:
                r3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                m0.B(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA2, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA2, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA2, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 57:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 58:
                return new MutableLiveData();
            case 59:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return l0.a();
            case 61:
                w1 w1Var6 = r3Var.f40227c;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var6.r.get()));
            case 62:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) r3Var.x2.f27364a, (dagger.b) r3Var.y2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) r3Var.z2.f27364a)), (dagger.b) r3Var.A2.f27364a, (dagger.b) r3Var.B2.f27364a, (String) r3Var.f40229e.get());
            case 64:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) r3Var.E2.get(), (in.swiggy.android.listingkit.interfaces.e) r3Var.F2.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) r3Var.f40229e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) r3Var.G2.f27364a, (dagger.b) r3Var.R.f27364a, (dagger.b) r3Var.Q.f27364a, (dagger.b) r3Var.H2.f27364a, (dagger.b) r3Var.I2.f27364a, (dagger.b) r3Var.K2.f27364a, (dagger.b) r3Var.L2.f27364a, (dagger.b) r3Var.M2.f27364a, (dagger.b) r3Var.X2.f27364a, (dagger.b) r3Var.Y2.f27364a, (dagger.b) r3Var.Z2.f27364a, (dagger.b) r3Var.a3.f27364a, (dagger.b) r3Var.b3.f27364a, (dagger.b) r3Var.c3.f27364a, (dagger.b) r3Var.d3.f27364a, (dagger.b) r3Var.e3.f27364a, (dagger.b) r3Var.f3.f27364a, (dagger.b) r3Var.g3.f27364a, (dagger.b) r3Var.h3.f27364a, (dagger.b) r3Var.i3.f27364a, (dagger.b) r3Var.j3.f27364a, (dagger.b) r3Var.k3.f27364a, (dagger.b) r3Var.l3.f27364a, (dagger.b) r3Var.m3.f27364a, (dagger.b) r3Var.L.f27364a, (dagger.b) r3Var.n3.f27364a, (dagger.b) r3Var.o3.f27364a, (dagger.b) r3Var.p3.f27364a, (dagger.b) r3Var.q3.f27364a, (dagger.b) r3Var.r3.f27364a, (dagger.b) r3Var.s3.f27364a, (dagger.b) r3Var.t3.f27364a, (dagger.b) r3Var.J.f27364a, (dagger.b) r3Var.u3.f27364a, (dagger.b) r3Var.v3.f27364a, (dagger.b) r3Var.y3.f27364a, (dagger.b) r3Var.c1.f27364a, (dagger.b) r3Var.z3.f27364a, (dagger.b) r3Var.A3.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) r3Var.B3.f27364a, (dagger.b) r3Var.C3.f27364a, (dagger.b) r3Var.D3.f27364a, (dagger.b) r3Var.E3.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) ((f3) r3Var.i4).get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) r3Var.f40233i.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) r3Var.r.get();
                return fVar;
            case 65:
                return da.k((String) r3Var.f40229e.get(), (String) r3Var.D2.get(), (String) r3Var.H.get());
            case 66:
                return "";
            case 67:
                return i9.C((String) r3Var.f40229e.get());
            case 68:
                return in.swiggy.android.food.pageviewmodels.a0.x((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 69:
                String str = (String) r3Var.f40229e.get();
                return n0.u(str, str);
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return in.swiggy.android.notificationkit.processors.b.D(r3Var.b);
            case 71:
                return new in.swiggy.android.dovoucher.utils.b();
            case 72:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) r3Var.f40227c.G3.get())));
            case 73:
                in.swiggy.android.mndutils.h hVar2 = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var7 = r3Var.f40227c;
                return new in.swiggy.android.discovery.usecases.e(hVar2, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (SharedPreferences) w1Var7.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) r3Var.f40229e.get(), (Handler) r3Var.x3.get());
            case 74:
                return new Handler(Looper.getMainLooper());
            case 75:
                f3 f3Var = (f3) r3Var.z4;
                w1 w1Var8 = r3Var.f40227c;
                return new in.swiggy.android.discovery.d((in.swiggy.android.discovery.collection.b) f3Var.get(), new in.swiggy.android.discovery.gifting.a(new in.swiggy.android.tejas.feature.aggregratedEntity.b(w1Var8.z(), (in.swiggy.android.commons.utils.a) w1Var8.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) r3Var.H3.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) r3Var.I3.get(), (in.swiggy.android.tejas.commons.transformers.c) r3Var.J3.get()), new com.google.android.gms.dynamic.d((in.swiggy.koordinates.compass.core.b) w1Var8.v.get(), (in.swiggy.android.tejas.feature.discovery.food.b) ((f3) r3Var.A4).get()), (in.swiggy.android.dosceneshome.repository.a) r3Var.L3.get(), (in.swiggy.android.instamart.repository.e) ((f3) r3Var.b4).get(), (in.swiggy.android.instamart.store.d) ((f3) r3Var.C4).get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
            case 76:
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(r3Var.f40227c.g0(), (in.swiggy.android.tejas.commons.transformers.c) r3Var.H3.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) r3Var.I3.get(), (in.swiggy.android.tejas.commons.transformers.c) r3Var.J3.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 77:
                return i9.j((fa) w1Var.r8.get());
            case 78:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 79:
                return g.f((fa) w1Var.r8.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                in.swiggy.android.tejas.feature.discovery.food.b bVar3 = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) r3Var.I3.get(), (Map) r3Var.K3.get());
                bVar3.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) r3Var.f40227c.J9.get();
                return bVar3;
            case 81:
                return da.d((fa) w1Var.r8.get());
            case 82:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) r3Var.H3.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) r3Var.I3.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i3), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 83:
                return new in.swiggy.android.instamart.store.d(w1Var.G(), (in.swiggy.android.instamart.store.f) ((f3) r3Var.B4).get(), (IFeatureFlags) w1Var.f40463h.get());
            case 84:
                return new in.swiggy.android.instamart.store.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get());
            case 85:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) ((f3) r3Var.b4).get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 86:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((f3) r3Var.F4).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(r3Var.M3);
                w1 w1Var9 = r3Var.f40227c;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var9.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var9.v9);
                return h1Var;
            case 87:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 88:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) ((f3) r3Var.b4).get(), (in.swiggy.android.instamart.repository.b) ((f3) r3Var.a4).get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) ((f3) r3Var.t4).get(), (in.swiggy.android.dosceneshome.repository.a) r3Var.L3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 89:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) r3Var.T3.get(), (in.swiggy.android.mndutils.interfaces.r) r3Var.Q3.get());
            case 90:
                Fragment fragment = (Fragment) r3Var.P3.get();
                dagger.a aVarA = dagger.internal.b.a(r3Var.Q3);
                w1 w1Var10 = r3Var.f40227c;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var10.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var10.H3);
                dagger.a aVarA4 = dagger.internal.b.a(r3Var.R3);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var10.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var10.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var10.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var10.Y);
                w3 w3Var3 = (w3) r3Var.U3;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(w3Var3.r), (in.swiggy.android.apputils.c0) w1Var10.s3.get(), dagger.internal.b.a(w1Var10.Ga));
                oVar.f42419l = dagger.internal.b.a(r3Var.S3);
                oVar.f42420m = dagger.internal.b.a(w1Var10.j3);
                oVar.n = dagger.internal.b.a(w1Var10.T1);
                oVar.o = dagger.internal.b.a(w1Var10.N);
                oVar.p = dagger.internal.b.a(w1Var10.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var10.r);
                oVar.s = Optional.of(w3Var3.a());
                Optional.of(w1Var10.I0());
                oVar.t = dagger.internal.b.a(w1Var10.f40459d);
                oVar.u = (dagger.b) w3Var3.w.f27364a;
                oVar.v = (MutableLiveData) r3Var.f2.get();
                oVar.w = dagger.internal.b.a(w1Var10.f40463h);
                dagger.internal.b.a(w1Var10.f40465j);
                oVar.x = dagger.internal.b.a(w1Var10.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var10.Z.get();
                dagger.internal.b.a(w1Var10.v);
                oVar.z = dagger.internal.b.a(w1Var10.db);
                oVar.C = dagger.internal.b.a((f3) r3Var.J4);
                oVar.D = dagger.internal.b.a(w1Var10.O7);
                return oVar;
            case 91:
                SplitPageOverlayFragment splitPageOverlayFragment4 = r3Var.b;
                splitPageOverlayFragment4.getClass();
                return splitPageOverlayFragment4;
            case 92:
                return new in.swiggy.android.imOverlay.b((Fragment) r3Var.P3.get());
            case 93:
                in.swiggy.android.feature.header.location.b bVar4 = new in.swiggy.android.feature.header.location.b((Fragment) r3Var.P3.get());
                w1 w1Var11 = r3Var.f40227c;
                bVar4.b = (in.swiggy.android.navigation.a) ((w3) r3Var.U3).s.get();
                bVar4.f48932c = dagger.internal.b.a(w1Var11.f40463h);
                return bVar4;
            case 94:
                return in.swiggy.android.food.pageviewmodels.a0.l(r3Var.b, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (LocationManager) w1Var.g1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 95:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) r3Var.P3.get());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object k() {
        n4 n4Var = (n4) this.f39592c;
        l4 l4Var = (l4) this.f39594e;
        int i2 = 4;
        int i3 = 5;
        int i4 = 0;
        w1 w1Var = this.b;
        int i5 = this.f39593d;
        switch (i5) {
            case 0:
                l4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
                w1 w1Var2 = l4Var.b;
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
                n4 n4Var2 = l4Var.f39884c;
                n0VarA.b(TooltipHighlightFragment.class, n4Var2.f40028d);
                n0VarA.b(OfferInfoPopupFragment.class, n4Var2.f40029e);
                n0VarA.b(EgregiousCartHalfCardFragment.class, n4Var2.f40030f);
                n0VarA.b(MenuBadgeInfoBottomSheetFragment.class, n4Var2.f40031g);
                n0VarA.b(ProgressiveProfilingMenuBottomSheetFragment.class, n4Var2.f40032h);
                n0VarA.b(GroupOrderInteractionFragment.class, n4Var2.f40033i);
                n0VarA.b(PocketHeroOfferPopUpFragment.class, n4Var2.f40034j);
                n0VarA.b(ExclusivityCommsBottomSheetFragment.class, n4Var2.f40035k);
                n0VarA.b(VoiceSearchHalfCardFragment.class, n4Var2.f40036l);
                n0VarA.b(MenuFragmentV4.class, n4Var2.f40037m);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, n4Var2.n);
                n0VarA.b(MenuOutletSelectorFragment.class, l4Var.f39885d);
                n0VarA.b(MenuFasterOutletNudgeFragment.class, l4Var.f39886e);
                n0VarA.b(MenuV4CouponCardBottomSheetFragment.class, l4Var.f39887f);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, l4Var.f39888g);
                n0VarA.b(MenuComboPdpFragment.class, l4Var.f39889h);
                n0VarA.b(V2CustomizationHalfFragment.class, l4Var.f39890i);
                n0VarA.b(ComboCustomisationBottomSheet.class, l4Var.f39891j);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, l4Var.f39892k);
                n0VarA.b(SingleStepCustomizationFragment.class, l4Var.f39893l);
                n0VarA.b(in.swiggy.android.menupage.viewmodel.v.class, l4Var.f39894m);
                n0VarA.b(in.swiggy.android.menupage.provider.e.class, l4Var.n);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new h4(w1Var, n4Var, l4Var, 6);
            case 2:
                return new h4(w1Var, n4Var, l4Var, i3);
            case 3:
                return new h4(w1Var, n4Var, l4Var, i4);
            case 4:
                return new h4(w1Var, n4Var, l4Var, 3);
            case 5:
                return new h4(w1Var, n4Var, l4Var, i2);
            case 6:
                return new h4(w1Var, n4Var, l4Var, 2);
            case 7:
                return new h4(w1Var, n4Var, l4Var, 1);
            case 8:
                return new h4(w1Var, n4Var, l4Var, 7);
            case 9:
                return new h4(w1Var, n4Var, l4Var, 8);
            case 10:
                return new h4(w1Var, n4Var, l4Var, 9);
            case 11:
                return new h4(w1Var, n4Var, l4Var, 10);
            case 12:
                dagger.internal.e eVar = l4Var.r;
                n4 n4Var3 = l4Var.f39884c;
                w1 w1Var3 = l4Var.b;
                in.swiggy.android.cartkit.interfaces.b bVar = (in.swiggy.android.cartkit.interfaces.b) eVar.get();
                in.swiggy.android.menupage.service.b bVar2 = (in.swiggy.android.menupage.service.b) l4Var.t.get();
                com.google.android.play.core.integrity.d dVarA = w1Var.A();
                in.swiggy.android.tejas.feature.relevance.b bVar3 = (in.swiggy.android.tejas.feature.relevance.b) l4Var.x.get();
                in.swiggy.grouporder.data.usecase.b bVar4 = (in.swiggy.grouporder.data.usecase.b) l4Var.y.get();
                in.swiggy.grouporder.data.usecase.a aVar = new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var3.v3.get(), 5);
                in.swiggy.grouporder.data.usecase.a aVar2 = new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var3.v3.get(), 4);
                in.swiggy.grouporder.m mVar = (in.swiggy.grouporder.m) w1Var.w3.get();
                in.swiggy.grouporder.a aVar3 = (in.swiggy.grouporder.a) w1Var.V1.get();
                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                FlowContext flowContext = (FlowContext) n4Var.u.get();
                in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                MenuV2Activity menuV2Activity = n4Var.b;
                in.swiggy.android.commons.utils.a aVar5 = (in.swiggy.android.commons.utils.a) n4Var.f40027c.f40467l.get();
                menuV2Activity.getClass();
                aVar5.getClass();
                in.swiggy.android.menupage.viewmodel.s sVar = new in.swiggy.android.menupage.viewmodel.s(bVar, bVar2, dVarA, bVar3, bVar4, aVar, aVar2, mVar, aVar3, aVar4, flowContext, eVar2, eVar3, new com.airbnb.lottie.network.f(20, new WeakReference(menuV2Activity), aVar5), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.menupage.usecase.d((SharedPreferences) w1Var3.f40459d.get(), (IFeatureFlags) w1Var3.f40463h.get(), (ICartServiceProvider) n4Var3.z.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get()), (ICartServiceProvider) n4Var.z.get());
                sVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                w1Var3.B();
                sVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get();
                sVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var3.I5.get();
                sVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                sVar.f30503k = (SharedPreferences) w1Var3.f40459d.get();
                sVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                sVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                sVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                sVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                sVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                sVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                sVar.r = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                sVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                sVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get();
                sVar.T = (in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a) w1Var3.D8.get();
                sVar.U = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                sVar.V = (io.reactivex.internal.disposables.a) l4Var.z.get();
                sVar.W = (in.swiggy.android.cappingsdk.b) w1Var3.U7.get();
                sVar.X = (dagger.android.b) l4Var.A.get();
                sVar.Y = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                sVar.Z = (in.swiggy.android.menucommons.datamodel.h1) n4Var3.A.get();
                sVar.p0 = (in.swiggy.android.mxn.feature.menu.a) w1Var3.P7.get();
                sVar.A0 = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                sVar.C0 = (in.swiggy.android.discovery.timetracker.a) w1Var3.oa.get();
                sVar.c1 = new in.swiggy.android.dish.browsability.a((IFeatureFlags) w1Var3.f40463h.get());
                sVar.e1 = (IFeatureFlags) w1Var3.f40463h.get();
                sVar.g1 = (in.swiggy.android.tejas.feature.menu.usecase.interfaces.a) l4Var.D.get();
                sVar.p1 = dagger.internal.b.a(w1Var3.d3);
                sVar.x1 = new in.swiggy.android.menupage.prefetch.b((in.swiggy.android.tejas.commons.transformers.c) l4Var.u.get());
                sVar.y1 = (in.swiggy.android.services.appdebuglogs.c) n4Var3.E.get();
                sVar.A1 = (in.swiggy.android.tejas.feature.menu.usecase.impl.a) l4Var.E.get();
                sVar.C1 = (in.swiggy.android.discovery.backToTop.c) l4Var.G.get();
                sVar.W1 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var3.r9.get();
                sVar.Y1 = (SharedPreferences) w1Var3.f40459d.get();
                sVar.Z1 = (in.swiggy.android.menu.impl.a) l4Var.q.get();
                sVar.a2 = (in.swiggy.android.dish.impl.a) n4Var3.G.get();
                sVar.b2 = (dagger.b) l4Var.H.f27364a;
                sVar.c2 = (dagger.b) l4Var.I.f27364a;
                sVar.d2 = (io.reactivex.processors.b) l4Var.J.get();
                sVar.e2 = (in.swiggy.android.discovery.shimmercomms.d) w1Var3.N2.get();
                sVar.f2 = (in.swiggy.grouporder.analytics.a) l4Var.K.get();
                sVar.g2 = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                sVar.h2 = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                sVar.i2 = dagger.internal.b.a(n4Var3.w);
                sVar.j2 = dagger.internal.b.a(w1Var3.kb);
                sVar.k2 = dagger.internal.b.a(w1Var3.ib);
                sVar.l2 = dagger.internal.b.a(w1Var3.hb);
                sVar.m2 = w1Var3.u();
                sVar.n2 = dagger.internal.b.a(w1Var3.gb);
                sVar.o2 = dagger.internal.b.a(w1Var3.P);
                sVar.p2 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                sVar.q2 = dagger.internal.b.a(w1Var3.g3);
                sVar.r2 = w1Var3.i();
                sVar.X1 = (in.swiggy.android.dish.impl.c) l4Var.s.get();
                return sVar;
            case 13:
                MenuFragmentV4 menuFragmentV4 = l4Var.f39883a;
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.cartkit.interfaces.a aVar6 = (in.swiggy.android.cartkit.interfaces.a) l4Var.p.get();
                in.swiggy.android.menu.impl.a aVar7 = (in.swiggy.android.menu.impl.a) l4Var.q.get();
                in.swiggy.android.apputils.f fVar = (in.swiggy.android.apputils.f) w1Var.H5.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.b bVar5 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                menuFragmentV4.getClass();
                kVar.getClass();
                aVar6.getClass();
                aVar7.getClass();
                fVar.getClass();
                sharedPreferences.getClass();
                bVar5.getClass();
                return new in.swiggy.android.feature.menuv2.service.menuclickservice.a(kVar, aVar6, aVar7, fVar, sharedPreferences, bVar5);
            case 14:
                MenuFragmentV4 menuFragmentV5 = l4Var.f39883a;
                menuFragmentV5.getClass();
                return menuFragmentV5.C1();
            case 15:
                return new in.swiggy.android.menu.impl.a();
            case 16:
                MenuFragmentV4 menuFragmentV6 = l4Var.f39883a;
                in.swiggy.android.cartkit.interfaces.a aVar8 = (in.swiggy.android.cartkit.interfaces.a) l4Var.p.get();
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) n4Var.v.get();
                in.swiggy.android.dish.impl.c cVar = (in.swiggy.android.dish.impl.c) l4Var.s.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.analytics.interfaces.a aVar9 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) n4Var.z.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                FlowContext flowContext2 = (FlowContext) n4Var.u.get();
                in.swiggy.android.commons.utils.a aVar10 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                com.google.android.gms.measurement.internal.x xVar = new com.google.android.gms.measurement.internal.x(29);
                in.swiggy.android.commonapp.navigator.d dVar = new in.swiggy.android.commonapp.navigator.d(i4);
                in.swiggy.android.menupage.d dVar2 = (in.swiggy.android.menupage.d) w1Var.i3.get();
                dagger.a aVarA = dagger.internal.b.a(w1Var.d3);
                in.swiggy.koordinates.compass.core.b bVar6 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                dagger.a aVarA2 = dagger.internal.b.a(w1Var.g3);
                menuFragmentV6.getClass();
                aVar8.getClass();
                pVar.getClass();
                cVar.getClass();
                sharedPreferences2.getClass();
                kVar2.getClass();
                aVar9.getClass();
                iCartServiceProvider.getClass();
                cVar2.getClass();
                iFeatureFlags.getClass();
                aVar10.getClass();
                dVar2.getClass();
                aVarA.getClass();
                bVar6.getClass();
                aVarA2.getClass();
                Bundle arguments = menuFragmentV6.getArguments();
                String string = arguments != null ? arguments.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) : null;
                if (string == null) {
                    string = "";
                }
                return new in.swiggy.android.menupage.service.b(menuFragmentV6, menuFragmentV6, pVar, aVar8, cVar, sharedPreferences2, kVar2, aVar9, iCartServiceProvider.getCartService(new CartServiceProviderContext(string, null, 2, null)), cVar2, iFeatureFlags, flowContext2, ((in.swiggy.android.dependencyconfig.d) aVar10).a(), iCartServiceProvider, dVar, xVar, dVar2, aVarA, bVar6, aVarA2);
            case 17:
                return new in.swiggy.android.dish.impl.c();
            case 18:
                w1 w1Var4 = l4Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var4.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) l4Var.u.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) l4Var.v.get(), (in.swiggy.android.tejas.commons.transformers.c) l4Var.w.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return i9.j((fa) w1Var.r8.get());
            case 20:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 21:
                return g.f((fa) w1Var.r8.get());
            case 22:
                return new in.swiggy.grouporder.data.usecase.b((in.swiggy.grouporder.data.repository.a) w1Var.v3.get());
            case 23:
                return new io.reactivex.disposables.a();
            case 24:
                MenuFragmentV4 menuFragmentV7 = l4Var.f39883a;
                menuFragmentV7.getClass();
                return menuFragmentV7.t();
            case 25:
                return new in.swiggy.android.menupage.usecase.a((in.swiggy.android.tejas.feature.menu.repository.interfaces.a) l4Var.C.get(), (in.swiggy.android.analytics.newrelic.b) l4Var.b.f40465j.get());
            case 26:
                return new in.swiggy.android.tejas.feature.menu.repository.impl.a(l4Var.a());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                fa faVar = (fa) w1Var.r8.get();
                faVar.getClass();
                return new in.swiggy.android.tejas.feature.listing.t(((o6) faVar).Q());
            case 28:
                return new in.swiggy.android.tejas.feature.menu.usecase.impl.a((in.swiggy.android.tejas.feature.menu.repository.interfaces.a) l4Var.C.get());
            case 29:
                in.swiggy.android.discovery.backToTop.b bVar7 = (in.swiggy.android.discovery.backToTop.b) n4Var.F.get();
                in.swiggy.android.discovery.backToTop.a aVar11 = (in.swiggy.android.discovery.backToTop.a) l4Var.F.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                w1 w1Var5 = l4Var.b;
                return new in.swiggy.android.discovery.backToTop.c(bVar7, aVar11, cVar3, kVar3, new androidx.appcompat.app.t0((in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var5.v.get()), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 30:
                return new in.swiggy.android.discovery.backToTop.a((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 31:
                return new io.reactivex.processors.c();
            case 32:
                return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 33:
                return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
            case 34:
                MenuFragmentV4 menuFragmentV8 = l4Var.f39883a;
                menuFragmentV8.getClass();
                in.swiggy.android.menupage.provider.e eVarC5 = ((in.swiggy.android.menupage.viewmodel.s) menuFragmentV8.u1()).c5();
                com.facebook.appevents.internal.e.i(eVarC5);
                return eVarC5;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                MenuFragmentV4 menuFragmentV9 = l4Var.f39883a;
                menuFragmentV9.getClass();
                return Long.valueOf(((in.swiggy.android.menupage.viewmodel.s) menuFragmentV9.u1()).H3);
            case 36:
                io.reactivex.processors.b bVar8 = (io.reactivex.processors.b) l4Var.J.get();
                bVar8.getClass();
                return bVar8;
            case 37:
                return new MutableLiveData();
            case 38:
                MenuFragmentV4 menuFragmentV10 = l4Var.f39883a;
                menuFragmentV10.getClass();
                return menuFragmentV10;
            case 39:
                return null;
            case 40:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            default:
                defpackage.e.d(i5);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object l() {
        w3 w3Var = (w3) this.f39592c;
        p4 p4Var = (p4) this.f39594e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                MiniMxnFragmentViewModel miniMxnFragmentViewModel = new MiniMxnFragmentViewModel();
                w1 w1Var2 = p4Var.b;
                dagger.internal.b.a(w1Var2.Y);
                dagger.internal.b.a(w1Var2.v);
                miniMxnFragmentViewModel.f52681d = dagger.internal.b.a(w1Var2.E3);
                w3 w3Var2 = (w3) p4Var.o2;
                dagger.internal.b.a(w3Var2.f40486g);
                dagger.internal.b.a(w1Var2.I);
                dagger.internal.b.a((f3) p4Var.H2);
                miniMxnFragmentViewModel.f52682e = dagger.internal.b.a((f3) p4Var.J2);
                miniMxnFragmentViewModel.f52683f = dagger.internal.b.a(w1Var2.E3);
                miniMxnFragmentViewModel.f52684g = dagger.internal.b.a(w1Var2.L7);
                miniMxnFragmentViewModel.f52685h = dagger.internal.b.a(w1Var2.K7);
                miniMxnFragmentViewModel.f52686i = dagger.internal.b.a((f3) p4Var.L2);
                dagger.internal.b.a(w1Var2.r);
                miniMxnFragmentViewModel.f52687j = dagger.internal.b.a(w1Var2.f40465j);
                miniMxnFragmentViewModel.f52688k = dagger.internal.b.a(w3Var2.f40485f);
                miniMxnFragmentViewModel.f52689l = dagger.internal.b.a(w1Var2.o);
                miniMxnFragmentViewModel.f52690m = dagger.internal.b.a(w1Var2.f40463h);
                miniMxnFragmentViewModel.n = dagger.internal.b.a(p4Var.l2);
                miniMxnFragmentViewModel.o = dagger.internal.b.a((dagger.internal.c) p4Var.Z2);
                miniMxnFragmentViewModel.p = dagger.internal.b.a((dagger.internal.c) p4Var.a3);
                miniMxnFragmentViewModel.q = dagger.internal.b.a((dagger.internal.c) p4Var.b3);
                miniMxnFragmentViewModel.r = dagger.internal.b.a((dagger.internal.c) p4Var.c3);
                return miniMxnFragmentViewModel;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.p((in.swiggy.android.viewmodelfactoryutils.e) p4Var.p.get()), ImmutableMap.k(), w1Var.t(), (String) p4Var.f40128c.get());
            case 2:
                dagger.internal.e eVar = p4Var.f40129d;
                w1 w1Var3 = p4Var.b;
                in.swiggy.android.feature.listing.factories.c cVar = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar.get(), (dagger.b) p4Var.f40138m.f27364a, (dagger.b) p4Var.n.f27364a, (dagger.b) p4Var.r.f27364a, (dagger.b) p4Var.t.f27364a, (String) p4Var.f40128c.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.mndutils.interfaces.p) w3Var.f40485f.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) p4Var.f40135j.get(), (String) p4Var.f40136k.get(), (String) p4Var.f40137l.get(), (dagger.b) p4Var.y1.f27364a, (dagger.b) p4Var.A1.f27364a, (dagger.b) p4Var.C1.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) p4Var.o.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) p4Var.p1.f27364a, (dagger.b) p4Var.x1.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) p4Var.T1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) p4Var.U1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(p4Var.a(), (dagger.b) p4Var.V1.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) p4Var.D2).get(), (in.swiggy.android.listingkit.interfaces.k) ((w3) p4Var.o2).f40486g.get(), (in.swiggy.android.gridsectionfactory.view.a) ((f3) p4Var.q2).get(), dagger.internal.b.a(w1Var3.E3), dagger.internal.b.a(w1Var3.La), (SharedPreferences) w1Var3.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) p4Var.W1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) p4Var.X1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) p4Var.Y1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) p4Var.Z1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) p4Var.a2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) p4Var.b2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (dagger.b) p4Var.c2.f27364a, (dagger.b) p4Var.d2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) p4Var.e2.f27364a, (dagger.b) p4Var.f2.f27364a)), dagger.internal.b.a((f3) p4Var.G2), (dagger.b) p4Var.g2.f27364a, (dagger.b) p4Var.h2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) p4Var.i2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.f(p4Var.b()));
                cVar.W = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                return cVar;
            case 3:
                return new in.swiggy.android.mxn.analytics.c((String) p4Var.f40128c.get());
            case 4:
                MiniMxnFragment miniMxnFragment = (MiniMxnFragment) p4Var.n2;
                miniMxnFragment.getClass();
                return ((MiniMxnFragmentViewModel) miniMxnFragment.E1()).U3().d();
            case 5:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) p4Var.f40130e.get();
                bVar.getClass();
                return bVar;
            case 6:
                return new io.reactivex.processors.c();
            case 7:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((f3) p4Var.q2).get());
            case 8:
                p4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 9:
                MiniMxnFragment miniMxnFragment2 = (MiniMxnFragment) p4Var.n2;
                miniMxnFragment2.getClass();
                in.swiggy.android.listingkit.handlers.c cVar2 = (in.swiggy.android.listingkit.handlers.c) miniMxnFragment2.E1();
                com.facebook.appevents.internal.e.i(cVar2);
                return cVar2;
            case 10:
            case 11:
            case 14:
            case 26:
                return null;
            case 12:
                return new io.reactivex.disposables.a();
            case 13:
                return "";
            case 15:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 16:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 17:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 18:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 20:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 21:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 22:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 23:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 24:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 25:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 28:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) p4Var.d());
            case 29:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 30:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 31:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 32:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 33:
                p4Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(10);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 34:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) p4Var.x.f27364a, (io.reactivex.internal.disposables.a) p4Var.f40135j.get());
                dVar.f74521e = p4Var.a();
                w3 w3Var3 = (w3) p4Var.o2;
                dVar.f74522f = (in.swiggy.android.dish.impl.a) w3Var3.f40488i.get();
                w1 w1Var4 = p4Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var4.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var4.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var4.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) w3Var3.f40489j.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) p4Var.f40132g.get();
                return dVar;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var.A2).get();
                aVar.getClass();
                bVar2.b = aVar;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var.A2).get();
                aVar2.getClass();
                bVar3.b = aVar2;
                return ImmutableMap.l(rxWidgetType, bVar2, rxWidgetType2, bVar3);
            case 36:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar4 = (in.swiggy.android.cartkit.interfaces.a) w3Var.r.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar5 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var5 = p4Var.b;
                w1 w1Var6 = p4Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar3, jVar, iVar, aVar3, aVar4, kVar2, bVar4, bVar5, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var5.f40463h.get()), (ICartServiceProvider) w3Var.f40490k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) p4Var.f40133h.get(), (in.swiggy.android.dishkit.interfaces.a) w3Var.f40489j.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) p4Var.f40135j.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) p4Var.f40132g.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 37:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var.A2).get();
                aVar6.getClass();
                aVar5.b = aVar6;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var.A2).get();
                aVar8.getClass();
                aVar7.b = aVar8;
                return ImmutableMap.l(rxWidgetType3, aVar5, rxWidgetType4, aVar7);
            case 38:
                p4Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                p4 p4Var2 = (p4) p4Var.p2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var2.A2).get();
                aVar9.getClass();
                cVar4.b = aVar9;
                n0VarA3.b(obj, cVar4);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var2.A2).get();
                aVar10.getClass();
                cVar5.b = aVar10;
                n0VarA3.b(obj2, cVar5);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var2.A2).get();
                aVar11.getClass();
                cVar6.b = aVar11;
                n0VarA3.b(obj3, cVar6);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var2.A2).get();
                aVar12.getClass();
                cVar7.b = aVar12;
                n0VarA3.b(obj4, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var2.A2).get();
                aVar13.getClass();
                cVar8.b = aVar13;
                n0VarA3.b(obj5, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) ((f3) p4Var2.A2).get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 39:
                p4Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 40:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar14 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                w1 w1Var7 = p4Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar14, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var7.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (f3) p4Var.C2, (IFeatureFlags) w1Var7.f40463h.get(), dagger.internal.b.a(w1Var7.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var7.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var7.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var7.Y.get(), p4Var.f40132g, w1Var7.P0(), (in.swiggy.android.analytics.impl.a) w1Var7.Q.get(), w1Var7.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), dagger.internal.b.a(w1Var7.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) ((f3) p4Var.z2).get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var7.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get(), w1Var7.n0(), w1Var7.H(), w1Var7.J0(), (in.swiggy.android.imCart.u) w1Var7.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) ((w3) p4Var.o2).f40486g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var7.y9.get(), w1Var7.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.android.apputils.c0) w1Var7.s3.get()));
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) p4Var.f40135j.get());
            case 42:
                return new in.swiggy.android.listingkit.utils.f(p4Var.b());
            case 43:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 44:
                return new MutableLiveData();
            case 45:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 46:
                return l0.a();
            case 47:
                w1 w1Var8 = p4Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get()));
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 49:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) w3Var.f40486g.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((f3) p4Var.I2).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(p4Var.j2);
                w1 w1Var9 = p4Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var9.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var9.v9);
                return h1Var;
            case 50:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 51:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((f3) p4Var.q2), dagger.internal.b.a((f3) p4Var.K2));
            case 52:
                p4Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 53:
                w1 w1Var10 = p4Var.b;
                w1 w1Var11 = p4Var.b;
                return new in.swiggy.android.instamart.repository.j(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) w1Var10.Z2.get()), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) p4Var.q.get(), (in.swiggy.android.analytics.newrelic.b) w1Var11.f40465j.get()), (in.swiggy.android.tejas.api.c) p4Var.s.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var11.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2));
            case 54:
                return da.b((fa) w1Var.r8.get());
            case 55:
                return i9.h((fa) w1Var.r8.get());
            case 56:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.colorvariant.c((dagger.b) p4Var.m2.f27364a));
            case 57:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.imagevariant.c((dagger.b) ((dagger.internal.c) p4Var.V2).f27364a));
            case 58:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.quantityvariant.c((dagger.b) ((dagger.internal.c) p4Var.W2).f27364a));
            case 59:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.sizevariant.c((dagger.b) ((dagger.internal.c) p4Var.X2).f27364a));
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.multivariant.a((dagger.b) ((dagger.internal.c) p4Var.Y2).f27364a));
            case 61:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) p4Var.X.get(), (in.swiggy.android.mndutils.interfaces.r) p4Var.N.get());
            case 62:
                Fragment fragment = (Fragment) p4Var.u.get();
                dagger.a aVarA = dagger.internal.b.a(p4Var.N);
                w1 w1Var12 = p4Var.b;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var12.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var12.H3);
                dagger.a aVarA4 = dagger.internal.b.a(p4Var.O);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var12.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var12.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var12.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var12.Y);
                w3 w3Var4 = (w3) p4Var.o2;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(w3Var4.r), (in.swiggy.android.apputils.c0) w1Var12.s3.get(), dagger.internal.b.a(w1Var12.Ga));
                oVar.f42419l = dagger.internal.b.a(p4Var.P);
                oVar.f42420m = dagger.internal.b.a(w1Var12.j3);
                oVar.n = dagger.internal.b.a(w1Var12.T1);
                oVar.o = dagger.internal.b.a(w1Var12.N);
                oVar.p = dagger.internal.b.a(w1Var12.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var12.r);
                oVar.s = Optional.of(w3Var4.a());
                Optional.of(w1Var12.I0());
                oVar.t = dagger.internal.b.a(w1Var12.f40459d);
                oVar.u = (dagger.b) w3Var4.w.f27364a;
                oVar.v = (MutableLiveData) p4Var.o.get();
                oVar.w = dagger.internal.b.a(w1Var12.f40463h);
                dagger.internal.b.a(w1Var12.f40465j);
                oVar.x = dagger.internal.b.a(w1Var12.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var12.Z.get();
                dagger.internal.b.a(w1Var12.v);
                oVar.z = dagger.internal.b.a(w1Var12.db);
                oVar.C = dagger.internal.b.a((f3) p4Var.T2);
                oVar.D = dagger.internal.b.a(w1Var12.O7);
                return oVar;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                MiniMxnFragment miniMxnFragment3 = (MiniMxnFragment) p4Var.n2;
                miniMxnFragment3.getClass();
                return miniMxnFragment3;
            case 64:
                return new in.swiggy.android.imOverlay.b((WeakReference) p4Var.B.get());
            case 65:
                MiniMxnFragment miniMxnFragment4 = (MiniMxnFragment) p4Var.n2;
                miniMxnFragment4.getClass();
                return new WeakReference(miniMxnFragment4);
            case 66:
                in.swiggy.android.feature.header.location.b bVar6 = new in.swiggy.android.feature.header.location.b((Fragment) p4Var.u.get());
                w1 w1Var13 = p4Var.b;
                bVar6.b = (in.swiggy.android.navigation.a) ((w3) p4Var.o2).s.get();
                bVar6.f48932c = dagger.internal.b.a(w1Var13.f40463h);
                return bVar6;
            case 67:
                MiniMxnFragment miniMxnFragment5 = (MiniMxnFragment) p4Var.n2;
                in.swiggy.koordinates.compass.core.b bVar7 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar15 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                miniMxnFragment5.getClass();
                bVar7.getClass();
                locationManager.getClass();
                aVar15.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(miniMxnFragment5, bVar7, locationManager, aVar15);
            case 68:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) p4Var.u.get());
            case 69:
                in.swiggy.android.feature.web.a aVar16 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                MiniMxnFragment miniMxnFragment6 = (MiniMxnFragment) p4Var.n2;
                in.swiggy.android.deeplink.c cVar9 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar17 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar16.getClass();
                miniMxnFragment6.getClass();
                cVar9.getClass();
                sharedPreferences2.getClass();
                aVar17.getClass();
                return new in.swiggy.android.discovery.services.a(aVar16, miniMxnFragment6, cVar9, sharedPreferences2, "", aVar17);
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object m() {
        y0 y0Var = (y0) this.f39592c;
        t4 t4Var = (t4) this.f39594e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                in.swiggy.android.searchresults.instamartoos.a aVar = new in.swiggy.android.searchresults.instamartoos.a();
                w1 w1Var2 = t4Var.b;
                aVar.f64057d = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                aVar.f64058e = (in.swiggy.android.instamart.repository.g) w1Var2.H7.get();
                aVar.f64059f = dagger.internal.b.a(t4Var.r3);
                aVar.f64060g = (in.swiggy.android.mxn.grid.nativemxn.j) t4Var.f40336j.get();
                aVar.f64061h = (IFeatureFlags) w1Var2.f40463h.get();
                aVar.f64062i = dagger.internal.b.a(t4Var.O3);
                aVar.f64063j = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                return aVar;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) t4Var.F2.get(), (in.swiggy.android.viewmodelfactoryutils.e) t4Var.N3.get()), ImmutableMap.k(), w1Var.t(), (String) t4Var.f40331e.get());
            case 2:
                dagger.internal.e eVar = t4Var.f40332f;
                w1 w1Var3 = t4Var.b;
                in.swiggy.android.feature.listing.factories.c cVar = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar.get(), (dagger.b) t4Var.f40338l.f27364a, (dagger.b) t4Var.o.f27364a, (dagger.b) t4Var.p.f27364a, (dagger.b) t4Var.q.f27364a, (String) t4Var.f40331e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.mndutils.interfaces.p) y0Var.f40588f.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) t4Var.r.get(), (String) t4Var.s.get(), (String) t4Var.t.get(), (dagger.b) t4Var.j2.f27364a, (dagger.b) t4Var.k2.f27364a, (dagger.b) t4Var.l2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) y0Var.u.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) t4Var.h2.f27364a, (dagger.b) t4Var.i2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) t4Var.m2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) t4Var.n2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(t4Var.a(), (dagger.b) t4Var.o2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), (in.swiggy.android.listingkit.interfaces.k) t4Var.f40329c.f40589g.get(), (in.swiggy.android.gridsectionfactory.view.a) t4Var.f40335i.get(), dagger.internal.b.a(w1Var3.E3), dagger.internal.b.a(w1Var3.La), (SharedPreferences) w1Var3.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) t4Var.p2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) t4Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) t4Var.r2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) t4Var.u2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) t4Var.v2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) t4Var.w2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (dagger.b) t4Var.x2.f27364a, (dagger.b) t4Var.y2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) t4Var.z2.f27364a, (dagger.b) t4Var.A2.f27364a)), dagger.internal.b.a(t4Var.B2), (dagger.b) t4Var.C2.f27364a, (dagger.b) t4Var.D2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) t4Var.E2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.f(t4Var.b()));
                cVar.W = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                return cVar;
            case 3:
                return new in.swiggy.android.mxn.analytics.c((String) t4Var.f40331e.get());
            case 4:
                SearchEntryPoint searchEntryPoint = SearchEntryPoint.INSTAMART;
                searchEntryPoint.getClass();
                return in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()] == 3 ? "store-menu-search-instamart" : "explore";
            case 5:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) t4Var.f40333g.get();
                bVar.getClass();
                return bVar;
            case 6:
                return new io.reactivex.processors.c();
            case 7:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) t4Var.f40335i.get());
            case 8:
                t4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 9:
                OutOfStockFragment outOfStockFragment = t4Var.f40328a;
                outOfStockFragment.getClass();
                in.swiggy.android.listingkit.handlers.c cVar2 = (in.swiggy.android.listingkit.handlers.c) outOfStockFragment.E1();
                com.facebook.appevents.internal.e.i(cVar2);
                return cVar2;
            case 10:
            case 11:
            case 14:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 29:
            case 37:
            case 59:
                return null;
            case 12:
                OutOfStockFragment outOfStockFragment2 = t4Var.f40328a;
                outOfStockFragment2.getClass();
                in.swiggy.android.searchcommons.n nVar = outOfStockFragment2.Z1;
                com.facebook.appevents.internal.e.i(nVar);
                return nVar;
            case 13:
            case 55:
                return "";
            case 15:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 16:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 17:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 18:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 20:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 21:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 22:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 23:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 24:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 25:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 26:
                return new in.swiggy.android.dish.impl.a();
            case 28:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) t4Var.f40331e.get(), dagger.internal.b.a(t4Var.b.N), (String) t4Var.f40331e.get());
            case 30:
                return new in.swiggy.android.menu.impl.a();
            case 31:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 32:
                t4Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar2 = new in.swiggy.android.dovoucher.factory.a(0);
                aVar2.b = (dagger.b) t4Var.p1.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar2);
                bVarN.f73057c = (dagger.b) t4Var.V1.f27364a;
                w1 w1Var4 = t4Var.b;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar2 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get());
                bVar2.f72382c = (dagger.b) t4Var.X1.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA2, GridMealsSection.class, bVar2);
                aVarV.b = (dagger.b) t4Var.Z1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) t4Var.a2.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) t4Var.c2.f27364a;
                aVarA.b = (dagger.b) t4Var.d2.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var4.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) t4Var.e2.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), da.c(w1Var4)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), 0));
                y0 y0Var2 = t4Var.f40329c;
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) y0Var2.f40589g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), t4Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), w1Var4.n0(), dagger.internal.b.a(w1Var4.Y), (in.swiggy.android.listingkit.interfaces.k) y0Var2.f40589g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), t4Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var4.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), (in.swiggy.android.instamart.repository.d) w1Var4.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(t4Var.a(), da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) t4Var.g2.get(), (dagger.b) t4Var.E.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA2.a());
            case 33:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 34:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 36:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 38:
                t4Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(10);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 39:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) t4Var.E.f27364a, (io.reactivex.internal.disposables.a) t4Var.r.get());
                dVar.f74521e = t4Var.a();
                dVar.f74522f = (in.swiggy.android.dish.impl.a) t4Var.W.get();
                w1 w1Var5 = t4Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) t4Var.X.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) t4Var.f40337k.get();
                return dVar;
            case 40:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var.Y1.get();
                aVar3.getClass();
                bVar3.b = aVar3;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var.Y1.get();
                aVar4.getClass();
                bVar4.b = aVar4;
                return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
            case RequestError.NO_DEV_KEY /* 41 */:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar2 = t4Var.U1;
                w1 w1Var6 = t4Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar3, jVar, iVar, aVar5, (in.swiggy.android.cartkit.interfaces.a) eVar2.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) t4Var.f40339m.get(), (in.swiggy.android.dishkit.interfaces.a) t4Var.X.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) t4Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) t4Var.f40337k.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 42:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var.Y1.get();
                aVar7.getClass();
                aVar6.b = aVar7;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var.Y1.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                return ImmutableMap.l(rxWidgetType3, aVar6, rxWidgetType4, aVar8);
            case 43:
                t4Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                t4 t4Var2 = t4Var.f40330d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var2.Y1.get();
                aVar10.getClass();
                cVar4.b = aVar10;
                n0VarA4.b(obj, cVar4);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var2.Y1.get();
                aVar11.getClass();
                cVar5.b = aVar11;
                n0VarA4.b(obj2, cVar5);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var2.Y1.get();
                aVar12.getClass();
                cVar6.b = aVar12;
                n0VarA4.b(obj3, cVar6);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var2.Y1.get();
                aVar13.getClass();
                cVar7.b = aVar13;
                n0VarA4.b(obj4, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var2.Y1.get();
                aVar14.getClass();
                cVar8.b = aVar14;
                n0VarA4.b(obj5, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) t4Var2.Y1.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 44:
                t4Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 45:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar15 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var7 = t4Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar15, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var7.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), t4Var.f2, (IFeatureFlags) w1Var7.f40463h.get(), dagger.internal.b.a(w1Var7.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var7.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var7.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var7.Y.get(), t4Var.f40337k, w1Var7.P0(), (in.swiggy.android.analytics.impl.a) w1Var7.Q.get(), w1Var7.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), dagger.internal.b.a(w1Var7.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) t4Var.c1.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var7.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get(), w1Var7.n0(), w1Var7.H(), w1Var7.J0(), (in.swiggy.android.imCart.u) w1Var7.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) t4Var.f40329c.f40589g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var7.y9.get(), w1Var7.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.android.apputils.c0) w1Var7.s3.get()));
            case 46:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) t4Var.r.get());
            case 47:
                return new in.swiggy.android.listingkit.utils.f(t4Var.b());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 49:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 50:
                return l0.a();
            case 51:
                w1 w1Var8 = t4Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get()));
            case 52:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 53:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) t4Var.H2.get(), (in.swiggy.android.listingkit.interfaces.e) t4Var.I2.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) t4Var.f40331e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) t4Var.J2.f27364a, (dagger.b) t4Var.I.f27364a, (dagger.b) t4Var.H.f27364a, (dagger.b) t4Var.K2.f27364a, (dagger.b) t4Var.L2.f27364a, (dagger.b) t4Var.N2.f27364a, (dagger.b) t4Var.O2.f27364a, (dagger.b) t4Var.P2.f27364a, (dagger.b) t4Var.a3.f27364a, (dagger.b) t4Var.b3.f27364a, (dagger.b) t4Var.c3.f27364a, (dagger.b) t4Var.d3.f27364a, (dagger.b) t4Var.e3.f27364a, (dagger.b) t4Var.f3.f27364a, (dagger.b) t4Var.g3.f27364a, (dagger.b) t4Var.h3.f27364a, (dagger.b) t4Var.i3.f27364a, (dagger.b) t4Var.j3.f27364a, (dagger.b) t4Var.k3.f27364a, (dagger.b) t4Var.l3.f27364a, (dagger.b) t4Var.m3.f27364a, (dagger.b) t4Var.n3.f27364a, (dagger.b) t4Var.o3.f27364a, (dagger.b) t4Var.p3.f27364a, (dagger.b) t4Var.x.f27364a, (dagger.b) t4Var.q3.f27364a, (dagger.b) t4Var.t3.f27364a, (dagger.b) t4Var.u3.f27364a, (dagger.b) t4Var.v3.f27364a, (dagger.b) t4Var.w3.f27364a, (dagger.b) t4Var.y3.f27364a, (dagger.b) t4Var.A3.f27364a, (dagger.b) t4Var.u.f27364a, (dagger.b) t4Var.B3.f27364a, (dagger.b) t4Var.C3.f27364a, (dagger.b) t4Var.G3.f27364a, (dagger.b) t4Var.Z.f27364a, (dagger.b) t4Var.H3.f27364a, (dagger.b) t4Var.I3.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) t4Var.J3.f27364a, (dagger.b) t4Var.K3.f27364a, (dagger.b) t4Var.L3.f27364a, (dagger.b) t4Var.M3.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) t4Var.f40336j.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) t4Var.f40339m.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) t4Var.f40337k.get();
                return fVar;
            case 54:
                String str = (String) t4Var.f40331e.get();
                String str2 = (String) t4Var.G2.get();
                String str3 = (String) t4Var.s.get();
                str.getClass();
                str2.getClass();
                return new in.swiggy.android.dodineoutwidgets.analytics.a(str, str2, str3, (in.swiggy.android.dataencryption.c) null);
            case 56:
                String str4 = (String) t4Var.f40331e.get();
                return m0.z(str4, str4);
            case 57:
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar2.getClass();
                return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.pale_grey_two, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_27dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.g.dimen_17dp, Font.Bold, in.swiggy.android.commonsui.ui.g.dimen_0dp, false);
            case 58:
                String str5 = (String) t4Var.f40331e.get();
                return n0.u(str5, str5);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(t4Var.f40335i), dagger.internal.b.a(t4Var.s3));
            case 61:
                t4Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 62:
                return new in.swiggy.android.dovoucher.utils.b();
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) t4Var.b.G3.get())));
            case 64:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var9 = t4Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var9.o.get(), (SharedPreferences) w1Var9.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) t4Var.f40331e.get(), (Handler) t4Var.E3.get());
            case 65:
                return new Handler(Looper.getMainLooper());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object n() {
        v4 v4Var = (v4) this.f39594e;
        w1 w1Var = this.b;
        int i2 = this.f39593d;
        switch (i2) {
            case 0:
                dagger.internal.e eVar = v4Var.f40429c;
                w1 w1Var2 = v4Var.b;
                in.swiggy.android.docamerapaybill.viewmodels.e eVar2 = new in.swiggy.android.docamerapaybill.viewmodels.e((String) eVar.get(), new in.swiggy.android.docamerapaybill.repository.d((in.swiggy.android.dineout.api.d) v4Var.f40430d.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) v4Var.f40431e.get()), (in.swiggy.android.tejas.api.c) v4Var.f40432f.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 1)), (dagger.b) ((dagger.internal.c) v4Var.n).f27364a, (dagger.b) ((dagger.internal.c) v4Var.o).f27364a, (dagger.b) ((dagger.internal.c) v4Var.p).f27364a, (dagger.b) ((dagger.internal.c) v4Var.q).f27364a, (dagger.b) ((dagger.internal.c) v4Var.r).f27364a, dagger.internal.b.a(w1Var.S));
                eVar2.f45453k = new in.swiggy.android.doutils.viewmodels.a();
                eVar2.f45454l = (in.swiggy.android.discovery.services.d) v4Var.f40435i.get();
                eVar2.f45455m = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                eVar2.n = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                eVar2.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                eVar2.p = (in.swiggy.android.analytics.impl.a) w1Var2.Q.get();
                eVar2.q = in.swiggy.android.config.e.k();
                eVar2.r = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                eVar2.s = (in.swiggy.android.discovery.services.a) v4Var.f40436j.get();
                eVar2.t = (in.swiggy.android.mndutils.interfaces.p) v4Var.f40433g.get();
                eVar2.u = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
                eVar2.v = dagger.internal.b.a(w1Var2.f40463h);
                eVar2.w = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
                return eVar2;
            case 1:
                return "DO-PayBill";
            case 2:
                return (in.swiggy.android.dineout.api.d) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.dineout.api.d.class);
            case 3:
                return i9.j((fa) w1Var.r8.get());
            case 4:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 5:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) v4Var.f40433g.get());
            case 6:
                return new in.swiggy.android.discovery.navigation.b();
            case 7:
                return new in.swiggy.android.discovery.services.d((String) v4Var.f40429c.get());
            case 8:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                PayBillDineoutFragment payBillDineoutFragment = (PayBillDineoutFragment) v4Var.f40438l;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar.getClass();
                payBillDineoutFragment.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                aVar2.getClass();
                return new in.swiggy.android.discovery.services.a(aVar, payBillDineoutFragment, cVar, sharedPreferences, "HomeDiscoveryFragment", aVar2);
            case 9:
                return new in.swiggy.android.dinersone.navigation.d(new in.swiggy.android.analytics.gtm.b(6), (in.swiggy.android.discovery.services.a) v4Var.f40436j.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.navigation.a) ((f0) this.f39592c).f39575f.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object o() {
        s0 s0Var = (s0) this.f39592c;
        e1 e1Var = (e1) this.f39594e;
        PrintPreviewFragment printPreviewFragment = (PrintPreviewFragment) e1Var.f39512m;
        s0 s0Var2 = (s0) e1Var.n;
        w1 w1Var = e1Var.b;
        w1 w1Var2 = this.b;
        int i2 = this.f39593d;
        switch (i2) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(87);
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
                n0VarA.b(PrintPreviewFragment.class, (q4) s0Var2.f40252e);
                n0VarA.b(DocumentUploadStatusBottomSheetFragment.class, (q4) s0Var2.f40253f);
                n0VarA.b(in.swiggy.android.feature.print.viewmodels.z.class, (f3) e1Var.o);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new p3(1, s0Var, w1Var2, e1Var);
            case 2:
                in.swiggy.android.feature.print.b bVar = (in.swiggy.android.feature.print.b) e1Var.f39503d.get();
                androidx.constraintlayout.core.motion.utils.f fVar = new androidx.constraintlayout.core.motion.utils.f((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.I.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.listingkit.interfaces.k) s0Var2.f40257j.get());
                fVar.f9034g = (dagger.b) e1Var.f39504e.f27364a;
                fVar.f9035h = (dagger.b) e1Var.f39508i.f27364a;
                fVar.f9036i = (dagger.b) e1Var.f39509j.f27364a;
                in.swiggy.android.feature.print.viewmodels.z zVar = new in.swiggy.android.feature.print.viewmodels.z(bVar, fVar, (in.swiggy.android.feature.print.c) e1Var.f39507h.get(), new in.swiggy.android.feature.print.d());
                zVar.f49861h = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                zVar.f49862i = (in.swiggy.android.imCart.y) w1Var.E3.get();
                zVar.f49863j = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                zVar.f49864k = (dagger.b) e1Var.f39510k.f27364a;
                zVar.f49865l = (dagger.b) e1Var.f39511l.f27364a;
                zVar.f49866m = dagger.internal.b.a(w1Var.Y);
                zVar.n = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                zVar.o = dagger.internal.b.a(e1Var.f39503d);
                zVar.p = dagger.internal.b.a(s0Var2.f40257j);
                zVar.q = dagger.internal.b.a(w1Var.o);
                return zVar;
            case 3:
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) s0Var.f40257j.get();
                in.swiggy.android.instamart.repository.k kVar2 = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                in.swiggy.android.feature.print.f fVar2 = (in.swiggy.android.feature.print.f) e1Var.f39502c.get();
                in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
                printPreviewFragment.getClass();
                kVar.getClass();
                kVar2.getClass();
                aVar.getClass();
                fVar2.getClass();
                bVar2.getClass();
                return new in.swiggy.android.feature.print.b(printPreviewFragment, kVar, kVar2, aVar, fVar2, bVar2);
            case 4:
                in.swiggy.android.feature.print.f fVar3 = new in.swiggy.android.feature.print.f(printPreviewFragment);
                fVar3.f49723c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                return fVar3;
            case 5:
                return new in.swiggy.android.feature.print.d();
            case 6:
                in.swiggy.android.feature.print.e eVar = new in.swiggy.android.feature.print.e(new androidx.camera.core.imagecapture.k((IPrintApi) s0Var2.f40258k.get(), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) e1Var.f39505f.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.tejas.api.c) e1Var.f39506g.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3)));
                in.swiggy.koordinates.compass.core.b bVar3 = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                in.swiggy.android.instamart.repository.k kVar3 = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
                in.swiggy.android.feature.print.d dVar = new in.swiggy.android.feature.print.d();
                bVar3.getClass();
                kVar3.getClass();
                return new in.swiggy.android.feature.print.c(eVar, bVar3, kVar3, dVar);
            case 7:
                return da.b((fa) w1Var2.r8.get());
            case 8:
                return i9.h((fa) w1Var2.r8.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object p() {
        String string;
        m3 m3Var = (m3) this.f39592c;
        q0 q0Var = (q0) this.f39594e;
        w1 w1Var = this.b;
        int i2 = this.f39593d;
        switch (i2) {
            case 0:
                in.swiggy.android.reels.fragment.e eVar = new in.swiggy.android.reels.fragment.e(new in.swiggy.android.imshoppinglist.databinding.f((in.swiggy.android.discovery.collection.b) ((f3) q0Var.n).get()), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) q0Var.f40175l), (in.swiggy.android.mxn.feature.reels.analytics.b) q0Var.f40166c.get(), (in.swiggy.android.dodineoutwidgets.viewmodels.h) m3Var.p2.get(), (in.swiggy.android.mxn.feature.reels.usecase.a) q0Var.f40167d.get());
                eVar.r = dagger.internal.b.a((f3) q0Var.o);
                eVar.s = (dagger.b) ((dagger.internal.c) q0Var.t).f27364a;
                w1 w1Var2 = q0Var.b;
                eVar.t = dagger.internal.b.a(w1Var2.c8);
                m3 m3Var2 = (m3) q0Var.f40176m;
                eVar.u = dagger.internal.b.a(m3Var2.o2);
                eVar.v = dagger.internal.b.a(m3Var2.w2);
                eVar.M = dagger.internal.b.a((f3) q0Var.q);
                eVar.N = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
                eVar.O = (dagger.b) ((dagger.internal.c) q0Var.r).f27364a;
                return eVar;
            case 1:
                q0Var.getClass();
                w1 w1Var3 = q0Var.b;
                in.swiggy.android.tejas.feature.landing.d dVar = new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var3.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get());
                m3 m3Var3 = (m3) q0Var.f40176m;
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(dVar, (in.swiggy.android.tejas.commons.transformers.c) m3Var3.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var3.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var3.k2.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 2:
                return new in.swiggy.android.mxn.feature.reels.analytics.b((in.swiggy.android.analytics.interfaces.a) q0Var.b.N.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) q0Var.f40175l));
            case 3:
                ReelsFragment reelsFragment = (ReelsFragment) q0Var.f40175l;
                reelsFragment.getClass();
                Bundle arguments = reelsFragment.getArguments();
                if (arguments == null || (string = arguments.getString("source")) == null) {
                    string = "";
                }
                in.swiggy.android.mxn.feature.reels.usecase.a aVar = new in.swiggy.android.mxn.feature.reels.usecase.a();
                aVar.f59134a = string;
                return aVar;
            case 4:
                return new in.swiggy.android.apputils.l((SharedPreferences) w1Var.f40459d.get());
            case 5:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.p((in.swiggy.android.viewmodelfactoryutils.e) q0Var.f40174k.get()), ImmutableMap.k(), w1Var.t(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) q0Var.f40175l));
            case 6:
                return new in.swiggy.android.reels.factory.a((dagger.b) ((dagger.internal.c) q0Var.u).f27364a, (dagger.b) ((dagger.internal.c) q0Var.p).f27364a, (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.reels.usecase.b) q0Var.f40169f.get(), (in.swiggy.android.mxn.feature.reels.analytics.b) q0Var.f40166c.get(), (ObservableBoolean) q0Var.f40170g.get(), (in.swiggy.android.mxn.feature.reels.usecase.a) q0Var.f40167d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) q0Var.f40175l), ((Boolean) q0Var.f40171h.get()).booleanValue(), (in.swiggy.android.reels.fragment.e) q0Var.f40172i.get(), dagger.internal.b.a(m3Var.y2), dagger.internal.b.a(w1Var.r), (in.swiggy.android.listingkit.handlers.a) q0Var.f40173j.get(), (io.reactivex.internal.disposables.a) q0Var.f40168e.get());
            case 7:
                in.swiggy.android.reels.usecase.b bVar = new in.swiggy.android.reels.usecase.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (io.reactivex.internal.disposables.a) q0Var.f40168e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) q0Var.f40175l));
                w1 w1Var4 = q0Var.b;
                bVar.f62502g = dagger.internal.b.a(w1Var4.x9);
                bVar.f62503h = dagger.internal.b.a(w1Var4.r9);
                return bVar;
            case 8:
                return new io.reactivex.disposables.a();
            case 9:
                return new ObservableBoolean(false);
            case 10:
                ReelsFragment reelsFragment2 = (ReelsFragment) q0Var.f40175l;
                reelsFragment2.getClass();
                return Boolean.valueOf(!reelsFragment2.C1());
            case 11:
                ReelsFragment reelsFragment3 = (ReelsFragment) q0Var.f40175l;
                reelsFragment3.getClass();
                in.swiggy.android.reels.fragment.e eVar2 = (in.swiggy.android.reels.fragment.e) reelsFragment3.u1();
                com.facebook.appevents.internal.e.i(eVar2);
                return eVar2;
            case 12:
                ReelsFragment reelsFragment4 = (ReelsFragment) q0Var.f40175l;
                reelsFragment4.getClass();
                return (in.swiggy.android.listingkit.handlers.a) reelsFragment4.u1();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object q() {
        String string;
        n nVar = (n) this.f39592c;
        v vVar = (v) this.f39594e;
        w1 w1Var = this.b;
        int i2 = this.f39593d;
        switch (i2) {
            case 0:
                in.swiggy.android.reels.fragment.e eVar = new in.swiggy.android.reels.fragment.e(new in.swiggy.android.imshoppinglist.databinding.f((in.swiggy.android.discovery.collection.b) ((f3) vVar.q).get()), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) vVar.o), (in.swiggy.android.mxn.feature.reels.analytics.b) vVar.f40402f.get(), (in.swiggy.android.dodineoutwidgets.viewmodels.h) nVar.f40012f.get(), (in.swiggy.android.mxn.feature.reels.usecase.a) vVar.f40403g.get());
                eVar.r = dagger.internal.b.a((f3) vVar.r);
                eVar.s = (dagger.b) ((dagger.internal.c) vVar.s).f27364a;
                w1 w1Var2 = vVar.b;
                eVar.t = dagger.internal.b.a(w1Var2.c8);
                n nVar2 = (n) vVar.p;
                eVar.u = dagger.internal.b.a(nVar2.f40011e);
                eVar.v = dagger.internal.b.a(nVar2.f40013g);
                eVar.M = dagger.internal.b.a((f3) vVar.v);
                eVar.N = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
                eVar.O = (dagger.b) ((dagger.internal.c) vVar.w).f27364a;
                return eVar;
            case 1:
                vVar.getClass();
                w1 w1Var3 = vVar.b;
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var3.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) vVar.f40399c.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) vVar.f40400d.get(), (in.swiggy.android.tejas.commons.transformers.c) vVar.f40401e.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 2:
                return i9.j((fa) w1Var.r8.get());
            case 3:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 4:
                return g.f((fa) w1Var.r8.get());
            case 5:
                return new in.swiggy.android.mxn.feature.reels.analytics.b((in.swiggy.android.analytics.interfaces.a) vVar.b.N.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) vVar.o));
            case 6:
                ReelsFragment reelsFragment = (ReelsFragment) vVar.o;
                reelsFragment.getClass();
                Bundle arguments = reelsFragment.getArguments();
                if (arguments == null || (string = arguments.getString("source")) == null) {
                    string = "";
                }
                in.swiggy.android.mxn.feature.reels.usecase.a aVar = new in.swiggy.android.mxn.feature.reels.usecase.a();
                aVar.f59134a = string;
                return aVar;
            case 7:
                return new in.swiggy.android.apputils.l((SharedPreferences) w1Var.f40459d.get());
            case 8:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.p((in.swiggy.android.viewmodelfactoryutils.e) vVar.n.get()), ImmutableMap.k(), w1Var.t(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) vVar.o));
            case 9:
                return new in.swiggy.android.reels.factory.a((dagger.b) ((dagger.internal.c) vVar.t).f27364a, (dagger.b) ((dagger.internal.c) vVar.u).f27364a, (in.swiggy.android.listingkit.interfaces.k) nVar.f40011e.get(), (in.swiggy.android.reels.usecase.b) vVar.f40405i.get(), (in.swiggy.android.mxn.feature.reels.analytics.b) vVar.f40402f.get(), (ObservableBoolean) vVar.f40406j.get(), (in.swiggy.android.mxn.feature.reels.usecase.a) vVar.f40403g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) vVar.o), ((Boolean) vVar.f40407k.get()).booleanValue(), (in.swiggy.android.reels.fragment.e) vVar.f40408l.get(), dagger.internal.b.a(nVar.s), dagger.internal.b.a(w1Var.r), (in.swiggy.android.listingkit.handlers.a) vVar.f40409m.get(), (io.reactivex.internal.disposables.a) vVar.f40404h.get());
            case 10:
                in.swiggy.android.reels.usecase.b bVar = new in.swiggy.android.reels.usecase.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) nVar.f40011e.get(), (io.reactivex.internal.disposables.a) vVar.f40404h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), in.swiggy.android.dagger.gifting.a.x((ReelsFragment) vVar.o));
                w1 w1Var4 = vVar.b;
                bVar.f62502g = dagger.internal.b.a(w1Var4.x9);
                bVar.f62503h = dagger.internal.b.a(w1Var4.r9);
                return bVar;
            case 11:
                return new io.reactivex.disposables.a();
            case 12:
                return new ObservableBoolean(false);
            case 13:
                ReelsFragment reelsFragment2 = (ReelsFragment) vVar.o;
                reelsFragment2.getClass();
                return Boolean.valueOf(!reelsFragment2.C1());
            case 14:
                ReelsFragment reelsFragment3 = (ReelsFragment) vVar.o;
                reelsFragment3.getClass();
                in.swiggy.android.reels.fragment.e eVar2 = (in.swiggy.android.reels.fragment.e) reelsFragment3.u1();
                com.facebook.appevents.internal.e.i(eVar2);
                return eVar2;
            case 15:
                ReelsFragment reelsFragment4 = (ReelsFragment) vVar.o;
                reelsFragment4.getClass();
                return (in.swiggy.android.listingkit.handlers.a) reelsFragment4.u1();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object r() {
        y0 y0Var = (y0) this.f39592c;
        d5 d5Var = (d5) this.f39594e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39593d;
        switch (i4) {
            case 0:
                in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(y0Var.f40588f), w1Var.u(), (IFeatureFlags) w1Var.f40463h.get());
                d5.d(d5Var, hVar);
                return hVar;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(d5Var.y(), ImmutableMap.k(), w1Var.t(), (String) d5Var.f39471f.get());
            case 2:
                return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) d5Var.K.get(), (dagger.b) d5Var.L.get(), (dagger.b) d5Var.N.get(), (dagger.b) d5Var.P.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return new in.swiggy.android.listingkit.widgets.c((String) d5Var.f39471f.get(), d5Var.n(), w1Var.t());
            case 4:
                SplitPageOverlayFragment splitPageOverlayFragment = d5Var.f39467a;
                splitPageOverlayFragment.getClass();
                return splitPageOverlayFragment.j();
            case 5:
                io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) d5Var.f39472g.get();
                aVar.getClass();
                return aVar;
            case 6:
                return new io.reactivex.disposables.a();
            case 7:
                return new io.reactivex.processors.c();
            case 8:
                SplitPageOverlayFragment splitPageOverlayFragment2 = d5Var.f39467a;
                splitPageOverlayFragment2.getClass();
                return (in.swiggy.android.listingkit.handlers.a) splitPageOverlayFragment2.u1();
            case 9:
            case 32:
            case 33:
            case 46:
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
            case 54:
                return null;
            case 10:
                return new in.swiggy.android.menu.impl.a();
            case 11:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(d5Var.f39478m), dagger.internal.b.a(d5Var.n));
            case 12:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) d5Var.m());
            case 13:
                return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) d5Var.z());
            case 14:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 15:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar = d5Var.w;
                w1 w1Var2 = d5Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) d5Var.x.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(i2), (IFeatureFlags) w1Var.f40463h.get());
            case 16:
                return da.b((fa) w1Var.r8.get());
            case 17:
                return i9.h((fa) w1Var.r8.get());
            case 18:
                in.swiggy.android.mxn.instamart.crossitems.b bVar = new in.swiggy.android.mxn.instamart.crossitems.b();
                d5.c(d5Var, bVar);
                return bVar;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), d5Var.i());
            case 20:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) d5Var.f39473h.get());
            case 21:
                SplitPageOverlayFragment splitPageOverlayFragment3 = d5Var.f39467a;
                splitPageOverlayFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) splitPageOverlayFragment3.u1();
            case 22:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 23:
                return in.swiggy.android.feature.suggester.fragment.a.e((in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 24:
                return in.swiggy.android.feature.suggester.fragment.a.n((in.swiggy.android.feature.web.a) w1Var.e1.get(), d5Var.f39467a, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 25:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 26:
                return new in.swiggy.android.listingkit.utils.f(d5Var.h());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return in.swiggy.android.feature.suggester.fragment.a.v(d5Var.f39467a);
            case 28:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) d5Var.f39478m.get());
            case 29:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) d5Var.f39474i.get();
                bVar2.getClass();
                return bVar2;
            case 30:
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) d5Var.R.get(), (dagger.b) d5Var.S.get(), (dagger.b) d5Var.T.get(), (dagger.b) d5Var.U.get(), (dagger.b) d5Var.V.get(), (String) d5Var.f39471f.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.mndutils.interfaces.p) y0Var.f40588f.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) d5Var.f39473h.get(), (String) d5Var.W.get(), (String) d5Var.X.get(), (dagger.b) d5Var.J2.get(), (dagger.b) d5Var.K2.get(), (dagger.b) d5Var.M2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) y0Var.u.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) d5Var.H2.get(), (dagger.b) d5Var.I2.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) d5Var.N2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) d5Var.O2.f27364a)), d5Var.q(), d5Var.u(), d5Var.s(), d5Var.o(), d5Var.w(), d5Var.r(), d5Var.p(), d5Var.t(), d5Var.v(), dagger.internal.b.a(d5Var.c3), (dagger.b) d5Var.d3.get(), (dagger.b) d5Var.e3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), d5Var.x(), d5Var.j(), d5Var.k(), new in.swiggy.android.listingkit.utils.f(d5Var.h()));
                d5.b(d5Var, cVarC);
                return cVarC;
            case 31:
                return new in.swiggy.android.mxn.analytics.c((String) d5Var.f39471f.get());
            case 34:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 36:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 37:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 38:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 39:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 40:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 42:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 43:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 44:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 45:
                return new in.swiggy.android.dish.impl.a();
            case 47:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) d5Var.f39471f.get(), dagger.internal.b.a(d5Var.b.N), (String) d5Var.f39471f.get());
            case 49:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) d5Var.l());
            case 50:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 51:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 52:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 53:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 55:
                d5Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 56:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) d5Var.x1.get(), (io.reactivex.internal.disposables.a) d5Var.f39473h.get());
                dVarA.f74521e = d5Var.e();
                dVarA.f74522f = (in.swiggy.android.dish.impl.a) d5Var.h2.get();
                w1 w1Var3 = d5Var.b;
                dVarA.f74523g = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                dVarA.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                dVarA.f74525i = (IFeatureFlags) w1Var3.f40463h.get();
                dVarA.f74526j = (SharedPreferences) w1Var3.f40459d.get();
                dVarA.f74527k = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                dVarA.f74520d = (in.swiggy.android.dishkit.interfaces.a) d5Var.i2.get();
                dVarA.f74528l = (in.swiggy.android.listingkit.handlers.c) d5Var.A.get();
                return dVarA;
            case 57:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                d5Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var.A2.get();
                aVar2.getClass();
                bVar3.b = aVar2;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var.A2.get();
                aVar3.getClass();
                bVar4.b = aVar3;
                return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
            case 58:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar2 = d5Var.w2;
                w1 w1Var4 = d5Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar, jVar, iVar, aVar4, (in.swiggy.android.cartkit.interfaces.a) eVar2.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var4.f40463h.get()), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) d5Var.f39475j.get(), (in.swiggy.android.dishkit.interfaces.a) d5Var.i2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) d5Var.f39473h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) d5Var.b.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) d5Var.b.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) d5Var.A.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) d5Var.b.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 59:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var.A2.get();
                aVar6.getClass();
                aVar5.b = aVar6;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var.A2.get();
                aVar8.getClass();
                aVar7.b = aVar8;
                return ImmutableMap.l(rxWidgetType3, aVar5, rxWidgetType4, aVar7);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                d5Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                d5 d5Var2 = d5Var.f39469d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var2.A2.get();
                aVar9.getClass();
                cVar2.b = aVar9;
                n0VarA2.b(obj, cVar2);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var2.A2.get();
                aVar10.getClass();
                cVar3.b = aVar10;
                n0VarA2.b(obj2, cVar3);
                k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var2.A2.get();
                aVar11.getClass();
                cVar4.b = aVar11;
                n0VarA2.b(obj3, cVar4);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var2.A2.get();
                aVar12.getClass();
                cVar5.b = aVar12;
                n0VarA2.b(obj4, cVar5);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var2.A2.get();
                aVar13.getClass();
                cVar6.b = aVar13;
                n0VarA2.b(obj5, cVar6);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) d5Var2.A2.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 61:
                d5Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 62:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 64:
                return l0.a();
            case 65:
                w1 w1Var5 = d5Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()));
            case 66:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 67:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) d5Var.h3.f27364a, (dagger.b) d5Var.i3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) d5Var.j3.f27364a)), (dagger.b) d5Var.k3.f27364a, (dagger.b) d5Var.l3.f27364a, (String) d5Var.f39471f.get());
            case 68:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) d5Var.o3.get(), (in.swiggy.android.listingkit.interfaces.e) d5Var.p3.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) d5Var.f39471f.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) d5Var.q3.f27364a, (dagger.b) d5Var.T1.f27364a, (dagger.b) d5Var.C1.f27364a, (dagger.b) d5Var.r3.f27364a, (dagger.b) d5Var.s3.f27364a, (dagger.b) d5Var.u3.f27364a, (dagger.b) d5Var.v3.f27364a, (dagger.b) d5Var.w3.f27364a, (dagger.b) d5Var.H3.f27364a, (dagger.b) d5Var.I3.f27364a, (dagger.b) d5Var.J3.f27364a, (dagger.b) d5Var.K3.f27364a, (dagger.b) d5Var.L3.f27364a, (dagger.b) d5Var.M3.f27364a, (dagger.b) d5Var.N3.f27364a, (dagger.b) d5Var.O3.f27364a, (dagger.b) d5Var.P3.f27364a, (dagger.b) d5Var.Q3.f27364a, (dagger.b) d5Var.R3.f27364a, (dagger.b) d5Var.S3.f27364a, (dagger.b) d5Var.T3.f27364a, (dagger.b) d5Var.U3.f27364a, (dagger.b) d5Var.V3.f27364a, (dagger.b) d5Var.W3.f27364a, (dagger.b) d5Var.p0.f27364a, (dagger.b) d5Var.X3.f27364a, (dagger.b) d5Var.Y3.f27364a, (dagger.b) d5Var.Z3.f27364a, (dagger.b) d5Var.a4.f27364a, (dagger.b) d5Var.b4.f27364a, (dagger.b) d5Var.c4.f27364a, (dagger.b) d5Var.e4.f27364a, (dagger.b) d5Var.Y.f27364a, (dagger.b) d5Var.f4.f27364a, (dagger.b) d5Var.g4.f27364a, (dagger.b) d5Var.k4.f27364a, (dagger.b) d5Var.k2.f27364a, (dagger.b) d5Var.l4.f27364a, (dagger.b) d5Var.m4.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) d5Var.n4.f27364a, (dagger.b) d5Var.o4.f27364a, (dagger.b) d5Var.p4.f27364a, (dagger.b) d5Var.q4.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) d5Var.M.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) d5Var.f39475j.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) d5Var.A.get();
                return fVar;
            case 69:
                return da.k((String) d5Var.f39471f.get(), (String) d5Var.n3.get(), (String) d5Var.W.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return "";
            case 71:
                return i9.C((String) d5Var.f39471f.get());
            case 72:
                return in.swiggy.android.food.pageviewmodels.a0.x((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 73:
                String str = (String) d5Var.f39471f.get();
                return n0.u(str, str);
            case 74:
                return in.swiggy.android.notificationkit.processors.b.D(d5Var.f39467a);
            case 75:
                return new in.swiggy.android.dovoucher.utils.b();
            case 76:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) d5Var.b.G3.get())));
            case 77:
                in.swiggy.android.mndutils.h hVar2 = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var6 = d5Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar2, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var6.o.get(), (SharedPreferences) w1Var6.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) d5Var.f39471f.get(), (Handler) d5Var.i4.get());
            case 78:
                return new Handler(Looper.getMainLooper());
            case 79:
                f3 f3Var = d5Var.w4;
                w1 w1Var7 = d5Var.b;
                return new in.swiggy.android.discovery.d((in.swiggy.android.discovery.collection.b) f3Var.get(), new in.swiggy.android.discovery.gifting.a(new in.swiggy.android.tejas.feature.aggregratedEntity.b(w1Var7.z(), (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) d5Var.t4.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) d5Var.u4.get(), (in.swiggy.android.tejas.commons.transformers.c) d5Var.v4.get()), new com.google.android.gms.dynamic.d((in.swiggy.koordinates.compass.core.b) w1Var7.v.get(), (in.swiggy.android.tejas.feature.discovery.food.b) d5Var.y4.get()), (in.swiggy.android.dosceneshome.repository.a) d5Var.z4.get(), (in.swiggy.android.instamart.repository.e) d5Var.y.get(), (in.swiggy.android.instamart.store.d) d5Var.B4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(d5Var.b.g0(), (in.swiggy.android.tejas.commons.transformers.c) d5Var.t4.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) d5Var.u4.get(), (in.swiggy.android.tejas.commons.transformers.c) d5Var.v4.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 81:
                return i9.j((fa) w1Var.r8.get());
            case 82:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 83:
                return g.f((fa) w1Var.r8.get());
            case 84:
                in.swiggy.android.tejas.feature.discovery.food.b bVar5 = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) d5Var.u4.get(), (Map) d5Var.x4.get());
                bVar5.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) d5Var.b.J9.get();
                return bVar5;
            case 85:
                return da.d((fa) w1Var.r8.get());
            case 86:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) d5Var.t4.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) d5Var.u4.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i3), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 87:
                return new in.swiggy.android.instamart.store.d(w1Var.G(), (in.swiggy.android.instamart.store.f) d5Var.A4.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 88:
                return new in.swiggy.android.instamart.store.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get());
            case 89:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) d5Var.y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 90:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) d5Var.E4.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(d5Var.f39468c.r);
                w1 w1Var8 = d5Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var8.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var8.v9);
                return h1Var;
            case 91:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 92:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) d5Var.y.get(), (in.swiggy.android.instamart.repository.b) d5Var.v.get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) d5Var.L2.get(), (in.swiggy.android.dosceneshome.repository.a) d5Var.z4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 93:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) d5Var.P4.get(), (in.swiggy.android.mndutils.interfaces.r) d5Var.L4.get());
            case 94:
                Fragment fragment = (Fragment) d5Var.K4.get();
                dagger.a aVarA = dagger.internal.b.a(d5Var.L4);
                w1 w1Var9 = d5Var.b;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, dagger.internal.b.a(w1Var9.K8), dagger.internal.b.a(w1Var9.H3), dagger.internal.b.a(d5Var.M4), dagger.internal.b.a(w1Var9.J6), dagger.internal.b.a(w1Var9.N), dagger.internal.b.a(w1Var9.E3), dagger.internal.b.a(w1Var9.Y), dagger.internal.b.a(d5Var.w2), (in.swiggy.android.apputils.c0) w1Var9.s3.get(), dagger.internal.b.a(w1Var9.Ga));
                oVar.f42419l = dagger.internal.b.a(d5Var.N4);
                oVar.f42420m = dagger.internal.b.a(w1Var9.j3);
                oVar.n = dagger.internal.b.a(w1Var9.T1);
                oVar.o = dagger.internal.b.a(w1Var9.N);
                oVar.p = dagger.internal.b.a(w1Var9.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var9.r);
                y0 y0Var2 = d5Var.f39468c;
                w1 w1Var10 = y0Var2.b;
                in.swiggy.android.commonapp.navigator.c cVar7 = new in.swiggy.android.commonapp.navigator.c(dagger.internal.b.a(w1Var10.f40463h), dagger.internal.b.a(w1Var10.d2), dagger.internal.b.a(w1Var10.H3));
                cVar7.f31351c = (dagger.b) y0Var2.x.f27364a;
                cVar7.f31352d = dagger.internal.b.a(w1Var10.i3);
                cVar7.f31353e = (in.swiggy.android.imOverlay.multivariant.a) w1Var10.r5.get();
                cVar7.f31354f = (dagger.b) y0Var2.y.f27364a;
                cVar7.f31355g = (dagger.b) y0Var2.z.f27364a;
                oVar.s = Optional.of(cVar7);
                Optional.of(w1Var9.I0());
                oVar.t = dagger.internal.b.a(w1Var9.f40459d);
                oVar.u = (dagger.b) y0Var2.A.f27364a;
                oVar.v = (MutableLiveData) y0Var2.u.get();
                oVar.w = dagger.internal.b.a(w1Var9.f40463h);
                dagger.internal.b.a(w1Var9.f40465j);
                oVar.x = dagger.internal.b.a(w1Var9.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var9.Z.get();
                dagger.internal.b.a(w1Var9.v);
                oVar.z = dagger.internal.b.a(w1Var9.db);
                oVar.C = dagger.internal.b.a(d5Var.O4);
                oVar.D = dagger.internal.b.a(w1Var9.O7);
                return oVar;
            case 95:
                SplitPageOverlayFragment splitPageOverlayFragment4 = d5Var.f39467a;
                splitPageOverlayFragment4.getClass();
                return splitPageOverlayFragment4;
            case 96:
                return new in.swiggy.android.imOverlay.b((Fragment) d5Var.K4.get());
            case 97:
                in.swiggy.android.feature.header.location.b bVar6 = new in.swiggy.android.feature.header.location.b((Fragment) d5Var.K4.get());
                w1 w1Var11 = d5Var.b;
                bVar6.b = (in.swiggy.android.navigation.a) d5Var.f39468c.w.get();
                bVar6.f48932c = dagger.internal.b.a(w1Var11.f40463h);
                return bVar6;
            case 98:
                return in.swiggy.android.food.pageviewmodels.a0.l(d5Var.f39467a, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (LocationManager) w1Var.g1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 99:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) d5Var.K4.get());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object s() {
        y0 y0Var = (y0) this.f39592c;
        e5 e5Var = (e5) this.f39594e;
        w1 w1Var = this.b;
        int i2 = this.f39593d;
        switch (i2) {
            case 0:
                dagger.internal.e eVar = e5Var.f39552e;
                w1 w1Var2 = e5Var.b;
                in.swiggy.android.restaurantlistingpage.i iVar = new in.swiggy.android.restaurantlistingpage.i((in.swiggy.android.restaurantlistingpage.f) eVar.get());
                iVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                w1Var2.B();
                iVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get();
                iVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var2.I5.get();
                iVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                iVar.f30503k = (SharedPreferences) w1Var2.f40459d.get();
                iVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                iVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                iVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                iVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                iVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                iVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                iVar.r = (in.swiggy.android.analytics.impl.a) w1Var2.Q.get();
                iVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
                iVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var2.u5.get();
                iVar.I = (in.swiggy.android.restaurantlistingpage.g) e5Var.f39550c.f40590h.get();
                iVar.J = dagger.internal.b.a(e5Var.N);
                iVar.K = (dagger.b) e5Var.O.f27364a;
                iVar.L = (dagger.b) e5Var.P.f27364a;
                iVar.M = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
                iVar.N = dagger.internal.b.a(e5Var.S);
                return iVar;
            case 1:
                in.swiggy.android.restaurantlistingpage.f fVar = new in.swiggy.android.restaurantlistingpage.f(e5Var.f39549a);
                w1 w1Var3 = e5Var.b;
                fVar.b = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                fVar.f12630c = (IFeatureFlags) w1Var3.f40463h.get();
                fVar.f12631d = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                fVar.f62859f = (IFeatureFlags) w1Var3.f40463h.get();
                fVar.f62860g = (in.swiggy.android.commonapp.providers.b) e5Var.f39551d.get();
                fVar.f62861h = Optional.of(w1Var3.q0());
                return fVar;
            case 2:
                return new in.swiggy.android.commonapp.providers.b((in.swiggy.android.systemcheck.b) w1Var.C1.get());
            case 3:
                in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) e5Var.I.get();
                in.swiggy.android.listingkit.interfaces.e eVar3 = (in.swiggy.android.listingkit.interfaces.e) e5Var.J.get();
                in.swiggy.android.listingkit.interfaces.e eVar4 = (in.swiggy.android.listingkit.interfaces.e) e5Var.K.get();
                in.swiggy.android.listingkit.handlers.c cVar = (in.swiggy.android.listingkit.handlers.c) e5Var.C.get();
                String str = (String) e5Var.H.get();
                io.reactivex.internal.disposables.a aVar = (io.reactivex.internal.disposables.a) e5Var.q.get();
                y0 y0Var2 = e5Var.f39550c;
                boolean zBooleanValue = ((Boolean) y0Var2.f40595m.get()).booleanValue();
                w1 w1Var4 = e5Var.b;
                in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b(eVar3, eVar4, cVar, str, aVar, zBooleanValue, (IFeatureFlags) w1Var4.f40463h.get());
                bVar.f72945g = dagger.internal.b.a(e5Var.L);
                bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.dynamicwidget.common.d) e5Var.M.get(), (in.swiggy.android.dynamicwidget.common.b) e5Var.x.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) e5Var.y.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) e5Var.z.get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) e5Var.A.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var2.f40589g.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var4.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var4.p9.get(), (IFeatureFlags) w1Var4.f40463h.get());
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.q(eVar2, bVar), ImmutableMap.k(), w1Var.t(), (String) e5Var.H.get());
            case 4:
                in.swiggy.android.viewmodelfactories.c cVar2 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) e5Var.f39553f.get(), (in.swiggy.android.listingkit.interfaces.e) e5Var.f39554g.get(), (dagger.b) e5Var.f39555h.f27364a, (dagger.b) e5Var.f39556i.f27364a, (dagger.b) e5Var.f39557j.f27364a, (dagger.b) e5Var.f39559l.f27364a, (dagger.b) e5Var.p.f27364a, (io.reactivex.internal.disposables.a) e5Var.q.get(), (dagger.b) e5Var.s.f27364a, (dagger.b) e5Var.t.f27364a, (dagger.b) e5Var.D.f27364a, (dagger.b) e5Var.G.f27364a, (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(e5Var.b.l3);
                return cVar2;
            case 5:
                return new in.swiggy.android.commonapp.search.compose.result.l0(false);
            case 6:
                return new in.swiggy.android.feature.landing.analytics.a("explore-dish-widget", "", "more_dishes", 1);
            case 7:
            case 20:
            case 23:
                return null;
            case 8:
                RestaurantListingFragment restaurantListingFragment = e5Var.f39549a;
                restaurantListingFragment.getClass();
                return (in.swiggy.android.foodcartcommons.services.b) restaurantListingFragment.C1();
            case 9:
                RestaurantListingFragment restaurantListingFragment2 = e5Var.f39549a;
                restaurantListingFragment2.getClass();
                return restaurantListingFragment2;
            case 10:
                return new io.reactivex.disposables.a();
            case 11:
                return new in.swiggy.android.dish.impl.a();
            case 12:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 13:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 14:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(e5Var.w), dagger.internal.b.a(e5Var.x), dagger.internal.b.a(e5Var.y), dagger.internal.b.a(e5Var.z), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(e5Var.A), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 15:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 16:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 17:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 18:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 21:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 22:
                return 0L;
            case 24:
                return "explore";
            case 25:
                return new in.swiggy.android.feature.landing.analytics.c("explore-dish-widget", 7);
            case 26:
                return new in.swiggy.android.feature.landing.analytics.a("explore-dish-widget", "", "more_dishes", 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar2 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar5 = e5Var.n;
                w1 w1Var5 = e5Var.b;
                boolean z = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar3, jVar, iVar2, aVar2, (in.swiggy.android.cartkit.interfaces.a) eVar5.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var5.f40463h.get()), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) e5Var.f39558k.get(), (in.swiggy.android.dishkit.interfaces.a) e5Var.o.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) e5Var.q.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var5.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var5.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) e5Var.C.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 28:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 29:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(e5Var.Q), dagger.internal.b.a(e5Var.R));
            case 30:
                e5Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA.b(x6.class, i9.g());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 31:
                e5Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 32:
                w1 w1Var6 = e5Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var6.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) e5Var.V.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) e5Var.W.get(), (in.swiggy.android.tejas.commons.transformers.c) e5Var.X.get());
            case 33:
                return i9.j((fa) w1Var.r8.get());
            case 34:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return g.f((fa) w1Var.r8.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object t() {
        y0 y0Var = (y0) this.f39592c;
        u5 u5Var = (u5) this.f39594e;
        int i2 = 1;
        boolean z = false;
        w1 w1Var = this.b;
        int i3 = this.f39593d;
        switch (i3) {
            case 0:
                u5Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                w1 w1Var2 = u5Var.b;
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
                y0 y0Var2 = u5Var.f40380c;
                n0VarA.b(VoiceSearchHalfCardFragment.class, (q4) y0Var2.E);
                n0VarA.b(MenuOutletSelectorFragment.class, (q4) y0Var2.F);
                n0VarA.b(RestaurantListingFragment.class, (q4) y0Var2.G);
                n0VarA.b(SearchFragment.class, (q4) y0Var2.H);
                n0VarA.b(TooltipHighlightFragment.class, (q4) y0Var2.I);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, (q4) y0Var2.J);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, (q4) y0Var2.K);
                n0VarA.b(V2CustomizationHalfFragment.class, (q4) y0Var2.L);
                n0VarA.b(SingleStepCustomizationFragment.class, (q4) y0Var2.M);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, (q4) y0Var2.N);
                n0VarA.b(SplitPageOverlayFragment.class, (q4) y0Var2.O);
                n0VarA.b(LynxFragment.class, (q4) y0Var2.P);
                n0VarA.b(ComboCustomisationBottomSheet.class, (q4) y0Var2.Q);
                n0VarA.b(InstamartVariantSelectionFragment.class, (q4) y0Var2.R);
                n0VarA.b(GiftingIMVariantSelectionFragment.class, (q4) y0Var2.S);
                n0VarA.b(IMFeedbackFragment.class, (q4) y0Var2.T);
                n0VarA.b(CouponLessOfferSuccessFragment.class, (q4) y0Var2.U);
                n0VarA.b(VegPopupSelectionFragment.class, (q4) y0Var2.V);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, (q4) y0Var2.W);
                n0VarA.b(OutOfStockFragment.class, (q4) y0Var2.X);
                n0VarA.b(in.swiggy.android.searchlanding.y.class, u5Var.f40381d);
                n0VarA.b(in.swiggy.android.searchresults.o0.class, u5Var.f40382e);
                n0VarA.b(in.swiggy.android.searchresults.dishfirst.a.class, u5Var.f40383f);
                n0VarA.b(in.swiggy.android.searchsuggestion.g0.class, u5Var.f40384g);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new v5(w1Var, y0Var, u5Var, null == true ? 1 : 0);
            case 2:
                return new v5(w1Var, y0Var, u5Var, i2);
            case 3:
                return new g0(1);
            case 4:
                return new v5(w1Var, y0Var, u5Var, 2);
            case 5:
                in.swiggy.android.feature.search.v vVar = new in.swiggy.android.feature.search.v((in.swiggy.android.searchpagecommons.interfaces.a) u5Var.f40386i.get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.Z), dagger.internal.b.a(u5Var.f40389l), dagger.internal.b.a(w1Var.t), dagger.internal.b.a(w1Var.r), dagger.internal.b.a(w1Var.N), dagger.internal.b.a(w1Var.Ib), dagger.internal.b.a(w1Var.U7), dagger.internal.b.a(u5Var.f40390m), dagger.internal.b.a(y0Var.q), dagger.internal.b.a(y0Var.t), dagger.internal.b.a(u5Var.n), (in.swiggy.android.commonsui.lifecycle.a) u5Var.o.get());
                w1 w1Var3 = u5Var.b;
                vVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                w1Var3.B();
                vVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get();
                vVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var3.I5.get();
                vVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                vVar.f30503k = (SharedPreferences) w1Var3.f40459d.get();
                vVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                vVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                vVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                vVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                vVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                vVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                vVar.r = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                vVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                vVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get();
                vVar.W = (io.reactivex.processors.b) u5Var.p.get();
                vVar.X = (IInstamartCartOperationsService) w1Var3.U8.get();
                vVar.Y = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var3.C9.get();
                y0 y0Var3 = u5Var.f40380c;
                vVar.Z = (ICartServiceProvider) y0Var3.f40593k.get();
                vVar.A0 = w1Var3.u();
                vVar.C0 = (io.reactivex.processors.c) w1Var3.W8.get();
                vVar.c1 = dagger.internal.b.a(w1Var3.G5);
                vVar.e1 = (io.reactivex.processors.c) w1Var3.X8.get();
                vVar.g1 = (io.reactivex.processors.c) u5Var.q.get();
                vVar.p1 = dagger.internal.b.a(w1Var3.I);
                vVar.x1 = (dagger.b) u5Var.C0.f27364a;
                vVar.y1 = dagger.internal.b.a(w1Var3.r9);
                vVar.A1 = dagger.internal.b.a(u5Var.c1);
                vVar.C1 = dagger.internal.b.a(y0Var3.f40589g);
                vVar.T1 = dagger.internal.b.a(w1Var3.Q2);
                vVar.U1 = dagger.internal.b.a(u5Var.e1);
                vVar.V1 = dagger.internal.b.a(w1Var3.Jb);
                vVar.W1 = dagger.internal.b.a(u5Var.p1);
                vVar.X1 = dagger.internal.b.a(u5Var.x1);
                vVar.Y1 = dagger.internal.b.a(y0Var3.v);
                vVar.Z1 = dagger.internal.b.a(w1Var3.f40459d);
                vVar.a2 = dagger.internal.b.a(u5Var.y1);
                vVar.b2 = (in.swiggy.android.feature.search.screenname.a) w1Var3.Jb.get();
                vVar.c2 = dagger.internal.b.a(w1Var3.H7);
                vVar.d2 = dagger.internal.b.a(w1Var3.E3);
                vVar.e2 = dagger.internal.b.a(u5Var.A1);
                vVar.f2 = dagger.internal.b.a(w1Var3.f40463h);
                vVar.g2 = dagger.internal.b.a(w1Var3.l3);
                vVar.h2 = dagger.internal.b.a(w1Var3.ta);
                vVar.i2 = dagger.internal.b.a(w1Var3.i9);
                vVar.j2 = dagger.internal.b.a(u5Var.U1);
                vVar.k2 = dagger.internal.b.a(w1Var3.f40467l);
                vVar.l2 = dagger.internal.b.a(w1Var3.s);
                vVar.m2 = dagger.internal.b.a(w1Var3.o);
                vVar.n2 = dagger.internal.b.a(y0Var3.f40588f);
                vVar.o2 = dagger.internal.b.a(y0Var3.v);
                vVar.p2 = dagger.internal.b.a(w1Var3.ib);
                vVar.q2 = dagger.internal.b.a(w1Var3.gb);
                vVar.r2 = dagger.internal.b.a(w1Var3.hb);
                vVar.s2 = dagger.internal.b.a(w1Var3.kb);
                vVar.t2 = dagger.internal.b.a(u5Var.d2);
                return vVar;
            case 6:
                SearchFragment searchFragment = u5Var.f40379a;
                searchFragment.getClass();
                return new in.swiggy.android.fragmentservices.impl.l(searchFragment);
            case 7:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) u5Var.f40387j.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(u5Var.f40388k);
                w1 w1Var4 = u5Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var4.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var4.v9);
                return h1Var;
            case 8:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 9:
                return new in.swiggy.android.tejas.feature.search.d();
            case 10:
                return new in.swiggy.android.searchsuggestion.usecases.a();
            case 11:
                SearchFragment searchFragment2 = u5Var.f40379a;
                searchFragment2.getClass();
                in.swiggy.android.commonsui.lifecycle.a aVar = (in.swiggy.android.commonsui.lifecycle.a) searchFragment2.u2.getF87262a();
                com.facebook.appevents.internal.e.i(aVar);
                return aVar;
            case 12:
                return new io.reactivex.processors.c();
            case 13:
                return new io.reactivex.processors.c();
            case 14:
                SearchFragment searchFragment3 = u5Var.f40379a;
                searchFragment3.getClass();
                in.swiggy.android.mvvm.aarch.a aVarU1 = searchFragment3.u1();
                if (aVarU1 instanceof in.swiggy.android.feature.search.v) {
                    return (in.swiggy.android.feature.search.v) aVarU1;
                }
            case 15:
            case 58:
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
            case 61:
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return null;
            case 16:
                SearchFragment searchFragment4 = u5Var.f40379a;
                searchFragment4.getClass();
                return searchFragment4.t();
            case 17:
                return new in.swiggy.android.searchpagecommons.equitablesearch.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.searchcommons.f) w1Var.Jb.get());
            case 18:
                SearchFragment searchFragment5 = u5Var.f40379a;
                searchFragment5.getClass();
                return searchFragment5.C1();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new io.reactivex.processors.c();
            case 20:
                return new in.swiggy.android.smart_filters.localsearch.b(dagger.internal.b.a(w1Var.r));
            case 21:
                return new in.swiggy.android.searchresults.flashanimation.a((SharedPreferences) w1Var.f40459d.get());
            case 22:
                return new in.swiggy.android.searchresults.aisearchloader.g(new in.swiggy.android.searchresults.aisearchloader.f((IFeatureFlags) u5Var.b.f40463h.get()), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.apputils.relevance.a) u5Var.Y.get());
            case 23:
                return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
            case 24:
                w1 w1Var5 = u5Var.b;
                return new in.swiggy.android.smart_filters.j(new in.swiggy.android.smart_filters.repository.a((in.swiggy.android.smart_filters.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var5.Z2.get(), in.swiggy.android.smart_filters.api.a.class), (in.swiggy.koordinates.compass.core.b) w1Var5.v.get(), (in.swiggy.android.tejas.commons.transformers.c) u5Var.c0.get(), (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.smart_filters.g) u5Var.p0.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (Application) w1Var.f40460e.f27364a, (IFeatureFlags) w1Var.f40463h.get());
            case 25:
                fa faVar = (fa) w1Var.r8.get();
                faVar.getClass();
                return ((o6) faVar).H();
            case 26:
                in.swiggy.android.smart_filters.g gVar = new in.swiggy.android.smart_filters.g();
                gVar.f64446a = (in.swiggy.android.analytics.interfaces.a) u5Var.b.N.get();
                return gVar;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.smart_filters.localsearch.c((in.swiggy.android.smart_filters.localsearch.b) u5Var.U.get(), (in.swiggy.android.smart_filters.g) u5Var.p0.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 28:
                return new in.swiggy.android.tejas.im.feature.g((IInstamartApi) w1Var.z3.get());
            case 29:
                return new in.swiggy.android.dish.impl.a();
            case 30:
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar = (in.swiggy.android.discovery.contextualtrigger.triggers.d) y0Var.v.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.f fVar = (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get();
                in.swiggy.android.overlay.handler.b bVar = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.g gVar2 = (in.swiggy.android.discovery.contextualtrigger.triggers.g) u5Var.g1.get();
                in.swiggy.android.commonapp.navigator.d dVar2 = new in.swiggy.android.commonapp.navigator.d(27);
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                dVar.getClass();
                fVar.getClass();
                bVar.getClass();
                cVar.getClass();
                gVar2.getClass();
                cVar2.getClass();
                return new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar, fVar, bVar, cVar, gVar2, dVar2, cVar2, ContextualTriggerScreen.SEARCH, null);
            case 31:
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                bVar2.getClass();
                return new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar2);
            case 32:
                return new in.swiggy.android.searchresults.n((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 33:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 34:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(u5Var.C1), dagger.internal.b.a(u5Var.T1));
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                u5Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(15);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA2.a());
            case 36:
                u5Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 37:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) u5Var.X1.get(), (in.swiggy.android.instamart.repository.b) u5Var.Y1.get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) u5Var.Z1.get(), (in.swiggy.android.dosceneshome.repository.a) u5Var.c2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 38:
                return new in.swiggy.android.instamart.repository.e(w1Var.G(), u5Var.b(), (in.swiggy.android.tejas.api.c) u5Var.W1.get(), u5Var.a(), new in.swiggy.android.dodigitalmenu.transformers.c(null == true ? 1 : 0, 3), (IFeatureFlags) w1Var.f40463h.get());
            case 39:
                return da.b((fa) w1Var.r8.get());
            case 40:
                return i9.h((fa) w1Var.r8.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 42:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 43:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) u5Var.a2.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) u5Var.b2.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 44:
                return i9.j((fa) w1Var.r8.get());
            case 45:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 46:
                in.swiggy.android.commonapp.navigator.j jVar = new in.swiggy.android.commonapp.navigator.j();
                w1 w1Var6 = u5Var.b;
                jVar.f31363a = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                jVar.b = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                jVar.f31364c = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                jVar.f31365d = (SharedPreferences) w1Var6.f40459d.get();
                jVar.f31366e = (dagger.b) u5Var.h2.f27364a;
                jVar.f31367f = (in.swiggy.android.menupage.d) w1Var6.i3.get();
                return Optional.of(jVar);
            case 47:
                w1 w1Var7 = u5Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var7.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) u5Var.a2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) u5Var.b2.get(), (in.swiggy.android.tejas.commons.transformers.c) u5Var.j2.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return g.f((fa) w1Var.r8.get());
            case 49:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) u5Var.t2.get(), (in.swiggy.android.mndutils.interfaces.r) u5Var.m2.get());
            case 50:
                Fragment fragment = (Fragment) u5Var.l2.get();
                dagger.a aVarA = dagger.internal.b.a(u5Var.m2);
                w1 w1Var8 = u5Var.b;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, dagger.internal.b.a(w1Var8.K8), dagger.internal.b.a(w1Var8.H3), dagger.internal.b.a(u5Var.n2), dagger.internal.b.a(w1Var8.J6), dagger.internal.b.a(w1Var8.N), dagger.internal.b.a(w1Var8.E3), dagger.internal.b.a(w1Var8.Y), dagger.internal.b.a(u5Var.H), (in.swiggy.android.apputils.c0) w1Var8.s3.get(), dagger.internal.b.a(w1Var8.Ga));
                oVar.f42419l = dagger.internal.b.a(u5Var.o2);
                oVar.f42420m = dagger.internal.b.a(w1Var8.j3);
                oVar.n = dagger.internal.b.a(w1Var8.T1);
                oVar.o = dagger.internal.b.a(w1Var8.N);
                oVar.p = dagger.internal.b.a(w1Var8.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var8.r);
                in.swiggy.android.commonapp.navigator.c cVar3 = new in.swiggy.android.commonapp.navigator.c(dagger.internal.b.a(w1Var8.f40463h), dagger.internal.b.a(w1Var8.d2), dagger.internal.b.a(w1Var8.H3));
                cVar3.f31351c = (dagger.b) u5Var.h2.f27364a;
                cVar3.f31352d = dagger.internal.b.a(w1Var8.i3);
                cVar3.f31353e = (in.swiggy.android.imOverlay.multivariant.a) w1Var8.r5.get();
                cVar3.f31354f = (dagger.b) u5Var.p2.f27364a;
                cVar3.f31355g = (dagger.b) u5Var.q2.f27364a;
                oVar.s = Optional.of(cVar3);
                Optional.of(w1Var8.I0());
                oVar.t = dagger.internal.b.a(w1Var8.f40459d);
                oVar.u = (dagger.b) u5Var.r2.f27364a;
                oVar.v = (MutableLiveData) u5Var.f40380c.u.get();
                oVar.w = dagger.internal.b.a(w1Var8.f40463h);
                dagger.internal.b.a(w1Var8.f40465j);
                oVar.x = dagger.internal.b.a(w1Var8.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get();
                dagger.internal.b.a(w1Var8.v);
                oVar.z = dagger.internal.b.a(w1Var8.db);
                oVar.C = dagger.internal.b.a(u5Var.s2);
                oVar.D = dagger.internal.b.a(w1Var8.O7);
                return oVar;
            case 51:
                SearchFragment searchFragment6 = u5Var.f40379a;
                searchFragment6.getClass();
                return searchFragment6;
            case 52:
                return new in.swiggy.android.discovery.services.c0((Fragment) u5Var.l2.get());
            case 53:
                in.swiggy.android.feature.header.location.b bVar3 = new in.swiggy.android.feature.header.location.b((Fragment) u5Var.l2.get());
                w1 w1Var9 = u5Var.b;
                bVar3.b = (in.swiggy.android.navigation.a) u5Var.f40380c.w.get();
                bVar3.f48932c = dagger.internal.b.a(w1Var9.f40463h);
                return bVar3;
            case 54:
                SearchFragment searchFragment7 = u5Var.f40379a;
                in.swiggy.koordinates.compass.core.b bVar4 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                searchFragment7.getClass();
                bVar4.getClass();
                locationManager.getClass();
                aVar2.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(searchFragment7, bVar4, locationManager, aVar2);
            case 55:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) u5Var.l2.get());
            case 56:
                in.swiggy.android.commoninterfaces.l lVar = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                SearchFragment searchFragment8 = u5Var.f40379a;
                in.swiggy.android.deeplink.c cVar4 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                lVar.getClass();
                searchFragment8.getClass();
                cVar4.getClass();
                sharedPreferences.getClass();
                aVar3.getClass();
                return new in.swiggy.android.discovery.services.a(lVar, searchFragment8, cVar4, sharedPreferences, "", aVar3);
            case 57:
                io.reactivex.processors.b bVar5 = (io.reactivex.processors.b) u5Var.p.get();
                bVar5.getClass();
                return bVar5;
            case 59:
                SearchFragment searchFragment9 = u5Var.f40379a;
                searchFragment9.getClass();
                return searchFragment9;
            case 62:
                return 0L;
            case 64:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar.getClass();
                return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.pale_grey_two, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_27dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.g.dimen_17dp, Font.Bold, in.swiggy.android.commonsui.ui.g.dimen_0dp, false);
            case 65:
                return new Handler(Looper.getMainLooper());
            case 66:
                SearchFragment searchFragment10 = u5Var.f40379a;
                searchFragment10.getClass();
                return searchFragment10;
            default:
                defpackage.e.d(i3);
                return null;
        }
    }

    private final Object u() {
        c2 c2Var = (c2) this.f39592c;
        z5 z5Var = (z5) this.f39594e;
        boolean z = false;
        w1 w1Var = this.b;
        int i2 = this.f39593d;
        switch (i2) {
            case 0:
                in.swiggy.android.imshoppinglist.viewmodels.i iVar = new in.swiggy.android.imshoppinglist.viewmodels.i(dagger.internal.b.a((q4) c2Var.v), dagger.internal.b.a((q4) c2Var.u), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39385e.get(), (SharedPreferences) w1Var.I.get(), (in.swiggy.android.commonsui.lifecycle.a) z5Var.f40702d.get());
                iVar.f53394j = dagger.internal.b.a(z5Var.f40704f);
                iVar.f53395k = (dagger.b) z5Var.f40705g.f27364a;
                dagger.internal.b.a(z5Var.f40707i);
                w1 w1Var2 = z5Var.b;
                iVar.f53396l = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                iVar.f53397m = (in.swiggy.android.mxn.grid.nativemxn.j) z5Var.f40709k.get();
                iVar.n = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
                iVar.o = dagger.internal.b.a(z5Var.n);
                iVar.p = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                iVar.q = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                iVar.r = dagger.internal.b.a(w1Var2.Y);
                iVar.s = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                iVar.t = (IFeatureFlags) w1Var2.f40463h.get();
                iVar.u = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) z5Var.r.get();
                iVar.v = dagger.internal.b.a(z5Var.s);
                return iVar;
            case 1:
                ShoppingListResultsFragment shoppingListResultsFragment = z5Var.f40700a;
                shoppingListResultsFragment.getClass();
                in.swiggy.android.commonsui.lifecycle.a aVar = (in.swiggy.android.commonsui.lifecycle.a) shoppingListResultsFragment.x1.getF87262a();
                com.facebook.appevents.internal.e.i(aVar);
                return aVar;
            case 2:
                io.reactivex.disposables.a aVar2 = (io.reactivex.disposables.a) z5Var.f40703e.get();
                aVar2.getClass();
                return aVar2;
            case 3:
                return new io.reactivex.disposables.a();
            case 4:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.o(), ImmutableMap.k(), w1Var.t(), (String) z5Var.f40706h.get());
            case 5:
                return "search";
            case 6:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) z5Var.f40708j.get());
            case 7:
                z5Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 8:
                w1 w1Var3 = z5Var.b;
                w1 w1Var4 = z5Var.b;
                return new in.swiggy.android.instamart.repository.h(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) w1Var3.Z2.get()), in.swiggy.android.food.pageviewmodels.a0.j((Retrofit) w1Var4.k2.get()), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) z5Var.f40710l.get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.tejas.api.c) z5Var.f40711m.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, 3));
            case 9:
                return da.b((fa) w1Var.r8.get());
            case 10:
                return i9.h((fa) w1Var.r8.get());
            case 11:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar3 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var5 = z5Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar3, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var5.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), z5Var.o, (IFeatureFlags) w1Var5.f40463h.get(), dagger.internal.b.a(w1Var5.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (SharedPreferences) w1Var5.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var5.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var5.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var5.Y.get(), z5Var.p, w1Var5.P0(), (in.swiggy.android.analytics.impl.a) w1Var5.Q.get(), w1Var5.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), dagger.internal.b.a(w1Var5.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) z5Var.q.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var5.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var5.Z.get(), w1Var5.n0(), w1Var5.H(), w1Var5.J0(), (in.swiggy.android.imCart.u) w1Var5.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) z5Var.f40701c.f39385e.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var5.y9.get(), w1Var5.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get(), (in.swiggy.android.apputils.c0) w1Var5.s3.get()));
            case 12:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39385e.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) z5Var.f40704f.get());
            case 13:
                return null;
            case 14:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 15:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) z5Var.A.get(), (in.swiggy.android.mndutils.interfaces.r) z5Var.v.get());
            case 16:
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o((Fragment) z5Var.u.get(), dagger.internal.b.a(z5Var.v), dagger.internal.b.a(w1Var.K8), dagger.internal.b.a(w1Var.H3), dagger.internal.b.a(z5Var.w), dagger.internal.b.a(w1Var.J6), dagger.internal.b.a(w1Var.N), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.Y), dagger.internal.b.a(c2Var.f39390j), (in.swiggy.android.apputils.c0) w1Var.s3.get(), dagger.internal.b.a(w1Var.Ga));
                oVar.f42419l = dagger.internal.b.a(z5Var.x);
                w1 w1Var6 = z5Var.b;
                oVar.f42420m = dagger.internal.b.a(w1Var6.j3);
                oVar.n = dagger.internal.b.a(w1Var6.T1);
                oVar.o = dagger.internal.b.a(w1Var6.N);
                oVar.p = dagger.internal.b.a(w1Var6.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var6.r);
                c2 c2Var2 = z5Var.f40701c;
                w1 w1Var7 = c2Var2.b;
                in.swiggy.android.commonapp.navigator.c cVar = new in.swiggy.android.commonapp.navigator.c(dagger.internal.b.a(w1Var7.f40463h), dagger.internal.b.a(w1Var7.d2), dagger.internal.b.a(w1Var7.H3));
                cVar.f31351c = (dagger.b) ((dagger.internal.c) c2Var2.f39391k).f27364a;
                cVar.f31352d = dagger.internal.b.a(w1Var7.i3);
                cVar.f31353e = (in.swiggy.android.imOverlay.multivariant.a) w1Var7.r5.get();
                cVar.f31354f = (dagger.b) ((dagger.internal.c) c2Var2.f39392l).f27364a;
                cVar.f31355g = (dagger.b) ((dagger.internal.c) c2Var2.f39393m).f27364a;
                oVar.s = Optional.of(cVar);
                Optional.of(w1Var6.I0());
                oVar.t = dagger.internal.b.a(w1Var6.f40459d);
                oVar.u = (dagger.b) ((dagger.internal.c) c2Var2.w).f27364a;
                oVar.v = (MutableLiveData) z5Var.y.get();
                oVar.w = dagger.internal.b.a(w1Var6.f40463h);
                dagger.internal.b.a(w1Var6.f40465j);
                oVar.x = dagger.internal.b.a(w1Var6.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var6.Z.get();
                dagger.internal.b.a(w1Var6.v);
                oVar.z = dagger.internal.b.a(w1Var6.db);
                oVar.C = dagger.internal.b.a(z5Var.z);
                oVar.D = dagger.internal.b.a(w1Var6.O7);
                return oVar;
            case 17:
                ShoppingListResultsFragment shoppingListResultsFragment2 = z5Var.f40700a;
                shoppingListResultsFragment2.getClass();
                return shoppingListResultsFragment2;
            case 18:
                return new in.swiggy.android.discovery.services.c0((Fragment) z5Var.u.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.feature.header.location.b bVar = new in.swiggy.android.feature.header.location.b((Fragment) z5Var.u.get());
                w1 w1Var8 = z5Var.b;
                bVar.b = (in.swiggy.android.navigation.a) z5Var.f40701c.f39387g.get();
                bVar.f48932c = dagger.internal.b.a(w1Var8.f40463h);
                return bVar;
            case 20:
                Fragment fragment = (Fragment) z5Var.u.get();
                in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                fragment.getClass();
                bVar2.getClass();
                locationManager.getClass();
                aVar4.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(fragment, bVar2, locationManager, aVar4);
            case 21:
                return new MutableLiveData();
            case 22:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) z5Var.u.get());
            case 23:
                in.swiggy.android.commoninterfaces.l lVar = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                Fragment fragment2 = (Fragment) z5Var.u.get();
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar5 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                lVar.getClass();
                fragment2.getClass();
                cVar2.getClass();
                sharedPreferences.getClass();
                aVar5.getClass();
                return new in.swiggy.android.discovery.services.a(lVar, fragment2, cVar2, sharedPreferences, "", aVar5);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        Object eVar;
        Object aVar;
        Object aVar2;
        Object cVar;
        Object jVar;
        Object bVar;
        int i2 = this.f39591a;
        dagger.android.b bVar2 = this.f39592c;
        int i3 = this.f39593d;
        w1 w1Var = this.b;
        dagger.android.b bVar3 = this.f39594e;
        int i4 = 1;
        switch (i2) {
            case 0:
                l lVar = (l) bVar3;
                w1 w1Var2 = lVar.b;
                if (i3 != 0) {
                    if (i3 != 1) {
                        int i5 = 2;
                        if (i3 != 2) {
                            int i6 = 3;
                            if (i3 == 3) {
                                in.swiggy.android.feature.web.a aVar3 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) lVar.f39850e;
                                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                                aVar3.getClass();
                                discoveryWrapperFragment.getClass();
                                cVar2.getClass();
                                sharedPreferences.getClass();
                                aVar4.getClass();
                                aVar2 = new in.swiggy.android.discovery.services.a(aVar3, discoveryWrapperFragment, cVar2, sharedPreferences, "DisoveryWrapperFragment", aVar4);
                            } else if (i3 == 4) {
                                aVar2 = new in.swiggy.android.discovery.services.y((DiscoveryWrapperFragment) lVar.f39850e, (in.swiggy.android.utils.s) w1Var.d9.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get(), (in.swiggy.android.deeplink.interfaces.a) w1Var.V2.get(), (IFeatureFlags) w1Var.f40463h.get());
                            } else {
                                if (i3 != 5) {
                                    defpackage.e.d(i3);
                                    return null;
                                }
                                eVar = new in.swiggy.android.discovery.dynamicbottombar.e(ImmutableSet.u(new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(i6), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(i4), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(i5), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.b(w1Var2.n(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var2.Z.get(), dagger.internal.b.a(w1Var2.f40467l)), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.c(new WebLinkResolverV2()), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(0), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b[0]));
                            }
                            return aVar2;
                        }
                        aVar = new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
                    } else {
                        in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) ((m3) bVar2).o2.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((f3) lVar.f39853h).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                        h1Var.u = dagger.internal.b.a(((m3) lVar.f39851f).A2);
                        h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var2.Ba.get();
                        h1Var.K = dagger.internal.b.a(w1Var2.v9);
                        aVar = h1Var;
                    }
                    return aVar;
                }
                in.swiggy.android.discovery.pageviewmodels.m mVar = new in.swiggy.android.discovery.pageviewmodels.m(new in.swiggy.android.discovery.usecases.b1((in.swiggy.android.imCart.y) w1Var2.E3.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.utils.s) w1Var2.d9.get(), (IFeatureFlags) w1Var2.f40463h.get()), new in.swiggy.android.discovery.usecases.c1((in.swiggy.android.imCart.y) w1Var2.E3.get()));
                mVar.f42262l = (in.swiggy.android.apputils.bottombar.d) w1Var2.Q2.get();
                mVar.f42263m = (in.swiggy.android.discovery.utils.cache.f) w1Var2.C8.get();
                mVar.n = (in.swiggy.android.deeplink.interfaces.b) w1Var2.U2.get();
                mVar.o = (in.swiggy.android.launchApi.consumers.b) w1Var2.R9.get();
                mVar.p = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                mVar.z = (IFeatureFlags) w1Var2.f40463h.get();
                eVar = mVar;
                return eVar;
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return d();
            case 5:
                return e();
            case 6:
                return f();
            case 7:
                return g();
            case 8:
                return h();
            case 9:
                o3 o3Var = (o3) bVar3;
                w1 w1Var3 = (w1) o3Var.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.grouporder.k kVar = new in.swiggy.grouporder.k(new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var3.v3.get(), 0), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var3.v3.get(), 2), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var3.v3.get(), 3), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var3.v3.get(), 1), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var3.v3.get(), 5), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) ((f3) o3Var.f40054c).get(), (ICartServiceProvider) ((y3) bVar2).f40614c.get());
                kVar.v = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                kVar.w = (IMroCartService) w1Var3.p0.get();
                kVar.x = dagger.internal.b.a(w1Var3.P);
                kVar.y = (com.google.android.exoplayer2.r) w1Var3.n9.get();
                kVar.z = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                return kVar;
            case 10:
                o3 o3Var2 = (o3) bVar3;
                w1 w1Var4 = (w1) o3Var2.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.grouporder.k kVar2 = new in.swiggy.grouporder.k(new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var4.v3.get(), 0), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var4.v3.get(), 2), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var4.v3.get(), 3), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var4.v3.get(), 1), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var4.v3.get(), 5), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) ((f3) o3Var2.f40054c).get(), (ICartServiceProvider) ((y3) bVar2).f40614c.get());
                kVar2.v = (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get();
                kVar2.w = (IMroCartService) w1Var4.p0.get();
                kVar2.x = dagger.internal.b.a(w1Var4.P);
                kVar2.y = (com.google.android.exoplayer2.r) w1Var4.n9.get();
                kVar2.z = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                return kVar2;
            case 11:
                return i();
            case 12:
                if (i3 == 0) {
                    return new in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.menupage.profilingsignal.b(dagger.internal.b.a((f3) ((o3) bVar3).f40054c)), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get());
                }
                if (i3 == 1) {
                    return new in.swiggy.android.menupage.profilingsignal.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.A((Retrofit) ((j1) bVar2).b.i6.get()));
                }
                defpackage.e.d(i3);
                return null;
            case 13:
                return j();
            case 14:
                o3 o3Var3 = (o3) bVar3;
                w1 w1Var5 = (w1) o3Var3.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.grouporder.k kVar3 = new in.swiggy.grouporder.k(new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 0), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 2), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 3), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 1), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var5.v3.get(), 5), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) ((f3) o3Var3.f40054c).get(), (ICartServiceProvider) ((n4) bVar2).z.get());
                kVar3.v = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                kVar3.w = (IMroCartService) w1Var5.p0.get();
                kVar3.x = dagger.internal.b.a(w1Var5.P);
                kVar3.y = (com.google.android.exoplayer2.r) w1Var5.n9.get();
                kVar3.z = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                return kVar3;
            case 15:
                return k();
            case 16:
                return l();
            case 17:
                return m();
            case 18:
                s0 s0Var = (s0) bVar2;
                w wVar = (w) bVar3;
                if (i3 == 0) {
                    com.google.common.collect.n0 n0VarA = ImmutableMap.a(87);
                    w1 w1Var6 = wVar.b;
                    n0VarA.b(MultiVariantItemImageHalfCard.class, w1Var6.I3);
                    n0VarA.b(ChatBubbleService.class, w1Var6.J3);
                    n0VarA.b(ForgotPasswordOTPActivityV2.class, w1Var6.K3);
                    n0VarA.b(LoginActivity.class, w1Var6.L3);
                    n0VarA.b(AddressActivityV5.class, w1Var6.M3);
                    n0VarA.b(SearchLocationActivityV3.class, w1Var6.N3);
                    n0VarA.b(RequestAddressActivity.class, w1Var6.O3);
                    n0VarA.b(AddressFormActivityV2.class, w1Var6.P3);
                    n0VarA.b(OrderDetailsActivity.class, w1Var6.Q3);
                    n0VarA.b(SignUpActivityV2.class, w1Var6.R3);
                    n0VarA.b(SettingsActivity.class, w1Var6.S3);
                    n0VarA.b(LoginLimitErrorActivity.class, w1Var6.T3);
                    n0VarA.b(WebviewActivity.class, w1Var6.U3);
                    n0VarA.b(MultiChatActivity.class, w1Var6.V3);
                    n0VarA.b(DeepLinkActivity.class, w1Var6.W3);
                    n0VarA.b(ForceUpdateActivity.class, w1Var6.X3);
                    n0VarA.b(FullScreenVideoActivityV2.class, w1Var6.Y3);
                    n0VarA.b(AccountContainerActivity.class, w1Var6.Z3);
                    n0VarA.b(DynamicWidgetFragment.class, w1Var6.a4);
                    n0VarA.b(IndividualItemsBottomSheet.class, w1Var6.b4);
                    n0VarA.b(SystemCheckActivity.class, w1Var6.c4);
                    n0VarA.b(SettingsUpdateActivity.class, w1Var6.d4);
                    n0VarA.b(AddressActivityV2.class, w1Var6.e4);
                    n0VarA.b(EditReceiverDetailsFragment.class, w1Var6.f4);
                    n0VarA.b(PrintActivity.class, w1Var6.g4);
                    n0VarA.b(PrintDocumentActivity.class, w1Var6.h4);
                    n0VarA.b(RatingSampleHalfCardFragment.class, w1Var6.i4);
                    n0VarA.b(LoginActivityV2.class, w1Var6.j4);
                    n0VarA.b(SearchOnReorderActivity.class, w1Var6.k4);
                    n0VarA.b(FiltersActivityV3.class, w1Var6.l4);
                    n0VarA.b(ReelsActivity.class, w1Var6.m4);
                    n0VarA.b(HomeActivity.class, w1Var6.n4);
                    n0VarA.b(ViewCartLynxActivity.class, w1Var6.o4);
                    n0VarA.b(TrackOrderActivity.class, w1Var6.p4);
                    n0VarA.b(CombinedInventoryActivity.class, w1Var6.q4);
                    n0VarA.b(DineoutScenesActivity.class, w1Var6.r4);
                    n0VarA.b(InstamartRatingActivity.class, w1Var6.s4);
                    n0VarA.b(RatingActivity.class, w1Var6.t4);
                    n0VarA.b(DashActivity.class, w1Var6.u4);
                    n0VarA.b(FullScreenVideoActivity.class, w1Var6.v4);
                    n0VarA.b(FullScreenPortraitVideoActivity.class, w1Var6.w4);
                    n0VarA.b(IMLauncherActivity.class, w1Var6.x4);
                    n0VarA.b(LandingCollectionListingActivity.class, w1Var6.y4);
                    n0VarA.b(CollectionActivity.class, w1Var6.z4);
                    n0VarA.b(IrctcActivity.class, w1Var6.A4);
                    n0VarA.b(LynxActivity.class, w1Var6.B4);
                    n0VarA.b(LynxActivityTransparent.class, w1Var6.C4);
                    n0VarA.b(SearchActivity.class, w1Var6.D4);
                    n0VarA.b(SeoDeeplinkCoordinatorActivity.class, w1Var6.E4);
                    n0VarA.b(InstamartProductDescriptionActivity.class, w1Var6.F4);
                    n0VarA.b(MenuV2Activity.class, w1Var6.G4);
                    n0VarA.b(SuggesterActivity.class, w1Var6.H4);
                    n0VarA.b(FileStorageListingActivity.class, w1Var6.I4);
                    n0VarA.b(ScratchCardsActivity.class, w1Var6.J4);
                    n0VarA.b(UserPhoneNumberConsentActivity.class, w1Var6.K4);
                    n0VarA.b(ThemeDropPopupDialog.class, w1Var6.L4);
                    n0VarA.b(FtuePopupDialog.class, w1Var6.M4);
                    n0VarA.b(ReferralActivity.class, w1Var6.N4);
                    n0VarA.b(ReferralXMLActivity.class, w1Var6.O4);
                    n0VarA.b(ReferralSearchActivity.class, w1Var6.P4);
                    n0VarA.b(LatLngCorrectionActivity.class, w1Var6.Q4);
                    n0VarA.b(BookingCardListActivity.class, w1Var6.R4);
                    n0VarA.b(ShoppingListActivity.class, w1Var6.S4);
                    n0VarA.b(QuickOverlayActivity.class, w1Var6.T4);
                    n0VarA.b(IMPdpActivity.class, w1Var6.U4);
                    n0VarA.b(DataShareActivity.class, w1Var6.V4);
                    n0VarA.b(MiniOverlayWrapperActivity.class, w1Var6.W4);
                    n0VarA.b(ShoppingListSearchActivity.class, w1Var6.X4);
                    n0VarA.b(ShoppingListV2Activity.class, w1Var6.Y4);
                    n0VarA.b(ImReelsActivity.class, w1Var6.Z4);
                    n0VarA.b(ImBlockingLoaderActivity.class, w1Var6.a5);
                    n0VarA.b(ComposeHostActivity.class, w1Var6.b5);
                    n0VarA.b(InstamartPrintComposeHostActivity.class, w1Var6.c5);
                    n0VarA.b(DineoutMenuActivity.class, w1Var6.d5);
                    n0VarA.b(DineoutGalleryActivity.class, w1Var6.e5);
                    n0VarA.b(ChatBotScreenActivity.class, w1Var6.f5);
                    n0VarA.b(PayBillDineoutActivity.class, w1Var6.g5);
                    n0VarA.b(DineoutRestaurantDetailActivity.class, w1Var6.h5);
                    n0VarA.b(EventsDetailActivity.class, w1Var6.i5);
                    n0VarA.b(ContactPickerActivity.class, w1Var6.j5);
                    n0VarA.b(DoDigitalMenuActivity.class, w1Var6.k5);
                    n0VarA.b(AppUpdateBroadcastReceiver.class, w1Var6.l5);
                    n0VarA.b(ChatNotificationReplyReceiver.class, w1Var6.m5);
                    n0VarA.b(MenuSharedReceiver.class, w1Var6.n5);
                    s0 s0Var2 = (s0) wVar.f40450e;
                    n0VarA.b(PrintPreviewFragment.class, (q4) s0Var2.f40252e);
                    n0VarA.b(DocumentUploadStatusBottomSheetFragment.class, (q4) s0Var2.f40253f);
                    n0VarA.b(in.swiggy.android.print.e.class, (f3) wVar.f40451f);
                    cVar = new dagger.android.c(n0VarA.a(), ImmutableMap.k());
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            in.swiggy.android.print.e eVar2 = new in.swiggy.android.print.e((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                            eVar2.f62319e = (in.swiggy.android.feature.print.b) wVar.f40448c.get();
                            return eVar2;
                        }
                        if (i3 != 3) {
                            defpackage.e.d(i3);
                            return null;
                        }
                        DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = (DocumentUploadStatusBottomSheetFragment) wVar.f40449d;
                        in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) s0Var.f40257j.get();
                        in.swiggy.android.instamart.repository.k kVar5 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                        in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        in.swiggy.android.analytics.newrelic.b bVar4 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                        documentUploadStatusBottomSheetFragment.getClass();
                        kVar4.getClass();
                        kVar5.getClass();
                        aVar5.getClass();
                        bVar4.getClass();
                        return new in.swiggy.android.feature.print.b(documentUploadStatusBottomSheetFragment, kVar4, kVar5, aVar5, null, bVar4);
                    }
                    cVar = new x1(w1Var, s0Var, wVar, i4);
                }
                return cVar;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                l lVar2 = (l) bVar2;
                w wVar2 = (w) bVar3;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new x1(w1Var, lVar2, wVar2, 0);
                    }
                    if (i3 == 2) {
                        in.swiggy.android.print.e eVar3 = new in.swiggy.android.print.e((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                        eVar3.f62319e = (in.swiggy.android.feature.print.b) wVar2.f40448c.get();
                        return eVar3;
                    }
                    if (i3 != 3) {
                        defpackage.e.d(i3);
                        return null;
                    }
                    DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment2 = (DocumentUploadStatusBottomSheetFragment) wVar2.f40449d;
                    in.swiggy.android.listingkit.interfaces.k kVar6 = (in.swiggy.android.listingkit.interfaces.k) lVar2.f39853h.get();
                    in.swiggy.android.instamart.repository.k kVar7 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                    in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                    documentUploadStatusBottomSheetFragment2.getClass();
                    kVar6.getClass();
                    kVar7.getClass();
                    aVar6.getClass();
                    bVar5.getClass();
                    return new in.swiggy.android.feature.print.b(documentUploadStatusBottomSheetFragment2, kVar6, kVar7, aVar6, null, bVar5);
                }
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(87);
                w1 w1Var7 = wVar2.b;
                n0VarA2.b(MultiVariantItemImageHalfCard.class, w1Var7.I3);
                n0VarA2.b(ChatBubbleService.class, w1Var7.J3);
                n0VarA2.b(ForgotPasswordOTPActivityV2.class, w1Var7.K3);
                n0VarA2.b(LoginActivity.class, w1Var7.L3);
                n0VarA2.b(AddressActivityV5.class, w1Var7.M3);
                n0VarA2.b(SearchLocationActivityV3.class, w1Var7.N3);
                n0VarA2.b(RequestAddressActivity.class, w1Var7.O3);
                n0VarA2.b(AddressFormActivityV2.class, w1Var7.P3);
                n0VarA2.b(OrderDetailsActivity.class, w1Var7.Q3);
                n0VarA2.b(SignUpActivityV2.class, w1Var7.R3);
                n0VarA2.b(SettingsActivity.class, w1Var7.S3);
                n0VarA2.b(LoginLimitErrorActivity.class, w1Var7.T3);
                n0VarA2.b(WebviewActivity.class, w1Var7.U3);
                n0VarA2.b(MultiChatActivity.class, w1Var7.V3);
                n0VarA2.b(DeepLinkActivity.class, w1Var7.W3);
                n0VarA2.b(ForceUpdateActivity.class, w1Var7.X3);
                n0VarA2.b(FullScreenVideoActivityV2.class, w1Var7.Y3);
                n0VarA2.b(AccountContainerActivity.class, w1Var7.Z3);
                n0VarA2.b(DynamicWidgetFragment.class, w1Var7.a4);
                n0VarA2.b(IndividualItemsBottomSheet.class, w1Var7.b4);
                n0VarA2.b(SystemCheckActivity.class, w1Var7.c4);
                n0VarA2.b(SettingsUpdateActivity.class, w1Var7.d4);
                n0VarA2.b(AddressActivityV2.class, w1Var7.e4);
                n0VarA2.b(EditReceiverDetailsFragment.class, w1Var7.f4);
                n0VarA2.b(PrintActivity.class, w1Var7.g4);
                n0VarA2.b(PrintDocumentActivity.class, w1Var7.h4);
                n0VarA2.b(RatingSampleHalfCardFragment.class, w1Var7.i4);
                n0VarA2.b(LoginActivityV2.class, w1Var7.j4);
                n0VarA2.b(SearchOnReorderActivity.class, w1Var7.k4);
                n0VarA2.b(FiltersActivityV3.class, w1Var7.l4);
                n0VarA2.b(ReelsActivity.class, w1Var7.m4);
                n0VarA2.b(HomeActivity.class, w1Var7.n4);
                n0VarA2.b(ViewCartLynxActivity.class, w1Var7.o4);
                n0VarA2.b(TrackOrderActivity.class, w1Var7.p4);
                n0VarA2.b(CombinedInventoryActivity.class, w1Var7.q4);
                n0VarA2.b(DineoutScenesActivity.class, w1Var7.r4);
                n0VarA2.b(InstamartRatingActivity.class, w1Var7.s4);
                n0VarA2.b(RatingActivity.class, w1Var7.t4);
                n0VarA2.b(DashActivity.class, w1Var7.u4);
                n0VarA2.b(FullScreenVideoActivity.class, w1Var7.v4);
                n0VarA2.b(FullScreenPortraitVideoActivity.class, w1Var7.w4);
                n0VarA2.b(IMLauncherActivity.class, w1Var7.x4);
                n0VarA2.b(LandingCollectionListingActivity.class, w1Var7.y4);
                n0VarA2.b(CollectionActivity.class, w1Var7.z4);
                n0VarA2.b(IrctcActivity.class, w1Var7.A4);
                n0VarA2.b(LynxActivity.class, w1Var7.B4);
                n0VarA2.b(LynxActivityTransparent.class, w1Var7.C4);
                n0VarA2.b(SearchActivity.class, w1Var7.D4);
                n0VarA2.b(SeoDeeplinkCoordinatorActivity.class, w1Var7.E4);
                n0VarA2.b(InstamartProductDescriptionActivity.class, w1Var7.F4);
                n0VarA2.b(MenuV2Activity.class, w1Var7.G4);
                n0VarA2.b(SuggesterActivity.class, w1Var7.H4);
                n0VarA2.b(FileStorageListingActivity.class, w1Var7.I4);
                n0VarA2.b(ScratchCardsActivity.class, w1Var7.J4);
                n0VarA2.b(UserPhoneNumberConsentActivity.class, w1Var7.K4);
                n0VarA2.b(ThemeDropPopupDialog.class, w1Var7.L4);
                n0VarA2.b(FtuePopupDialog.class, w1Var7.M4);
                n0VarA2.b(ReferralActivity.class, w1Var7.N4);
                n0VarA2.b(ReferralXMLActivity.class, w1Var7.O4);
                n0VarA2.b(ReferralSearchActivity.class, w1Var7.P4);
                n0VarA2.b(LatLngCorrectionActivity.class, w1Var7.Q4);
                n0VarA2.b(BookingCardListActivity.class, w1Var7.R4);
                n0VarA2.b(ShoppingListActivity.class, w1Var7.S4);
                n0VarA2.b(QuickOverlayActivity.class, w1Var7.T4);
                n0VarA2.b(IMPdpActivity.class, w1Var7.U4);
                n0VarA2.b(DataShareActivity.class, w1Var7.V4);
                n0VarA2.b(MiniOverlayWrapperActivity.class, w1Var7.W4);
                n0VarA2.b(ShoppingListSearchActivity.class, w1Var7.X4);
                n0VarA2.b(ShoppingListV2Activity.class, w1Var7.Y4);
                n0VarA2.b(ImReelsActivity.class, w1Var7.Z4);
                n0VarA2.b(ImBlockingLoaderActivity.class, w1Var7.a5);
                n0VarA2.b(ComposeHostActivity.class, w1Var7.b5);
                n0VarA2.b(InstamartPrintComposeHostActivity.class, w1Var7.c5);
                n0VarA2.b(DineoutMenuActivity.class, w1Var7.d5);
                n0VarA2.b(DineoutGalleryActivity.class, w1Var7.e5);
                n0VarA2.b(ChatBotScreenActivity.class, w1Var7.f5);
                n0VarA2.b(PayBillDineoutActivity.class, w1Var7.g5);
                n0VarA2.b(DineoutRestaurantDetailActivity.class, w1Var7.h5);
                n0VarA2.b(EventsDetailActivity.class, w1Var7.i5);
                n0VarA2.b(ContactPickerActivity.class, w1Var7.j5);
                n0VarA2.b(DoDigitalMenuActivity.class, w1Var7.k5);
                n0VarA2.b(AppUpdateBroadcastReceiver.class, w1Var7.l5);
                n0VarA2.b(ChatNotificationReplyReceiver.class, w1Var7.m5);
                n0VarA2.b(MenuSharedReceiver.class, w1Var7.n5);
                l lVar3 = (l) wVar2.f40450e;
                n0VarA2.b(FileUploadBottomSheetFragment.class, (q4) lVar3.f39851f);
                n0VarA2.b(DocumentUploadStatusBottomSheetFragment.class, (q4) lVar3.f39852g);
                n0VarA2.b(in.swiggy.android.print.e.class, (f3) wVar2.f40451f);
                return new dagger.android.c(n0VarA2.a(), ImmutableMap.k());
            case 20:
                return n();
            case 21:
                return o();
            case 22:
                return p();
            case 23:
                return q();
            case 24:
                return r();
            case 25:
                return s();
            case 26:
                p4 p4Var = (p4) bVar2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.android.instamart.repository.f(w1Var.G(), p4Var.c(), (in.swiggy.android.tejas.api.c) p4Var.f40130e.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) p4Var.b.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3));
                    }
                    if (i3 == 2) {
                        return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                q qVar = (q) bVar3;
                in.swiggy.android.imOverlay.viewmodels.g gVar = new in.swiggy.android.imOverlay.viewmodels.g((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                w1 w1Var8 = qVar.b;
                gVar.f52720g = dagger.internal.b.a(w1Var8.f40459d);
                gVar.f52721h = dagger.internal.b.a(w1Var8.Ca);
                gVar.f52722i = dagger.internal.b.a(w1Var8.f40463h);
                gVar.f52723j = dagger.internal.b.a(w1Var8.N);
                gVar.f52724k = dagger.internal.b.a(w1Var8.E3);
                gVar.f52725l = dagger.internal.b.a(w1Var8.Fa);
                gVar.f52726m = dagger.internal.b.a(w1Var8.y9);
                gVar.n = dagger.internal.b.a((f3) qVar.f40163f);
                dagger.internal.b.a(w1Var8.Q);
                gVar.o = dagger.internal.b.a(w1Var8.o);
                gVar.p = dagger.internal.b.a(w1Var8.Y);
                gVar.q = dagger.internal.b.a(w1Var8.lb);
                gVar.r = dagger.internal.b.a(w1Var8.v);
                gVar.s = dagger.internal.b.a((f3) qVar.f40160c);
                p4 p4Var2 = (p4) qVar.f40162e;
                gVar.t = dagger.internal.b.a((q4) p4Var2.K2);
                gVar.u = dagger.internal.b.a(p4Var2.f40133h);
                gVar.v = dagger.internal.b.a((dagger.internal.c) qVar.f40161d);
                return gVar;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return t();
            case 28:
                return u();
            default:
                z zVar = (z) bVar3;
                w1 w1Var9 = zVar.b;
                switch (i3) {
                    case 0:
                        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = new ShoppingListV2FragmentViewModel();
                        shoppingListV2FragmentViewModel.f53096d = dagger.internal.b.a(w1Var9.t);
                        shoppingListV2FragmentViewModel.f53097e = dagger.internal.b.a(w1Var9.r);
                        c2 c2Var = (c2) zVar.f40666j;
                        shoppingListV2FragmentViewModel.f53098f = dagger.internal.b.a(c2Var.f39383c);
                        shoppingListV2FragmentViewModel.f53099g = dagger.internal.b.a(w1Var9.La);
                        shoppingListV2FragmentViewModel.f53100h = dagger.internal.b.a(w1Var9.v);
                        shoppingListV2FragmentViewModel.f53101i = (in.swiggy.android.mxn.grid.nativemxn.j) ((f3) zVar.f40667k).get();
                        shoppingListV2FragmentViewModel.f53102j = dagger.internal.b.a((q4) c2Var.f39392l);
                        shoppingListV2FragmentViewModel.f53103k = "store-menu-list-instamart";
                        shoppingListV2FragmentViewModel.f53104l = dagger.internal.b.a(w1Var9.N);
                        shoppingListV2FragmentViewModel.f53105m = dagger.internal.b.a((f3) zVar.f40661e);
                        shoppingListV2FragmentViewModel.n = dagger.internal.b.a((f3) zVar.f40663g);
                        shoppingListV2FragmentViewModel.o = dagger.internal.b.a((f3) zVar.f40664h);
                        shoppingListV2FragmentViewModel.p = (dagger.b) ((dagger.internal.c) zVar.f40665i).f27364a;
                        shoppingListV2FragmentViewModel.q = dagger.internal.b.a(w1Var9.Y);
                        shoppingListV2FragmentViewModel.r = dagger.internal.b.a(w1Var9.E3);
                        shoppingListV2FragmentViewModel.s = dagger.internal.b.a(w1Var9.K7);
                        shoppingListV2FragmentViewModel.t = dagger.internal.b.a(c2Var.f39390j);
                        shoppingListV2FragmentViewModel.u = dagger.internal.b.a(c2Var.f39389i);
                        shoppingListV2FragmentViewModel.v = dagger.internal.b.a(w1Var9.o);
                        shoppingListV2FragmentViewModel.L = (IFeatureFlags) w1Var9.f40463h.get();
                        bVar = shoppingListV2FragmentViewModel;
                        return bVar;
                    case 1:
                        jVar = new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((q4) ((c2) bVar2).w).get());
                        return jVar;
                    case 2:
                        bVar = new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
                        return bVar;
                    case 3:
                        jVar = new in.swiggy.android.instamart.usecase.b((in.swiggy.android.instamart.repository.e) ((f3) zVar.f40662f).get());
                        return jVar;
                    case 4:
                        jVar = new in.swiggy.android.instamart.repository.e(w1Var.G(), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) zVar.f40659c.get(), (in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), (in.swiggy.android.tejas.api.c) zVar.f40660d.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3), (IFeatureFlags) w1Var.f40463h.get());
                        return jVar;
                    case 5:
                        return da.b((fa) w1Var.r8.get());
                    case 6:
                        return i9.h((fa) w1Var.r8.get());
                    case 7:
                        in.swiggy.android.imshoppinglist.shoppingListV2.factories.c cVar3 = new in.swiggy.android.imshoppinglist.shoppingListV2.factories.c((dagger.b) ((dagger.internal.c) zVar.f40668l).f27364a, (dagger.b) ((dagger.internal.c) zVar.f40669m).f27364a);
                        cVar3.f53074c = dagger.internal.b.a(w1Var9.L7);
                        cVar3.f53075d = dagger.internal.b.a(w1Var9.K7);
                        cVar3.f53076e = dagger.internal.b.a(w1Var9.r);
                        return cVar3;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
        }
    }
}
