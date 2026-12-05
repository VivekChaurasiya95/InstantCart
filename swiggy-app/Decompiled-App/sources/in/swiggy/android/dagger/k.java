package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.appsflyer.attribution.RequestError;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.address.formV2.AddressFormActivityV2;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.accounts.fragment.AccountFragment;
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
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.POIType;
import in.swiggy.android.addresskit.models.PoiConfiguration;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.dash.additionaldetail.AdditionalDetailFragment;
import in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment;
import in.swiggy.android.dash.bulletText.BulletTextFragment;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.dash.feedback.FeedbackFragment;
import in.swiggy.android.dash.itemdetail.ItemDetailFragment;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.dash.photosdetailbottomsheet.PhotosDetailFragment;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.dash.tracking.ExpandedMapFragment;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.dash.tracking.bottomsheet.CalloutBottomSheetFragment;
import in.swiggy.android.dash.view.Transition;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.processor.RestaurantListLinkProcessor;
import in.swiggy.android.deeplinks.resolver.RestaurantListLinkResolver;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListFragment;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.offer.halfcard.OfferHalfCardFragment;
import in.swiggy.android.discovery.reorder.SearchOnReorderActivity;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryFragment;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetFragment;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import in.swiggy.android.dogallery.ui.DineoutGalleryFragment;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dogallery.ui.DineoutMenuFragment;
import in.swiggy.android.dogallery.ui.gallery.tab.DineoutGalleryTabFragment;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.datasharing.DataShareActivity;
import in.swiggy.android.feature.diagnostics.filestorage.FileStorageListingActivity;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.fullscreenvideo.FullScreenPortraitVideoActivity;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoActivity;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.fragments.actionButton.ActionButtonDialogFragment;
import in.swiggy.android.fragments.combinedinventory.OfferAlertDialogFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.fragments.ItemPassInvalidHalfCardFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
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
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39816a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f39818d;

    public /* synthetic */ k(w1 w1Var, dagger.android.b bVar, int i2, int i3) {
        this.f39816a = i3;
        this.b = w1Var;
        this.f39818d = bVar;
        this.f39817c = i2;
    }

    private final Object a() {
        r rVar = (r) this.f39818d;
        int i2 = this.f39817c;
        if (i2 != 0) {
            int i3 = 1;
            if (i2 == 1) {
                return new m(this.b, rVar, i3);
            }
            defpackage.e.d(i2);
            return null;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
        w1 w1Var = rVar.b;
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
        n0VarA.b(AddressFragment.class, (k) rVar.f40209c);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    /* JADX WARN: Code duplicated, block: B:53:0x029a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Object b() {
        String lowerCase;
        v vVar = (v) this.f39818d;
        POIType pOIType = null;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                in.swiggy.address.formV2.statemanagers.b bVar = (in.swiggy.address.formV2.statemanagers.b) vVar.f40401e.get();
                in.swiggy.address.formV2.statemanagers.j jVar = (in.swiggy.address.formV2.statemanagers.j) vVar.f40403g.get();
                in.swiggy.address.formV2.statemanagers.h hVar = (in.swiggy.address.formV2.statemanagers.h) vVar.f40406j.get();
                in.swiggy.address.formV2.statemanagers.r rVar = (in.swiggy.address.formV2.statemanagers.r) vVar.f40409m.get();
                in.swiggy.address.formV2.statemanagers.e eVar = (in.swiggy.address.formV2.statemanagers.e) ((dagger.internal.e) vVar.p).get();
                in.swiggy.address.formV2.statemanagers.i iVar = (in.swiggy.address.formV2.statemanagers.i) vVar.q.get();
                in.swiggy.address.formV2.statemanagers.f fVar = (in.swiggy.address.formV2.statemanagers.f) vVar.r.get();
                in.swiggy.address.formV2.statemanagers.p pVar = (in.swiggy.address.formV2.statemanagers.p) vVar.s.get();
                in.swiggy.address.formV2.statemanagers.c cVar = (in.swiggy.address.formV2.statemanagers.c) vVar.t.get();
                w1 w1Var2 = vVar.b;
                in.swiggy.address.formV2.m mVar = new in.swiggy.address.formV2.m(bVar, jVar, hVar, rVar, eVar, new in.swiggy.address.formV2.statemanagers.o(iVar, fVar, pVar, cVar, (in.swiggy.android.swiggylocation.base.a) w1Var2.f40468m.get(), (kotlinx.coroutines.flow.p0) vVar.f40399c.get(), (in.swiggy.address.formV2.statemanagers.voiceDirections.a) vVar.n.get(), (in.swiggy.address.formV2.statemanagers.buildingPhoto.g) vVar.w.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), dagger.internal.b.a(w1Var2.y5), dagger.internal.b.a(w1Var2.x5), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.commons.utils.s) vVar.f40400d.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (PoiLabellingXpVariant) vVar.f40405i.get(), (in.swiggy.address.formV2.analytics.b) vVar.f40402f.get()), (in.swiggy.address.formV2.statemanagers.buildingPhoto.g) vVar.w.get(), (in.swiggy.address.formV2.statemanagers.voiceDirections.a) vVar.n.get(), (in.swiggy.address.formV2.analytics.b) vVar.f40402f.get(), (PoiLabellingXpVariant) vVar.f40405i.get());
                mVar.D = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                mVar.E = (in.swiggy.address.formV2.statemanagers.i) vVar.q.get();
                mVar.F = (in.swiggy.address.formV2.statemanagers.f) vVar.r.get();
                mVar.G = (in.swiggy.address.formV2.statemanagers.p) vVar.s.get();
                mVar.H = (in.swiggy.address.formV2.statemanagers.c) vVar.t.get();
                return mVar;
            case 1:
                kotlinx.coroutines.flow.p0 p0Var = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                in.swiggy.android.commons.utils.s sVar = (in.swiggy.android.commons.utils.s) vVar.f40400d.get();
                p0Var.getClass();
                sVar.getClass();
                return new in.swiggy.address.formV2.statemanagers.b(p0Var, sVar);
            case 2:
                AddressFormActivityV2 addressFormActivityV2 = (AddressFormActivityV2) vVar.o;
                addressFormActivityV2.getClass();
                kotlinx.coroutines.flow.p0 p0VarC0 = addressFormActivityV2.C0();
                com.facebook.appevents.internal.e.i(p0VarC0);
                return p0VarC0;
            case 3:
                return in.swiggy.android.commons.utils.e.f31961a;
            case 4:
                kotlinx.coroutines.flow.p0 p0Var2 = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.dataencryption.userdetails.g gVar = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.commons.utils.s sVar2 = (in.swiggy.android.commons.utils.s) vVar.f40400d.get();
                in.swiggy.address.formV2.analytics.b bVar3 = (in.swiggy.address.formV2.analytics.b) vVar.f40402f.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                p0Var2.getClass();
                bVar2.getClass();
                gVar.getClass();
                aVar.getClass();
                sVar2.getClass();
                bVar3.getClass();
                iFeatureFlags.getClass();
                return new in.swiggy.address.formV2.statemanagers.j(((AddressFormConfig) p0Var2.getValue()).getAddress(), p0Var2, bVar2, gVar, aVar, sVar2, bVar3, iFeatureFlags);
            case 5:
                return new in.swiggy.address.formV2.analytics.b((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (kotlinx.coroutines.flow.p0) vVar.f40399c.get(), (in.swiggy.address.formV2.statemanagers.b) vVar.f40401e.get());
            case 6:
                kotlinx.coroutines.flow.p0 p0Var3 = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                PoiConfiguration poiConfiguration = (PoiConfiguration) vVar.f40404h.get();
                in.swiggy.android.swiggylocation.base.a aVar2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                in.swiggy.address.formV2.analytics.b bVar4 = (in.swiggy.address.formV2.analytics.b) vVar.f40402f.get();
                in.swiggy.android.commons.utils.s sVar3 = (in.swiggy.android.commons.utils.s) vVar.f40400d.get();
                PoiLabellingXpVariant poiLabellingXpVariant = (PoiLabellingXpVariant) vVar.f40405i.get();
                p0Var3.getClass();
                poiConfiguration.getClass();
                aVar2.getClass();
                bVar4.getClass();
                sVar3.getClass();
                poiLabellingXpVariant.getClass();
                return new in.swiggy.address.formV2.statemanagers.h(((AddressFormConfig) p0Var3.getValue()).getAddress(), p0Var3, poiConfiguration, aVar2, bVar4, sVar3, poiLabellingXpVariant);
            case 7:
                kotlinx.coroutines.flow.p0 p0Var4 = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                p0Var4.getClass();
                if (((AddressFormConfig) p0Var4.getValue()).isEditMode()) {
                    return new PoiConfiguration(null);
                }
                String placeType = ((AddressFormConfig) p0Var4.getValue()).getPlaceType();
                if (placeType != null) {
                    lowerCase = placeType.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    switch (lowerCase.hashCode()) {
                        case -1196087093:
                            if (lowerCase.equals("apartment/society")) {
                                pOIType = POIType.HOME;
                            }
                            break;
                        case -1019789636:
                            if (lowerCase.equals("office")) {
                                pOIType = POIType.OFFICE;
                            }
                            break;
                        case -1006804125:
                            if (lowerCase.equals("others")) {
                                pOIType = POIType.OTHER;
                            }
                            break;
                        case 99467700:
                            if (lowerCase.equals("hotel")) {
                                pOIType = POIType.OTHER;
                            }
                            break;
                    }
                }
                return new PoiConfiguration(pOIType);
            case 8:
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                iFeatureFlags2.getClass();
                String value = iFeatureFlags2.getValue("tower_and_floor");
                if (value == null) {
                    value = "disabled";
                }
                PoiLabellingXpVariant.Companion.getClass();
                PoiLabellingXpVariant poiLabellingXpVariantA = in.swiggy.address.formV2.data.i.a(value);
                com.facebook.appevents.internal.e.i(poiLabellingXpVariantA);
                return poiLabellingXpVariantA;
            case 9:
                kotlinx.coroutines.flow.p0 p0Var5 = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                PoiConfiguration poiConfiguration2 = (PoiConfiguration) vVar.f40404h.get();
                in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.swiggylocation.base.a aVar4 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
                in.swiggy.koordinates.compass.core.b bVar5 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.dataencryption.userdetails.g gVar2 = (in.swiggy.android.dataencryption.userdetails.g) w1Var.P.get();
                kotlinx.coroutines.flow.p0 p0Var6 = (kotlinx.coroutines.flow.p0) vVar.f40407k.get();
                kotlinx.coroutines.flow.p0 p0Var7 = (kotlinx.coroutines.flow.p0) vVar.f40408l.get();
                in.swiggy.address.formV2.analytics.b bVar6 = (in.swiggy.address.formV2.analytics.b) vVar.f40402f.get();
                IFeatureFlags iFeatureFlags3 = (IFeatureFlags) w1Var.f40463h.get();
                p0Var5.getClass();
                poiConfiguration2.getClass();
                aVar3.getClass();
                aVar4.getClass();
                bVar5.getClass();
                gVar2.getClass();
                p0Var6.getClass();
                p0Var7.getClass();
                bVar6.getClass();
                iFeatureFlags3.getClass();
                return new in.swiggy.address.formV2.statemanagers.r(((AddressFormConfig) p0Var5.getValue()).getAddress(), p0Var5, poiConfiguration2, aVar3, aVar4, bVar5, gVar2, p0Var6, p0Var7, bVar6, iFeatureFlags3);
            case 10:
                in.swiggy.address.formV2.statemanagers.j jVar2 = (in.swiggy.address.formV2.statemanagers.j) vVar.f40403g.get();
                jVar2.getClass();
                return jVar2.o.b;
            case 11:
                in.swiggy.address.formV2.statemanagers.j jVar3 = (in.swiggy.address.formV2.statemanagers.j) vVar.f40403g.get();
                jVar3.getClass();
                return jVar3.o.f28033d;
            case 12:
                kotlinx.coroutines.flow.p0 p0Var8 = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                in.swiggy.address.formV2.statemanagers.voiceDirections.a aVar5 = (in.swiggy.address.formV2.statemanagers.voiceDirections.a) vVar.n.get();
                in.swiggy.android.commons.utils.s sVar4 = (in.swiggy.android.commons.utils.s) vVar.f40400d.get();
                in.swiggy.address.formV2.analytics.b bVar7 = (in.swiggy.address.formV2.analytics.b) vVar.f40402f.get();
                p0Var8.getClass();
                aVar5.getClass();
                sVar4.getClass();
                bVar7.getClass();
                return new in.swiggy.address.formV2.statemanagers.e(((AddressFormConfig) p0Var8.getValue()).getAddress(), (AddressFormConfig) p0Var8.getValue(), aVar5, sVar4, bVar7);
            case 13:
                return new in.swiggy.address.formV2.statemanagers.voiceDirections.f((Application) w1Var.f40460e.f27364a, new in.swiggy.android.tejas.feature.voiceDirections.repository.b(in.swiggy.android.tejas.feature.trackv3.b.s((Retrofit) w1Var.e8.get())), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.s) vVar.f40400d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 14:
                in.swiggy.address.formV2.statemanagers.j jVar4 = (in.swiggy.address.formV2.statemanagers.j) vVar.f40403g.get();
                jVar4.getClass();
                in.swiggy.address.formV2.statemanagers.i iVar2 = jVar4.o;
                com.facebook.appevents.internal.e.i(iVar2);
                return iVar2;
            case 15:
                in.swiggy.address.formV2.statemanagers.h hVar2 = (in.swiggy.address.formV2.statemanagers.h) vVar.f40406j.get();
                hVar2.getClass();
                in.swiggy.address.formV2.statemanagers.f fVar2 = hVar2.n;
                com.facebook.appevents.internal.e.i(fVar2);
                return fVar2;
            case 16:
                in.swiggy.address.formV2.statemanagers.r rVar2 = (in.swiggy.address.formV2.statemanagers.r) vVar.f40409m.get();
                rVar2.getClass();
                in.swiggy.address.formV2.statemanagers.p pVar2 = rVar2.f28082m;
                com.facebook.appevents.internal.e.i(pVar2);
                return pVar2;
            case 17:
                in.swiggy.address.formV2.statemanagers.e eVar2 = (in.swiggy.address.formV2.statemanagers.e) ((dagger.internal.e) vVar.p).get();
                eVar2.getClass();
                in.swiggy.address.formV2.statemanagers.c cVar2 = eVar2.f28007h;
                com.facebook.appevents.internal.e.i(cVar2);
                return cVar2;
            case 18:
                kotlinx.coroutines.flow.p0 p0Var9 = (kotlinx.coroutines.flow.p0) vVar.f40399c.get();
                in.swiggy.address.formV2.repository.addressImages.b bVar8 = (in.swiggy.address.formV2.repository.addressImages.b) vVar.v.get();
                in.swiggy.android.repositories.interfaces.a aVar6 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                Application application = (Application) w1Var.f40460e.f27364a;
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.s sVar5 = (in.swiggy.android.commons.utils.s) vVar.f40400d.get();
                IFeatureFlags iFeatureFlags4 = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.address.formV2.statemanagers.f fVar3 = (in.swiggy.address.formV2.statemanagers.f) vVar.r.get();
                in.swiggy.address.formV2.analytics.b bVar9 = (in.swiggy.address.formV2.analytics.b) vVar.f40402f.get();
                p0Var9.getClass();
                bVar8.getClass();
                aVar6.getClass();
                application.getClass();
                kVar.getClass();
                sVar5.getClass();
                iFeatureFlags4.getClass();
                fVar3.getClass();
                bVar9.getClass();
                return new in.swiggy.address.formV2.statemanagers.buildingPhoto.g(((AddressFormConfig) p0Var9.getValue()).getAddress(), (AddressFormConfig) p0Var9.getValue(), bVar8, aVar6, application, kVar, sVar5, iFeatureFlags4, fVar3, bVar9);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.address.formV2.repository.addressImages.c((in.swiggy.address.formV2.repository.addressImages.a) vVar.u.get());
            case 20:
                return (in.swiggy.address.formV2.repository.addressImages.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.e8.get(), in.swiggy.address.formV2.repository.addressImages.a.class);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object c() {
        w wVar = (w) this.f39818d;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return new in.swiggy.android.tejas.feature.address.v2.usecase.b(w1Var.d());
                }
                defpackage.e.d(i2);
                return null;
            }
            AddressFragment addressFragment = (AddressFragment) wVar.f40449d;
            com.moengage.core.internal.repository.e eVar = new com.moengage.core.internal.repository.e();
            in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
            addressFragment.getClass();
            aVar.getClass();
            return new in.swiggy.android.activityservices.impl.b(addressFragment, eVar, ((in.swiggy.android.dependencyconfig.d) aVar).a());
        }
        in.swiggy.android.mvvm.viewmodels.account.i iVar = new in.swiggy.android.mvvm.viewmodels.account.i((in.swiggy.android.activityservices.impl.b) wVar.f40448c.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
        w1 w1Var2 = wVar.b;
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
        iVar.G = (in.swiggy.android.tejas.feature.address.v2.usecase.b) ((k) wVar.f40451f).get();
        iVar.H = (in.swiggy.android.mvvm.e) w1Var2.G5.get();
        iVar.I = w1Var2.v();
        new in.swiggy.android.tejas.feature.address.v2.usecase.f(w1Var2.d());
        iVar.J = new in.swiggy.android.tejas.shareaddress.usecase.a(new in.swiggy.android.tejas.shareaddress.repository.b(in.swiggy.android.launchApi.aggregated.b.n((Retrofit) w1Var2.R5.get())));
        iVar.K = (IFeatureFlags) w1Var2.f40463h.get();
        iVar.L = new androidx.camera.core.imagecapture.k(new in.swiggy.dls.do_component_kit.offerwidget.v3.d(new com.moengage.core.internal.repository.e(), 3), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.swiggylocation.base.a) w1Var2.f40468m.get());
        iVar.M = (in.swiggy.android.utils.w) w1Var2.Y1.get();
        iVar.N = (in.swiggy.android.swiggylocation.base.a) w1Var2.f40468m.get();
        iVar.b2 = dagger.internal.b.a((dagger.internal.c) wVar.f40453h);
        return iVar;
    }

    private final Object d() {
        r rVar = (r) this.f39818d;
        int i2 = this.f39817c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new m(this.b, rVar, 2);
            }
            defpackage.e.d(i2);
            return null;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
        w1 w1Var = rVar.b;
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
        n0VarA.b(BookingCardListFragment.class, (k) rVar.f40209c);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object e() {
        z zVar = (z) this.f39818d;
        w1 w1Var = zVar.b;
        w1 w1Var2 = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                in.swiggy.android.dobookinglist.viewmodels.a aVar = new in.swiggy.android.dobookinglist.viewmodels.a((String) zVar.f40659c.get(), new in.swiggy.android.dobookinglist.usecases.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), new androidx.camera.camera2.internal.f2((in.swiggy.android.dobookinglist.api.a) zVar.f40660d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) zVar.f40661e.get()), (in.swiggy.android.tejas.api.c) zVar.f40662f.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 1))));
                aVar.t = (dagger.b) ((dagger.internal.c) zVar.f40668l).f27364a;
                aVar.u = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVar.v = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVar.w = new in.swiggy.android.doutils.viewmodels.a();
                aVar.x = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                aVar.y = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                aVar.z = (dagger.b) ((dagger.internal.c) zVar.f40669m).f27364a;
                aVar.A = (in.swiggy.android.mndutils.interfaces.p) zVar.f40663g.get();
                aVar.B = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar.C = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                aVar.F = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                return aVar;
            case 1:
                return "DO-UpcomingBookings";
            case 2:
                return (in.swiggy.android.dobookinglist.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var2.Z2.get(), in.swiggy.android.dobookinglist.api.a.class);
            case 3:
                return i9.j((fa) w1Var2.r8.get());
            case 4:
                return in.swiggy.android.config.e.d((fa) w1Var2.r8.get());
            case 5:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) zVar.f40663g.get());
            case 6:
                return new in.swiggy.android.discovery.navigation.b();
            case 7:
                in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var2.e1.get();
                BookingCardListFragment bookingCardListFragment = (BookingCardListFragment) zVar.f40666j;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var2.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                aVar2.getClass();
                bookingCardListFragment.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                aVar3.getClass();
                return new in.swiggy.android.discovery.services.a(aVar2, bookingCardListFragment, cVar, sharedPreferences, "", aVar3);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object f() {
        f0 f0Var = (f0) this.f39818d;
        int i2 = this.f39817c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) f0Var.f39573d);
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

    private final Object g() {
        s0 s0Var = (s0) this.f39818d;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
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
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) ((g1) s0Var.f40252e).X.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((k) s0Var.f40253f), dagger.internal.b.a((k) s0Var.f40254g), dagger.internal.b.a((k) s0Var.f40255h), dagger.internal.b.a((k) s0Var.f40256i), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((k) s0Var.f40257j), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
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

    private final Object h() {
        x xVar = (x) this.f39818d;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
        if (i2 != 0) {
            if (i2 == 1) {
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            }
            if (i2 == 2) {
                return g.f((fa) w1Var.r8.get());
            }
            if (i2 == 3) {
                return i9.l((fa) w1Var.r8.get());
            }
            if (i2 == 4) {
                return new in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a((MenuOutletSelectorFragment) xVar.f40522d);
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a aVar = new in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a((IFeatureFlags) w1Var.f40463h.get());
        w1 w1Var2 = xVar.b;
        aVar.f56635m = new in.swiggy.android.tejas.feature.menu.outletselector.a(w1Var2.I(), w1Var2.J(), (in.swiggy.android.tejas.api.c) xVar.f40521c.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.commons.transformers.c) xVar.f40524f.get(), (in.swiggy.android.tejas.commons.transformers.c) xVar.f40525g.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
        aVar.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        aVar.o = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        aVar.p = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        aVar.q = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        aVar.r = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
        aVar.s = (in.swiggy.grouporder.a) w1Var2.V1.get();
        return aVar;
    }

    private final Object i() {
        x xVar = (x) this.f39818d;
        g1 g1Var = (g1) xVar.f40523e;
        w1 w1Var = xVar.b;
        int i2 = 1;
        int i3 = this.f39817c;
        if (i3 != 0) {
            w1 w1Var2 = this.b;
            if (i3 == 1) {
                return i9.j((fa) w1Var2.r8.get());
            }
            if (i3 == 2) {
                return in.swiggy.android.config.e.d((fa) w1Var2.r8.get());
            }
            if (i3 == 3) {
                return "VOUCHER_HALF_CARD";
            }
            if (i3 == 4) {
                return in.swiggy.android.feature.suggester.fragment.a.m((in.swiggy.android.feature.web.a) w1Var2.e1.get(), (VoucherDetailCardFragment) xVar.f40522d, (in.swiggy.android.deeplink.c) w1Var2.j3.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get());
            }
            defpackage.e.d(i3);
            return null;
        }
        boolean z = false;
        in.swiggy.android.dovoucher.viewmodels.p pVar = new in.swiggy.android.dovoucher.viewmodels.p(new androidx.camera.camera2.internal.f2((in.swiggy.android.dovoucher.api.b) g1Var.d2.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) xVar.f40521c.get()), (in.swiggy.android.tejas.api.c) xVar.f40524f.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2)), new androidx.camera.camera2.internal.f2((in.swiggy.android.dovoucher.api.a) g1Var.e2.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) xVar.f40521c.get()), (in.swiggy.android.tejas.api.c) xVar.f40524f.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2)), (String) xVar.f40525g.get());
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

    private final Object j() {
        e1 e1Var = (e1) this.f39818d;
        w1 w1Var = e1Var.b;
        w1 w1Var2 = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                in.swiggy.android.docamerapaybill.viewmodels.e eVar = new in.swiggy.android.docamerapaybill.viewmodels.e((String) e1Var.f39502c.get(), new in.swiggy.android.docamerapaybill.repository.d((in.swiggy.android.dineout.api.d) e1Var.f39503d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) e1Var.f39505f.get()), (in.swiggy.android.tejas.api.c) e1Var.f39506g.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 1)), (dagger.b) e1Var.f39504e.f27364a, (dagger.b) e1Var.f39508i.f27364a, (dagger.b) e1Var.f39509j.f27364a, (dagger.b) e1Var.f39510k.f27364a, (dagger.b) e1Var.f39511l.f27364a, dagger.internal.b.a(w1Var2.S));
                eVar.f45453k = new in.swiggy.android.doutils.viewmodels.a();
                eVar.f45454l = (in.swiggy.android.discovery.services.d) e1Var.p.get();
                eVar.f45455m = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                eVar.n = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                eVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                eVar.p = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                eVar.q = in.swiggy.android.config.e.k();
                eVar.r = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                eVar.s = (in.swiggy.android.discovery.services.a) e1Var.q.get();
                eVar.t = (in.swiggy.android.mndutils.interfaces.p) e1Var.f39507h.get();
                eVar.u = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                eVar.v = dagger.internal.b.a(w1Var.f40463h);
                eVar.w = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                return eVar;
            case 1:
                return "DO-ScanScreen";
            case 2:
                return (in.swiggy.android.dineout.api.d) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var2.Z2.get(), in.swiggy.android.dineout.api.d.class);
            case 3:
                return i9.j((fa) w1Var2.r8.get());
            case 4:
                return in.swiggy.android.config.e.d((fa) w1Var2.r8.get());
            case 5:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) e1Var.f39507h.get());
            case 6:
                return new in.swiggy.android.discovery.navigation.b();
            case 7:
                return new in.swiggy.android.discovery.services.d((String) e1Var.f39502c.get());
            case 8:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var2.e1.get();
                CameraFragment cameraFragment = (CameraFragment) e1Var.f39512m;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var2.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                aVar.getClass();
                cameraFragment.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                aVar2.getClass();
                return new in.swiggy.android.discovery.services.a(aVar, cameraFragment, cVar, sharedPreferences, "", aVar2);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object k() {
        z zVar = (z) this.f39818d;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                zVar.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
                w1 w1Var2 = zVar.b;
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
                n0VarA.b(ChatBotScreenFragment.class, (k) zVar.f40667k);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new m(w1Var, zVar, 4);
            case 2:
                return new in.swiggy.android.dochatbot.viewmodels.k();
            case 3:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 4:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 5:
                return Boolean.FALSE;
            case 6:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) zVar.f40663g.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) zVar.f40664h.get());
            case 7:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) zVar.f40662f.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 8:
                ChatBotScreenActivity chatBotScreenActivity = (ChatBotScreenActivity) zVar.f40666j;
                chatBotScreenActivity.getClass();
                return chatBotScreenActivity;
            case 9:
                return i9.e((AppCompatActivity) zVar.f40662f.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 10:
                return new in.swiggy.android.menucommons.datamodel.h1();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object l() {
        g1 g1Var = (g1) this.f39818d;
        int i2 = 1;
        int i3 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39817c;
        switch (i4) {
            case 0:
                g1Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(117);
                w1 w1Var2 = g1Var.f39619c;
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
                n0VarA.b(CartLynxFragment.class, g1Var.f39620d);
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, g1Var.f39621e);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, g1Var.f39622f);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, g1Var.f39623g);
                n0VarA.b(TooltipHighlightFragment.class, g1Var.f39624h);
                n0VarA.b(LynxFragment.class, g1Var.f39625i);
                n0VarA.b(LocationAddressHalfFragment.class, g1Var.f39626j);
                n0VarA.b(V2CustomizationHalfFragment.class, g1Var.f39627k);
                n0VarA.b(SingleStepCustomizationFragment.class, g1Var.f39628l);
                n0VarA.b(OfferInfoPopupFragment.class, g1Var.f39629m);
                n0VarA.b(VoiceSearchHalfCardFragment.class, g1Var.n);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, g1Var.o);
                n0VarA.b(InstamartVariantSelectionFragment.class, g1Var.p);
                n0VarA.b(GiftingIMVariantSelectionFragment.class, g1Var.q);
                n0VarA.b(IMFeedbackFragment.class, g1Var.r);
                n0VarA.b(ComboCustomisationBottomSheet.class, g1Var.s);
                n0VarA.b(MenuComboPdpFragment.class, g1Var.t);
                n0VarA.b(OfferHalfCardFragment.class, g1Var.u);
                n0VarA.b(CouponLessOfferSuccessFragment.class, g1Var.v);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, g1Var.w);
                n0VarA.b(CollectionFragment.class, g1Var.x);
                n0VarA.b(DiscoveryFragment.class, g1Var.y);
                n0VarA.b(DiscoveryWrapperFragment.class, g1Var.z);
                n0VarA.b(CollectionViewPagerFragment.class, g1Var.A);
                n0VarA.b(MenuOutletSelectorFragment.class, g1Var.B);
                n0VarA.b(MenuV4CouponCardBottomSheetFragment.class, g1Var.C);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, g1Var.D);
                n0VarA.b(CalendarBottomSheetFragment.class, g1Var.E);
                n0VarA.b(VegPopupSelectionFragment.class, g1Var.F);
                n0VarA.b(SplitPageOverlayFragment.class, g1Var.G);
                n0VarA.b(ItemPassInvalidHalfCardFragment.class, g1Var.H);
                n0VarA.b(PCFilterSeeAllBottomSheet.class, g1Var.I);
                n0VarA.b(VoucherDetailCardFragment.class, g1Var.J);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new d0(w1Var, g1Var, 27);
            case 2:
                return new t5(w1Var, g1Var, i3);
            case 3:
                return new d0(w1Var, g1Var, 28);
            case 4:
                return new t5(w1Var, g1Var, i2);
            case 5:
                return new d0(w1Var, g1Var, 12);
            case 6:
                return new d0(w1Var, g1Var, 7);
            case 7:
                return new d0(w1Var, g1Var, 6);
            case 8:
                return new d0(w1Var, g1Var, 2);
            case 9:
                return new d0(w1Var, g1Var, 11);
            case 10:
                return new i0(w1Var, g1Var, i3);
            case 11:
                return new d0(w1Var, g1Var, 13);
            case 12:
                return new d0(w1Var, g1Var, 9);
            case 13:
                return new d0(w1Var, g1Var, 5);
            case 14:
                return new d0(w1Var, g1Var, i3);
            case 15:
                return new d0(w1Var, g1Var, 4);
            case 16:
                return new d0(w1Var, g1Var, i2);
            case 17:
                return new d0(w1Var, g1Var, 8);
            case 18:
                return new g0(0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new d0(w1Var, g1Var, 10);
            case 20:
                return new d0(w1Var, g1Var, 3);
            case 21:
                return new d0(w1Var, g1Var, 16);
            case 22:
                return new d0(w1Var, g1Var, 18);
            case 23:
                return new d0(w1Var, g1Var, 19);
            case 24:
                return new d0(w1Var, g1Var, 17);
            case 25:
                return new d0(w1Var, g1Var, 22);
            case 26:
                return new d0(w1Var, g1Var, 15);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new d0(w1Var, g1Var, 20);
            case 28:
                return new d0(w1Var, g1Var, 14);
            case 29:
                return new d0(w1Var, g1Var, 25);
            case 30:
                return new d0(w1Var, g1Var, 24);
            case 31:
                return new d0(w1Var, g1Var, 21);
            case 32:
                return new d0(w1Var, g1Var, 23);
            case 33:
                return new d0(w1Var, g1Var, 26);
            case 34:
                com.moengage.core.internal.repository.e eVar = g1Var.f39618a;
                return new in.swiggy.android.commonsui.rv.b();
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                com.moengage.core.internal.repository.e eVar2 = g1Var.f39618a;
                return new in.swiggy.android.commonsui.rv.c();
            case 36:
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar.getClass();
                return new in.swiggy.android.utils.croutons.b(aVar);
            case 37:
                in.swiggy.android.feature.home.helpers.c cVar = new in.swiggy.android.feature.home.helpers.c();
                w1 w1Var3 = g1Var.f39619c;
                cVar.f49043a = new in.swiggy.android.tejas.feature.locationbased.f(in.swiggy.android.launchApi.aggregated.b.u((Retrofit) w1Var3.k2.get()), new in.swiggy.android.tejas.feature.locationbased.g(new in.swiggy.android.tejas.feature.locationbased.e(new in.swiggy.android.tejas.feature.locationbased.dash.c(), new in.swiggy.android.tejas.feature.locationbased.select.network.f(in.swiggy.android.config.e.k()))));
                cVar.b = (io.reactivex.processors.a) w1Var3.H9.get();
                cVar.f49044c = (SharedPreferences) w1Var3.f40459d.get();
                cVar.f49045d = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                cVar.f49046e = (in.swiggy.android.analytics.firebase.b) w1Var3.L.get();
                cVar.f49047f = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                cVar.f49048g = (in.swiggy.android.feature.splash.a) g1Var.O.get();
                cVar.f49049h = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                cVar.f49050i = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                return cVar;
            case 38:
                in.swiggy.android.feature.splash.a aVar2 = new in.swiggy.android.feature.splash.a((SharedPreferences) w1Var.f40459d.get());
                return aVar2;
            case 39:
                g1Var.getClass();
                return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.o()), in.swiggy.android.config.e.c((Application) g1Var.f39619c.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
            case 40:
                return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) g1Var.S.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return g.b((AppCompatActivity) g1Var.R.get());
            case 42:
                in.swiggy.android.navigation.a aVar3 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var4 = g1Var.f39619c;
                aVar3.o = dagger.internal.b.a(w1Var4.V2);
                aVar3.p = (io.reactivex.processors.a) w1Var4.M.get();
                return aVar3;
            case 43:
                return new in.swiggy.android.commonapp.providers.a((ICartServiceProvider) g1Var.T.get());
            case 44:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) g1Var.W.get());
            case 45:
                return new in.swiggy.android.discovery.navigation.b();
            case 46:
                return in.swiggy.android.dagger.appanalytics.b.e((in.swiggy.android.navigation.a) g1Var.U.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 47:
                return in.swiggy.android.dagger.appanalytics.b.l((in.swiggy.android.navigation.a) g1Var.U.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return in.swiggy.android.dagger.gifting.a.i((in.swiggy.android.navigation.a) g1Var.U.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 49:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) g1Var.p0.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) g1Var.A0.get());
            case 50:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) g1Var.R.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 51:
                return i9.e((AppCompatActivity) g1Var.R.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 52:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) g1Var.R.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) g1Var.c1.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) g1Var.T.get());
                w1 w1Var5 = g1Var.f39619c;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var5.X1.get();
                gVar.q = w1Var5.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var5.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var5.w3.get();
                return gVar;
            case 53:
                CollectionActivity collectionActivity = g1Var.b;
                collectionActivity.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(collectionActivity);
            case 54:
                return Boolean.FALSE;
            case 55:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 56:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.d((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 57:
                return new in.swiggy.android.splashcommon.b(dagger.internal.b.a(w1Var.s));
            case 58:
                return new in.swiggy.android.discovery.backToTop.b((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 59:
                return in.swiggy.android.dagger.appanalytics.b.j((AppCompatActivity) g1Var.R.get(), (in.swiggy.android.giftingCart.d) g1Var.C0.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) g1Var.T1.f27364a);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.feature.dineout.loyalty.e();
            case 61:
                return new in.swiggy.android.instamart.utils.f();
            case 62:
                return new in.swiggy.android.splashrevamped.b(dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(w1Var.f40463h), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                in.swiggy.android.dodineoutwidgets.viewmodels.h hVar = new in.swiggy.android.dodineoutwidgets.viewmodels.h(dagger.internal.b.a(w1Var.f40459d), dagger.internal.b.a(w1Var.N), dagger.internal.b.a(w1Var.f40463h));
                hVar.f46793d = dagger.internal.b.a(g1Var.X);
                w1 w1Var6 = g1Var.f39619c;
                hVar.f46794e = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                hVar.f46795f = dagger.internal.b.a(w1Var6.o);
                hVar.f46796g = dagger.internal.b.a(w1Var6.v9);
                return hVar;
            case 64:
                return (in.swiggy.android.dovoucher.api.b) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.dovoucher.api.b.class);
            case 65:
                return (in.swiggy.android.dovoucher.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.dovoucher.api.a.class);
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object m() {
        x0 x0Var = (x0) this.f39818d;
        w1 w1Var = x0Var.b;
        w1 w1Var2 = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(86);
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
                n0VarA.b(CombinedInventoryFragment.class, (k) x0Var.f40531e);
                n0VarA.b(OfferAlertDialogFragment.class, (k) x0Var.f40532f);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new h1(w1Var2, x0Var, 0);
            case 2:
                return new h1(w1Var2, x0Var, 1);
            case 3:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var2.p0.get());
            case 4:
                return i9.c((in.swiggy.android.imCart.y) w1Var2.ca.get(), (in.swiggy.android.cartkit.interfaces.a) x0Var.f40534h.get(), (ICartService) w1Var2.fa.get(), (in.swiggy.android.giftingCart.e) w1Var2.Y9.get(), (in.swiggy.android.discovery.gifting.b) x0Var.f40535i.get());
            case 5:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) ((dagger.internal.e) x0Var.f40530d).get(), (ICartService) w1Var2.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.analytics.impl.a) w1Var2.Q.get(), (SharedPreferences) w1Var2.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var2.W1.get(), (IMroCartService) w1Var2.p0.get());
            case 6:
                return i9.e((AppCompatActivity) ((dagger.internal.e) x0Var.f40530d).get(), (in.swiggy.android.deeplink.c) w1Var2.j3.get());
            case 7:
                return Boolean.FALSE;
            case 8:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var2.e1.get(), new com.moengage.core.internal.repository.e(), w1Var2.B0(), (in.swiggy.android.apputils.e) w1Var2.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var2.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var2.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var2.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var2.J6.get(), (IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.apputils.e) w1Var2.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var2.s3.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var2.f40458c.get());
                aVar.o = dagger.internal.b.a(w1Var.V2);
                aVar.p = (io.reactivex.processors.a) w1Var.M.get();
                return aVar;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object n() {
        j1 j1Var = (j1) this.f39818d;
        int i2 = 1;
        w1 w1Var = this.b;
        int i3 = this.f39817c;
        switch (i3) {
            case 0:
                return new in.swiggy.android.compose.screen.host.c2();
            case 1:
                in.swiggy.android.compose.screen.host.a2 a2Var = (in.swiggy.android.compose.screen.host.a2) j1Var.f39786e.get();
                a2Var.getClass();
                return a2Var;
            case 2:
                return new in.swiggy.android.compose.screen.host.a2();
            case 3:
                in.swiggy.android.compose.screen.host.a2 a2Var2 = (in.swiggy.android.compose.screen.host.a2) j1Var.f39786e.get();
                a2Var2.getClass();
                return a2Var2;
            case 4:
                return new in.swiggy.android.compose.navigation.b();
            case 5:
                return new in.swiggy.android.compose.navigation.a((in.swiggy.android.compose.navigation.h) j1Var.f39791j.get(), (in.swiggy.android.compose.navigation.b) j1Var.f39789h.get());
            case 6:
                return new in.swiggy.android.compose.navigation.h((AppCompatActivity) j1Var.f39790i.get());
            case 7:
                ComposeHostActivity composeHostActivity = j1Var.f39783a;
                composeHostActivity.getClass();
                return composeHostActivity;
            case 8:
                return new in.swiggy.android.compose.navigation.d((in.swiggy.android.compose.navigation.h) j1Var.f39791j.get(), (in.swiggy.android.compose.screen.host.v2) j1Var.f39794m.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 9:
                return new in.swiggy.android.compose.screen.host.v2((in.swiggy.android.deeplink.c) w1Var.j3.get(), (AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.compose.navigation.b) j1Var.f39789h.get(), (in.swiggy.android.compose.screen.host.a2) j1Var.f39788g.get(), (in.swiggy.android.compose.screen.host.w2) j1Var.f39793l.get(), (in.swiggy.android.compose.navigation.h) j1Var.f39791j.get());
            case 10:
                return new in.swiggy.android.compose.screen.host.w2();
            case 11:
                j1Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(97);
                w1 w1Var2 = j1Var.b;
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
                n0VarA.b(RestaurantListingFragment.class, j1Var.o);
                n0VarA.b(V2CustomizationHalfFragment.class, j1Var.p);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, j1Var.q);
                n0VarA.b(SingleStepCustomizationFragment.class, j1Var.r);
                n0VarA.b(ComboCustomisationBottomSheet.class, j1Var.s);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, j1Var.t);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, j1Var.u);
                n0VarA.b(OfferInfoPopupFragment.class, j1Var.v);
                n0VarA.b(VegPopupSelectionFragment.class, j1Var.w);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, j1Var.x);
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, j1Var.y);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, j1Var.z);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, j1Var.A);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 12:
                return new v0(w1Var, j1Var, 5);
            case 13:
                return new v0(w1Var, j1Var, i2);
            case 14:
                return new v0(w1Var, j1Var, 4);
            case 15:
                return new v0(w1Var, j1Var, 6);
            case 16:
                return new v0(w1Var, j1Var, 0);
            case 17:
                return new v0(w1Var, j1Var, 3);
            case 18:
                return new v0(w1Var, j1Var, 2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new i0(w1Var, j1Var, i2);
            case 20:
                return new v0(w1Var, j1Var, 7);
            case 21:
                return new v0(w1Var, j1Var, 8);
            case 22:
                return new v0(w1Var, j1Var, 11);
            case 23:
                return new v0(w1Var, j1Var, 9);
            case 24:
                return new v0(w1Var, j1Var, 10);
            case 25:
                return i9.j((fa) w1Var.r8.get());
            case 26:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return g.f((fa) w1Var.r8.get());
            case 28:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 29:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var3 = j1Var.b;
                aVar.o = dagger.internal.b.a(w1Var3.V2);
                aVar.p = (io.reactivex.processors.a) w1Var3.M.get();
                return aVar;
            case 30:
                ComposeHostActivity composeHostActivity2 = j1Var.f39783a;
                composeHostActivity2.getClass();
                in.swiggy.android.permission.b bVar = composeHostActivity2.f33885k;
                com.facebook.appevents.internal.e.i(bVar);
                return bVar;
            case 31:
                return new in.swiggy.android.restaurantlistingpage.g();
            default:
                defpackage.e.d(i3);
                return null;
        }
    }

    private final Object o() {
        l1 l1Var = (l1) this.f39818d;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                in.swiggy.android.dish.pdp.viewmodels.h hVar = new in.swiggy.android.dish.pdp.viewmodels.h();
                w1 w1Var2 = l1Var.b;
                hVar.f43770k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                hVar.f43771l = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                hVar.f43772m = (SharedPreferences) w1Var2.f40459d.get();
                hVar.n = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                hVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                hVar.p = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
                hVar.q = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
                hVar.r = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) l1Var.f39858d.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((k) l1Var.f39862h), dagger.internal.b.a((k) l1Var.f39863i), dagger.internal.b.a((k) l1Var.f39864j), dagger.internal.b.a((k) l1Var.f39865k), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((k) l1Var.f39866l), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
                hVar.y = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
                hVar.z = (IFeatureFlags) w1Var2.f40463h.get();
                hVar.A = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                hVar.B = (in.swiggy.android.apputils.f) w1Var2.H5.get();
                return hVar;
            case 1:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) l1Var.f39857c.get());
            case 2:
                return new in.swiggy.android.discovery.navigation.b();
            case 3:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 4:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 5:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 6:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 7:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 8:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) l1Var.f39860f;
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

    private final Object p() {
        f0 f0Var = (f0) this.f39818d;
        int i2 = this.f39817c;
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

    private final Object q() {
        l lVar = (l) this.f39818d;
        w1 w1Var = lVar.b;
        OrderDetailsFragment orderDetailsFragment = (OrderDetailsFragment) lVar.f39850e;
        int i2 = this.f39817c;
        if (i2 != 0) {
            if (i2 == 1) {
                in.swiggy.android.dash.orderdetails.a aVar = new in.swiggy.android.dash.orderdetails.a(orderDetailsFragment, (IFeatureFlags) w1Var.f40463h.get());
                aVar.f40837c = (in.swiggy.android.navigation.a) ((y1) lVar.f39851f).q.get();
                return aVar;
            }
            if (i2 == 2) {
                return new io.reactivex.disposables.a();
            }
            if (i2 == 3) {
                in.swiggy.android.tejas.feature.order.f fVar = new in.swiggy.android.tejas.feature.order.f(new in.swiggy.android.tejas.feature.order.e((in.swiggy.android.tejas.commons.transformers.c) lVar.f39853h.get()));
                in.swiggy.android.tejas.feature.order.c cVar = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                return fVar;
            }
            if (i2 == 4) {
                in.swiggy.android.tejas.feature.order.d dVar = new in.swiggy.android.tejas.feature.order.d(in.swiggy.android.config.e.k());
                in.swiggy.android.tejas.feature.order.c cVar2 = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                return dVar;
            }
            if (i2 != 5) {
                defpackage.e.d(i2);
                return null;
            }
            in.swiggy.android.tejas.feature.orderdetails.c cVar3 = new in.swiggy.android.tejas.feature.orderdetails.c();
            in.swiggy.android.tejas.feature.orderdetails.b bVar = in.swiggy.android.tejas.feature.orderdetails.b.INSTANCE;
            return cVar3;
        }
        in.swiggy.android.dash.orderdetails.a aVar2 = (in.swiggy.android.dash.orderdetails.a) lVar.f39848c.get();
        w1 w1Var2 = this.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        in.swiggy.android.commonsui.view.fonts.d dVar2 = (in.swiggy.android.commonsui.view.fonts.d) w1Var2.u5.get();
        io.reactivex.disposables.a aVar3 = (io.reactivex.disposables.a) lVar.f39849d.get();
        in.swiggy.android.tejas.feature.orderdetails.a aVar4 = new in.swiggy.android.tejas.feature.orderdetails.a(new in.swiggy.android.tejas.feature.order.b(w1Var.C(), (in.swiggy.android.tejas.commons.transformers.c) lVar.f39854i.get()), (in.swiggy.android.tejas.commons.transformers.c) lVar.f39855j.get());
        in.swiggy.android.commons.utils.contextservice.c cVar4 = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        in.swiggy.android.tejas.feature.order.refund.c cVar5 = new in.swiggy.android.tejas.feature.order.refund.c(in.swiggy.android.food.pageviewmodels.a0.u((Retrofit) w1Var2.W.get()), in.swiggy.android.launchApi.aggregated.b.r((Retrofit) w1Var2.c6.get()));
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
        orderDetailsFragment.getClass();
        aVar2.getClass();
        kVar.getClass();
        dVar2.getClass();
        aVar3.getClass();
        cVar4.getClass();
        aVar5.getClass();
        sharedPreferences.getClass();
        Bundle arguments = orderDetailsFragment.getArguments();
        DashOrderDetails dashOrderDetails = arguments != null ? (DashOrderDetails) arguments.getParcelable("ORDER_DETAILS") : null;
        Bundle arguments2 = orderDetailsFragment.getArguments();
        boolean z = arguments2 != null ? arguments2.getBoolean("REFUNDS", false) : false;
        if (dashOrderDetails == null) {
            Bundle arguments3 = orderDetailsFragment.getArguments();
            in.swiggy.android.dash.orderdetails.viewmodels.t tVar = new in.swiggy.android.dash.orderdetails.viewmodels.t(aVar2, kVar, dVar2, aVar3, cVar4, arguments3 != null ? arguments3.getString("ORDER_ID") : null, aVar5, cVar5, sharedPreferences, z);
            tVar.n = aVar4;
            tVar.e();
            return tVar;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.t tVar2 = new in.swiggy.android.dash.orderdetails.viewmodels.t(aVar2, kVar, dVar2, aVar3, cVar4, dashOrderDetails.getOrderId(), aVar5, cVar5, sharedPreferences, z);
        tVar2.f40914a.f(kVar.d(in.swiggy.android.commonsui.ui.n.order_number, dashOrderDetails.getOrderId()));
        tVar2.f40919g = dashOrderDetails;
        tVar2.a(dashOrderDetails);
        if (z) {
            tVar2.u.f40932c.f(false);
            tVar2.d();
        }
        return tVar2;
    }

    private final Object r() {
        w wVar = (w) this.f39818d;
        int i2 = this.f39817c;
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

    private final Object s() {
        f0 f0Var = (f0) this.f39818d;
        int i2 = this.f39817c;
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

    private final Object t() {
        w wVar = (w) this.f39818d;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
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

    private final Object u() {
        a0 a0Var = (a0) this.f39818d;
        int i2 = this.f39817c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) a0Var.f39300d.get());
            }
            if (i2 == 2) {
                return new in.swiggy.android.discovery.navigation.b();
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.mxn.instamart.grid.viewModel.c cVar = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) ((dagger.internal.e) a0Var.f39301e).get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        w1 w1Var2 = (w1) a0Var.b;
        cVar.f59823h = dagger.internal.b.a(w1Var2.f40459d);
        cVar.f59824i = dagger.internal.b.a(w1Var2.E3);
        cVar.f59825j = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
        return cVar;
    }

    private final Object v() {
        x xVar = (x) this.f39818d;
        n nVar = (n) xVar.f40523e;
        w1 w1Var = xVar.b;
        int i2 = 1;
        int i3 = this.f39817c;
        if (i3 != 0) {
            w1 w1Var2 = this.b;
            if (i3 == 1) {
                return i9.j((fa) w1Var2.r8.get());
            }
            if (i3 == 2) {
                return in.swiggy.android.config.e.d((fa) w1Var2.r8.get());
            }
            if (i3 == 3) {
                return "VOUCHER_HALF_CARD";
            }
            if (i3 == 4) {
                return in.swiggy.android.feature.suggester.fragment.a.m((in.swiggy.android.feature.web.a) w1Var2.e1.get(), (VoucherDetailCardFragment) xVar.f40522d, (in.swiggy.android.deeplink.c) w1Var2.j3.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get());
            }
            defpackage.e.d(i3);
            return null;
        }
        boolean z = false;
        in.swiggy.android.dovoucher.viewmodels.p pVar = new in.swiggy.android.dovoucher.viewmodels.p(new androidx.camera.camera2.internal.f2((in.swiggy.android.dovoucher.api.b) nVar.s.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) xVar.f40521c.get()), (in.swiggy.android.tejas.api.c) xVar.f40524f.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2)), new androidx.camera.camera2.internal.f2((in.swiggy.android.dovoucher.api.a) nVar.t.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) xVar.f40521c.get()), (in.swiggy.android.tejas.api.c) xVar.f40524f.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2)), (String) xVar.f40525g.get());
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

    private final Object w() {
        y1 y1Var = (y1) this.f39818d;
        int i2 = 10;
        int i3 = 0;
        w1 w1Var = this.b;
        int i4 = this.f39817c;
        switch (i4) {
            case 0:
                y1Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(97);
                w1 w1Var2 = y1Var.b;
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
                n0VarA.b(TimeLineFragment.class, y1Var.f40597c);
                n0VarA.b(TrackingFragment.class, y1Var.f40598d);
                n0VarA.b(ExpandedMapFragment.class, y1Var.f40599e);
                n0VarA.b(OrderDetailsFragment.class, y1Var.f40600f);
                n0VarA.b(ItemDetailFragment.class, y1Var.f40601g);
                n0VarA.b(AlternativeSelectionFragment.class, y1Var.f40602h);
                n0VarA.b(ExpandedImageFragment.class, y1Var.f40603i);
                n0VarA.b(FeedbackFragment.class, y1Var.f40604j);
                n0VarA.b(AdditionalDetailFragment.class, y1Var.f40605k);
                n0VarA.b(PhotosDetailFragment.class, y1Var.f40606l);
                n0VarA.b(CalloutBottomSheetFragment.class, y1Var.f40607m);
                n0VarA.b(BulletTextFragment.class, y1Var.n);
                n0VarA.b(KycDownloaderBottomSheetFragment.class, y1Var.o);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new o(w1Var, y1Var, 11);
            case 2:
                return new o(w1Var, y1Var, 12);
            case 3:
                return new o(w1Var, y1Var, 6);
            case 4:
                return new o(w1Var, y1Var, 4);
            case 5:
                return new o(w1Var, y1Var, 8);
            case 6:
                return new o(w1Var, y1Var, 1);
            case 7:
                return new o(w1Var, y1Var, 5);
            case 8:
                return new o(w1Var, y1Var, 7);
            case 9:
                return new o(w1Var, y1Var, i3);
            case 10:
                return new o(w1Var, y1Var, i2);
            case 11:
                return new o(w1Var, y1Var, 3);
            case 12:
                return new o(w1Var, y1Var, 2);
            case 13:
                return new o(w1Var, y1Var, 9);
            case 14:
                DashActivity dashActivity = y1Var.f40596a;
                dashActivity.getClass();
                in.swiggy.android.dash.activity.a aVar = new in.swiggy.android.dash.activity.a();
                aVar.f40722a = dashActivity;
                aVar.b = (in.swiggy.android.navigation.a) y1Var.q.get();
                return aVar;
            case 15:
                in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var3 = y1Var.b;
                aVar2.o = dagger.internal.b.a(w1Var3.V2);
                aVar2.p = (io.reactivex.processors.a) w1Var3.M.get();
                return aVar2;
            case 16:
                DashActivity dashActivity2 = y1Var.f40596a;
                dashActivity2.getClass();
                return Integer.valueOf(dashActivity2.getIntent().getIntExtra("LAUNCH_TYPE", 0));
            case 17:
                DashActivity dashActivity3 = y1Var.f40596a;
                dashActivity3.getClass();
                return dashActivity3.getIntent().getStringExtra("ORDER_ID");
            case 18:
                DashActivity dashActivity4 = y1Var.f40596a;
                dashActivity4.getClass();
                return (DashOrderDetails) dashActivity4.getIntent().getParcelableExtra("ORDER_DETAILS");
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DashActivity dashActivity5 = y1Var.f40596a;
                dashActivity5.getClass();
                return (FeedbackLaunchItem) dashActivity5.getIntent().getParcelableExtra("FEEDBACK_LAUNCH_ITEM");
            case 20:
                DashActivity dashActivity6 = y1Var.f40596a;
                dashActivity6.getClass();
                return Integer.valueOf(dashActivity6.getIntent().getIntExtra("RATING", 0));
            case 21:
                DashActivity dashActivity7 = y1Var.f40596a;
                dashActivity7.getClass();
                return dashActivity7.getIntent().getStringExtra("PATH");
            case 22:
                DashActivity dashActivity8 = y1Var.f40596a;
                dashActivity8.getClass();
                return dashActivity8.getIntent().getStringExtra("TRACK_ID");
            case 23:
                DashActivity dashActivity9 = y1Var.f40596a;
                dashActivity9.getClass();
                return Boolean.valueOf(dashActivity9.getIntent().getBooleanExtra("FROM_IM_ACCOUNT", false));
            case 24:
                DashActivity dashActivity10 = y1Var.f40596a;
                dashActivity10.getClass();
                Transition transition = (Transition) dashActivity10.getIntent().getParcelableExtra("ENTER_ANIMATION");
                return transition == null ? new Transition(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity) : transition;
            case 25:
                DashActivity dashActivity11 = y1Var.f40596a;
                dashActivity11.getClass();
                Transition transition2 = (Transition) dashActivity11.getIntent().getParcelableExtra("EXIT_ANIMATION");
                return transition2 == null ? new Transition(in.swiggy.android.payment.d.activity_slide_in_from_left_previous_activity, in.swiggy.android.payment.d.activity_slide_out_from_left_current_activity) : transition2;
            case 26:
                DashActivity dashActivity12 = y1Var.f40596a;
                dashActivity12.getClass();
                String stringExtra = dashActivity12.getIntent().getStringExtra("ARG_TIMELINE_USER_TYPE");
                return stringExtra == null ? "HOST" : stringExtra;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                WeakReference weakReference = (WeakReference) y1Var.E.get();
                in.swiggy.android.commons.utils.a aVar3 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.apps.swiggy.a aVar4 = new in.swiggy.android.apps.swiggy.a(10);
                weakReference.getClass();
                aVar3.getClass();
                return new in.swiggy.android.tejas.network.providers.d(new in.swiggy.android.payment.dagger.a(weakReference, aVar3, aVar4));
            case 28:
                AppCompatActivity appCompatActivity = (AppCompatActivity) y1Var.D.get();
                appCompatActivity.getClass();
                return new WeakReference(appCompatActivity);
            case 29:
                DashActivity dashActivity13 = y1Var.f40596a;
                dashActivity13.getClass();
                return dashActivity13;
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object x() {
        l1 l1Var = (l1) this.f39818d;
        w1 w1Var = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                in.swiggy.android.mvvm.viewmodels.o oVar = new in.swiggy.android.mvvm.viewmodels.o(dagger.internal.b.a((k) l1Var.f39864j), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(w1Var.f40463h));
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
                oVar.u = (in.swiggy.android.tejas.feature.home.launchconfig.d) ((k) l1Var.f39865k).get();
                oVar.v = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var2.l8.get();
                oVar.w = (in.swiggy.android.swiggylocation.base.a) w1Var2.f40468m.get();
                oVar.x = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                oVar.y = in.swiggy.android.config.e.m();
                return oVar;
            case 1:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a((k) l1Var.f39862h), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a((k) l1Var.f39863i));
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

    private final Object y() {
        f0 f0Var = (f0) this.f39818d;
        w1 w1Var = f0Var.b;
        int i2 = this.f39817c;
        if (i2 != 0) {
            int i3 = 1;
            w1 w1Var2 = this.b;
            if (i2 == 1) {
                return new z1(w1Var2, f0Var, 0);
            }
            if (i2 == 2) {
                return new z1(w1Var2, f0Var, i3);
            }
            if (i2 != 3) {
                defpackage.e.d(i2);
                return null;
            }
            in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var2.e1.get(), new com.moengage.core.internal.repository.e(), w1Var2.B0(), (in.swiggy.android.apputils.e) w1Var2.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var2.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var2.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var2.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var2.J6.get(), (IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.apputils.e) w1Var2.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var2.s3.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var2.f40458c.get());
            aVar.o = dagger.internal.b.a(w1Var.V2);
            aVar.p = (io.reactivex.processors.a) w1Var.M.get();
            return aVar;
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(86);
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
        n0VarA.b(DineoutGalleryFragment.class, (k) f0Var.f39572c);
        n0VarA.b(DineoutGalleryTabFragment.class, (k) f0Var.f39573d);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object z() {
        l1 l1Var = (l1) this.f39818d;
        w1 w1Var = l1Var.b;
        w1 w1Var2 = this.b;
        int i2 = this.f39817c;
        switch (i2) {
            case 0:
                in.swiggy.android.dogallery.viewmodel.c cVar = new in.swiggy.android.dogallery.viewmodel.c(new in.swiggy.android.dobookinglist.usecases.a(new androidx.camera.camera2.internal.f2((in.swiggy.android.donetwork.api.a) l1Var.f39857c.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) l1Var.f39858d.get()), (in.swiggy.android.tejas.api.c) l1Var.f39859e.get(), new in.swiggy.android.donetwork.transformers.b(), new in.swiggy.android.dodigitalmenu.transformers.c(2))));
                cVar.f47147e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cVar.f47148f = new in.swiggy.android.doutils.viewmodels.a();
                cVar.f47149g = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                cVar.f47150h = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                cVar.f47151i = (dagger.b) ((dagger.internal.c) l1Var.f39862h).f27364a;
                cVar.f47152j = (in.swiggy.android.discovery.services.d) l1Var.f39864j.get();
                cVar.f47153k = (in.swiggy.android.mndutils.interfaces.p) l1Var.f39865k.get();
                return cVar;
            case 1:
                return (in.swiggy.android.donetwork.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var2.Z2.get(), in.swiggy.android.donetwork.api.a.class);
            case 2:
                return i9.j((fa) w1Var2.r8.get());
            case 3:
                return in.swiggy.android.config.e.d((fa) w1Var2.r8.get());
            case 4:
                return new in.swiggy.android.discovery.services.d((String) l1Var.f39863i.get());
            case 5:
                return "DO-Gallery";
            case 6:
                return new in.swiggy.android.discovery.navigation.b();
            case 7:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var2.e1.get();
                DineoutGalleryFragment dineoutGalleryFragment = (DineoutGalleryFragment) l1Var.f39860f;
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var2.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                aVar.getClass();
                dineoutGalleryFragment.getClass();
                cVar2.getClass();
                sharedPreferences.getClass();
                aVar2.getClass();
                return new in.swiggy.android.discovery.services.a(aVar, dineoutGalleryFragment, cVar2, sharedPreferences, "", aVar2);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        Object aVar;
        Object fVar;
        Object dVar;
        Object bVar;
        m1 m1Var;
        int i2 = this.f39816a;
        int i3 = this.f39817c;
        dagger.android.b bVar2 = this.f39818d;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                l lVar = (l) bVar2;
                w1 w1Var2 = lVar.b;
                switch (i3) {
                    case 0:
                        com.google.common.collect.n0 n0VarA = ImmutableMap.a(85);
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
                        n0VarA.b(AccountFragment.class, (k) lVar.f39851f);
                        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
                    case 1:
                        return new m(w1Var, lVar, 0);
                    case 2:
                        in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) lVar.f39849d.get();
                        pVar.getClass();
                        return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
                    case 3:
                        in.swiggy.android.commoninterfaces.l lVar2 = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f39848c.get();
                        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        lVar2.getClass();
                        mVar.getClass();
                        cVar.getClass();
                        sharedPreferences.getClass();
                        aVar = new in.swiggy.android.fragmentservices.interfaces.a(lVar2, mVar.a0(), cVar, sharedPreferences, "Home", null, null, 96);
                        break;
                    case 4:
                        AccountContainerActivity accountContainerActivity = (AccountContainerActivity) lVar.f39850e;
                        accountContainerActivity.getClass();
                        return accountContainerActivity;
                    case 5:
                        return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
                    case 6:
                        in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        aVar2.o = dagger.internal.b.a(w1Var2.V2);
                        aVar2.p = (io.reactivex.processors.a) w1Var2.M.get();
                        aVar = aVar2;
                        break;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
                return aVar;
            case 1:
                n nVar = (n) bVar2;
                switch (i3) {
                    case 0:
                        dagger.internal.e eVar = nVar.f40009c;
                        l lVar3 = (l) nVar.f40016j;
                        w1 w1Var3 = nVar.b;
                        in.swiggy.android.accounts.fragmentservices.interfaces.a aVar3 = (in.swiggy.android.accounts.fragmentservices.interfaces.a) eVar.get();
                        in.swiggy.android.tejas.apiServices.f fVar2 = (in.swiggy.android.tejas.apiServices.f) nVar.f40010d.get();
                        in.swiggy.android.repositories.nps.service.a aVar4 = (in.swiggy.android.repositories.nps.service.a) w1Var3.c1.get();
                        in.swiggy.android.commoninterfaces.l lVar4 = (in.swiggy.android.commoninterfaces.l) w1Var3.e1.get();
                        SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var3.f40459d.get();
                        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) lVar3.f39853h.get();
                        in.swiggy.android.commons.utils.a aVar5 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                        androidx.camera.core.imagecapture.k kVarA = nVar.a();
                        in.swiggy.android.tejas.feature.referral.a aVarB = nVar.b();
                        io.reactivex.processors.a aVar6 = (io.reactivex.processors.a) w1Var3.F8.get();
                        in.swiggy.android.analytics_sdk.a aVar7 = (in.swiggy.android.analytics_sdk.a) ((k) nVar.f40017k).get();
                        in.swiggy.android.repositories.interfaces.b bVar3 = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var3.f40463h.get();
                        in.swiggy.android.accounts.viewmodel.p0 p0Var = new in.swiggy.android.accounts.viewmodel.p0(sharedPreferences2, kVarA, dagger.internal.b.a(w1Var3.P), aVar3, (in.swiggy.android.accounts.servicelines.responsehandler.a) nVar.f40013g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), aVar7, (in.swiggy.android.commoninterfaces.d) w1Var3.f40461f.get(), lVar4, iFeatureFlags, aVar5, (in.swiggy.android.differentialapps.b) w1Var3.s.get(), kVar, bVar3, aVar4, fVar2, aVarB, aVar6);
                        p0Var.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                        w1Var3.B();
                        p0Var.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get();
                        p0Var.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var3.I5.get();
                        p0Var.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                        p0Var.f30503k = (SharedPreferences) w1Var3.f40459d.get();
                        p0Var.f30504l = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        p0Var.f30505m = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        p0Var.n = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                        p0Var.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        p0Var.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        p0Var.q = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        p0Var.r = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                        p0Var.s = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                        p0Var.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get();
                        p0Var.T = (dagger.b) ((dagger.internal.c) nVar.p).f27364a;
                        p0Var.U = (dagger.b) ((dagger.internal.c) nVar.r).f27364a;
                        p0Var.V = (ICartServiceProvider) lVar3.f39854i.get();
                        p0Var.W = (IMroCartService) w1Var3.p0.get();
                        in.swiggy.android.accounts.fragmentservices.interfaces.a aVar8 = (in.swiggy.android.accounts.fragmentservices.interfaces.a) nVar.f40009c.get();
                        in.swiggy.android.tejas.apiServices.f fVar3 = (in.swiggy.android.tejas.apiServices.f) nVar.f40010d.get();
                        in.swiggy.android.repositories.nps.service.a aVar9 = (in.swiggy.android.repositories.nps.service.a) w1Var3.c1.get();
                        in.swiggy.android.commoninterfaces.l lVar5 = (in.swiggy.android.commoninterfaces.l) w1Var3.e1.get();
                        SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var3.f40459d.get();
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) lVar3.f39853h.get();
                        in.swiggy.android.commons.utils.a aVar10 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                        androidx.camera.core.imagecapture.k kVarA2 = nVar.a();
                        in.swiggy.android.tejas.feature.referral.a aVarB2 = nVar.b();
                        io.reactivex.processors.a aVar11 = (io.reactivex.processors.a) w1Var3.F8.get();
                        in.swiggy.android.analytics_sdk.a aVar12 = (in.swiggy.android.analytics_sdk.a) ((k) nVar.f40017k).get();
                        in.swiggy.android.repositories.interfaces.b bVar4 = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var3.f40463h.get();
                        in.swiggy.android.accounts.instamart.d dVar2 = new in.swiggy.android.accounts.instamart.d(sharedPreferences3, kVarA2, dagger.internal.b.a(w1Var3.P), aVar8, (in.swiggy.android.accounts.servicelines.responsehandler.a) nVar.f40013g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), aVar12, (in.swiggy.android.commoninterfaces.d) w1Var3.f40461f.get(), lVar5, iFeatureFlags2, aVar10, (in.swiggy.android.differentialapps.b) w1Var3.s.get(), kVar2, bVar4, aVar9, fVar3, aVarB2, aVar11);
                        dVar2.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                        w1Var3.B();
                        dVar2.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get();
                        dVar2.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var3.I5.get();
                        dVar2.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                        dVar2.f30503k = (SharedPreferences) w1Var3.f40459d.get();
                        dVar2.f30504l = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        dVar2.f30505m = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        dVar2.n = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                        dVar2.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        dVar2.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        dVar2.q = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        dVar2.r = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                        dVar2.s = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                        dVar2.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get();
                        dVar2.T = (dagger.b) ((dagger.internal.c) nVar.p).f27364a;
                        dVar2.U = (dagger.b) ((dagger.internal.c) nVar.r).f27364a;
                        dVar2.V = (ICartServiceProvider) lVar3.f39854i.get();
                        dVar2.W = (IMroCartService) w1Var3.p0.get();
                        dVar2.I3 = (in.swiggy.android.logincommon.sharedLogin.a) w1Var3.E8.get();
                        in.swiggy.android.accounts.fragmentservices.interfaces.a aVar13 = (in.swiggy.android.accounts.fragmentservices.interfaces.a) nVar.f40009c.get();
                        in.swiggy.android.tejas.apiServices.f fVar4 = (in.swiggy.android.tejas.apiServices.f) nVar.f40010d.get();
                        in.swiggy.android.repositories.nps.service.a aVar14 = (in.swiggy.android.repositories.nps.service.a) w1Var3.c1.get();
                        in.swiggy.android.commoninterfaces.l lVar6 = (in.swiggy.android.commoninterfaces.l) w1Var3.e1.get();
                        SharedPreferences sharedPreferences4 = (SharedPreferences) w1Var3.f40459d.get();
                        in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) lVar3.f39853h.get();
                        in.swiggy.android.commons.utils.a aVar15 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                        androidx.camera.core.imagecapture.k kVarA3 = nVar.a();
                        in.swiggy.android.tejas.feature.referral.a aVarB3 = nVar.b();
                        io.reactivex.processors.a aVar16 = (io.reactivex.processors.a) w1Var3.F8.get();
                        in.swiggy.android.analytics_sdk.a aVar17 = (in.swiggy.android.analytics_sdk.a) ((k) nVar.f40017k).get();
                        in.swiggy.android.repositories.interfaces.b bVar5 = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        IFeatureFlags iFeatureFlags3 = (IFeatureFlags) w1Var3.f40463h.get();
                        in.swiggy.android.accounts.dineoutShell.b bVar6 = new in.swiggy.android.accounts.dineoutShell.b(sharedPreferences4, kVarA3, dagger.internal.b.a(w1Var3.P), aVar13, (in.swiggy.android.accounts.servicelines.responsehandler.a) nVar.f40013g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), aVar17, (in.swiggy.android.commoninterfaces.d) w1Var3.f40461f.get(), lVar6, iFeatureFlags3, aVar15, (in.swiggy.android.differentialapps.b) w1Var3.s.get(), kVar3, bVar5, aVar14, fVar4, aVarB3, aVar16);
                        bVar6.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                        w1Var3.B();
                        bVar6.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get();
                        bVar6.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var3.I5.get();
                        bVar6.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                        bVar6.f30503k = (SharedPreferences) w1Var3.f40459d.get();
                        bVar6.f30504l = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        bVar6.f30505m = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        bVar6.n = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                        bVar6.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        bVar6.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        bVar6.q = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        bVar6.r = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                        bVar6.s = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                        bVar6.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get();
                        bVar6.T = (dagger.b) ((dagger.internal.c) nVar.p).f27364a;
                        bVar6.U = (dagger.b) ((dagger.internal.c) nVar.r).f27364a;
                        bVar6.V = (ICartServiceProvider) lVar3.f39854i.get();
                        bVar6.W = (IMroCartService) w1Var3.p0.get();
                        in.swiggy.android.accounts.fragmentservices.interfaces.a aVar18 = (in.swiggy.android.accounts.fragmentservices.interfaces.a) nVar.f40009c.get();
                        in.swiggy.android.tejas.apiServices.f fVar5 = (in.swiggy.android.tejas.apiServices.f) nVar.f40010d.get();
                        in.swiggy.android.repositories.nps.service.a aVar19 = (in.swiggy.android.repositories.nps.service.a) w1Var3.c1.get();
                        in.swiggy.android.commoninterfaces.l lVar7 = (in.swiggy.android.commoninterfaces.l) w1Var3.e1.get();
                        SharedPreferences sharedPreferences5 = (SharedPreferences) w1Var3.f40459d.get();
                        in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) lVar3.f39853h.get();
                        in.swiggy.android.commons.utils.a aVar20 = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                        androidx.camera.core.imagecapture.k kVarA4 = nVar.a();
                        in.swiggy.android.tejas.feature.referral.a aVarB4 = nVar.b();
                        io.reactivex.processors.a aVar21 = (io.reactivex.processors.a) w1Var3.F8.get();
                        in.swiggy.android.analytics_sdk.a aVar22 = (in.swiggy.android.analytics_sdk.a) ((k) nVar.f40017k).get();
                        IFeatureFlags iFeatureFlags4 = (IFeatureFlags) w1Var3.f40463h.get();
                        in.swiggy.android.repositories.interfaces.b bVar7 = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        in.swiggy.android.accounts.toing.i iVar = new in.swiggy.android.accounts.toing.i(sharedPreferences5, kVarA4, dagger.internal.b.a(w1Var3.P), aVar18, (in.swiggy.android.accounts.servicelines.responsehandler.a) nVar.f40013g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), aVar22, (in.swiggy.android.commoninterfaces.d) w1Var3.f40461f.get(), lVar7, iFeatureFlags4, aVar20, (in.swiggy.android.differentialapps.b) w1Var3.s.get(), kVar4, bVar7, aVar19, fVar5, aVarB4, aVar21);
                        iVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                        w1Var3.B();
                        iVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var3.x1.get();
                        iVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var3.I5.get();
                        iVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                        iVar.f30503k = (SharedPreferences) w1Var3.f40459d.get();
                        iVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        iVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        iVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                        iVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        iVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                        iVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                        iVar.r = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                        iVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                        iVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get();
                        iVar.T = (dagger.b) ((dagger.internal.c) nVar.p).f27364a;
                        iVar.U = (dagger.b) ((dagger.internal.c) nVar.r).f27364a;
                        iVar.V = (ICartServiceProvider) lVar3.f39854i.get();
                        iVar.W = (IMroCartService) w1Var3.p0.get();
                        iVar.I3 = (in.swiggy.android.tejas.feature.home.launchconfig.d) ((k) nVar.f40018l).get();
                        iVar.J3 = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var3.l8.get();
                        iVar.K3 = (in.swiggy.android.logincommon.sharedLogin.a) w1Var3.E8.get();
                        iVar.L3 = new in.swiggy.android.accounts.fragmentservices.impl.e((in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (Context) w1Var3.f40460e.f27364a, (IFeatureFlags) w1Var3.f40463h.get());
                        iVar.M3 = new in.swiggy.android.tejas.feature.auth.c(new in.swiggy.android.tejas.feature.auth.repository.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.b((Retrofit) w1Var3.G3.get()), in.swiggy.android.launchApi.aggregated.b.D((Retrofit) w1Var3.G3.get())));
                        iVar.N3 = dagger.internal.b.a(w1Var3.M5);
                        iVar.O3 = dagger.internal.b.a((k) nVar.f40019m);
                        iVar.Q3 = new in.swiggy.android.dochatbot.databinding.b((IFeatureFlags) lVar3.b.f40463h.get());
                        in.swiggy.android.commons.utils.a aVar23 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                        aVar23.getClass();
                        in.swiggy.android.dependencyconfig.d dVar3 = (in.swiggy.android.dependencyconfig.d) aVar23;
                        if (dVar3.a() == AppType.Instamart) {
                            return dVar2;
                        }
                        if (com.bumptech.glide.d.Z(dVar3.a())) {
                            return bVar6;
                        }
                        return dVar3.a() == AppType.Toing ? iVar : p0Var;
                    case 1:
                        AccountFragment accountFragment = (AccountFragment) nVar.f40015i;
                        in.swiggy.android.apputils.appUpdate.e eVar2 = (in.swiggy.android.apputils.appUpdate.e) w1Var.K5.get();
                        accountFragment.getClass();
                        eVar2.getClass();
                        fVar = new in.swiggy.android.accounts.fragmentservices.impl.f(accountFragment, eVar2);
                        dagger.b bVar8 = accountFragment.p1;
                        if (bVar8 != null) {
                            bVar8.injectMembers(fVar);
                            return fVar;
                        }
                        Intrinsics.l("accountFragmentServiceMembersInjector");
                        throw null;
                    case 2:
                        AccountFragment accountFragment2 = (AccountFragment) nVar.f40015i;
                        in.swiggy.android.tejas.network.b bVar9 = (in.swiggy.android.tejas.network.b) w1Var.f6.get();
                        accountFragment2.getClass();
                        bVar9.getClass();
                        fVar = new in.swiggy.android.networkutils.c(accountFragment2, bVar9);
                        return fVar;
                    case 3:
                        return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
                    case 4:
                        return g.f((fa) w1Var.r8.get());
                    case 5:
                        in.swiggy.android.analytics_sdk.a aVar24 = new in.swiggy.android.analytics_sdk.a();
                        w1 w1Var4 = nVar.b;
                        aVar24.f30142a = new com.google.android.material.internal.l((in.swiggy.android.analytics_sdk.d) w1Var4.I8.get());
                        aVar24.b = in.swiggy.android.analytics_sdk.b.y(w1Var4.J8);
                        dVar = aVar24;
                        return dVar;
                    case 6:
                        dVar = new in.swiggy.android.accounts.servicelines.responsehandler.d((in.swiggy.android.accounts.fragmentservices.interfaces.a) nVar.f40009c.get(), (in.swiggy.android.analytics_sdk.a) ((k) nVar.f40017k).get(), (dagger.b) ((dagger.internal.c) nVar.o).f27364a);
                        return dVar;
                    case 7:
                        dVar = new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) ((l) nVar.f40016j).b.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
                        return dVar;
                    case 8:
                        bVar = new in.swiggy.android.accounts.toing.b((SharedPreferences) w1Var.f40459d.get());
                        return bVar;
                    case 9:
                        bVar = new in.swiggy.android.ratingkit.a((SharedPreferences) w1Var.f40459d.get());
                        return bVar;
                    case 10:
                        bVar = new in.swiggy.android.accounts.toing.a((in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                        return bVar;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
            case 2:
                return a();
            case 3:
                return b();
            case 4:
                return c();
            case 5:
                return d();
            case 6:
                return e();
            case 7:
                x xVar = (x) bVar2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.android.locationhalfcard.a((LocationAddressHalfFragment) xVar.f40522d);
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.android.locationhalfcard.pageviewmodels.c cVar2 = new in.swiggy.android.locationhalfcard.pageviewmodels.c((in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
                w1 w1Var5 = xVar.b;
                cVar2.f55530f = (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get();
                cVar2.f55531g = (in.swiggy.koordinates.compass.core.b) w1Var5.v.get();
                cVar2.f55532h = (LocationManager) w1Var5.g1.get();
                cVar2.f55533i = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                cVar2.f55534j = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                cVar2.f55535k = (in.swiggy.android.repositories.saveablecontexts.g) w1Var5.m3.get();
                cVar2.f55536l = (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get();
                cVar2.f55537m = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                cVar2.n = (in.swiggy.android.apputils.d0) w1Var5.l3.get();
                cVar2.o = (dagger.b) ((dagger.internal.c) xVar.f40524f).f27364a;
                cVar2.p = (dagger.b) ((dagger.internal.c) xVar.f40525g).f27364a;
                cVar2.q = (dagger.b) ((dagger.internal.c) xVar.f40526h).f27364a;
                cVar2.r = (IFeatureFlags) w1Var5.f40463h.get();
                cVar2.s = new in.swiggy.android.feature.address.d(w1.r0(), (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var5.v.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get());
                cVar2.t = new in.swiggy.android.widget.compact.item.compose.factory.j((in.swiggy.android.repositories.interfaces.a) w1Var5.o.get());
                dagger.internal.b.a(w1Var5.Z);
                cVar2.D = dagger.internal.b.a(w1Var5.p1);
                return cVar2;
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
                a0 a0Var = (a0) bVar2;
                if (i3 != 0) {
                    int i4 = 1;
                    if (i3 == 1) {
                        m1Var = new m1(w1Var, a0Var, i4);
                    } else {
                        if (i3 != 2) {
                            defpackage.e.d(i3);
                            return null;
                        }
                        m1Var = new m1(w1Var, a0Var, 0);
                    }
                    return m1Var;
                }
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(86);
                w1 w1Var6 = (w1) a0Var.b;
                n0VarA2.b(MultiVariantItemImageHalfCard.class, w1Var6.I3);
                n0VarA2.b(ChatBubbleService.class, w1Var6.J3);
                n0VarA2.b(ForgotPasswordOTPActivityV2.class, w1Var6.K3);
                n0VarA2.b(LoginActivity.class, w1Var6.L3);
                n0VarA2.b(AddressActivityV5.class, w1Var6.M3);
                n0VarA2.b(SearchLocationActivityV3.class, w1Var6.N3);
                n0VarA2.b(RequestAddressActivity.class, w1Var6.O3);
                n0VarA2.b(AddressFormActivityV2.class, w1Var6.P3);
                n0VarA2.b(OrderDetailsActivity.class, w1Var6.Q3);
                n0VarA2.b(SignUpActivityV2.class, w1Var6.R3);
                n0VarA2.b(SettingsActivity.class, w1Var6.S3);
                n0VarA2.b(LoginLimitErrorActivity.class, w1Var6.T3);
                n0VarA2.b(WebviewActivity.class, w1Var6.U3);
                n0VarA2.b(MultiChatActivity.class, w1Var6.V3);
                n0VarA2.b(DeepLinkActivity.class, w1Var6.W3);
                n0VarA2.b(ForceUpdateActivity.class, w1Var6.X3);
                n0VarA2.b(FullScreenVideoActivityV2.class, w1Var6.Y3);
                n0VarA2.b(AccountContainerActivity.class, w1Var6.Z3);
                n0VarA2.b(DynamicWidgetFragment.class, w1Var6.a4);
                n0VarA2.b(IndividualItemsBottomSheet.class, w1Var6.b4);
                n0VarA2.b(SystemCheckActivity.class, w1Var6.c4);
                n0VarA2.b(SettingsUpdateActivity.class, w1Var6.d4);
                n0VarA2.b(AddressActivityV2.class, w1Var6.e4);
                n0VarA2.b(EditReceiverDetailsFragment.class, w1Var6.f4);
                n0VarA2.b(PrintActivity.class, w1Var6.g4);
                n0VarA2.b(PrintDocumentActivity.class, w1Var6.h4);
                n0VarA2.b(RatingSampleHalfCardFragment.class, w1Var6.i4);
                n0VarA2.b(LoginActivityV2.class, w1Var6.j4);
                n0VarA2.b(SearchOnReorderActivity.class, w1Var6.k4);
                n0VarA2.b(FiltersActivityV3.class, w1Var6.l4);
                n0VarA2.b(ReelsActivity.class, w1Var6.m4);
                n0VarA2.b(HomeActivity.class, w1Var6.n4);
                n0VarA2.b(ViewCartLynxActivity.class, w1Var6.o4);
                n0VarA2.b(TrackOrderActivity.class, w1Var6.p4);
                n0VarA2.b(CombinedInventoryActivity.class, w1Var6.q4);
                n0VarA2.b(DineoutScenesActivity.class, w1Var6.r4);
                n0VarA2.b(InstamartRatingActivity.class, w1Var6.s4);
                n0VarA2.b(RatingActivity.class, w1Var6.t4);
                n0VarA2.b(DashActivity.class, w1Var6.u4);
                n0VarA2.b(FullScreenVideoActivity.class, w1Var6.v4);
                n0VarA2.b(FullScreenPortraitVideoActivity.class, w1Var6.w4);
                n0VarA2.b(IMLauncherActivity.class, w1Var6.x4);
                n0VarA2.b(LandingCollectionListingActivity.class, w1Var6.y4);
                n0VarA2.b(CollectionActivity.class, w1Var6.z4);
                n0VarA2.b(IrctcActivity.class, w1Var6.A4);
                n0VarA2.b(LynxActivity.class, w1Var6.B4);
                n0VarA2.b(LynxActivityTransparent.class, w1Var6.C4);
                n0VarA2.b(SearchActivity.class, w1Var6.D4);
                n0VarA2.b(SeoDeeplinkCoordinatorActivity.class, w1Var6.E4);
                n0VarA2.b(InstamartProductDescriptionActivity.class, w1Var6.F4);
                n0VarA2.b(MenuV2Activity.class, w1Var6.G4);
                n0VarA2.b(SuggesterActivity.class, w1Var6.H4);
                n0VarA2.b(FileStorageListingActivity.class, w1Var6.I4);
                n0VarA2.b(ScratchCardsActivity.class, w1Var6.J4);
                n0VarA2.b(UserPhoneNumberConsentActivity.class, w1Var6.K4);
                n0VarA2.b(ThemeDropPopupDialog.class, w1Var6.L4);
                n0VarA2.b(FtuePopupDialog.class, w1Var6.M4);
                n0VarA2.b(ReferralActivity.class, w1Var6.N4);
                n0VarA2.b(ReferralXMLActivity.class, w1Var6.O4);
                n0VarA2.b(ReferralSearchActivity.class, w1Var6.P4);
                n0VarA2.b(LatLngCorrectionActivity.class, w1Var6.Q4);
                n0VarA2.b(BookingCardListActivity.class, w1Var6.R4);
                n0VarA2.b(ShoppingListActivity.class, w1Var6.S4);
                n0VarA2.b(QuickOverlayActivity.class, w1Var6.T4);
                n0VarA2.b(IMPdpActivity.class, w1Var6.U4);
                n0VarA2.b(DataShareActivity.class, w1Var6.V4);
                n0VarA2.b(MiniOverlayWrapperActivity.class, w1Var6.W4);
                n0VarA2.b(ShoppingListSearchActivity.class, w1Var6.X4);
                n0VarA2.b(ShoppingListV2Activity.class, w1Var6.Y4);
                n0VarA2.b(ImReelsActivity.class, w1Var6.Z4);
                n0VarA2.b(ImBlockingLoaderActivity.class, w1Var6.a5);
                n0VarA2.b(ComposeHostActivity.class, w1Var6.b5);
                n0VarA2.b(InstamartPrintComposeHostActivity.class, w1Var6.c5);
                n0VarA2.b(DineoutMenuActivity.class, w1Var6.d5);
                n0VarA2.b(DineoutGalleryActivity.class, w1Var6.e5);
                n0VarA2.b(ChatBotScreenActivity.class, w1Var6.f5);
                n0VarA2.b(PayBillDineoutActivity.class, w1Var6.g5);
                n0VarA2.b(DineoutRestaurantDetailActivity.class, w1Var6.h5);
                n0VarA2.b(EventsDetailActivity.class, w1Var6.i5);
                n0VarA2.b(ContactPickerActivity.class, w1Var6.j5);
                n0VarA2.b(DoDigitalMenuActivity.class, w1Var6.k5);
                n0VarA2.b(AppUpdateBroadcastReceiver.class, w1Var6.l5);
                n0VarA2.b(ChatNotificationReplyReceiver.class, w1Var6.m5);
                n0VarA2.b(MenuSharedReceiver.class, w1Var6.n5);
                n0VarA2.b(DineoutMenuFragment.class, (k) a0Var.f39299c);
                n0VarA2.b(DineoutHalfCardDialogFragment.class, (k) a0Var.f39300d);
                return new dagger.android.c(n0VarA2.a(), ImmutableMap.k());
        }
    }
}
