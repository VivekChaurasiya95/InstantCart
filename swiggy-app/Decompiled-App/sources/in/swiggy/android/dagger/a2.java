package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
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
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.tracking.ExpandedMapFragment;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.processor.RestaurantListLinkProcessor;
import in.swiggy.android.deeplinks.resolver.RestaurantListLinkResolver;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetFragment;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
import in.swiggy.android.doeventdetail.ui.EventsDetailFragment;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailFragment;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.datasharing.DataShareActivity;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoFragment;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.fragments.actionButton.ActionButtonDialogFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.outletTiming.OutletTimingDialogFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerBottomSheet;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.fragments.V2ForgotPasswordOtpFragment;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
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
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.feature.google.directions.IDirectionsAPI;
import in.swiggy.android.tejas.feature.google.directions.IDirectionsSwiggyApi;
import in.swiggy.android.tejas.feature.menu.outletselector.IOldOutletSelectorApi;
import in.swiggy.android.tejas.feature.menu.outletselector.IOutletSelectorApi;
import in.swiggy.android.tejas.feature.referee.api.IGiftIntrigueApi;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import java.util.Optional;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class a2 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39304a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39306d;

    public /* synthetic */ a2(w1 w1Var, Object obj, int i2, int i3) {
        this.f39304a = i3;
        this.b = w1Var;
        this.f39306d = obj;
        this.f39305c = i2;
    }

    private final Object a() {
        c2 c2Var = (c2) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        switch (i2) {
            case 0:
                c2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(86);
                w1 w1Var2 = c2Var.b;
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
                n0VarA.b(DineoutScenesFragment.class, (a2) c2Var.o);
                n0VarA.b(ScenesOnboardingDialogFragment.class, (a2) c2Var.p);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new o1(w1Var, c2Var, 1);
            case 2:
                return new o1(w1Var, c2Var, 0);
            case 3:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) c2Var.f39383c.get());
            case 4:
                return new in.swiggy.android.discovery.navigation.b();
            case 5:
                return new in.swiggy.android.splashcommon.b(dagger.internal.b.a(w1Var.s));
            case 6:
                return Boolean.FALSE;
            case 7:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 8:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) c2Var.f39390j.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) c2Var.r.get());
            case 9:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) c2Var.f39389i.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 10:
                return i9.e((AppCompatActivity) c2Var.f39389i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 11:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) c2Var.f39389i.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) c2Var.t.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) c2Var.f39388h.get());
                w1 w1Var3 = c2Var.b;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var3.X1.get();
                gVar.q = w1Var3.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var3.w3.get();
                return gVar;
            case 12:
                DineoutScenesActivity dineoutScenesActivity = (DineoutScenesActivity) c2Var.n;
                dineoutScenesActivity.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(dineoutScenesActivity);
            case 13:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 14:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var4 = c2Var.b;
                aVar.o = dagger.internal.b.a(w1Var4.V2);
                aVar.p = (io.reactivex.processors.a) w1Var4.M.get();
                return aVar;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object b() {
        w wVar = (w) this.f39306d;
        int i2 = this.f39305c;
        if (i2 == 0) {
            in.swiggy.android.fragments.actionButton.c cVar = new in.swiggy.android.fragments.actionButton.c();
            w1 w1Var = wVar.b;
            cVar.f51364e = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
            cVar.f51365f = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
            cVar.f51366g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
            return cVar;
        }
        if (i2 == 1) {
            return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) wVar.f40448c.get());
        }
        if (i2 == 2) {
            return new in.swiggy.android.discovery.navigation.b();
        }
        if (i2 != 3) {
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var2 = this.b;
        in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var2.e1.get();
        ActionButtonDialogFragment actionButtonDialogFragment = (ActionButtonDialogFragment) wVar.f40449d;
        in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var2.j3.get();
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        aVar.getClass();
        actionButtonDialogFragment.getClass();
        cVar2.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        return new in.swiggy.android.discovery.services.a(aVar, actionButtonDialogFragment, cVar2, sharedPreferences, "", aVar2);
    }

    private final Object c() {
        f0 f0Var = (f0) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                w1 w1Var = this.b;
                return in.swiggy.android.dagger.gifting.a.o((in.swiggy.android.feature.web.a) w1Var.e1.get(), (DineoutHalfCardDialogFragment) f0Var.f39572c, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.dinersone.dineoutHalfCard.h hVar = new in.swiggy.android.dinersone.dineoutHalfCard.h();
        w1 w1Var2 = f0Var.b;
        hVar.f41549d = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        hVar.f41550e = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        return hVar;
    }

    private final Object d() {
        w wVar = (w) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        if (i2 == 0) {
            return new in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.c((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) ((dagger.internal.e) wVar.f40451f).get(), wVar.a());
        }
        if (i2 == 1) {
            return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) wVar.f40448c.get());
        }
        if (i2 == 2) {
            return new in.swiggy.android.discovery.navigation.b();
        }
        if (i2 != 3) {
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
        DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment = (DineoutOfferDetailsBottomSheetFragment) wVar.f40449d;
        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        aVar.getClass();
        dineoutOfferDetailsBottomSheetFragment.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        return new in.swiggy.android.discovery.services.a(aVar, dineoutOfferDetailsBottomSheetFragment, cVar, sharedPreferences, "", aVar2);
    }

    private final Object e() {
        l2 l2Var = (l2) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        switch (i2) {
            case 0:
                l2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(89);
                w1 w1Var2 = l2Var.b;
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
                n0VarA.b(EventsDetailFragment.class, (a2) l2Var.f39874h);
                n0VarA.b(OutletTimingDialogFragment.class, (a2) l2Var.f39875i);
                n0VarA.b(ActionButtonDialogFragment.class, (a2) l2Var.f39876j);
                n0VarA.b(DineoutOfferDetailsBottomSheetFragment.class, (a2) l2Var.f39877k);
                n0VarA.b(DineoutHalfCardDialogFragment.class, (a2) l2Var.f39878l);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new i2(w1Var, l2Var, 4);
            case 2:
                return new i2(w1Var, l2Var, 3);
            case 3:
                return new i2(w1Var, l2Var, 0);
            case 4:
                return new i2(w1Var, l2Var, 2);
            case 5:
                return new i2(w1Var, l2Var, 1);
            case 6:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 7:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) l2Var.f39871e.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) l2Var.f39872f.get());
            case 8:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) l2Var.f39870d.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 9:
                return i9.e((AppCompatActivity) l2Var.f39870d.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 10:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 11:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var3 = l2Var.b;
                aVar.o = dagger.internal.b.a(w1Var3.V2);
                aVar.p = (io.reactivex.processors.a) w1Var3.M.get();
                return aVar;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object f() {
        String string;
        q0 q0Var = (q0) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        switch (i2) {
            case 0:
                ExpandedMapFragment expandedMapFragment = (ExpandedMapFragment) q0Var.f40175l;
                expandedMapFragment.getClass();
                Bundle arguments = expandedMapFragment.getArguments();
                return (arguments == null || (string = arguments.getString("ORDER_ID")) == null) ? "" : string;
            case 1:
                ExpandedMapFragment expandedMapFragment2 = (ExpandedMapFragment) q0Var.f40175l;
                expandedMapFragment2.getClass();
                Bundle arguments2 = expandedMapFragment2.getArguments();
                if (arguments2 != null) {
                    return (TimelineState) arguments2.getParcelable("TIMELINE_STATE");
                }
                return null;
            case 2:
                return new in.swiggy.android.dash.tracking.b((Fragment) q0Var.f40168e.get(), (io.reactivex.disposables.a) q0Var.f40169f.get());
            case 3:
                ExpandedMapFragment expandedMapFragment3 = (ExpandedMapFragment) q0Var.f40175l;
                expandedMapFragment3.getClass();
                return expandedMapFragment3;
            case 4:
                return new io.reactivex.disposables.a();
            case 5:
                in.swiggy.android.tejas.feature.google.directions.d dVar = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                return "https://maps.googleapis.com";
            case 6:
                Retrofit retrofit = (Retrofit) w1Var.X5.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar2 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                return (IDirectionsAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IDirectionsAPI.class);
            case 7:
                Retrofit retrofit3 = (Retrofit) w1Var.Eb.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar3 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                return (IDirectionsSwiggyApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit3, IDirectionsSwiggyApi.class);
            case 8:
                in.swiggy.android.tejas.feature.google.directions.transformer.b bVar = (in.swiggy.android.tejas.feature.google.directions.transformer.b) q0Var.f40174k.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar4 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                bVar.getClass();
                return bVar;
            case 9:
                return new in.swiggy.android.tejas.feature.google.directions.transformer.b(new in.swiggy.android.tejas.feature.google.directions.transformer.a());
            case 10:
                in.swiggy.android.tejas.feature.google.directions.transformer.c cVar = (in.swiggy.android.tejas.feature.google.directions.transformer.c) q0Var.o.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar5 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                cVar.getClass();
                return cVar;
            case 11:
                return new in.swiggy.android.tejas.feature.google.directions.transformer.c(new in.swiggy.android.tejas.feature.google.directions.transformer.a());
            case 12:
                return new in.swiggy.android.dash.tracking.map.a((Fragment) q0Var.f40168e.get());
            case 13:
                q0Var.getClass();
                in.swiggy.android.tejas.feature.tracking.e eVar = new in.swiggy.android.tejas.feature.tracking.e(new in.swiggy.android.tejas.feature.tracking.transformers.a());
                in.swiggy.android.tejas.feature.tracking.c cVar2 = in.swiggy.android.tejas.feature.tracking.c.INSTANCE;
                return eVar;
            case 14:
                in.swiggy.android.tejas.feature.order.f fVar = new in.swiggy.android.tejas.feature.order.f(new in.swiggy.android.tejas.feature.order.e((in.swiggy.android.tejas.commons.transformers.c) q0Var.s.get()));
                in.swiggy.android.tejas.feature.order.c cVar3 = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                return fVar;
            case 15:
                q0Var.getClass();
                in.swiggy.android.tejas.feature.order.d dVar6 = new in.swiggy.android.tejas.feature.order.d(in.swiggy.android.config.e.k());
                in.swiggy.android.tejas.feature.order.c cVar4 = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                return dVar6;
            case 16:
                in.swiggy.android.tejas.feature.orderdetails.c cVar5 = new in.swiggy.android.tejas.feature.orderdetails.c();
                in.swiggy.android.tejas.feature.orderdetails.b bVar2 = in.swiggy.android.tejas.feature.orderdetails.b.INSTANCE;
                return cVar5;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object g() {
        f0 f0Var = (f0) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            FullScreenVideoFragment fullScreenVideoFragment = (FullScreenVideoFragment) f0Var.f39572c;
            fullScreenVideoFragment.getClass();
            return new in.swiggy.android.feature.fullscreenvideo.c(fullScreenVideoFragment);
        }
        in.swiggy.android.feature.fullscreenvideo.c cVar = (in.swiggy.android.feature.fullscreenvideo.c) f0Var.f39574e.get();
        w1 w1Var = this.b;
        in.swiggy.android.feature.fullscreenvideo.e eVar = new in.swiggy.android.feature.fullscreenvideo.e(cVar, (in.swiggy.android.exoplayer.b) w1Var.y9.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
        w1 w1Var2 = f0Var.b;
        eVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
        w1Var2.B();
        eVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get();
        eVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var2.I5.get();
        eVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        eVar.f30503k = (SharedPreferences) w1Var2.f40459d.get();
        eVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        eVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        eVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        eVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        eVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        eVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        eVar.r = (in.swiggy.android.analytics.impl.a) w1Var2.Q.get();
        eVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
        eVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var2.u5.get();
        return eVar;
    }

    private final Object h() {
        f0 f0Var = (f0) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            FullScreenVideoFragment fullScreenVideoFragment = (FullScreenVideoFragment) f0Var.f39572c;
            fullScreenVideoFragment.getClass();
            return new in.swiggy.android.feature.fullscreenvideo.c(fullScreenVideoFragment);
        }
        in.swiggy.android.feature.fullscreenvideo.c cVar = (in.swiggy.android.feature.fullscreenvideo.c) f0Var.f39574e.get();
        w1 w1Var = this.b;
        in.swiggy.android.feature.fullscreenvideo.e eVar = new in.swiggy.android.feature.fullscreenvideo.e(cVar, (in.swiggy.android.exoplayer.b) w1Var.y9.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
        w1 w1Var2 = f0Var.b;
        eVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
        w1Var2.B();
        eVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get();
        eVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var2.I5.get();
        eVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        eVar.f30503k = (SharedPreferences) w1Var2.f40459d.get();
        eVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        eVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        eVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        eVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        eVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        eVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        eVar.r = (in.swiggy.android.analytics.impl.a) w1Var2.Q.get();
        eVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
        eVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var2.u5.get();
        return eVar;
    }

    private final Object i() {
        a0 a0Var = (a0) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            w1 w1Var = this.b;
            if (i2 == 1) {
                return new m(w1Var, a0Var, 9);
            }
            if (i2 == 2) {
                return new in.swiggy.android.mvvm.viewmodels.forceupdate.d(dagger.internal.b.a(w1Var.K5));
            }
            defpackage.e.d(i2);
            return null;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
        w1 w1Var2 = (w1) a0Var.b;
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
        n0VarA.b(AppUpdateFragment.class, (a2) a0Var.f39299c);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object j() {
        a0 a0Var = (a0) this.f39306d;
        w1 w1Var = (w1) a0Var.b;
        int i2 = this.f39305c;
        if (i2 != 0) {
            w1 w1Var2 = this.b;
            if (i2 == 1) {
                return new m(w1Var2, a0Var, 17);
            }
            if (i2 != 2) {
                defpackage.e.d(i2);
                return null;
            }
            in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var2.e1.get();
            com.moengage.core.internal.repository.e eVar = new com.moengage.core.internal.repository.e();
            in.swiggy.android.feature.rating.b bVar = new in.swiggy.android.feature.rating.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
            bVar.b = (in.swiggy.android.differentialapps.b) w1Var.s.get();
            in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a(aVar, eVar, bVar, (in.swiggy.android.apputils.e) w1Var2.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var2.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var2.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var2.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var2.J6.get(), (IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.apputils.e) w1Var2.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var2.s3.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var2.f40458c.get());
            aVar2.o = dagger.internal.b.a(w1Var.V2);
            aVar2.p = (io.reactivex.processors.a) w1Var.M.get();
            return aVar2;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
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
        n0VarA.b(V2ForgotPasswordOtpFragment.class, (a2) a0Var.f39299c);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object k() {
        c1 c1Var = (c1) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new m(this.b, c1Var, 7);
            }
            defpackage.e.d(i2);
            return null;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
        w1 w1Var = c1Var.b;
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
        n0VarA.b(FullScreenVideoFragment.class, (a2) c1Var.f39380c);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object l() {
        c1 c1Var = (c1) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new m(this.b, c1Var, 8);
            }
            defpackage.e.d(i2);
            return null;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
        w1 w1Var = c1Var.b;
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
        n0VarA.b(FullScreenVideoFragment.class, (a2) c1Var.f39380c);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object m() {
        androidx.camera.camera2.internal.f2 f2Var = (androidx.camera.camera2.internal.f2) this.f39306d;
        InstamartPrintUploadRoute instamartPrintUploadRoute = (InstamartPrintUploadRoute) f2Var.f1067a;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        if (i2 == 0) {
            return new in.swiggy.android.compose.instamart.print.viewmodel.y((in.swiggy.android.tejas.print.a) w1Var.h9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) ((dagger.internal.e) f2Var.b).get(), (String) ((dagger.internal.e) f2Var.f1068c).get(), ((Boolean) ((dagger.internal.e) f2Var.f1069d).get()).booleanValue(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
        }
        if (i2 == 1) {
            instamartPrintUploadRoute.getClass();
            String str = instamartPrintUploadRoute.f33960a;
            return str == null ? "store-menu-print-customize-instamart" : str;
        }
        if (i2 == 2) {
            instamartPrintUploadRoute.getClass();
            String str2 = instamartPrintUploadRoute.b;
            return str2 == null ? "" : str2;
        }
        if (i2 == 3) {
            instamartPrintUploadRoute.getClass();
            return Boolean.valueOf(instamartPrintUploadRoute.f33962d);
        }
        if (i2 == 4) {
            return i9.s(w1Var.o5);
        }
        defpackage.e.d(i2);
        return null;
    }

    private final Object n() {
        l lVar = (l) this.f39306d;
        GiftIntrigueFragment giftIntrigueFragment = (GiftIntrigueFragment) lVar.f39850e;
        w1 w1Var = lVar.b;
        int i2 = this.f39305c;
        if (i2 == 0) {
            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar = new in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b();
            bVar.f60685e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            bVar.f60686f = (SharedPreferences) w1Var.f40459d.get();
            Retrofit retrofit = (Retrofit) w1Var.G3.get();
            in.swiggy.android.tejas.feature.referee.di.b.Companion.getClass();
            retrofit.getClass();
            IGiftIntrigueApi iGiftIntrigueApi = (IGiftIntrigueApi) retrofit.create(IGiftIntrigueApi.class);
            com.facebook.appevents.internal.e.i(iGiftIntrigueApi);
            bVar.f60687g = new in.swiggy.android.tejas.feature.referee.a(new in.swiggy.android.tejas.feature.referee.repository.a(iGiftIntrigueApi));
            bVar.f60688h = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            bVar.z = (dagger.b) w1Var.F7.f27364a;
            bVar.A = (dagger.b) ((dagger.internal.c) lVar.f39852g).f27364a;
            return bVar;
        }
        if (i2 == 1) {
            in.swiggy.android.nux.onboarding.services.b bVar2 = (in.swiggy.android.nux.onboarding.services.b) lVar.f39849d.get();
            bVar2.getClass();
            return bVar2.f60894a;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                giftIntrigueFragment.getClass();
                return giftIntrigueFragment;
            }
            if (i2 != 4) {
                defpackage.e.d(i2);
                return null;
            }
            in.swiggy.android.nux.loginsignup.giftreveal.a aVar = new in.swiggy.android.nux.loginsignup.giftreveal.a(giftIntrigueFragment);
            return aVar;
        }
        in.swiggy.android.nux.onboarding.services.c cVarA = g.a((Fragment) lVar.f39848c.get());
        cVarA.b = new in.swiggy.android.apps.swiggy.a(13);
        cVarA.f60896c = (SharedPreferences) w1Var.f40459d.get();
        cVarA.f60897d = new in.swiggy.android.worker.a();
        cVarA.f60898e = (in.swiggy.android.navigation.a) ((e4) lVar.f39851f).o.get();
        cVarA.f60899f = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
        cVarA.f60900g = dagger.internal.b.a(w1Var.P);
        cVarA.f60901h = dagger.internal.b.a(w1Var.f40463h);
        cVarA.f60902i = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var.i9.get();
        cVarA.f60904k = (io.reactivex.processors.a) w1Var.s8.get();
        return new in.swiggy.android.nux.onboarding.services.b(cVarA, (in.swiggy.android.commons.utils.a) this.b.f40467l.get());
    }

    private final Object o() {
        q0 q0Var = (q0) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        switch (i2) {
            case 0:
                w1 w1Var2 = q0Var.b;
                in.swiggy.android.compass.defaulting.d dVar = (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get();
                in.swiggy.android.fragmentservices.impl.e eVar = (in.swiggy.android.fragmentservices.impl.e) q0Var.f40166c.get();
                in.swiggy.android.nux.loginsignup.analytics.locationpermission.a aVar = (in.swiggy.android.nux.loginsignup.analytics.locationpermission.a) q0Var.f40167d.get();
                in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) w1Var2.s.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var2.f40463h.get();
                dVar.getClass();
                eVar.getClass();
                aVar.getClass();
                bVar.getClass();
                iFeatureFlags.getClass();
                in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = new in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e(dVar, eVar, aVar, bVar, iFeatureFlags);
                eVar2.f60703k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                eVar2.f60704l = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                eVar2.f60705m = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                eVar2.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                eVar2.o = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                eVar2.p = (SharedPreferences) w1Var2.f40459d.get();
                eVar2.q = (io.reactivex.processors.a) w1Var2.M.get();
                eVar2.r = w1Var2.B();
                eVar2.s = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                eVar2.t = (in.swiggy.android.discovery.pageskeleton.request.b) ((a2) q0Var.p).get();
                eVar2.u = (in.swiggy.android.eventMigration.b) w1Var2.t8.get();
                eVar2.v = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
                eVar2.R = (dagger.b) w1Var2.F7.f27364a;
                eVar2.S = (dagger.b) ((dagger.internal.c) q0Var.t).f27364a;
                eVar2.T = (in.swiggy.android.tejas.feature.home.launchconfig.d) ((a2) q0Var.q).get();
                eVar2.U = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var2.l8.get();
                return eVar2;
            case 1:
                GiftRevealFragment giftRevealFragment = (GiftRevealFragment) q0Var.f40175l;
                in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                giftRevealFragment.getClass();
                bVar2.getClass();
                locationManager.getClass();
                aVar2.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(giftRevealFragment, bVar2, locationManager, aVar2);
            case 2:
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar3.getClass();
                return new in.swiggy.android.nux.loginsignup.analytics.locationpermission.a(aVar3, in.swiggy.android.constants.h.a("GiftRevealFragment"));
            case 3:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a((a2) q0Var.n), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a((a2) q0Var.o));
            case 4:
                w1 w1Var3 = q0Var.b;
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(new in.swiggy.android.tejas.feature.discovery.pageskeleton.c(in.swiggy.android.launchApi.aggregated.b.k((Retrofit) w1Var3.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(q0Var.b(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(q0Var.b()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 5:
                return new DimensionTransformer();
            case 6:
                return new FontTransformer();
            case 7:
                return new in.swiggy.android.tejas.feature.home.transformers.e();
            case 8:
                return da.a((fa) w1Var.r8.get());
            case 9:
                return new in.swiggy.android.discovery.datamanager.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 10:
                return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) ((e4) q0Var.f40176m).f39537a.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
            case 11:
                in.swiggy.android.nux.onboarding.services.b bVar3 = (in.swiggy.android.nux.onboarding.services.b) q0Var.f40174k.get();
                bVar3.getClass();
                return bVar3.f60894a;
            case 12:
                in.swiggy.android.nux.onboarding.services.c cVarA = g.a((Fragment) q0Var.f40173j.get());
                cVarA.b = new in.swiggy.android.apps.swiggy.a(13);
                w1 w1Var4 = q0Var.b;
                cVarA.f60896c = (SharedPreferences) w1Var4.f40459d.get();
                cVarA.f60897d = new in.swiggy.android.worker.a();
                cVarA.f60898e = (in.swiggy.android.navigation.a) ((e4) q0Var.f40176m).o.get();
                cVarA.f60899f = (in.swiggy.android.commons.ozone.a) w1Var4.M5.get();
                cVarA.f60900g = dagger.internal.b.a(w1Var4.P);
                cVarA.f60901h = dagger.internal.b.a(w1Var4.f40463h);
                cVarA.f60902i = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var4.i9.get();
                cVarA.f60904k = (io.reactivex.processors.a) w1Var4.s8.get();
                return new in.swiggy.android.nux.onboarding.services.b(cVarA, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 13:
                GiftRevealFragment giftRevealFragment2 = (GiftRevealFragment) q0Var.f40175l;
                giftRevealFragment2.getClass();
                return giftRevealFragment2;
            case 14:
                in.swiggy.android.nux.loginsignup.giftreveal.a aVar4 = new in.swiggy.android.nux.loginsignup.giftreveal.a((GiftRevealFragment) q0Var.f40175l);
                return aVar4;
            case 15:
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                iFeatureFlags2.getClass();
                in.swiggy.android.nux.loginsignup.j jVarN = in.swiggy.android.feature.fingerprint.e.N(iFeatureFlags2);
                com.facebook.appevents.internal.e.i(jVarN);
                return jVarN;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object p() {
        s0 s0Var = (s0) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        switch (i2) {
            case 0:
                in.swiggy.android.dish.pdp.viewmodels.h hVar = new in.swiggy.android.dish.pdp.viewmodels.h();
                w1 w1Var2 = s0Var.f40250c;
                hVar.f43770k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                hVar.f43771l = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                hVar.f43772m = (SharedPreferences) w1Var2.f40459d.get();
                hVar.n = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                hVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                hVar.p = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
                hVar.q = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
                hVar.r = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) ((m3) s0Var.f40252e).o2.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((a2) s0Var.f40253f), dagger.internal.b.a((a2) s0Var.f40254g), dagger.internal.b.a((a2) s0Var.f40255h), dagger.internal.b.a((a2) s0Var.f40256i), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((a2) s0Var.f40257j), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
                hVar.y = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
                hVar.z = (IFeatureFlags) w1Var2.f40463h.get();
                hVar.A = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                hVar.B = (in.swiggy.android.apputils.f) w1Var2.H5.get();
                return hVar;
            case 1:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 2:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 3:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 4:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 5:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 6:
                return in.swiggy.android.launchApi.aggregated.b.f((MenuItemDetailsBottomSheetV4Fragment) s0Var.b, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object q() {
        x xVar = (x) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.locationhalfcard.a((LocationAddressHalfFragment) xVar.f40522d);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.locationhalfcard.pageviewmodels.c cVar = new in.swiggy.android.locationhalfcard.pageviewmodels.c((in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
        w1 w1Var2 = xVar.b;
        cVar.f55530f = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        cVar.f55531g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
        cVar.f55532h = (LocationManager) w1Var2.g1.get();
        cVar.f55533i = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        cVar.f55534j = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f55535k = (in.swiggy.android.repositories.saveablecontexts.g) w1Var2.m3.get();
        cVar.f55536l = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        cVar.f55537m = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        cVar.n = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
        cVar.o = (dagger.b) ((dagger.internal.c) xVar.f40524f).f27364a;
        cVar.p = (dagger.b) ((dagger.internal.c) xVar.f40525g).f27364a;
        cVar.q = (dagger.b) ((dagger.internal.c) xVar.f40526h).f27364a;
        cVar.r = (IFeatureFlags) w1Var2.f40463h.get();
        cVar.s = new in.swiggy.android.feature.address.d(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get());
        cVar.t = new in.swiggy.android.widget.compact.item.compose.factory.j((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get());
        dagger.internal.b.a(w1Var2.Z);
        cVar.D = dagger.internal.b.a(w1Var2.p1);
        return cVar;
    }

    private final Object r() {
        q qVar = (q) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return i9.l((fa) w1Var.r8.get());
            }
            if (i2 == 2) {
                return new in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a((MenuOutletSelectorFragment) qVar.f40162e);
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a aVar = new in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a((IFeatureFlags) w1Var.f40463h.get());
        w1 w1Var2 = qVar.b;
        IOldOutletSelectorApi iOldOutletSelectorApiI = w1Var2.I();
        IOutletSelectorApi iOutletSelectorApiJ = w1Var2.J();
        m3 m3Var = (m3) qVar.f40163f;
        aVar.f56635m = new in.swiggy.android.tejas.feature.menu.outletselector.a(iOldOutletSelectorApiI, iOutletSelectorApiJ, (in.swiggy.android.tejas.api.c) m3Var.h2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get(), (in.swiggy.android.tejas.commons.transformers.c) qVar.f40160c.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
        aVar.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        aVar.o = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        aVar.p = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        aVar.q = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        aVar.r = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
        aVar.s = (in.swiggy.grouporder.a) w1Var2.V1.get();
        return aVar;
    }

    private final Object s() {
        f0 f0Var = (f0) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) f0Var.f39572c);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) f0Var.f39574e.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
        w1 w1Var2 = f0Var.b;
        cVar.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        cVar.f50652k = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
        return cVar;
    }

    private final Object t() {
        q qVar = (q) this.f39306d;
        m3 m3Var = (m3) qVar.f40163f;
        w1 w1Var = qVar.b;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return "VOUCHER_HALF_CARD";
            }
            if (i2 == 2) {
                w1 w1Var2 = this.b;
                return in.swiggy.android.feature.suggester.fragment.a.m((in.swiggy.android.feature.web.a) w1Var2.e1.get(), (VoucherDetailCardFragment) qVar.f40162e, (in.swiggy.android.deeplink.c) w1Var2.j3.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get());
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.dovoucher.viewmodels.p pVar = new in.swiggy.android.dovoucher.viewmodels.p(new androidx.camera.camera2.internal.f2((in.swiggy.android.dovoucher.api.b) m3Var.e4.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get()), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 1)), new androidx.camera.camera2.internal.f2((in.swiggy.android.dovoucher.api.a) m3Var.f4.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get()), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 1)), (String) qVar.f40160c.get());
        pVar.f47552g = new in.swiggy.android.dovoucher.usecase.f();
        pVar.f47553h = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        pVar.D = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        pVar.E = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        pVar.F = new in.swiggy.android.doutils.viewmodels.a();
        pVar.G = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        pVar.H = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        pVar.I = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        pVar.J = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        in.swiggy.android.dovoucher.usecase.d dVarE = in.swiggy.android.discovery.utils.cache.k.e((in.swiggy.android.dovoucher.usecase.b) w1Var.Za.get());
        in.swiggy.android.discovery.utils.cache.e.Z(dVarE, new in.swiggy.android.dovoucher.usecase.f());
        pVar.K = dVarE;
        pVar.L = new in.swiggy.android.dovoucher.repositories.a((in.swiggy.android.dineout.api.c) w1Var.Xa.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
        return pVar;
    }

    private final Object u() {
        s0 s0Var = (s0) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        switch (i2) {
            case 0:
                in.swiggy.android.dish.pdp.viewmodels.h hVar = new in.swiggy.android.dish.pdp.viewmodels.h();
                w1 w1Var2 = s0Var.f40250c;
                hVar.f43770k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                hVar.f43771l = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                hVar.f43772m = (SharedPreferences) w1Var2.f40459d.get();
                hVar.n = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                hVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                hVar.p = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
                hVar.q = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
                hVar.r = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) ((z3) s0Var.f40252e).f40692h.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((a2) s0Var.f40253f), dagger.internal.b.a((a2) s0Var.f40254g), dagger.internal.b.a((a2) s0Var.f40255h), dagger.internal.b.a((a2) s0Var.f40256i), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((a2) s0Var.f40257j), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
                hVar.y = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
                hVar.z = (IFeatureFlags) w1Var2.f40463h.get();
                hVar.A = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                hVar.B = (in.swiggy.android.apputils.f) w1Var2.H5.get();
                return hVar;
            case 1:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 2:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 3:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 4:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 5:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 6:
                return in.swiggy.android.launchApi.aggregated.b.f((MenuItemDetailsBottomSheetV4Fragment) s0Var.b, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object v() {
        x xVar = (x) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.locationhalfcard.a((LocationAddressHalfFragment) xVar.f40522d);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.locationhalfcard.pageviewmodels.c cVar = new in.swiggy.android.locationhalfcard.pageviewmodels.c((in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
        w1 w1Var2 = xVar.b;
        cVar.f55530f = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        cVar.f55531g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
        cVar.f55532h = (LocationManager) w1Var2.g1.get();
        cVar.f55533i = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        cVar.f55534j = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f55535k = (in.swiggy.android.repositories.saveablecontexts.g) w1Var2.m3.get();
        cVar.f55536l = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        cVar.f55537m = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        cVar.n = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
        cVar.o = (dagger.b) ((dagger.internal.c) xVar.f40524f).f27364a;
        cVar.p = (dagger.b) ((dagger.internal.c) xVar.f40525g).f27364a;
        cVar.q = (dagger.b) ((dagger.internal.c) xVar.f40526h).f27364a;
        cVar.r = (IFeatureFlags) w1Var2.f40463h.get();
        cVar.s = new in.swiggy.android.feature.address.d(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get());
        cVar.t = new in.swiggy.android.widget.compact.item.compose.factory.j((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get());
        dagger.internal.b.a(w1Var2.Z);
        cVar.D = dagger.internal.b.a(w1Var2.p1);
        return cVar;
    }

    private final Object w() {
        f0 f0Var = (f0) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) f0Var.f39572c);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) f0Var.f39574e.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
        w1 w1Var2 = f0Var.b;
        cVar.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        cVar.f50652k = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
        return cVar;
    }

    private final Object x() {
        f0 f0Var = (f0) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) f0Var.f39572c;
            w1 w1Var = this.b;
            return in.swiggy.android.launchApi.aggregated.b.f(menuItemDetailsBottomSheetV4Fragment, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
        }
        in.swiggy.android.dish.pdp.viewmodels.h hVar = new in.swiggy.android.dish.pdp.viewmodels.h();
        w1 w1Var2 = f0Var.b;
        hVar.f43770k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        hVar.f43771l = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        hVar.f43772m = (SharedPreferences) w1Var2.f40459d.get();
        hVar.n = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        hVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        hVar.p = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
        hVar.q = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
        hVar.r = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        l6 l6Var = (l6) f0Var.f39573d;
        hVar.s = (in.swiggy.android.listingkit.interfaces.k) l6Var.u.get();
        dagger.a aVarA = dagger.internal.b.a(l6Var.y);
        dagger.a aVarA2 = dagger.internal.b.a(l6Var.z);
        dagger.a aVarA3 = dagger.internal.b.a(l6Var.A);
        dagger.a aVarA4 = dagger.internal.b.a(l6Var.B);
        w1 w1Var3 = l6Var.b;
        hVar.t = new in.swiggy.android.dish.badge.d(aVarA, aVarA2, aVarA3, aVarA4, dagger.internal.b.a(w1Var3.f40465j), dagger.internal.b.a(l6Var.C), dagger.internal.b.a(w1Var3.o9), dagger.internal.b.a(w1Var3.p9));
        hVar.y = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var3.f40463h.get());
        hVar.z = (IFeatureFlags) w1Var2.f40463h.get();
        hVar.A = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        hVar.B = (in.swiggy.android.apputils.f) w1Var2.H5.get();
        return hVar;
    }

    private final Object y() {
        q qVar = (q) this.f39306d;
        int i2 = this.f39305c;
        if (i2 != 0) {
            w1 w1Var = this.b;
            if (i2 == 1) {
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            }
            if (i2 == 2) {
                return in.swiggy.android.launchApi.aggregated.b.f((MenuItemDetailsBottomSheetV4Fragment) qVar.f40162e, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.dish.pdp.viewmodels.h hVar = new in.swiggy.android.dish.pdp.viewmodels.h();
        w1 w1Var2 = qVar.b;
        hVar.f43770k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        hVar.f43771l = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        hVar.f43772m = (SharedPreferences) w1Var2.f40459d.get();
        hVar.n = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        hVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        hVar.p = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
        hVar.q = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
        hVar.r = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        x5 x5Var = (x5) qVar.f40163f;
        hVar.s = (in.swiggy.android.listingkit.interfaces.k) x5Var.o.get();
        hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((a2) qVar.f40161d), dagger.internal.b.a(x5Var.s), dagger.internal.b.a(x5Var.w), dagger.internal.b.a(x5Var.t), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a(x5Var.v), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
        hVar.y = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) x5Var.b.f40463h.get());
        hVar.z = (IFeatureFlags) w1Var2.f40463h.get();
        hVar.A = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        hVar.B = (in.swiggy.android.apputils.f) w1Var2.H5.get();
        return hVar;
    }

    private final Object z() {
        l1 l1Var = (l1) this.f39306d;
        w1 w1Var = this.b;
        int i2 = this.f39305c;
        switch (i2) {
            case 0:
                in.swiggy.android.mvvm.viewmodels.o oVar = new in.swiggy.android.mvvm.viewmodels.o(dagger.internal.b.a((a2) l1Var.f39864j), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(w1Var.f40463h));
                w1 w1Var2 = l1Var.b;
                oVar.f58182g = dagger.internal.b.a(w1Var2.Z);
                oVar.f58183h = (in.swiggy.android.discovery.utils.cache.f) w1Var2.C8.get();
                dagger.internal.b.a(w1Var2.s7);
                oVar.f58184i = dagger.internal.b.a(w1Var2.N);
                oVar.f58185j = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                oVar.f58186k = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                oVar.f58187l = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                oVar.f58188m = (SharedPreferences) w1Var2.f40459d.get();
                oVar.n = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var2.p3.get();
                oVar.o = Optional.of(new RestaurantListLinkProcessor(w1Var2.f40457a, new RestaurantListLinkResolver()));
                oVar.p = Optional.of(w1Var2.p0());
                oVar.q = (in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a) w1Var2.D8.get();
                oVar.r = dagger.internal.b.a(w1Var2.A0);
                oVar.s = (in.swiggy.android.commons.ozone.a) w1Var2.M5.get();
                oVar.t = (in.swiggy.android.eventMigration.b) w1Var2.t8.get();
                oVar.u = (in.swiggy.android.tejas.feature.home.launchconfig.d) ((a2) l1Var.f39865k).get();
                oVar.v = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var2.l8.get();
                oVar.w = (in.swiggy.android.swiggylocation.base.a) w1Var2.f40468m.get();
                oVar.x = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                oVar.y = in.swiggy.android.config.e.m();
                return oVar;
            case 1:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a((a2) l1Var.f39862h), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a((a2) l1Var.f39863i));
            case 2:
                w1 w1Var3 = l1Var.b;
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(new in.swiggy.android.tejas.feature.discovery.pageskeleton.c(in.swiggy.android.launchApi.aggregated.b.k((Retrofit) w1Var3.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(l1Var.b(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(l1Var.b()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 3:
                return new in.swiggy.android.tejas.feature.listing.accessibility.transformers.a();
            case 4:
                return new DimensionTransformer();
            case 5:
                return new FontTransformer();
            case 6:
                return new in.swiggy.android.tejas.feature.home.transformers.e();
            case 7:
                return da.a((fa) w1Var.r8.get());
            case 8:
                return new in.swiggy.android.discovery.datamanager.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 9:
                return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) l1Var.b.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
            case 10:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        n1 n1Var;
        Object n1Var2;
        a3 a3Var;
        Object aVar;
        Object x1Var;
        int i2 = this.f39304a;
        int i3 = this.f39305c;
        w1 w1Var = this.b;
        Object obj = this.f39306d;
        int i4 = 3;
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    if (i3 == 1) {
                        return i9.j((fa) w1Var.r8.get());
                    }
                    if (i3 == 2) {
                        return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                f0 f0Var = (f0) obj;
                w1 w1Var2 = f0Var.b;
                in.swiggy.android.dogallery.viewmodel.d dVar = new in.swiggy.android.dogallery.viewmodel.d(new in.swiggy.android.dobookinglist.usecases.a(new androidx.camera.camera2.internal.f2((in.swiggy.android.donetwork.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var2.Z2.get(), in.swiggy.android.donetwork.api.a.class), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) ((dagger.internal.e) f0Var.f39573d).get()), (in.swiggy.android.tejas.api.c) f0Var.f39574e.get(), new in.swiggy.android.donetwork.transformers.b(), new in.swiggy.android.dodigitalmenu.transformers.c(2))));
                dVar.f47165m = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
                dVar.o = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
                dVar.p = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                dVar.q = dagger.internal.b.a(w1Var2.f40465j);
                dVar.r = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                return dVar;
            case 1:
                n nVar = (n) obj;
                switch (i3) {
                    case 0:
                        nVar.getClass();
                        com.google.common.collect.n0 n0VarA = ImmutableMap.a(91);
                        w1 w1Var3 = nVar.b;
                        n0VarA.b(MultiVariantItemImageHalfCard.class, w1Var3.I3);
                        n0VarA.b(ChatBubbleService.class, w1Var3.J3);
                        n0VarA.b(ForgotPasswordOTPActivityV2.class, w1Var3.K3);
                        n0VarA.b(LoginActivity.class, w1Var3.L3);
                        n0VarA.b(AddressActivityV5.class, w1Var3.M3);
                        n0VarA.b(SearchLocationActivityV3.class, w1Var3.N3);
                        n0VarA.b(RequestAddressActivity.class, w1Var3.O3);
                        n0VarA.b(AddressFormActivityV2.class, w1Var3.P3);
                        n0VarA.b(OrderDetailsActivity.class, w1Var3.Q3);
                        n0VarA.b(SignUpActivityV2.class, w1Var3.R3);
                        n0VarA.b(SettingsActivity.class, w1Var3.S3);
                        n0VarA.b(LoginLimitErrorActivity.class, w1Var3.T3);
                        n0VarA.b(WebviewActivity.class, w1Var3.U3);
                        n0VarA.b(MultiChatActivity.class, w1Var3.V3);
                        n0VarA.b(DeepLinkActivity.class, w1Var3.W3);
                        n0VarA.b(ForceUpdateActivity.class, w1Var3.X3);
                        n0VarA.b(FullScreenVideoActivityV2.class, w1Var3.Y3);
                        n0VarA.b(AccountContainerActivity.class, w1Var3.Z3);
                        n0VarA.b(DynamicWidgetFragment.class, w1Var3.a4);
                        n0VarA.b(IndividualItemsBottomSheet.class, w1Var3.b4);
                        n0VarA.b(SystemCheckActivity.class, w1Var3.c4);
                        n0VarA.b(SettingsUpdateActivity.class, w1Var3.d4);
                        n0VarA.b(AddressActivityV2.class, w1Var3.e4);
                        n0VarA.b(EditReceiverDetailsFragment.class, w1Var3.f4);
                        n0VarA.b(PrintActivity.class, w1Var3.g4);
                        n0VarA.b(PrintDocumentActivity.class, w1Var3.h4);
                        n0VarA.b(RatingSampleHalfCardFragment.class, w1Var3.i4);
                        n0VarA.b(LoginActivityV2.class, w1Var3.j4);
                        n0VarA.b(SearchOnReorderActivity.class, w1Var3.k4);
                        n0VarA.b(FiltersActivityV3.class, w1Var3.l4);
                        n0VarA.b(ReelsActivity.class, w1Var3.m4);
                        n0VarA.b(HomeActivity.class, w1Var3.n4);
                        n0VarA.b(ViewCartLynxActivity.class, w1Var3.o4);
                        n0VarA.b(TrackOrderActivity.class, w1Var3.p4);
                        n0VarA.b(CombinedInventoryActivity.class, w1Var3.q4);
                        n0VarA.b(DineoutScenesActivity.class, w1Var3.r4);
                        n0VarA.b(InstamartRatingActivity.class, w1Var3.s4);
                        n0VarA.b(RatingActivity.class, w1Var3.t4);
                        n0VarA.b(DashActivity.class, w1Var3.u4);
                        n0VarA.b(FullScreenVideoActivity.class, w1Var3.v4);
                        n0VarA.b(FullScreenPortraitVideoActivity.class, w1Var3.w4);
                        n0VarA.b(IMLauncherActivity.class, w1Var3.x4);
                        n0VarA.b(LandingCollectionListingActivity.class, w1Var3.y4);
                        n0VarA.b(CollectionActivity.class, w1Var3.z4);
                        n0VarA.b(IrctcActivity.class, w1Var3.A4);
                        n0VarA.b(LynxActivity.class, w1Var3.B4);
                        n0VarA.b(LynxActivityTransparent.class, w1Var3.C4);
                        n0VarA.b(SearchActivity.class, w1Var3.D4);
                        n0VarA.b(SeoDeeplinkCoordinatorActivity.class, w1Var3.E4);
                        n0VarA.b(InstamartProductDescriptionActivity.class, w1Var3.F4);
                        n0VarA.b(MenuV2Activity.class, w1Var3.G4);
                        n0VarA.b(SuggesterActivity.class, w1Var3.H4);
                        n0VarA.b(FileStorageListingActivity.class, w1Var3.I4);
                        n0VarA.b(ScratchCardsActivity.class, w1Var3.J4);
                        n0VarA.b(UserPhoneNumberConsentActivity.class, w1Var3.K4);
                        n0VarA.b(ThemeDropPopupDialog.class, w1Var3.L4);
                        n0VarA.b(FtuePopupDialog.class, w1Var3.M4);
                        n0VarA.b(ReferralActivity.class, w1Var3.N4);
                        n0VarA.b(ReferralXMLActivity.class, w1Var3.O4);
                        n0VarA.b(ReferralSearchActivity.class, w1Var3.P4);
                        n0VarA.b(LatLngCorrectionActivity.class, w1Var3.Q4);
                        n0VarA.b(BookingCardListActivity.class, w1Var3.R4);
                        n0VarA.b(ShoppingListActivity.class, w1Var3.S4);
                        n0VarA.b(QuickOverlayActivity.class, w1Var3.T4);
                        n0VarA.b(IMPdpActivity.class, w1Var3.U4);
                        n0VarA.b(DataShareActivity.class, w1Var3.V4);
                        n0VarA.b(MiniOverlayWrapperActivity.class, w1Var3.W4);
                        n0VarA.b(ShoppingListSearchActivity.class, w1Var3.X4);
                        n0VarA.b(ShoppingListV2Activity.class, w1Var3.Y4);
                        n0VarA.b(ImReelsActivity.class, w1Var3.Z4);
                        n0VarA.b(ImBlockingLoaderActivity.class, w1Var3.a5);
                        n0VarA.b(ComposeHostActivity.class, w1Var3.b5);
                        n0VarA.b(InstamartPrintComposeHostActivity.class, w1Var3.c5);
                        n0VarA.b(DineoutMenuActivity.class, w1Var3.d5);
                        n0VarA.b(DineoutGalleryActivity.class, w1Var3.e5);
                        n0VarA.b(ChatBotScreenActivity.class, w1Var3.f5);
                        n0VarA.b(PayBillDineoutActivity.class, w1Var3.g5);
                        n0VarA.b(DineoutRestaurantDetailActivity.class, w1Var3.h5);
                        n0VarA.b(EventsDetailActivity.class, w1Var3.i5);
                        n0VarA.b(ContactPickerActivity.class, w1Var3.j5);
                        n0VarA.b(DoDigitalMenuActivity.class, w1Var3.k5);
                        n0VarA.b(AppUpdateBroadcastReceiver.class, w1Var3.l5);
                        n0VarA.b(ChatNotificationReplyReceiver.class, w1Var3.m5);
                        n0VarA.b(MenuSharedReceiver.class, w1Var3.n5);
                        n0VarA.b(DineoutRestaurantDetailFragment.class, (a2) nVar.f40015i);
                        n0VarA.b(OutletTimingDialogFragment.class, (a2) nVar.f40016j);
                        n0VarA.b(VoucherDetailCardFragment.class, (a2) nVar.f40017k);
                        n0VarA.b(ActionButtonDialogFragment.class, (a2) nVar.f40018l);
                        n0VarA.b(DineoutOfferDetailsBottomSheetFragment.class, (a2) nVar.f40019m);
                        n0VarA.b(DineoutHalfCardDialogFragment.class, (a2) nVar.n);
                        n0VarA.b(TooltipHighlightFragment.class, (a2) nVar.o);
                        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
                    case 1:
                        n1Var = new n1(w1Var, nVar, 6);
                        return n1Var;
                    case 2:
                        n1Var2 = new n1(w1Var, nVar, i4);
                        return n1Var2;
                    case 3:
                        n1Var = new n1(w1Var, nVar, 5);
                        return n1Var;
                    case 4:
                        n1Var = new n1(w1Var, nVar, 0);
                        return n1Var;
                    case 5:
                        n1Var = new n1(w1Var, nVar, 2);
                        return n1Var;
                    case 6:
                        n1Var = new n1(w1Var, nVar, 1);
                        return n1Var;
                    case 7:
                        n1Var = new n1(w1Var, nVar, 4);
                        return n1Var;
                    case 8:
                        return Boolean.FALSE;
                    case 9:
                        return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
                    case 10:
                        return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) nVar.f40012f.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) nVar.f40013g.get());
                    case 11:
                        return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) nVar.f40011e.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
                    case 12:
                        return i9.e((AppCompatActivity) nVar.f40011e.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
                    case 13:
                        return new in.swiggy.android.menucommons.datamodel.h1();
                    case 14:
                        in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        w1 w1Var4 = nVar.b;
                        aVar2.o = dagger.internal.b.a(w1Var4.V2);
                        aVar2.p = (io.reactivex.processors.a) w1Var4.M.get();
                        n1Var2 = aVar2;
                        return n1Var2;
                    case 15:
                        return (in.swiggy.android.dovoucher.api.b) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.dovoucher.api.b.class);
                    case 16:
                        return (in.swiggy.android.dovoucher.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.dovoucher.api.a.class);
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
            case 2:
                return a();
            case 3:
                l lVar = (l) obj;
                w1 w1Var5 = lVar.b;
                switch (i3) {
                    case 0:
                        com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(85);
                        n0VarA2.b(MultiVariantItemImageHalfCard.class, w1Var5.I3);
                        n0VarA2.b(ChatBubbleService.class, w1Var5.J3);
                        n0VarA2.b(ForgotPasswordOTPActivityV2.class, w1Var5.K3);
                        n0VarA2.b(LoginActivity.class, w1Var5.L3);
                        n0VarA2.b(AddressActivityV5.class, w1Var5.M3);
                        n0VarA2.b(SearchLocationActivityV3.class, w1Var5.N3);
                        n0VarA2.b(RequestAddressActivity.class, w1Var5.O3);
                        n0VarA2.b(AddressFormActivityV2.class, w1Var5.P3);
                        n0VarA2.b(OrderDetailsActivity.class, w1Var5.Q3);
                        n0VarA2.b(SignUpActivityV2.class, w1Var5.R3);
                        n0VarA2.b(SettingsActivity.class, w1Var5.S3);
                        n0VarA2.b(LoginLimitErrorActivity.class, w1Var5.T3);
                        n0VarA2.b(WebviewActivity.class, w1Var5.U3);
                        n0VarA2.b(MultiChatActivity.class, w1Var5.V3);
                        n0VarA2.b(DeepLinkActivity.class, w1Var5.W3);
                        n0VarA2.b(ForceUpdateActivity.class, w1Var5.X3);
                        n0VarA2.b(FullScreenVideoActivityV2.class, w1Var5.Y3);
                        n0VarA2.b(AccountContainerActivity.class, w1Var5.Z3);
                        n0VarA2.b(DynamicWidgetFragment.class, w1Var5.a4);
                        n0VarA2.b(IndividualItemsBottomSheet.class, w1Var5.b4);
                        n0VarA2.b(SystemCheckActivity.class, w1Var5.c4);
                        n0VarA2.b(SettingsUpdateActivity.class, w1Var5.d4);
                        n0VarA2.b(AddressActivityV2.class, w1Var5.e4);
                        n0VarA2.b(EditReceiverDetailsFragment.class, w1Var5.f4);
                        n0VarA2.b(PrintActivity.class, w1Var5.g4);
                        n0VarA2.b(PrintDocumentActivity.class, w1Var5.h4);
                        n0VarA2.b(RatingSampleHalfCardFragment.class, w1Var5.i4);
                        n0VarA2.b(LoginActivityV2.class, w1Var5.j4);
                        n0VarA2.b(SearchOnReorderActivity.class, w1Var5.k4);
                        n0VarA2.b(FiltersActivityV3.class, w1Var5.l4);
                        n0VarA2.b(ReelsActivity.class, w1Var5.m4);
                        n0VarA2.b(HomeActivity.class, w1Var5.n4);
                        n0VarA2.b(ViewCartLynxActivity.class, w1Var5.o4);
                        n0VarA2.b(TrackOrderActivity.class, w1Var5.p4);
                        n0VarA2.b(CombinedInventoryActivity.class, w1Var5.q4);
                        n0VarA2.b(DineoutScenesActivity.class, w1Var5.r4);
                        n0VarA2.b(InstamartRatingActivity.class, w1Var5.s4);
                        n0VarA2.b(RatingActivity.class, w1Var5.t4);
                        n0VarA2.b(DashActivity.class, w1Var5.u4);
                        n0VarA2.b(FullScreenVideoActivity.class, w1Var5.v4);
                        n0VarA2.b(FullScreenPortraitVideoActivity.class, w1Var5.w4);
                        n0VarA2.b(IMLauncherActivity.class, w1Var5.x4);
                        n0VarA2.b(LandingCollectionListingActivity.class, w1Var5.y4);
                        n0VarA2.b(CollectionActivity.class, w1Var5.z4);
                        n0VarA2.b(IrctcActivity.class, w1Var5.A4);
                        n0VarA2.b(LynxActivity.class, w1Var5.B4);
                        n0VarA2.b(LynxActivityTransparent.class, w1Var5.C4);
                        n0VarA2.b(SearchActivity.class, w1Var5.D4);
                        n0VarA2.b(SeoDeeplinkCoordinatorActivity.class, w1Var5.E4);
                        n0VarA2.b(InstamartProductDescriptionActivity.class, w1Var5.F4);
                        n0VarA2.b(MenuV2Activity.class, w1Var5.G4);
                        n0VarA2.b(SuggesterActivity.class, w1Var5.H4);
                        n0VarA2.b(FileStorageListingActivity.class, w1Var5.I4);
                        n0VarA2.b(ScratchCardsActivity.class, w1Var5.J4);
                        n0VarA2.b(UserPhoneNumberConsentActivity.class, w1Var5.K4);
                        n0VarA2.b(ThemeDropPopupDialog.class, w1Var5.L4);
                        n0VarA2.b(FtuePopupDialog.class, w1Var5.M4);
                        n0VarA2.b(ReferralActivity.class, w1Var5.N4);
                        n0VarA2.b(ReferralXMLActivity.class, w1Var5.O4);
                        n0VarA2.b(ReferralSearchActivity.class, w1Var5.P4);
                        n0VarA2.b(LatLngCorrectionActivity.class, w1Var5.Q4);
                        n0VarA2.b(BookingCardListActivity.class, w1Var5.R4);
                        n0VarA2.b(ShoppingListActivity.class, w1Var5.S4);
                        n0VarA2.b(QuickOverlayActivity.class, w1Var5.T4);
                        n0VarA2.b(IMPdpActivity.class, w1Var5.U4);
                        n0VarA2.b(DataShareActivity.class, w1Var5.V4);
                        n0VarA2.b(MiniOverlayWrapperActivity.class, w1Var5.W4);
                        n0VarA2.b(ShoppingListSearchActivity.class, w1Var5.X4);
                        n0VarA2.b(ShoppingListV2Activity.class, w1Var5.Y4);
                        n0VarA2.b(ImReelsActivity.class, w1Var5.Z4);
                        n0VarA2.b(ImBlockingLoaderActivity.class, w1Var5.a5);
                        n0VarA2.b(ComposeHostActivity.class, w1Var5.b5);
                        n0VarA2.b(InstamartPrintComposeHostActivity.class, w1Var5.c5);
                        n0VarA2.b(DineoutMenuActivity.class, w1Var5.d5);
                        n0VarA2.b(DineoutGalleryActivity.class, w1Var5.e5);
                        n0VarA2.b(ChatBotScreenActivity.class, w1Var5.f5);
                        n0VarA2.b(PayBillDineoutActivity.class, w1Var5.g5);
                        n0VarA2.b(DineoutRestaurantDetailActivity.class, w1Var5.h5);
                        n0VarA2.b(EventsDetailActivity.class, w1Var5.i5);
                        n0VarA2.b(ContactPickerActivity.class, w1Var5.j5);
                        n0VarA2.b(DoDigitalMenuActivity.class, w1Var5.k5);
                        n0VarA2.b(AppUpdateBroadcastReceiver.class, w1Var5.l5);
                        n0VarA2.b(ChatNotificationReplyReceiver.class, w1Var5.m5);
                        n0VarA2.b(MenuSharedReceiver.class, w1Var5.n5);
                        n0VarA2.b(LynxFragment.class, (a2) lVar.f39850e);
                        return new dagger.android.c(n0VarA2.a(), ImmutableMap.k());
                    case 1:
                        return new m(w1Var, lVar, 12);
                    case 2:
                        in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar3 = new in.swiggy.android.mvvm.viewmodels.dynamicWidget.a();
                        aVar3.p = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                        aVar3.q = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var5.c8.get();
                        aVar3.r = (in.swiggy.android.cappingsdk.b) w1Var5.U7.get();
                        aVar3.s = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                        return aVar3;
                    case 3:
                        in.swiggy.android.navigation.a aVar4 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        aVar4.o = dagger.internal.b.a(w1Var5.V2);
                        aVar4.p = (io.reactivex.processors.a) w1Var5.M.get();
                        return aVar4;
                    case 4:
                        return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
                    case 5:
                        return in.swiggy.android.dagger.appanalytics.b.e((in.swiggy.android.navigation.a) lVar.f39848c.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
                    case 6:
                        return in.swiggy.android.dagger.appanalytics.b.l((in.swiggy.android.navigation.a) lVar.f39848c.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
                    case 7:
                        return in.swiggy.android.dagger.gifting.a.i((in.swiggy.android.navigation.a) lVar.f39848c.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
            case 4:
                return b();
            case 5:
                return c();
            case 6:
                return d();
            case 7:
                return e();
            case 8:
                return f();
            case 9:
                return g();
            case 10:
                return h();
            case 11:
                return i();
            case 12:
                return j();
            case 13:
                return k();
            case 14:
                return l();
            case 15:
                return m();
            case 16:
                return n();
            case 17:
                return o();
            case 18:
                return p();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return q();
            case 20:
                return r();
            case 21:
                return s();
            case 22:
                return t();
            case 23:
                return u();
            case 24:
                return v();
            case 25:
                return w();
            case 26:
                return x();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return y();
            case 28:
                return z();
            default:
                s3 s3Var = (s3) obj;
                switch (i3) {
                    case 0:
                        s3Var.getClass();
                        com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(92);
                        w1 w1Var6 = s3Var.b;
                        n0VarA3.b(MultiVariantItemImageHalfCard.class, w1Var6.I3);
                        n0VarA3.b(ChatBubbleService.class, w1Var6.J3);
                        n0VarA3.b(ForgotPasswordOTPActivityV2.class, w1Var6.K3);
                        n0VarA3.b(LoginActivity.class, w1Var6.L3);
                        n0VarA3.b(AddressActivityV5.class, w1Var6.M3);
                        n0VarA3.b(SearchLocationActivityV3.class, w1Var6.N3);
                        n0VarA3.b(RequestAddressActivity.class, w1Var6.O3);
                        n0VarA3.b(AddressFormActivityV2.class, w1Var6.P3);
                        n0VarA3.b(OrderDetailsActivity.class, w1Var6.Q3);
                        n0VarA3.b(SignUpActivityV2.class, w1Var6.R3);
                        n0VarA3.b(SettingsActivity.class, w1Var6.S3);
                        n0VarA3.b(LoginLimitErrorActivity.class, w1Var6.T3);
                        n0VarA3.b(WebviewActivity.class, w1Var6.U3);
                        n0VarA3.b(MultiChatActivity.class, w1Var6.V3);
                        n0VarA3.b(DeepLinkActivity.class, w1Var6.W3);
                        n0VarA3.b(ForceUpdateActivity.class, w1Var6.X3);
                        n0VarA3.b(FullScreenVideoActivityV2.class, w1Var6.Y3);
                        n0VarA3.b(AccountContainerActivity.class, w1Var6.Z3);
                        n0VarA3.b(DynamicWidgetFragment.class, w1Var6.a4);
                        n0VarA3.b(IndividualItemsBottomSheet.class, w1Var6.b4);
                        n0VarA3.b(SystemCheckActivity.class, w1Var6.c4);
                        n0VarA3.b(SettingsUpdateActivity.class, w1Var6.d4);
                        n0VarA3.b(AddressActivityV2.class, w1Var6.e4);
                        n0VarA3.b(EditReceiverDetailsFragment.class, w1Var6.f4);
                        n0VarA3.b(PrintActivity.class, w1Var6.g4);
                        n0VarA3.b(PrintDocumentActivity.class, w1Var6.h4);
                        n0VarA3.b(RatingSampleHalfCardFragment.class, w1Var6.i4);
                        n0VarA3.b(LoginActivityV2.class, w1Var6.j4);
                        n0VarA3.b(SearchOnReorderActivity.class, w1Var6.k4);
                        n0VarA3.b(FiltersActivityV3.class, w1Var6.l4);
                        n0VarA3.b(ReelsActivity.class, w1Var6.m4);
                        n0VarA3.b(HomeActivity.class, w1Var6.n4);
                        n0VarA3.b(ViewCartLynxActivity.class, w1Var6.o4);
                        n0VarA3.b(TrackOrderActivity.class, w1Var6.p4);
                        n0VarA3.b(CombinedInventoryActivity.class, w1Var6.q4);
                        n0VarA3.b(DineoutScenesActivity.class, w1Var6.r4);
                        n0VarA3.b(InstamartRatingActivity.class, w1Var6.s4);
                        n0VarA3.b(RatingActivity.class, w1Var6.t4);
                        n0VarA3.b(DashActivity.class, w1Var6.u4);
                        n0VarA3.b(FullScreenVideoActivity.class, w1Var6.v4);
                        n0VarA3.b(FullScreenPortraitVideoActivity.class, w1Var6.w4);
                        n0VarA3.b(IMLauncherActivity.class, w1Var6.x4);
                        n0VarA3.b(LandingCollectionListingActivity.class, w1Var6.y4);
                        n0VarA3.b(CollectionActivity.class, w1Var6.z4);
                        n0VarA3.b(IrctcActivity.class, w1Var6.A4);
                        n0VarA3.b(LynxActivity.class, w1Var6.B4);
                        n0VarA3.b(LynxActivityTransparent.class, w1Var6.C4);
                        n0VarA3.b(SearchActivity.class, w1Var6.D4);
                        n0VarA3.b(SeoDeeplinkCoordinatorActivity.class, w1Var6.E4);
                        n0VarA3.b(InstamartProductDescriptionActivity.class, w1Var6.F4);
                        n0VarA3.b(MenuV2Activity.class, w1Var6.G4);
                        n0VarA3.b(SuggesterActivity.class, w1Var6.H4);
                        n0VarA3.b(FileStorageListingActivity.class, w1Var6.I4);
                        n0VarA3.b(ScratchCardsActivity.class, w1Var6.J4);
                        n0VarA3.b(UserPhoneNumberConsentActivity.class, w1Var6.K4);
                        n0VarA3.b(ThemeDropPopupDialog.class, w1Var6.L4);
                        n0VarA3.b(FtuePopupDialog.class, w1Var6.M4);
                        n0VarA3.b(ReferralActivity.class, w1Var6.N4);
                        n0VarA3.b(ReferralXMLActivity.class, w1Var6.O4);
                        n0VarA3.b(ReferralSearchActivity.class, w1Var6.P4);
                        n0VarA3.b(LatLngCorrectionActivity.class, w1Var6.Q4);
                        n0VarA3.b(BookingCardListActivity.class, w1Var6.R4);
                        n0VarA3.b(ShoppingListActivity.class, w1Var6.S4);
                        n0VarA3.b(QuickOverlayActivity.class, w1Var6.T4);
                        n0VarA3.b(IMPdpActivity.class, w1Var6.U4);
                        n0VarA3.b(DataShareActivity.class, w1Var6.V4);
                        n0VarA3.b(MiniOverlayWrapperActivity.class, w1Var6.W4);
                        n0VarA3.b(ShoppingListSearchActivity.class, w1Var6.X4);
                        n0VarA3.b(ShoppingListV2Activity.class, w1Var6.Y4);
                        n0VarA3.b(ImReelsActivity.class, w1Var6.Z4);
                        n0VarA3.b(ImBlockingLoaderActivity.class, w1Var6.a5);
                        n0VarA3.b(ComposeHostActivity.class, w1Var6.b5);
                        n0VarA3.b(InstamartPrintComposeHostActivity.class, w1Var6.c5);
                        n0VarA3.b(DineoutMenuActivity.class, w1Var6.d5);
                        n0VarA3.b(DineoutGalleryActivity.class, w1Var6.e5);
                        n0VarA3.b(ChatBotScreenActivity.class, w1Var6.f5);
                        n0VarA3.b(PayBillDineoutActivity.class, w1Var6.g5);
                        n0VarA3.b(DineoutRestaurantDetailActivity.class, w1Var6.h5);
                        n0VarA3.b(EventsDetailActivity.class, w1Var6.i5);
                        n0VarA3.b(ContactPickerActivity.class, w1Var6.j5);
                        n0VarA3.b(DoDigitalMenuActivity.class, w1Var6.k5);
                        n0VarA3.b(AppUpdateBroadcastReceiver.class, w1Var6.l5);
                        n0VarA3.b(ChatNotificationReplyReceiver.class, w1Var6.m5);
                        n0VarA3.b(MenuSharedReceiver.class, w1Var6.n5);
                        n0VarA3.b(InstamartVariantSelectionFragment.class, s3Var.f40273c);
                        n0VarA3.b(ImFullScreenPreviewFragment.class, s3Var.f40274d);
                        n0VarA3.b(CouponLessOfferSuccessFragment.class, s3Var.f40275e);
                        n0VarA3.b(ItemQuantityHalfCardBottomSheet.class, s3Var.f40276f);
                        n0VarA3.b(IMPdpFragment.class, s3Var.f40277g);
                        n0VarA3.b(GridMarkerBottomSheet.class, s3Var.f40278h);
                        n0VarA3.b(GiftCardCustomizationHybridFragment.class, s3Var.f40279i);
                        n0VarA3.b(SplitPageOverlayFragment.class, s3Var.f40280j);
                        return new dagger.android.c(n0VarA3.a(), ImmutableMap.k());
                    case 1:
                        a3Var = new a3(w1Var, s3Var, 1);
                        return a3Var;
                    case 2:
                        x1Var = new x1(w1Var, s3Var, i4);
                        return x1Var;
                    case 3:
                        a3Var = new a3(w1Var, s3Var, 2);
                        return a3Var;
                    case 4:
                        a3Var = new a3(w1Var, s3Var, 4);
                        return a3Var;
                    case 5:
                        a3Var = new a3(w1Var, s3Var, 6);
                        return a3Var;
                    case 6:
                        x1Var = new a3(w1Var, s3Var, i4);
                        return x1Var;
                    case 7:
                        a3Var = new a3(w1Var, s3Var, 0);
                        return a3Var;
                    case 8:
                        a3Var = new a3(w1Var, s3Var, 5);
                        return a3Var;
                    case 9:
                        return new in.swiggy.android.imPdp.viewmodels.a();
                    case 10:
                        return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                    case 11:
                        com.moengage.core.internal.repository.e eVar = s3Var.f40272a;
                        return new in.swiggy.android.commonsui.rv.b();
                    case 12:
                        com.moengage.core.internal.repository.e eVar2 = s3Var.f40272a;
                        return new in.swiggy.android.commonsui.rv.c();
                    case 13:
                        s3Var.getClass();
                        x1Var = new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.p(new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.IM_PDP, kotlin.collections.a0.j(new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.imPdp.n.im_pdp_item_layout_v2, new in.swiggy.android.commonsui.model.a(0, 1)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.instamart_widgets.f.table_layout, new in.swiggy.android.commonsui.model.a(0, 1)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.instamart_widgets.f.table_row_item, new in.swiggy.android.commonsui.model.a(0, 3)), new in.swiggy.android.gridsectionfactory.di.prefetch.a(in.swiggy.android.instamart_widgets.f.description_text, new in.swiggy.android.commonsui.model.a(0, 3)))))), in.swiggy.android.config.e.c((Application) s3Var.b.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
                        return x1Var;
                    case 14:
                        in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) s3Var.r.get();
                        pVar.getClass();
                        aVar = new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
                        return aVar;
                    case 15:
                        in.swiggy.android.feature.web.a aVar5 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                        AppCompatActivity appCompatActivity = (AppCompatActivity) s3Var.q.get();
                        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        aVar5.getClass();
                        appCompatActivity.getClass();
                        cVar.getClass();
                        sharedPreferences.getClass();
                        x1Var = new in.swiggy.android.fragmentservices.interfaces.a(aVar5, appCompatActivity, cVar, sharedPreferences, "IMPdpActivity", null, null, 96);
                        return x1Var;
                    case 16:
                        return new in.swiggy.android.instamart_overlay_kit.data.a();
                    case 17:
                        return Boolean.FALSE;
                    case 18:
                        return new in.swiggy.android.dish.impl.a();
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    case 22:
                    case 26:
                        return null;
                    case 20:
                        return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
                    case 21:
                        dagger.a aVarA = dagger.internal.b.a(w1Var.N);
                        aVarA.getClass();
                        aVar = new in.swiggy.android.itemcollection.quicks.analytics.a("store-item-view-instamart", aVarA, "-");
                        return aVar;
                    case 23:
                        return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) s3Var.A.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) s3Var.B.get());
                    case 24:
                        return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) s3Var.q.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
                    case 25:
                        return i9.e((AppCompatActivity) s3Var.q.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        in.swiggy.android.navigation.a aVar6 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        w1 w1Var7 = s3Var.b;
                        aVar6.o = dagger.internal.b.a(w1Var7.V2);
                        aVar6.p = (io.reactivex.processors.a) w1Var7.M.get();
                        x1Var = aVar6;
                        return x1Var;
                    case 28:
                        return new in.swiggy.android.menucommons.datamodel.h1();
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
        }
    }
}
