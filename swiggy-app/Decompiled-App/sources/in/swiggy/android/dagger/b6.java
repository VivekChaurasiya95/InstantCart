package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import com.google.common.collect.ImmutableMap;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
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
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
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
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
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
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.fragments.V2SignUpFragment;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.services.LoginSignupServices;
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
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.systemcheck.ui.SystemCheckFragment;
import in.swiggy.android.tejas.feature.cancellation.ICancelOnlyApi;
import in.swiggy.android.tejas.feature.signup.api.ISignUpApi;
import in.swiggy.android.tejas.feature.userConsent.api.IUserConsentAPI;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.addressUpdate.TrackAddressHalfCardFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeConfirmDialogFragment;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.android.track.deliveryInstructions.DeliveryInstructionsFragment;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.track.relay.TrackRelayInfoBottomFragment;
import in.swiggy.android.track.remindNudge.RemindNudgeBottomSheetFragment;
import in.swiggy.android.track.v4.fragment.OrderItemSummaryHalfCardFragment;
import in.swiggy.android.track.v4.fragment.RatingHalfCardFragment;
import in.swiggy.android.track.v4.fragment.TrackActionsFragment;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.fragment.TrackQuickActionHalfCardFragment;
import in.swiggy.android.track.v4.network.TrackApis;
import in.swiggy.android.track.v4.network.transformer.GetWidgetsByIDErrorChecker;
import in.swiggy.android.track.v4.network.transformer.GetWidgetsByIDErrorTransformer;
import in.swiggy.android.track.v4.network.transformer.GetWidgetsByIDResponseTransformer;
import in.swiggy.android.track.v4.network.transformer.pollingv2.TrackPollingWidgetV2ErrorChecker;
import in.swiggy.android.track.v4.network.transformer.pollingv2.TrackPollingWidgetV2ErrorTransformer;
import in.swiggy.android.track.v4.network.transformer.pollingv2.TrackPollingWidgetV2Transformer;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class b6 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39367a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f39369d;

    public /* synthetic */ b6(w1 w1Var, dagger.android.b bVar, int i2, int i3) {
        this.f39367a = i3;
        this.b = w1Var;
        this.f39369d = bVar;
        this.f39368c = i2;
    }

    private final Object a() {
        e6 e6Var = (e6) this.f39369d;
        int i2 = this.f39368c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) ((dagger.internal.e) e6Var.f39562c).get());
            }
            if (i2 == 2) {
                return new in.swiggy.android.discovery.navigation.b();
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.mxn.instamart.grid.viewModel.c cVar = new in.swiggy.android.mxn.instamart.grid.viewModel.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) e6Var.f39563d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        w1 w1Var2 = e6Var.b;
        cVar.f59823h = dagger.internal.b.a(w1Var2.f40459d);
        cVar.f59824i = dagger.internal.b.a(w1Var2.E3);
        cVar.f59825j = (in.swiggy.android.apputils.d0) w1Var2.l3.get();
        return cVar;
    }

    private final Object b() {
        g6 g6Var = (g6) this.f39369d;
        w1 w1Var = this.b;
        int i2 = this.f39368c;
        switch (i2) {
            case 0:
                g6Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(98);
                w1 w1Var2 = g6Var.f39659c;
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
                n0VarA.b(TooltipHighlightFragment.class, g6Var.f39660d);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, g6Var.f39661e);
                n0VarA.b(TrackAddressHalfCardFragment.class, g6Var.f39662f);
                n0VarA.b(AddressChangeConfirmDialogFragment.class, g6Var.f39663g);
                n0VarA.b(AddressChangeDeclineBottomFragment.class, g6Var.f39664h);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, g6Var.f39665i);
                n0VarA.b(TrackRelayInfoBottomFragment.class, g6Var.f39666j);
                n0VarA.b(RemindNudgeBottomSheetFragment.class, g6Var.f39667k);
                n0VarA.b(TrackQuickActionHalfCardFragment.class, g6Var.f39668l);
                n0VarA.b(OrderItemSummaryHalfCardFragment.class, g6Var.f39669m);
                n0VarA.b(RatingHalfCardFragment.class, g6Var.n);
                n0VarA.b(DeliveryInstructionsFragment.class, g6Var.o);
                n0VarA.b(TrackOrderFragmentV4.class, g6Var.p);
                n0VarA.b(TrackActionsFragment.class, g6Var.q);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new t(w1Var, g6Var, 9);
            case 2:
                return new t(w1Var, g6Var, 6);
            case 3:
                return new t(w1Var, g6Var, 8);
            case 4:
                return new t(w1Var, g6Var, 0);
            case 5:
                return new t(w1Var, g6Var, 5);
            case 6:
                return new t(w1Var, g6Var, 7);
            case 7:
                return new t(w1Var, g6Var, 13);
            case 8:
                return new t(w1Var, g6Var, 4);
            case 9:
                return new t(w1Var, g6Var, 12);
            case 10:
                return new t(w1Var, g6Var, 2);
            case 11:
                return new t(w1Var, g6Var, 3);
            case 12:
                return new t(w1Var, g6Var, 1);
            case 13:
                return new t(w1Var, g6Var, 11);
            case 14:
                return new t(w1Var, g6Var, 10);
            case 15:
                in.swiggy.android.track.viewmodels.b bVar = new in.swiggy.android.track.viewmodels.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(g6Var.w));
                bVar.f67849j = dagger.internal.b.a(g6Var.x);
                bVar.f67850k = dagger.internal.b.a(g6Var.f39659c.r);
                return bVar;
            case 16:
                return new in.swiggy.android.track.v4.performance.b(dagger.internal.b.a(g6Var.v));
            case 17:
                Retrofit retrofit = (Retrofit) g6Var.f39659c.Z2.get();
                retrofit.getClass();
                in.swiggy.android.track.v4.api.b bVar2 = (in.swiggy.android.track.v4.api.b) retrofit.create(in.swiggy.android.track.v4.api.b.class);
                com.facebook.appevents.internal.e.i(bVar2);
                Retrofit retrofit3 = (Retrofit) g6Var.f39659c.Z2.get();
                retrofit3.getClass();
                in.swiggy.android.track.v4.api.c cVar = (in.swiggy.android.track.v4.api.c) retrofit3.create(in.swiggy.android.track.v4.api.c.class);
                com.facebook.appevents.internal.e.i(cVar);
                return new TrackApis(bVar2, cVar, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.tejas.commons.transformers.c) g6Var.s.get(), (in.swiggy.android.tejas.commons.transformers.c) g6Var.t.get(), (in.swiggy.android.tejas.api.c) g6Var.u.get(), new in.swiggy.android.tejas.e(), new GetWidgetsByIDErrorChecker(), new GetWidgetsByIDResponseTransformer(), new GetWidgetsByIDErrorTransformer(), (SharedPreferences) w1Var.f40459d.get(), new TrackPollingWidgetV2Transformer(), new TrackPollingWidgetV2ErrorChecker(), new TrackPollingWidgetV2ErrorTransformer());
            case 18:
                return i9.j((fa) w1Var.r8.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return g.f((fa) w1Var.r8.get());
            case 20:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 21:
                Retrofit retrofit4 = (Retrofit) w1Var.zb.get();
                in.swiggy.android.tejas.a.INSTANCE.getClass();
                retrofit4.getClass();
                Object objCreate = retrofit4.create(ICancelOnlyApi.class);
                objCreate.getClass();
                return new in.swiggy.android.tejas.feature.cancellation.a((ICancelOnlyApi) objCreate);
            case 22:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 23:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var3 = g6Var.f39659c;
                aVar.o = dagger.internal.b.a(w1Var3.V2);
                aVar.p = (io.reactivex.processors.a) w1Var3.M.get();
                return aVar;
            case 24:
                TrackOrderActivity trackOrderActivity = g6Var.f39658a;
                trackOrderActivity.getClass();
                if (!((Boolean) trackOrderActivity.L.getF87262a()).booleanValue()) {
                    int i3 = TrackOrderActivity.N;
                    return new in.swiggy.android.track.v4.repository.e(trackOrderActivity.U0(), trackOrderActivity.a1(), trackOrderActivity.W0());
                }
                in.swiggy.android.track.viewmodels.b bVar3 = (in.swiggy.android.track.viewmodels.b) trackOrderActivity.D0();
                bVar3.getClass();
                in.swiggy.android.track.v4.repository.e eVar = bVar3.f67848i;
                if (eVar != null) {
                    return eVar;
                }
                int i4 = TrackOrderActivity.N;
                in.swiggy.android.track.v4.repository.e eVar2 = new in.swiggy.android.track.v4.repository.e(trackOrderActivity.U0(), trackOrderActivity.a1(), trackOrderActivity.W0());
                bVar3.f67848i = eVar2;
                return eVar2;
            case 25:
                com.moengage.core.internal.repository.e eVar3 = g6Var.b;
                return new in.swiggy.android.commonsui.rv.c();
            case 26:
                return new in.swiggy.android.track.v4.performance.d(dagger.internal.b.a(w1Var.f40463h));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                TrackOrderActivity trackOrderActivity2 = g6Var.f39658a;
                trackOrderActivity2.getClass();
                String str = trackOrderActivity2.I;
                if (str != null) {
                    return str;
                }
                Intrinsics.l("currentScreenName");
                throw null;
            case 28:
                TrackOrderActivity trackOrderActivity3 = g6Var.f39658a;
                in.swiggy.android.navigation.a aVar2 = (in.swiggy.android.navigation.a) g6Var.A.get();
                w1 w1Var4 = g6Var.f39659c;
                in.swiggy.android.track.v4.service.d dVar = new in.swiggy.android.track.v4.service.d(trackOrderActivity3, aVar2, (SharedPreferences) w1Var4.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (IFeatureFlags) w1Var4.f40463h.get(), (in.swiggy.android.track.v4.repository.e) g6Var.B.get(), (in.swiggy.android.commoninterfaces.l) w1Var4.e1.get(), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get());
                dVar.f67148i = (in.swiggy.android.track.services.a) g6Var.F.get();
                return dVar;
            case 29:
                return new in.swiggy.android.track.services.a();
            case 30:
                return new in.swiggy.android.tejas.feature.relayvendor.repository.b(in.swiggy.android.launchApi.aggregated.b.z((Retrofit) g6Var.f39659c.Ab.get()));
            case 31:
                return Boolean.FALSE;
            case 32:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 33:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) g6Var.L.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) g6Var.M.get());
            case 34:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) g6Var.K.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                TrackOrderActivity trackOrderActivity4 = g6Var.f39658a;
                trackOrderActivity4.getClass();
                return trackOrderActivity4;
            case 36:
                return i9.e((AppCompatActivity) g6Var.K.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 37:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 38:
                TrackOrderActivity trackOrderActivity5 = g6Var.f39658a;
                trackOrderActivity5.getClass();
                String str2 = trackOrderActivity5.G;
                if (str2 != null) {
                    return str2;
                }
                Intrinsics.l("launchedFrom");
                throw null;
            case 39:
                return new in.swiggy.android.dynamicwidget.a();
            case 40:
                return new in.swiggy.android.config.d((in.swiggy.android.commoninterfaces.e) w1Var.f40464i.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object c() {
        q qVar = (q) this.f39369d;
        w1 w1Var = qVar.b;
        int i2 = this.f39368c;
        if (i2 == 0) {
            OkHttpClient okHttpClient = (OkHttpClient) w1Var.Y2.get();
            in.swiggy.android.tejas.api.a aVar = (in.swiggy.android.tejas.api.a) w1Var.F.get();
            in.swiggy.android.tejas.feature.userConsent.api.a.INSTANCE.getClass();
            okHttpClient.getClass();
            aVar.getClass();
            Retrofit.Builder builderM = in.swiggy.android.tejas.network.utils.i.m();
            builderM.converterFactories().clear();
            builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.j());
            Retrofit.Builder builderClient = builderM.client(okHttpClient);
            ((in.swiggy.android.dependencyconfig.b) aVar).b.getClass();
            Object objCreate = builderClient.baseUrl("https://profile.swiggy.com").build().create(IUserConsentAPI.class);
            objCreate.getClass();
            in.swiggy.android.feature.userConsent.viewModel.c cVar = new in.swiggy.android.feature.userConsent.viewModel.c(new in.swiggy.android.tejas.feature.userConsent.repository.a(new in.swiggy.android.tejas.feature.userConsent.api.b((IUserConsentAPI) objCreate), new in.swiggy.android.tejas.feature.userConsent.transformer.b(new in.swiggy.android.tejas.feature.userConsent.transformer.a()), new in.swiggy.android.tejas.feature.userConsent.transformer.c()));
            cVar.f50564e = (in.swiggy.android.differentialapps.b) w1Var.s.get();
            cVar.f50565f = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            cVar.f50566g = dagger.internal.b.a(w1Var.P);
            cVar.f50567h = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
            return cVar;
        }
        if (i2 == 1) {
            return new in.swiggy.android.commonsui.ui.arch.navigation.a();
        }
        if (i2 == 2) {
            in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) qVar.f40164g.get();
            pVar.getClass();
            return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
        }
        if (i2 != 3) {
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var2 = this.b;
        in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var2.e1.get();
        UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = (UserPhoneNumberConsentActivity) qVar.f40162e;
        in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var2.j3.get();
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
        aVar2.getClass();
        userPhoneNumberConsentActivity.getClass();
        cVar2.getClass();
        sharedPreferences.getClass();
        return new in.swiggy.android.fragmentservices.interfaces.a(aVar2, userPhoneNumberConsentActivity, cVar2, sharedPreferences, "UserPhoneNumberConsentActivity", null, null, 96);
    }

    private final Object d() {
        x xVar = (x) this.f39369d;
        w1 w1Var = xVar.b;
        V2SignUpFragment v2SignUpFragment = (V2SignUpFragment) xVar.f40522d;
        w1 w1Var2 = this.b;
        int i2 = this.f39368c;
        if (i2 != 0) {
            if (i2 == 1) {
                dagger.b bVar = (dagger.b) ((dagger.internal.c) xVar.f40525g).f27364a;
                v2SignUpFragment.getClass();
                bVar.getClass();
                LoginSignupServices loginSignupServices = new LoginSignupServices(v2SignUpFragment);
                bVar.injectMembers(loginSignupServices);
                return loginSignupServices;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) ((w1) ((a0) xVar.f40523e).b).k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
                }
                defpackage.e.d(i2);
                return null;
            }
            in.swiggy.android.tejas.network.b bVar2 = (in.swiggy.android.tejas.network.b) w1Var2.f6.get();
            v2SignUpFragment.getClass();
            bVar2.getClass();
            return new in.swiggy.android.networkutils.c(v2SignUpFragment, bVar2);
        }
        in.swiggy.android.nux.loginsignup.e0 e0Var = new in.swiggy.android.nux.loginsignup.e0((LoginSignupServices) xVar.f40521c.get(), (in.swiggy.android.tejas.apiServices.f) xVar.f40524f.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), new in.swiggy.android.nux.databinding.a0((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.tejas.feature.home.launchconfig.d) ((b6) xVar.f40526h).get(), (in.swiggy.android.feature.fingerprint.bureau.a) w1Var2.l8.get(), w1Var2.v(), (IFeatureFlags) w1Var2.f40463h.get());
        e0Var.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        w1Var.B();
        e0Var.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
        e0Var.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        e0Var.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        e0Var.f30503k = (SharedPreferences) w1Var.f40459d.get();
        e0Var.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        e0Var.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        e0Var.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        e0Var.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        e0Var.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        e0Var.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        e0Var.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        e0Var.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        e0Var.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        e0Var.Q = (Application) w1Var.f40460e.f27364a;
        Retrofit retrofit = (Retrofit) w1Var.G3.get();
        in.swiggy.android.tejas.feature.signup.di.b.Companion.getClass();
        retrofit.getClass();
        ISignUpApi iSignUpApi = (ISignUpApi) retrofit.create(ISignUpApi.class);
        com.facebook.appevents.internal.e.i(iSignUpApi);
        e0Var.R = new in.swiggy.android.tejas.feature.signup.a(new in.swiggy.android.tejas.feature.signup.repository.a(iSignUpApi));
        e0Var.S = dagger.internal.b.a(w1Var.f40465j);
        return e0Var;
    }

    @Override // javax.inject.a
    public final Object get() {
        Object a1Var;
        Object obj;
        Object cVar;
        Object z0Var;
        Object z0Var2;
        Object aVar;
        int i2 = this.f39367a;
        int i3 = this.f39368c;
        w1 w1Var = this.b;
        dagger.android.b bVar = this.f39369d;
        int i4 = 1;
        switch (i2) {
            case 0:
                c6 c6Var = (c6) bVar;
                switch (i3) {
                    case 0:
                        c6Var.getClass();
                        com.google.common.collect.n0 n0VarA = ImmutableMap.a(94);
                        w1 w1Var2 = c6Var.b;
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
                        n0VarA.b(CartLynxFragment.class, c6Var.f39414c);
                        n0VarA.b(V2CustomizationHalfFragment.class, c6Var.f39415d);
                        n0VarA.b(V2ProgressiveCustomizationFragment.class, c6Var.f39416e);
                        n0VarA.b(ComboCustomisationBottomSheet.class, c6Var.f39417f);
                        n0VarA.b(SingleStepCustomizationFragment.class, c6Var.f39418g);
                        n0VarA.b(SuggesterFragment.class, c6Var.f39419h);
                        n0VarA.b(VoiceSearchHalfCardFragment.class, c6Var.f39420i);
                        n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, c6Var.f39421j);
                        n0VarA.b(DirectionsToReachBottomDialogFragment.class, c6Var.f39422k);
                        n0VarA.b(DeleteVDConfirmationDialogFragment.class, c6Var.f39423l);
                        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
                    case 1:
                        a1Var = new a1(w1Var, c6Var, 0);
                        return a1Var;
                    case 2:
                        a1Var = new a1(w1Var, c6Var, 2);
                        return a1Var;
                    case 3:
                        a1Var = new a1(w1Var, c6Var, 3);
                        return a1Var;
                    case 4:
                        a1Var = new a1(w1Var, c6Var, 1);
                        return a1Var;
                    case 5:
                        a1Var = new a1(w1Var, c6Var, 4);
                        return a1Var;
                    case 6:
                        a1Var = new a1(w1Var, c6Var, 9);
                        return a1Var;
                    case 7:
                        a1Var = new a1(w1Var, c6Var, 5);
                        return a1Var;
                    case 8:
                        a1Var = new a1(w1Var, c6Var, 8);
                        return a1Var;
                    case 9:
                        a1Var = new a1(w1Var, c6Var, 6);
                        return a1Var;
                    case 10:
                        a1Var = new a1(w1Var, c6Var, 7);
                        return a1Var;
                    case 11:
                        ((in.swiggy.android.analytics.interfaces.a) w1Var.N.get()).getClass();
                        return new in.swiggy.android.suggesterpage.activity.a();
                    case 12:
                        return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                    case 13:
                        com.moengage.core.internal.repository.e eVar = c6Var.f39413a;
                        return new in.swiggy.android.commonsui.rv.b();
                    case 14:
                        return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) c6Var.r.get());
                    case 15:
                        return g.b((AppCompatActivity) c6Var.q.get());
                    case 16:
                        in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        w1 w1Var3 = c6Var.b;
                        aVar2.o = dagger.internal.b.a(w1Var3.V2);
                        aVar2.p = (io.reactivex.processors.a) w1Var3.M.get();
                        obj = aVar2;
                        return obj;
                    case 17:
                        a1Var = new in.swiggy.android.commonapp.providers.a((ICartServiceProvider) c6Var.s.get());
                        return a1Var;
                    case 18:
                        in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) c6Var.q.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) c6Var.v.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) c6Var.s.get());
                        w1 w1Var4 = c6Var.b;
                        gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var4.X1.get();
                        gVar.q = w1Var4.k0();
                        gVar.u = (in.swiggy.android.apputils.f) w1Var4.H5.get();
                        Optional.of(new in.swiggy.android.commonapp.navigator.n());
                        gVar.v = (in.swiggy.grouporder.m) w1Var4.w3.get();
                        obj = gVar;
                        return obj;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return new k8(1);
                    case 20:
                        return new in.swiggy.android.menucommons.datamodel.h1();
                    case 21:
                        in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                        c0Var.getClass();
                        return Boolean.valueOf(c0Var.e());
                    case 22:
                        return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) c6Var.z.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) c6Var.A.get());
                    case 23:
                        return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) c6Var.q.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
                    case 24:
                        return i9.e((AppCompatActivity) c6Var.q.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
            case 1:
                m5 m5Var = (m5) bVar;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new m(w1Var, m5Var, 16);
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(85);
                w1 w1Var5 = (w1) m5Var.b;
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
                n0VarA2.b(SystemCheckFragment.class, (b6) m5Var.f39999c);
                return new dagger.android.c(n0VarA2.a(), ImmutableMap.k());
            case 2:
                e6 e6Var = (e6) bVar;
                w1 w1Var6 = e6Var.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new in.swiggy.android.tejas.feature.voiceDirections.useCase.a(new in.swiggy.android.tejas.feature.voiceDirections.repository.b(in.swiggy.android.tejas.feature.trackv3.b.s((Retrofit) w1Var6.e8.get())));
                    }
                    defpackage.e.d(i3);
                    return null;
                }
                in.swiggy.android.mvvm.viewmodels.address.g gVar2 = new in.swiggy.android.mvvm.viewmodels.address.g(w1Var.f());
                gVar2.f58041e = (in.swiggy.android.swiggylocation.base.a) w1Var6.f40468m.get();
                gVar2.C = (dagger.b) ((dagger.internal.c) e6Var.f39563d).f27364a;
                gVar2.D = (in.swiggy.android.tejas.feature.address.v2.usecase.g) w1Var6.x5.get();
                gVar2.E = (in.swiggy.android.repositories.interfaces.a) w1Var6.o.get();
                gVar2.F = (IFoodCartMetadataService) w1Var6.a2.get();
                gVar2.G = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                return gVar2;
            case 3:
                return a();
            case 4:
                return b();
            case 5:
                return c();
            case 6:
                return d();
            default:
                l6 l6Var = (l6) bVar;
                switch (i3) {
                    case 0:
                        l6Var.getClass();
                        com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(95);
                        w1 w1Var7 = l6Var.b;
                        n0VarA3.b(MultiVariantItemImageHalfCard.class, w1Var7.I3);
                        n0VarA3.b(ChatBubbleService.class, w1Var7.J3);
                        n0VarA3.b(ForgotPasswordOTPActivityV2.class, w1Var7.K3);
                        n0VarA3.b(LoginActivity.class, w1Var7.L3);
                        n0VarA3.b(AddressActivityV5.class, w1Var7.M3);
                        n0VarA3.b(SearchLocationActivityV3.class, w1Var7.N3);
                        n0VarA3.b(RequestAddressActivity.class, w1Var7.O3);
                        n0VarA3.b(AddressFormActivityV2.class, w1Var7.P3);
                        n0VarA3.b(OrderDetailsActivity.class, w1Var7.Q3);
                        n0VarA3.b(SignUpActivityV2.class, w1Var7.R3);
                        n0VarA3.b(SettingsActivity.class, w1Var7.S3);
                        n0VarA3.b(LoginLimitErrorActivity.class, w1Var7.T3);
                        n0VarA3.b(WebviewActivity.class, w1Var7.U3);
                        n0VarA3.b(MultiChatActivity.class, w1Var7.V3);
                        n0VarA3.b(DeepLinkActivity.class, w1Var7.W3);
                        n0VarA3.b(ForceUpdateActivity.class, w1Var7.X3);
                        n0VarA3.b(FullScreenVideoActivityV2.class, w1Var7.Y3);
                        n0VarA3.b(AccountContainerActivity.class, w1Var7.Z3);
                        n0VarA3.b(DynamicWidgetFragment.class, w1Var7.a4);
                        n0VarA3.b(IndividualItemsBottomSheet.class, w1Var7.b4);
                        n0VarA3.b(SystemCheckActivity.class, w1Var7.c4);
                        n0VarA3.b(SettingsUpdateActivity.class, w1Var7.d4);
                        n0VarA3.b(AddressActivityV2.class, w1Var7.e4);
                        n0VarA3.b(EditReceiverDetailsFragment.class, w1Var7.f4);
                        n0VarA3.b(PrintActivity.class, w1Var7.g4);
                        n0VarA3.b(PrintDocumentActivity.class, w1Var7.h4);
                        n0VarA3.b(RatingSampleHalfCardFragment.class, w1Var7.i4);
                        n0VarA3.b(LoginActivityV2.class, w1Var7.j4);
                        n0VarA3.b(SearchOnReorderActivity.class, w1Var7.k4);
                        n0VarA3.b(FiltersActivityV3.class, w1Var7.l4);
                        n0VarA3.b(ReelsActivity.class, w1Var7.m4);
                        n0VarA3.b(HomeActivity.class, w1Var7.n4);
                        n0VarA3.b(ViewCartLynxActivity.class, w1Var7.o4);
                        n0VarA3.b(TrackOrderActivity.class, w1Var7.p4);
                        n0VarA3.b(CombinedInventoryActivity.class, w1Var7.q4);
                        n0VarA3.b(DineoutScenesActivity.class, w1Var7.r4);
                        n0VarA3.b(InstamartRatingActivity.class, w1Var7.s4);
                        n0VarA3.b(RatingActivity.class, w1Var7.t4);
                        n0VarA3.b(DashActivity.class, w1Var7.u4);
                        n0VarA3.b(FullScreenVideoActivity.class, w1Var7.v4);
                        n0VarA3.b(FullScreenPortraitVideoActivity.class, w1Var7.w4);
                        n0VarA3.b(IMLauncherActivity.class, w1Var7.x4);
                        n0VarA3.b(LandingCollectionListingActivity.class, w1Var7.y4);
                        n0VarA3.b(CollectionActivity.class, w1Var7.z4);
                        n0VarA3.b(IrctcActivity.class, w1Var7.A4);
                        n0VarA3.b(LynxActivity.class, w1Var7.B4);
                        n0VarA3.b(LynxActivityTransparent.class, w1Var7.C4);
                        n0VarA3.b(SearchActivity.class, w1Var7.D4);
                        n0VarA3.b(SeoDeeplinkCoordinatorActivity.class, w1Var7.E4);
                        n0VarA3.b(InstamartProductDescriptionActivity.class, w1Var7.F4);
                        n0VarA3.b(MenuV2Activity.class, w1Var7.G4);
                        n0VarA3.b(SuggesterActivity.class, w1Var7.H4);
                        n0VarA3.b(FileStorageListingActivity.class, w1Var7.I4);
                        n0VarA3.b(ScratchCardsActivity.class, w1Var7.J4);
                        n0VarA3.b(UserPhoneNumberConsentActivity.class, w1Var7.K4);
                        n0VarA3.b(ThemeDropPopupDialog.class, w1Var7.L4);
                        n0VarA3.b(FtuePopupDialog.class, w1Var7.M4);
                        n0VarA3.b(ReferralActivity.class, w1Var7.N4);
                        n0VarA3.b(ReferralXMLActivity.class, w1Var7.O4);
                        n0VarA3.b(ReferralSearchActivity.class, w1Var7.P4);
                        n0VarA3.b(LatLngCorrectionActivity.class, w1Var7.Q4);
                        n0VarA3.b(BookingCardListActivity.class, w1Var7.R4);
                        n0VarA3.b(ShoppingListActivity.class, w1Var7.S4);
                        n0VarA3.b(QuickOverlayActivity.class, w1Var7.T4);
                        n0VarA3.b(IMPdpActivity.class, w1Var7.U4);
                        n0VarA3.b(DataShareActivity.class, w1Var7.V4);
                        n0VarA3.b(MiniOverlayWrapperActivity.class, w1Var7.W4);
                        n0VarA3.b(ShoppingListSearchActivity.class, w1Var7.X4);
                        n0VarA3.b(ShoppingListV2Activity.class, w1Var7.Y4);
                        n0VarA3.b(ImReelsActivity.class, w1Var7.Z4);
                        n0VarA3.b(ImBlockingLoaderActivity.class, w1Var7.a5);
                        n0VarA3.b(ComposeHostActivity.class, w1Var7.b5);
                        n0VarA3.b(InstamartPrintComposeHostActivity.class, w1Var7.c5);
                        n0VarA3.b(DineoutMenuActivity.class, w1Var7.d5);
                        n0VarA3.b(DineoutGalleryActivity.class, w1Var7.e5);
                        n0VarA3.b(ChatBotScreenActivity.class, w1Var7.f5);
                        n0VarA3.b(PayBillDineoutActivity.class, w1Var7.g5);
                        n0VarA3.b(DineoutRestaurantDetailActivity.class, w1Var7.h5);
                        n0VarA3.b(EventsDetailActivity.class, w1Var7.i5);
                        n0VarA3.b(ContactPickerActivity.class, w1Var7.j5);
                        n0VarA3.b(DoDigitalMenuActivity.class, w1Var7.k5);
                        n0VarA3.b(AppUpdateBroadcastReceiver.class, w1Var7.l5);
                        n0VarA3.b(ChatNotificationReplyReceiver.class, w1Var7.m5);
                        n0VarA3.b(MenuSharedReceiver.class, w1Var7.n5);
                        n0VarA3.b(SaveRecipientDetailsBottomDialogFragment.class, l6Var.f39897c);
                        n0VarA3.b(DirectionsToReachBottomDialogFragment.class, l6Var.f39898d);
                        n0VarA3.b(DeleteVDConfirmationDialogFragment.class, l6Var.f39899e);
                        n0VarA3.b(V2CustomizationHalfFragment.class, l6Var.f39900f);
                        n0VarA3.b(V2ProgressiveCustomizationFragment.class, l6Var.f39901g);
                        n0VarA3.b(ComboCustomisationBottomSheet.class, l6Var.f39902h);
                        n0VarA3.b(SingleStepCustomizationFragment.class, l6Var.f39903i);
                        n0VarA3.b(MenuItemDetailsBottomSheetV4Fragment.class, l6Var.f39904j);
                        n0VarA3.b(MenuComboPdpFragment.class, l6Var.f39905k);
                        n0VarA3.b(CartLynxFragment.class, l6Var.f39906l);
                        n0VarA3.b(GroupOrderInteractionFragment.class, l6Var.f39907m);
                        cVar = new dagger.android.c(n0VarA3.a(), ImmutableMap.k());
                        return cVar;
                    case 1:
                        z0Var = new z0(w1Var, l6Var, 9);
                        return z0Var;
                    case 2:
                        z0Var = new z0(w1Var, l6Var, 7);
                        return z0Var;
                    case 3:
                        z0Var = new z0(w1Var, l6Var, 8);
                        return z0Var;
                    case 4:
                        z0Var = new z0(w1Var, l6Var, 2);
                        return z0Var;
                    case 5:
                        z0Var = new z0(w1Var, l6Var, 3);
                        return z0Var;
                    case 6:
                        z0Var2 = new z0(w1Var, l6Var, i4);
                        return z0Var2;
                    case 7:
                        z0Var = new z0(w1Var, l6Var, 4);
                        return z0Var;
                    case 8:
                        z0Var = new z0(w1Var, l6Var, 5);
                        return z0Var;
                    case 9:
                        z0Var = new z0(w1Var, l6Var, 6);
                        return z0Var;
                    case 10:
                        z0Var = new z0(w1Var, l6Var, 0);
                        return z0Var;
                    case 11:
                        z0Var = new z0(w1Var, l6Var, 10);
                        return z0Var;
                    case 12:
                        in.swiggy.android.navigation.a aVar3 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                        w1 w1Var8 = l6Var.b;
                        aVar3.o = dagger.internal.b.a(w1Var8.V2);
                        aVar3.p = (io.reactivex.processors.a) w1Var8.M.get();
                        aVar = aVar3;
                        return aVar;
                    case 13:
                        fa faVar = (fa) w1Var.r8.get();
                        faVar.getClass();
                        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar).r.get();
                        com.facebook.appevents.internal.e.i(cVar2);
                        return cVar2;
                    case 14:
                        fa faVar2 = (fa) w1Var.r8.get();
                        faVar2.getClass();
                        in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar2).f40080l.get();
                        com.facebook.appevents.internal.e.i(cVar3);
                        return cVar3;
                    case 15:
                        in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) l6Var.t.get();
                        pVar.getClass();
                        z0Var2 = new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
                        return z0Var2;
                    case 16:
                        in.swiggy.android.commoninterfaces.l lVar = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) l6Var.s.get();
                        in.swiggy.android.deeplink.c cVar4 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        lVar.getClass();
                        mVar.getClass();
                        cVar4.getClass();
                        sharedPreferences.getClass();
                        aVar = new in.swiggy.android.fragmentservices.interfaces.a(lVar, mVar.a0(), cVar4, sharedPreferences, "content-story", null, null, 96);
                        return aVar;
                    case 17:
                        return new in.swiggy.android.menucommons.datamodel.h1();
                    case 18:
                        return new in.swiggy.dls.componentkit.menuitem.usecase.a();
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        z0Var = new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                        return z0Var;
                    case 20:
                        cVar = new in.swiggy.android.dish.badge.d(dagger.internal.b.a(l6Var.y), dagger.internal.b.a(l6Var.z), dagger.internal.b.a(l6Var.A), dagger.internal.b.a(l6Var.B), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(l6Var.C), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
                        return cVar;
                    case 21:
                        z0Var = new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                        return z0Var;
                    case 22:
                        z0Var = new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                        return z0Var;
                    case 23:
                        z0Var = new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
                        return z0Var;
                    case 24:
                        z0Var = new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
                        return z0Var;
                    case 25:
                        z0Var = new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
                        return z0Var;
                    case 26:
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        return null;
                    case 28:
                        return new in.swiggy.android.dish.impl.a();
                    case 29:
                        z0Var = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                        return z0Var;
                    case 30:
                        return 0L;
                    case 31:
                        return new in.swiggy.android.dish.impl.c();
                    case 32:
                        return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) l6Var.M.get());
                    case 33:
                        return g.b((AppCompatActivity) l6Var.L.get());
                    case 34:
                        in.swiggy.android.mvvm.services.g gVar3 = new in.swiggy.android.mvvm.services.g((AppCompatActivity) l6Var.L.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) l6Var.O.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) l6Var.N.get());
                        w1 w1Var9 = l6Var.b;
                        gVar3.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var9.X1.get();
                        gVar3.q = w1Var9.k0();
                        gVar3.u = (in.swiggy.android.apputils.f) w1Var9.H5.get();
                        Optional.of(new in.swiggy.android.commonapp.navigator.n());
                        gVar3.v = (in.swiggy.grouporder.m) w1Var9.w3.get();
                        aVar = gVar3;
                        return aVar;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        ViewCartLynxActivity viewCartLynxActivity = l6Var.f39896a;
                        viewCartLynxActivity.getClass();
                        z0Var2 = new in.swiggy.android.activities.activitywrapper.a(viewCartLynxActivity);
                        return z0Var2;
                    case 36:
                        z0Var = new in.swiggy.android.commonapp.providers.b((in.swiggy.android.systemcheck.b) w1Var.C1.get());
                        return z0Var;
                    case 37:
                        z0Var = new in.swiggy.android.commonapp.providers.a((ICartServiceProvider) l6Var.N.get());
                        return z0Var;
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
        }
    }
}
