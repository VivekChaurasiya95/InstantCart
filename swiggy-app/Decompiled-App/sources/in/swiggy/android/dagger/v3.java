package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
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
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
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
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.chatbubble.v2.ui.MultiChatV2BottomSheetFragment;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.datasharing.DataShareActivity;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoActivity;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.feature.search.srp.improductdescription.InstamartProductDescriptionFragment;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.MiniMxnFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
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
import in.swiggy.android.nux.login.LoginFragment;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.loginsignup.notificationpermission.fragment.NotificationPermissionFragment;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;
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
import in.swiggy.android.tejas.feature.giftreveal.postsignup.IGiftRevealPostSignupApi;
import in.swiggy.android.tejas.feature.giftreveal.reward.IGiftRevealRewardApi;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.IMenuItemCollection;
import in.swiggy.android.tejas.feature.menu.outletselector.IOldOutletSelectorApi;
import in.swiggy.android.tejas.feature.menu.outletselector.IOutletSelectorApi;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import java.util.Optional;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class v3 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40425a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f40427d;

    public /* synthetic */ v3(w1 w1Var, dagger.android.b bVar, int i2, int i3) {
        this.f40425a = i3;
        this.b = w1Var;
        this.f40427d = bVar;
        this.f40426c = i2;
    }

    private final Object a() {
        z3 z3Var = (z3) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        switch (i2) {
            case 0:
                z3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(95);
                w1 w1Var2 = z3Var.f40687c;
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
                n0VarA.b(IrctcFragment.class, (v3) z3Var.z);
                n0VarA.b(VoiceSearchHalfCardFragment.class, (v3) z3Var.A);
                n0VarA.b(LocationAddressHalfFragment.class, (v3) z3Var.B);
                n0VarA.b(V2CustomizationHalfFragment.class, (v3) z3Var.C);
                n0VarA.b(SingleStepCustomizationFragment.class, (v3) z3Var.D);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, (v3) z3Var.E);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, (v3) z3Var.F);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, (v3) z3Var.G);
                n0VarA.b(ComboCustomisationBottomSheet.class, (v3) z3Var.H);
                n0VarA.b(CalendarBottomSheetFragment.class, (v3) z3Var.I);
                n0VarA.b(VegPopupSelectionFragment.class, (v3) z3Var.J);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new n3(w1Var, z3Var, 10);
            case 2:
                return new n3(w1Var, z3Var, 8);
            case 3:
                return new n3(w1Var, z3Var, 5);
            case 4:
                return new n3(w1Var, z3Var, 2);
            case 5:
                return new n3(w1Var, z3Var, 7);
            case 6:
                return new n3(w1Var, z3Var, 4);
            case 7:
                return new n3(w1Var, z3Var, 3);
            case 8:
                return new n3(w1Var, z3Var, 6);
            case 9:
                return new n3(w1Var, z3Var, 1);
            case 10:
                return new n3(w1Var, z3Var, 0);
            case 11:
                return new n3(w1Var, z3Var, 9);
            case 12:
                com.moengage.core.internal.repository.e eVar = z3Var.b;
                return new in.swiggy.android.commonsui.rv.b();
            case 13:
                com.moengage.core.internal.repository.e eVar2 = z3Var.b;
                return new in.swiggy.android.commonsui.rv.c();
            case 14:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get());
            case 15:
                return new in.swiggy.android.discovery.navigation.b();
            case 16:
                return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) z3Var.f40694j.get());
            case 17:
                return g.b((AppCompatActivity) z3Var.f40693i.get());
            case 18:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) z3Var.f40693i.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) z3Var.f40696l.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) z3Var.f40695k.get());
                w1 w1Var3 = z3Var.f40687c;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var3.X1.get();
                gVar.q = w1Var3.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var3.w3.get();
                return gVar;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                IrctcActivity irctcActivity = (IrctcActivity) z3Var.y;
                irctcActivity.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(irctcActivity);
            case 20:
                return Boolean.FALSE;
            case 21:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) z3Var.o.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) z3Var.p.get());
            case 22:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) z3Var.f40693i.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 23:
                return i9.e((AppCompatActivity) z3Var.f40693i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 24:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 25:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.d((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 26:
                return new in.swiggy.android.splashcommon.b(dagger.internal.b.a(w1Var.s));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.discovery.backToTop.b((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 28:
                return in.swiggy.android.dagger.appanalytics.b.j((AppCompatActivity) z3Var.f40693i.get(), (in.swiggy.android.giftingCart.d) z3Var.q.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) z3Var.f40689e.f27364a);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object b() {
        s0 s0Var = (s0) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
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
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((v3) s0Var.f40253f), dagger.internal.b.a((v3) s0Var.f40254g), dagger.internal.b.a((v3) s0Var.f40255h), dagger.internal.b.a((v3) s0Var.f40256i), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((v3) s0Var.f40257j), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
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

    private final Object c() {
        x xVar = (x) this.f40427d;
        int i2 = this.f40426c;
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

    private final Object d() {
        z3 z3Var = (z3) this.f40427d;
        int i2 = 2;
        w1 w1Var = this.b;
        int i3 = this.f40426c;
        switch (i3) {
            case 0:
                z3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(96);
                w1 w1Var2 = z3Var.f40687c;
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
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, (v3) z3Var.z);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, (v3) z3Var.A);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, (v3) z3Var.B);
                n0VarA.b(LandingCollectionFragment.class, (v3) z3Var.C);
                n0VarA.b(LocationAddressHalfFragment.class, (v3) z3Var.D);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, (v3) z3Var.E);
                n0VarA.b(OfferInfoPopupFragment.class, (v3) z3Var.F);
                n0VarA.b(V2CustomizationHalfFragment.class, (v3) z3Var.G);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, (v3) z3Var.H);
                n0VarA.b(SingleStepCustomizationFragment.class, (v3) z3Var.I);
                n0VarA.b(ComboCustomisationBottomSheet.class, (v3) z3Var.J);
                n0VarA.b(CalendarBottomSheetFragment.class, (v3) z3Var.K);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new c4(w1Var, z3Var, 10);
            case 2:
                return new c4(w1Var, z3Var, 8);
            case 3:
                return new c4(w1Var, z3Var, 9);
            case 4:
                return new c4(w1Var, z3Var, 5);
            case 5:
                return new c4(w1Var, z3Var, 4);
            case 6:
                return new c4(w1Var, z3Var, 3);
            case 7:
                return new i0(w1Var, z3Var, i2);
            case 8:
                return new c4(w1Var, z3Var, i2);
            case 9:
                return new c4(w1Var, z3Var, 6);
            case 10:
                return new c4(w1Var, z3Var, 7);
            case 11:
                return new c4(w1Var, z3Var, 1);
            case 12:
                return new c4(w1Var, z3Var, 0);
            case 13:
                com.moengage.core.internal.repository.e eVar = z3Var.b;
                return new in.swiggy.android.commonsui.rv.b();
            case 14:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get());
            case 15:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) z3Var.f40690f.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                mVar.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, mVar.a0(), cVar, sharedPreferences, "Home", null, null, 96);
            case 16:
                return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) z3Var.f40694j.get());
            case 17:
                return g.b((AppCompatActivity) z3Var.f40693i.get());
            case 18:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) z3Var.f40693i.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) z3Var.f40696l.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) z3Var.f40695k.get());
                w1 w1Var3 = z3Var.f40687c;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var3.X1.get();
                gVar.q = w1Var3.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var3.w3.get();
                return gVar;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                LandingCollectionListingActivity landingCollectionListingActivity = (LandingCollectionListingActivity) z3Var.y;
                landingCollectionListingActivity.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(landingCollectionListingActivity);
            case 20:
                return Boolean.FALSE;
            case 21:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) z3Var.o.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) z3Var.p.get());
            case 22:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) z3Var.f40693i.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 23:
                return i9.e((AppCompatActivity) z3Var.f40693i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 24:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 25:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.d((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 26:
                return new in.swiggy.android.splashcommon.b(dagger.internal.b.a(w1Var.s));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var4 = z3Var.f40687c;
                aVar2.o = dagger.internal.b.a(w1Var4.V2);
                aVar2.p = (io.reactivex.processors.a) w1Var4.M.get();
                return aVar2;
            default:
                defpackage.e.d(i3);
                return null;
        }
    }

    private final Object e() {
        a0 a0Var = (a0) this.f40427d;
        w1 w1Var = (w1) a0Var.f39299c;
        w1 w1Var2 = this.b;
        int i2 = this.f40426c;
        if (i2 == 0) {
            return new in.swiggy.android.feature.address.smartNudges.latLngCorrection.i(new in.swiggy.android.tejas.feature.address.v2.usecase.c(w1Var.d()), (in.swiggy.android.tejas.feature.address.v2.usecase.g) w1Var2.x5.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), w1Var2.C0(), new in.swiggy.android.feature.address.d((in.swiggy.android.swiggylocation.location.b) a0Var.f39300d.get(), (LocationManager) w1Var.g1.get()), (IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get());
        }
        if (i2 != 1) {
            defpackage.e.d(i2);
            return null;
        }
        LatLngCorrectionActivity latLngCorrectionActivity = (LatLngCorrectionActivity) a0Var.b;
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
        latLngCorrectionActivity.getClass();
        sharedPreferences.getClass();
        return new in.swiggy.android.swiggylocation.location.b(latLngCorrectionActivity, sharedPreferences);
    }

    private final Object f() {
        l lVar = (l) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        switch (i2) {
            case 0:
                lVar.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
                w1 w1Var2 = lVar.b;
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
                n0VarA.b(LoginFragment.class, (v3) lVar.f39850e);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new m(w1Var, lVar, 13);
            case 2:
                return new in.swiggy.android.tejas.feature.referee.b(new in.swiggy.android.tejas.feature.referee.repository.c(g.c((Retrofit) lVar.b.G3.get())));
            case 3:
                Retrofit retrofit = (Retrofit) lVar.b.G3.get();
                in.swiggy.android.tejas.feature.giftreveal.reward.b.Companion.getClass();
                retrofit.getClass();
                IGiftRevealRewardApi iGiftRevealRewardApi = (IGiftRevealRewardApi) retrofit.create(IGiftRevealRewardApi.class);
                com.facebook.appevents.internal.e.i(iGiftRevealRewardApi);
                return new in.swiggy.android.tejas.feature.giftreveal.b(new in.swiggy.android.tejas.feature.giftreveal.reward.c(iGiftRevealRewardApi));
            case 4:
                Retrofit retrofit3 = (Retrofit) lVar.b.k2.get();
                in.swiggy.android.tejas.feature.giftreveal.postsignup.b.Companion.getClass();
                retrofit3.getClass();
                IGiftRevealPostSignupApi iGiftRevealPostSignupApi = (IGiftRevealPostSignupApi) retrofit3.create(IGiftRevealPostSignupApi.class);
                com.facebook.appevents.internal.e.i(iGiftRevealPostSignupApi);
                return new in.swiggy.android.tejas.feature.giftreveal.a(new in.swiggy.android.tejas.feature.giftreveal.postsignup.c(iGiftRevealPostSignupApi));
            case 5:
                return new in.swiggy.android.tejas.feature.listing.accessibility.transformers.a();
            case 6:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 7:
                return g.f((fa) w1Var.r8.get());
            case 8:
                return new in.swiggy.android.commonapp.providers.b((in.swiggy.android.systemcheck.b) w1Var.C1.get());
            case 9:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                com.moengage.core.internal.repository.e eVar = new com.moengage.core.internal.repository.e();
                w1 w1Var3 = lVar.b;
                in.swiggy.android.feature.rating.b bVar = new in.swiggy.android.feature.rating.b((SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.commoninterfaces.a) w1Var3.f40458c.get());
                bVar.b = (in.swiggy.android.differentialapps.b) w1Var3.s.get();
                in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a(aVar, eVar, bVar, (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var4 = lVar.b;
                aVar2.o = dagger.internal.b.a(w1Var4.V2);
                aVar2.p = (io.reactivex.processors.a) w1Var4.M.get();
                return aVar2;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object g() {
        x xVar = (x) this.f40427d;
        LoginFragment loginFragment = (LoginFragment) xVar.f40522d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        if (i2 != 0) {
            if (i2 == 1) {
                dagger.b bVar = (dagger.b) ((dagger.internal.c) xVar.f40525g).f27364a;
                loginFragment.getClass();
                bVar.getClass();
                LoginSignupServices loginSignupServices = new LoginSignupServices(loginFragment);
                bVar.injectMembers(loginSignupServices);
                return loginSignupServices;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) ((l) xVar.f40523e).b.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
                }
                defpackage.e.d(i2);
                return null;
            }
            in.swiggy.android.tejas.network.b bVar2 = (in.swiggy.android.tejas.network.b) w1Var.f6.get();
            loginFragment.getClass();
            bVar2.getClass();
            return new in.swiggy.android.networkutils.c(loginFragment, bVar2);
        }
        in.swiggy.android.nux.login.f fVar = new in.swiggy.android.nux.login.f((LoginSignupServices) xVar.f40521c.get(), (in.swiggy.android.tejas.apiServices.f) xVar.f40524f.get(), (in.swiggy.android.commoninterfaces.l) w1Var.e1.get(), (in.swiggy.android.tejas.feature.home.launchconfig.d) ((v3) xVar.f40526h).get(), (in.swiggy.android.feature.fingerprint.bureau.a) w1Var.l8.get(), w1Var.v(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (IFeatureFlags) w1Var.f40463h.get());
        w1 w1Var2 = xVar.b;
        fVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
        w1Var2.B();
        fVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get();
        fVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var2.I5.get();
        fVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        fVar.f30503k = (SharedPreferences) w1Var2.f40459d.get();
        fVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        fVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        fVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        fVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        fVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        fVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        fVar.r = (in.swiggy.android.analytics.impl.a) w1Var2.Q.get();
        fVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
        fVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var2.u5.get();
        return fVar;
    }

    private final Object h() {
        y3 y3Var = (y3) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        switch (i2) {
            case 0:
                y3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(92);
                w1 w1Var2 = y3Var.b;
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
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, (v3) y3Var.f40619h);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, (v3) y3Var.f40620i);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, (v3) y3Var.f40621j);
                n0VarA.b(VoiceSearchHalfCardFragment.class, (v3) y3Var.f40622k);
                n0VarA.b(GroupOrderInteractionFragment.class, (v3) y3Var.f40623l);
                n0VarA.b(KycDownloaderBottomSheetFragment.class, (v3) y3Var.f40624m);
                n0VarA.b(TrackAddressHalfCardFragment.class, (v3) y3Var.n);
                n0VarA.b(AddressChangeDeclineBottomFragment.class, (v3) y3Var.o);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new c0(w1Var, y3Var, 7);
            case 2:
                return new c0(w1Var, y3Var, 5);
            case 3:
                return new c0(w1Var, y3Var, 6);
            case 4:
                return new c0(w1Var, y3Var, 4);
            case 5:
                return new c0(w1Var, y3Var, 3);
            case 6:
                return new c0(w1Var, y3Var, 2);
            case 7:
                return new c0(w1Var, y3Var, 1);
            case 8:
                return new c0(w1Var, y3Var, 0);
            case 9:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 10:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var3 = y3Var.b;
                aVar.o = dagger.internal.b.a(w1Var3.V2);
                aVar.p = (io.reactivex.processors.a) w1Var3.M.get();
                return aVar;
            case 11:
                return in.swiggy.android.dagger.appanalytics.b.e((in.swiggy.android.navigation.a) y3Var.f40615d.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 12:
                return in.swiggy.android.dagger.appanalytics.b.l((in.swiggy.android.navigation.a) y3Var.f40615d.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 13:
                return in.swiggy.android.dagger.gifting.a.i((in.swiggy.android.navigation.a) y3Var.f40615d.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object i() {
        y3 y3Var = (y3) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        switch (i2) {
            case 0:
                y3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(92);
                w1 w1Var2 = y3Var.b;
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
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, (v3) y3Var.f40619h);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, (v3) y3Var.f40620i);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, (v3) y3Var.f40621j);
                n0VarA.b(VoiceSearchHalfCardFragment.class, (v3) y3Var.f40622k);
                n0VarA.b(GroupOrderInteractionFragment.class, (v3) y3Var.f40623l);
                n0VarA.b(KycDownloaderBottomSheetFragment.class, (v3) y3Var.f40624m);
                n0VarA.b(TrackAddressHalfCardFragment.class, (v3) y3Var.n);
                n0VarA.b(AddressChangeDeclineBottomFragment.class, (v3) y3Var.o);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new b0(w1Var, y3Var, 7);
            case 2:
                return new b0(w1Var, y3Var, 5);
            case 3:
                return new b0(w1Var, y3Var, 6);
            case 4:
                return new b0(w1Var, y3Var, 4);
            case 5:
                return new b0(w1Var, y3Var, 3);
            case 6:
                return new b0(w1Var, y3Var, 2);
            case 7:
                return new b0(w1Var, y3Var, 1);
            case 8:
                return new b0(w1Var, y3Var, 0);
            case 9:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 10:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var3 = y3Var.b;
                aVar.o = dagger.internal.b.a(w1Var3.V2);
                aVar.p = (io.reactivex.processors.a) w1Var3.M.get();
                return aVar;
            case 11:
                return in.swiggy.android.dagger.appanalytics.b.e((in.swiggy.android.navigation.a) y3Var.f40615d.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 12:
                return in.swiggy.android.dagger.appanalytics.b.l((in.swiggy.android.navigation.a) y3Var.f40615d.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 13:
                return in.swiggy.android.dagger.gifting.a.i((in.swiggy.android.navigation.a) y3Var.f40615d.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object j() {
        w wVar = (w) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        if (i2 != 0) {
            if (i2 == 1) {
                return i9.l((fa) w1Var.r8.get());
            }
            if (i2 == 2) {
                return new in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a((MenuOutletSelectorFragment) wVar.f40449d);
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a aVar = new in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a((IFeatureFlags) w1Var.f40463h.get());
        w1 w1Var2 = wVar.b;
        IOldOutletSelectorApi iOldOutletSelectorApiI = w1Var2.I();
        IOutletSelectorApi iOutletSelectorApiJ = w1Var2.J();
        j1 j1Var = (j1) wVar.f40450e;
        aVar.f56635m = new in.swiggy.android.tejas.feature.menu.outletselector.a(iOldOutletSelectorApiI, iOutletSelectorApiJ, (in.swiggy.android.tejas.api.c) j1Var.D.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.commons.transformers.c) j1Var.E.get(), (in.swiggy.android.tejas.commons.transformers.c) wVar.f40448c.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
        aVar.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        aVar.o = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        aVar.p = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        aVar.q = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        aVar.r = ((v2) wVar.f40451f).c();
        aVar.s = (in.swiggy.grouporder.a) w1Var2.V1.get();
        return aVar;
    }

    private final Object k() {
        f0 f0Var = (f0) this.f40427d;
        int i2 = this.f40426c;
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

    private final Object l() {
        x0 x0Var = (x0) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        switch (i2) {
            case 0:
                in.swiggy.android.dish.pdp.viewmodels.h hVar = new in.swiggy.android.dish.pdp.viewmodels.h();
                w1 w1Var2 = x0Var.b;
                hVar.f43770k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                hVar.f43771l = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                hVar.f43772m = (SharedPreferences) w1Var2.f40459d.get();
                hVar.n = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                hVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                hVar.p = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
                hVar.q = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
                hVar.r = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) ((n4) x0Var.f40532f).w.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((v3) x0Var.f40533g), dagger.internal.b.a((v3) x0Var.f40534h), dagger.internal.b.a((v3) x0Var.f40535i), dagger.internal.b.a((v3) x0Var.f40536j), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((v3) x0Var.f40537k), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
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
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) x0Var.f40531e;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                in.swiggy.android.commoninterfaces.a aVar = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                menuItemDetailsBottomSheetV4Fragment.getClass();
                cVar.getClass();
                aVar.getClass();
                return new in.swiggy.android.menupage.menuclickservice.a(menuItemDetailsBottomSheetV4Fragment, cVar, aVar);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object m() {
        f0 f0Var = (f0) this.f40427d;
        int i2 = this.f40426c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a((MenuFasterOutletNudgeFragment) f0Var.f39572c);
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a aVar = new in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a((IFeatureFlags) this.b.f40463h.get());
        w1 w1Var = f0Var.b;
        aVar.x = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar.y = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar.z = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        return aVar;
    }

    private final Object n() {
        q qVar = (q) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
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
        l4 l4Var = (l4) qVar.f40163f;
        aVar.f56635m = new in.swiggy.android.tejas.feature.menu.outletselector.a(iOldOutletSelectorApiI, iOutletSelectorApiJ, (in.swiggy.android.tejas.api.c) l4Var.v.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.commons.transformers.c) l4Var.w.get(), (in.swiggy.android.tejas.commons.transformers.c) qVar.f40160c.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
        aVar.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        aVar.o = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        aVar.p = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        aVar.q = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        aVar.r = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
        aVar.s = (in.swiggy.grouporder.a) w1Var2.V1.get();
        return aVar;
    }

    private final Object o() {
        x0 x0Var = (x0) this.f40427d;
        w1 w1Var = x0Var.b;
        boolean z = false;
        w1 w1Var2 = this.b;
        int i2 = this.f40426c;
        switch (i2) {
            case 0:
                in.swiggy.android.imOverlay.viewmodels.g gVar = new in.swiggy.android.imOverlay.viewmodels.g((in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get());
                gVar.f52720g = dagger.internal.b.a(w1Var.f40459d);
                gVar.f52721h = dagger.internal.b.a(w1Var.Ca);
                gVar.f52722i = dagger.internal.b.a(w1Var.f40463h);
                gVar.f52723j = dagger.internal.b.a(w1Var.N);
                gVar.f52724k = dagger.internal.b.a(w1Var.E3);
                gVar.f52725l = dagger.internal.b.a(w1Var.Fa);
                gVar.f52726m = dagger.internal.b.a(w1Var.y9);
                gVar.n = dagger.internal.b.a((v3) x0Var.f40532f);
                dagger.internal.b.a(w1Var.Q);
                gVar.o = dagger.internal.b.a(w1Var.o);
                gVar.p = dagger.internal.b.a(w1Var.Y);
                gVar.q = dagger.internal.b.a(w1Var.lb);
                gVar.r = dagger.internal.b.a(w1Var.v);
                gVar.s = dagger.internal.b.a((v3) x0Var.f40533g);
                gVar.t = dagger.internal.b.a((v3) x0Var.f40536j);
                gVar.u = dagger.internal.b.a(((w3) x0Var.f40531e).f40485f);
                gVar.v = dagger.internal.b.a((dagger.internal.c) x0Var.f40537k);
                return gVar;
            case 1:
                return new in.swiggy.android.instamart.repository.f(w1Var2.G(), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) x0Var.f40529c.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.tejas.api.c) ((dagger.internal.e) x0Var.f40530d).get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, 3));
            case 2:
                return da.b((fa) w1Var2.r8.get());
            case 3:
                return i9.h((fa) w1Var2.r8.get());
            case 4:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var2.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var2.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var2.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var2.D3.get(), (IFeatureFlags) w1Var2.f40463h.get());
            case 5:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((v3) x0Var.f40534h), dagger.internal.b.a((v3) x0Var.f40535i));
            case 6:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 7:
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object p() {
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        if (i2 == 0) {
            return new in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.menupage.profilingsignal.b(dagger.internal.b.a((v3) ((k4) this.f40427d).f39835c)), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get());
        }
        if (i2 == 1) {
            return new in.swiggy.android.menupage.profilingsignal.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.A((Retrofit) w1Var.i6.get()));
        }
        defpackage.e.d(i2);
        return null;
    }

    private final Object q() {
        f0 f0Var = (f0) this.f40427d;
        int i2 = this.f40426c;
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

    private final Object r() {
        Bundle extras;
        n4 n4Var = (n4) this.f40427d;
        int i2 = 3;
        w1 w1Var = this.b;
        int i3 = this.f40426c;
        switch (i3) {
            case 0:
                n4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(95);
                w1 w1Var2 = n4Var.f40027c;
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
                n0VarA.b(TooltipHighlightFragment.class, n4Var.f40028d);
                n0VarA.b(OfferInfoPopupFragment.class, n4Var.f40029e);
                n0VarA.b(EgregiousCartHalfCardFragment.class, n4Var.f40030f);
                n0VarA.b(MenuBadgeInfoBottomSheetFragment.class, n4Var.f40031g);
                n0VarA.b(ProgressiveProfilingMenuBottomSheetFragment.class, n4Var.f40032h);
                n0VarA.b(GroupOrderInteractionFragment.class, n4Var.f40033i);
                n0VarA.b(PocketHeroOfferPopUpFragment.class, n4Var.f40034j);
                n0VarA.b(ExclusivityCommsBottomSheetFragment.class, n4Var.f40035k);
                n0VarA.b(VoiceSearchHalfCardFragment.class, n4Var.f40036l);
                n0VarA.b(MenuFragmentV4.class, n4Var.f40037m);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, n4Var.n);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new j2(w1Var, n4Var, 7);
            case 2:
                return new i0(w1Var, n4Var, i2);
            case 3:
                return new j2(w1Var, n4Var, 0);
            case 4:
                return new j2(w1Var, n4Var, i2);
            case 5:
                return new j2(w1Var, n4Var, 6);
            case 6:
                return new j2(w1Var, n4Var, 4);
            case 7:
                return new j2(w1Var, n4Var, 5);
            case 8:
                return new j2(w1Var, n4Var, 2);
            case 9:
                return new j2(w1Var, n4Var, 8);
            case 10:
                return new j2(w1Var, n4Var, 9);
            case 11:
                return new j2(w1Var, n4Var, 1);
            case 12:
                in.swiggy.android.menupage.e eVar = new in.swiggy.android.menupage.e();
                w1 w1Var3 = n4Var.f40027c;
                eVar.f56232d = (IFeatureFlags) w1Var3.f40463h.get();
                return eVar;
            case 13:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 14:
                com.moengage.core.internal.repository.e eVar2 = n4Var.f40026a;
                return new in.swiggy.android.commonsui.rv.b();
            case 15:
                com.moengage.core.internal.repository.e eVar3 = n4Var.f40026a;
                return new in.swiggy.android.commonsui.rv.c();
            case 16:
                n4Var.getClass();
                return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.o()), in.swiggy.android.config.e.c((Application) n4Var.f40027c.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
            case 17:
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) n4Var.v.get();
                pVar.getClass();
                return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
            case 18:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                MenuV2Activity menuV2Activity = n4Var.b;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                FlowContext flowContext = (FlowContext) n4Var.u.get();
                aVar.getClass();
                menuV2Activity.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, menuV2Activity, cVar, sharedPreferences, "Menu", flowContext, null, 64);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                MenuV2Activity menuV2Activity2 = n4Var.b;
                menuV2Activity2.getClass();
                Intent intent = menuV2Activity2.getIntent();
                FlowContext flowContext2 = (intent == null || (extras = intent.getExtras()) == null) ? null : (FlowContext) extras.getParcelable("flowContext");
                if (flowContext2 != null) {
                    return flowContext2;
                }
                return null;
            case 20:
                return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) n4Var.y.get());
            case 21:
                return g.b((AppCompatActivity) n4Var.x.get());
            case 22:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 23:
                w1 w1Var4 = n4Var.f40027c;
                in.swiggy.android.tejas.feature.menu.fixture.f fVar = new in.swiggy.android.tejas.feature.menu.fixture.f((Retrofit) w1Var4.Z2.get(), new in.swiggy.android.tejas.feature.menu.fixture.d((Context) w1Var4.f40460e.f27364a), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get());
                in.swiggy.android.tejas.feature.menu.e eVar4 = in.swiggy.android.tejas.feature.menu.e.INSTANCE;
                return fVar;
            case 24:
                in.swiggy.android.tejas.feature.menu.d dVar = new in.swiggy.android.tejas.feature.menu.d((IMenuItemCollection) n4Var.C.get(), (in.swiggy.android.commons.utils.a) n4Var.f40027c.f40467l.get());
                in.swiggy.android.tejas.feature.menu.e eVar5 = in.swiggy.android.tejas.feature.menu.e.INSTANCE;
                return dVar;
            case 25:
                Retrofit retrofit = (Retrofit) w1Var.Z2.get();
                in.swiggy.android.tejas.feature.menu.e eVar6 = in.swiggy.android.tejas.feature.menu.e.INSTANCE;
                return (IMenuItemCollection) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, IMenuItemCollection.class);
            case 26:
                return new in.swiggy.android.services.appdebuglogs.c((in.swiggy.android.services.appdebuglogs.a) w1Var.Ob.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.discovery.backToTop.b((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 28:
                return new in.swiggy.android.dish.impl.a();
            case 29:
                MenuV2Activity menuV2Activity3 = n4Var.b;
                menuV2Activity3.getClass();
                in.swiggy.android.widgetitem.dishfirst.kit.c cVar2 = (in.swiggy.android.widgetitem.dishfirst.kit.c) new ViewModelProvider(menuV2Activity3).get(in.swiggy.android.widgetitem.dishfirst.kit.c.class);
                com.facebook.appevents.internal.e.i(cVar2);
                return cVar2;
            case 30:
                return Boolean.FALSE;
            case 31:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) n4Var.J.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) n4Var.K.get());
            case 32:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) n4Var.x.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 33:
                return i9.e((AppCompatActivity) n4Var.x.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            default:
                defpackage.e.d(i3);
                return null;
        }
    }

    private final Object s() {
        w3 w3Var = (w3) this.f40427d;
        w1 w1Var = this.b;
        int i2 = this.f40426c;
        switch (i2) {
            case 0:
                w3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(88);
                w1 w1Var2 = w3Var.b;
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
                n0VarA.b(MiniOverlayFragment.class, (v3) w3Var.z);
                n0VarA.b(MiniMxnFragment.class, (v3) w3Var.A);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, (v3) w3Var.B);
                n0VarA.b(SplitPageOverlayFragment.class, (v3) w3Var.C);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new i4(w1Var, w3Var, 0);
            case 2:
                return new i4(w1Var, w3Var, 3);
            case 3:
                return new i4(w1Var, w3Var, 1);
            case 4:
                return new i4(w1Var, w3Var, 2);
            case 5:
                return new in.swiggy.android.imOverlay.viewmodels.h();
            case 6:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 7:
                return new io.reactivex.disposables.a();
            case 8:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                AppCompatActivity appCompatActivity = (AppCompatActivity) w3Var.f40484e.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                appCompatActivity.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivity, cVar, sharedPreferences, "MUST_TRY_ACTIVITY", null, null, 96);
            case 9:
                MiniOverlayWrapperActivity miniOverlayWrapperActivity = (MiniOverlayWrapperActivity) w3Var.y;
                miniOverlayWrapperActivity.getClass();
                return miniOverlayWrapperActivity;
            case 10:
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) w3Var.f40485f.get();
                pVar.getClass();
                return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
            case 11:
                return Boolean.FALSE;
            case 12:
                return new in.swiggy.android.dish.impl.a();
            case 13:
            case 16:
                return null;
            case 14:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 15:
                dagger.a aVarA = dagger.internal.b.a(w1Var.N);
                aVarA.getClass();
                return new in.swiggy.android.itemcollection.quicks.analytics.a("store-item-view-instamart", aVarA, "-");
            case 17:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) w3Var.n.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) w3Var.o.get());
            case 18:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) w3Var.f40484e.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return i9.e((AppCompatActivity) w3Var.f40484e.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 20:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) w3Var.f40484e.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) w3Var.q.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) w3Var.f40490k.get());
                w1 w1Var3 = w3Var.b;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var3.X1.get();
                gVar.q = w1Var3.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var3.w3.get();
                return gVar;
            case 21:
                MiniOverlayWrapperActivity miniOverlayWrapperActivity2 = (MiniOverlayWrapperActivity) w3Var.y;
                miniOverlayWrapperActivity2.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(miniOverlayWrapperActivity2);
            case 22:
                in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var4 = w3Var.b;
                aVar2.o = dagger.internal.b.a(w1Var4.V2);
                aVar2.p = (io.reactivex.processors.a) w1Var4.M.get();
                return aVar2;
            case 23:
                return new in.swiggy.android.menucommons.datamodel.h1();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object t() {
        k4 k4Var = (k4) this.f40427d;
        int i2 = this.f40426c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new m(this.b, k4Var, 14);
            }
            defpackage.e.d(i2);
            return null;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
        w1 w1Var = (w1) k4Var.f39835c;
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
        n0VarA.b(MultiChatV2BottomSheetFragment.class, (v3) k4Var.b);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object u() {
        x xVar = (x) this.f40427d;
        w1 w1Var = xVar.b;
        NotificationPermissionFragment notificationPermissionFragment = (NotificationPermissionFragment) xVar.f40522d;
        w1 w1Var2 = this.b;
        int i2 = this.f40426c;
        if (i2 == 0) {
            in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a aVar = new in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a((in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), (in.swiggy.android.differentialapps.b) w1Var2.s.get());
            aVar.f60749g = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            return aVar;
        }
        if (i2 == 1) {
            in.swiggy.android.nux.onboarding.services.b bVar = (in.swiggy.android.nux.onboarding.services.b) xVar.f40524f.get();
            bVar.getClass();
            return bVar.f60894a;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                notificationPermissionFragment.getClass();
                return notificationPermissionFragment;
            }
            if (i2 == 4) {
                notificationPermissionFragment.getClass();
                return new in.swiggy.android.nux.loginsignup.notificationpermission.services.a();
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.nux.onboarding.services.c cVarA = g.a((Fragment) xVar.f40521c.get());
        cVarA.b = new in.swiggy.android.apps.swiggy.a(13);
        cVarA.f60896c = (SharedPreferences) w1Var.f40459d.get();
        cVarA.f60897d = new in.swiggy.android.worker.a();
        cVarA.f60898e = (in.swiggy.android.navigation.a) ((e4) xVar.f40523e).o.get();
        cVarA.f60899f = (in.swiggy.android.commons.ozone.a) w1Var.M5.get();
        cVarA.f60900g = dagger.internal.b.a(w1Var.P);
        cVarA.f60901h = dagger.internal.b.a(w1Var.f40463h);
        cVarA.f60902i = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var.i9.get();
        cVarA.f60904k = (io.reactivex.processors.a) w1Var.s8.get();
        return new in.swiggy.android.nux.onboarding.services.b(cVarA, (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
    }

    @Override // javax.inject.a
    public final Object get() {
        Object mVar;
        Object aVar;
        Object aVar2;
        Object aVar3;
        Object bVar;
        Object aVar4;
        int i2 = this.f40425a;
        int i3 = this.f40426c;
        dagger.android.b bVar2 = this.f40427d;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                w3 w3Var = (w3) bVar2;
                switch (i3) {
                    case 0:
                        w3Var.getClass();
                        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
                        w1 w1Var2 = w3Var.b;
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
                        n0VarA.b(ImReelsFragment.class, (v3) w3Var.A);
                        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
                    case 1:
                        mVar = new m(w1Var, w3Var, 10);
                        return mVar;
                    case 2:
                        return new in.swiggy.android.instamartcommons.imReels.activity.a();
                    case 3:
                        return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                    case 4:
                        Object obj = w3Var.y;
                        return new in.swiggy.android.commonsui.rv.c();
                    case 5:
                        w3Var.getClass();
                        mVar = new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.o()), in.swiggy.android.config.e.c((Application) w3Var.b.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
                        return mVar;
                    case 6:
                        in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) w3Var.f40485f.get();
                        pVar.getClass();
                        mVar = new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
                        return mVar;
                    case 7:
                        in.swiggy.android.feature.web.a aVar5 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                        AppCompatActivity appCompatActivity = (AppCompatActivity) w3Var.f40484e.get();
                        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        aVar5.getClass();
                        appCompatActivity.getClass();
                        cVar.getClass();
                        sharedPreferences.getClass();
                        aVar = new in.swiggy.android.fragmentservices.interfaces.a(aVar5, appCompatActivity, cVar, sharedPreferences, "instamart-reels", null, null, 96);
                        return aVar;
                    case 8:
                        ImReelsActivity imReelsActivity = (ImReelsActivity) w3Var.z;
                        imReelsActivity.getClass();
                        return imReelsActivity;
                    case 9:
                        return "instamart-reels";
                    case 10:
                    case 13:
                        return null;
                    case 11:
                        return new io.reactivex.disposables.a();
                    case 12:
                        return new in.swiggy.android.dish.impl.a();
                    case 14:
                        return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
                    case 15:
                        mVar = new in.swiggy.android.itemcollection.quicks.analytics.a((String) w3Var.f40487h.get(), dagger.internal.b.a(w1Var.N), (String) w3Var.f40487h.get());
                        return mVar;
                    case 16:
                        return new in.swiggy.android.menu.impl.a();
                    case 17:
                        return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) w3Var.p.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) w3Var.q.get());
                    case 18:
                        return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) w3Var.f40484e.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return i9.e((AppCompatActivity) w3Var.f40484e.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
                    case 20:
                        in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) w3Var.f40484e.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) w3Var.s.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) w3Var.f40492m.get());
                        w1 w1Var3 = w3Var.b;
                        gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var3.X1.get();
                        gVar.q = w1Var3.k0();
                        gVar.u = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                        Optional.of(new in.swiggy.android.commonapp.navigator.n());
                        gVar.v = (in.swiggy.grouporder.m) w1Var3.w3.get();
                        aVar = gVar;
                        return aVar;
                    case 21:
                        ImReelsActivity imReelsActivity2 = (ImReelsActivity) w3Var.z;
                        imReelsActivity2.getClass();
                        mVar = new in.swiggy.android.activities.activitywrapper.a(imReelsActivity2);
                        return mVar;
                    case 22:
                        in.swiggy.android.navigation.a aVar6 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        w1 w1Var4 = w3Var.b;
                        aVar6.o = dagger.internal.b.a(w1Var4.V2);
                        aVar6.p = (io.reactivex.processors.a) w1Var4.M.get();
                        aVar = aVar6;
                        return aVar;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
            case 1:
                y3 y3Var = (y3) bVar2;
                switch (i3) {
                    case 0:
                        return new in.swiggy.android.compose.screen.host.c2();
                    case 1:
                        in.swiggy.android.compose.screen.host.a2 a2Var = (in.swiggy.android.compose.screen.host.a2) y3Var.f40615d.get();
                        a2Var.getClass();
                        return a2Var;
                    case 2:
                        return new in.swiggy.android.compose.screen.host.a2();
                    case 3:
                        in.swiggy.android.compose.screen.host.a2 a2Var2 = (in.swiggy.android.compose.screen.host.a2) y3Var.f40615d.get();
                        a2Var2.getClass();
                        return a2Var2;
                    case 4:
                        return new in.swiggy.android.compose.navigation.b();
                    case 5:
                        aVar2 = new in.swiggy.android.compose.navigation.a((in.swiggy.android.compose.navigation.h) y3Var.f40623l.get(), (in.swiggy.android.compose.navigation.b) y3Var.f40618g.get());
                        break;
                    case 6:
                        aVar2 = new in.swiggy.android.compose.navigation.h((AppCompatActivity) y3Var.f40622k.get());
                        break;
                    case 7:
                        ComposeHostActivity composeHostActivity = (ComposeHostActivity) y3Var.f40621j.get();
                        composeHostActivity.getClass();
                        return composeHostActivity;
                    case 8:
                        InstamartPrintComposeHostActivity instamartPrintComposeHostActivity = (InstamartPrintComposeHostActivity) y3Var.f40619h;
                        instamartPrintComposeHostActivity.getClass();
                        return instamartPrintComposeHostActivity;
                    case 9:
                        aVar2 = new in.swiggy.android.compose.navigation.d((in.swiggy.android.compose.navigation.h) y3Var.f40623l.get(), (in.swiggy.android.compose.screen.host.v2) y3Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                        break;
                    case 10:
                        return new in.swiggy.android.compose.screen.host.v2((in.swiggy.android.deeplink.c) w1Var.j3.get(), (AppCompatActivity) y3Var.f40622k.get(), (in.swiggy.android.compose.navigation.b) y3Var.f40618g.get(), (in.swiggy.android.compose.screen.host.a2) y3Var.f40617f.get(), (in.swiggy.android.compose.screen.host.w2) y3Var.n.get(), (in.swiggy.android.compose.navigation.h) y3Var.f40623l.get());
                    case 11:
                        return new in.swiggy.android.compose.screen.host.w2();
                    case 12:
                        return new in.swiggy.android.compose.instamart.print.result.b();
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
                return aVar2;
            case 2:
                a0 a0Var = (a0) bVar2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new m(w1Var, a0Var, 11);
                    }
                    if (i3 == 2) {
                        return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(85);
                w1 w1Var5 = (w1) a0Var.b;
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
                n0VarA2.b(InstamartProductDescriptionFragment.class, (v3) a0Var.f39299c);
                return new dagger.android.c(n0VarA2.a(), ImmutableMap.k());
            case 3:
                x0 x0Var = (x0) bVar2;
                w1 w1Var6 = x0Var.b;
                InstamartProductDescriptionFragment instamartProductDescriptionFragment = (InstamartProductDescriptionFragment) x0Var.f40531e;
                if (i3 == 0) {
                    in.swiggy.android.feature.search.srp.improductdescription.b bVar3 = new in.swiggy.android.feature.search.srp.improductdescription.b((in.swiggy.android.feature.search.srp.improductdescription.a) ((dagger.internal.e) x0Var.f40530d).get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.listingkit.interfaces.k) x0Var.f40534h.get(), (SharedPreferences) w1Var.I.get());
                    bVar3.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var6.v.get();
                    w1Var6.B();
                    bVar3.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var6.x1.get();
                    bVar3.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var6.I5.get();
                    bVar3.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var6.o.get();
                    bVar3.f30503k = (SharedPreferences) w1Var6.f40459d.get();
                    bVar3.f30504l = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                    bVar3.f30505m = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                    bVar3.n = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                    bVar3.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                    bVar3.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                    bVar3.q = (in.swiggy.android.repositories.interfaces.b) w1Var6.f40466k.get();
                    bVar3.r = (in.swiggy.android.analytics.impl.a) w1Var6.Q.get();
                    bVar3.s = (in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get();
                    bVar3.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var6.u5.get();
                    bVar3.L = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                    bVar3.M = (dagger.b) ((dagger.internal.c) x0Var.f40535i).f27364a;
                    bVar3.N = (dagger.b) ((dagger.internal.c) x0Var.f40536j).f27364a;
                    bVar3.O = (io.reactivex.processors.b) x0Var.f40537k.get();
                    return bVar3;
                }
                if (i3 == 1) {
                    in.swiggy.android.feature.search.srp.improductdescription.a aVar7 = new in.swiggy.android.feature.search.srp.improductdescription.a(instamartProductDescriptionFragment, (in.swiggy.android.cartkit.interfaces.a) x0Var.f40529c.get());
                    dagger.internal.b.a(w1Var6.F3);
                    return aVar7;
                }
                if (i3 == 2) {
                    instamartProductDescriptionFragment.getClass();
                    return instamartProductDescriptionFragment.C1();
                }
                if (i3 == 3) {
                    in.swiggy.android.mndutils.interfaces.p pVar2 = (in.swiggy.android.mndutils.interfaces.p) x0Var.f40533g.get();
                    pVar2.getClass();
                    return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar2);
                }
                if (i3 != 4) {
                    if (i3 == 5) {
                        return new io.reactivex.processors.c();
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.android.feature.web.a aVar8 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                aVar8.getClass();
                instamartProductDescriptionFragment.getClass();
                cVar2.getClass();
                sharedPreferences2.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar8, instamartProductDescriptionFragment.a0(), cVar2, sharedPreferences2, "Home", null, null, 96);
            case 4:
                q qVar = (q) bVar2;
                w1 w1Var7 = qVar.b;
                if (i3 == 0) {
                    in.swiggy.android.feature.rating.viewmodel.f fVar = new in.swiggy.android.feature.rating.viewmodel.f((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), new in.swiggy.android.tejas.rating.usecase.a(new in.swiggy.android.tejas.rating.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.z((Retrofit) w1Var7.i6.get()), new in.swiggy.android.tejas.rating.f(new in.swiggy.android.tejas.generic.a()))), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), Optional.of((in.swiggy.android.services.c) w1Var.Q9.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) qVar.f40161d.get(), dagger.internal.b.a(qVar.f40160c), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                    fVar.p = (dagger.b) ((dagger.internal.c) qVar.f40163f).f27364a;
                    fVar.q = dagger.internal.b.a(w1Var7.o);
                    fVar.r = (IFeatureFlags) w1Var7.f40463h.get();
                    aVar3 = fVar;
                } else {
                    if (i3 == 1) {
                        return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) qVar.f40160c.get());
                    }
                    if (i3 != 2) {
                        defpackage.e.d(i3);
                        return null;
                    }
                    in.swiggy.android.feature.web.a aVar9 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                    InstamartRatingActivity instamartRatingActivity = (InstamartRatingActivity) qVar.f40162e;
                    in.swiggy.android.deeplink.c cVar3 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                    SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                    aVar9.getClass();
                    instamartRatingActivity.getClass();
                    cVar3.getClass();
                    sharedPreferences3.getClass();
                    aVar3 = new in.swiggy.android.fragmentservices.interfaces.a(aVar9, instamartRatingActivity, cVar3, sharedPreferences3, "InstamartRatingActivity", null, null, 96);
                }
                return aVar3;
            case 5:
                return a();
            case 6:
                f0 f0Var = (f0) bVar2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) f0Var.f39572c);
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.android.feature.voiceSearch.viewmodels.c cVar4 = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) f0Var.f39574e.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                w1 w1Var8 = f0Var.b;
                cVar4.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get();
                cVar4.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get();
                cVar4.f50652k = (in.swiggy.android.instamart.repository.k) w1Var8.Y.get();
                return cVar4;
            case 7:
                f0 f0Var2 = (f0) bVar2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) f0Var2.f39572c);
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.android.feature.voiceSearch.viewmodels.c cVar5 = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) f0Var2.f39574e.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                w1 w1Var9 = f0Var2.b;
                cVar5.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get();
                cVar5.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get();
                cVar5.f50652k = (in.swiggy.android.instamart.repository.k) w1Var9.Y.get();
                return cVar5;
            case 8:
                return b();
            case 9:
                return c();
            case 10:
                return d();
            case 11:
                return e();
            case 12:
                return f();
            case 13:
                return g();
            case 14:
                return h();
            case 15:
                return i();
            case 16:
                f0 f0Var3 = (f0) bVar2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a((MenuFasterOutletNudgeFragment) f0Var3.f39572c);
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a aVar10 = new in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a((IFeatureFlags) w1Var.f40463h.get());
                w1 w1Var10 = f0Var3.b;
                aVar10.x = (in.swiggy.android.mvvm.services.k) w1Var10.r.get();
                aVar10.y = (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get();
                aVar10.z = (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get();
                return aVar10;
            case 17:
                return j();
            case 18:
                return k();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return l();
            case 20:
                return m();
            case 21:
                return n();
            case 22:
                return o();
            case 23:
                return p();
            case 24:
                return q();
            case 25:
                return r();
            case 26:
                return s();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return t();
            case 28:
                return u();
            default:
                z zVar = (z) bVar2;
                w1 w1Var11 = zVar.b;
                OrderDetailsFragment orderDetailsFragment = (OrderDetailsFragment) zVar.f40666j;
                switch (i3) {
                    case 0:
                        in.swiggy.android.orderdetails.viewmodel.account.g gVar2 = new in.swiggy.android.orderdetails.viewmodel.account.g((in.swiggy.android.orderdetails.controllerservices.impl.b) zVar.f40661e.get(), (in.swiggy.android.orderdetails.controllerservices.impl.a) zVar.f40662f.get(), (in.swiggy.android.tejas.apiServices.f) zVar.f40663g.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get());
                        gVar2.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var11.v.get();
                        w1Var11.B();
                        gVar2.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var11.x1.get();
                        gVar2.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var11.I5.get();
                        gVar2.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var11.o.get();
                        gVar2.f30503k = (SharedPreferences) w1Var11.f40459d.get();
                        gVar2.f30504l = (in.swiggy.android.mvvm.services.k) w1Var11.r.get();
                        gVar2.f30505m = (in.swiggy.android.mvvm.services.k) w1Var11.r.get();
                        gVar2.n = (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get();
                        gVar2.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                        gVar2.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                        gVar2.q = (in.swiggy.android.repositories.interfaces.b) w1Var11.f40466k.get();
                        gVar2.r = (in.swiggy.android.analytics.impl.a) w1Var11.Q.get();
                        gVar2.s = (in.swiggy.android.analytics.newrelic.b) w1Var11.f40465j.get();
                        gVar2.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var11.u5.get();
                        gVar2.J = (dagger.b) w1Var11.F7.f27364a;
                        gVar2.K = (dagger.b) ((dagger.internal.c) zVar.f40664h).f27364a;
                        gVar2.L = new in.swiggy.android.accounts.fragmentservices.impl.e(dagger.internal.b.a(w1Var11.f40463h), dagger.internal.b.a(w1Var11.f40464i), (in.swiggy.android.tejas.feature.settings.repository.a) w1Var11.k6.get(), (in.swiggy.android.feature.featureFlags.v2.d) w1Var11.l6.get(), (in.swiggy.android.feature.featureFlags.v2.usecase.a) w1Var11.m6.get());
                        gVar2.M = (ICartServiceProvider) ((a0) zVar.f40667k).f39300d.get();
                        gVar2.N = (IMroCartService) w1Var11.p0.get();
                        gVar2.x1 = dagger.internal.b.a((dagger.internal.c) zVar.f40665i);
                        return gVar2;
                    case 1:
                        dagger.b bVar4 = (dagger.b) ((dagger.internal.c) zVar.f40668l).f27364a;
                        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                        orderDetailsFragment.getClass();
                        bVar4.getClass();
                        iFeatureFlags.getClass();
                        bVar = new in.swiggy.android.orderdetails.controllerservices.impl.b(orderDetailsFragment, iFeatureFlags);
                        bVar4.injectMembers(bVar);
                        return bVar;
                    case 2:
                        in.swiggy.android.mndutils.interfaces.p pVar3 = (in.swiggy.android.mndutils.interfaces.p) zVar.f40659c.get();
                        pVar3.getClass();
                        aVar4 = new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar3);
                        return aVar4;
                    case 3:
                        in.swiggy.android.commoninterfaces.l lVar = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                        in.swiggy.android.deeplink.c cVar6 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences4 = (SharedPreferences) w1Var.f40459d.get();
                        lVar.getClass();
                        orderDetailsFragment.getClass();
                        cVar6.getClass();
                        sharedPreferences4.getClass();
                        FragmentActivity activity = orderDetailsFragment.getActivity();
                        return new in.swiggy.android.fragmentservices.interfaces.a(lVar, activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, cVar6, sharedPreferences4, "Reorder_OrderDetails", null, null, 96);
                    case 4:
                        dagger.b bVar5 = (dagger.b) ((dagger.internal.c) zVar.f40669m).f27364a;
                        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) zVar.f40660d.get();
                        orderDetailsFragment.getClass();
                        bVar5.getClass();
                        kVar.getClass();
                        bVar = new in.swiggy.android.orderdetails.controllerservices.impl.a(orderDetailsFragment, kVar);
                        bVar5.injectMembers(bVar);
                        return bVar;
                    case 5:
                        in.swiggy.android.tejas.network.b bVar6 = (in.swiggy.android.tejas.network.b) w1Var.f6.get();
                        orderDetailsFragment.getClass();
                        bVar6.getClass();
                        aVar4 = new in.swiggy.android.networkutils.c(orderDetailsFragment, bVar6);
                        return aVar4;
                    case 6:
                        aVar4 = new in.swiggy.android.orderdetails.decx.d((in.swiggy.android.orderdetails.decx.g) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var11.U5.get(), in.swiggy.android.orderdetails.decx.g.class));
                        return aVar4;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
        }
    }
}
