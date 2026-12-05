package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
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
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.ud;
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
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.feature.themedrop.ThemeDropPopupDialog;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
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
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class u2 {
    public final dagger.internal.e A;
    public final dagger.internal.e A0;
    public final dagger.internal.e B;
    public final dagger.internal.a C = new dagger.internal.a();
    public final dagger.internal.e D;
    public final dagger.internal.e E;
    public final o0 F;
    public final dagger.internal.e G;
    public final dagger.internal.e H;
    public final dagger.internal.e I;
    public final o0 J;
    public final o0 K;
    public final o0 L;
    public final o0 M;
    public final o0 N;
    public final dagger.internal.e O;
    public final dagger.internal.e P;
    public final dagger.internal.e Q;
    public final o0 R;
    public final o0 S;
    public final o0 T;
    public final dagger.internal.c U;
    public final dagger.internal.e V;
    public final dagger.internal.e W;
    public final dagger.internal.e X;
    public final o0 Y;
    public final dagger.internal.e Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LandingCollectionRoute f40363a;
    public final dagger.internal.c a0;
    public final ComposeHostRoute b;
    public final dagger.internal.e b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1 f40364c;
    public final dagger.internal.e c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j1 f40365d;
    public final dagger.internal.e d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40366e;
    public final dagger.internal.e e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40367f;
    public final dagger.internal.e f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o0 f40368g;
    public final dagger.internal.e g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40369h;
    public final dagger.internal.e h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40370i;
    public final dagger.internal.e i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40371j;
    public final o0 j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40372k;
    public final dagger.internal.e k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40373l;
    public final dagger.internal.e l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40374m;
    public final dagger.internal.e m0;
    public final o0 n;
    public final o0 n0;
    public final o0 o;
    public final o0 o0;
    public final o0 p;
    public final o0 p0;
    public final o0 q;
    public final dagger.internal.e q0;
    public final dagger.internal.e r;
    public final dagger.internal.e r0;
    public final dagger.internal.e s;
    public final dagger.internal.e s0;
    public final dagger.internal.c t;
    public final dagger.internal.e t0;
    public final dagger.internal.e u;
    public final dagger.internal.e u0;
    public final dagger.internal.e v;
    public final dagger.internal.e v0;
    public final dagger.internal.e w;
    public final dagger.internal.e w0;
    public final dagger.internal.e x;
    public final dagger.internal.e x0;
    public final dagger.internal.e y;
    public final dagger.internal.e y0;
    public final dagger.internal.e z;
    public final dagger.internal.e z0;

    public u2(w1 w1Var, j1 j1Var, LandingCollectionRoute landingCollectionRoute, ComposeHostRoute composeHostRoute) {
        this.f40364c = w1Var;
        this.f40365d = j1Var;
        this.f40363a = landingCollectionRoute;
        this.b = composeHostRoute;
        this.f40366e = m0.n(w1Var, j1Var, this, 0);
        this.f40367f = m0.n(w1Var, j1Var, this, 1);
        int i2 = 19;
        this.f40368g = new o0(w1Var, j1Var, this, 2, i2);
        this.f40369h = m0.n(w1Var, j1Var, this, 5);
        this.f40370i = m0.n(w1Var, j1Var, this, 4);
        this.f40371j = m0.n(w1Var, j1Var, this, 9);
        this.f40372k = m0.n(w1Var, j1Var, this, 8);
        this.f40373l = m0.n(w1Var, j1Var, this, 7);
        this.f40374m = m0.n(w1Var, j1Var, this, 10);
        this.n = new o0(w1Var, j1Var, this, 13, i2);
        this.o = new o0(w1Var, j1Var, this, 14, i2);
        this.p = new o0(w1Var, j1Var, this, 15, i2);
        this.q = new o0(w1Var, j1Var, this, 12, i2);
        this.r = m0.n(w1Var, j1Var, this, 11);
        this.s = m0.n(w1Var, j1Var, this, 6);
        this.t = dagger.internal.c.a(new in.swiggy.android.feature.dbbpopup.view.viewmodel.g(this.q, w1Var.p5, w1Var.N, w1Var.r, 1));
        this.u = m0.n(w1Var, j1Var, this, 3);
        this.v = m0.n(w1Var, j1Var, this, 17);
        this.w = m0.n(w1Var, j1Var, this, 19);
        this.x = m0.n(w1Var, j1Var, this, 20);
        this.y = m0.n(w1Var, j1Var, this, 21);
        this.z = m0.n(w1Var, j1Var, this, 18);
        this.A = m0.n(w1Var, j1Var, this, 24);
        this.B = m0.n(w1Var, j1Var, this, 23);
        this.D = m0.n(w1Var, j1Var, this, 25);
        this.E = m0.n(w1Var, j1Var, this, 26);
        int i3 = 19;
        this.F = new o0(w1Var, j1Var, this, 27, i3);
        this.G = m0.n(w1Var, j1Var, this, 28);
        this.H = m0.n(w1Var, j1Var, this, 29);
        this.I = m0.n(w1Var, j1Var, this, 30);
        this.J = new o0(w1Var, j1Var, this, 31, i3);
        this.K = new o0(w1Var, j1Var, this, 32, i3);
        this.L = new o0(w1Var, j1Var, this, 33, i3);
        this.M = new o0(w1Var, j1Var, this, 34, i3);
        this.N = new o0(w1Var, j1Var, this, 35, i3);
        this.O = m0.n(w1Var, j1Var, this, 36);
        this.P = dagger.internal.f.a(new o0(w1Var, j1Var, this, 38, i3));
        this.Q = dagger.internal.f.a(new o0(w1Var, j1Var, this, 39, i3));
        this.R = new o0(w1Var, j1Var, this, 37, i3);
        this.S = new o0(w1Var, j1Var, this, 40, i3);
        this.T = new o0(w1Var, j1Var, this, 41, i3);
        this.U = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f40370i, w1Var.U7, 2));
        this.V = m0.n(w1Var, j1Var, this, 42);
        this.W = m0.n(w1Var, j1Var, this, 43);
        int i4 = 19;
        dagger.internal.a.a(this.C, new o0(w1Var, j1Var, this, 22, i4));
        this.X = m0.n(w1Var, j1Var, this, 44);
        this.Y = new o0(w1Var, j1Var, this, 46, i4);
        this.Z = m0.n(w1Var, j1Var, this, 45);
        this.a0 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.b0 = m0.n(w1Var, j1Var, this, 47);
        this.c0 = m0.n(w1Var, j1Var, this, 48);
        this.d0 = m0.n(w1Var, j1Var, this, 49);
        this.e0 = m0.n(w1Var, j1Var, this, 50);
        this.f0 = m0.n(w1Var, j1Var, this, 51);
        this.g0 = m0.n(w1Var, j1Var, this, 52);
        this.h0 = m0.n(w1Var, j1Var, this, 54);
        this.i0 = m0.n(w1Var, j1Var, this, 55);
        int i5 = 19;
        this.j0 = new o0(w1Var, j1Var, this, 53, i5);
        this.k0 = m0.n(w1Var, j1Var, this, 56);
        this.l0 = m0.n(w1Var, j1Var, this, 59);
        this.m0 = m0.n(w1Var, j1Var, this, 58);
        this.n0 = new o0(w1Var, j1Var, this, 57, i5);
        this.o0 = new o0(w1Var, j1Var, this, 60, i5);
        this.p0 = new o0(w1Var, j1Var, this, 16, i5);
        this.q0 = m0.n(w1Var, j1Var, this, 61);
        this.r0 = m0.n(w1Var, j1Var, this, 62);
        this.s0 = m0.n(w1Var, j1Var, this, 63);
        this.t0 = m0.n(w1Var, j1Var, this, 64);
        this.u0 = m0.n(w1Var, j1Var, this, 65);
        this.v0 = m0.n(w1Var, j1Var, this, 66);
        this.w0 = m0.n(w1Var, j1Var, this, 67);
        this.x0 = m0.n(w1Var, j1Var, this, 68);
        this.y0 = m0.n(w1Var, j1Var, this, 70);
        this.z0 = m0.n(w1Var, j1Var, this, 69);
        this.A0 = m0.n(w1Var, j1Var, this, 71);
    }

    public final in.swiggy.android.partialcart.o a() {
        w1 w1Var = this.f40364c;
        return new in.swiggy.android.partialcart.o((in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get(), (ICartServiceProvider) this.f40374m.get(), (IMroCartService) w1Var.p0.get());
    }

    public final in.swiggy.android.mvvm.services.g b() {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f40365d.f39790i.get();
        w1 w1Var = this.f40364c;
        in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g(appCompatActivity, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.commoninterfaces.f) this.f40373l.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get(), (ICartServiceProvider) this.f40374m.get());
        gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
        gVar.q = w1Var.k0();
        gVar.u = (in.swiggy.android.apputils.f) w1Var.H5.get();
        Optional.of(new in.swiggy.android.commonapp.navigator.n());
        gVar.v = (in.swiggy.grouporder.m) w1Var.w3.get();
        return gVar;
    }

    public final in.swiggy.android.compose.screen.host.u5 c() {
        w1 w1Var = this.f40364c;
        return new in.swiggy.android.compose.screen.host.u5((in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.A(), (in.swiggy.android.apputils.f) w1Var.H5.get(), (in.swiggy.android.compose.screen.host.i3) this.f40371j.get());
    }

    public final in.swiggy.android.compose.screen.host.g0 d() {
        return new in.swiggy.android.compose.screen.host.g0((SharedPreferences) this.f40364c.f40459d.get(), (ICartServiceProvider) this.f40374m.get(), (in.swiggy.android.compose.screen.host.i3) this.f40371j.get());
    }

    public final in.swiggy.android.apputils.configurablerating.b e() {
        return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) this.f40364c.f40463h.get());
    }

    public final in.swiggy.android.apputils.usecase.a f() {
        return new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) this.f40364c.N.get());
    }

    public final in.swiggy.android.web.intentChooser.b g() {
        return new in.swiggy.android.web.intentChooser.b((ICartServiceProvider) this.f40374m.get(), (in.swiggy.android.listingkit.interfaces.x) this.v.get());
    }

    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c h() {
        dagger.a aVarA = dagger.internal.b.a(this.J);
        dagger.a aVarA2 = dagger.internal.b.a(this.K);
        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.L.get();
        w1 w1Var = this.f40364c;
        return new in.swiggy.android.widget.dynamic.widget.compose.factory.c(aVarA, aVarA2, aVar, (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40370i.get(), (in.swiggy.android.widget.dynamic.widget.compose.factory.a) this.M.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
    }

    public final in.swiggy.android.widget.grid.compose.factory.c i() {
        ImmutableSet immutableSetV = v();
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.E.get();
        w1 w1Var = this.f40364c;
        return new in.swiggy.android.widget.grid.compose.factory.c(immutableSetV, eVar, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) this.f40372k.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.widget.compose.kit.b2) this.D.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.compose.screen.host.m5 j() {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.f40374m.get();
        w1 w1Var = this.f40364c;
        return new in.swiggy.android.compose.screen.host.m5(iCartServiceProvider, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.croutonFramework.a) w1Var.v9.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (h7) this.f0.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.apputils.f) w1Var.H5.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.compose.screen.host.i3) this.f40371j.get(), (String) this.f40372k.get(), (in.swiggy.android.feature.landing.a) this.g0.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.compose.screen.host.u5 k() {
        return new in.swiggy.android.compose.screen.host.u5((in.swiggy.android.fragments.p004dynamicwidget.k) this.f40364c.c8.get());
    }

    public final in.swiggy.android.compose.screen.host.v5 l() {
        in.swiggy.android.compose.screen.host.i3 i3Var = (in.swiggy.android.compose.screen.host.i3) this.f40371j.get();
        w1 w1Var = this.f40364c;
        return new in.swiggy.android.compose.screen.host.v5(i3Var, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), dagger.internal.b.a(w1Var.f40467l), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final com.google.android.gms.maps.l m() {
        w1 w1Var = this.f40364c;
        dagger.a aVarA = dagger.internal.b.a(w1Var.ib);
        dagger.a aVarA2 = dagger.internal.b.a(w1Var.gb);
        dagger.a aVarA3 = dagger.internal.b.a(w1Var.kb);
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) this.f40370i.get();
        dagger.a aVarA4 = dagger.internal.b.a(w1Var.hb);
        in.swiggy.android.cappingsdk.b bVar = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        aVarA.getClass();
        aVarA2.getClass();
        aVarA3.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        aVarA4.getClass();
        bVar.getClass();
        com.google.android.gms.maps.l lVar = new com.google.android.gms.maps.l();
        lVar.f21193a = aVarA;
        lVar.b = aVarA2;
        lVar.f21194c = aVarA3;
        lVar.f21195d = iFeatureFlags;
        lVar.f21196e = cVar;
        lVar.f21197f = kVar;
        lVar.f21198g = kVar2;
        lVar.f21199h = aVarA4;
        lVar.f21200i = bVar;
        return lVar;
    }

    public final ImmutableMap n() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(100);
        w1 w1Var = this.f40364c;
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
        j1 j1Var = this.f40365d;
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
        n0VarA.b(MenuComboPdpFragment.class, this.n);
        n0VarA.b(TooltipHighlightFragment.class, this.o);
        n0VarA.b(CartLynxFragment.class, this.p);
        return n0VarA.a();
    }

    public final in.swiggy.android.apputils.usecase.d o() {
        return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) this.f40364c.f40465j.get());
    }

    public final ud p() {
        w1 w1Var = this.f40364c;
        return new ud((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (ICartServiceProvider) this.f40374m.get(), (in.swiggy.android.cartkit.interfaces.a) this.s.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (in.swiggy.android.discovery.reorder.p) w1Var.j9.get(), (io.reactivex.internal.disposables.a) this.H.get(), (in.swiggy.android.widget.compose.kit.b2) this.D.get(), dagger.internal.b.a(w1Var.N), (p9) this.O.get());
    }

    public final in.swiggy.android.widget.quick.item.compose.factory.h q() {
        return new in.swiggy.android.widget.quick.item.compose.factory.h((IFeatureFlags) this.f40364c.f40463h.get(), (in.swiggy.android.widget.compose.kit.b2) this.D.get());
    }

    public final in.swiggy.android.widget.restaurant.card.compose.factory.m r() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.B.get();
        Optional optionalOf = Optional.of((in.swiggy.android.listingkit.interfaces.e) this.I.get());
        w1 w1Var = this.f40364c;
        return new in.swiggy.android.widget.restaurant.card.compose.factory.m(eVar, optionalOf, in.swiggy.android.widget.grid.rxcards.view.di.a.n((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), o(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (io.reactivex.processors.c) w1Var.X8.get()), (in.swiggy.android.widget.compose.kit.b2) this.D.get(), (String) this.f40372k.get());
    }

    public final in.swiggy.android.widget.rig.compose.factory.m s() {
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(25);
        w1 w1Var = this.f40364c;
        com.google.android.gms.maps.l lVar = new com.google.android.gms.maps.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), o());
        com.moengage.richnotification.internal.builder.d dVarT = t();
        com.moengage.richnotification.internal.builder.d dVar = new com.moengage.richnotification.internal.builder.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), o(), t());
        in.swiggy.android.widget.rig.compose.factory.f0 f0Var = new in.swiggy.android.widget.rig.compose.factory.f0((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
        androidx.appcompat.widget.h3 h3Var = new androidx.appcompat.widget.h3((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
        dagger.internal.e eVar = this.f40374m;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) eVar.get();
        dagger.internal.e eVar2 = this.v;
        in.swiggy.android.widget.compact.item.compose.factory.m mVar = new in.swiggy.android.widget.compact.item.compose.factory.m(h3Var, new in.swiggy.android.mndutils.n(iCartServiceProvider, (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), new in.swiggy.android.widget.compact.item.compose.factory.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new in.swiggy.android.dochatbot.databinding.b(new in.swiggy.android.mndutils.n((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), 21), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(11));
        in.swiggy.android.widget.compact.item.v2.compose.factory.m mVar2 = new in.swiggy.android.widget.compact.item.v2.compose.factory.m(new androidx.camera.camera2.internal.f2((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.imshoppinglist.databinding.f(g(), 17)), g(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new in.swiggy.android.dls.titleBar.delegate.f(g(), 22), new in.swiggy.android.imshoppinglist.databinding.f(g(), 17), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(12)), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn_common.helpers.b(11));
        in.swiggy.android.widget.explore.full.menu.compose.factory.a aVar = new in.swiggy.android.widget.explore.full.menu.compose.factory.a(new in.swiggy.android.widget.explore.full.menu.compose.factory.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.explore.full.menu.v2.compose.factory.a(new in.swiggy.android.widget.explore.full.menu.v2.compose.factory.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        androidx.constraintlayout.core.motion.utils.f fVar2 = new androidx.constraintlayout.core.motion.utils.f((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.imshoppinglist.databinding.f(o(), 18));
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get());
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar4 = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar5 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), (in.swiggy.android.smart_filters.f) w1Var.g3.get());
        in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.mxn_common.helpers.b bVar = new in.swiggy.android.mxn_common.helpers.b(12);
        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
        dagger.internal.e eVar3 = this.W;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.d dVar2 = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.d(fVar2, aVar3, aVar4, aVar5, aVar6, bVar, iFeatureFlags, Optional.of((in.swiggy.android.widget.horizontal.menu.item.compose.factory.f) eVar3.get()), Optional.empty());
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d dVar3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.d(new androidx.constraintlayout.core.motion.utils.f((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.dochatbot.databinding.b(o(), 23)), new com.airbnb.lottie.network.f((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new com.google.net.cronet.okhttptransport.b(new com.airbnb.lottie.network.f((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), (in.swiggy.android.smart_filters.f) w1Var.g3.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(13), (IFeatureFlags) w1Var.f40463h.get(), Optional.of((in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.g) eVar3.get()), Optional.empty());
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.d dVar4 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.d(new in.swiggy.android.accounts.fragmentservices.impl.e((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get()), new in.swiggy.android.mndutils.m((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(new in.swiggy.android.mndutils.m((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get()), 12), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(13));
        in.swiggy.android.searchresults.guidedsearch.d dVar5 = new in.swiggy.android.searchresults.guidedsearch.d((ICartServiceProvider) eVar.get(), (in.swiggy.android.listingkit.interfaces.x) eVar2.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
        in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.listingkit.interfaces.x xVar = (in.swiggy.android.listingkit.interfaces.x) eVar2.get();
        in.swiggy.android.widget.rig.compose.factory.f fVar3 = (in.swiggy.android.widget.rig.compose.factory.f) eVar3.get();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.apputils.usecase.d dVarO = o();
        dagger.internal.e eVar4 = this.I;
        in.swiggy.android.listingkit.interfaces.e eVar5 = (in.swiggy.android.listingkit.interfaces.e) eVar4.get();
        eVar5.getClass();
        Optional optionalOf = Optional.of(eVar5);
        in.swiggy.android.listingkit.interfaces.e eVar6 = (in.swiggy.android.listingkit.interfaces.e) eVar4.get();
        eVar6.getClass();
        Optional optionalOf2 = Optional.of(eVar6);
        in.swiggy.android.listingkit.interfaces.e eVar7 = (in.swiggy.android.listingkit.interfaces.e) eVar4.get();
        eVar7.getClass();
        Optional optionalOf3 = Optional.of(eVar7);
        Optional optionalOf4 = Optional.of(new y6());
        Optional optionalEmpty = Optional.empty();
        in.swiggy.android.commons.utils.a aVar8 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        in.swiggy.android.repositories.interfaces.a aVar9 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        String str = (String) this.f40372k.get();
        str.getClass();
        return new in.swiggy.android.widget.rig.compose.factory.m(fVar, lVar, dVarT, dVar, f0Var, mVar, mVar2, aVar, aVar2, dVar2, dVar3, dVar4, dVar5, aVar7, xVar, fVar3, iVar, sharedPreferences, dVarO, optionalOf, optionalOf2, optionalOf3, optionalOf4, optionalEmpty, aVar8, aVar9, str, ((Boolean) this.G.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final com.moengage.richnotification.internal.builder.d t() {
        w1 w1Var = this.f40364c;
        return new com.moengage.richnotification.internal.builder.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), e(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), o(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
    }

    public final ImmutableSet u() {
        dagger.internal.e eVar = this.D;
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) eVar.get();
        dagger.internal.e eVar2 = this.f40372k;
        String str = (String) eVar2.get();
        w1 w1Var = this.f40364c;
        return ImmutableSet.u(new in.swiggy.android.widget.image.compose.factory.a(b2Var, str, (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.mxn_common.helpers.d) w1Var.W7.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.lottie.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.tejas.feature.home.grid.service.a) this.F.get(), (IFeatureFlags) w1Var.f40463h.get()), new in.swiggy.android.widget.grid.restaurant.collection.item.compose.factory.b((String) eVar2.get(), ((Boolean) this.G.get()).booleanValue(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (io.reactivex.internal.disposables.a) this.H.get(), e(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), Optional.of((in.swiggy.android.listingkit.interfaces.e) this.I.get())), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), e()), new in.swiggy.android.widget.grid.open.item.v4.compose.factory.m((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar2.get()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (String) eVar2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get()), new in.swiggy.android.widget.stores.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar2.get()), new in.swiggy.android.widget.reminder.nudge.v2.compose.factory.a((String) eVar2.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get()), new in.swiggy.android.widget.dynamic.banner.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get()), new in.swiggy.android.widget.dynamic.widget.compose.factory.g(dagger.internal.b.a(this.J), dagger.internal.b.a(this.K), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.L.get(), dagger.internal.b.a(this.M), dagger.internal.b.a(this.N), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (String) eVar2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
    }

    public final ImmutableSet v() {
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b bVar = new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(u(), 1);
        dagger.internal.e eVar = this.f40372k;
        String str = (String) eVar.get();
        boolean zBooleanValue = ((Boolean) this.G.get()).booleanValue();
        w1 w1Var = this.f40364c;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        dagger.internal.e eVar2 = this.D;
        in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) eVar2.get();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dagger.internal.e eVar3 = this.H;
        in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.d dVar = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.d(new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.g(str, zBooleanValue, iVar, kVar, aVar, b2Var, aVar2, (io.reactivex.internal.disposables.a) eVar3.get(), e(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) eVar.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), (IFeatureFlags) w1Var.f40463h.get());
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b bVar2 = new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(u(), 0);
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        String str2 = (String) eVar.get();
        dagger.internal.e eVar4 = this.f40374m;
        return ImmutableSet.u(bVar, dVar, bVar2, new in.swiggy.android.widget.grid.dish.first.compose.factory.t(aVar3, str2, (ICartServiceProvider) eVar4.get(), (IFeatureFlags) w1Var.f40463h.get(), new in.swiggy.android.accounts.fragmentservices.impl.e((ICartServiceProvider) eVar4.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(11), (io.reactivex.internal.disposables.a) eVar3.get()), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), new in.swiggy.android.dish.impl.a(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(11), (in.swiggy.android.differentialapps.b) w1Var.s.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(12), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), h(), Optional.of(Boolean.TRUE)), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(u(), 2), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(u(), 5), new in.swiggy.android.widget.discovery.card.compose.factory.b((Context) w1Var.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), (String) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.widget.meals.compose.factory.c(new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), dagger.internal.b.a(this.J), dagger.internal.b.a(this.K), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.L.get(), dagger.internal.b.a(this.M), dagger.internal.b.a(this.N), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) eVar2.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), new in.swiggy.android.dish.impl.a(), (ICartServiceProvider) eVar4.get(), (String) eVar.get()), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(u(), 4), new in.swiggy.android.widget.grid.dinersone.restaurant.compose.factory.b(u(), 3), new in.swiggy.android.widget.quick.item.compose.factory.i(p(), (String) eVar.get()), new in.swiggy.android.widget.grid.compose.factory.b(u()));
    }

    public final ImmutableSet w() {
        in.swiggy.android.widget.compose.kit.q0 q0Var = (in.swiggy.android.widget.compose.kit.q0) this.f40366e.get();
        in.swiggy.android.widget.compose.kit.q0 q0Var2 = (in.swiggy.android.widget.compose.kit.q0) this.f40367f.get();
        z9 z9Var = new z9(28);
        in.swiggy.android.widget.lottie.compose.factory.b bVar = new in.swiggy.android.widget.lottie.compose.factory.b(0);
        int i2 = 23;
        in.swiggy.android.widget.lottie.compose.factory.b bVar2 = new in.swiggy.android.widget.lottie.compose.factory.b(i2);
        o0 o0Var = this.f40368g;
        in.swiggy.android.widget.masthead.compose.factory.c cVar = new in.swiggy.android.widget.masthead.compose.factory.c(dagger.internal.b.a(o0Var));
        z9 z9Var2 = new z9(19);
        z9 z9Var3 = new z9(i2);
        z9 z9Var4 = new z9(3);
        z9 z9Var5 = new z9(20);
        z9 z9Var6 = new z9(21);
        z9 z9Var7 = new z9(24);
        in.swiggy.android.widget.staggered.grid.compose.factory.d dVar = new in.swiggy.android.widget.staggered.grid.compose.factory.d(5);
        z9 z9Var8 = new z9(15);
        in.swiggy.android.widget.staggered.grid.compose.factory.d dVar2 = new in.swiggy.android.widget.staggered.grid.compose.factory.d(2);
        in.swiggy.android.widget.lottie.compose.factory.b bVar3 = new in.swiggy.android.widget.lottie.compose.factory.b(13);
        in.swiggy.android.widget.lottie.compose.factory.b bVar4 = new in.swiggy.android.widget.lottie.compose.factory.b(16);
        z9 z9Var9 = new z9(11);
        w1 w1Var = this.f40364c;
        return ImmutableSet.u(q0Var, q0Var2, z9Var, bVar, bVar2, cVar, z9Var2, z9Var3, z9Var4, z9Var5, z9Var6, z9Var7, dVar, z9Var8, dVar2, bVar3, bVar4, z9Var9, new in.swiggy.android.widget.discovery.facets.compose.factory.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), 0), new ba(dagger.internal.b.a(o0Var)), new z9(5), new in.swiggy.android.widget.rdg.compose.factory.f(dagger.internal.b.a(o0Var)), new z9(4), new in.swiggy.android.widget.background.layout.compose.factory.i(dagger.internal.b.a(o0Var), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get()), new in.swiggy.android.widget.staggered.grid.compose.factory.d(1), new in.swiggy.android.widget.lottie.compose.factory.b(12), new z9(8), new in.swiggy.android.widget.lottie.compose.factory.b(18), new in.swiggy.android.widget.lottie.compose.factory.b(19), new in.swiggy.android.widget.staggered.grid.compose.factory.d(3), new z9(13), new z9(16), new in.swiggy.android.widget.lottie.compose.factory.b(25), new z9(9), new in.swiggy.android.widget.staggered.grid.compose.factory.d(0), new in.swiggy.android.widget.lottie.compose.factory.b(15), new in.swiggy.android.widget.lottie.compose.factory.b(14), new z9(12), new z9(10), new in.swiggy.android.widget.lottie.compose.factory.b(20), new in.swiggy.android.widget.discovery.facets.compose.factory.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), 1), new in.swiggy.android.widget.lottie.compose.factory.b(5), new in.swiggy.android.widget.lottie.compose.factory.b(8), new in.swiggy.android.widget.lottie.compose.factory.b(2), new in.swiggy.android.widget.lottie.compose.factory.b(7), new in.swiggy.android.widget.lottie.compose.factory.b(9), new in.swiggy.android.widget.lottie.compose.factory.b(10), new in.swiggy.android.widget.lottie.compose.factory.b(21), new in.swiggy.android.widget.lottie.compose.factory.b(26), new in.swiggy.android.widget.lottie.compose.factory.b(3), new in.swiggy.android.widget.lottie.compose.factory.b(17), new z9(14), new in.swiggy.android.widget.lottie.compose.factory.b(22), new in.swiggy.android.widget.rig.compose.factory.v(dagger.internal.b.a(o0Var)), new z9(25), new z9(26), new z9(6), new z9(7), new z9(17), new z9(18), new z9(27), new in.swiggy.android.widget.lottie.compose.factory.b(11), new in.swiggy.android.widget.grid.compose.factory.d(dagger.internal.b.a(o0Var)));
    }

    public final Set x() {
        return ImmutableSet.p((in.swiggy.android.compose.screen.host.t5) this.X.get());
    }
}
