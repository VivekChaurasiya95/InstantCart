package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.appsflyer.attribution.RequestError;
import com.google.common.collect.ImmutableBiMap;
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
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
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
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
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
import in.swiggy.android.feature.landing.LandingCollectionListingActivity;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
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
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.deeplink.NativePDPProcessor;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FullScreenFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2HalfCard;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.ShoppingListGenericPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListVariantSelectionFragment;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.notificationkit.chatnotification.receiver.ChatNotificationReplyReceiver;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.fragments.V2SignUpFragment;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.nux.loginsignup.sharedlogin.SharedLoginOnboardingFragment;
import in.swiggy.android.nux.loginsignup.ui.username.SignUpFragmentV3;
import in.swiggy.android.orderdetails.activities.OrderDetailsActivity;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;
import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;
import in.swiggy.android.print.FileUploadBottomSheetFragment;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.receiver.AppUpdateBroadcastReceiver;
import in.swiggy.android.reels.activity.ReelsActivity;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.searchresults.instamartoos.OutOfStockFragment;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.feature.menu.outletselector.IOldOutletSelectorApi;
import in.swiggy.android.tejas.feature.menu.outletselector.IOutletSelectorApi;
import in.swiggy.android.tejas.feature.print.api.IPrintApi;
import in.swiggy.android.tejas.feature.signup.api.ISignUpApi;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.ISwiggyPlacesSearchAPI;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import java.util.Optional;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class q4 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40192a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f40194d;

    public /* synthetic */ q4(w1 w1Var, dagger.android.b bVar, int i2, int i3) {
        this.f40192a = i3;
        this.b = w1Var;
        this.f40194d = bVar;
        this.f40193c = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object a() {
        y4 y4Var = (y4) this.f40194d;
        int i2 = 2;
        int i3 = 4;
        int i4 = 1;
        int i5 = 3;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        w1 w1Var = this.b;
        int i6 = this.f40193c;
        switch (i6) {
            case 0:
                return new dagger.android.c((ImmutableMap) y4Var.d(), ImmutableMap.k());
            case 1:
                return new x4(w1Var, y4Var, i2);
            case 2:
                return new x4(w1Var, y4Var, 0);
            case 3:
                return new x4(w1Var, y4Var, i4);
            case 4:
                return new x4(w1Var, y4Var, 7);
            case 5:
                return new x4(w1Var, y4Var, i5);
            case 6:
                return new x1(w1Var, y4Var, i3);
            case 7:
                return new x4(w1Var, y4Var, i3);
            case 8:
                return new x4(w1Var, y4Var, 5);
            case 9:
                return new x4(w1Var, y4Var, 6);
            case 10:
                in.swiggy.android.fragments.quickoverlay.v vVar = new in.swiggy.android.fragments.quickoverlay.v((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.lifecycle.a) y4Var.n.get());
                w1 w1Var2 = y4Var.b;
                vVar.f51510l = (SharedPreferences) w1Var2.f40459d.get();
                vVar.f51511m = dagger.internal.b.a(w1Var2.y9);
                vVar.n = (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var2.Da.get();
                vVar.o = k9.u(w1Var2.f40457a);
                vVar.p = (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get();
                vVar.q = dagger.internal.b.a(y4Var.o);
                in.swiggy.android.imCart.shipment.a aVar = (in.swiggy.android.imCart.shipment.a) w1Var2.B3.get();
                aVar.getClass();
                vVar.r = aVar;
                vVar.s = ImmutableSet.p(new in.swiggy.android.instamart_widgets.rxdescription.b());
                vVar.t = (in.swiggy.android.instamart.provider.a) w1Var2.Ca.get();
                vVar.u = (IFeatureFlags) w1Var2.f40463h.get();
                vVar.v = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var2.N.get());
                vVar.w = (SharedPreferences) w1Var2.I.get();
                vVar.x = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                vVar.y = dagger.internal.b.a(w1Var2.H7);
                vVar.z = (in.swiggy.android.imCart.y) w1Var2.E3.get();
                vVar.A = (in.swiggy.android.giftingCart.d) y4Var.t.get();
                vVar.B = (in.swiggy.android.commonsui.exoplayerpool.c) w1Var2.Fa.get();
                vVar.C = dagger.internal.b.a(y4Var.w);
                vVar.D = dagger.internal.b.a(y4Var.x);
                vVar.E = dagger.internal.b.a(w1Var2.La);
                vVar.F = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) y4Var.y.f27364a));
                vVar.G = l0.a();
                vVar.H = dagger.internal.b.a(y4Var.c3);
                vVar.I = (in.swiggy.android.instamart.repository.f) y4Var.d3.get();
                vVar.J = (in.swiggy.android.analytics.impl.a) w1Var2.Q.get();
                vVar.K = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                vVar.L = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
                vVar.M = (in.swiggy.android.instamart.repository.a) w1Var2.lb.get();
                vVar.N = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                vVar.O = (in.swiggy.android.viewmodelfactoryutils.l) y4Var.b3.get();
                vVar.P = dagger.internal.b.a(y4Var.e3);
                vVar.Q = dagger.internal.b.a(y4Var.g3);
                vVar.R = dagger.internal.b.a(y4Var.B2);
                vVar.S = (dagger.b) y4Var.h3.f27364a;
                vVar.T = (dagger.b) y4Var.i3.f27364a;
                vVar.U = dagger.internal.b.a(y4Var.j3);
                vVar.V = y4Var.e();
                vVar.W = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) y4Var.V2.f27364a, (dagger.b) y4Var.W2.f27364a));
                vVar.X = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.productdetailscta.b((dagger.b) y4Var.k3.f27364a));
                vVar.Y = dagger.internal.b.a(y4Var.P);
                vVar.Z = (in.swiggy.android.mxn.grid.nativemxn.j) y4Var.G.get();
                ImmutableSet.p(new in.swiggy.android.instamart_widgets.colorvariant.c((dagger.b) y4Var.l3.f27364a));
                ImmutableSet.p(new in.swiggy.android.instamart_widgets.imagevariant.c((dagger.b) y4Var.m3.f27364a));
                ImmutableSet.p(new in.swiggy.android.instamart_widgets.quantityvariant.c((dagger.b) y4Var.n3.f27364a));
                ImmutableSet.p(new in.swiggy.android.instamart_widgets.sizevariant.c((dagger.b) y4Var.o3.f27364a));
                vVar.c0 = dagger.internal.b.a(y4Var.q3);
                vVar.x3 = (in.swiggy.android.instamart_overlay_kit.data.a) y4Var.r3.get();
                return vVar;
            case 11:
                QuickOverlayActivity quickOverlayActivity = y4Var.f40625a;
                quickOverlayActivity.getClass();
                in.swiggy.android.commonsui.lifecycle.a aVar2 = (in.swiggy.android.commonsui.lifecycle.a) quickOverlayActivity.K.getF87262a();
                com.facebook.appevents.internal.e.i(aVar2);
                return aVar2;
            case 12:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) y4Var.o.get());
            case 13:
                in.swiggy.android.feature.web.a aVar3 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                QuickOverlayActivity quickOverlayActivity2 = y4Var.f40625a;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar3.getClass();
                quickOverlayActivity2.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar3, quickOverlayActivity2, cVar, sharedPreferences, NativePDPProcessor.PERF_SCREEN_NAME_PDP, null, null, 96);
            case 14:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) y4Var.r.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) y4Var.s.get());
            case 15:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) y4Var.q.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 16:
                QuickOverlayActivity quickOverlayActivity3 = y4Var.f40625a;
                quickOverlayActivity3.getClass();
                return quickOverlayActivity3;
            case 17:
                return i9.e((AppCompatActivity) y4Var.q.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 18:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) y4Var.u.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(y4Var.v);
                w1 w1Var3 = y4Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var3.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var3.v9);
                return h1Var;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 20:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 21:
                in.swiggy.android.mxn.instamart.crossitems.c cVar2 = new in.swiggy.android.mxn.instamart.crossitems.c();
                w1 w1Var4 = y4Var.b;
                in.swiggy.android.instamart.api.b bVarG = w1Var4.G();
                in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) y4Var.z.get();
                w1 w1Var5 = y4Var.b;
                cVar2.f59801a = new androidx.camera.core.imagecapture.k(bVarG, new in.swiggy.android.instamart.transformers.b(cVar3, (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), (in.swiggy.android.tejas.api.c) y4Var.A.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i5));
                cVar2.b = (in.swiggy.android.imCart.y) w1Var4.E3.get();
                cVar2.f59802c = (in.swiggy.android.instamart.repository.k) w1Var4.Y.get();
                cVar2.f59803d = (in.swiggy.android.viewmodelfactoryutils.l) y4Var.b3.get();
                cVar2.f59804e = (in.swiggy.koordinates.compass.core.b) w1Var4.v.get();
                cVar2.f59805f = (IFeatureFlags) w1Var4.f40463h.get();
                return cVar2;
            case 22:
                return da.b((fa) w1Var.r8.get());
            case 23:
                return i9.h((fa) w1Var.r8.get());
            case 24:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.p((in.swiggy.android.viewmodelfactoryutils.e) y4Var.a3.get()), ImmutableMap.k(), w1Var.t(), (String) y4Var.B.get());
            case 25:
                dagger.internal.e eVar = y4Var.C;
                w1 w1Var6 = y4Var.b;
                in.swiggy.android.feature.listing.factories.c cVar4 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar.get(), (dagger.b) y4Var.J.f27364a, (dagger.b) y4Var.L.f27364a, (dagger.b) y4Var.M.f27364a, (dagger.b) y4Var.N.f27364a, (String) y4Var.B.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (in.swiggy.android.mndutils.interfaces.p) y4Var.o.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) y4Var.P.get(), (String) y4Var.Q.get(), (String) y4Var.R.get(), (dagger.b) y4Var.F2.f27364a, (dagger.b) y4Var.G2.f27364a, (dagger.b) y4Var.H2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) y4Var.I2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) y4Var.D2.f27364a, (dagger.b) y4Var.E2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) y4Var.J2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) y4Var.K2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(y4Var.a(), (dagger.b) y4Var.L2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) y4Var.C2.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (in.swiggy.android.gridsectionfactory.view.a) y4Var.F.get(), dagger.internal.b.a(w1Var6.E3), dagger.internal.b.a(w1Var6.La), (SharedPreferences) w1Var6.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) y4Var.M2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) y4Var.N2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) y4Var.y.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) y4Var.Q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) y4Var.R2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) y4Var.S2.f27364a)), y4Var.e(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) y4Var.V2.f27364a, (dagger.b) y4Var.W2.f27364a)), dagger.internal.b.a(y4Var.x), (dagger.b) y4Var.X2.f27364a, (dagger.b) y4Var.Y2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) y4Var.Z2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.listingkit.utils.f(y4Var.b()));
                cVar4.W = (in.swiggy.android.apputils.d0) w1Var6.l3.get();
                return cVar4;
            case 26:
                return new in.swiggy.android.mxn.analytics.c((String) y4Var.B.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "-";
            case 28:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) y4Var.D.get();
                bVar.getClass();
                return bVar;
            case 29:
                return new io.reactivex.processors.c();
            case 30:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) y4Var.F.get());
            case 31:
                y4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 32:
                return Boolean.FALSE;
            case 33:
                QuickOverlayActivity quickOverlayActivity4 = y4Var.f40625a;
                quickOverlayActivity4.getClass();
                return (in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity4.D0();
            case 34:
            case 38:
            case 51:
            case 54:
                return null;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                io.reactivex.disposables.a aVar4 = (io.reactivex.disposables.a) y4Var.O.get();
                aVar4.getClass();
                return aVar4;
            case 36:
                return new io.reactivex.disposables.a();
            case 37:
                return "";
            case 39:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 40:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 42:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 43:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 44:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 45:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 46:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 47:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 49:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 50:
                return new in.swiggy.android.dish.impl.a();
            case 52:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 53:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) y4Var.B.get(), dagger.internal.b.a(y4Var.b.N), (String) y4Var.B.get());
            case 55:
                return new in.swiggy.android.menu.impl.a();
            case 56:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 57:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) y4Var.c());
            case 58:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 59:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 61:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 62:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) y4Var.q.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) y4Var.q2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) y4Var.b2.get());
                w1 w1Var7 = y4Var.b;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var7.X1.get();
                gVar.q = w1Var7.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var7.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var7.w3.get();
                return gVar;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                QuickOverlayActivity quickOverlayActivity5 = y4Var.f40625a;
                quickOverlayActivity5.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(quickOverlayActivity5);
            case 64:
                y4Var.getClass();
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
            case 65:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) y4Var.c0.f27364a, (io.reactivex.internal.disposables.a) y4Var.P.get());
                dVar.f74521e = y4Var.a();
                dVar.f74522f = (in.swiggy.android.dish.impl.a) y4Var.Y1.get();
                w1 w1Var8 = y4Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var8.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var8.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var8.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) y4Var.Z1.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) y4Var.I.get();
                return dVar;
            case 66:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var.u2.get();
                aVar5.getClass();
                bVar2.b = aVar5;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var.u2.get();
                aVar6.getClass();
                bVar3.b = aVar6;
                return ImmutableMap.l(rxWidgetType, bVar2, rxWidgetType2, bVar3);
            case 67:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar5 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar2 = y4Var.r2;
                w1 w1Var9 = y4Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar5, jVar, iVar, aVar7, (in.swiggy.android.cartkit.interfaces.a) eVar2.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var9.f40463h.get()), (ICartServiceProvider) y4Var.b2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) y4Var.K.get(), (in.swiggy.android.dishkit.interfaces.a) y4Var.Z1.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) y4Var.P.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var9.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var9.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) y4Var.I.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 68:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var.u2.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var.u2.get();
                aVar11.getClass();
                aVar10.b = aVar11;
                return ImmutableMap.l(rxWidgetType3, aVar8, rxWidgetType4, aVar10);
            case 69:
                y4Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                y4 y4Var2 = y4Var.f40626c;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var2.u2.get();
                aVar12.getClass();
                cVar6.b = aVar12;
                n0VarA3.b(obj, cVar6);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var2.u2.get();
                aVar13.getClass();
                cVar7.b = aVar13;
                n0VarA3.b(obj2, cVar7);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var2.u2.get();
                aVar14.getClass();
                cVar8.b = aVar14;
                n0VarA3.b(obj3, cVar8);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var2.u2.get();
                aVar15.getClass();
                cVar9.b = aVar15;
                n0VarA3.b(obj4, cVar9);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var2.u2.get();
                aVar16.getClass();
                cVar10.b = aVar16;
                n0VarA3.b(obj5, cVar10);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) y4Var2.u2.get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i2));
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                y4Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 71:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar17 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                w1 w1Var10 = y4Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar17, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var10.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get(), y4Var.B2, (IFeatureFlags) w1Var10.f40463h.get(), dagger.internal.b.a(w1Var10.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var10.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var10.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get(), (SharedPreferences) w1Var10.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var10.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var10.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var10.Y.get(), y4Var.I, w1Var10.P0(), (in.swiggy.android.analytics.impl.a) w1Var10.Q.get(), w1Var10.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get(), dagger.internal.b.a(w1Var10.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) y4Var.h2.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var10.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var10.Z.get(), w1Var10.n0(), w1Var10.H(), w1Var10.J0(), (in.swiggy.android.imCart.u) w1Var10.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var10.y9.get(), w1Var10.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get(), (in.swiggy.android.apputils.c0) w1Var10.s3.get()));
            case 72:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) y4Var.P.get());
            case 73:
                return new in.swiggy.android.listingkit.utils.f(y4Var.b());
            case 74:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 75:
                return new MutableLiveData();
            case 76:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 77:
                return l0.a();
            case 78:
                w1 w1Var11 = y4Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var11.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var11.r.get()));
            case 79:
                in.swiggy.android.instamart.api.b bVarG2 = w1Var.G();
                dagger.internal.e eVar3 = y4Var.z;
                w1 w1Var12 = y4Var.b;
                return new in.swiggy.android.instamart.repository.f(bVarG2, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), (in.swiggy.android.analytics.newrelic.b) w1Var12.f40465j.get()), (in.swiggy.android.tejas.api.c) y4Var.A.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var12.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i5));
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 81:
                return in.swiggy.android.dagger.appanalytics.b.j((AppCompatActivity) y4Var.q.get(), (in.swiggy.android.giftingCart.d) y4Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.listingkit.interfaces.k) y4Var.p.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) y4Var.f3.f27364a);
            case 82:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(y4Var.F), dagger.internal.b.a(y4Var.p3));
            case 83:
                y4Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 84:
                return new in.swiggy.android.instamart_overlay_kit.data.a();
            case 85:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 86:
                in.swiggy.android.feature.header.location.c cVar11 = new in.swiggy.android.feature.header.location.c((AppCompatActivity) y4Var.q.get());
                w1 w1Var13 = y4Var.b;
                dagger.internal.b.a(w1Var13.f40463h);
                return cVar11;
            default:
                defpackage.e.d(i6);
                return null;
        }
    }

    private final Object b() {
        s0 s0Var = (s0) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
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
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) ((n) s0Var.f40252e).f40011e.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((q4) s0Var.f40253f), dagger.internal.b.a((q4) s0Var.f40254g), dagger.internal.b.a((q4) s0Var.f40255h), dagger.internal.b.a((q4) s0Var.f40256i), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((q4) s0Var.f40257j), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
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
        n nVar = (n) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        switch (i2) {
            case 0:
                nVar.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(90);
                w1 w1Var2 = nVar.b;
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
                n0VarA.b(ReelsFragment.class, (q4) nVar.f40016j);
                n0VarA.b(V2CustomizationHalfFragment.class, (q4) nVar.f40017k);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, (q4) nVar.f40018l);
                n0VarA.b(ComboCustomisationBottomSheet.class, (q4) nVar.f40019m);
                n0VarA.b(SingleStepCustomizationFragment.class, (q4) nVar.n);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, (q4) nVar.o);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new z4(w1Var, nVar, 5);
            case 2:
                return new z4(w1Var, nVar, 1);
            case 3:
                return new z4(w1Var, nVar, 3);
            case 4:
                return new z4(w1Var, nVar, 0);
            case 5:
                return new z4(w1Var, nVar, 4);
            case 6:
                return new z4(w1Var, nVar, 2);
            case 7:
                return new in.swiggy.android.reels.activity.a();
            case 8:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 9:
                in.swiggy.android.dodineoutwidgets.viewmodels.h hVar = new in.swiggy.android.dodineoutwidgets.viewmodels.h(dagger.internal.b.a(w1Var.f40459d), dagger.internal.b.a(w1Var.N), dagger.internal.b.a(w1Var.f40463h));
                hVar.f46793d = dagger.internal.b.a(nVar.f40011e);
                w1 w1Var3 = nVar.b;
                hVar.f46794e = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                hVar.f46795f = dagger.internal.b.a(w1Var3.o);
                hVar.f46796g = dagger.internal.b.a(w1Var3.v9);
                return hVar;
            case 10:
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) nVar.f40010d.get();
                pVar.getClass();
                return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
            case 11:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                ReelsActivity reelsActivity = (ReelsActivity) nVar.f40015i;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                reelsActivity.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, reelsActivity, cVar, sharedPreferences, "reels", null, null, 96);
            case 12:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 13:
                AppCompatActivity appCompatActivity = (AppCompatActivity) nVar.f40014h.get();
                w1 w1Var4 = nVar.b;
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g(appCompatActivity, (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.analytics.impl.a) w1Var4.Q.get(), (SharedPreferences) w1Var4.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var4.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get(), (in.swiggy.android.commoninterfaces.f) nVar.r.get(), (in.swiggy.android.differentialapps.b) w1Var4.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var4.W1.get(), (ICartServiceProvider) nVar.f40013g.get());
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var4.X1.get();
                gVar.q = w1Var4.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var4.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var4.w3.get();
                return gVar;
            case 14:
                ReelsActivity reelsActivity2 = (ReelsActivity) nVar.f40015i;
                reelsActivity2.getClass();
                return reelsActivity2;
            case 15:
                ReelsActivity reelsActivity3 = (ReelsActivity) nVar.f40015i;
                reelsActivity3.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(reelsActivity3);
            case 16:
                return new in.swiggy.android.dynamicwidget.a();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object d() {
        q qVar = (q) this.f40194d;
        w1 w1Var = qVar.b;
        int i2 = this.f40193c;
        if (i2 != 0) {
            int i3 = 1;
            w1 w1Var2 = this.b;
            if (i2 == 1) {
                return new m(w1Var2, qVar, 6);
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var2.G0());
                }
                if (i2 != 4) {
                    defpackage.e.d(i2);
                    return null;
                }
                in.swiggy.android.referral.landing.b bVar = new in.swiggy.android.referral.landing.b(0);
                in.swiggy.android.referral.landing.b bVar2 = new in.swiggy.android.referral.landing.b(i3);
                in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
                aVar.getClass();
                return ((in.swiggy.android.dependencyconfig.d) aVar).a() == AppType.Toing ? bVar2 : bVar;
            }
            in.swiggy.android.tejas.feature.referral.repository.b bVar3 = new in.swiggy.android.tejas.feature.referral.repository.b(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get())));
            in.swiggy.android.tejas.feature.referral.repository.a aVar2 = new in.swiggy.android.tejas.feature.referral.repository.a(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get())));
            in.swiggy.android.tejas.feature.referral.b bVar4 = new in.swiggy.android.tejas.feature.referral.b(new in.swiggy.android.tejas.feature.referral.repository.h(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get())));
            in.swiggy.android.mvvm.services.f fVarA = qVar.a();
            in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
            dVar.getClass();
            in.swiggy.android.referral.d0 d0Var = new in.swiggy.android.referral.d0(bVar3, aVar2, bVar4, fVarA, dVar);
            d0Var.f62575i = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            d0Var.f62576j = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
            d0Var.f62577k = (SharedPreferences) w1Var.f40459d.get();
            d0Var.f62578l = (in.swiggy.android.referral.t) w1Var.Pb.get();
            d0Var.f62579m = (IFeatureFlags) w1Var.f40463h.get();
            in.swiggy.android.referral.l0 l0Var = new in.swiggy.android.referral.l0(new in.swiggy.android.tejas.feature.referral.repository.b(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get()))), new in.swiggy.android.tejas.feature.referral.repository.a(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get()))), new in.swiggy.android.tejas.feature.referral.b(new in.swiggy.android.tejas.feature.referral.repository.h(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get()))), qVar.a(), dagger.internal.b.a((q4) qVar.f40164g), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            l0Var.f62575i = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            l0Var.f62576j = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
            l0Var.f62577k = (SharedPreferences) w1Var.f40459d.get();
            l0Var.f62578l = (in.swiggy.android.referral.t) w1Var.Pb.get();
            l0Var.f62579m = (IFeatureFlags) w1Var.f40463h.get();
            in.swiggy.android.commons.utils.a aVar3 = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
            aVar3.getClass();
            return ((in.swiggy.android.dependencyconfig.d) aVar3).a() == AppType.Toing ? l0Var : d0Var;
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
        n0VarA.b(FaqBottomSheetFragment.class, (q4) qVar.f40162e);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object e() {
        c5 c5Var = (c5) this.f40194d;
        w1 w1Var = c5Var.b;
        int i2 = this.f40193c;
        if (i2 != 0) {
            w1 w1Var2 = this.b;
            if (i2 == 1) {
                return new m(w1Var2, c5Var, 5);
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var2.G0());
                }
                defpackage.e.d(i2);
                return null;
            }
            in.swiggy.android.tejas.feature.referral.repository.b bVar = new in.swiggy.android.tejas.feature.referral.repository.b(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get())));
            in.swiggy.android.tejas.feature.referral.repository.a aVar = new in.swiggy.android.tejas.feature.referral.repository.a(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get())));
            in.swiggy.android.tejas.feature.referral.b bVar2 = new in.swiggy.android.tejas.feature.referral.b(new in.swiggy.android.tejas.feature.referral.repository.h(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get())));
            in.swiggy.android.mvvm.services.f fVarA = c5Var.a();
            in.swiggy.android.commoninterfaces.d dVar = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
            dVar.getClass();
            in.swiggy.android.referral.d0 d0Var = new in.swiggy.android.referral.d0(bVar, aVar, bVar2, fVarA, dVar);
            d0Var.f62575i = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            d0Var.f62576j = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
            d0Var.f62577k = (SharedPreferences) w1Var.f40459d.get();
            d0Var.f62578l = (in.swiggy.android.referral.t) w1Var.Pb.get();
            d0Var.f62579m = (IFeatureFlags) w1Var.f40463h.get();
            in.swiggy.android.referral.l0 l0Var = new in.swiggy.android.referral.l0(new in.swiggy.android.tejas.feature.referral.repository.b(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get()))), new in.swiggy.android.tejas.feature.referral.repository.a(new in.swiggy.android.tejas.feature.referral.repository.f(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get()))), new in.swiggy.android.tejas.feature.referral.b(new in.swiggy.android.tejas.feature.referral.repository.h(in.swiggy.android.tejas.dinersone.feature.dineout.a.D((Retrofit) w1Var.G3.get()))), c5Var.a(), dagger.internal.b.a((q4) c5Var.f39412f), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            l0Var.f62575i = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            l0Var.f62576j = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
            l0Var.f62577k = (SharedPreferences) w1Var.f40459d.get();
            l0Var.f62578l = (in.swiggy.android.referral.t) w1Var.Pb.get();
            l0Var.f62579m = (IFeatureFlags) w1Var.f40463h.get();
            in.swiggy.android.commons.utils.a aVar2 = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
            aVar2.getClass();
            return ((in.swiggy.android.dependencyconfig.d) aVar2).a() == AppType.Toing ? l0Var : d0Var;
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
        n0VarA.b(FaqBottomSheetFragment.class, (q4) c5Var.f39410d);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object f() {
        k4 k4Var = (k4) this.f40194d;
        w1 w1Var = (w1) k4Var.f39835c;
        w1 w1Var2 = this.b;
        int i2 = this.f40193c;
        if (i2 == 0) {
            return new in.swiggy.address.requestAddress.b(k4Var.b(), new in.swiggy.address.searchLocation.service.shareAddress.a(dagger.internal.b.a(w1Var.o), dagger.internal.b.a((q4) k4Var.b), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), new androidx.appcompat.view.f((in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get(), k4Var.b(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get()));
        }
        if (i2 == 1) {
            return new in.swiggy.android.tejas.shareaddress.a(in.swiggy.android.launchApi.aggregated.b.n((Retrofit) w1Var2.R5.get()));
        }
        defpackage.e.d(i2);
        return null;
    }

    private final Object g() {
        s0 s0Var = (s0) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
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
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) ((y0) s0Var.f40252e).f40589g.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((q4) s0Var.f40253f), dagger.internal.b.a((q4) s0Var.f40254g), dagger.internal.b.a((q4) s0Var.f40255h), dagger.internal.b.a((q4) s0Var.f40256i), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((q4) s0Var.f40257j), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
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
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) s0Var.b;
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

    private final Object h() {
        x xVar = (x) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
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
        c5 c5Var = (c5) this.f40194d;
        int i2 = this.f40193c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) c5Var.f39410d);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) c5Var.f39409c.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
        w1 w1Var2 = c5Var.b;
        cVar.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        cVar.f50652k = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
        return cVar;
    }

    private final Object j() {
        c5 c5Var = (c5) this.f40194d;
        int i2 = this.f40193c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) c5Var.f39410d);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) c5Var.f39409c.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
        w1 w1Var2 = c5Var.b;
        cVar.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        cVar.f50652k = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
        return cVar;
    }

    private final Object k() {
        w wVar = (w) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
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
        aVar.r = ((x2) wVar.f40451f).e();
        aVar.s = (in.swiggy.grouporder.a) w1Var2.V1.get();
        return aVar;
    }

    private final Object l() {
        c5 c5Var = (c5) this.f40194d;
        int i2 = this.f40193c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) c5Var.f39410d);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) c5Var.f39409c.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
        w1 w1Var2 = c5Var.b;
        cVar.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        cVar.f50652k = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
        return cVar;
    }

    private final Object m() {
        c5 c5Var = (c5) this.f40194d;
        int i2 = this.f40193c;
        if (i2 != 0) {
            if (i2 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) c5Var.f39410d;
            w1 w1Var = this.b;
            in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
            in.swiggy.android.commoninterfaces.a aVar = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
            menuItemDetailsBottomSheetV4Fragment.getClass();
            cVar.getClass();
            aVar.getClass();
            return new in.swiggy.android.menupage.menuclickservice.a(menuItemDetailsBottomSheetV4Fragment, cVar, aVar);
        }
        in.swiggy.android.dish.pdp.viewmodels.h hVar = new in.swiggy.android.dish.pdp.viewmodels.h();
        w1 w1Var2 = c5Var.b;
        hVar.f43770k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        hVar.f43771l = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        hVar.f43772m = (SharedPreferences) w1Var2.f40459d.get();
        hVar.n = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
        hVar.o = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        hVar.p = (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get();
        hVar.q = (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get();
        hVar.r = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        d6 d6Var = (d6) c5Var.f39411e;
        dagger.internal.e eVar = d6Var.f39490m;
        w1 w1Var3 = d6Var.b;
        hVar.s = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
        hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a(d6Var.N2), dagger.internal.b.a(d6Var.r), dagger.internal.b.a(d6Var.v), dagger.internal.b.a(d6Var.s), dagger.internal.b.a(w1Var3.f40465j), dagger.internal.b.a(d6Var.u), dagger.internal.b.a(w1Var3.o9), dagger.internal.b.a(w1Var3.p9));
        hVar.y = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var3.f40463h.get());
        hVar.z = (IFeatureFlags) w1Var2.f40463h.get();
        hVar.A = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        hVar.B = (in.swiggy.android.apputils.f) w1Var2.H5.get();
        return hVar;
    }

    private final Object n() {
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.instamart.usecase.d(w1Var.O0(), dagger.internal.b.a(w1Var.r));
            }
            defpackage.e.d(i2);
            return null;
        }
        a0 a0Var = (a0) this.f40194d;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.j jVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.j(dagger.internal.b.a(w1Var.t), dagger.internal.b.a(w1Var.r), dagger.internal.b.a(w1Var.L7), dagger.internal.b.a(w1Var.K7));
        jVar.f53171h = dagger.internal.b.a((q4) a0Var.f39300d);
        w1 w1Var2 = (w1) a0Var.b;
        jVar.f53172i = dagger.internal.b.a(w1Var2.v);
        jVar.f53173j = ((p4) a0Var.f39299c).e();
        jVar.f53174k = dagger.internal.b.a(w1Var2.N);
        return jVar;
    }

    private final Object o() {
        c5 c5Var = (c5) this.f40194d;
        int i2 = this.f40193c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.feature.voiceSearch.b((VoiceSearchHalfCardFragment) c5Var.f39410d);
            }
            defpackage.e.d(i2);
            return null;
        }
        w1 w1Var = this.b;
        in.swiggy.android.feature.voiceSearch.viewmodels.c cVar = new in.swiggy.android.feature.voiceSearch.viewmodels.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.feature.voiceSearch.b) c5Var.f39409c.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
        w1 w1Var2 = c5Var.b;
        cVar.f50650i = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        cVar.f50651j = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        cVar.f50652k = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
        return cVar;
    }

    private final Object p() {
        x0 x0Var = (x0) this.f40194d;
        w1 w1Var = x0Var.b;
        boolean z = false;
        w1 w1Var2 = this.b;
        int i2 = this.f40193c;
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
                gVar.n = dagger.internal.b.a((q4) x0Var.f40532f);
                dagger.internal.b.a(w1Var.Q);
                gVar.o = dagger.internal.b.a(w1Var.o);
                gVar.p = dagger.internal.b.a(w1Var.Y);
                gVar.q = dagger.internal.b.a(w1Var.lb);
                gVar.r = dagger.internal.b.a(w1Var.v);
                gVar.s = dagger.internal.b.a((q4) x0Var.f40533g);
                gVar.t = dagger.internal.b.a((q4) x0Var.f40536j);
                gVar.u = dagger.internal.b.a(((c2) x0Var.f40531e).f39389i);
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
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((q4) x0Var.f40534h), dagger.internal.b.a((q4) x0Var.f40535i));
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

    private final Object q() {
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        if (i2 != 0) {
            if (i2 == 1) {
                return new in.swiggy.android.instamart.usecase.d(w1Var.O0(), dagger.internal.b.a(w1Var.r));
            }
            defpackage.e.d(i2);
            return null;
        }
        a0 a0Var = (a0) this.f40194d;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.j jVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.j(dagger.internal.b.a(w1Var.t), dagger.internal.b.a(w1Var.r), dagger.internal.b.a(w1Var.L7), dagger.internal.b.a(w1Var.K7));
        jVar.f53171h = dagger.internal.b.a((q4) a0Var.f39300d);
        w1 w1Var2 = (w1) a0Var.b;
        jVar.f53172i = dagger.internal.b.a(w1Var2.v);
        jVar.f53173j = "store-menu-list-instamart";
        jVar.f53174k = dagger.internal.b.a(w1Var2.N);
        return jVar;
    }

    private final Object r() {
        y0 y0Var = (y0) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        switch (i2) {
            case 0:
                y0Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                w1 w1Var2 = y0Var.b;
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
                n0VarA.b(VoiceSearchHalfCardFragment.class, (q4) y0Var.E);
                n0VarA.b(MenuOutletSelectorFragment.class, (q4) y0Var.F);
                n0VarA.b(RestaurantListingFragment.class, (q4) y0Var.G);
                n0VarA.b(SearchFragment.class, (q4) y0Var.H);
                n0VarA.b(TooltipHighlightFragment.class, (q4) y0Var.I);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, (q4) y0Var.J);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, (q4) y0Var.K);
                n0VarA.b(V2CustomizationHalfFragment.class, (q4) y0Var.L);
                n0VarA.b(SingleStepCustomizationFragment.class, (q4) y0Var.M);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, (q4) y0Var.N);
                n0VarA.b(SplitPageOverlayFragment.class, (q4) y0Var.O);
                n0VarA.b(LynxFragment.class, (q4) y0Var.P);
                n0VarA.b(ComboCustomisationBottomSheet.class, (q4) y0Var.Q);
                n0VarA.b(InstamartVariantSelectionFragment.class, (q4) y0Var.R);
                n0VarA.b(GiftingIMVariantSelectionFragment.class, (q4) y0Var.S);
                n0VarA.b(IMFeedbackFragment.class, (q4) y0Var.T);
                n0VarA.b(CouponLessOfferSuccessFragment.class, (q4) y0Var.U);
                n0VarA.b(VegPopupSelectionFragment.class, (q4) y0Var.V);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, (q4) y0Var.W);
                n0VarA.b(OutOfStockFragment.class, (q4) y0Var.X);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new s4(w1Var, y0Var, 18);
            case 2:
                return new s4(w1Var, y0Var, 10);
            case 3:
                return new s4(w1Var, y0Var, 15);
            case 4:
                return new s4(w1Var, y0Var, 19);
            case 5:
                return new s4(w1Var, y0Var, 17);
            case 6:
                return new s4(w1Var, y0Var, 6);
            case 7:
                return new s4(w1Var, y0Var, 5);
            case 8:
                return new s4(w1Var, y0Var, 3);
            case 9:
                return new s4(w1Var, y0Var, 16);
            case 10:
                return new s4(w1Var, y0Var, 11);
            case 11:
                return new s4(w1Var, y0Var, 13);
            case 12:
                return new s4(w1Var, y0Var, 9);
            case 13:
                return new s4(w1Var, y0Var, 2);
            case 14:
                return new s4(w1Var, y0Var, 8);
            case 15:
                return new s4(w1Var, y0Var, 1);
            case 16:
                return new s4(w1Var, y0Var, 7);
            case 17:
                return new s4(w1Var, y0Var, 12);
            case 18:
                return new s4(w1Var, y0Var, 14);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new s4(w1Var, y0Var, 4);
            case 20:
                return new s4(w1Var, y0Var, 0);
            case 21:
                Object obj = y0Var.C;
                return new in.swiggy.android.commonsui.rv.b();
            case 22:
                Object obj2 = y0Var.C;
                return new in.swiggy.android.commonsui.rv.c();
            case 23:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) y0Var.f40588f.get());
            case 24:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) y0Var.f40587e.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                mVar.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, mVar.a0(), cVar, sharedPreferences, "Home", null, null, 96);
            case 25:
                SearchActivity searchActivity = (SearchActivity) y0Var.D;
                searchActivity.getClass();
                return searchActivity;
            case 26:
                y0Var.getClass();
                return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.o()), in.swiggy.android.config.e.c((Application) y0Var.b.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.restaurantlistingpage.g();
            case 28:
                return in.swiggy.android.config.e.b((IMroCartService) w1Var.p0.get(), (c) y0Var.f40592j.get());
            case 29:
                return g.b((AppCompatActivity) y0Var.f40591i.get());
            case 30:
                SearchActivity searchActivity2 = (SearchActivity) y0Var.D;
                searchActivity2.getClass();
                return searchActivity2;
            case 31:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 32:
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                c0Var.getClass();
                return Boolean.valueOf(c0Var.e());
            case 33:
                SearchActivity searchActivity3 = (SearchActivity) y0Var.D;
                searchActivity3.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(searchActivity3);
            case 34:
                return i9.c((in.swiggy.android.imCart.y) w1Var.ca.get(), (in.swiggy.android.cartkit.interfaces.a) y0Var.o.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.giftingCart.e) w1Var.Y9.get(), (in.swiggy.android.discovery.gifting.b) y0Var.p.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return in.swiggy.android.dagger.appanalytics.b.g((AppCompatActivity) y0Var.f40591i.get(), (ICartService) w1Var.fa.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.da.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (IMroCartService) w1Var.p0.get());
            case 36:
                return i9.e((AppCompatActivity) y0Var.f40591i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
            case 37:
                return in.swiggy.android.dagger.appanalytics.b.j((AppCompatActivity) y0Var.f40591i.get(), (in.swiggy.android.giftingCart.d) y0Var.q.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) y0Var.s.f27364a);
            case 38:
                return new MutableLiveData();
            case 39:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.d((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 40:
                in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var3 = y0Var.b;
                aVar2.o = dagger.internal.b.a(w1Var3.V2);
                aVar2.p = (io.reactivex.processors.a) w1Var3.M.get();
                return aVar2;
            case RequestError.NO_DEV_KEY /* 41 */:
                return in.swiggy.android.dagger.appanalytics.b.e((in.swiggy.android.navigation.a) y0Var.w.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 42:
                return in.swiggy.android.dagger.appanalytics.b.l((in.swiggy.android.navigation.a) y0Var.w.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            case 43:
                return in.swiggy.android.dagger.gifting.a.i((in.swiggy.android.navigation.a) y0Var.w.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object s() {
        l2 l2Var = (l2) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        switch (i2) {
            case 0:
                w1 w1Var2 = l2Var.b;
                w1 w1Var3 = l2Var.b;
                androidx.compose.foundation.lazy.staggeredgrid.t tVar = new androidx.compose.foundation.lazy.staggeredgrid.t((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.repositories.saveablecontexts.g) w1Var2.m3.get(), l2Var.b(), (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.swiggylocation.base.a) w1Var2.f40468m.get(), (in.swiggy.android.repositories.address.a) w1Var2.n.get());
                androidx.compose.foundation.lazy.layout.r1 r1Var = new androidx.compose.foundation.lazy.layout.r1((in.swiggy.android.repositories.interfaces.a) w1Var3.o.get(), (in.swiggy.android.swiggylocation.base.a) w1Var3.f40468m.get(), (in.swiggy.koordinates.compass.core.b) w1Var3.v.get());
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var3.f40459d.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var3.f40463h.get();
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var3.v.get();
                Retrofit retrofit = (Retrofit) w1Var3.n3.get();
                in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.d.Companion.getClass();
                retrofit.getClass();
                Object objCreate = retrofit.create(ISwiggyPlacesSearchAPI.class);
                objCreate.getClass();
                in.swiggy.address.searchLocation.c cVar = new in.swiggy.address.searchLocation.c(tVar, r1Var, new in.swiggy.address.searchLocation.sources.searchAddress.b(sharedPreferences, iFeatureFlags, bVar, new in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b((ISwiggyPlacesSearchAPI) objCreate, new in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.e()), w1Var3.C0(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.swiggylocation.base.a) w1Var3.f40468m.get()), new in.swiggy.address.searchLocation.service.shareAddress.a(dagger.internal.b.a(w1Var3.o), dagger.internal.b.a((q4) l2Var.f39879m), (in.swiggy.android.mvvm.services.k) w1Var3.r.get()), new in.swiggy.address.searchLocation.service.deleteAddress.b(dagger.internal.b.a((q4) l2Var.n), dagger.internal.b.a(w1Var3.o), dagger.internal.b.a(w1Var3.f40459d), dagger.internal.b.a(w1Var3.v), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.swiggylocation.base.a) w1Var3.f40468m.get()), l2Var.b(), dagger.internal.b.a(w1Var.f40459d), dagger.internal.b.a(w1Var.t), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.mvvm.viewmodels.location.v3.a) ((q4) l2Var.f39875i).get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), new androidx.appcompat.view.f((in.swiggy.android.repositories.interfaces.a) w1Var3.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var3.v.get(), (in.swiggy.android.repositories.saveablecontexts.g) w1Var3.m3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get()));
                cVar.P = (IFeatureFlags) w1Var3.f40463h.get();
                return cVar;
            case 1:
                in.swiggy.android.mvvm.viewmodels.location.v3.a aVar = new in.swiggy.android.mvvm.viewmodels.location.v3.a((in.swiggy.android.tejas.feature.home.launchconfig.d) ((q4) l2Var.f39874h).get(), (in.swiggy.android.feature.fingerprint.bureau.a) w1Var.l8.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.eventMigration.b) w1Var.t8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get(), (in.swiggy.android.repositories.saveablecontexts.g) w1Var.m3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (IFeatureFlags) w1Var.f40463h.get());
                aVar.f58139l = (io.reactivex.processors.a) l2Var.b.M.get();
                return aVar;
            case 2:
                return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) l2Var.b.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
            case 3:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a((q4) l2Var.f39876j), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a((q4) l2Var.f39877k));
            case 4:
                w1 w1Var4 = l2Var.b;
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(new in.swiggy.android.tejas.feature.discovery.pageskeleton.c(in.swiggy.android.launchApi.aggregated.b.k((Retrofit) w1Var4.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(l2Var.c(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(l2Var.c()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 5:
                return new in.swiggy.android.tejas.feature.listing.accessibility.transformers.a();
            case 6:
                return new DimensionTransformer();
            case 7:
                return new FontTransformer();
            case 8:
                return new in.swiggy.android.tejas.feature.home.transformers.e();
            case 9:
                return da.a((fa) w1Var.r8.get());
            case 10:
                return new in.swiggy.android.discovery.datamanager.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 11:
                return new in.swiggy.android.tejas.shareaddress.a(in.swiggy.android.launchApi.aggregated.b.n((Retrofit) w1Var.R5.get()));
            case 12:
                return new in.swiggy.android.tejas.feature.address.v2.usecase.b(w1Var.d());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object t() {
        x5 x5Var = (x5) this.f40194d;
        int i2 = 0;
        w1 w1Var = this.b;
        int i3 = this.f40193c;
        switch (i3) {
            case 0:
                x5Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(90);
                w1 w1Var2 = x5Var.b;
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
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, x5Var.f40567c);
                n0VarA.b(MenuComboPdpFragment.class, x5Var.f40568d);
                n0VarA.b(V2CustomizationHalfFragment.class, x5Var.f40569e);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, x5Var.f40570f);
                n0VarA.b(ComboCustomisationBottomSheet.class, x5Var.f40571g);
                n0VarA.b(SingleStepCustomizationFragment.class, x5Var.f40572h);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new q3(w1Var, x5Var, i2);
            case 2:
                return new q3(w1Var, x5Var, 1);
            case 3:
                return new q3(w1Var, x5Var, 3);
            case 4:
                return new q3(w1Var, x5Var, 4);
            case 5:
                return new q3(w1Var, x5Var, 2);
            case 6:
                return new q3(w1Var, x5Var, 5);
            case 7:
                in.swiggy.android.discovery.reorder.u uVar = new in.swiggy.android.discovery.reorder.u((in.swiggy.android.discovery.reorder.p) w1Var.j9.get(), (String) x5Var.f40574j.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (IFeatureFlags) w1Var.f40463h.get());
                uVar.f42359h = (in.swiggy.android.viewmodelfactoryutils.l) x5Var.Y1.get();
                uVar.f42360i = (in.swiggy.android.listingkit.interfaces.k) x5Var.o.get();
                uVar.f42361j = (io.reactivex.internal.disposables.a) x5Var.y1.get();
                w1 w1Var3 = x5Var.b;
                uVar.f42362k = (SharedPreferences) w1Var3.f40459d.get();
                uVar.f42363l = (in.swiggy.android.searchkit.f) x5Var.G2.get();
                uVar.f42364m = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                uVar.n = (in.swiggy.android.dish.impl.a) x5Var.r2.get();
                uVar.o = (dagger.b) x5Var.I2.f27364a;
                uVar.p = (in.swiggy.android.itemcollection.quicks.analytics.a) x5Var.v2.get();
                uVar.q = (dagger.b) x5Var.J2.f27364a;
                uVar.r = dagger.internal.b.a(x5Var.b2);
                return uVar;
            case 8:
                return "reorder-explore";
            case 9:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.p((in.swiggy.android.viewmodelfactoryutils.e) x5Var.F2.get()), ImmutableMap.k(), w1Var.t(), (String) x5Var.f40574j.get());
            case 10:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) x5Var.f40575k.get(), (in.swiggy.android.listingkit.interfaces.e) x5Var.f40576l.get(), (in.swiggy.android.listingkit.interfaces.k) x5Var.o.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) x5Var.f40574j.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) x5Var.p.f27364a, (dagger.b) x5Var.D.f27364a, (dagger.b) x5Var.C.f27364a, (dagger.b) x5Var.E.f27364a, (dagger.b) x5Var.F.f27364a, (dagger.b) x5Var.H.f27364a, (dagger.b) x5Var.I.f27364a, (dagger.b) x5Var.J.f27364a, (dagger.b) x5Var.W.f27364a, (dagger.b) x5Var.X.f27364a, (dagger.b) x5Var.Y.f27364a, (dagger.b) x5Var.Z.f27364a, (dagger.b) x5Var.c0.f27364a, (dagger.b) x5Var.p0.f27364a, (dagger.b) x5Var.C0.f27364a, (dagger.b) x5Var.c1.f27364a, (dagger.b) x5Var.e1.f27364a, (dagger.b) x5Var.g1.f27364a, (dagger.b) x5Var.p1.f27364a, (dagger.b) x5Var.x1.f27364a, (dagger.b) x5Var.A1.f27364a, (dagger.b) x5Var.C1.f27364a, (dagger.b) x5Var.T1.f27364a, (dagger.b) x5Var.V1.f27364a, (dagger.b) x5Var.W1.f27364a, (dagger.b) x5Var.X1.f27364a, (dagger.b) x5Var.c2.f27364a, (dagger.b) x5Var.d2.f27364a, (dagger.b) x5Var.e2.f27364a, (dagger.b) x5Var.f2.f27364a, (dagger.b) x5Var.g2.f27364a, (dagger.b) x5Var.i2.f27364a, (dagger.b) x5Var.j2.f27364a, (dagger.b) x5Var.k2.f27364a, (dagger.b) x5Var.l2.f27364a, (dagger.b) x5Var.p2.f27364a, (dagger.b) x5Var.w2.f27364a, (dagger.b) x5Var.x2.f27364a, (dagger.b) x5Var.y2.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) x5Var.A2.f27364a, (dagger.b) x5Var.B2.f27364a, (dagger.b) x5Var.C2.f27364a, (dagger.b) x5Var.D2.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) x5Var.E2.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) x5Var.z.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) x5Var.S.get();
                return fVar;
            case 11:
                String str = (String) x5Var.f40574j.get();
                str.getClass();
                return new in.swiggy.android.feature.landing.analytics.c(str, 0);
            case 12:
                String str2 = (String) x5Var.f40574j.get();
                return m0.z(str2, str2);
            case 13:
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) x5Var.n.get();
                pVar.getClass();
                return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
            case 14:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                AppCompatActivity appCompatActivity = (AppCompatActivity) x5Var.f40577m.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                appCompatActivity.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivity, cVar, sharedPreferences, "MUST_TRY_ACTIVITY", null, null, 96);
            case 15:
                SearchOnReorderActivity searchOnReorderActivity = x5Var.f40566a;
                searchOnReorderActivity.getClass();
                return searchOnReorderActivity;
            case 16:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar.getClass();
                return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.pale_grey_two, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_27dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.g.dimen_17dp, Font.Bold, in.swiggy.android.commonsui.ui.g.dimen_0dp, false);
            case 17:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 18:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 20:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 21:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 22:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 23:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 24:
                return new io.reactivex.processors.c();
            case 25:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 28:
                return null;
            case 26:
                String str3 = (String) x5Var.f40574j.get();
                return n0.u(str3, str3);
            case 29:
                return new MutableLiveData();
            case 30:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) x5Var.x.get();
                bVar.getClass();
                return bVar;
            case 31:
                return new io.reactivex.disposables.a();
            case 32:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 33:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(x5Var.Z1), dagger.internal.b.a(x5Var.a2));
            case 34:
                x5Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(15);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA2.a());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                x5Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 36:
                return new in.swiggy.android.dovoucher.utils.b();
            case 37:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) x5Var.b.G3.get())));
            case 38:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var4 = x5Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var4.o.get(), (SharedPreferences) w1Var4.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) x5Var.f40574j.get(), (Handler) x5Var.n2.get());
            case 39:
                return new Handler(Looper.getMainLooper());
            case 40:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.dish.impl.a();
            case 42:
                SearchOnReorderActivity searchOnReorderActivity2 = x5Var.f40566a;
                searchOnReorderActivity2.getClass();
                return (in.swiggy.android.discovery.reorder.u) searchOnReorderActivity2.D0();
            case 43:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 44:
                String str4 = (String) x5Var.f40574j.get();
                dagger.a aVarA = dagger.internal.b.a(w1Var.N);
                str4.getClass();
                aVarA.getClass();
                return new in.swiggy.android.itemcollection.quicks.analytics.a(str4, aVarA, "Food");
            case 45:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) x5Var.y.f27364a, (io.reactivex.internal.disposables.a) x5Var.y1.get());
                w1 w1Var5 = x5Var.b;
                dVar.f74521e = new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get());
                dVar.f74522f = (in.swiggy.android.dish.impl.a) x5Var.r2.get();
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) x5Var.s2.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) x5Var.S.get();
                return dVar;
            case 46:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) x5Var.Z1.get());
            case 47:
                return new in.swiggy.android.discovery.reorder.a((Context) w1Var.f40460e.f27364a);
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) x5Var.f40577m.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), x5Var.f40566a, (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) x5Var.u2.get());
                w1 w1Var6 = x5Var.b;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var6.X1.get();
                gVar.q = w1Var6.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var6.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var6.w3.get();
                return gVar;
            case 49:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            default:
                defpackage.e.d(i3);
                return null;
        }
    }

    private final Object u() {
        v4 v4Var = (v4) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        switch (i2) {
            case 0:
                in.swiggy.android.nux.loginsignup.sharedlogin.f fVar = new in.swiggy.android.nux.loginsignup.sharedlogin.f((in.swiggy.android.commoninterfaces.l) w1Var.e1.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.logincommon.sharedLogin.a) w1Var.E8.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (IFeatureFlags) w1Var.f40463h.get());
                w1 w1Var2 = v4Var.b;
                fVar.p = (in.swiggy.android.repositories.interfaces.b) w1Var2.f40466k.get();
                fVar.q = (in.swiggy.android.compass.defaulting.d) w1Var2.x1.get();
                fVar.r = (in.swiggy.android.fragmentservices.impl.e) v4Var.f40429c.get();
                fVar.s = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                fVar.t = (SharedPreferences) w1Var2.f40459d.get();
                fVar.u = (io.reactivex.processors.a) w1Var2.M.get();
                fVar.v = w1Var2.B();
                fVar.w = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                fVar.x = (SharedPreferences) w1Var2.f40459d.get();
                fVar.y = (in.swiggy.android.discovery.pageskeleton.request.b) ((q4) v4Var.p).get();
                fVar.z = (in.swiggy.android.eventMigration.b) w1Var2.t8.get();
                fVar.A = (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get();
                fVar.B = (in.swiggy.android.tejas.feature.home.launchconfig.d) ((q4) v4Var.q).get();
                fVar.C = (in.swiggy.android.feature.fingerprint.bureau.a) w1Var2.l8.get();
                w1 w1Var3 = ((e4) v4Var.f40439m).f39537a;
                new in.swiggy.android.tejas.feature.auth.c(new in.swiggy.android.tejas.feature.auth.repository.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.b((Retrofit) w1Var3.G3.get()), in.swiggy.android.launchApi.aggregated.b.D((Retrofit) w1Var3.G3.get())));
                dagger.internal.b.a(w1Var2.M5);
                dagger.internal.b.a(w1Var2.P);
                dagger.internal.b.a(w1Var2.Q);
                return fVar;
            case 1:
                SharedLoginOnboardingFragment sharedLoginOnboardingFragment = (SharedLoginOnboardingFragment) v4Var.f40438l;
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                sharedLoginOnboardingFragment.getClass();
                bVar.getClass();
                locationManager.getClass();
                aVar.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(sharedLoginOnboardingFragment, bVar, locationManager, aVar);
            case 2:
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar2.getClass();
                return new in.swiggy.android.nux.loginsignup.analytics.locationpermission.a(aVar2, "onboarding-screen");
            case 3:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a((q4) v4Var.n), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a((q4) v4Var.o));
            case 4:
                w1 w1Var4 = v4Var.b;
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(new in.swiggy.android.tejas.feature.discovery.pageskeleton.c(in.swiggy.android.launchApi.aggregated.b.k((Retrofit) w1Var4.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(v4Var.b(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(v4Var.b()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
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
                return new in.swiggy.android.tejas.feature.home.launchconfig.d(new in.swiggy.android.tejas.feature.home.launchconfig.c(g.h((Retrofit) ((e4) v4Var.f40439m).f39537a.k2.get()), new in.swiggy.android.tejas.feature.home.launchconfig.transformer.a()));
            case 11:
                in.swiggy.android.nux.onboarding.services.b bVar2 = (in.swiggy.android.nux.onboarding.services.b) v4Var.f40436j.get();
                bVar2.getClass();
                return bVar2.f60894a;
            case 12:
                in.swiggy.android.nux.onboarding.services.c cVarA = g.a((Fragment) v4Var.f40435i.get());
                cVarA.b = new in.swiggy.android.apps.swiggy.a(13);
                w1 w1Var5 = v4Var.b;
                cVarA.f60896c = (SharedPreferences) w1Var5.f40459d.get();
                cVarA.f60897d = new in.swiggy.android.worker.a();
                cVarA.f60898e = (in.swiggy.android.navigation.a) ((e4) v4Var.f40439m).o.get();
                cVarA.f60899f = (in.swiggy.android.commons.ozone.a) w1Var5.M5.get();
                cVarA.f60900g = dagger.internal.b.a(w1Var5.P);
                cVarA.f60901h = dagger.internal.b.a(w1Var5.f40463h);
                cVarA.f60902i = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var5.i9.get();
                cVarA.f60904k = (io.reactivex.processors.a) w1Var5.s8.get();
                return new in.swiggy.android.nux.onboarding.services.b(cVarA, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 13:
                SharedLoginOnboardingFragment sharedLoginOnboardingFragment2 = (SharedLoginOnboardingFragment) v4Var.f40438l;
                sharedLoginOnboardingFragment2.getClass();
                return sharedLoginOnboardingFragment2;
            case 14:
                SharedLoginOnboardingFragment sharedLoginOnboardingFragment3 = (SharedLoginOnboardingFragment) v4Var.f40438l;
                w1 w1Var6 = v4Var.b;
                in.swiggy.android.nux.loginsignup.sharedlogin.c cVar = new in.swiggy.android.nux.loginsignup.sharedlogin.c(sharedLoginOnboardingFragment3, (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get());
                return cVar;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object v() {
        c2 c2Var = (c2) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        switch (i2) {
            case 0:
                c2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(89);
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
                n0VarA.b(ShoppingListFragment.class, (q4) c2Var.o);
                n0VarA.b(ShoppingListResultsFragment.class, (q4) c2Var.p);
                n0VarA.b(InstamartVariantSelectionFragment.class, (q4) c2Var.q);
                n0VarA.b(IMFeedbackFragment.class, (q4) c2Var.r);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, (q4) c2Var.s);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new h5(w1Var, c2Var, 3);
            case 2:
                return new h5(w1Var, c2Var, 4);
            case 3:
                return new h5(w1Var, c2Var, 1);
            case 4:
                return new h5(w1Var, c2Var, 0);
            case 5:
                return new h5(w1Var, c2Var, 2);
            case 6:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39385e.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((q4) c2Var.u).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(c2Var.f39386f);
                w1 w1Var3 = c2Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var3.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var3.v9);
                return h1Var;
            case 7:
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) c2Var.f39384d.get();
                pVar.getClass();
                return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
            case 8:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                AppCompatActivity appCompatActivity = (AppCompatActivity) c2Var.f39383c.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                appCompatActivity.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivity, cVar, sharedPreferences, "ShoppingListActivity", null, null, 96);
            case 9:
                ShoppingListActivity shoppingListActivity = (ShoppingListActivity) c2Var.n;
                shoppingListActivity.getClass();
                return shoppingListActivity;
            case 10:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 11:
                in.swiggy.android.navigation.a aVar2 = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                w1 w1Var4 = c2Var.b;
                aVar2.o = dagger.internal.b.a(w1Var4.V2);
                aVar2.p = (io.reactivex.processors.a) w1Var4.M.get();
                return aVar2;
            case 12:
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g((AppCompatActivity) c2Var.f39383c.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) c2Var.f39388h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) c2Var.f39389i.get());
                w1 w1Var5 = c2Var.b;
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var5.X1.get();
                gVar.q = w1Var5.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var5.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var5.w3.get();
                return gVar;
            case 13:
                ShoppingListActivity shoppingListActivity2 = (ShoppingListActivity) c2Var.n;
                shoppingListActivity2.getClass();
                return new in.swiggy.android.activities.activitywrapper.a(shoppingListActivity2);
            case 14:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object w() {
        p4 p4Var = (p4) this.f40194d;
        int i2 = 1;
        int i3 = 3;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f40193c;
        switch (i4) {
            case 0:
                p4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(90);
                w1 w1Var2 = p4Var.b;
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
                n0VarA.b(VoiceSearchHalfCardFragment.class, (q4) p4Var.o2);
                n0VarA.b(ShoppingListSearchFragment.class, (q4) p4Var.p2);
                n0VarA.b(ShoppingListGenericPopup.class, (q4) p4Var.q2);
                n0VarA.b(ShoppingListVariantSelectionFragment.class, (q4) p4Var.r2);
                n0VarA.b(SaveShoppingListPopup.class, (q4) p4Var.s2);
                n0VarA.b(MiniOverlayFragment.class, (q4) p4Var.t2);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new i5(w1Var, p4Var, i3);
            case 2:
                return new i5(w1Var, p4Var, 4);
            case 3:
                return new i5(w1Var, p4Var, i2);
            case 4:
                return new i5(w1Var, p4Var, 5);
            case 5:
                return new i5(w1Var, p4Var, 2);
            case 6:
                return new i5(w1Var, p4Var, objArr == true ? 1 : 0);
            case 7:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.j jVar = new in.swiggy.android.imshoppinglist.shoppingListV2.search.j(dagger.internal.b.a(w1Var.f40459d));
                w1 w1Var3 = p4Var.b;
                jVar.f53285e = dagger.internal.b.a(w1Var3.r);
                jVar.f53286f = dagger.internal.b.a(p4Var.Z2);
                jVar.f53287g = dagger.internal.b.a(p4Var.f40135j);
                jVar.f53288h = dagger.internal.b.a(p4Var.f40137l);
                jVar.f53290j = dagger.internal.b.a(w1Var3.N);
                jVar.f53291k = dagger.internal.b.a(p4Var.f40134i);
                return jVar;
            case 8:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.data.f fVar = new in.swiggy.android.imshoppinglist.shoppingListV2.search.data.f((in.swiggy.android.imshoppinglist.shoppingListV2.search.data.d) p4Var.f40132g.get());
                fVar.f53248j = dagger.internal.b.a(p4Var.f40134i);
                fVar.f53249k = (in.swiggy.android.viewmodelfactoryutils.l) ((dagger.internal.a) p4Var.H2).get();
                fVar.f53250l = (in.swiggy.android.listingkit.widgets.c) p4Var.Y2.get();
                fVar.f53251m = (dagger.b) p4Var.l2.f27364a;
                fVar.n = (dagger.b) p4Var.m2.f27364a;
                fVar.o = p4Var.e();
                fVar.p = dagger.internal.b.a(p4Var.b.f40463h);
                return fVar;
            case 9:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.data.d dVar = new in.swiggy.android.imshoppinglist.shoppingListV2.search.data.d();
                w1 w1Var4 = p4Var.b;
                dVar.f53233a = (in.swiggy.koordinates.compass.core.b) w1Var4.v.get();
                dVar.b = (in.swiggy.android.instamart.repository.k) w1Var4.Y.get();
                dVar.f53234c = dagger.internal.b.a(p4Var.f40128c);
                dVar.f53235d = dagger.internal.b.a((q4) p4Var.v2);
                dVar.f53236e = dagger.internal.b.a((q4) p4Var.w2);
                dVar.f53237f = p4Var.e();
                return dVar;
            case 10:
                return new in.swiggy.android.tejas.feature.search.d();
            case 11:
                return new in.swiggy.android.instamart.repository.e(w1Var.G(), p4Var.c(), (in.swiggy.android.tejas.api.c) p4Var.f40130e.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) p4Var.b.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(objArr2 == true ? 1 : 0, i3), (IFeatureFlags) w1Var.f40463h.get());
            case 12:
                return da.b((fa) w1Var.r8.get());
            case 13:
                return i9.h((fa) w1Var.r8.get());
            case 14:
                return new in.swiggy.android.instamart.repository.h(w1Var.G(), in.swiggy.android.food.pageviewmodels.a0.j((Retrofit) w1Var.k2.get()), p4Var.c(), (in.swiggy.android.tejas.api.c) p4Var.f40130e.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) p4Var.b.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i3));
            case 15:
                ShoppingListSearchActivity shoppingListSearchActivity = (ShoppingListSearchActivity) p4Var.n2;
                shoppingListSearchActivity.getClass();
                return shoppingListSearchActivity;
            case 16:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) p4Var.f40133h.get());
            case 17:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                AppCompatActivity appCompatActivity = (AppCompatActivity) p4Var.f40131f.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                appCompatActivity.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivity, cVar, sharedPreferences, "Home", null, null, 96);
            case 18:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) p4Var.o.get(), (in.swiggy.android.viewmodelfactoryutils.e) p4Var.U2.get()), ImmutableMap.k(), w1Var.t(), p4Var.e());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.imshoppinglist.shoppingListV2.factories.c cVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.factories.c((dagger.b) p4Var.f40138m.f27364a, (dagger.b) p4Var.n.f27364a);
                w1 w1Var5 = p4Var.b;
                cVar2.f53074c = dagger.internal.b.a(w1Var5.L7);
                cVar2.f53075d = dagger.internal.b.a(w1Var5.K7);
                cVar2.f53076e = dagger.internal.b.a(w1Var5.r);
                return cVar2;
            case 20:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e eVar = new in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e(p4Var.f40131f);
                w1 w1Var6 = p4Var.b;
                eVar.b = dagger.internal.b.a(w1Var6.r);
                eVar.f53321c = dagger.internal.b.a(w1Var6.N);
                eVar.f53322d = dagger.internal.b.a(w1Var6.f40459d);
                eVar.f53323e = dagger.internal.b.a(p4Var.f40133h);
                eVar.f53324f = dagger.internal.b.a(p4Var.f40135j);
                eVar.f53325g = p4Var.e();
                eVar.f53326h = dagger.internal.b.a(p4Var.f40136k);
                eVar.f53327i = dagger.internal.b.a(w1Var6.r3);
                eVar.f53328j = dagger.internal.b.a(w1Var6.db);
                return eVar;
            case 21:
                return new in.swiggy.android.mxn.instamart.shoppingList.state.a();
            case 22:
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) p4Var.f40131f.get();
                appCompatActivity2.getClass();
                return new in.swiggy.android.imshoppinglist.shoppingListV2.toast.a(appCompatActivity2);
            case 23:
                AppCompatActivity appCompatActivity3 = (AppCompatActivity) p4Var.f40131f.get();
                appCompatActivity3.getClass();
                in.swiggy.android.commonapp_kit.discovery.a aVar2 = appCompatActivity3 instanceof in.swiggy.android.commonapp_kit.discovery.a ? (in.swiggy.android.commonapp_kit.discovery.a) appCompatActivity3 : null;
                String strJ = aVar2 == null ? "-" : aVar2.j();
                com.facebook.appevents.internal.e.i(strJ);
                return strJ;
            case 24:
                in.swiggy.android.feature.listing.factories.f fVar2 = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) p4Var.p.get(), (in.swiggy.android.listingkit.interfaces.e) p4Var.q.get(), (in.swiggy.android.listingkit.interfaces.k) p4Var.f40134i.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), p4Var.e(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) p4Var.r.f27364a, (dagger.b) p4Var.y.f27364a, (dagger.b) p4Var.x.f27364a, (dagger.b) p4Var.z.f27364a, (dagger.b) p4Var.A.f27364a, (dagger.b) p4Var.C.f27364a, (dagger.b) p4Var.D.f27364a, (dagger.b) p4Var.E.f27364a, (dagger.b) p4Var.R.f27364a, (dagger.b) p4Var.S.f27364a, (dagger.b) p4Var.T.f27364a, (dagger.b) p4Var.U.f27364a, (dagger.b) p4Var.V.f27364a, (dagger.b) p4Var.W.f27364a, (dagger.b) p4Var.Y.f27364a, (dagger.b) p4Var.Z.f27364a, (dagger.b) p4Var.c0.f27364a, (dagger.b) p4Var.p0.f27364a, (dagger.b) p4Var.A0.f27364a, (dagger.b) p4Var.C0.f27364a, (dagger.b) p4Var.e1.f27364a, (dagger.b) p4Var.g1.f27364a, (dagger.b) p4Var.p1.f27364a, (dagger.b) p4Var.x1.f27364a, (dagger.b) p4Var.y1.f27364a, (dagger.b) p4Var.A1.f27364a, (dagger.b) p4Var.C1.f27364a, (dagger.b) p4Var.T1.f27364a, (dagger.b) p4Var.U1.f27364a, (dagger.b) p4Var.V1.f27364a, (dagger.b) p4Var.W1.f27364a, (dagger.b) p4Var.X1.f27364a, (dagger.b) p4Var.Y1.f27364a, (dagger.b) p4Var.Z1.f27364a, (dagger.b) p4Var.a2.f27364a, (dagger.b) p4Var.c2.f27364a, (dagger.b) p4Var.e2.f27364a, (dagger.b) p4Var.f2.f27364a, (dagger.b) p4Var.g2.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) p4Var.h2.f27364a, (dagger.b) p4Var.i2.f27364a, (dagger.b) p4Var.j2.f27364a, (dagger.b) p4Var.k2.f27364a);
                fVar2.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) ((q4) p4Var.T2).get();
                fVar2.d0 = (in.swiggy.android.listingkit.handlers.a) p4Var.u.get();
                fVar2.e0 = (in.swiggy.android.listingkit.handlers.c) p4Var.N.get();
                return fVar2;
            case 25:
                return new in.swiggy.android.dodineoutwidgets.analytics.a(p4Var.e(), (String) null, (String) null, (in.swiggy.android.dataencryption.c) null);
            case 26:
                return new in.swiggy.android.feature.landing.analytics.c(p4Var.e(), 1);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar.getClass();
                return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.pale_grey_two, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_27dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.g.dimen_17dp, Font.Bold, in.swiggy.android.commonsui.ui.g.dimen_0dp, false);
            case 28:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 29:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 30:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 31:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 32:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 33:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 34:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new io.reactivex.processors.c();
            case 36:
            case 39:
            case 54:
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return null;
            case 37:
                return new in.swiggy.android.discovery.services.d(p4Var.e());
            case 38:
                AppCompatActivity appCompatActivity4 = (AppCompatActivity) p4Var.f40131f.get();
                appCompatActivity4.getClass();
                ShoppingListSearchActivity shoppingListSearchActivity2 = appCompatActivity4 instanceof ShoppingListSearchActivity ? (ShoppingListSearchActivity) appCompatActivity4 : null;
                if (shoppingListSearchActivity2 != null) {
                    return (in.swiggy.android.imshoppinglist.shoppingListV2.search.j) shoppingListSearchActivity2.D0();
                }
                return null;
            case 40:
                return new MutableLiveData();
            case RequestError.NO_DEV_KEY /* 41 */:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) p4Var.s.get();
                bVar.getClass();
                return bVar;
            case 42:
                io.reactivex.disposables.a aVar3 = (io.reactivex.disposables.a) p4Var.c1.get();
                aVar3.getClass();
                return aVar3;
            case 43:
                return new io.reactivex.disposables.a();
            case 44:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 45:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((q4) p4Var.I2), dagger.internal.b.a((q4) p4Var.J2));
            case 46:
                p4Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(15);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA2.a());
            case 47:
                p4Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.dovoucher.utils.b();
            case 49:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) p4Var.b.G3.get())));
            case 50:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var7 = p4Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (SharedPreferences) w1Var7.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), p4Var.e(), (Handler) p4Var.M2.get());
            case 51:
                return new Handler(Looper.getMainLooper());
            case 52:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 53:
                return new in.swiggy.android.dish.impl.a();
            case 55:
                return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
            case 56:
                return new in.swiggy.android.itemcollection.quicks.analytics.a(p4Var.e(), dagger.internal.b.a(w1Var.N), p4Var.e());
            case 57:
                in.swiggy.android.widget.item.meals.d dVar2 = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) p4Var.t.f27364a, (io.reactivex.internal.disposables.a) p4Var.F2.get());
                w1 w1Var8 = p4Var.b;
                dVar2.f74521e = new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get());
                dVar2.f74522f = (in.swiggy.android.dish.impl.a) p4Var.P2.get();
                dVar2.f74523g = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                dVar2.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get();
                dVar2.f74525i = (IFeatureFlags) w1Var8.f40463h.get();
                dVar2.f74526j = (SharedPreferences) w1Var8.f40459d.get();
                dVar2.f74527k = (in.swiggy.android.apputils.c0) w1Var8.s3.get();
                dVar2.f74520d = (in.swiggy.android.dishkit.interfaces.a) p4Var.Q2.get();
                dVar2.f74528l = (in.swiggy.android.listingkit.handlers.c) p4Var.N.get();
                return dVar2;
            case 58:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((q4) p4Var.I2).get());
            case 59:
                String strE = p4Var.e();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(6);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar4 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                w1 w1Var9 = p4Var.b;
                aVar4.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get();
                aVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get();
                aVar4.f79389c = (IFeatureFlags) w1Var9.f40463h.get();
                aVar4.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var9.f40463h.get());
                aVar4.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var9.o.get();
                aVar4.f79392f = (in.swiggy.android.listingkit.interfaces.k) p4Var.f40134i.get();
                aVar4.f79394h = (io.reactivex.internal.disposables.a) p4Var.F2.get();
                aVar4.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get();
                aVar4.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var9.L7.get();
                aVar4.f79397k = (in.swiggy.android.mvvm.services.k) w1Var9.r.get();
                aVar4.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var9.x9.get();
                aVar4.f79399m = (io.reactivex.processors.b) p4Var.s.get();
                aVar4.n = dagger.internal.b.a(w1Var9.y9);
                aVar4.o = (in.swiggy.android.mndutils.interfaces.p) p4Var.f40133h.get();
                aVar4.p = (SharedPreferences) w1Var9.f40459d.get();
                aVar4.f79393g = (in.swiggy.android.listingkit.handlers.a) p4Var.u.get();
                n0VarA3.b(DinersoneRestaurantEntity.class, aVar4);
                n0VarA3.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var9.l3.get(), new in.swiggy.android.feature.landing.analytics.c(p4Var.e(), 6), (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get(), (in.swiggy.android.listingkit.interfaces.k) p4Var.f40134i.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var9.l3.get(), dagger.internal.b.a((dagger.internal.a) p4Var.H2), (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get(), (in.swiggy.android.listingkit.interfaces.k) p4Var.f40134i.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var9.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get(), (in.swiggy.android.listingkit.interfaces.k) p4Var.f40134i.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get(), (in.swiggy.android.listingkit.handlers.b) p4Var.V2.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var9.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get(), (in.swiggy.android.menucommons.datamodel.h1) p4Var.W2.get(), (in.swiggy.android.menu.impl.a) p4Var.X2.get(), (in.swiggy.android.differentialapps.b) w1Var9.s.get(), dagger.internal.b.a((q4) p4Var.K2)));
                n0VarA3.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var9.r.get(), (in.swiggy.android.menu.impl.a) p4Var.X2.get(), (in.swiggy.android.differentialapps.b) w1Var9.s.get()));
                ImmutableMap immutableMapA = n0VarA3.a();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                immutableMapA.getClass();
                return new in.swiggy.android.listingkit.widgets.c(strE, immutableMapA, bVarT);
            case 61:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 62:
                return new in.swiggy.android.menu.impl.a();
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 64:
                AppCompatActivity appCompatActivity5 = (AppCompatActivity) p4Var.f40131f.get();
                appCompatActivity5.getClass();
                return new in.swiggy.android.commonsui.lifecycle.a(appCompatActivity5);
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object x() {
        c2 c2Var = (c2) this.f40194d;
        w1 w1Var = this.b;
        int i2 = this.f40193c;
        switch (i2) {
            case 0:
                c2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(90);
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
                n0VarA.b(ShoppingListGenericPopup.class, (q4) c2Var.o);
                n0VarA.b(MiniOverlayFragment.class, (q4) c2Var.p);
                n0VarA.b(ShoppingListV2FullScreenFragment.class, (q4) c2Var.q);
                n0VarA.b(ShoppingListV2HalfCard.class, (q4) c2Var.r);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, (q4) c2Var.s);
                n0VarA.b(SaveShoppingListPopup.class, (q4) c2Var.t);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                return new k5(w1Var, c2Var, 1);
            case 2:
                return new k5(w1Var, c2Var, 0);
            case 3:
                return new k5(w1Var, c2Var, 4);
            case 4:
                return new k5(w1Var, c2Var, 5);
            case 5:
                return new k5(w1Var, c2Var, 2);
            case 6:
                return new k5(w1Var, c2Var, 3);
            case 7:
                in.swiggy.android.imshoppinglist.shoppingListV2.listing.j jVar = new in.swiggy.android.imshoppinglist.shoppingListV2.listing.j();
                jVar.f53129d = dagger.internal.b.a(c2Var.f39383c);
                w1 w1Var3 = c2Var.b;
                jVar.f53130e = dagger.internal.b.a(w1Var3.E3);
                jVar.f53135j = "store-menu-list-instamart";
                jVar.f53136k = dagger.internal.b.a(w1Var3.N);
                return jVar;
            case 8:
                return new in.swiggy.android.mxn.instamart.shoppingList.state.a();
            case 9:
                return new in.swiggy.android.commonsui.ui.arch.navigation.a();
            case 10:
                in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.b bVar = new in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.b(c2Var.f39385e, (b) w1Var.Db.get());
                w1 w1Var4 = c2Var.b;
                bVar.f53142c = dagger.internal.b.a(w1Var4.r);
                bVar.f53143d = "store-menu-list-instamart";
                bVar.f53144e = dagger.internal.b.a(w1Var4.f40465j);
                bVar.f53145f = dagger.internal.b.a(w1Var4.Z);
                bVar.f53146g = dagger.internal.b.a(w1Var4.N);
                bVar.f53147h = dagger.internal.b.a(c2Var.f39387g);
                bVar.f53148i = dagger.internal.b.a(c2Var.f39383c);
                bVar.f53149j = dagger.internal.b.a(w1Var4.r3);
                return bVar;
            case 11:
                ShoppingListV2Activity shoppingListV2Activity = (ShoppingListV2Activity) c2Var.n;
                shoppingListV2Activity.getClass();
                return shoppingListV2Activity;
            case 12:
                AppCompatActivity appCompatActivity = (AppCompatActivity) c2Var.f39385e.get();
                appCompatActivity.getClass();
                return new in.swiggy.android.imshoppinglist.shoppingListV2.toast.a(appCompatActivity);
            case 13:
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) c2Var.f39385e.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                aVar.getClass();
                appCompatActivity2.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivity2, cVar, sharedPreferences, "Home", null, null, 96);
            case 14:
                c2Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.b(ImmutableBiMap.o(in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.dagger.gifting.a.k()));
            case 15:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39390j.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((q4) c2Var.f39391k).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(c2Var.f39386f);
                w1 w1Var5 = c2Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var5.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var5.v9);
                return h1Var;
            case 16:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) c2Var.f39389i.get());
            case 17:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 18:
                return "store-menu-list-instamart";
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object y() {
        a0 a0Var = (a0) this.f40194d;
        w1 w1Var = (w1) a0Var.b;
        int i2 = this.f40193c;
        if (i2 != 0) {
            w1 w1Var2 = this.b;
            if (i2 == 1) {
                return new m(w1Var2, a0Var, 18);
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
        n0VarA.b(V2SignUpFragment.class, (q4) a0Var.f39299c);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    @Override // javax.inject.a
    public final Object get() {
        d1 d1Var;
        Object u4Var;
        Object n2Var;
        Object bVar;
        int i2 = this.f40192a;
        int i3 = this.f40193c;
        dagger.android.b bVar2 = this.f40194d;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                a0 a0Var = (a0) bVar2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        return new m(w1Var, a0Var, 15);
                    }
                    if (i3 == 2) {
                        return in.swiggy.android.analytics_sdk.b.g((IMroCartService) w1Var.p0.get());
                    }
                    defpackage.e.d(i3);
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
                n0VarA.b(OrderDetailsFragment.class, (q4) a0Var.f39299c);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 1:
                f0 f0Var = (f0) bVar2;
                w1 w1Var3 = f0Var.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        d1Var = new d1(w1Var, f0Var, 1);
                    } else {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                defpackage.e.d(i3);
                                return null;
                            }
                            in.swiggy.android.navigation.a aVar = new in.swiggy.android.navigation.a((in.swiggy.android.feature.web.a) w1Var.e1.get(), new com.moengage.core.internal.repository.e(), w1Var.B0(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (in.swiggy.android.discovery.shortcuts.a) w1Var.k8.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.apputils.e) w1Var.F3.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
                            aVar.o = dagger.internal.b.a(w1Var3.V2);
                            aVar.p = (io.reactivex.processors.a) w1Var3.M.get();
                            return aVar;
                        }
                        d1Var = new d1(w1Var, f0Var, 0);
                    }
                    return d1Var;
                }
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(86);
                n0VarA2.b(MultiVariantItemImageHalfCard.class, w1Var3.I3);
                n0VarA2.b(ChatBubbleService.class, w1Var3.J3);
                n0VarA2.b(ForgotPasswordOTPActivityV2.class, w1Var3.K3);
                n0VarA2.b(LoginActivity.class, w1Var3.L3);
                n0VarA2.b(AddressActivityV5.class, w1Var3.M3);
                n0VarA2.b(SearchLocationActivityV3.class, w1Var3.N3);
                n0VarA2.b(RequestAddressActivity.class, w1Var3.O3);
                n0VarA2.b(AddressFormActivityV2.class, w1Var3.P3);
                n0VarA2.b(OrderDetailsActivity.class, w1Var3.Q3);
                n0VarA2.b(SignUpActivityV2.class, w1Var3.R3);
                n0VarA2.b(SettingsActivity.class, w1Var3.S3);
                n0VarA2.b(LoginLimitErrorActivity.class, w1Var3.T3);
                n0VarA2.b(WebviewActivity.class, w1Var3.U3);
                n0VarA2.b(MultiChatActivity.class, w1Var3.V3);
                n0VarA2.b(DeepLinkActivity.class, w1Var3.W3);
                n0VarA2.b(ForceUpdateActivity.class, w1Var3.X3);
                n0VarA2.b(FullScreenVideoActivityV2.class, w1Var3.Y3);
                n0VarA2.b(AccountContainerActivity.class, w1Var3.Z3);
                n0VarA2.b(DynamicWidgetFragment.class, w1Var3.a4);
                n0VarA2.b(IndividualItemsBottomSheet.class, w1Var3.b4);
                n0VarA2.b(SystemCheckActivity.class, w1Var3.c4);
                n0VarA2.b(SettingsUpdateActivity.class, w1Var3.d4);
                n0VarA2.b(AddressActivityV2.class, w1Var3.e4);
                n0VarA2.b(EditReceiverDetailsFragment.class, w1Var3.f4);
                n0VarA2.b(PrintActivity.class, w1Var3.g4);
                n0VarA2.b(PrintDocumentActivity.class, w1Var3.h4);
                n0VarA2.b(RatingSampleHalfCardFragment.class, w1Var3.i4);
                n0VarA2.b(LoginActivityV2.class, w1Var3.j4);
                n0VarA2.b(SearchOnReorderActivity.class, w1Var3.k4);
                n0VarA2.b(FiltersActivityV3.class, w1Var3.l4);
                n0VarA2.b(ReelsActivity.class, w1Var3.m4);
                n0VarA2.b(HomeActivity.class, w1Var3.n4);
                n0VarA2.b(ViewCartLynxActivity.class, w1Var3.o4);
                n0VarA2.b(TrackOrderActivity.class, w1Var3.p4);
                n0VarA2.b(CombinedInventoryActivity.class, w1Var3.q4);
                n0VarA2.b(DineoutScenesActivity.class, w1Var3.r4);
                n0VarA2.b(InstamartRatingActivity.class, w1Var3.s4);
                n0VarA2.b(RatingActivity.class, w1Var3.t4);
                n0VarA2.b(DashActivity.class, w1Var3.u4);
                n0VarA2.b(FullScreenVideoActivity.class, w1Var3.v4);
                n0VarA2.b(FullScreenPortraitVideoActivity.class, w1Var3.w4);
                n0VarA2.b(IMLauncherActivity.class, w1Var3.x4);
                n0VarA2.b(LandingCollectionListingActivity.class, w1Var3.y4);
                n0VarA2.b(CollectionActivity.class, w1Var3.z4);
                n0VarA2.b(IrctcActivity.class, w1Var3.A4);
                n0VarA2.b(LynxActivity.class, w1Var3.B4);
                n0VarA2.b(LynxActivityTransparent.class, w1Var3.C4);
                n0VarA2.b(SearchActivity.class, w1Var3.D4);
                n0VarA2.b(SeoDeeplinkCoordinatorActivity.class, w1Var3.E4);
                n0VarA2.b(InstamartProductDescriptionActivity.class, w1Var3.F4);
                n0VarA2.b(MenuV2Activity.class, w1Var3.G4);
                n0VarA2.b(SuggesterActivity.class, w1Var3.H4);
                n0VarA2.b(FileStorageListingActivity.class, w1Var3.I4);
                n0VarA2.b(ScratchCardsActivity.class, w1Var3.J4);
                n0VarA2.b(UserPhoneNumberConsentActivity.class, w1Var3.K4);
                n0VarA2.b(ThemeDropPopupDialog.class, w1Var3.L4);
                n0VarA2.b(FtuePopupDialog.class, w1Var3.M4);
                n0VarA2.b(ReferralActivity.class, w1Var3.N4);
                n0VarA2.b(ReferralXMLActivity.class, w1Var3.O4);
                n0VarA2.b(ReferralSearchActivity.class, w1Var3.P4);
                n0VarA2.b(LatLngCorrectionActivity.class, w1Var3.Q4);
                n0VarA2.b(BookingCardListActivity.class, w1Var3.R4);
                n0VarA2.b(ShoppingListActivity.class, w1Var3.S4);
                n0VarA2.b(QuickOverlayActivity.class, w1Var3.T4);
                n0VarA2.b(IMPdpActivity.class, w1Var3.U4);
                n0VarA2.b(DataShareActivity.class, w1Var3.V4);
                n0VarA2.b(MiniOverlayWrapperActivity.class, w1Var3.W4);
                n0VarA2.b(ShoppingListSearchActivity.class, w1Var3.X4);
                n0VarA2.b(ShoppingListV2Activity.class, w1Var3.Y4);
                n0VarA2.b(ImReelsActivity.class, w1Var3.Z4);
                n0VarA2.b(ImBlockingLoaderActivity.class, w1Var3.a5);
                n0VarA2.b(ComposeHostActivity.class, w1Var3.b5);
                n0VarA2.b(InstamartPrintComposeHostActivity.class, w1Var3.c5);
                n0VarA2.b(DineoutMenuActivity.class, w1Var3.d5);
                n0VarA2.b(DineoutGalleryActivity.class, w1Var3.e5);
                n0VarA2.b(ChatBotScreenActivity.class, w1Var3.f5);
                n0VarA2.b(PayBillDineoutActivity.class, w1Var3.g5);
                n0VarA2.b(DineoutRestaurantDetailActivity.class, w1Var3.h5);
                n0VarA2.b(EventsDetailActivity.class, w1Var3.i5);
                n0VarA2.b(ContactPickerActivity.class, w1Var3.j5);
                n0VarA2.b(DoDigitalMenuActivity.class, w1Var3.k5);
                n0VarA2.b(AppUpdateBroadcastReceiver.class, w1Var3.l5);
                n0VarA2.b(ChatNotificationReplyReceiver.class, w1Var3.m5);
                n0VarA2.b(MenuSharedReceiver.class, w1Var3.n5);
                n0VarA2.b(PayBillDineoutFragment.class, (q4) f0Var.f39572c);
                n0VarA2.b(CameraFragment.class, (q4) f0Var.f39573d);
                return new dagger.android.c(n0VarA2.a(), ImmutableMap.k());
            case 2:
                s0 s0Var = (s0) bVar2;
                switch (i3) {
                    case 0:
                        com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(86);
                        w1 w1Var4 = s0Var.f40250c;
                        n0VarA3.b(MultiVariantItemImageHalfCard.class, w1Var4.I3);
                        n0VarA3.b(ChatBubbleService.class, w1Var4.J3);
                        n0VarA3.b(ForgotPasswordOTPActivityV2.class, w1Var4.K3);
                        n0VarA3.b(LoginActivity.class, w1Var4.L3);
                        n0VarA3.b(AddressActivityV5.class, w1Var4.M3);
                        n0VarA3.b(SearchLocationActivityV3.class, w1Var4.N3);
                        n0VarA3.b(RequestAddressActivity.class, w1Var4.O3);
                        n0VarA3.b(AddressFormActivityV2.class, w1Var4.P3);
                        n0VarA3.b(OrderDetailsActivity.class, w1Var4.Q3);
                        n0VarA3.b(SignUpActivityV2.class, w1Var4.R3);
                        n0VarA3.b(SettingsActivity.class, w1Var4.S3);
                        n0VarA3.b(LoginLimitErrorActivity.class, w1Var4.T3);
                        n0VarA3.b(WebviewActivity.class, w1Var4.U3);
                        n0VarA3.b(MultiChatActivity.class, w1Var4.V3);
                        n0VarA3.b(DeepLinkActivity.class, w1Var4.W3);
                        n0VarA3.b(ForceUpdateActivity.class, w1Var4.X3);
                        n0VarA3.b(FullScreenVideoActivityV2.class, w1Var4.Y3);
                        n0VarA3.b(AccountContainerActivity.class, w1Var4.Z3);
                        n0VarA3.b(DynamicWidgetFragment.class, w1Var4.a4);
                        n0VarA3.b(IndividualItemsBottomSheet.class, w1Var4.b4);
                        n0VarA3.b(SystemCheckActivity.class, w1Var4.c4);
                        n0VarA3.b(SettingsUpdateActivity.class, w1Var4.d4);
                        n0VarA3.b(AddressActivityV2.class, w1Var4.e4);
                        n0VarA3.b(EditReceiverDetailsFragment.class, w1Var4.f4);
                        n0VarA3.b(PrintActivity.class, w1Var4.g4);
                        n0VarA3.b(PrintDocumentActivity.class, w1Var4.h4);
                        n0VarA3.b(RatingSampleHalfCardFragment.class, w1Var4.i4);
                        n0VarA3.b(LoginActivityV2.class, w1Var4.j4);
                        n0VarA3.b(SearchOnReorderActivity.class, w1Var4.k4);
                        n0VarA3.b(FiltersActivityV3.class, w1Var4.l4);
                        n0VarA3.b(ReelsActivity.class, w1Var4.m4);
                        n0VarA3.b(HomeActivity.class, w1Var4.n4);
                        n0VarA3.b(ViewCartLynxActivity.class, w1Var4.o4);
                        n0VarA3.b(TrackOrderActivity.class, w1Var4.p4);
                        n0VarA3.b(CombinedInventoryActivity.class, w1Var4.q4);
                        n0VarA3.b(DineoutScenesActivity.class, w1Var4.r4);
                        n0VarA3.b(InstamartRatingActivity.class, w1Var4.s4);
                        n0VarA3.b(RatingActivity.class, w1Var4.t4);
                        n0VarA3.b(DashActivity.class, w1Var4.u4);
                        n0VarA3.b(FullScreenVideoActivity.class, w1Var4.v4);
                        n0VarA3.b(FullScreenPortraitVideoActivity.class, w1Var4.w4);
                        n0VarA3.b(IMLauncherActivity.class, w1Var4.x4);
                        n0VarA3.b(LandingCollectionListingActivity.class, w1Var4.y4);
                        n0VarA3.b(CollectionActivity.class, w1Var4.z4);
                        n0VarA3.b(IrctcActivity.class, w1Var4.A4);
                        n0VarA3.b(LynxActivity.class, w1Var4.B4);
                        n0VarA3.b(LynxActivityTransparent.class, w1Var4.C4);
                        n0VarA3.b(SearchActivity.class, w1Var4.D4);
                        n0VarA3.b(SeoDeeplinkCoordinatorActivity.class, w1Var4.E4);
                        n0VarA3.b(InstamartProductDescriptionActivity.class, w1Var4.F4);
                        n0VarA3.b(MenuV2Activity.class, w1Var4.G4);
                        n0VarA3.b(SuggesterActivity.class, w1Var4.H4);
                        n0VarA3.b(FileStorageListingActivity.class, w1Var4.I4);
                        n0VarA3.b(ScratchCardsActivity.class, w1Var4.J4);
                        n0VarA3.b(UserPhoneNumberConsentActivity.class, w1Var4.K4);
                        n0VarA3.b(ThemeDropPopupDialog.class, w1Var4.L4);
                        n0VarA3.b(FtuePopupDialog.class, w1Var4.M4);
                        n0VarA3.b(ReferralActivity.class, w1Var4.N4);
                        n0VarA3.b(ReferralXMLActivity.class, w1Var4.O4);
                        n0VarA3.b(ReferralSearchActivity.class, w1Var4.P4);
                        n0VarA3.b(LatLngCorrectionActivity.class, w1Var4.Q4);
                        n0VarA3.b(BookingCardListActivity.class, w1Var4.R4);
                        n0VarA3.b(ShoppingListActivity.class, w1Var4.S4);
                        n0VarA3.b(QuickOverlayActivity.class, w1Var4.T4);
                        n0VarA3.b(IMPdpActivity.class, w1Var4.U4);
                        n0VarA3.b(DataShareActivity.class, w1Var4.V4);
                        n0VarA3.b(MiniOverlayWrapperActivity.class, w1Var4.W4);
                        n0VarA3.b(ShoppingListSearchActivity.class, w1Var4.X4);
                        n0VarA3.b(ShoppingListV2Activity.class, w1Var4.Y4);
                        n0VarA3.b(ImReelsActivity.class, w1Var4.Z4);
                        n0VarA3.b(ImBlockingLoaderActivity.class, w1Var4.a5);
                        n0VarA3.b(ComposeHostActivity.class, w1Var4.b5);
                        n0VarA3.b(InstamartPrintComposeHostActivity.class, w1Var4.c5);
                        n0VarA3.b(DineoutMenuActivity.class, w1Var4.d5);
                        n0VarA3.b(DineoutGalleryActivity.class, w1Var4.e5);
                        n0VarA3.b(ChatBotScreenActivity.class, w1Var4.f5);
                        n0VarA3.b(PayBillDineoutActivity.class, w1Var4.g5);
                        n0VarA3.b(DineoutRestaurantDetailActivity.class, w1Var4.h5);
                        n0VarA3.b(EventsDetailActivity.class, w1Var4.i5);
                        n0VarA3.b(ContactPickerActivity.class, w1Var4.j5);
                        n0VarA3.b(DoDigitalMenuActivity.class, w1Var4.k5);
                        n0VarA3.b(AppUpdateBroadcastReceiver.class, w1Var4.l5);
                        n0VarA3.b(ChatNotificationReplyReceiver.class, w1Var4.m5);
                        n0VarA3.b(MenuSharedReceiver.class, w1Var4.n5);
                        n0VarA3.b(PrintPreviewFragment.class, (q4) s0Var.f40252e);
                        n0VarA3.b(DocumentUploadStatusBottomSheetFragment.class, (q4) s0Var.f40253f);
                        return new dagger.android.c(n0VarA3.a(), ImmutableMap.k());
                    case 1:
                        u4Var = new u4(w1Var, s0Var, 1);
                        break;
                    case 2:
                        u4Var = new u4(w1Var, s0Var, 0);
                        break;
                    case 3:
                        return new in.swiggy.android.feature.print.viewmodels.m();
                    case 4:
                        return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                    case 5:
                        u4Var = new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) s0Var.f40256i.get());
                        break;
                    case 6:
                        PrintActivity printActivity = (PrintActivity) s0Var.b;
                        in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        printActivity.getClass();
                        aVar2.getClass();
                        cVar.getClass();
                        sharedPreferences.getClass();
                        return new in.swiggy.android.fragmentservices.interfaces.a(aVar2, printActivity, cVar, sharedPreferences, "PrintActivity", null, null, 96);
                    case 7:
                        return (IPrintApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), IPrintApi.class);
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
                return u4Var;
            case 3:
                l lVar = (l) bVar2;
                switch (i3) {
                    case 0:
                        com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(86);
                        w1 w1Var5 = lVar.b;
                        n0VarA4.b(MultiVariantItemImageHalfCard.class, w1Var5.I3);
                        n0VarA4.b(ChatBubbleService.class, w1Var5.J3);
                        n0VarA4.b(ForgotPasswordOTPActivityV2.class, w1Var5.K3);
                        n0VarA4.b(LoginActivity.class, w1Var5.L3);
                        n0VarA4.b(AddressActivityV5.class, w1Var5.M3);
                        n0VarA4.b(SearchLocationActivityV3.class, w1Var5.N3);
                        n0VarA4.b(RequestAddressActivity.class, w1Var5.O3);
                        n0VarA4.b(AddressFormActivityV2.class, w1Var5.P3);
                        n0VarA4.b(OrderDetailsActivity.class, w1Var5.Q3);
                        n0VarA4.b(SignUpActivityV2.class, w1Var5.R3);
                        n0VarA4.b(SettingsActivity.class, w1Var5.S3);
                        n0VarA4.b(LoginLimitErrorActivity.class, w1Var5.T3);
                        n0VarA4.b(WebviewActivity.class, w1Var5.U3);
                        n0VarA4.b(MultiChatActivity.class, w1Var5.V3);
                        n0VarA4.b(DeepLinkActivity.class, w1Var5.W3);
                        n0VarA4.b(ForceUpdateActivity.class, w1Var5.X3);
                        n0VarA4.b(FullScreenVideoActivityV2.class, w1Var5.Y3);
                        n0VarA4.b(AccountContainerActivity.class, w1Var5.Z3);
                        n0VarA4.b(DynamicWidgetFragment.class, w1Var5.a4);
                        n0VarA4.b(IndividualItemsBottomSheet.class, w1Var5.b4);
                        n0VarA4.b(SystemCheckActivity.class, w1Var5.c4);
                        n0VarA4.b(SettingsUpdateActivity.class, w1Var5.d4);
                        n0VarA4.b(AddressActivityV2.class, w1Var5.e4);
                        n0VarA4.b(EditReceiverDetailsFragment.class, w1Var5.f4);
                        n0VarA4.b(PrintActivity.class, w1Var5.g4);
                        n0VarA4.b(PrintDocumentActivity.class, w1Var5.h4);
                        n0VarA4.b(RatingSampleHalfCardFragment.class, w1Var5.i4);
                        n0VarA4.b(LoginActivityV2.class, w1Var5.j4);
                        n0VarA4.b(SearchOnReorderActivity.class, w1Var5.k4);
                        n0VarA4.b(FiltersActivityV3.class, w1Var5.l4);
                        n0VarA4.b(ReelsActivity.class, w1Var5.m4);
                        n0VarA4.b(HomeActivity.class, w1Var5.n4);
                        n0VarA4.b(ViewCartLynxActivity.class, w1Var5.o4);
                        n0VarA4.b(TrackOrderActivity.class, w1Var5.p4);
                        n0VarA4.b(CombinedInventoryActivity.class, w1Var5.q4);
                        n0VarA4.b(DineoutScenesActivity.class, w1Var5.r4);
                        n0VarA4.b(InstamartRatingActivity.class, w1Var5.s4);
                        n0VarA4.b(RatingActivity.class, w1Var5.t4);
                        n0VarA4.b(DashActivity.class, w1Var5.u4);
                        n0VarA4.b(FullScreenVideoActivity.class, w1Var5.v4);
                        n0VarA4.b(FullScreenPortraitVideoActivity.class, w1Var5.w4);
                        n0VarA4.b(IMLauncherActivity.class, w1Var5.x4);
                        n0VarA4.b(LandingCollectionListingActivity.class, w1Var5.y4);
                        n0VarA4.b(CollectionActivity.class, w1Var5.z4);
                        n0VarA4.b(IrctcActivity.class, w1Var5.A4);
                        n0VarA4.b(LynxActivity.class, w1Var5.B4);
                        n0VarA4.b(LynxActivityTransparent.class, w1Var5.C4);
                        n0VarA4.b(SearchActivity.class, w1Var5.D4);
                        n0VarA4.b(SeoDeeplinkCoordinatorActivity.class, w1Var5.E4);
                        n0VarA4.b(InstamartProductDescriptionActivity.class, w1Var5.F4);
                        n0VarA4.b(MenuV2Activity.class, w1Var5.G4);
                        n0VarA4.b(SuggesterActivity.class, w1Var5.H4);
                        n0VarA4.b(FileStorageListingActivity.class, w1Var5.I4);
                        n0VarA4.b(ScratchCardsActivity.class, w1Var5.J4);
                        n0VarA4.b(UserPhoneNumberConsentActivity.class, w1Var5.K4);
                        n0VarA4.b(ThemeDropPopupDialog.class, w1Var5.L4);
                        n0VarA4.b(FtuePopupDialog.class, w1Var5.M4);
                        n0VarA4.b(ReferralActivity.class, w1Var5.N4);
                        n0VarA4.b(ReferralXMLActivity.class, w1Var5.O4);
                        n0VarA4.b(ReferralSearchActivity.class, w1Var5.P4);
                        n0VarA4.b(LatLngCorrectionActivity.class, w1Var5.Q4);
                        n0VarA4.b(BookingCardListActivity.class, w1Var5.R4);
                        n0VarA4.b(ShoppingListActivity.class, w1Var5.S4);
                        n0VarA4.b(QuickOverlayActivity.class, w1Var5.T4);
                        n0VarA4.b(IMPdpActivity.class, w1Var5.U4);
                        n0VarA4.b(DataShareActivity.class, w1Var5.V4);
                        n0VarA4.b(MiniOverlayWrapperActivity.class, w1Var5.W4);
                        n0VarA4.b(ShoppingListSearchActivity.class, w1Var5.X4);
                        n0VarA4.b(ShoppingListV2Activity.class, w1Var5.Y4);
                        n0VarA4.b(ImReelsActivity.class, w1Var5.Z4);
                        n0VarA4.b(ImBlockingLoaderActivity.class, w1Var5.a5);
                        n0VarA4.b(ComposeHostActivity.class, w1Var5.b5);
                        n0VarA4.b(InstamartPrintComposeHostActivity.class, w1Var5.c5);
                        n0VarA4.b(DineoutMenuActivity.class, w1Var5.d5);
                        n0VarA4.b(DineoutGalleryActivity.class, w1Var5.e5);
                        n0VarA4.b(ChatBotScreenActivity.class, w1Var5.f5);
                        n0VarA4.b(PayBillDineoutActivity.class, w1Var5.g5);
                        n0VarA4.b(DineoutRestaurantDetailActivity.class, w1Var5.h5);
                        n0VarA4.b(EventsDetailActivity.class, w1Var5.i5);
                        n0VarA4.b(ContactPickerActivity.class, w1Var5.j5);
                        n0VarA4.b(DoDigitalMenuActivity.class, w1Var5.k5);
                        n0VarA4.b(AppUpdateBroadcastReceiver.class, w1Var5.l5);
                        n0VarA4.b(ChatNotificationReplyReceiver.class, w1Var5.m5);
                        n0VarA4.b(MenuSharedReceiver.class, w1Var5.n5);
                        n0VarA4.b(FileUploadBottomSheetFragment.class, (q4) lVar.f39851f);
                        n0VarA4.b(DocumentUploadStatusBottomSheetFragment.class, (q4) lVar.f39852g);
                        return new dagger.android.c(n0VarA4.a(), ImmutableMap.k());
                    case 1:
                        n2Var = new n2(w1Var, lVar, 0);
                        break;
                    case 2:
                        n2Var = new n2(w1Var, lVar, 1);
                        break;
                    case 3:
                        return new in.swiggy.android.print.p((IFeatureFlags) w1Var.f40463h.get());
                    case 4:
                        return new in.swiggy.android.commonsui.ui.arch.navigation.a();
                    case 5:
                        in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) lVar.f39849d.get();
                        pVar.getClass();
                        n2Var = new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
                        break;
                    case 6:
                        in.swiggy.android.feature.web.a aVar3 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                        PrintDocumentActivity printDocumentActivity = (PrintDocumentActivity) lVar.f39850e;
                        in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                        aVar3.getClass();
                        printDocumentActivity.getClass();
                        cVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.fragmentservices.interfaces.a(aVar3, printDocumentActivity, cVar2, sharedPreferences2, "PrintDocumentActivity", null, null, 96);
                    default:
                        defpackage.e.d(i3);
                        return null;
                }
                return n2Var;
            case 4:
                return a();
            case 5:
                return b();
            case 6:
                return c();
            case 7:
                return d();
            case 8:
                return e();
            case 9:
                return f();
            case 10:
                return g();
            case 11:
                return h();
            case 12:
                return i();
            case 13:
                return j();
            case 14:
                return k();
            case 15:
                return l();
            case 16:
                return m();
            case 17:
                return n();
            case 18:
                return o();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return p();
            case 20:
                return q();
            case 21:
                return r();
            case 22:
                return s();
            case 23:
                return t();
            case 24:
                return u();
            case 25:
                return v();
            case 26:
                return w();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return x();
            case 28:
                return y();
            default:
                l lVar2 = (l) bVar2;
                SignUpFragmentV3 signUpFragmentV3 = (SignUpFragmentV3) lVar2.f39850e;
                w1 w1Var6 = lVar2.b;
                if (i3 == 0) {
                    Retrofit retrofit = (Retrofit) w1Var6.G3.get();
                    in.swiggy.android.tejas.feature.signup.di.b.Companion.getClass();
                    retrofit.getClass();
                    ISignUpApi iSignUpApi = (ISignUpApi) retrofit.create(ISignUpApi.class);
                    com.facebook.appevents.internal.e.i(iSignUpApi);
                    in.swiggy.android.nux.loginsignup.ui.username.f fVar = new in.swiggy.android.nux.loginsignup.ui.username.f(new in.swiggy.android.tejas.feature.signup.a(new in.swiggy.android.tejas.feature.signup.repository.a(iSignUpApi)), (Application) w1Var.f40460e.f27364a, w1Var.v(), (in.swiggy.android.nux.loginsignup.j) lVar2.f39848c.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                    fVar.f60976g = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                    fVar.f60977h = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                    fVar.f60978i = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                    fVar.f60979j = (in.swiggy.android.analytics.impl.a) w1Var6.Q.get();
                    fVar.f60980k = (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get();
                    fVar.f60981l = (in.swiggy.android.repositories.interfaces.a) w1Var6.o.get();
                    fVar.f60982m = (in.swiggy.android.repositories.interfaces.b) w1Var6.f40466k.get();
                    fVar.n = (SharedPreferences) w1Var6.f40459d.get();
                    fVar.o = new in.swiggy.android.nux.databinding.a0((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get());
                    fVar.p = dagger.internal.b.a(w1Var6.f40465j);
                    fVar.q = (IFeatureFlags) w1Var6.f40463h.get();
                    fVar.p1 = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                    fVar.x1 = (IFeatureFlags) w1Var6.f40463h.get();
                    return fVar;
                }
                if (i3 == 1) {
                    IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                    iFeatureFlags.getClass();
                    in.swiggy.android.nux.loginsignup.j jVarN = in.swiggy.android.feature.fingerprint.e.N(iFeatureFlags);
                    com.facebook.appevents.internal.e.i(jVarN);
                    return jVarN;
                }
                if (i3 == 2) {
                    in.swiggy.android.nux.onboarding.services.b bVar3 = (in.swiggy.android.nux.onboarding.services.b) lVar2.f39853h.get();
                    bVar3.getClass();
                    bVar = bVar3.f60894a;
                } else if (i3 == 3) {
                    in.swiggy.android.nux.onboarding.services.c cVarA = g.a((Fragment) lVar2.f39849d.get());
                    cVarA.b = new in.swiggy.android.apps.swiggy.a(13);
                    cVarA.f60896c = (SharedPreferences) w1Var6.f40459d.get();
                    cVarA.f60897d = new in.swiggy.android.worker.a();
                    cVarA.f60898e = (in.swiggy.android.navigation.a) ((e4) lVar2.f39851f).o.get();
                    cVarA.f60899f = (in.swiggy.android.commons.ozone.a) w1Var6.M5.get();
                    cVarA.f60900g = dagger.internal.b.a(w1Var6.P);
                    cVarA.f60901h = dagger.internal.b.a(w1Var6.f40463h);
                    cVarA.f60902i = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var6.i9.get();
                    cVarA.f60904k = (io.reactivex.processors.a) w1Var6.s8.get();
                    bVar = new in.swiggy.android.nux.onboarding.services.b(cVarA, (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                } else {
                    if (i3 == 4) {
                        signUpFragmentV3.getClass();
                        return signUpFragmentV3;
                    }
                    if (i3 != 5) {
                        defpackage.e.d(i3);
                        return null;
                    }
                    bVar = new in.swiggy.android.nux.loginsignup.ui.username.d(signUpFragmentV3);
                }
                return bVar;
        }
    }
}
