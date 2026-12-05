package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.common.collect.ImmutableMap;
import com.google.mlkit.genai.common.GenAiException;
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
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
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
import in.swiggy.android.dodigitalmenu.ui.bottomsheet.TablePinBottomSheetFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuSearchFragment;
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
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.receiver.AppUpdateBroadcastReceiver;
import in.swiggy.android.reels.activity.ReelsActivity;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.repositories.cart.services.CartIOService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMCartIOService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class d2 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f39441a;
    public final e2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39442c;

    public d2(w1 w1Var, e2 e2Var, int i2) {
        this.f39441a = w1Var;
        this.b = e2Var;
        this.f39442c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01a8 A[RETURN] */
    @Override // javax.inject.a
    public final Object get() {
        String string;
        int i2 = 2;
        int i3 = 1;
        int i4 = 0;
        e2 e2Var = this.b;
        w1 w1Var = this.f39441a;
        int i5 = this.f39442c;
        switch (i5) {
            case 0:
                e2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(92);
                w1 w1Var2 = e2Var.b;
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
                n0VarA.b(DoDigitalMenuFragment.class, e2Var.f39514c);
                n0VarA.b(V2CustomizationHalfFragment.class, e2Var.f39515d);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, e2Var.f39516e);
                n0VarA.b(SingleStepCustomizationFragment.class, e2Var.f39517f);
                n0VarA.b(ComboCustomisationBottomSheet.class, e2Var.f39518g);
                n0VarA.b(TablePinBottomSheetFragment.class, e2Var.f39519h);
                n0VarA.b(DoDigitalMenuSearchFragment.class, e2Var.f39520i);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, e2Var.f39521j);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new k1(w1Var, e2Var, 5);
            case 2:
                return new k1(w1Var, e2Var, i3);
            case 3:
                return new k1(w1Var, e2Var, 3);
            case 4:
                return new k1(w1Var, e2Var, 4);
            case 5:
                return new k1(w1Var, e2Var, i4);
            case 6:
                return new k1(w1Var, e2Var, 7);
            case 7:
                return new k1(w1Var, e2Var, 6);
            case 8:
                return new k1(w1Var, e2Var, i2);
            case 9:
                d2 d2Var = e2Var.n;
                d2Var.getClass();
                return new in.swiggy.android.mvvm.utils.i(d2Var);
            case 10:
                in.swiggy.android.dodigitalmenu.repository.a aVarA = e2Var.a();
                w1 w1Var3 = e2Var.b;
                in.swiggy.android.dodigitalmenu.viewmodel.l lVar = new in.swiggy.android.dodigitalmenu.viewmodel.l(new in.swiggy.android.mndutils.m(aVarA, (in.swiggy.android.swiggylynx.plugin.dinersCart.i) w1Var3.R8.get()), (in.swiggy.android.swiggylynx.plugin.dinersCart.i) w1Var.R8.get(), new in.swiggy.android.dodigitalmenu.lda.d(new in.swiggy.android.dodigitalmenu.usecase.d(e2Var.a()), new in.swiggy.android.dodigitalmenu.usecase.l(e2Var.a()), (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get()));
                lVar.f46439g = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                return lVar;
            case 11:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 12:
                return i9.j((fa) w1Var.r8.get());
            case 13:
                in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var4 = e2Var.b;
                aVar.o = dagger.internal.b.a(w1Var4.V2);
                aVar.p = (io.reactivex.processors.a) w1Var4.M.get();
                return aVar;
            case 14:
                return new in.swiggy.android.dodigitalmenu.tooltip.b((SharedPreferences) e2Var.q.get());
            case 15:
                SwiggyApplication swiggyApplication = w1Var.f40457a;
                swiggyApplication.getClass();
                SharedPreferences sharedPreferences = swiggyApplication.getSharedPreferences("dineout_cart_pref", 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case 16:
                AppCompatActivity appCompatActivity = (AppCompatActivity) e2Var.s.get();
                in.swiggy.android.docart.cart.d dVar = (in.swiggy.android.docart.cart.d) e2Var.y.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) e2Var.q.get();
                CartIOService cartIOService = (CartIOService) e2Var.A.get();
                IMCartIOService iMCartIOService = (IMCartIOService) e2Var.B.get();
                in.swiggy.android.repositories.cart.b bVar = (in.swiggy.android.repositories.cart.b) e2Var.C.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.analytics.impl.a aVar3 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                in.swiggy.android.customisationsheets.cart.b bVar2 = new in.swiggy.android.customisationsheets.cart.b();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.repositories.interfaces.b bVar3 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                in.swiggy.android.commoninterfaces.f fVar = (in.swiggy.android.commoninterfaces.f) e2Var.D.get();
                in.swiggy.android.differentialapps.b bVar4 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
                in.swiggy.android.repositories.cart.interfaces.c cVar = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) e2Var.E.get();
                in.swiggy.android.apputils.f fVar2 = (in.swiggy.android.apputils.f) w1Var.H5.get();
                appCompatActivity.getClass();
                dVar.getClass();
                sharedPreferences2.getClass();
                cartIOService.getClass();
                iMCartIOService.getClass();
                bVar.getClass();
                aVar2.getClass();
                aVar3.getClass();
                iFeatureFlags.getClass();
                bVar3.getClass();
                fVar.getClass();
                bVar4.getClass();
                cVar.getClass();
                iCartServiceProvider.getClass();
                fVar2.getClass();
                fVar2.f30324a = dVar;
                fVar2.b.f(true);
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g(appCompatActivity, new in.swiggy.android.dodigitalmenu.dagger.a(cartIOService, iMCartIOService, bVar, sharedPreferences2, dVar), aVar2, aVar3, sharedPreferences2, bVar2, iFeatureFlags, bVar3, fVar, bVar4, cVar, iCartServiceProvider);
                gVar.u = fVar2;
                return gVar;
            case 17:
                in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar2 = (in.swiggy.android.swiggylynx.plugin.dinersCart.g) w1Var.S.get();
                String str = (String) e2Var.t.get();
                String str2 = (String) e2Var.u.get();
                String str3 = (String) e2Var.w.get();
                String str4 = (String) e2Var.x.get();
                IMroCartService iMroCartService = (IMroCartService) w1Var.p0.get();
                in.swiggy.android.dodigitalmenu.viewmodel.m mVar = (in.swiggy.android.dodigitalmenu.viewmodel.m) e2Var.v.get();
                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                gVar2.getClass();
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                iMroCartService.getClass();
                mVar.getClass();
                aVar4.getClass();
                ICartService cartService = iMroCartService.getCartService(new MroCartContext("", null, 2, null));
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                in.swiggy.android.docart.cart.d dVar2 = new in.swiggy.android.docart.cart.d(gVar2, str, str2, str3, str4, cartService, kotlinx.coroutines.n.a(kotlinx.coroutines.internal.m.f88127a), mVar, aVar4);
                mVar.f46449f = new in.swiggy.android.docart.cart.c(dVar2, 1);
                mVar.f46450g = new in.swiggy.android.docart.cart.c(dVar2, 2);
                return dVar2;
            case 18:
                return "DIGITAL_MENU";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DoDigitalMenuActivity doDigitalMenuActivity = e2Var.f39513a;
                doDigitalMenuActivity.getClass();
                String stringExtra = doDigitalMenuActivity.getIntent().getStringExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
                if (stringExtra != null) {
                    return stringExtra;
                }
                Bundle extras = doDigitalMenuActivity.getIntent().getExtras();
                string = extras != null ? extras.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) : null;
                if (string == null) {
                    return "";
                }
                return string;
            case 20:
                in.swiggy.android.dodigitalmenu.viewmodel.m mVar2 = (in.swiggy.android.dodigitalmenu.viewmodel.m) e2Var.v.get();
                mVar2.getClass();
                String str5 = mVar2.f46446c;
                com.facebook.appevents.internal.e.i(str5);
                return str5;
            case 21:
                in.swiggy.android.dodigitalmenu.viewmodel.m mVar3 = new in.swiggy.android.dodigitalmenu.viewmodel.m();
                mVar3.f46445a = "";
                mVar3.b = "";
                mVar3.f46446c = "";
                return mVar3;
            case 22:
                DoDigitalMenuActivity doDigitalMenuActivity2 = e2Var.f39513a;
                doDigitalMenuActivity2.getClass();
                String stringExtra2 = doDigitalMenuActivity2.getIntent().getStringExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID);
                if (stringExtra2 != null) {
                    return stringExtra2;
                }
                Bundle extras2 = doDigitalMenuActivity2.getIntent().getExtras();
                string = extras2 != null ? extras2.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID) : null;
                if (string == null) {
                    return "";
                }
                return string;
            case 23:
                SwiggyApplication swiggyApplication2 = w1Var.f40457a;
                in.swiggy.android.repositories.saveablecontexts.a aVar5 = (in.swiggy.android.repositories.saveablecontexts.a) e2Var.z.get();
                in.swiggy.koordinates.compass.core.b bVar5 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.repositories.interfaces.a aVar6 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                swiggyApplication2.getClass();
                aVar5.getClass();
                bVar5.getClass();
                aVar6.getClass();
                return new CartIOService(swiggyApplication2, aVar5, bVar5, aVar6);
            case 24:
                SwiggyApplication swiggyApplication3 = w1Var.f40457a;
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                swiggyApplication3.getClass();
                iFeatureFlags2.getClass();
                return new in.swiggy.android.repositories.saveablecontexts.c(swiggyApplication3, iFeatureFlags2, false, true);
            case 25:
                in.swiggy.android.repositories.saveablecontexts.a aVar7 = (in.swiggy.android.repositories.saveablecontexts.a) e2Var.z.get();
                aVar7.getClass();
                return new IMCartIOService(aVar7);
            case 26:
                in.swiggy.android.repositories.cart.b bVar6 = (in.swiggy.android.repositories.cart.b) w1Var.T.get();
                bVar6.getClass();
                return bVar6;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                DoDigitalMenuActivity doDigitalMenuActivity3 = e2Var.f39513a;
                doDigitalMenuActivity3.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(doDigitalMenuActivity3);
            case 28:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 29:
                return Boolean.FALSE;
            case 30:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) e2Var.H.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) e2Var.I.get());
            case 31:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) e2Var.s.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 32:
                return i9.e((AppCompatActivity) e2Var.s.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 33:
                return new in.swiggy.android.dodigitalmenu.crosssell.b((SharedPreferences) e2Var.q.get());
            default:
                defpackage.e.d(i5);
                return null;
        }
    }
}
