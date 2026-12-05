package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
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
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.view.fullscreenvideo.FullScreenVideoActivityV2;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.od;
import in.swiggy.android.compose.screen.host.pb;
import in.swiggy.android.compose.screen.host.ud;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerScreen;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.coordinator.SeoDeeplinkCoordinatorActivity;
import in.swiggy.android.deeplinks.resolver.WebLinkResolverV2;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesActivity;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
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
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryFragment;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.doeventdetail.ui.EventsDetailActivity;
import in.swiggy.android.doeventdetail.ui.EventsDetailFragment;
import in.swiggy.android.dogallery.ui.DineoutGalleryActivity;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailActivity;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailFragment;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.LatLngCorrectionActivity;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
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
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.instamartcommons.imReels.activity.ImReelsActivity;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.menupage.subpages.badgeinfo.fragment.MenuBadgeInfoBottomSheetFragment;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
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
import in.swiggy.android.referral.ReferralActivity;
import in.swiggy.android.referral.ReferralSearchActivity;
import in.swiggy.android.referral.xml.ReferralXMLActivity;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxActivityTransparent;
import in.swiggy.android.systemcheck.ui.SystemCheckActivity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.print.api.IPrintApi;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.feature.IInstamartApi;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.editreceiverdetails.EditReceiverDetailsFragment;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40045a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f40046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f40048e;

    public /* synthetic */ o0(w1 w1Var, Object obj, Object obj2, int i2, int i3) {
        this.f40045a = i3;
        this.b = w1Var;
        this.f40046c = obj;
        this.f40048e = obj2;
        this.f40047d = i2;
    }

    private final Object a() {
        l lVar = (l) this.f40048e;
        w1 w1Var = lVar.b;
        int i2 = this.f40047d;
        if (i2 == 0) {
            in.swiggy.android.discovery.pageviewmodels.m mVar = new in.swiggy.android.discovery.pageviewmodels.m(new in.swiggy.android.discovery.usecases.b1((in.swiggy.android.imCart.y) w1Var.E3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.utils.s) w1Var.d9.get(), (IFeatureFlags) w1Var.f40463h.get()), new in.swiggy.android.discovery.usecases.c1((in.swiggy.android.imCart.y) w1Var.E3.get()));
            mVar.f42262l = (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get();
            mVar.f42263m = (in.swiggy.android.discovery.utils.cache.f) w1Var.C8.get();
            mVar.n = (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get();
            mVar.o = (in.swiggy.android.launchApi.consumers.b) w1Var.R9.get();
            mVar.p = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
            mVar.z = (IFeatureFlags) w1Var.f40463h.get();
            return mVar;
        }
        int i3 = 1;
        w1 w1Var2 = this.b;
        if (i2 == 1) {
            in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var2.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.listingkit.interfaces.k) ((g1) this.f40046c).X.get(), dagger.internal.b.a(w1Var2.B9), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var2.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((o0) lVar.f39853h).get(), (in.swiggy.android.instamart.repository.a) w1Var2.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var2.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), dagger.internal.b.a(w1Var2.mb));
            h1Var.u = dagger.internal.b.a(((g1) lVar.f39851f).C1);
            h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get();
            h1Var.K = dagger.internal.b.a(w1Var.v9);
            return h1Var;
        }
        int i4 = 2;
        if (i2 == 2) {
            return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var2.E3.get());
        }
        int i5 = 3;
        if (i2 != 3) {
            if (i2 == 4) {
                return new in.swiggy.android.discovery.services.y((DiscoveryWrapperFragment) lVar.f39850e, (in.swiggy.android.utils.s) w1Var2.d9.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.deeplink.interfaces.b) w1Var2.U2.get(), (in.swiggy.android.deeplink.interfaces.a) w1Var2.V2.get(), (IFeatureFlags) w1Var2.f40463h.get());
            }
            if (i2 == 5) {
                return new in.swiggy.android.discovery.dynamicbottombar.e(ImmutableSet.u(new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(i5), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(i3), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(i4), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.b(w1Var.n(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), dagger.internal.b.a(w1Var.f40467l)), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.c(new WebLinkResolverV2()), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a(0), new in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b[0]));
            }
            defpackage.e.d(i2);
            return null;
        }
        in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var2.e1.get();
        DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) lVar.f39850e;
        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var2.j3.get();
        SharedPreferences sharedPreferences = (SharedPreferences) w1Var2.f40459d.get();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
        aVar.getClass();
        discoveryWrapperFragment.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        return new in.swiggy.android.discovery.services.a(aVar, discoveryWrapperFragment, cVar, sharedPreferences, "DisoveryWrapperFragment", aVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object b() {
        g1 g1Var = (g1) this.f40046c;
        u0 u0Var = (u0) this.f40048e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(g1Var.W), w1Var.u(), (IFeatureFlags) w1Var.f40463h.get());
                u0.c(u0Var, hVar);
                return hVar;
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(u0Var.w(), ImmutableMap.k(), w1Var.t(), (String) u0Var.f40355f.get());
            case 2:
                return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) u0Var.K.get(), (dagger.b) u0Var.L.get(), (dagger.b) u0Var.N.get(), (dagger.b) u0Var.P.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return new in.swiggy.android.listingkit.widgets.c((String) u0Var.f40355f.get(), u0Var.m(), w1Var.t());
            case 4:
                SplitPageOverlayFragment splitPageOverlayFragment = u0Var.f40351a;
                splitPageOverlayFragment.getClass();
                return splitPageOverlayFragment.j();
            case 5:
                io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) u0Var.f40356g.get();
                aVar.getClass();
                return aVar;
            case 6:
                return new io.reactivex.disposables.a();
            case 7:
                return new io.reactivex.processors.c();
            case 8:
                SplitPageOverlayFragment splitPageOverlayFragment2 = u0Var.f40351a;
                splitPageOverlayFragment2.getClass();
                return (in.swiggy.android.listingkit.handlers.a) splitPageOverlayFragment2.u1();
            case 9:
            case 32:
            case 33:
            case 46:
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return null;
            case 10:
                return new in.swiggy.android.menu.impl.a();
            case 11:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(u0Var.f40362m), dagger.internal.b.a(u0Var.n));
            case 12:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) u0Var.l());
            case 13:
                return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) u0Var.x());
            case 14:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 15:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar = u0Var.w;
                w1 w1Var2 = u0Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) u0Var.x.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(i2), (IFeatureFlags) w1Var.f40463h.get());
            case 16:
                return da.b((fa) w1Var.r8.get());
            case 17:
                return i9.h((fa) w1Var.r8.get());
            case 18:
                in.swiggy.android.mxn.instamart.crossitems.b bVar = new in.swiggy.android.mxn.instamart.crossitems.b();
                u0.b(u0Var, bVar);
                return bVar;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), u0Var.h());
            case 20:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) u0Var.f40357h.get());
            case 21:
                SplitPageOverlayFragment splitPageOverlayFragment3 = u0Var.f40351a;
                splitPageOverlayFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) splitPageOverlayFragment3.u1();
            case 22:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 23:
                return in.swiggy.android.feature.suggester.fragment.a.e((in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 24:
                return in.swiggy.android.feature.suggester.fragment.a.n((in.swiggy.android.feature.web.a) w1Var.e1.get(), u0Var.f40351a, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 25:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 26:
                return new in.swiggy.android.listingkit.utils.f(u0Var.g());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return in.swiggy.android.feature.suggester.fragment.a.v(u0Var.f40351a);
            case 28:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) u0Var.f40362m.get());
            case 29:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) u0Var.f40358i.get();
                bVar2.getClass();
                return bVar2;
            case 30:
                in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) u0Var.R.get();
                dagger.b bVar3 = (dagger.b) u0Var.S.get();
                dagger.b bVar4 = (dagger.b) u0Var.T.get();
                dagger.b bVar5 = (dagger.b) u0Var.U.get();
                dagger.b bVar6 = (dagger.b) u0Var.V.get();
                String str = (String) u0Var.f40355f.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.mvvm.e eVar4 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get();
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                io.reactivex.internal.disposables.a aVar4 = (io.reactivex.internal.disposables.a) u0Var.f40357h.get();
                String str2 = (String) u0Var.W.get();
                String str3 = (String) u0Var.X.get();
                dagger.b bVar7 = (dagger.b) u0Var.E2.get();
                dagger.b bVar8 = (dagger.b) u0Var.F2.get();
                dagger.b bVar9 = (dagger.b) u0Var.H2.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar10 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                MutableLiveData mutableLiveData = (MutableLiveData) u0Var.I2.get();
                in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                dagger.b bVar11 = (dagger.b) u0Var.C2.get();
                dagger.b bVar12 = (dagger.b) u0Var.D2.get();
                ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) u0Var.J2.f27364a));
                ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) u0Var.K2.f27364a));
                in.swiggy.android.dynamicwidget.common.theme.d dVarD = u0Var.d();
                dagger.b bVar13 = (dagger.b) u0Var.L2.f27364a;
                in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar5 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) u0Var.C.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) u0Var.f40352c.X.get();
                in.swiggy.android.gridsectionfactory.view.a aVar6 = (in.swiggy.android.gridsectionfactory.view.a) u0Var.f40362m.get();
                w1 w1Var3 = u0Var.b;
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar2, bVar3, bVar4, bVar5, bVar6, str, kVar, dVar, aVar2, eVar3, eVar4, cVar, aVar3, kVar2, pVar, sharedPreferences, aVar4, str2, str3, bVar7, bVar8, bVar9, bVar10, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar11, bVar12, immutableSetP, immutableSetP2, ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarD, bVar13, aVar5, kVar3, aVar6, dagger.internal.b.a(w1Var3.E3), dagger.internal.b.a(w1Var3.La), (SharedPreferences) w1Var3.I.get())), u0Var.s(), u0Var.q(), u0Var.n(), u0Var.u(), u0Var.p(), u0Var.o(), u0Var.r(), u0Var.t(), dagger.internal.b.a(u0Var.Y2), (dagger.b) u0Var.Z2.get(), (dagger.b) u0Var.a3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), u0Var.v(), u0Var.i(), u0Var.j(), new in.swiggy.android.listingkit.utils.f(u0Var.g()));
                u0.a(u0Var, cVarC);
                return cVarC;
            case 31:
                return new in.swiggy.android.mxn.analytics.c((String) u0Var.f40355f.get());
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
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) u0Var.f40355f.get(), dagger.internal.b.a(u0Var.b.N), (String) u0Var.f40355f.get());
            case 49:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) u0Var.k());
            case 50:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 51:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 52:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 53:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 54:
                u0Var.getClass();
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
            case 55:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) u0Var.x1.get(), (io.reactivex.internal.disposables.a) u0Var.f40357h.get());
                dVarA.f74521e = u0Var.d();
                dVarA.f74522f = (in.swiggy.android.dish.impl.a) u0Var.h2.get();
                w1 w1Var4 = u0Var.b;
                dVarA.f74523g = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                dVarA.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                dVarA.f74525i = (IFeatureFlags) w1Var4.f40463h.get();
                dVarA.f74526j = (SharedPreferences) w1Var4.f40459d.get();
                dVarA.f74527k = (in.swiggy.android.apputils.c0) w1Var4.s3.get();
                dVarA.f74520d = (in.swiggy.android.dishkit.interfaces.a) u0Var.i2.get();
                dVarA.f74528l = (in.swiggy.android.listingkit.handlers.c) u0Var.A.get();
                return dVarA;
            case 56:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                u0Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar14 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var.v2.get();
                aVar7.getClass();
                bVar14.b = aVar7;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar15 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var.v2.get();
                aVar8.getClass();
                bVar15.b = aVar8;
                return ImmutableMap.l(rxWidgetType, bVar14, rxWidgetType2, bVar15);
            case 57:
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cartkit.interfaces.a) g1Var.e1.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) u0Var.b.f40463h.get()), (ICartServiceProvider) g1Var.T.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) u0Var.f40359j.get(), (in.swiggy.android.dishkit.interfaces.a) u0Var.i2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) u0Var.b.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) u0Var.f40357h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) u0Var.b.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(0), new in.swiggy.android.mxn.feature.floatingwidget.view.a(28), new in.swiggy.android.mxn_common.helpers.b(29), new in.swiggy.android.mxn.feature.floatingwidget.view.a(29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) u0Var.b.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) u0Var.A.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) u0Var.b.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 58:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                u0Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var.v2.get();
                aVar10.getClass();
                aVar9.b = aVar10;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar11 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var.v2.get();
                aVar12.getClass();
                aVar11.b = aVar12;
                return ImmutableMap.l(rxWidgetType3, aVar9, rxWidgetType4, aVar11);
            case 59:
                u0Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                u0 u0Var2 = u0Var.f40353d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var2.v2.get();
                aVar13.getClass();
                cVar2.b = aVar13;
                n0VarA2.b(obj, cVar2);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var2.v2.get();
                aVar14.getClass();
                cVar3.b = aVar14;
                n0VarA2.b(obj2, cVar3);
                k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var2.v2.get();
                aVar15.getClass();
                cVar4.b = aVar15;
                n0VarA2.b(obj3, cVar4);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var2.v2.get();
                aVar16.getClass();
                cVar5.b = aVar16;
                n0VarA2.b(obj4, cVar5);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var2.v2.get();
                aVar17.getClass();
                cVar6.b = aVar17;
                n0VarA2.b(obj5, cVar6);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) u0Var2.v2.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                u0Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 61:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 62:
                return new MutableLiveData();
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 64:
                return l0.a();
            case 65:
                w1 w1Var5 = u0Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()));
            case 66:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 67:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) u0Var.d3.f27364a, (dagger.b) u0Var.e3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) u0Var.f3.f27364a)), (dagger.b) u0Var.g3.f27364a, (dagger.b) u0Var.h3.f27364a, (String) u0Var.f40355f.get());
            case 68:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) u0Var.k3.get(), (in.swiggy.android.listingkit.interfaces.e) u0Var.l3.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) u0Var.f40355f.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) u0Var.m3.f27364a, (dagger.b) u0Var.T1.f27364a, (dagger.b) u0Var.C1.f27364a, (dagger.b) u0Var.n3.f27364a, (dagger.b) u0Var.o3.f27364a, (dagger.b) u0Var.q3.f27364a, (dagger.b) u0Var.r3.f27364a, (dagger.b) u0Var.s3.f27364a, (dagger.b) u0Var.D3.f27364a, (dagger.b) u0Var.E3.f27364a, (dagger.b) u0Var.F3.f27364a, (dagger.b) u0Var.G3.f27364a, (dagger.b) u0Var.H3.f27364a, (dagger.b) u0Var.I3.f27364a, (dagger.b) u0Var.J3.f27364a, (dagger.b) u0Var.K3.f27364a, (dagger.b) u0Var.L3.f27364a, (dagger.b) u0Var.M3.f27364a, (dagger.b) u0Var.N3.f27364a, (dagger.b) u0Var.O3.f27364a, (dagger.b) u0Var.P3.f27364a, (dagger.b) u0Var.Q3.f27364a, (dagger.b) u0Var.R3.f27364a, (dagger.b) u0Var.S3.f27364a, (dagger.b) u0Var.p0.f27364a, (dagger.b) u0Var.T3.f27364a, (dagger.b) u0Var.U3.f27364a, (dagger.b) u0Var.V3.f27364a, (dagger.b) u0Var.W3.f27364a, (dagger.b) u0Var.X3.f27364a, (dagger.b) u0Var.Y3.f27364a, (dagger.b) u0Var.a4.f27364a, (dagger.b) u0Var.Y.f27364a, (dagger.b) u0Var.b4.f27364a, (dagger.b) u0Var.c4.f27364a, (dagger.b) u0Var.g4.f27364a, (dagger.b) u0Var.k2.f27364a, (dagger.b) u0Var.h4.f27364a, (dagger.b) u0Var.i4.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) u0Var.j4.f27364a, (dagger.b) u0Var.k4.f27364a, (dagger.b) u0Var.l4.f27364a, (dagger.b) u0Var.m4.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) u0Var.M.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) u0Var.f40359j.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) u0Var.A.get();
                return fVar;
            case 69:
                return da.k((String) u0Var.f40355f.get(), (String) u0Var.j3.get(), (String) u0Var.W.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return "";
            case 71:
                return i9.C((String) u0Var.f40355f.get());
            case 72:
                return in.swiggy.android.food.pageviewmodels.a0.x((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 73:
                String str4 = (String) u0Var.f40355f.get();
                return n0.u(str4, str4);
            case 74:
                return in.swiggy.android.notificationkit.processors.b.D(u0Var.f40351a);
            case 75:
                return new in.swiggy.android.dovoucher.utils.b();
            case 76:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) u0Var.b.G3.get())));
            case 77:
                in.swiggy.android.mndutils.h hVar2 = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var6 = u0Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar2, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var6.o.get(), (SharedPreferences) w1Var6.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) u0Var.f40355f.get(), (Handler) u0Var.e4.get());
            case 78:
                return new Handler(Looper.getMainLooper());
            case 79:
                o0 o0Var = u0Var.s4;
                w1 w1Var7 = u0Var.b;
                return new in.swiggy.android.discovery.d((in.swiggy.android.discovery.collection.b) o0Var.get(), new in.swiggy.android.discovery.gifting.a(new in.swiggy.android.tejas.feature.aggregratedEntity.b(w1Var7.z(), (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) u0Var.p4.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) u0Var.q4.get(), (in.swiggy.android.tejas.commons.transformers.c) u0Var.r4.get()), new com.google.android.gms.dynamic.d((in.swiggy.koordinates.compass.core.b) w1Var7.v.get(), (in.swiggy.android.tejas.feature.discovery.food.b) u0Var.u4.get()), (in.swiggy.android.dosceneshome.repository.a) u0Var.v4.get(), (in.swiggy.android.instamart.repository.e) u0Var.y.get(), (in.swiggy.android.instamart.store.d) u0Var.x4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(u0Var.b.g0(), (in.swiggy.android.tejas.commons.transformers.c) u0Var.p4.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) u0Var.q4.get(), (in.swiggy.android.tejas.commons.transformers.c) u0Var.r4.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 81:
                return i9.j((fa) w1Var.r8.get());
            case 82:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 83:
                return g.f((fa) w1Var.r8.get());
            case 84:
                in.swiggy.android.tejas.feature.discovery.food.b bVar16 = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) u0Var.q4.get(), (Map) u0Var.t4.get());
                bVar16.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) u0Var.b.J9.get();
                return bVar16;
            case 85:
                return da.d((fa) w1Var.r8.get());
            case 86:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) u0Var.p4.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) u0Var.q4.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(z, i3), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 87:
                return new in.swiggy.android.instamart.store.d(w1Var.G(), (in.swiggy.android.instamart.store.f) u0Var.w4.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 88:
                return new in.swiggy.android.instamart.store.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get());
            case 89:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) u0Var.y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 90:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) u0Var.A4.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(u0Var.f40352c.C1);
                w1 w1Var8 = u0Var.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var8.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var8.v9);
                return h1Var;
            case 91:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 92:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) u0Var.y.get(), (in.swiggy.android.instamart.repository.b) u0Var.v.get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) u0Var.G2.get(), (in.swiggy.android.dosceneshome.repository.a) u0Var.v4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 93:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) u0Var.L4.get(), (in.swiggy.android.mndutils.interfaces.r) u0Var.H4.get());
            case 94:
                Fragment fragment = (Fragment) u0Var.G4.get();
                dagger.a aVarA = dagger.internal.b.a(u0Var.H4);
                w1 w1Var9 = u0Var.b;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var9.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var9.H3);
                dagger.a aVarA4 = dagger.internal.b.a(u0Var.I4);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var9.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var9.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var9.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var9.Y);
                g1 g1Var2 = u0Var.f40352c;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(g1Var2.e1), (in.swiggy.android.apputils.c0) w1Var9.s3.get(), dagger.internal.b.a(w1Var9.Ga));
                oVar.f42419l = dagger.internal.b.a(u0Var.J4);
                oVar.f42420m = dagger.internal.b.a(w1Var9.j3);
                oVar.n = dagger.internal.b.a(w1Var9.T1);
                oVar.o = dagger.internal.b.a(w1Var9.N);
                oVar.p = dagger.internal.b.a(w1Var9.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var9.r);
                oVar.s = Optional.of(g1Var2.a());
                Optional.of(w1Var9.I0());
                oVar.t = dagger.internal.b.a(w1Var9.f40459d);
                oVar.u = (dagger.b) g1Var2.V1.f27364a;
                oVar.v = (MutableLiveData) u0Var.I2.get();
                oVar.w = dagger.internal.b.a(w1Var9.f40463h);
                dagger.internal.b.a(w1Var9.f40465j);
                oVar.x = dagger.internal.b.a(w1Var9.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var9.Z.get();
                dagger.internal.b.a(w1Var9.v);
                oVar.z = dagger.internal.b.a(w1Var9.db);
                oVar.C = dagger.internal.b.a(u0Var.K4);
                oVar.D = dagger.internal.b.a(w1Var9.O7);
                return oVar;
            case 95:
                SplitPageOverlayFragment splitPageOverlayFragment4 = u0Var.f40351a;
                splitPageOverlayFragment4.getClass();
                return splitPageOverlayFragment4;
            case 96:
                return new in.swiggy.android.imOverlay.b((Fragment) u0Var.G4.get());
            case 97:
                in.swiggy.android.feature.header.location.b bVar17 = new in.swiggy.android.feature.header.location.b((Fragment) u0Var.G4.get());
                w1 w1Var10 = u0Var.b;
                bVar17.b = (in.swiggy.android.navigation.a) u0Var.f40352c.U.get();
                bVar17.f48932c = dagger.internal.b.a(w1Var10.f40463h);
                return bVar17;
            case 98:
                return in.swiggy.android.food.pageviewmodels.a0.l(u0Var.f40351a, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (LocationManager) w1Var.g1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 99:
                return new in.swiggy.android.clusterwidget.themedCluster.a((Fragment) u0Var.G4.get());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object c() {
        x0 x0Var = (x0) this.f40048e;
        MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) x0Var.f40531e;
        w1 w1Var = this.b;
        int i2 = this.f40047d;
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
                hVar.s = (in.swiggy.android.listingkit.interfaces.k) x0Var.f40529c.get();
                hVar.t = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((o0) x0Var.f40533g), dagger.internal.b.a((o0) x0Var.f40534h), dagger.internal.b.a((o0) x0Var.f40535i), dagger.internal.b.a((o0) x0Var.f40536j), dagger.internal.b.a(w1Var2.f40465j), dagger.internal.b.a((o0) x0Var.f40537k), dagger.internal.b.a(w1Var2.o9), dagger.internal.b.a(w1Var2.p9));
                hVar.y = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
                hVar.z = (IFeatureFlags) w1Var2.f40463h.get();
                hVar.A = (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get();
                hVar.B = (in.swiggy.android.apputils.f) w1Var2.H5.get();
                return hVar;
            case 1:
                AppCompatActivity appCompatActivity = (AppCompatActivity) ((j1) this.f40046c).f39790i.get();
                in.swiggy.android.feature.web.a aVar = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                menuItemDetailsBottomSheetV4Fragment.getClass();
                appCompatActivity.getClass();
                aVar.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar = menuItemDetailsBottomSheetV4Fragment.c2;
                if (kVar != null) {
                    return kVar;
                }
                if (menuItemDetailsBottomSheetV4Fragment.y1 == null) {
                    return new in.swiggy.android.feature.home.viewmodel.delegates.a(new in.swiggy.android.fragmentservices.interfaces.a(aVar, appCompatActivity, cVar, sharedPreferences, "Home", null, null, 64));
                }
                defpackage.e.f("Native V4 dish details must receive the launching entry's click action delegate");
                return null;
            case 2:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 3:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 4:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 5:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 6:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 7:
                return in.swiggy.android.launchApi.aggregated.b.f(menuItemDetailsBottomSheetV4Fragment, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object d() {
        j1 j1Var = (j1) this.f40046c;
        y0 y0Var = (y0) this.f40048e;
        w1 w1Var = this.b;
        int i2 = this.f40047d;
        switch (i2) {
            case 0:
                dagger.internal.e eVar = y0Var.f40586d;
                w1 w1Var2 = y0Var.b;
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
                iVar.I = (in.swiggy.android.restaurantlistingpage.g) ((j1) y0Var.D).I.get();
                iVar.J = dagger.internal.b.a((o0) y0Var.W);
                iVar.K = (dagger.b) ((dagger.internal.c) y0Var.I).f27364a;
                iVar.L = (dagger.b) ((dagger.internal.c) y0Var.J).f27364a;
                iVar.M = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var2.f40463h.get());
                iVar.N = dagger.internal.b.a((o0) y0Var.Z);
                return iVar;
            case 1:
                in.swiggy.android.restaurantlistingpage.f fVar = new in.swiggy.android.restaurantlistingpage.f((RestaurantListingFragment) y0Var.C);
                w1 w1Var3 = y0Var.b;
                fVar.b = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                fVar.f12630c = (IFeatureFlags) w1Var3.f40463h.get();
                fVar.f12631d = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                fVar.f62859f = (IFeatureFlags) w1Var3.f40463h.get();
                fVar.f62860g = (in.swiggy.android.commonapp.providers.b) y0Var.f40585c.get();
                fVar.f62861h = Optional.of(w1Var3.q0());
                return fVar;
            case 2:
                return new in.swiggy.android.commonapp.providers.b((in.swiggy.android.systemcheck.b) w1Var.C1.get());
            case 3:
                in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) y0Var.u.get();
                in.swiggy.android.listingkit.interfaces.e eVar3 = (in.swiggy.android.listingkit.interfaces.e) y0Var.v.get();
                in.swiggy.android.listingkit.interfaces.e eVar4 = (in.swiggy.android.listingkit.interfaces.e) y0Var.w.get();
                in.swiggy.android.listingkit.handlers.c cVar = (in.swiggy.android.listingkit.handlers.c) y0Var.p.get();
                String str = (String) y0Var.t.get();
                io.reactivex.internal.disposables.a aVar = (io.reactivex.internal.disposables.a) y0Var.n.get();
                boolean zBooleanValue = ((Boolean) y0Var.B.get()).booleanValue();
                w1 w1Var4 = y0Var.b;
                in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b(eVar3, eVar4, cVar, str, aVar, zBooleanValue, (IFeatureFlags) w1Var4.f40463h.get());
                bVar.f72945g = dagger.internal.b.a((o0) y0Var.U);
                bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.dynamicwidget.common.d) ((o0) y0Var.V).get(), (in.swiggy.android.dynamicwidget.common.b) ((o0) y0Var.O).get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) ((o0) y0Var.P).get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) ((o0) y0Var.Q).get(), (in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) ((o0) y0Var.R).get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40590h.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var4.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var4.p9.get(), (IFeatureFlags) w1Var4.f40463h.get());
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.q(eVar2, bVar), ImmutableMap.k(), w1Var.t(), (String) y0Var.t.get());
            case 4:
                in.swiggy.android.viewmodelfactories.c cVar2 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) y0Var.f40587e.get(), (in.swiggy.android.listingkit.interfaces.e) y0Var.f40588f.get(), (dagger.b) y0Var.r.f27364a, (dagger.b) y0Var.s.f27364a, (dagger.b) y0Var.x.f27364a, (dagger.b) y0Var.y.f27364a, (dagger.b) y0Var.A.f27364a, (io.reactivex.internal.disposables.a) y0Var.n.get(), (dagger.b) ((dagger.internal.c) y0Var.E).f27364a, (dagger.b) ((dagger.internal.c) y0Var.F).f27364a, (dagger.b) ((dagger.internal.c) y0Var.G).f27364a, (dagger.b) ((dagger.internal.c) y0Var.H).f27364a, (ICartServiceProvider) y0Var.f40594l.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(y0Var.b.l3);
                return cVar2;
            case 5:
                return new in.swiggy.android.commonapp.search.compose.result.l0(false);
            case 6:
                return new in.swiggy.android.feature.landing.analytics.a("explore-dish-widget", "", "more_dishes", 1);
            case 7:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) y0Var.f40589g.get());
            case 8:
                AppCompatActivity appCompatActivity = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                in.swiggy.android.deeplink.c cVar3 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                appCompatActivity.getClass();
                aVar2.getClass();
                cVar3.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.fragmentservices.interfaces.a(aVar2, appCompatActivity, cVar3, sharedPreferences, "Home", null, null, 64);
            case 9:
            case 24:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return null;
            case 10:
                RestaurantListingFragment restaurantListingFragment = (RestaurantListingFragment) y0Var.C;
                restaurantListingFragment.getClass();
                return (in.swiggy.android.foodcartcommons.services.b) restaurantListingFragment.C1();
            case 11:
                IMroCartService iMroCartService = (IMroCartService) w1Var.p0.get();
                c cVar4 = (c) y0Var.f40593k.get();
                iMroCartService.getClass();
                cVar4.getClass();
                return new s9(iMroCartService, cVar4);
            case 12:
                LayoutInflater.Factory factory = (AppCompatActivity) j1Var.f39790i.get();
                factory.getClass();
                in.swiggy.android.deeplink.interfaces.e eVar5 = factory instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) factory : null;
                return new a(eVar5 != null ? eVar5.getScope() : null);
            case 13:
                RestaurantListingFragment restaurantListingFragment2 = (RestaurantListingFragment) y0Var.C;
                restaurantListingFragment2.getClass();
                return restaurantListingFragment2;
            case 14:
                return new io.reactivex.disposables.a();
            case 15:
                return new in.swiggy.android.dish.impl.a();
            case 16:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 17:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 18:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a((o0) y0Var.N), dagger.internal.b.a((o0) y0Var.O), dagger.internal.b.a((o0) y0Var.P), dagger.internal.b.a((o0) y0Var.Q), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a((o0) y0Var.R), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 20:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 21:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 22:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 23:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 25:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 26:
                return 0L;
            case 28:
                return "explore";
            case 29:
                return new in.swiggy.android.feature.landing.analytics.c("explore-dish-widget", 7);
            case 30:
                return new in.swiggy.android.feature.landing.analytics.a("explore-dish-widget", "", "more_dishes", 0);
            case 31:
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                c0Var.getClass();
                return Boolean.valueOf(c0Var.e());
            case 32:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar5 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar2 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar6 = y0Var.f40592j;
                w1 w1Var5 = y0Var.b;
                boolean z = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar5, jVar, iVar2, aVar3, (in.swiggy.android.cartkit.interfaces.a) eVar6.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40590h.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var5.f40463h.get()), (ICartServiceProvider) y0Var.f40594l.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) y0Var.f40591i.get(), (in.swiggy.android.dishkit.interfaces.a) y0Var.f40595m.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) y0Var.n.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var5.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var5.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) y0Var.p.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 33:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 34:
                RestaurantListingFragment restaurantListingFragment3 = (RestaurantListingFragment) y0Var.C;
                restaurantListingFragment3.getClass();
                return new e7(restaurantListingFragment3, 3);
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((o0) y0Var.X), dagger.internal.b.a((o0) y0Var.Y));
            case 36:
                y0Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA.b(x6.class, i9.g());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 37:
                y0Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 38:
                w1 w1Var6 = y0Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var6.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) j1Var.C.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) j1Var.D.get(), (in.swiggy.android.tejas.commons.transformers.c) j1Var.E.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x035f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object e() {
        String string;
        BusinessLine businessLine;
        f1 f1Var = (f1) this.f40048e;
        int i2 = this.f40047d;
        int i3 = i2 / 100;
        int i4 = 3;
        int i5 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        w1 w1Var = this.b;
        if (i3 == 0) {
            z zVar = (z) this.f40046c;
            int i6 = 2;
            switch (i2) {
                case 0:
                    in.swiggy.android.dochatbot.viewmodels.x xVarC = in.swiggy.android.dagger.gifting.a.c((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (io.reactivex.internal.disposables.a) f1Var.f39579e.get(), dagger.internal.b.a(f1Var.f39583i), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (String) f1Var.f39584j.get(), (in.swiggy.android.donetwork.repositories.a) w1Var.ua.get(), (in.swiggy.android.donetwork.repositories.b) w1Var.va.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.dochatbot.mapper.a) f1Var.f39587m.get());
                    f1.c(f1Var, xVarC);
                    return xVarC;
                case 1:
                    return i9.p();
                case 2:
                    in.swiggy.android.donetwork.repositories.dochatbot.a aVarD = in.swiggy.android.discovery.utils.cache.k.d(f1Var.k(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.tejas.api.c) f1Var.f39580f.get(), (in.swiggy.android.tejas.commons.transformers.c) f1Var.f39581g.get(), new in.swiggy.android.tejas.e());
                    f1.d(f1Var, aVarD);
                    return aVarD;
                case 3:
                    return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
                case 4:
                    return g.f((fa) w1Var.r8.get());
                case 5:
                    fa faVar = (fa) w1Var.r8.get();
                    faVar.getClass();
                    return new in.swiggy.android.tejas.feature.listing.t(((o6) faVar).Q());
                case 6:
                    return "AI-Chat";
                case 7:
                    return new in.swiggy.android.dochatbot.mapper.a((in.swiggy.android.mxn.grid.nativemxn.j) f1Var.f39586l.get());
                case 8:
                    return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) f1Var.f39585k.get());
                case 9:
                    return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) f1Var.t());
                case 10:
                    return new in.swiggy.android.viewmodelfactoryutils.l(f1Var.G(), f1Var.u(), w1Var.t(), (String) f1Var.f39584j.get());
                case 11:
                    in.swiggy.android.feature.listing.factories.f fVarH = in.swiggy.android.discovery.utils.cache.k.h((in.swiggy.android.listingkit.interfaces.e) f1Var.p.get(), (in.swiggy.android.listingkit.interfaces.e) f1Var.q.get(), (in.swiggy.android.listingkit.interfaces.k) f1Var.t.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) f1Var.f39584j.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) f1Var.u.get(), (dagger.b) f1Var.I.get(), (dagger.b) f1Var.H.get(), (dagger.b) f1Var.J.get(), (dagger.b) f1Var.K.get(), (dagger.b) f1Var.M.get(), (dagger.b) f1Var.N.get(), (dagger.b) f1Var.O.get(), (dagger.b) f1Var.p0.get(), (dagger.b) f1Var.A0.get(), (dagger.b) f1Var.C0.get(), (dagger.b) f1Var.c1.get(), (dagger.b) f1Var.e1.get(), (dagger.b) f1Var.g1.get(), (dagger.b) f1Var.x1.get(), (dagger.b) f1Var.y1.get(), (dagger.b) f1Var.A1.get(), (dagger.b) f1Var.C1.get(), (dagger.b) f1Var.T1.get(), (dagger.b) f1Var.U1.get(), (dagger.b) f1Var.V1.get(), (dagger.b) f1Var.W1.get(), (dagger.b) f1Var.X1.get(), (dagger.b) f1Var.Z1.get(), (dagger.b) f1Var.a2.get(), (dagger.b) f1Var.b2.get(), (dagger.b) f1Var.f2.get(), (dagger.b) f1Var.g2.get(), (dagger.b) f1Var.h2.get(), (dagger.b) f1Var.i2.get(), (dagger.b) f1Var.j2.get(), (dagger.b) f1Var.l2.get(), (dagger.b) f1Var.m2.get(), (dagger.b) f1Var.n2.get(), (dagger.b) f1Var.o2.get(), (dagger.b) f1Var.s2.get(), (dagger.b) f1Var.x2.get(), (dagger.b) f1Var.y2.get(), (dagger.b) f1Var.z2.get(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) f1Var.B2.get(), (dagger.b) f1Var.C2.get(), (dagger.b) f1Var.D2.get(), (dagger.b) f1Var.E2.get());
                    f1.f(f1Var, fVarH);
                    return fVarH;
                case 12:
                    return i9.B((String) f1Var.f39584j.get(), (String) f1Var.n.get(), (String) f1Var.o.get());
                case 13:
                case 14:
                    return "";
                case 15:
                    return in.swiggy.android.dagger.appanalytics.b.D((String) f1Var.f39584j.get());
                case 16:
                    return in.swiggy.android.dagger.appanalytics.b.o((in.swiggy.android.mndutils.interfaces.p) f1Var.s.get());
                case 17:
                    return i9.o((in.swiggy.android.feature.web.a) w1Var.e1.get(), (Fragment) f1Var.r.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (String) f1Var.f39584j.get());
                case 18:
                    ChatBotScreenFragment chatBotScreenFragment = f1Var.f39576a;
                    in.swiggy.android.dagger.appanalytics.b.u(chatBotScreenFragment);
                    return chatBotScreenFragment;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return in.swiggy.android.dagger.appanalytics.b.w((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 20:
                    return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 21:
                    return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 22:
                    return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 23:
                    return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
                case 24:
                    return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 25:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
                case 26:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return i9.q();
                case 28:
                case 30:
                case 31:
                case 43:
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                case 49:
                case 52:
                case 84:
                    break;
                case 29:
                    return in.swiggy.android.dagger.appanalytics.b.q((String) f1Var.f39584j.get());
                case 32:
                    return in.swiggy.android.dagger.appanalytics.b.A();
                case 33:
                    io.reactivex.processors.b bVar = (io.reactivex.processors.b) f1Var.C.get();
                    in.swiggy.android.dagger.appanalytics.b.s(bVar);
                    return bVar;
                case 34:
                    return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(f1Var.f39585k), dagger.internal.b.a(f1Var.d2));
                case 36:
                    return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) f1Var.H());
                case 37:
                    return new in.swiggy.android.dovoucher.utils.b();
                case 38:
                    return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(f1Var.j());
                case 39:
                    in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                    w1 w1Var2 = f1Var.b;
                    return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) f1Var.f39584j.get(), (Handler) f1Var.q2.get());
                case 40:
                    return i9.r();
                case RequestError.NO_DEV_KEY /* 41 */:
                    return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 42:
                    return in.swiggy.android.dagger.appanalytics.b.f();
                case 44:
                    return i9.m((String) f1Var.f39584j.get(), dagger.internal.b.a(w1Var.N));
                case 45:
                    in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) f1Var.D.get(), (io.reactivex.internal.disposables.a) f1Var.f39579e.get());
                    f1.e(f1Var, dVarA);
                    return dVarA;
                case 46:
                    in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) f1Var.G2.get(), (dagger.b) f1Var.H2.get(), (dagger.b) f1Var.J2.get(), (dagger.b) f1Var.K2.get(), (dagger.b) f1Var.L2.get(), (String) f1Var.f39584j.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) f1Var.t.get(), (in.swiggy.android.mndutils.interfaces.p) f1Var.s.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) f1Var.f39579e.get(), (String) f1Var.o.get(), (String) f1Var.M2.get(), (dagger.b) f1Var.I3.get(), (dagger.b) f1Var.J3.get(), (dagger.b) f1Var.M3.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) f1Var.Z.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) f1Var.G3.get(), (dagger.b) f1Var.H3.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) f1Var.N3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) f1Var.O3.f27364a)), f1Var.y(), f1Var.C(), f1Var.A(), f1Var.w(), f1Var.E(), f1Var.z(), f1Var.x(), f1Var.B(), f1Var.D(), dagger.internal.b.a(f1Var.c4), (dagger.b) f1Var.d4.get(), (dagger.b) f1Var.e4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), f1Var.F(), f1Var.r(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) f1Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(f1Var.q()));
                    f1.b(f1Var, cVarC);
                    return cVarC;
                case 47:
                    return new in.swiggy.android.mxn.analytics.c((String) f1Var.f39584j.get());
                case 50:
                    return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
                case 51:
                    return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 53:
                    return new in.swiggy.android.menu.impl.a();
                case 54:
                    return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
                case 55:
                    return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) f1Var.s());
                case 56:
                    return new in.swiggy.android.widgetitem.dishfirst.kit.c();
                case 57:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.b();
                case 58:
                    return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 59:
                    return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    z zVar2 = f1Var.f39577c;
                    AppCompatActivity appCompatActivity = (AppCompatActivity) zVar2.f40662f.get();
                    w1 w1Var3 = f1Var.b;
                    in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g(appCompatActivity, (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.analytics.impl.a) w1Var3.Q.get(), (SharedPreferences) w1Var3.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get(), (in.swiggy.android.commoninterfaces.f) f1Var.q3.get(), (in.swiggy.android.differentialapps.b) w1Var3.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var3.W1.get(), (ICartServiceProvider) zVar2.f40660d.get());
                    gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var3.X1.get();
                    gVar.q = w1Var3.k0();
                    gVar.u = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                    Optional.of(new in.swiggy.android.commonapp.navigator.n());
                    gVar.v = (in.swiggy.grouporder.m) w1Var3.w3.get();
                    return gVar;
                case 61:
                    String str = (String) f1Var.f39584j.get();
                    str.getClass();
                    return new e7(str, 2);
                case 62:
                    f1Var.getClass();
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
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                    f1Var.getClass();
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var.u3.get();
                    aVar.getClass();
                    bVar2.b = aVar;
                    RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i5);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var.u3.get();
                    aVar2.getClass();
                    bVar3.b = aVar2;
                    return ImmutableMap.l(rxWidgetType, bVar2, rxWidgetType2, bVar3);
                case 64:
                    in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                    in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                    in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    dagger.internal.e eVar = f1Var.r3;
                    w1 w1Var4 = f1Var.b;
                    boolean z2 = false;
                    return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar, jVar, iVar, aVar3, (in.swiggy.android.cartkit.interfaces.a) eVar.get(), (in.swiggy.android.listingkit.interfaces.k) f1Var.t.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var4.f40463h.get()), (ICartServiceProvider) zVar.f40660d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) f1Var.E.get(), (in.swiggy.android.dishkit.interfaces.a) f1Var.v2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) f1Var.f39579e.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var4.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) f1Var.b.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) f1Var.X.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) f1Var.b.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                case 65:
                    RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i5);
                    dagger.android.support.a.O(aVar4, (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var.u3.get());
                    RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                    dagger.android.support.a.N(aVar5, (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var.u3.get());
                    return ImmutableMap.l(rxWidgetType3, aVar4, rxWidgetType4, aVar5);
                case 66:
                    return Optional.of(dagger.internal.b.a(f1Var.z3));
                case 67:
                    in.swiggy.android.widget.grid.rxcards.factory.b bVar4 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) f1Var.x3.get(), (in.swiggy.android.listingkit.interfaces.e) f1Var.y3.get(), (in.swiggy.android.listingkit.handlers.c) f1Var.X.get(), (String) f1Var.f39584j.get(), (io.reactivex.internal.disposables.a) f1Var.f39579e.get(), ((Boolean) zVar.f40661e.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                    f1Var.p(bVar4);
                    return bVar4;
                case 68:
                    String str2 = (String) f1Var.f39584j.get();
                    str2.getClass();
                    return new in.swiggy.android.feature.landing.analytics.c(str2, 7);
                case 69:
                    String str3 = (String) f1Var.f39584j.get();
                    str3.getClass();
                    return new in.swiggy.android.feature.landing.analytics.a(str3, null, "dish_view", 0);
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    f1Var.getClass();
                    com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                    Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                    f1 f1Var2 = f1Var.f39578d;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var2.u3.get();
                    aVar6.getClass();
                    cVar2.b = aVar6;
                    n0VarA2.b(obj, cVar2);
                    Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var2.u3.get();
                    aVar7.getClass();
                    cVar3.b = aVar7;
                    n0VarA2.b(obj2, cVar3);
                    k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                    Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var2.u3.get();
                    aVar8.getClass();
                    cVar4.b = aVar8;
                    n0VarA2.b(obj3, cVar4);
                    Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var2.u3.get();
                    aVar9.getClass();
                    cVar5.b = aVar9;
                    n0VarA2.b(obj4, cVar5);
                    in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                    Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var2.u3.get();
                    aVar10.getClass();
                    cVar6.b = aVar10;
                    n0VarA2.b(obj5, cVar6);
                    return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) f1Var2.u3.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i6));
                case 71:
                    f1Var.getClass();
                    com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                    m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                    l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                    l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                    m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                    l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                    l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                    m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                    return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
                case 72:
                    in.swiggy.android.mxn.feature.floatingwidget.view.a aVar11 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                    w1 w1Var5 = f1Var.b;
                    return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar11, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var5.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), f1Var.E3, (IFeatureFlags) w1Var5.f40463h.get(), dagger.internal.b.a(w1Var5.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (SharedPreferences) w1Var5.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var5.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var5.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var5.Y.get(), f1Var.X, w1Var5.P0(), (in.swiggy.android.analytics.impl.a) w1Var5.Q.get(), w1Var5.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), dagger.internal.b.a(w1Var5.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) f1Var.h3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var5.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var5.Z.get(), w1Var5.n0(), w1Var5.H(), w1Var5.J0(), (in.swiggy.android.imCart.u) w1Var5.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) f1Var.t.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var5.y9.get(), w1Var5.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get(), (in.swiggy.android.apputils.c0) w1Var5.s3.get()));
                case 73:
                    return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) f1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) f1Var.f39579e.get());
                case 74:
                    return new in.swiggy.android.listingkit.utils.f(f1Var.q());
                case 75:
                    return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 76:
                    return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 77:
                    return l0.a();
                case 78:
                    w1 w1Var6 = f1Var.b;
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var6.r.get()));
                case 79:
                    return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) f1Var.t.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) f1Var.W4.f27364a, (dagger.b) f1Var.X4.f27364a, (dagger.b) f1Var.Y4.f27364a, (dagger.b) f1Var.Z4.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
                case 81:
                    String str4 = (String) f1Var.f39584j.get();
                    Map mapV = f1Var.v();
                    in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                    str4.getClass();
                    mapV.getClass();
                    return new in.swiggy.android.listingkit.widgets.c(str4, mapV, bVarT);
                case 82:
                    return new MutableLiveData();
                case 83:
                    ChatBotScreenFragment chatBotScreenFragment2 = f1Var.f39576a;
                    chatBotScreenFragment2.getClass();
                    Bundle arguments = chatBotScreenFragment2.getArguments();
                    if (arguments == null || (string = arguments.getString("business_line")) == null) {
                        string = "BUSINESS_LINE_DINEOUT";
                    }
                    int iHashCode = string.hashCode();
                    if (iHashCode != -74848246) {
                        if (iHashCode != 251796453) {
                            if (iHashCode == 1631299974 && !string.equals("BUSINESS_LINE_DINEOUT")) {
                                businessLine = BusinessLine.Dineout;
                            } else {
                                businessLine = BusinessLine.Dineout;
                            }
                        } else if (string.equals("BUSINESS_LINE_INSTAMART")) {
                            businessLine = BusinessLine.Instamart;
                        } else {
                            businessLine = BusinessLine.Dineout;
                        }
                    } else if (string.equals("BUSINESS_LINE_FOOD")) {
                        businessLine = BusinessLine.Food;
                    } else {
                        businessLine = BusinessLine.Dineout;
                    }
                    com.facebook.appevents.internal.e.i(businessLine);
                    return businessLine;
                case 85:
                    in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar5 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) f1Var.r4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    f1Var.o(bVar5);
                    return bVar5;
                case 86:
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) f1Var.f4.f27364a));
                case 87:
                    return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) f1Var.o4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 88:
                    in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                    dagger.internal.e eVar2 = f1Var.m4;
                    w1 w1Var7 = f1Var.b;
                    return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.tejas.api.c) f1Var.n4.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(objArr4 == true ? 1 : 0, i4), (IFeatureFlags) w1Var.f40463h.get());
                case 89:
                    return da.b((fa) w1Var.r8.get());
                case 90:
                    return i9.h((fa) w1Var.r8.get());
                case 91:
                    return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) f1Var.o4.get());
                case 92:
                    return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 93:
                    return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 94:
                    return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 95:
                    return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) f1Var.i4.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) f1Var.z4.get(), ((Boolean) f1Var.A4.get()).booleanValue(), (Boolean) f1Var.C4.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) f1Var.D4.get());
                case 96:
                    DiscoveryType discoveryType = DiscoveryType.INVALID;
                    com.facebook.appevents.internal.e.i(discoveryType);
                    return discoveryType;
                case 97:
                    return Boolean.FALSE;
                case 98:
                    in.swiggy.android.discovery.usecases.q qVar = (in.swiggy.android.discovery.usecases.q) f1Var.B4.get();
                    qVar.getClass();
                    return Boolean.valueOf(qVar.E());
                case 99:
                    ChatBotScreenFragment chatBotScreenFragment3 = f1Var.f39576a;
                    chatBotScreenFragment3.getClass();
                    in.swiggy.android.discovery.usecases.q qVar2 = new in.swiggy.android.discovery.usecases.q(chatBotScreenFragment3.getArguments(), false);
                    qVar2.f42943j = false;
                    return qVar2;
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
                    return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 101:
                    return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) f1Var.o4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                case 102:
                    return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) f1Var.f39586l.get());
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    return new in.swiggy.android.widget.inlineFilters.utils.a();
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    break;
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    in.swiggy.android.mxn.instamart.crossitems.b bVar6 = new in.swiggy.android.mxn.instamart.crossitems.b();
                    w1 w1Var8 = f1Var.b;
                    w1 w1Var9 = f1Var.b;
                    bVar6.f59789a = new androidx.camera.core.imagecapture.k(w1Var8.G(), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) f1Var.m4.get(), (in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), (in.swiggy.android.tejas.api.c) f1Var.n4.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i4));
                    bVar6.b = (in.swiggy.android.imCart.y) w1Var8.E3.get();
                    bVar6.f59790c = (in.swiggy.android.instamart.repository.k) w1Var8.Y.get();
                    bVar6.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) f1Var.c2.get();
                    bVar6.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var8.v.get();
                    bVar6.f59793f = (IFeatureFlags) w1Var8.f40463h.get();
                    bVar6.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f1Var.F3.get();
                    bVar6.f59795h = (String) f1Var.f39584j.get();
                    return bVar6;
                case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                    in.swiggy.android.analytics.impl.a aVar12 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                    in.swiggy.android.analytics.newrelic.b bVar7 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                    aVar12.getClass();
                    bVar7.getClass();
                    return new in.swiggy.android.discovery.instamart.b(aVar12, bVar7);
                case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    in.swiggy.android.feature.web.a aVar13 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                    ChatBotScreenFragment chatBotScreenFragment4 = f1Var.f39576a;
                    in.swiggy.android.deeplink.c cVar7 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                    SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.repositories.interfaces.a aVar14 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    aVar13.getClass();
                    chatBotScreenFragment4.getClass();
                    cVar7.getClass();
                    sharedPreferences.getClass();
                    aVar14.getClass();
                    return new in.swiggy.android.discovery.services.a(aVar13, chatBotScreenFragment4, cVar7, sharedPreferences, "", aVar14);
                case 109:
                    return new in.swiggy.android.dochatbot.factory.b((dagger.b) f1Var.b5.f27364a, (dagger.b) f1Var.c5.f27364a, (in.swiggy.android.dochatbot.events.f) f1Var.d5.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) f1Var.f39584j.get());
                case 110:
                    return new in.swiggy.android.dochatbot.events.f((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), 0);
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object f() {
        i1 i1Var = (i1) this.f40048e;
        int i2 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i3 = this.f40047d;
        switch (i3) {
            case 0:
                w1 w1Var2 = i1Var.b;
                in.swiggy.android.docombinedinventory.viewmodels.a aVar = new in.swiggy.android.docombinedinventory.viewmodels.a(new in.swiggy.android.dobookinglist.usecases.a((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), new androidx.appcompat.widget.h3((in.swiggy.android.docombinedinventory.api.a) i1Var.f39740e.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) i1Var.f39741f.get()), (in.swiggy.android.tejas.api.c) i1Var.f39742g.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, i2))), dagger.internal.b.a(w1Var.S));
                w1 w1Var3 = i1Var.b;
                aVar.f45745f = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                aVar.f45746g = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                aVar.f45747h = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                aVar.f45748i = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                aVar.f45749j = (SharedPreferences) w1Var3.f40459d.get();
                aVar.f45750k = (IFeatureFlags) w1Var3.f40463h.get();
                aVar.f45751l = dagger.internal.b.a(i1Var.r2);
                aVar.f45752m = in.swiggy.android.config.e.k();
                aVar.n = (in.swiggy.android.discovery.services.b) i1Var.h2.get();
                aVar.o = (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get();
                aVar.p = (dagger.b) i1Var.s2.f27364a;
                return aVar;
            case 1:
                return (in.swiggy.android.docombinedinventory.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.docombinedinventory.api.a.class);
            case 2:
                return i9.j((fa) w1Var.r8.get());
            case 3:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 4:
                in.swiggy.android.docombinedinventory.factories.a aVar2 = new in.swiggy.android.docombinedinventory.factories.a((in.swiggy.android.listingkit.interfaces.e) i1Var.f39748m.get(), (String) i1Var.f39743h.get(), (Map) i1Var.f39744i.get(), (String) i1Var.f39747l.get(), (String) i1Var.f39745j.get(), (String) i1Var.f39746k.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) i1Var.o.get(), (in.swiggy.android.mndutils.interfaces.p) i1Var.n.get(), (io.reactivex.internal.disposables.a) i1Var.p.get(), (MutableLiveData) i1Var.q.get(), (dagger.b) i1Var.f2.f27364a, (dagger.b) i1Var.g2.f27364a, (dagger.b) i1Var.i2.f27364a, (dagger.b) i1Var.j2.f27364a, (dagger.b) i1Var.k2.f27364a, (dagger.b) i1Var.l2.f27364a, (dagger.b) i1Var.m2.f27364a, (in.swiggy.android.differentialapps.b) w1Var.s.get(), (dagger.b) i1Var.p2.f27364a, w1Var.t(), (dagger.b) i1Var.q2.f27364a);
                w1 w1Var4 = i1Var.b;
                aVar2.A = (IFeatureFlags) w1Var4.f40463h.get();
                aVar2.B = (in.swiggy.android.apputils.d0) w1Var4.l3.get();
                return aVar2;
            case 5:
                return new in.swiggy.android.docombinedinventory.analytics.b((String) i1Var.f39743h.get(), (String) i1Var.f39745j.get(), (String) i1Var.f39746k.get(), (String) i1Var.f39747l.get(), (Map) i1Var.f39744i.get());
            case 6:
                CombinedInventoryFragment combinedInventoryFragment = i1Var.f39737a;
                combinedInventoryFragment.getClass();
                return ((in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment.u1()).j();
            case 7:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "combined-inventory-native"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case 8:
                CombinedInventoryFragment combinedInventoryFragment2 = i1Var.f39737a;
                combinedInventoryFragment2.getClass();
                String str = ((in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment2.u1()).u;
                com.facebook.appevents.internal.e.i(str);
                return str;
            case 9:
                CombinedInventoryFragment combinedInventoryFragment3 = i1Var.f39737a;
                combinedInventoryFragment3.getClass();
                String str2 = ((in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment3.u1()).t;
                com.facebook.appevents.internal.e.i(str2);
                return str2;
            case 10:
                CombinedInventoryFragment combinedInventoryFragment4 = i1Var.f39737a;
                combinedInventoryFragment4.getClass();
                String str3 = ((in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment4.u1()).v;
                com.facebook.appevents.internal.e.i(str3);
                return str3;
            case 11:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) i1Var.n.get());
            case 12:
                return new in.swiggy.android.discovery.navigation.b();
            case 13:
                return new io.reactivex.disposables.a();
            case 14:
                return new MutableLiveData();
            case 15:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 16:
            case 26:
            case 31:
            case 33:
            case 34:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 54:
                return null;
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
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) i1Var.C.get();
                bVar.getClass();
                return bVar;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 28:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 29:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 30:
                return new in.swiggy.android.dish.impl.a();
            case 32:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) i1Var.f39743h.get(), dagger.internal.b.a(i1Var.b.N), (String) i1Var.f39743h.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 36:
                i1Var.getClass();
                w1 w1Var5 = i1Var.b;
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar3 = new in.swiggy.android.dovoucher.factory.a(0);
                aVar3.b = (dagger.b) i1Var.g1.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar3);
                bVarN.f73057c = (dagger.b) i1Var.U1.f27364a;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                n0VarA.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar2 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get());
                bVar2.f72382c = (dagger.b) i1Var.V1.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar2);
                aVarV.b = (dagger.b) i1Var.X1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) i1Var.Y1.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) i1Var.a2.f27364a;
                aVarA.b = (dagger.b) i1Var.b2.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var5.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var5.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) i1Var.c2.f27364a;
                n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var5), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get()));
                n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get()));
                n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), da.c(w1Var5)));
                n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) i1Var.o.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get(), new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get())));
                n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), w1Var5.n0(), dagger.internal.b.a(w1Var5.Y), (in.swiggy.android.listingkit.interfaces.k) i1Var.o.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get(), new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get())));
                n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get(), 1));
                n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var5.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get(), (in.swiggy.android.instamart.repository.d) w1Var5.cb.get()));
                n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), da.c(w1Var5), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) i1Var.e2.get(), (dagger.b) i1Var.D.f27364a));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA.a());
            case 37:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 38:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 39:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 40:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 42:
                i1Var.getClass();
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
            case 43:
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.c cVar = i1Var.D;
                w1 w1Var6 = i1Var.b;
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d(aVar4, (dagger.b) cVar.f27364a, (io.reactivex.internal.disposables.a) i1Var.p.get());
                dVar.f74521e = new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var6.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get());
                dVar.f74522f = (in.swiggy.android.dish.impl.a) i1Var.W.get();
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var6.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var6.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var6.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) i1Var.X.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) i1Var.K.get();
                return dVar;
            case 44:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var.W1.get();
                aVar5.getClass();
                bVar3.b = aVar5;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var.W1.get();
                aVar6.getClass();
                bVar4.b = aVar6;
                return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
            case 45:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar = i1Var.T1;
                w1 w1Var7 = i1Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar2, jVar, iVar, aVar7, (in.swiggy.android.cartkit.interfaces.a) eVar.get(), (in.swiggy.android.listingkit.interfaces.k) i1Var.o.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var7.f40463h.get()), (ICartServiceProvider) ((x0) this.f40046c).f40529c.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) i1Var.t.get(), (in.swiggy.android.dishkit.interfaces.a) i1Var.X.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) i1Var.p.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) i1Var.K.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 46:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var.W1.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var.W1.get();
                aVar11.getClass();
                aVar10.b = aVar11;
                return ImmutableMap.l(rxWidgetType3, aVar8, rxWidgetType4, aVar10);
            case 47:
                i1Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                i1 i1Var2 = i1Var.f39739d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var2.W1.get();
                aVar12.getClass();
                cVar3.b = aVar12;
                n0VarA3.b(obj, cVar3);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var2.W1.get();
                aVar13.getClass();
                cVar4.b = aVar13;
                n0VarA3.b(obj2, cVar4);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var2.W1.get();
                aVar14.getClass();
                cVar5.b = aVar14;
                n0VarA3.b(obj3, cVar5);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i4 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var2.W1.get();
                aVar15.getClass();
                cVar6.b = aVar15;
                n0VarA3.b(obj4, cVar6);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var2.W1.get();
                aVar16.getClass();
                cVar7.b = aVar16;
                n0VarA3.b(obj5, cVar7);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) i1Var2.W1.get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i4));
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                i1Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 49:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar17 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var8 = i1Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar17, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var8.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), i1Var.d2, (IFeatureFlags) w1Var8.f40463h.get(), dagger.internal.b.a(w1Var8.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var8.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var8.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var8.Y.get(), i1Var.K, w1Var8.P0(), (in.swiggy.android.analytics.impl.a) w1Var8.Q.get(), w1Var8.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get(), dagger.internal.b.a(w1Var8.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) i1Var.C0.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var8.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get(), w1Var8.n0(), w1Var8.H(), w1Var8.J0(), (in.swiggy.android.imCart.u) w1Var8.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) i1Var.o.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var8.y9.get(), w1Var8.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.apputils.c0) w1Var8.s3.get()));
            case 50:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) i1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) i1Var.p.get());
            case 51:
                return new in.swiggy.android.discovery.services.b();
            case 52:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) i1Var.n2.get());
            case 53:
                i1Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(15);
                n0VarA5.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA5, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA5, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA5, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA5, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA5.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA5.a());
            case 55:
                return new in.swiggy.android.dinersone.navigation.b(new in.swiggy.android.analytics.gtm.b(6), (in.swiggy.android.deeplink.c) i1Var.b.j3.get(), (in.swiggy.android.navigation.a) i1Var.f39738c.f40538l.get());
            default:
                defpackage.e.d(i3);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object g() {
        c2 c2Var = (c2) this.f40046c;
        p1 p1Var = (p1) this.f40048e;
        int i2 = 3;
        int i3 = 2;
        int i4 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        w1 w1Var = this.b;
        int i5 = this.f40047d;
        switch (i5) {
            case 0:
                w1 w1Var2 = p1Var.b;
                in.swiggy.android.fragments.scenesOnboarding.d dVar = new in.swiggy.android.fragments.scenesOnboarding.d(new in.swiggy.android.dinersone.viewmodel.scenes.a((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.dosceneshome.repository.a) p1Var.f40105g.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get()), (String) p1Var.f40106h.get());
                p1.a(p1Var, dVar);
                return dVar;
            case 1:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) p1Var.f40103e.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) p1Var.f40104f.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(i4), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 2:
                return i9.j((fa) w1Var.r8.get());
            case 3:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 4:
                return "scenes_onboarding";
            case 5:
                ImmutableSet immutableSetQ = ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) p1Var.I2.get(), (in.swiggy.android.viewmodelfactoryutils.e) p1Var.R3.get());
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
                n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) p1Var.S3.f27364a, (String) p1Var.f40106h.get(), 2));
                n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) p1Var.T3.f27364a, (String) p1Var.f40106h.get(), (in.swiggy.android.listingkit.interfaces.e) p1Var.L2.get()));
                dagger.b bVar = (dagger.b) p1Var.U3.f27364a;
                w1 w1Var3 = p1Var.b;
                n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar, (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (String) p1Var.f40106h.get()));
                n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) p1Var.W3.f27364a, (String) p1Var.f40106h.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) p1Var.X3.f27364a, (String) p1Var.f40106h.get(), 1));
                n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var3.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (dagger.b) p1Var.I.f27364a, (dagger.b) p1Var.K.f27364a, (dagger.b) p1Var.J.f27364a, (String) p1Var.f40106h.get()));
                n0VarA.b(DineoutRestaurantBigTileEntity.class, p1Var.b());
                n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (in.swiggy.android.listingkit.interfaces.k) p1Var.f40101c.f39384d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), p1Var.b(), p1Var.c()));
                n0VarA.b(DineoutRestaurantSmallTileEntity.class, p1Var.c());
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetQ, n0VarA.a(), w1Var.t(), (String) p1Var.f40106h.get());
            case 6:
                dagger.internal.e eVar = p1Var.f40107i;
                w1 w1Var4 = p1Var.b;
                in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) eVar.get();
                dagger.b bVar2 = (dagger.b) p1Var.o.f27364a;
                dagger.b bVar3 = (dagger.b) p1Var.r.f27364a;
                dagger.b bVar4 = (dagger.b) p1Var.s.f27364a;
                dagger.b bVar5 = (dagger.b) p1Var.t.f27364a;
                String str = (String) p1Var.f40106h.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar2 = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.mvvm.e eVar4 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get();
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) c2Var.f39383c.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                io.reactivex.internal.disposables.a aVar3 = (io.reactivex.internal.disposables.a) p1Var.u.get();
                String str2 = (String) p1Var.v.get();
                String str3 = (String) p1Var.w.get();
                dagger.b bVar6 = (dagger.b) p1Var.j2.f27364a;
                dagger.b bVar7 = (dagger.b) p1Var.k2.f27364a;
                dagger.b bVar8 = (dagger.b) p1Var.n2.f27364a;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar9 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                MutableLiveData mutableLiveData = (MutableLiveData) p1Var.o2.get();
                in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                dagger.b bVar10 = (dagger.b) p1Var.h2.f27364a;
                dagger.b bVar11 = (dagger.b) p1Var.i2.f27364a;
                ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) p1Var.p2.f27364a));
                ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) p1Var.q2.f27364a));
                ImmutableSet immutableSetP3 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(p1Var.d(), (dagger.b) p1Var.r2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p1Var.g2.get(), (in.swiggy.android.listingkit.interfaces.k) p1Var.f40101c.f39384d.get(), (in.swiggy.android.gridsectionfactory.view.a) p1Var.f40110l.get(), dagger.internal.b.a(w1Var4.E3), dagger.internal.b.a(w1Var4.La), (SharedPreferences) w1Var4.I.get()));
                ImmutableSet immutableSetP4 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) p1Var.s2.f27364a));
                ImmutableSet immutableSetP5 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) p1Var.t2.f27364a));
                ImmutableSet immutableSetP6 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) p1Var.u2.f27364a));
                ImmutableSet immutableSetP7 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) p1Var.x2.f27364a));
                ImmutableSet immutableSetP8 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) p1Var.y2.f27364a));
                ImmutableSet immutableSetP9 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) p1Var.z2.f27364a));
                w1 w1Var5 = p1Var.b;
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar2, bVar2, bVar3, bVar4, bVar5, str, kVar, dVar2, aVar, eVar3, eVar4, cVar, aVar2, kVar2, pVar, sharedPreferences, aVar3, str2, str3, bVar6, bVar7, bVar8, bVar9, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar10, bVar11, immutableSetP, immutableSetP2, immutableSetP3, immutableSetP4, immutableSetP5, immutableSetP6, immutableSetP7, immutableSetP8, immutableSetP9, ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (dagger.b) p1Var.A2.f27364a, (dagger.b) p1Var.B2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) p1Var.C2.f27364a, (dagger.b) p1Var.D2.f27364a)), dagger.internal.b.a(p1Var.E2), (dagger.b) p1Var.F2.f27364a, (dagger.b) p1Var.G2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) p1Var.H2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) p1Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.listingkit.utils.f(p1Var.h()));
                cVarC.W = (in.swiggy.android.apputils.d0) p1Var.b.l3.get();
                return cVarC;
            case 7:
                return new in.swiggy.android.mxn.analytics.c((String) p1Var.f40106h.get());
            case 8:
                io.reactivex.processors.b bVar12 = (io.reactivex.processors.b) p1Var.f40108j.get();
                bVar12.getClass();
                return bVar12;
            case 9:
                return new io.reactivex.processors.c();
            case 10:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) p1Var.f40110l.get());
            case 11:
                p1Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(16);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA2.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA2.a());
            case 12:
                ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = p1Var.f40100a;
                scenesOnboardingDialogFragment.getClass();
                in.swiggy.android.fragments.scenesOnboarding.d dVar3 = (in.swiggy.android.fragments.scenesOnboarding.d) scenesOnboardingDialogFragment.v1();
                com.facebook.appevents.internal.e.i(dVar3);
                return dVar3;
            case 13:
            case 14:
            case 16:
            case 17:
            case 30:
            case 32:
            case 33:
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
            case 71:
            case 74:
            case 88:
                return null;
            case 15:
                return new io.reactivex.disposables.a();
            case 18:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 20:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 21:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 22:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 23:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 24:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 25:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 26:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 28:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 29:
                return new in.swiggy.android.dish.impl.a();
            case 31:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) p1Var.f40106h.get(), dagger.internal.b.a(p1Var.b.N), (String) p1Var.f40106h.get());
            case 34:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) p1Var.i());
            case 36:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 37:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 38:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 39:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 40:
                p1Var.getClass();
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
                in.swiggy.android.widget.item.meals.d dVar4 = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) p1Var.H.f27364a, (io.reactivex.internal.disposables.a) p1Var.u.get());
                dVar4.f74521e = p1Var.d();
                dVar4.f74522f = (in.swiggy.android.dish.impl.a) p1Var.c0.get();
                w1 w1Var6 = p1Var.b;
                dVar4.f74523g = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                dVar4.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                dVar4.f74525i = (IFeatureFlags) w1Var6.f40463h.get();
                dVar4.f74526j = (SharedPreferences) w1Var6.f40459d.get();
                dVar4.f74527k = (in.swiggy.android.apputils.c0) w1Var6.s3.get();
                dVar4.f74520d = (in.swiggy.android.dishkit.interfaces.a) p1Var.p0.get();
                dVar4.f74528l = (in.swiggy.android.listingkit.handlers.c) p1Var.n.get();
                return dVar4;
            case 42:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar13 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var.Y1.get();
                aVar4.getClass();
                bVar13.b = aVar4;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar14 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var.Y1.get();
                aVar5.getClass();
                bVar14.b = aVar5;
                return ImmutableMap.l(rxWidgetType, bVar13, rxWidgetType2, bVar14);
            case 43:
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar7 = (in.swiggy.android.cartkit.interfaces.a) c2Var.u.get();
                in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar15 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar16 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var7 = p1Var.b;
                w1 w1Var8 = p1Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar3, cVar2, jVar, iVar, aVar6, aVar7, kVar4, bVar15, bVar16, sharedPreferences2, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var7.f40463h.get()), (ICartServiceProvider) c2Var.f39388h.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) p1Var.p.get(), (in.swiggy.android.dishkit.interfaces.a) p1Var.p0.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) p1Var.u.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var8.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var8.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) p1Var.n.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 44:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var.Y1.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var.Y1.get();
                aVar11.getClass();
                aVar10.b = aVar11;
                return ImmutableMap.l(rxWidgetType3, aVar8, rxWidgetType4, aVar10);
            case 45:
                p1Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                p1 p1Var2 = p1Var.f40102d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var2.Y1.get();
                aVar12.getClass();
                cVar3.b = aVar12;
                n0VarA4.b(obj, cVar3);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var2.Y1.get();
                aVar13.getClass();
                cVar4.b = aVar13;
                n0VarA4.b(obj2, cVar4);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var2.Y1.get();
                aVar14.getClass();
                cVar5.b = aVar14;
                n0VarA4.b(obj3, cVar5);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var2.Y1.get();
                aVar15.getClass();
                cVar6.b = aVar15;
                n0VarA4.b(obj4, cVar6);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var2.Y1.get();
                aVar16.getClass();
                cVar7.b = aVar16;
                n0VarA4.b(obj5, cVar7);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) p1Var2.Y1.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i3));
            case 46:
                p1Var.getClass();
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
                w1 w1Var9 = p1Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar17, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var9.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var9.t.get(), p1Var.f2, (IFeatureFlags) w1Var9.f40463h.get(), dagger.internal.b.a(w1Var9.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var9.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get(), (SharedPreferences) w1Var9.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var9.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var9.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var9.Y.get(), p1Var.n, w1Var9.P0(), (in.swiggy.android.analytics.impl.a) w1Var9.Q.get(), w1Var9.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var9.N.get(), dagger.internal.b.a(w1Var9.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) p1Var.y1.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var9.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var9.Z.get(), w1Var9.n0(), w1Var9.H(), w1Var9.J0(), (in.swiggy.android.imCart.u) w1Var9.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) p1Var.f40101c.f39384d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var9.y9.get(), w1Var9.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var9.o.get(), (in.swiggy.android.apputils.c0) w1Var9.s3.get()));
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) p1Var.u.get());
            case 49:
                return new in.swiggy.android.listingkit.utils.f(p1Var.h());
            case 50:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 51:
                return new MutableLiveData();
            case 52:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 53:
                return l0.a();
            case 54:
                w1 w1Var10 = p1Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var10.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get()));
            case 55:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 56:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) p1Var.L2.get(), (in.swiggy.android.listingkit.interfaces.e) p1Var.M2.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) p1Var.f40106h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) p1Var.N2.f27364a, (dagger.b) p1Var.L.f27364a, (dagger.b) p1Var.K.f27364a, (dagger.b) p1Var.O2.f27364a, (dagger.b) p1Var.P2.f27364a, (dagger.b) p1Var.R2.f27364a, (dagger.b) p1Var.S2.f27364a, (dagger.b) p1Var.T2.f27364a, (dagger.b) p1Var.e3.f27364a, (dagger.b) p1Var.f3.f27364a, (dagger.b) p1Var.g3.f27364a, (dagger.b) p1Var.h3.f27364a, (dagger.b) p1Var.i3.f27364a, (dagger.b) p1Var.j3.f27364a, (dagger.b) p1Var.k3.f27364a, (dagger.b) p1Var.l3.f27364a, (dagger.b) p1Var.m3.f27364a, (dagger.b) p1Var.n3.f27364a, (dagger.b) p1Var.o3.f27364a, (dagger.b) p1Var.p3.f27364a, (dagger.b) p1Var.q3.f27364a, (dagger.b) p1Var.r3.f27364a, (dagger.b) p1Var.s3.f27364a, (dagger.b) p1Var.t3.f27364a, (dagger.b) p1Var.A.f27364a, (dagger.b) p1Var.u3.f27364a, (dagger.b) p1Var.y3.f27364a, (dagger.b) p1Var.z3.f27364a, (dagger.b) p1Var.A3.f27364a, (dagger.b) p1Var.B3.f27364a, (dagger.b) p1Var.C3.f27364a, (dagger.b) p1Var.E3.f27364a, (dagger.b) p1Var.x.f27364a, (dagger.b) p1Var.F3.f27364a, (dagger.b) p1Var.G3.f27364a, (dagger.b) p1Var.K3.f27364a, (dagger.b) p1Var.C0.f27364a, (dagger.b) p1Var.L3.f27364a, (dagger.b) p1Var.M3.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) p1Var.N3.f27364a, (dagger.b) p1Var.O3.f27364a, (dagger.b) p1Var.P3.f27364a, (dagger.b) p1Var.Q3.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) p1Var.f40111m.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) p1Var.p.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) p1Var.n.get();
                return fVar;
            case 57:
                return new in.swiggy.android.commonapp.search.compose.result.l0((String) p1Var.f40106h.get(), 2, (String) p1Var.K2.get(), (Map) p1Var.J2.get());
            case 58:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "dineout-scenes-native"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case 59:
                return "";
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                String str4 = (String) p1Var.f40106h.get();
                return m0.z(str4, str4);
            case 61:
                return in.swiggy.android.discovery.utils.cache.k.q((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 62:
                return new in.swiggy.android.discovery.services.d((String) p1Var.f40106h.get());
            case 64:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(p1Var.f40110l), dagger.internal.b.a(p1Var.w3));
            case 65:
                p1Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 66:
                return new in.swiggy.android.dovoucher.utils.b();
            case 67:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) p1Var.b.G3.get())));
            case 68:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var11 = p1Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var11.o.get(), (SharedPreferences) w1Var11.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) p1Var.f40106h.get(), (Handler) p1Var.I3.get());
            case 69:
                return new Handler(Looper.getMainLooper());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                String str5 = (String) p1Var.f40106h.get();
                Map mapJ = p1Var.j();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                ImmutableMap immutableMap = (ImmutableMap) mapJ;
                str5.getClass();
                immutableMap.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str5, immutableMap, bVarT);
            case 72:
                return new MutableLiveData();
            case 73:
                BusinessLine businessLine = BusinessLine.Events;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 75:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar17 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) p1Var.i4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                p1Var.g(bVar17);
                return bVar17;
            case 76:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) p1Var.H2.f27364a));
            case 77:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) p1Var.g4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 78:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar5 = p1Var.e4;
                w1 w1Var12 = p1Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar5.get(), (in.swiggy.android.analytics.newrelic.b) w1Var12.f40465j.get()), (in.swiggy.android.tejas.api.c) p1Var.f4.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var12.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2), (IFeatureFlags) w1Var.f40463h.get());
            case 79:
                return da.b((fa) w1Var.r8.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return i9.h((fa) w1Var.r8.get());
            case 81:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) p1Var.g4.get());
            case 82:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 83:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 84:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 85:
                return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) p1Var.a4.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) p1Var.l4.get(), ((Boolean) p1Var.m4.get()).booleanValue(), (Boolean) p1Var.n4.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) p1Var.o4.get());
            case 86:
                DiscoveryType discoveryType = DiscoveryType.INVALID;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 87:
                return Boolean.FALSE;
            case 89:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 90:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) p1Var.g4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 91:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) p1Var.f40111m.get());
            case 92:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            default:
                defpackage.e.d(i5);
                return null;
        }
    }

    private final Object h() {
        q1 q1Var = (q1) this.f40048e;
        int i2 = this.f40047d;
        int i3 = i2 / 100;
        int i4 = 1;
        w1 w1Var = this.b;
        if (i3 == 0) {
            c2 c2Var = (c2) this.f40046c;
            int i5 = 3;
            int i6 = 2;
            int i7 = 0;
            switch (i2) {
                case 0:
                    in.swiggy.android.dinersone.viewmodel.scenes.i iVar = new in.swiggy.android.dinersone.viewmodel.scenes.i((String) q1Var.f40180e.get(), q1Var.g(), (in.swiggy.android.discovery.usecases.q) q1Var.f40184i.get(), (in.swiggy.android.discovery.pageviewmodels.f0) q1Var.f40188m.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.discovery.models.d) q1Var.n.get(), (IFeatureFlags) w1Var.f40463h.get(), (Map) q1Var.o.get(), dagger.internal.b.a(w1Var.V2), (in.swiggy.android.discovery.dynamicbottombar.d) w1Var.Y7.get());
                    q1.b(q1Var, iVar);
                    return iVar;
                case 1:
                    return "Do-Event-Home";
                case 2:
                    return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), q1Var.d(), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) q1Var.f40182g.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(i4), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
                case 3:
                    return i9.j((fa) w1Var.r8.get());
                case 4:
                    return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
                case 5:
                    DineoutScenesFragment dineoutScenesFragment = q1Var.f40177a;
                    dineoutScenesFragment.getClass();
                    in.swiggy.android.discovery.usecases.q qVar = new in.swiggy.android.discovery.usecases.q(dineoutScenesFragment.getArguments(), false);
                    qVar.f42940g = LayoutType.EVENTS;
                    qVar.f42943j = dineoutScenesFragment.getParentFragment() instanceof DiscoveryWrapperFragment;
                    return qVar;
                case 6:
                    return in.swiggy.android.discovery.utils.cache.k.r((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.clusterwidget.masthead.b) q1Var.f40187l.get(), (in.swiggy.android.discovery.usecases.q) q1Var.f40184i.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), q1Var.f40177a, (IFeatureFlags) w1Var.f40463h.get());
                case 7:
                    return in.swiggy.android.discovery.utils.cache.k.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) q1Var.f40185j.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) q1Var.f40186k.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), q1Var.f40177a, (in.swiggy.android.apputils.c0) w1Var.s3.get());
                case 8:
                    BusinessLine businessLine = BusinessLine.Events;
                    com.facebook.appevents.internal.e.i(businessLine);
                    return businessLine;
                case 9:
                    DiscoveryType discoveryType = DiscoveryType.LANDING;
                    com.facebook.appevents.internal.e.i(discoveryType);
                    return discoveryType;
                case 10:
                    return in.swiggy.android.feature.collection.module.a.m((in.swiggy.android.discovery.usecases.q) q1Var.f40184i.get(), (IFeatureFlags) w1Var.f40463h.get());
                case 11:
                    Map mapB = kotlin.collections.o0.b(new Pair("Source", "dineout-scenes-native"));
                    com.facebook.appevents.internal.e.i(mapB);
                    return mapB;
                case 12:
                    return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a(q1Var.u), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(q1Var.v));
                case 13:
                    return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(q1Var.z(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                case 14:
                    return new in.swiggy.android.tejas.feature.listing.accessibility.transformers.a();
                case 15:
                    return new DimensionTransformer();
                case 16:
                    return new FontTransformer();
                case 17:
                    return new in.swiggy.android.tejas.feature.home.transformers.e();
                case 18:
                    return da.a((fa) w1Var.r8.get());
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return new in.swiggy.android.discovery.datamanager.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 20:
                    return new io.reactivex.processors.c();
                case 21:
                    MutableLiveData mutableLiveData = (MutableLiveData) q1Var.y.get();
                    mutableLiveData.getClass();
                    kotlinx.coroutines.flow.g gVarAsFlow = FlowLiveDataConversions.asFlow(mutableLiveData);
                    com.facebook.appevents.internal.e.i(gVarAsFlow);
                    return gVarAsFlow;
                case 22:
                    return new MutableLiveData();
                case 23:
                    String str = (String) q1Var.f40180e.get();
                    Map mapU = q1Var.u();
                    in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                    ImmutableMap immutableMap = (ImmutableMap) mapU;
                    str.getClass();
                    immutableMap.getClass();
                    return new in.swiggy.android.listingkit.widgets.c(str, immutableMap, bVarT);
                case 24:
                    io.reactivex.processors.b bVar = (io.reactivex.processors.b) q1Var.x.get();
                    bVar.getClass();
                    return bVar;
                case 25:
                    return new io.reactivex.disposables.a();
                case 26:
                    return new MutableLiveData();
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 28:
                    return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 29:
                    return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
                case 30:
                    return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 31:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
                case 32:
                    return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
                case 33:
                    DineoutScenesFragment dineoutScenesFragment2 = q1Var.f40177a;
                    dineoutScenesFragment2.getClass();
                    return (in.swiggy.android.listingkit.handlers.c) dineoutScenesFragment2.u1();
                case 34:
                case 56:
                case 57:
                case 62:
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                case 68:
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                case 71:
                case 94:
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 36:
                    return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) q1Var.s());
                case 37:
                    return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) q1Var.O.get());
                case 38:
                    return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), q1Var.o());
                case 39:
                    return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) q1Var.E.get());
                case 40:
                    return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
                case RequestError.NO_DEV_KEY /* 41 */:
                    in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar2 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) q1Var.c0.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    q1Var.k(bVar2);
                    return bVar2;
                case 42:
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) q1Var.U.f27364a));
                case 43:
                    return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) q1Var.Y.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 44:
                    return new in.swiggy.android.instamart.repository.e(w1Var.G(), q1Var.q(), (in.swiggy.android.tejas.api.c) q1Var.X.get(), q1Var.n(), new in.swiggy.android.dodigitalmenu.transformers.c(i5), (IFeatureFlags) w1Var.f40463h.get());
                case 45:
                    return da.b((fa) w1Var.r8.get());
                case 46:
                    return i9.h((fa) w1Var.r8.get());
                case 47:
                    return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) q1Var.Y.get());
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 49:
                    return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 50:
                    return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 51:
                    return new in.swiggy.android.listingkit.utils.f(q1Var.m());
                case 52:
                    return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
                case 53:
                    return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) q1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                case 54:
                    return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 55:
                    return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) q1Var.Q.get());
                case 58:
                    return new in.swiggy.android.widget.inlineFilters.utils.a();
                case 59:
                    return new in.swiggy.android.viewmodelfactoryutils.l(q1Var.y(), q1Var.t(), w1Var.t(), (String) q1Var.f40180e.get());
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) q1Var.a2.get();
                    dagger.b bVar3 = (dagger.b) q1Var.b2.f27364a;
                    dagger.b bVar4 = (dagger.b) q1Var.c2.f27364a;
                    dagger.b bVar5 = (dagger.b) q1Var.d2.f27364a;
                    dagger.b bVar6 = (dagger.b) q1Var.e2.f27364a;
                    String str2 = (String) q1Var.f40180e.get();
                    in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                    in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                    in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                    in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get();
                    in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) c2Var.f39383c.get();
                    SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                    io.reactivex.internal.disposables.a aVar3 = (io.reactivex.internal.disposables.a) q1Var.E.get();
                    String str3 = (String) q1Var.f2.get();
                    String str4 = (String) q1Var.g2.get();
                    dagger.b bVar7 = (dagger.b) q1Var.b3.f27364a;
                    dagger.b bVar8 = (dagger.b) q1Var.c3.f27364a;
                    dagger.b bVar9 = (dagger.b) q1Var.d3.f27364a;
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar10 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    MutableLiveData mutableLiveData2 = (MutableLiveData) q1Var.y.get();
                    in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                    in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                    IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                    dagger.b bVar11 = (dagger.b) q1Var.Z2.f27364a;
                    dagger.b bVar12 = (dagger.b) q1Var.a3.f27364a;
                    ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) q1Var.e3.f27364a));
                    ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) q1Var.f3.f27364a));
                    in.swiggy.android.dynamicwidget.common.theme.d dVarH = q1Var.h();
                    dagger.b bVar13 = (dagger.b) q1Var.g3.f27364a;
                    in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar4 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) q1Var.T.get();
                    in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) q1Var.f40178c.f39384d.get();
                    in.swiggy.android.gridsectionfactory.view.a aVar5 = (in.swiggy.android.gridsectionfactory.view.a) q1Var.O.get();
                    w1 w1Var2 = q1Var.b;
                    in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar, bVar3, bVar4, bVar5, bVar6, str2, kVar, dVar, aVar, eVar2, eVar3, cVar, aVar2, kVar2, pVar, sharedPreferences, aVar3, str3, str4, bVar7, bVar8, bVar9, bVar10, mutableLiveData2, wVarJ0, pVarI0, iFeatureFlags, bVar11, bVar12, immutableSetP, immutableSetP2, ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarH, bVar13, aVar4, kVar3, aVar5, dagger.internal.b.a(w1Var2.E3), dagger.internal.b.a(w1Var2.La), (SharedPreferences) w1Var2.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) q1Var.h3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) q1Var.i3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) q1Var.j3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) q1Var.m3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) q1Var.n3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) q1Var.o3.f27364a)), q1Var.w(), q1Var.x(), dagger.internal.b.a(q1Var.t3), (dagger.b) q1Var.u3.f27364a, (dagger.b) q1Var.v3.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) q1Var.U.f27364a)), q1Var.p(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) q1Var.b.f40465j.get()), q1Var.l());
                    q1.a(q1Var, cVarC);
                    return cVarC;
                case 61:
                    return new in.swiggy.android.mxn.analytics.c((String) q1Var.f40180e.get());
                case 64:
                    return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                case 65:
                    return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 66:
                    return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 67:
                    return new in.swiggy.android.dish.impl.a();
                case 69:
                    return new in.swiggy.android.itemcollection.quicks.analytics.a((String) q1Var.f40180e.get(), dagger.internal.b.a(q1Var.b.N), (String) q1Var.f40180e.get());
                case 72:
                    return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) q1Var.r());
                case 73:
                    return new in.swiggy.android.widgetitem.dishfirst.kit.c();
                case 74:
                    return new in.swiggy.dls.componentkit.menuitem.usecase.b();
                case 75:
                    return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                case 76:
                    return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 77:
                    q1Var.getClass();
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
                case 78:
                    in.swiggy.android.widget.item.meals.d dVar2 = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) q1Var.K.f27364a, (io.reactivex.internal.disposables.a) q1Var.E.get());
                    dVar2.f74521e = q1Var.h();
                    dVar2.f74522f = (in.swiggy.android.dish.impl.a) q1Var.D2.get();
                    w1 w1Var3 = q1Var.b;
                    dVar2.f74523g = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                    dVar2.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                    dVar2.f74525i = (IFeatureFlags) w1Var3.f40463h.get();
                    dVar2.f74526j = (SharedPreferences) w1Var3.f40459d.get();
                    dVar2.f74527k = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                    dVar2.f74520d = (in.swiggy.android.dishkit.interfaces.a) q1Var.E2.get();
                    dVar2.f74528l = (in.swiggy.android.listingkit.handlers.c) q1Var.L.get();
                    return dVar2;
                case 79:
                    RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar14 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var.S2.get();
                    aVar6.getClass();
                    bVar14.b = aVar6;
                    RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                    in.swiggy.android.widget.grid.rxcards.items.factories.b bVar15 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var.S2.get();
                    aVar7.getClass();
                    bVar15.b = aVar7;
                    return ImmutableMap.l(rxWidgetType, bVar14, rxWidgetType2, bVar15);
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                    in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                    in.swiggy.android.commonsui.utils.dls.i iVar2 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                    in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    in.swiggy.android.cartkit.interfaces.a aVar9 = (in.swiggy.android.cartkit.interfaces.a) c2Var.u.get();
                    in.swiggy.android.listingkit.interfaces.k kVar5 = (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get();
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar16 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                    in.swiggy.android.repositories.interfaces.b bVar17 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                    SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.apputils.configurablerating.b bVar18 = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) q1Var.b.f40463h.get());
                    w1 w1Var4 = q1Var.b;
                    boolean z = false;
                    return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar4, cVar2, jVar, iVar2, aVar8, aVar9, kVar5, bVar16, bVar17, sharedPreferences2, bVar18, (ICartServiceProvider) c2Var.f39388h.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) q1Var.V1.get(), (in.swiggy.android.dishkit.interfaces.a) q1Var.E2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) q1Var.E.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var4.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var4.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) q1Var.L.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                case 81:
                    RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var.S2.get();
                    aVar11.getClass();
                    aVar10.b = aVar11;
                    RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                    in.swiggy.android.widget.grid.rxcards.items.factories.a aVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i7);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var.S2.get();
                    aVar13.getClass();
                    aVar12.b = aVar13;
                    return ImmutableMap.l(rxWidgetType3, aVar10, rxWidgetType4, aVar12);
                case 82:
                    q1Var.getClass();
                    com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                    RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                    q1 q1Var2 = q1Var.f40179d;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i7);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var2.S2.get();
                    aVar14.getClass();
                    cVar3.b = aVar14;
                    n0VarA2.b(rxWidgetType5, cVar3);
                    RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var2.S2.get();
                    aVar15.getClass();
                    cVar4.b = aVar15;
                    n0VarA2.b(rxWidgetType6, cVar4);
                    k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                    RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var2.S2.get();
                    aVar16.getClass();
                    cVar5.b = aVar16;
                    n0VarA2.b(rxWidgetType7, cVar5);
                    RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var2.S2.get();
                    aVar17.getClass();
                    cVar6.b = aVar17;
                    n0VarA2.b(rxWidgetType8, cVar6);
                    in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                    RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                    in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                    in.swiggy.android.widget.grid.rxcards.dependencies.a aVar18 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var2.S2.get();
                    aVar18.getClass();
                    cVar7.b = aVar18;
                    n0VarA2.b(rxWidgetType9, cVar7);
                    return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) q1Var2.S2.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i6));
                case 83:
                    q1Var.getClass();
                    com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                    m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                    l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                    l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                    m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                    l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                    l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                    m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                    return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
                case 84:
                    return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 85:
                    return l0.a();
                case 86:
                    w1 w1Var5 = q1Var.b;
                    return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()));
                case 87:
                    return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                case 88:
                    in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) q1Var.y3.get(), (in.swiggy.android.listingkit.interfaces.e) q1Var.z3.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) q1Var.f40180e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) q1Var.A3.f27364a, (dagger.b) q1Var.p2.f27364a, (dagger.b) q1Var.o2.f27364a, (dagger.b) q1Var.B3.f27364a, (dagger.b) q1Var.C3.f27364a, (dagger.b) q1Var.E3.f27364a, (dagger.b) q1Var.Z1.f27364a, (dagger.b) q1Var.F3.f27364a, (dagger.b) q1Var.Q3.f27364a, (dagger.b) q1Var.R3.f27364a, (dagger.b) q1Var.S3.f27364a, (dagger.b) q1Var.T3.f27364a, (dagger.b) q1Var.U3.f27364a, (dagger.b) q1Var.V3.f27364a, (dagger.b) q1Var.W3.f27364a, (dagger.b) q1Var.X3.f27364a, (dagger.b) q1Var.Y3.f27364a, (dagger.b) q1Var.Z3.f27364a, (dagger.b) q1Var.a4.f27364a, (dagger.b) q1Var.b4.f27364a, (dagger.b) q1Var.c4.f27364a, (dagger.b) q1Var.d4.f27364a, (dagger.b) q1Var.e4.f27364a, (dagger.b) q1Var.f4.f27364a, (dagger.b) q1Var.k2.f27364a, (dagger.b) q1Var.g4.f27364a, (dagger.b) q1Var.k4.f27364a, (dagger.b) q1Var.l4.f27364a, (dagger.b) q1Var.m4.f27364a, (dagger.b) q1Var.n4.f27364a, (dagger.b) q1Var.o4.f27364a, (dagger.b) q1Var.q4.f27364a, (dagger.b) q1Var.h2.f27364a, (dagger.b) q1Var.r4.f27364a, (dagger.b) q1Var.s4.f27364a, (dagger.b) q1Var.x4.f27364a, (dagger.b) q1Var.G2.f27364a, (dagger.b) q1Var.y4.f27364a, (dagger.b) q1Var.z4.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) q1Var.A4.f27364a, (dagger.b) q1Var.B4.f27364a, (dagger.b) q1Var.C4.f27364a, (dagger.b) q1Var.D4.f27364a);
                    fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) q1Var.Q.get();
                    fVar.d0 = (in.swiggy.android.listingkit.handlers.a) q1Var.V1.get();
                    fVar.e0 = (in.swiggy.android.listingkit.handlers.c) q1Var.L.get();
                    return fVar;
                case 89:
                    return new in.swiggy.android.commonapp.search.compose.result.l0((String) q1Var.f40180e.get(), 2, (String) q1Var.x3.get(), (Map) q1Var.o.get());
                case 90:
                    DineoutScenesFragment dineoutScenesFragment3 = q1Var.f40177a;
                    dineoutScenesFragment3.getClass();
                    String str5 = ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment3.u1()).D2;
                    com.facebook.appevents.internal.e.i(str5);
                    return str5;
                case 91:
                    String str6 = (String) q1Var.f40180e.get();
                    return m0.z(str6, str6);
                case 92:
                    return in.swiggy.android.feature.collection.module.a.k((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                case 93:
                    return new in.swiggy.android.discovery.services.d((String) q1Var.f40180e.get());
                case 95:
                    return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(q1Var.O), dagger.internal.b.a(q1Var.i4));
                case 96:
                    q1Var.getClass();
                    return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
                case 97:
                    return new in.swiggy.android.dovoucher.utils.b();
                case 98:
                    return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) q1Var.b.G3.get())));
                case 99:
                    in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                    w1 w1Var6 = q1Var.b;
                    return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var6.o.get(), (SharedPreferences) w1Var6.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) q1Var.f40180e.get(), (Handler) q1Var.u4.get());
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
                    return new Handler(Looper.getMainLooper());
                case 101:
                    break;
                case 102:
                    in.swiggy.android.feature.web.a aVar19 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                    DineoutScenesFragment dineoutScenesFragment4 = q1Var.f40177a;
                    in.swiggy.android.deeplink.c cVar8 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                    SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                    in.swiggy.android.repositories.interfaces.a aVar20 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                    aVar19.getClass();
                    dineoutScenesFragment4.getClass();
                    cVar8.getClass();
                    sharedPreferences3.getClass();
                    aVar20.getClass();
                    return new in.swiggy.android.discovery.services.a(aVar19, dineoutScenesFragment4, cVar8, sharedPreferences3, "", aVar20);
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) q1Var.U4.get(), (in.swiggy.android.mndutils.interfaces.r) q1Var.Q4.get());
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    Fragment fragment = (Fragment) q1Var.P4.get();
                    dagger.a aVarA = dagger.internal.b.a(q1Var.Q4);
                    w1 w1Var7 = q1Var.b;
                    dagger.a aVarA2 = dagger.internal.b.a(w1Var7.K8);
                    dagger.a aVarA3 = dagger.internal.b.a(w1Var7.H3);
                    dagger.a aVarA4 = dagger.internal.b.a(q1Var.R4);
                    dagger.a aVarA5 = dagger.internal.b.a(w1Var7.J6);
                    dagger.a aVarA6 = dagger.internal.b.a(w1Var7.N);
                    dagger.a aVarA7 = dagger.internal.b.a(w1Var7.E3);
                    dagger.a aVarA8 = dagger.internal.b.a(w1Var7.Y);
                    c2 c2Var2 = q1Var.f40178c;
                    in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(c2Var2.u), (in.swiggy.android.apputils.c0) w1Var7.s3.get(), dagger.internal.b.a(w1Var7.Ga));
                    oVar.f42419l = dagger.internal.b.a(q1Var.S4);
                    oVar.f42420m = dagger.internal.b.a(w1Var7.j3);
                    oVar.n = dagger.internal.b.a(w1Var7.T1);
                    oVar.o = dagger.internal.b.a(w1Var7.N);
                    oVar.p = dagger.internal.b.a(w1Var7.f40467l);
                    oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                    oVar.r = dagger.internal.b.a(w1Var7.r);
                    w1 w1Var8 = c2Var2.b;
                    in.swiggy.android.commonapp.navigator.c cVar9 = new in.swiggy.android.commonapp.navigator.c(dagger.internal.b.a(w1Var8.f40463h), dagger.internal.b.a(w1Var8.d2), dagger.internal.b.a(w1Var8.H3));
                    cVar9.f31351c = (dagger.b) c2Var2.f39386f.f27364a;
                    cVar9.f31352d = dagger.internal.b.a(w1Var8.i3);
                    cVar9.f31353e = (in.swiggy.android.imOverlay.multivariant.a) w1Var8.r5.get();
                    cVar9.f31354f = (dagger.b) ((dagger.internal.c) c2Var2.f39391k).f27364a;
                    cVar9.f31355g = (dagger.b) ((dagger.internal.c) c2Var2.f39392l).f27364a;
                    oVar.s = Optional.of(cVar9);
                    Optional.of(w1Var7.I0());
                    oVar.t = dagger.internal.b.a(w1Var7.f40459d);
                    oVar.u = (dagger.b) ((dagger.internal.c) c2Var2.f39393m).f27364a;
                    oVar.v = (MutableLiveData) q1Var.y.get();
                    oVar.w = dagger.internal.b.a(w1Var7.f40463h);
                    dagger.internal.b.a(w1Var7.f40465j);
                    oVar.x = dagger.internal.b.a(w1Var7.ta);
                    oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get();
                    dagger.internal.b.a(w1Var7.v);
                    oVar.z = dagger.internal.b.a(w1Var7.db);
                    oVar.C = dagger.internal.b.a(q1Var.T4);
                    oVar.D = dagger.internal.b.a(w1Var7.O7);
                    return oVar;
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    DineoutScenesFragment dineoutScenesFragment5 = q1Var.f40177a;
                    dineoutScenesFragment5.getClass();
                    return dineoutScenesFragment5;
                case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                    return new in.swiggy.android.imOverlay.b((Fragment) q1Var.P4.get());
                case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    in.swiggy.android.feature.header.location.b bVar19 = new in.swiggy.android.feature.header.location.b((Fragment) q1Var.P4.get());
                    w1 w1Var9 = q1Var.b;
                    bVar19.b = (in.swiggy.android.navigation.a) q1Var.f40178c.w.get();
                    bVar19.f48932c = dagger.internal.b.a(w1Var9.f40463h);
                    return bVar19;
                case 109:
                    DineoutScenesFragment dineoutScenesFragment6 = q1Var.f40177a;
                    in.swiggy.koordinates.compass.core.b bVar20 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                    LocationManager locationManager = (LocationManager) w1Var.g1.get();
                    in.swiggy.android.analytics.interfaces.a aVar21 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                    dineoutScenesFragment6.getClass();
                    bVar20.getClass();
                    locationManager.getClass();
                    aVar21.getClass();
                    return new in.swiggy.android.fragmentservices.impl.e(dineoutScenesFragment6, bVar20, locationManager, aVar21);
                case 110:
                    DineoutScenesFragment dineoutScenesFragment7 = q1Var.f40177a;
                    dineoutScenesFragment7.getClass();
                    return new in.swiggy.android.clusterwidget.themedCluster.a(dineoutScenesFragment7);
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        return null;
    }

    private final Object i() {
        String string;
        Object queryParameter;
        n nVar = (n) this.f40046c;
        b2 b2Var = (b2) this.f40048e;
        int i2 = 3;
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        w1 w1Var = this.b;
        int i6 = this.f40047d;
        switch (i6) {
            case 0:
                String str = (String) b2Var.f39349c.get();
                in.swiggy.android.donetwork.api.b bVar = (in.swiggy.android.donetwork.api.b) b2Var.f39350d.get();
                in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) b2Var.b.f40467l.get();
                in.swiggy.android.donetwork.transformers.c cVar = new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) b2Var.f39354h.get());
                in.swiggy.android.tejas.api.c cVar2 = (in.swiggy.android.tejas.api.c) b2Var.f39357k.get();
                in.swiggy.android.donetwork.transformers.a aVar2 = new in.swiggy.android.donetwork.transformers.a();
                in.swiggy.android.dodigitalmenu.transformers.c cVar3 = new in.swiggy.android.dodigitalmenu.transformers.c(false, i4);
                bVar.getClass();
                aVar.getClass();
                cVar2.getClass();
                androidx.camera.camera2.internal.f2 f2Var = new androidx.camera.camera2.internal.f2();
                f2Var.f1067a = bVar;
                f2Var.b = aVar;
                f2Var.f1068c = cVar;
                f2Var.f1069d = cVar2;
                f2Var.f1070e = aVar2;
                f2Var.f1071f = cVar3;
                in.swiggy.android.dorestaurantdetail.viewmodels.c cVar4 = new in.swiggy.android.dorestaurantdetail.viewmodels.c(str, new in.swiggy.android.doeventdetail.usecases.a(f2Var), (Map) b2Var.p.get(), (dagger.b) b2Var.f39351e.f27364a);
                b2.a(b2Var, cVar4);
                return cVar4;
            case 1:
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = (DineoutRestaurantDetailFragment) b2Var.O2;
                dineoutRestaurantDetailFragment.getClass();
                Bundle arguments = dineoutRestaurantDetailFragment.getArguments();
                if (arguments == null || (string = arguments.getString("deeplink")) == null) {
                    return "DO-Detail";
                }
                try {
                    queryParameter = Uri.parse(string).getQueryParameter("subPage");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.g(e2.getMessage());
                    queryParameter = Unit.f87273a;
                }
                return Intrinsics.e(queryParameter, "VOUCHER") ? "DO-SS-RDP" : "DO-Detail";
            case 2:
                return (in.swiggy.android.donetwork.api.b) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.donetwork.api.b.class);
            case 3:
                return i9.j((fa) w1Var.r8.get());
            case 4:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 5:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "dineout-rdp-native"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case 6:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) b2Var.q.get());
            case 7:
                return new in.swiggy.android.discovery.navigation.b();
            case 8:
                return new io.reactivex.processors.c();
            case 9:
                return (in.swiggy.android.dobookinglist.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.dobookinglist.api.a.class);
            case 10:
                String str2 = (String) b2Var.f39349c.get();
                Map mapQ = b2Var.q();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                ImmutableMap immutableMap = (ImmutableMap) mapQ;
                str2.getClass();
                immutableMap.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str2, immutableMap, bVarT);
            case 11:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) b2Var.s.get();
                bVar2.getClass();
                return bVar2;
            case 12:
                return new io.reactivex.disposables.a();
            case 13:
                return new MutableLiveData();
            case 14:
                return new MutableLiveData();
            case 15:
                BusinessLine businessLine = BusinessLine.Dineout;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 16:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 17:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 18:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 20:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 21:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 22:
            case 23:
            case 45:
            case 50:
            case 51:
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
            case 66:
            case 67:
            case 71:
            case 73:
            case 74:
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
            case 93:
                return null;
            case 24:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 25:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) b2Var.o());
            case 26:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((o0) b2Var.w3).get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar3 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 24);
                w1 w1Var2 = b2Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar3, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var2.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (o0) b2Var.y3, (IFeatureFlags) w1Var2.f40463h.get(), dagger.internal.b.a(w1Var2.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var2.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var2.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), b2Var.L2, w1Var2.P0(), (in.swiggy.android.analytics.impl.a) w1Var2.Q.get(), w1Var2.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), dagger.internal.b.a(w1Var2.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) ((o0) b2Var.z3).get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var2.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var2.Z.get(), w1Var2.n0(), w1Var2.H(), w1Var2.J0(), (in.swiggy.android.imCart.u) w1Var2.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) b2Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var2.y9.get(), w1Var2.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.apputils.c0) w1Var2.s3.get()));
            case 28:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) b2Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) b2Var.Y1.get());
            case 29:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 30:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar3 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) b2Var.f39356j.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                b2Var.k(bVar3);
                return bVar3;
            case 31:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) b2Var.f39355i.f27364a));
            case 32:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) ((o0) b2Var.C3).get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 33:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar = b2Var.N2;
                w1 w1Var3 = b2Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), (in.swiggy.android.tejas.api.c) ((dagger.internal.e) b2Var.R2).get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i2), (IFeatureFlags) w1Var.f40463h.get());
            case 34:
                return da.b((fa) w1Var.r8.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return i9.h((fa) w1Var.r8.get());
            case 36:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) ((o0) b2Var.C3).get());
            case 37:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 38:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 39:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 40:
                return new in.swiggy.android.listingkit.utils.f(b2Var.m());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 42:
                return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) b2Var.E2.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) b2Var.S2.get(), ((Boolean) b2Var.T2.get()).booleanValue(), (Boolean) b2Var.U2.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) b2Var.V2.get());
            case 43:
                DiscoveryType discoveryType = DiscoveryType.INVALID;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 44:
                return Boolean.FALSE;
            case 46:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 47:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) ((o0) b2Var.C3).get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 49:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) ((o0) b2Var.x3).get());
            case 52:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            case 53:
                ImmutableSet immutableSetQ = ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) b2Var.d3.get(), (in.swiggy.android.viewmodelfactoryutils.e) b2Var.m3.get());
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
                n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) b2Var.G2.f27364a, (String) b2Var.f39349c.get(), 2));
                n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) b2Var.H2.f27364a, (String) b2Var.f39349c.get(), (in.swiggy.android.listingkit.interfaces.e) b2Var.n3.get()));
                dagger.b bVar4 = (dagger.b) b2Var.I2.f27364a;
                w1 w1Var4 = b2Var.b;
                n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar4, (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (String) b2Var.f39349c.get()));
                n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) b2Var.J2.f27364a, (String) b2Var.f39349c.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) b2Var.K2.f27364a, (String) b2Var.f39349c.get(), 1));
                n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var4.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (dagger.b) b2Var.U.f27364a, (dagger.b) b2Var.X.f27364a, (dagger.b) b2Var.V.f27364a, (String) b2Var.f39349c.get()));
                n0VarA.b(DineoutRestaurantBigTileEntity.class, b2Var.d());
                n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (in.swiggy.android.listingkit.interfaces.k) b2Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), b2Var.d(), b2Var.f()));
                n0VarA.b(DineoutRestaurantSmallTileEntity.class, b2Var.f());
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetQ, n0VarA.a(), w1Var.t(), (String) b2Var.f39349c.get());
            case 54:
                in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) b2Var.a3.get();
                String str3 = (String) b2Var.Y2.get();
                String str4 = (String) b2Var.f39349c.get();
                dagger.b bVar5 = (dagger.b) b2Var.z.f27364a;
                dagger.b bVar6 = (dagger.b) b2Var.A.f27364a;
                dagger.b bVar7 = (dagger.b) b2Var.C.f27364a;
                dagger.b bVar8 = (dagger.b) b2Var.D.f27364a;
                dagger.b bVar9 = (dagger.b) b2Var.E.f27364a;
                dagger.b bVar10 = (dagger.b) b2Var.F.f27364a;
                dagger.b bVar11 = (dagger.b) b2Var.G.f27364a;
                dagger.b bVar12 = (dagger.b) b2Var.H.f27364a;
                dagger.b bVar13 = (dagger.b) b2Var.I.f27364a;
                dagger.b bVar14 = (dagger.b) b2Var.J.f27364a;
                dagger.b bVar15 = (dagger.b) b2Var.K.f27364a;
                dagger.b bVar16 = (dagger.b) b2Var.L.f27364a;
                dagger.b bVar17 = (dagger.b) b2Var.M.f27364a;
                if (b2Var.c3.get() != null) {
                    defpackage.e.c();
                    return null;
                }
                in.swiggy.android.dorestaurantdetail.factories.a aVar4 = new in.swiggy.android.dorestaurantdetail.factories.a(eVar2, str3, str4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, (dagger.b) b2Var.N.f27364a);
                w1 w1Var5 = b2Var.b;
                aVar4.r = (IFeatureFlags) w1Var5.f40463h.get();
                aVar4.s = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVar4.t = (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get();
                aVar4.u = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                aVar4.v = (in.swiggy.android.mndutils.interfaces.p) b2Var.q.get();
                aVar4.w = (in.swiggy.android.apputils.d0) w1Var5.l3.get();
                return aVar4;
            case 55:
                return b2Var.e();
            case 56:
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment2 = (DineoutRestaurantDetailFragment) b2Var.O2;
                dineoutRestaurantDetailFragment2.getClass();
                String str5 = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment2.u1()).c0;
                com.facebook.appevents.internal.e.i(str5);
                return str5;
            case 57:
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment3 = (DineoutRestaurantDetailFragment) b2Var.O2;
                dineoutRestaurantDetailFragment3.getClass();
                String str6 = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) dineoutRestaurantDetailFragment3.u1()).Z;
                com.facebook.appevents.internal.e.i(str6);
                return str6;
            case 58:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 59:
                return new in.swiggy.android.discovery.services.d((String) b2Var.f39349c.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.dodineoutwidgets.viewmodels.offers.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) b2Var.b.N.get(), 0));
            case 61:
                return new in.swiggy.android.dogallery.viewmodels.menu.c((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) b2Var.b.N.get(), 0));
            case 62:
                return new in.swiggy.android.dovoucher.utils.b();
            case 64:
                dagger.internal.e eVar3 = b2Var.e3;
                w1 w1Var6 = b2Var.b;
                in.swiggy.android.feature.listing.factories.c cVar5 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar3.get(), (dagger.b) b2Var.O.f27364a, (dagger.b) b2Var.P.f27364a, (dagger.b) b2Var.Q.f27364a, (dagger.b) b2Var.R.f27364a, (String) b2Var.f39349c.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) b2Var.r.get(), (in.swiggy.android.mndutils.interfaces.p) b2Var.q.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) b2Var.Y1.get(), (String) b2Var.f3.get(), (String) b2Var.g3.get(), (dagger.b) b2Var.l2.f27364a, (dagger.b) b2Var.m2.f27364a, (dagger.b) b2Var.o2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) b2Var.d2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) b2Var.j2.f27364a, (dagger.b) b2Var.k2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) b2Var.p2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) b2Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(b2Var.g(), (dagger.b) b2Var.r2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) b2Var.A3).get(), (in.swiggy.android.listingkit.interfaces.k) b2Var.r.get(), (in.swiggy.android.gridsectionfactory.view.a) ((o0) b2Var.w3).get(), dagger.internal.b.a(w1Var6.E3), dagger.internal.b.a(w1Var6.La), (SharedPreferences) w1Var6.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) b2Var.s2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) b2Var.t2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) b2Var.u2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) b2Var.v2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) b2Var.w2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) b2Var.x2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var6.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get(), (in.swiggy.android.mvvm.services.k) w1Var6.r.get(), (dagger.b) b2Var.y2.f27364a, (dagger.b) b2Var.z2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) b2Var.A2.f27364a, (dagger.b) b2Var.B2.f27364a)), dagger.internal.b.a((o0) b2Var.U3), (dagger.b) b2Var.C2.f27364a, (dagger.b) b2Var.F2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) b2Var.f39355i.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.listingkit.utils.f(b2Var.m()));
                cVar5.W = (in.swiggy.android.apputils.d0) w1Var6.l3.get();
                return cVar5;
            case 65:
                return new in.swiggy.android.mxn.analytics.c((String) b2Var.f39349c.get());
            case 68:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 69:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.dish.impl.a();
            case 72:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) b2Var.f39349c.get(), dagger.internal.b.a(b2Var.b.N), (String) b2Var.f39349c.get());
            case 75:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) b2Var.n());
            case 76:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 77:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 78:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 79:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 81:
                b2Var.getClass();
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
            case 82:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) b2Var.f39353g.f27364a, (io.reactivex.internal.disposables.a) b2Var.Y1.get());
                dVar.f74521e = b2Var.g();
                dVar.f74522f = (in.swiggy.android.dish.impl.a) b2Var.h3.get();
                w1 w1Var7 = b2Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var7.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var7.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var7.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) b2Var.i3.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) b2Var.L2.get();
                return dVar;
            case 83:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar18 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var.Q3).get();
                aVar5.getClass();
                bVar18.b = aVar5;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar19 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var.Q3).get();
                aVar6.getClass();
                bVar19.b = aVar6;
                return ImmutableMap.l(rxWidgetType, bVar18, rxWidgetType2, bVar19);
            case 84:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar6 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar4 = b2Var.l3;
                w1 w1Var8 = b2Var.b;
                boolean z = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar6, jVar, iVar, aVar7, (in.swiggy.android.cartkit.interfaces.a) eVar4.get(), (in.swiggy.android.listingkit.interfaces.k) b2Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var8.f40463h.get()), (ICartServiceProvider) nVar.f40010d.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) b2Var.X2.get(), (in.swiggy.android.dishkit.interfaces.a) b2Var.i3.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) b2Var.Y1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var8.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var8.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) b2Var.L2.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 85:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var.Q3).get();
                aVar9.getClass();
                aVar8.b = aVar9;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var.Q3).get();
                aVar11.getClass();
                aVar10.b = aVar11;
                return ImmutableMap.l(rxWidgetType3, aVar8, rxWidgetType4, aVar10);
            case 86:
                b2Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                b2 b2Var2 = (b2) b2Var.Q2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var2.Q3).get();
                aVar12.getClass();
                cVar7.b = aVar12;
                n0VarA3.b(rxWidgetType5, cVar7);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var2.Q3).get();
                aVar13.getClass();
                cVar8.b = aVar13;
                n0VarA3.b(rxWidgetType6, cVar8);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var2.Q3).get();
                aVar14.getClass();
                cVar9.b = aVar14;
                n0VarA3.b(rxWidgetType7, cVar9);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var2.Q3).get();
                aVar15.getClass();
                cVar10.b = aVar15;
                n0VarA3.b(rxWidgetType8, cVar10);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar11 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var2.Q3).get();
                aVar16.getClass();
                cVar11.b = aVar16;
                n0VarA3.b(rxWidgetType9, cVar11);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) b2Var2.Q3).get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i3));
            case 87:
                b2Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 88:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 89:
                return l0.a();
            case 90:
                w1 w1Var9 = b2Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
            case 91:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) b2Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 92:
                return b2Var.e();
            case 94:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((o0) b2Var.w3), dagger.internal.b.a((o0) b2Var.V3));
            case 95:
                b2Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 96:
                return new in.swiggy.android.dinersone.navigation.d(new in.swiggy.android.analytics.gtm.b(6), (in.swiggy.android.discovery.services.a) b2Var.p3.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.navigation.a) nVar.r.get());
            case 97:
                in.swiggy.android.feature.web.a aVar17 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment4 = (DineoutRestaurantDetailFragment) b2Var.O2;
                in.swiggy.android.deeplink.c cVar12 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar18 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar17.getClass();
                dineoutRestaurantDetailFragment4.getClass();
                cVar12.getClass();
                sharedPreferences.getClass();
                aVar18.getClass();
                return new in.swiggy.android.discovery.services.a(aVar17, dineoutRestaurantDetailFragment4, cVar12, sharedPreferences, "", aVar18);
            default:
                defpackage.e.d(i6);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object j() {
        e2 e2Var = (e2) this.f40046c;
        h2 h2Var = (h2) this.f40048e;
        int i2 = 4;
        int i3 = 2;
        int i4 = 1;
        boolean z = false;
        w1 w1Var = this.b;
        int i5 = this.f40047d;
        switch (i5) {
            case 0:
                ImmutableSet immutableSetT = ImmutableSet.t((in.swiggy.android.viewmodelfactoryutils.e) h2Var.f39705k.get(), (in.swiggy.android.viewmodelfactoryutils.e) h2Var.g3.get(), (in.swiggy.android.viewmodelfactoryutils.e) h2Var.h3.get(), (in.swiggy.android.viewmodelfactoryutils.e) h2Var.i3.get(), (in.swiggy.android.viewmodelfactoryutils.e) h2Var.u3.get());
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
                n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) h2Var.f39704j.f27364a, (String) h2Var.f39699e.get(), 2));
                n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) h2Var.v3.f27364a, (String) h2Var.f39699e.get(), (in.swiggy.android.listingkit.interfaces.e) h2Var.y3.get()));
                dagger.b bVar = (dagger.b) h2Var.z3.f27364a;
                w1 w1Var2 = h2Var.f39696a;
                n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar, (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (String) h2Var.f39699e.get()));
                n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) h2Var.A3.f27364a, (String) h2Var.f39699e.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) h2Var.C3.f27364a, (String) h2Var.f39699e.get(), 1));
                n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var2.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (dagger.b) h2Var.e1.f27364a, (dagger.b) h2Var.p1.f27364a, (dagger.b) h2Var.g1.f27364a, (String) h2Var.f39699e.get()));
                n0VarA.b(DineoutRestaurantBigTileEntity.class, h2Var.a());
                n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.listingkit.interfaces.k) h2Var.f39702h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), h2Var.a(), h2Var.b()));
                n0VarA.b(DineoutRestaurantSmallTileEntity.class, h2Var.b());
                ImmutableMap immutableMapA = n0VarA.a();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                String str = (String) h2Var.f39699e.get();
                immutableSetT.getClass();
                immutableMapA.getClass();
                str.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = immutableMapA.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!Intrinsics.e((Class) entry.getKey(), in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetT, linkedHashMap, bVarT, str);
            case 1:
                in.swiggy.android.dodigitalmenu.factories.c cVar = new in.swiggy.android.dodigitalmenu.factories.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mndutils.interfaces.p) h2Var.f39698d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) h2Var.f39699e.get(), (in.swiggy.android.dodigitalmenu.tooltip.b) e2Var.r.get(), (dagger.b) h2Var.f39703i.f27364a, (dagger.b) h2Var.f39704j.f27364a);
                w1 w1Var3 = h2Var.f39696a;
                cVar.f45905h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                cVar.f45906i = (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get();
                return cVar;
            case 2:
                return new in.swiggy.android.discovery.navigation.b();
            case 3:
                return "DoDigitalMenuSearch";
            case 4:
                return new in.swiggy.android.dodineoutwidgets.viewmodels.offers.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) h2Var.f39696a.N.get(), 0));
            case 5:
                String str2 = (String) h2Var.f39699e.get();
                return n0.u(str2, str2);
            case 6:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) h2Var.f39698d.get());
            case 7:
                in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) h2Var.n.get();
                in.swiggy.android.menupage.factories.providers.a aVar = (in.swiggy.android.menupage.factories.providers.a) h2Var.f39706l.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) h2Var.f39707m.get();
                in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) h2Var.o.get();
                in.swiggy.android.listingkit.interfaces.e eVar3 = (in.swiggy.android.listingkit.interfaces.e) h2Var.p.get();
                dagger.b bVar2 = (dagger.b) h2Var.q.f27364a;
                dagger.b bVar3 = (dagger.b) h2Var.r.f27364a;
                dagger.b bVar4 = (dagger.b) h2Var.s.f27364a;
                dagger.b bVar5 = (dagger.b) h2Var.u.f27364a;
                dagger.b bVar6 = (dagger.b) h2Var.x.f27364a;
                io.reactivex.internal.disposables.a aVar2 = (io.reactivex.internal.disposables.a) h2Var.y.get();
                dagger.b bVar7 = (dagger.b) h2Var.A.f27364a;
                dagger.b bVar8 = (dagger.b) h2Var.B.f27364a;
                dagger.b bVar9 = (dagger.b) h2Var.L.f27364a;
                dagger.b bVar10 = (dagger.b) h2Var.O.f27364a;
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) h2Var.b.E.get();
                w1 w1Var4 = h2Var.f39696a;
                in.swiggy.android.viewmodelfactories.c cVar3 = new in.swiggy.android.viewmodelfactories.c(eVar2, eVar3, bVar2, bVar3, bVar4, bVar5, bVar6, aVar2, bVar7, bVar8, bVar9, bVar10, iCartServiceProvider, (IFeatureFlags) w1Var4.f40463h.get());
                dagger.internal.b.a(w1Var4.l3);
                return new in.swiggy.android.menupage.factories.h(eVar, aVar, cVar2, h1Var, cVar3, (in.swiggy.android.feature.listing.factories.c) h2Var.a3.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) h2Var.b3.f27364a, (dagger.b) h2Var.c3.f27364a, (dagger.b) h2Var.d3.f27364a, (dagger.b) h2Var.e3.f27364a, (dagger.b) h2Var.f3.f27364a);
            case 8:
                return new l7((String) h2Var.f39699e.get(), (in.swiggy.android.menupage.factories.providers.a) h2Var.f39706l.get(), (in.swiggy.android.menucommons.datamodel.h1) h2Var.f39707m.get());
            case 9:
                String str3 = (String) h2Var.f39699e.get();
                str3.getClass();
                return new in.swiggy.android.menupage.factories.providers.a(str3);
            case 10:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 11:
                return new in.swiggy.android.commonapp.search.compose.result.l0(false);
            case 12:
                String str4 = (String) h2Var.f39699e.get();
                str4.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str4, null, "dish_view", 1);
            case 13:
            case 14:
            case 25:
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case 36:
            case 37:
            case 45:
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
            case 72:
                return null;
            case 15:
                return new io.reactivex.disposables.a();
            case 16:
                return new in.swiggy.android.dish.impl.a();
            case 17:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 18:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(h2Var.E), dagger.internal.b.a(h2Var.F), dagger.internal.b.a(h2Var.G), dagger.internal.b.a(h2Var.H), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(h2Var.I), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 20:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 21:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 22:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 23:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 24:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 26:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return 0L;
            case 28:
                return new in.swiggy.android.dish.impl.c();
            case 29:
                dagger.internal.e eVar4 = h2Var.P;
                w1 w1Var5 = h2Var.f39696a;
                in.swiggy.android.feature.listing.factories.c cVar4 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar4.get(), (dagger.b) h2Var.U.f27364a, (dagger.b) h2Var.W.f27364a, (dagger.b) h2Var.X.f27364a, (dagger.b) h2Var.Y.f27364a, (String) h2Var.f39699e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) h2Var.f39702h.get(), (in.swiggy.android.mndutils.interfaces.p) h2Var.f39698d.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) h2Var.y.get(), (String) h2Var.Z.get(), (String) h2Var.c0.get(), (dagger.b) h2Var.C2.f27364a, (dagger.b) h2Var.D2.f27364a, (dagger.b) h2Var.E2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) h2Var.F2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) h2Var.A2.f27364a, (dagger.b) h2Var.B2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) h2Var.G2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) h2Var.H2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(h2Var.c(), (dagger.b) h2Var.I2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) h2Var.z2.get(), (in.swiggy.android.listingkit.interfaces.k) h2Var.f39702h.get(), (in.swiggy.android.gridsectionfactory.view.a) h2Var.S.get(), dagger.internal.b.a(w1Var5.E3), dagger.internal.b.a(w1Var5.La), (SharedPreferences) w1Var5.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) h2Var.J2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) h2Var.K2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) h2Var.L2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) h2Var.O2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) h2Var.P2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) h2Var.Q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (dagger.b) h2Var.R2.f27364a, (dagger.b) h2Var.S2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) h2Var.T2.f27364a, (dagger.b) h2Var.U2.f27364a)), dagger.internal.b.a(h2Var.V2), (dagger.b) h2Var.W2.f27364a, (dagger.b) h2Var.X2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) h2Var.Y2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.listingkit.utils.f(h2Var.d()));
                cVar4.W = (in.swiggy.android.apputils.d0) w1Var5.l3.get();
                return cVar4;
            case 30:
                return new in.swiggy.android.mxn.analytics.c((String) h2Var.f39699e.get());
            case 31:
                io.reactivex.processors.b bVar11 = (io.reactivex.processors.b) h2Var.Q.get();
                bVar11.getClass();
                return bVar11;
            case 32:
                return new io.reactivex.processors.c();
            case 33:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) h2Var.S.get());
            case 34:
                h2Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(16);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA2.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA2.a());
            case 38:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 39:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 40:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 42:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 43:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 44:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) h2Var.f39699e.get(), dagger.internal.b.a(h2Var.f39696a.N), (String) h2Var.f39699e.get());
            case 46:
                return new in.swiggy.android.menu.impl.a();
            case 47:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) h2Var.e());
            case 49:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 50:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 51:
                h2Var.getClass();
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
            case 52:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) h2Var.c1.f27364a, (io.reactivex.internal.disposables.a) h2Var.y.get());
                dVar.f74521e = h2Var.c();
                dVar.f74522f = (in.swiggy.android.dish.impl.a) h2Var.z.get();
                w1 w1Var6 = h2Var.f39696a;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var6.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var6.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var6.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) h2Var.w.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) h2Var.K.get();
                return dVar;
            case 53:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var.r2.get();
                aVar3.getClass();
                bVar12.b = aVar3;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar13 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var.r2.get();
                aVar4.getClass();
                bVar13.b = aVar4;
                return ImmutableMap.l(rxWidgetType, bVar12, rxWidgetType2, bVar13);
            case 54:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar5 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar6 = (in.swiggy.android.cartkit.interfaces.a) e2Var.F.get();
                dagger.internal.e eVar5 = h2Var.f39702h;
                w1 w1Var7 = h2Var.f39696a;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar5, jVar, iVar, aVar5, aVar6, (in.swiggy.android.listingkit.interfaces.k) eVar5.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var7.f40463h.get()), (ICartServiceProvider) e2Var.E.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) h2Var.t.get(), (in.swiggy.android.dishkit.interfaces.a) h2Var.w.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) h2Var.y.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) h2Var.K.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 55:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var.r2.get();
                aVar8.getClass();
                aVar7.b = aVar8;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var.r2.get();
                aVar10.getClass();
                aVar9.b = aVar10;
                return ImmutableMap.l(rxWidgetType3, aVar7, rxWidgetType4, aVar9);
            case 56:
                h2Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                h2 h2Var2 = h2Var.f39697c;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var2.r2.get();
                aVar11.getClass();
                cVar6.b = aVar11;
                n0VarA4.b(obj, cVar6);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var2.r2.get();
                aVar12.getClass();
                cVar7.b = aVar12;
                n0VarA4.b(obj2, cVar7);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var2.r2.get();
                aVar13.getClass();
                cVar8.b = aVar13;
                n0VarA4.b(obj3, cVar8);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var2.r2.get();
                aVar14.getClass();
                cVar9.b = aVar14;
                n0VarA4.b(obj4, cVar9);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var2.r2.get();
                aVar15.getClass();
                cVar10.b = aVar15;
                n0VarA4.b(obj5, cVar10);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) h2Var2.r2.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i3));
            case 57:
                h2Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 58:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar16 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var8 = h2Var.f39696a;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar16, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var8.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), h2Var.y2, (IFeatureFlags) w1Var8.f40463h.get(), dagger.internal.b.a(w1Var8.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var8.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var8.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var8.Y.get(), h2Var.K, w1Var8.P0(), (in.swiggy.android.analytics.impl.a) w1Var8.Q.get(), w1Var8.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get(), dagger.internal.b.a(w1Var8.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) h2Var.k2.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var8.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get(), w1Var8.n0(), w1Var8.H(), w1Var8.J0(), (in.swiggy.android.imCart.u) w1Var8.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) h2Var.f39702h.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var8.y9.get(), w1Var8.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.apputils.c0) w1Var8.s3.get()));
            case 59:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) h2Var.f39702h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) h2Var.y.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.listingkit.utils.f(h2Var.d());
            case 61:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 62:
                return new MutableLiveData();
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 64:
                return l0.a();
            case 65:
                w1 w1Var9 = h2Var.f39696a;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
            case 66:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) h2Var.f39702h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 67:
                in.swiggy.android.viewmodelfactories.c cVar11 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) h2Var.o.get(), (in.swiggy.android.listingkit.interfaces.e) h2Var.p.get(), (dagger.b) h2Var.q.f27364a, (dagger.b) h2Var.r.f27364a, (dagger.b) h2Var.s.f27364a, (dagger.b) h2Var.u.f27364a, (dagger.b) h2Var.x.f27364a, (io.reactivex.internal.disposables.a) h2Var.y.get(), (dagger.b) h2Var.A.f27364a, (dagger.b) h2Var.B.f27364a, (dagger.b) h2Var.L.f27364a, (dagger.b) h2Var.O.f27364a, (ICartServiceProvider) e2Var.E.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(h2Var.f39696a.l3);
                return cVar11;
            case 68:
                return new in.swiggy.android.menupage.factories.e((in.swiggy.android.listingkit.interfaces.e) h2Var.n.get(), (dagger.b) h2Var.c3.f27364a, (in.swiggy.android.menucommons.datamodel.h1) h2Var.f39707m.get(), (dagger.b) h2Var.m3.f27364a, (dagger.b) h2Var.p3.f27364a, (dagger.b) h2Var.q3.f27364a, (dagger.b) h2Var.r3.f27364a, (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) h2Var.s3.get(), (io.reactivex.internal.disposables.a) h2Var.y.get(), (FlowContext) h2Var.t3.get());
            case 69:
                return new in.swiggy.android.discovery.scheduler.a();
            case 71:
                return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 73:
                return new in.swiggy.android.commonapp.search.compose.result.l0((String) h2Var.f39699e.get(), 4, (String) h2Var.x3.get(), (Map) h2Var.w3.get());
            case 74:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "DINEOUT_DIGITAL_MENU_NATIVE"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case 75:
                return "";
            default:
                defpackage.e.d(i5);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object k() {
        l2 l2Var = (l2) this.f40046c;
        m2 m2Var = (m2) this.f40048e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                String str = (String) m2Var.f39965e.get();
                w1 w1Var2 = m2Var.b;
                in.swiggy.android.doeventdetail.viewmodels.b bVar = new in.swiggy.android.doeventdetail.viewmodels.b(str, new in.swiggy.android.doeventdetail.usecases.a((in.swiggy.android.mvvm.services.k) w1Var2.r.get(), new androidx.camera.camera2.internal.f2((in.swiggy.android.doeventdetail.api.a) m2Var.f39966f.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) m2Var.f39967g.get()), (in.swiggy.android.tejas.api.c) m2Var.f39968h.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, i3))));
                m2.a(m2Var, bVar);
                return bVar;
            case 1:
                return "DO-Event-Detail";
            case 2:
                return (in.swiggy.android.doeventdetail.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), in.swiggy.android.doeventdetail.api.a.class);
            case 3:
                return i9.j((fa) w1Var.r8.get());
            case 4:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 5:
                return new io.reactivex.processors.c();
            case 6:
                return new io.reactivex.disposables.a();
            case 7:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) m2Var.I.get(), (in.swiggy.android.viewmodelfactoryutils.e) m2Var.h3.get()), ImmutableMap.k(), w1Var.t(), (String) m2Var.f39965e.get());
            case 8:
                in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) m2Var.o.get();
                String str2 = (String) m2Var.f39973m.get();
                String str3 = (String) m2Var.f39965e.get();
                dagger.b bVar2 = (dagger.b) m2Var.t.f27364a;
                dagger.b bVar3 = (dagger.b) m2Var.u.f27364a;
                dagger.b bVar4 = (dagger.b) m2Var.v.f27364a;
                dagger.b bVar5 = (dagger.b) m2Var.w.f27364a;
                dagger.b bVar6 = (dagger.b) m2Var.x.f27364a;
                dagger.b bVar7 = (dagger.b) m2Var.y.f27364a;
                dagger.b bVar8 = (dagger.b) m2Var.z.f27364a;
                dagger.b bVar9 = (dagger.b) m2Var.A.f27364a;
                dagger.b bVar10 = (dagger.b) m2Var.B.f27364a;
                dagger.b bVar11 = (dagger.b) m2Var.C.f27364a;
                dagger.b bVar12 = (dagger.b) m2Var.D.f27364a;
                dagger.b bVar13 = (dagger.b) m2Var.E.f27364a;
                dagger.b bVar14 = (dagger.b) m2Var.F.f27364a;
                if (m2Var.G.get() != null) {
                    defpackage.e.c();
                    return null;
                }
                in.swiggy.android.dorestaurantdetail.factories.a aVar = new in.swiggy.android.dorestaurantdetail.factories.a(eVar, str2, str3, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, (dagger.b) m2Var.H.f27364a);
                w1 w1Var3 = m2Var.b;
                aVar.r = (IFeatureFlags) w1Var3.f40463h.get();
                aVar.s = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                aVar.t = (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get();
                aVar.u = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                aVar.v = (in.swiggy.android.mndutils.interfaces.p) m2Var.q.get();
                aVar.w = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                return aVar;
            case 9:
                return new in.swiggy.android.dodineoutwidgets.analytics.a((String) m2Var.f39965e.get(), (String) m2Var.f39973m.get(), (String) m2Var.n.get(), (Map) m2Var.f39972l.get());
            case 10:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "DO-Event-Detail"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case 11:
                EventsDetailFragment eventsDetailFragment = m2Var.f39962a;
                eventsDetailFragment.getClass();
                String str4 = ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).C0;
                com.facebook.appevents.internal.e.i(str4);
                return str4;
            case 12:
                EventsDetailFragment eventsDetailFragment2 = m2Var.f39962a;
                eventsDetailFragment2.getClass();
                String str5 = ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment2.u1()).e1;
                com.facebook.appevents.internal.e.i(str5);
                return str5;
            case 13:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 14:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) m2Var.q.get());
            case 15:
                return new in.swiggy.android.discovery.navigation.b();
            case 16:
                return new in.swiggy.android.discovery.services.d((String) m2Var.f39965e.get());
            case 17:
                return new in.swiggy.android.dodineoutwidgets.viewmodels.offers.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) m2Var.b.N.get(), 0));
            case 18:
                return new in.swiggy.android.dogallery.viewmodels.menu.c((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) m2Var.b.N.get(), 0));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.dovoucher.utils.b();
            case 20:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 28:
            case 29:
            case 30:
            case 31:
            case 43:
            case 45:
            case 46:
            case 53:
            case 73:
            case 87:
            case 92:
                return null;
            case 21:
                dagger.internal.e eVar2 = m2Var.J;
                w1 w1Var4 = m2Var.b;
                in.swiggy.android.feature.listing.factories.c cVar = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar2.get(), (dagger.b) m2Var.P.f27364a, (dagger.b) m2Var.S.f27364a, (dagger.b) m2Var.T.f27364a, (dagger.b) m2Var.U.f27364a, (String) m2Var.f39965e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.mndutils.interfaces.p) m2Var.q.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) m2Var.f39971k.get(), (String) m2Var.V.get(), (String) m2Var.W.get(), (dagger.b) m2Var.I2.f27364a, (dagger.b) m2Var.J2.f27364a, (dagger.b) m2Var.M2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) m2Var.N2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) m2Var.G2.f27364a, (dagger.b) m2Var.H2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) m2Var.O2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) m2Var.P2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(m2Var.b(), (dagger.b) m2Var.Q2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), (in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.gridsectionfactory.view.a) m2Var.L.get(), dagger.internal.b.a(w1Var4.E3), dagger.internal.b.a(w1Var4.La), (SharedPreferences) w1Var4.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) m2Var.R2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) m2Var.S2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) m2Var.T2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) m2Var.W2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) m2Var.X2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) m2Var.Y2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (dagger.b) m2Var.Z2.f27364a, (dagger.b) m2Var.a3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) m2Var.b3.f27364a, (dagger.b) m2Var.c3.f27364a)), dagger.internal.b.a(m2Var.d3), (dagger.b) m2Var.e3.f27364a, (dagger.b) m2Var.f3.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) m2Var.g3.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.listingkit.utils.f(m2Var.d()));
                cVar.W = (in.swiggy.android.apputils.d0) w1Var4.l3.get();
                return cVar;
            case 22:
                return new in.swiggy.android.mxn.analytics.c((String) m2Var.f39965e.get());
            case 23:
                io.reactivex.processors.b bVar15 = (io.reactivex.processors.b) m2Var.f39970j.get();
                bVar15.getClass();
                return bVar15;
            case 24:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) m2Var.L.get());
            case 25:
                m2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 26:
                return Boolean.FALSE;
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
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) m2Var.f39965e.get(), dagger.internal.b.a(m2Var.b.N), (String) m2Var.f39965e.get());
            case 47:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                m2Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar2 = new in.swiggy.android.dovoucher.factory.a(0);
                aVar2.b = (dagger.b) m2Var.o2.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar2);
                bVarN.f73057c = (dagger.b) m2Var.v2.f27364a;
                w1 w1Var5 = m2Var.b;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar16 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get());
                bVar16.f72382c = (dagger.b) m2Var.w2.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA2, GridMealsSection.class, bVar16);
                aVarV.b = (dagger.b) m2Var.y2.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) m2Var.z2.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) m2Var.B2.f27364a;
                aVarA.b = (dagger.b) m2Var.C2.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var5.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var5.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) m2Var.D2.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var5), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), da.c(w1Var5)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), 0));
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), m2Var.d()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), w1Var5.n0(), dagger.internal.b.a(w1Var5.Y), (in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), m2Var.d()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var5.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), (in.swiggy.android.instamart.repository.d) w1Var5.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(m2Var.b(), da.c(w1Var5), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m2Var.F2.get(), (dagger.b) m2Var.c1.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA2.a());
            case 49:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 50:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 51:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 52:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 54:
                m2Var.getClass();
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
            case 55:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) m2Var.c1.f27364a, (io.reactivex.internal.disposables.a) m2Var.f39971k.get());
                dVar.f74521e = m2Var.b();
                dVar.f74522f = (in.swiggy.android.dish.impl.a) m2Var.d2.get();
                w1 w1Var6 = m2Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var6.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var6.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var6.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) m2Var.e2.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) m2Var.O.get();
                return dVar;
            case 56:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar17 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var.x2.get();
                aVar3.getClass();
                bVar17.b = aVar3;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar18 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var.x2.get();
                aVar4.getClass();
                bVar18.b = aVar4;
                return ImmutableMap.l(rxWidgetType, bVar17, rxWidgetType2, bVar18);
            case 57:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar3 = m2Var.u2;
                w1 w1Var7 = m2Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar2, jVar, iVar, aVar5, (in.swiggy.android.cartkit.interfaces.a) eVar3.get(), (in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var7.f40463h.get()), (ICartServiceProvider) l2Var.f39869c.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) m2Var.Q.get(), (in.swiggy.android.dishkit.interfaces.a) m2Var.e2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) m2Var.f39971k.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) m2Var.O.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 58:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var.x2.get();
                aVar7.getClass();
                aVar6.b = aVar7;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var.x2.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                return ImmutableMap.l(rxWidgetType3, aVar6, rxWidgetType4, aVar8);
            case 59:
                m2Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                m2 m2Var2 = m2Var.f39964d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var2.x2.get();
                aVar10.getClass();
                cVar3.b = aVar10;
                n0VarA4.b(obj, cVar3);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var2.x2.get();
                aVar11.getClass();
                cVar4.b = aVar11;
                n0VarA4.b(obj2, cVar4);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var2.x2.get();
                aVar12.getClass();
                cVar5.b = aVar12;
                n0VarA4.b(obj3, cVar5);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var2.x2.get();
                aVar13.getClass();
                cVar6.b = aVar13;
                n0VarA4.b(obj4, cVar6);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var2.x2.get();
                aVar14.getClass();
                cVar7.b = aVar14;
                n0VarA4.b(obj5, cVar7);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) m2Var2.x2.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                m2Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 61:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar15 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                w1 w1Var8 = m2Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar15, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var8.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), m2Var.E2, (IFeatureFlags) w1Var8.f40463h.get(), dagger.internal.b.a(w1Var8.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var8.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var8.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var8.Y.get(), m2Var.O, w1Var8.P0(), (in.swiggy.android.analytics.impl.a) w1Var8.Q.get(), w1Var8.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get(), dagger.internal.b.a(w1Var8.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) m2Var.l2.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var8.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get(), w1Var8.n0(), w1Var8.H(), w1Var8.J0(), (in.swiggy.android.imCart.u) w1Var8.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var8.y9.get(), w1Var8.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.apputils.c0) w1Var8.s3.get()));
            case 62:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) m2Var.f39971k.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.listingkit.utils.f(m2Var.d());
            case 64:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 65:
                return new MutableLiveData();
            case 66:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 67:
                return l0.a();
            case 68:
                w1 w1Var9 = m2Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
            case 69:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m2Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                String str6 = (String) m2Var.f39965e.get();
                Map mapE = m2Var.e();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                str6.getClass();
                mapE.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str6, mapE, bVarT);
            case 71:
                return new MutableLiveData();
            case 72:
                BusinessLine businessLine = BusinessLine.Events;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 74:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar19 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) m2Var.u3.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                m2Var.c(bVar19);
                return bVar19;
            case 75:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) m2Var.g3.f27364a));
            case 76:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) m2Var.r3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 77:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar4 = m2Var.p3;
                w1 w1Var10 = m2Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar4.get(), (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), (in.swiggy.android.tejas.api.c) m2Var.q3.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i2), (IFeatureFlags) w1Var.f40463h.get());
            case 78:
                return da.b((fa) w1Var.r8.get());
            case 79:
                return i9.h((fa) w1Var.r8.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) m2Var.r3.get());
            case 81:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 82:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 83:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 84:
                return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) m2Var.l3.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) m2Var.x3.get(), ((Boolean) m2Var.y3.get()).booleanValue(), (Boolean) m2Var.z3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) m2Var.A3.get());
            case 85:
                DiscoveryType discoveryType = DiscoveryType.INVALID;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 86:
                EventsDetailFragment eventsDetailFragment3 = m2Var.f39962a;
                eventsDetailFragment3.getClass();
                return Boolean.valueOf(eventsDetailFragment3.getActivity() instanceof HomeActivity);
            case 88:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 89:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m2Var.r3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 90:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) m2Var.M.get());
            case 91:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            case 93:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(m2Var.L), dagger.internal.b.a(m2Var.K3));
            case 94:
                m2Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 95:
                return new in.swiggy.android.dinersone.navigation.d(new in.swiggy.android.analytics.gtm.b(6), (in.swiggy.android.discovery.services.a) m2Var.N3.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (in.swiggy.android.navigation.a) l2Var.o.get());
            case 96:
                in.swiggy.android.feature.web.a aVar16 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                EventsDetailFragment eventsDetailFragment4 = m2Var.f39962a;
                in.swiggy.android.deeplink.c cVar8 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar17 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar16.getClass();
                eventsDetailFragment4.getClass();
                cVar8.getClass();
                sharedPreferences.getClass();
                aVar17.getClass();
                return new in.swiggy.android.discovery.services.a(aVar16, eventsDetailFragment4, cVar8, sharedPreferences, "", aVar17);
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    private final Object l() {
        l lVar = (l) this.f40046c;
        w wVar = (w) this.f40048e;
        int i2 = this.f40047d;
        if (i2 != 0) {
            int i3 = 2;
            w1 w1Var = this.b;
            if (i2 == 1) {
                return new x1(w1Var, lVar, wVar, i3);
            }
            if (i2 == 2) {
                in.swiggy.android.print.o oVar = new in.swiggy.android.print.o((in.swiggy.android.tejas.print.a) w1Var.h9.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                oVar.f62341i = (in.swiggy.android.feature.print.b) wVar.f40448c.get();
                return oVar;
            }
            if (i2 != 3) {
                defpackage.e.d(i2);
                return null;
            }
            FileUploadBottomSheetFragment fileUploadBottomSheetFragment = (FileUploadBottomSheetFragment) wVar.f40449d;
            in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) lVar.f39853h.get();
            in.swiggy.android.instamart.repository.k kVar2 = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
            fileUploadBottomSheetFragment.getClass();
            kVar.getClass();
            kVar2.getClass();
            aVar.getClass();
            bVar.getClass();
            return new in.swiggy.android.feature.print.b(fileUploadBottomSheetFragment, kVar, kVar2, aVar, null, bVar);
        }
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(87);
        w1 w1Var2 = wVar.b;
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
        l lVar2 = (l) wVar.f40450e;
        n0VarA.b(FileUploadBottomSheetFragment.class, (q4) lVar2.f39851f);
        n0VarA.b(DocumentUploadStatusBottomSheetFragment.class, (q4) lVar2.f39852g);
        n0VarA.b(in.swiggy.android.print.o.class, (o0) wVar.f40451f);
        return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
    }

    private final Object m() {
        int i2 = this.f40047d;
        int i3 = i2 / 100;
        if (i3 == 0) {
            return B();
        }
        if (i3 != 1) {
            defpackage.e.d(i2);
            return null;
        }
        m3 m3Var = (m3) this.f40046c;
        p2 p2Var = (p2) this.f40048e;
        w1 w1Var = this.b;
        switch (i2) {
            case 100:
                return null;
            case 101:
                in.swiggy.android.tejas.feature.discovery.food.b bVar = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) m3Var.h2.get(), (Map) m3Var.Q2.get());
                bVar.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) p2Var.b.J9.get();
                return bVar;
            case 102:
                w1 w1Var2 = p2Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var2.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                return new io.reactivex.disposables.a();
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                return new in.swiggy.android.apputils.l((SharedPreferences) w1Var.f40459d.get());
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                return new in.swiggy.android.smart_filters.localsearch.c((in.swiggy.android.smart_filters.localsearch.b) p2Var.V4.get(), (in.swiggy.android.smart_filters.g) p2Var.W4.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 109:
                return new in.swiggy.android.smart_filters.localsearch.b(dagger.internal.b.a(w1Var.r));
            case 110:
                in.swiggy.android.smart_filters.g gVar = new in.swiggy.android.smart_filters.g();
                gVar.f64446a = (in.swiggy.android.analytics.interfaces.a) p2Var.b.N.get();
                return gVar;
            case 111:
                w1 w1Var3 = p2Var.b;
                return new in.swiggy.android.smart_filters.j(new in.swiggy.android.smart_filters.repository.a((in.swiggy.android.smart_filters.api.a) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var3.Z2.get(), in.swiggy.android.smart_filters.api.a.class), (in.swiggy.koordinates.compass.core.b) w1Var3.v.get(), (in.swiggy.android.tejas.commons.transformers.c) p2Var.Y4.get(), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get()), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.smart_filters.g) p2Var.W4.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (Application) w1Var.f40460e.f27364a, (IFeatureFlags) w1Var.f40463h.get());
            case 112:
                fa faVar = (fa) w1Var.r8.get();
                faVar.getClass();
                return ((o6) faVar).H();
            case 113:
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar = (in.swiggy.android.discovery.contextualtrigger.triggers.d) m3Var.B3.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.f fVar = (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get();
                in.swiggy.android.overlay.handler.b bVar2 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.c cVar = (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.g gVar2 = (in.swiggy.android.discovery.contextualtrigger.triggers.g) p2Var.a5.get();
                in.swiggy.android.commonapp.navigator.d dVar2 = new in.swiggy.android.commonapp.navigator.d(27);
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                dVar.getClass();
                fVar.getClass();
                bVar2.getClass();
                cVar.getClass();
                gVar2.getClass();
                cVar2.getClass();
                return new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar, fVar, bVar2, cVar, gVar2, dVar2, cVar2, ContextualTriggerScreen.FOOD, null);
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                bVar3.getClass();
                return new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar3);
            case 115:
                in.swiggy.android.discovery.backToTop.b bVar4 = (in.swiggy.android.discovery.backToTop.b) m3Var.C3.get();
                in.swiggy.android.discovery.backToTop.a aVar = (in.swiggy.android.discovery.backToTop.a) p2Var.c5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                w1 w1Var4 = p2Var.b;
                return new in.swiggy.android.discovery.backToTop.c(bVar4, aVar, cVar3, kVar, new androidx.appcompat.app.t0((in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var4.v.get()), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 116:
                return new in.swiggy.android.discovery.backToTop.a((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 117:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) p2Var.k5.get(), (in.swiggy.android.mndutils.interfaces.r) p2Var.g5.get());
            case 118:
                Fragment fragment = (Fragment) p2Var.f5.get();
                dagger.a aVarA = dagger.internal.b.a(p2Var.g5);
                w1 w1Var5 = p2Var.b;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var5.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var5.H3);
                dagger.a aVarA4 = dagger.internal.b.a(p2Var.h5);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var5.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var5.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var5.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var5.Y);
                m3 m3Var2 = p2Var.f40113c;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(m3Var2.y2), (in.swiggy.android.apputils.c0) w1Var5.s3.get(), dagger.internal.b.a(w1Var5.Ga));
                oVar.f42419l = dagger.internal.b.a(p2Var.i5);
                oVar.f42420m = dagger.internal.b.a(w1Var5.j3);
                oVar.n = dagger.internal.b.a(w1Var5.T1);
                oVar.o = dagger.internal.b.a(w1Var5.N);
                oVar.p = dagger.internal.b.a(w1Var5.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var5.r);
                oVar.s = Optional.of(m3Var2.c());
                Optional.of(w1Var5.I0());
                oVar.t = dagger.internal.b.a(w1Var5.f40459d);
                oVar.u = (dagger.b) m3Var2.a4.f27364a;
                oVar.v = (MutableLiveData) p2Var.X.get();
                oVar.w = dagger.internal.b.a(w1Var5.f40463h);
                dagger.internal.b.a(w1Var5.f40465j);
                oVar.x = dagger.internal.b.a(w1Var5.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var5.Z.get();
                dagger.internal.b.a(w1Var5.v);
                oVar.z = dagger.internal.b.a(w1Var5.db);
                oVar.C = dagger.internal.b.a(p2Var.j5);
                oVar.D = dagger.internal.b.a(w1Var5.O7);
                return oVar;
            case 119:
                FoodDiscoveryFragment foodDiscoveryFragment = p2Var.f40112a;
                foodDiscoveryFragment.getClass();
                return foodDiscoveryFragment;
            case 120:
                in.swiggy.android.food.services.a aVar2 = new in.swiggy.android.food.services.a(p2Var.f40112a);
                w1 w1Var6 = p2Var.b;
                aVar2.b = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                aVar2.f51071c = Optional.of(w1Var6.q0());
                aVar2.f51072d = (dagger.b) w1Var6.N7.f27364a;
                return aVar2;
            case 121:
                in.swiggy.android.feature.header.location.b bVar5 = new in.swiggy.android.feature.header.location.b((Fragment) p2Var.f5.get());
                w1 w1Var7 = p2Var.b;
                bVar5.b = (in.swiggy.android.navigation.a) p2Var.f40113c.L3.get();
                bVar5.f48932c = dagger.internal.b.a(w1Var7.f40463h);
                return bVar5;
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                FoodDiscoveryFragment foodDiscoveryFragment2 = p2Var.f40112a;
                in.swiggy.koordinates.compass.core.b bVar6 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                foodDiscoveryFragment2.getClass();
                bVar6.getClass();
                locationManager.getClass();
                aVar3.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(foodDiscoveryFragment2, bVar6, locationManager, aVar3);
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                FoodDiscoveryFragment foodDiscoveryFragment3 = p2Var.f40112a;
                foodDiscoveryFragment3.getClass();
                return new in.swiggy.android.clusterwidget.themedCluster.a(foodDiscoveryFragment3);
            case 124:
                in.swiggy.android.feature.web.a aVar4 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                FoodDiscoveryFragment foodDiscoveryFragment4 = p2Var.f40112a;
                in.swiggy.android.deeplink.c cVar4 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar5 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar4.getClass();
                foodDiscoveryFragment4.getClass();
                cVar4.getClass();
                sharedPreferences.getClass();
                aVar5.getClass();
                return new in.swiggy.android.discovery.services.a(aVar4, foodDiscoveryFragment4, cVar4, sharedPreferences, "FoodDiscoveryFragment", aVar5);
            case 125:
                return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
            case 126:
                w1 w1Var8 = p2Var.b;
                return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.u(in.swiggy.android.tejas.dinersone.feature.dineout.a.h((in.swiggy.android.repositories.interfaces.a) w1Var8.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.m(), in.swiggy.android.widget.grid.rxcards.view.di.a.g(), in.swiggy.android.tejas.feature.trackv3.b.f(), in.swiggy.android.tejas.feature.trackv3.b.m(), in.swiggy.android.tejas.feature.trackv3.b.g(), in.swiggy.android.widget.grid.rxcards.view.di.a.h(), in.swiggy.android.tejas.feature.trackv3.b.c(), in.swiggy.android.widget.grid.rxcards.view.di.a.c(), in.swiggy.android.tejas.dinersone.feature.dineout.a.d(), in.swiggy.android.widget.grid.rxcards.view.di.a.p(), in.swiggy.android.tejas.feature.trackv3.b.r(), in.swiggy.android.widget.grid.rxcards.view.di.a.o(), in.swiggy.android.widget.grid.rxcards.view.di.a.d(), in.swiggy.android.widget.list.unserviceable.restaurant.di.a.a(), in.swiggy.android.tejas.feature.trackv3.b.i(), in.swiggy.android.widget.grid.rxcards.view.di.a.k(), in.swiggy.android.tejas.feature.trackv3.b.h((in.swiggy.android.repositories.interfaces.a) w1Var8.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.j(), in.swiggy.android.widget.grid.rxcards.view.di.a.i(), in.swiggy.android.tejas.feature.trackv3.b.j(), in.swiggy.android.feature.suggester.fragment.a.c())), m3Var.b(), (IFeatureFlags) w1Var.f40463h.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object n() {
        j1 j1Var = (j1) this.f40046c;
        s2 s2Var = (s2) this.f40048e;
        int i2 = 3;
        int i3 = 0;
        Object[] objArr = 0;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                dagger.internal.e eVar = s2Var.f40263e;
                w1 w1Var2 = s2Var.f40261c;
                InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = (InstamartDiscoveryLandingEntity) eVar.get();
                in.swiggy.android.instamart.discovery.landing.compose.screen.api.a aVar = (in.swiggy.android.instamart.discovery.landing.compose.screen.api.a) s2Var.f40268j.get();
                in.swiggy.android.commonapp.navigator.e eVar2 = new in.swiggy.android.commonapp.navigator.e(23);
                in.swiggy.android.imCart.utils.b bVar = (in.swiggy.android.imCart.utils.b) s2Var.f40269k.get();
                in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                bVar.getClass();
                bVar2.getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                aVar2.f73254a = bVar;
                aVar2.b = bVar2;
                com.google.android.gms.dynamic.d dVar = new com.google.android.gms.dynamic.d(eVar2, aVar2);
                in.swiggy.android.dochatbot.databinding.b bVar3 = new in.swiggy.android.dochatbot.databinding.b(s2Var.e());
                in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) w1Var2.E3.get();
                in.swiggy.android.dochatbot.databinding.b bVar4 = new in.swiggy.android.dochatbot.databinding.b(new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a((in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get()), 4);
                in.swiggy.android.imCart.y yVar2 = (in.swiggy.android.imCart.y) w1Var2.E3.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                yVar2.getClass();
                aVar3.getClass();
                androidx.navigation.i iVar = new androidx.navigation.i();
                iVar.f10993c = yVar2;
                iVar.f10994d = aVar3;
                iVar.f10992a = true;
                return new in.swiggy.android.instamart.discovery.landing.compose.screen.g2(instamartDiscoveryLandingEntity, aVar, dVar, bVar3, new in.swiggy.android.imCart.crouton.compose.h(yVar, bVar4, iVar, new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a((in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get())), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), new androidx.appcompat.widget.h3((InstamartDiscoveryLandingEntity) s2Var.f40263e.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), k9.u(w1Var2.f40457a), (IFeatureFlags) w1Var2.f40463h.get()), s2Var.c(), new in.swiggy.android.instamart.discovery.landing.compose.screen.g0((InstamartDiscoveryLandingEntity) s2Var.f40263e.get(), s2Var.c(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.imCart.y) w1Var2.E3.get(), (IFeatureFlags) w1Var2.f40463h.get()), new in.swiggy.android.track.views.c((SharedPreferences) w1Var2.f40459d.get(), (IFeatureFlags) w1Var2.f40463h.get()), new in.swiggy.android.instamart.discovery.landing.compose.screen.f1((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var2.Aa.get()), (in.swiggy.android.widget.compose.kit.b2) s2Var.f40270l.get(), s2Var.e(), dagger.internal.b.a(s2Var.f40271m), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.commonapp_kit.feature.header.location.a) s2Var.C.get(), (in.swiggy.android.imCart.utils.b) s2Var.f40269k.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (dagger.b) s2Var.D.f27364a, (in.swiggy.android.listingkit.interfaces.k) s2Var.n.get(), (in.swiggy.android.instamart.discovery.landing.a) s2Var.E.get(), (IFeatureFlags) w1Var.f40463h.get(), new in.swiggy.android.instamart.crosssell.core.g(new androidx.camera.core.imagecapture.k(w1Var2.G(), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) s2Var.f40264f.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) s2Var.f40265g.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3)), (in.swiggy.android.imCart.y) w1Var2.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), (in.swiggy.android.widget.im.cross.sell.compose.factory.b) s2Var.F.get(), (in.swiggy.android.widget.im.cross.sell.compose.factory.g) s2Var.G.get(), (in.swiggy.android.widget.im.cross.sell.compose.factory.m) s2Var.H.get()), new in.swiggy.android.widget.im.cross.sell.compose.factory.k((in.swiggy.android.widget.im.cross.sell.compose.factory.g) s2Var.G.get()));
            case 1:
                InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute = s2Var.f40260a;
                instamartDiscoveryLandingRoute.getClass();
                InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity2 = instamartDiscoveryLandingRoute.f33951a;
                com.facebook.appevents.internal.e.i(instamartDiscoveryLandingEntity2);
                return instamartDiscoveryLandingEntity2;
            case 2:
                return new in.swiggy.android.instamart.discovery.landing.compose.screen.api.a((in.swiggy.android.instamart.repository.e) s2Var.f40266h.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.b) s2Var.f40267i.get());
            case 3:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar3 = s2Var.f40264f;
                w1 w1Var3 = s2Var.f40261c;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), (in.swiggy.android.tejas.api.c) s2Var.f40265g.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(objArr == true ? 1 : 0, i2), (IFeatureFlags) w1Var.f40463h.get());
            case 4:
                return da.b((fa) w1Var.r8.get());
            case 5:
                return i9.h((fa) w1Var.r8.get());
            case 6:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 7:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 8:
                return new in.swiggy.android.widget.compose.kit.b2();
            case 9:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) s2Var.n.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) s2Var.o.get());
            case 10:
                return i9.n((in.swiggy.android.mndutils.interfaces.p) s2Var.f40271m.get());
            case 11:
                return k9.r((in.swiggy.android.feature.web.a) w1Var.e1.get(), (AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), s2Var.b);
            case 12:
                return new io.reactivex.disposables.a();
            case 13:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 14:
                InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity3 = (InstamartDiscoveryLandingEntity) s2Var.f40263e.get();
                instamartDiscoveryLandingEntity3.getClass();
                String str = instamartDiscoveryLandingEntity3.f33945h;
                com.facebook.appevents.internal.e.i(str);
                return str;
            case 15:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 16:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 17:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 18:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.a((Context) w1Var.f40460e.f27364a);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.b(w1Var.M(), dagger.internal.b.a(w1Var.N));
            case 20:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 21:
                in.swiggy.android.mxn.analytics.c cVar = (in.swiggy.android.mxn.analytics.c) s2Var.y.get();
                cVar.getClass();
                return cVar;
            case 22:
                String str2 = (String) s2Var.r.get();
                str2.getClass();
                return new in.swiggy.android.mxn.analytics.c(str2);
            case 23:
                return new in.swiggy.android.widget.stacked.widget.compose.factory.a();
            case 24:
                return new in.swiggy.android.commonapp.search.compose.result.l0(1);
            case 25:
                return new in.swiggy.android.feature.header.location.a((AppCompatActivity) j1Var.f39790i.get());
            case 26:
                return new in.swiggy.android.instamart.discovery.landing.c((in.swiggy.android.repositories.listing.d) w1Var.G7.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.widget.im.cross.sell.compose.factory.b();
            case 28:
                return new in.swiggy.android.widget.im.cross.sell.compose.factory.g();
            case 29:
                return new in.swiggy.android.widget.im.cross.sell.compose.factory.m(s2Var.b(), s2Var.i());
            case 30:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 31:
                return new in.swiggy.android.widget.compose.factory.a(s2Var.h());
            case 32:
                return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
            case 33:
                return i9.s(s2Var.N);
            case 34:
                s2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(98);
                w1 w1Var4 = s2Var.f40261c;
                n0VarA.b(MultiVariantItemImageHalfCard.class, w1Var4.I3);
                n0VarA.b(ChatBubbleService.class, w1Var4.J3);
                n0VarA.b(ForgotPasswordOTPActivityV2.class, w1Var4.K3);
                n0VarA.b(LoginActivity.class, w1Var4.L3);
                n0VarA.b(AddressActivityV5.class, w1Var4.M3);
                n0VarA.b(SearchLocationActivityV3.class, w1Var4.N3);
                n0VarA.b(RequestAddressActivity.class, w1Var4.O3);
                n0VarA.b(AddressFormActivityV2.class, w1Var4.P3);
                n0VarA.b(OrderDetailsActivity.class, w1Var4.Q3);
                n0VarA.b(SignUpActivityV2.class, w1Var4.R3);
                n0VarA.b(SettingsActivity.class, w1Var4.S3);
                n0VarA.b(LoginLimitErrorActivity.class, w1Var4.T3);
                n0VarA.b(WebviewActivity.class, w1Var4.U3);
                n0VarA.b(MultiChatActivity.class, w1Var4.V3);
                n0VarA.b(DeepLinkActivity.class, w1Var4.W3);
                n0VarA.b(ForceUpdateActivity.class, w1Var4.X3);
                n0VarA.b(FullScreenVideoActivityV2.class, w1Var4.Y3);
                n0VarA.b(AccountContainerActivity.class, w1Var4.Z3);
                n0VarA.b(DynamicWidgetFragment.class, w1Var4.a4);
                n0VarA.b(IndividualItemsBottomSheet.class, w1Var4.b4);
                n0VarA.b(SystemCheckActivity.class, w1Var4.c4);
                n0VarA.b(SettingsUpdateActivity.class, w1Var4.d4);
                n0VarA.b(AddressActivityV2.class, w1Var4.e4);
                n0VarA.b(EditReceiverDetailsFragment.class, w1Var4.f4);
                n0VarA.b(PrintActivity.class, w1Var4.g4);
                n0VarA.b(PrintDocumentActivity.class, w1Var4.h4);
                n0VarA.b(RatingSampleHalfCardFragment.class, w1Var4.i4);
                n0VarA.b(LoginActivityV2.class, w1Var4.j4);
                n0VarA.b(SearchOnReorderActivity.class, w1Var4.k4);
                n0VarA.b(FiltersActivityV3.class, w1Var4.l4);
                n0VarA.b(ReelsActivity.class, w1Var4.m4);
                n0VarA.b(HomeActivity.class, w1Var4.n4);
                n0VarA.b(ViewCartLynxActivity.class, w1Var4.o4);
                n0VarA.b(TrackOrderActivity.class, w1Var4.p4);
                n0VarA.b(CombinedInventoryActivity.class, w1Var4.q4);
                n0VarA.b(DineoutScenesActivity.class, w1Var4.r4);
                n0VarA.b(InstamartRatingActivity.class, w1Var4.s4);
                n0VarA.b(RatingActivity.class, w1Var4.t4);
                n0VarA.b(DashActivity.class, w1Var4.u4);
                n0VarA.b(FullScreenVideoActivity.class, w1Var4.v4);
                n0VarA.b(FullScreenPortraitVideoActivity.class, w1Var4.w4);
                n0VarA.b(IMLauncherActivity.class, w1Var4.x4);
                n0VarA.b(LandingCollectionListingActivity.class, w1Var4.y4);
                n0VarA.b(CollectionActivity.class, w1Var4.z4);
                n0VarA.b(IrctcActivity.class, w1Var4.A4);
                n0VarA.b(LynxActivity.class, w1Var4.B4);
                n0VarA.b(LynxActivityTransparent.class, w1Var4.C4);
                n0VarA.b(SearchActivity.class, w1Var4.D4);
                n0VarA.b(SeoDeeplinkCoordinatorActivity.class, w1Var4.E4);
                n0VarA.b(InstamartProductDescriptionActivity.class, w1Var4.F4);
                n0VarA.b(MenuV2Activity.class, w1Var4.G4);
                n0VarA.b(SuggesterActivity.class, w1Var4.H4);
                n0VarA.b(FileStorageListingActivity.class, w1Var4.I4);
                n0VarA.b(ScratchCardsActivity.class, w1Var4.J4);
                n0VarA.b(UserPhoneNumberConsentActivity.class, w1Var4.K4);
                n0VarA.b(ThemeDropPopupDialog.class, w1Var4.L4);
                n0VarA.b(FtuePopupDialog.class, w1Var4.M4);
                n0VarA.b(ReferralActivity.class, w1Var4.N4);
                n0VarA.b(ReferralXMLActivity.class, w1Var4.O4);
                n0VarA.b(ReferralSearchActivity.class, w1Var4.P4);
                n0VarA.b(LatLngCorrectionActivity.class, w1Var4.Q4);
                n0VarA.b(BookingCardListActivity.class, w1Var4.R4);
                n0VarA.b(ShoppingListActivity.class, w1Var4.S4);
                n0VarA.b(QuickOverlayActivity.class, w1Var4.T4);
                n0VarA.b(IMPdpActivity.class, w1Var4.U4);
                n0VarA.b(DataShareActivity.class, w1Var4.V4);
                n0VarA.b(MiniOverlayWrapperActivity.class, w1Var4.W4);
                n0VarA.b(ShoppingListSearchActivity.class, w1Var4.X4);
                n0VarA.b(ShoppingListV2Activity.class, w1Var4.Y4);
                n0VarA.b(ImReelsActivity.class, w1Var4.Z4);
                n0VarA.b(ImBlockingLoaderActivity.class, w1Var4.a5);
                n0VarA.b(ComposeHostActivity.class, w1Var4.b5);
                n0VarA.b(InstamartPrintComposeHostActivity.class, w1Var4.c5);
                n0VarA.b(DineoutMenuActivity.class, w1Var4.d5);
                n0VarA.b(DineoutGalleryActivity.class, w1Var4.e5);
                n0VarA.b(ChatBotScreenActivity.class, w1Var4.f5);
                n0VarA.b(PayBillDineoutActivity.class, w1Var4.g5);
                n0VarA.b(DineoutRestaurantDetailActivity.class, w1Var4.h5);
                n0VarA.b(EventsDetailActivity.class, w1Var4.i5);
                n0VarA.b(ContactPickerActivity.class, w1Var4.j5);
                n0VarA.b(DoDigitalMenuActivity.class, w1Var4.k5);
                n0VarA.b(AppUpdateBroadcastReceiver.class, w1Var4.l5);
                n0VarA.b(ChatNotificationReplyReceiver.class, w1Var4.m5);
                n0VarA.b(MenuSharedReceiver.class, w1Var4.n5);
                j1 j1Var2 = s2Var.f40262d;
                n0VarA.b(RestaurantListingFragment.class, j1Var2.o);
                n0VarA.b(V2CustomizationHalfFragment.class, j1Var2.p);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, j1Var2.q);
                n0VarA.b(SingleStepCustomizationFragment.class, j1Var2.r);
                n0VarA.b(ComboCustomisationBottomSheet.class, j1Var2.s);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, j1Var2.t);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, j1Var2.u);
                n0VarA.b(OfferInfoPopupFragment.class, j1Var2.v);
                n0VarA.b(VegPopupSelectionFragment.class, j1Var2.w);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, j1Var2.x);
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, j1Var2.y);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, j1Var2.z);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, j1Var2.A);
                n0VarA.b(CouponLessOfferSuccessFragment.class, s2Var.M);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new p3(i3, j1Var, w1Var, s2Var);
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00d5 A[ORIG_RETURN, RETURN] */
    private final Object o() {
        y3 y3Var = (y3) this.f40046c;
        t2 t2Var = (t2) this.f40048e;
        w1 w1Var = this.b;
        int i2 = this.f40047d;
        switch (i2) {
            case 0:
                return new in.swiggy.android.compose.instamart.print.viewmodel.k((in.swiggy.android.feature.print.c) ((dagger.internal.e) t2Var.f40313k).get(), new in.swiggy.android.feature.print.d(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.listingkit.interfaces.k) ((dagger.internal.e) t2Var.f40315m).get(), (SharedPreferences) w1Var.I.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.commonsui.view.illustration.o) w1Var.E7.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.compose.instamart.print.result.b) y3Var.q.get(), (in.swiggy.android.compose.screen.host.a2) y3Var.f40617f.get(), (String) ((dagger.internal.e) t2Var.n).get(), (String) ((dagger.internal.e) t2Var.o).get(), (List) ((dagger.internal.e) t2Var.p).get(), (List) ((dagger.internal.e) t2Var.q).get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 1:
                in.swiggy.android.feature.print.e eVar = (in.swiggy.android.feature.print.e) ((dagger.internal.e) t2Var.f40312j).get();
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
                in.swiggy.android.feature.print.d dVar = new in.swiggy.android.feature.print.d();
                eVar.getClass();
                bVar.getClass();
                kVar.getClass();
                return new in.swiggy.android.feature.print.c(eVar, bVar, kVar, dVar);
            case 2:
                IPrintApi iPrintApi = (IPrintApi) ((dagger.internal.e) t2Var.f40306d).get();
                in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) ((dagger.internal.e) t2Var.f40307e).get();
                in.swiggy.android.accounts.order.c cVar2 = new in.swiggy.android.accounts.order.c(new in.swiggy.android.tejas.print.transformers.b(new in.swiggy.android.tejas.print.transformers.c()), new in.swiggy.android.tejas.print.transformers.a(), 1);
                in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) ((dagger.internal.e) t2Var.f40308f).get();
                in.swiggy.android.tejas.commons.transformers.c cVar4 = (in.swiggy.android.tejas.commons.transformers.c) ((dagger.internal.e) t2Var.f40309g).get();
                in.swiggy.android.tejas.commons.transformers.c cVar5 = (in.swiggy.android.tejas.commons.transformers.c) ((dagger.internal.e) t2Var.f40310h).get();
                in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                in.swiggy.android.tejas.api.c cVar6 = (in.swiggy.android.tejas.api.c) ((dagger.internal.e) t2Var.f40311i).get();
                in.swiggy.android.instamart.transformers.a aVar = new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) ((w1) t2Var.f40305c).f40465j.get());
                in.swiggy.android.dodigitalmenu.transformers.c cVar7 = new in.swiggy.android.dodigitalmenu.transformers.c(false, 3);
                iPrintApi.getClass();
                cVar.getClass();
                cVar3.getClass();
                cVar4.getClass();
                cVar5.getClass();
                bVar2.getClass();
                cVar6.getClass();
                return new in.swiggy.android.feature.print.e(new androidx.camera.core.imagecapture.k(iPrintApi, new in.swiggy.android.instamart.transformers.b(new in.swiggy.android.tejas.feature.listing.g(new in.swiggy.android.tejas.feature.listing.h(cVar, cVar2), cVar3, cVar4, cVar5), bVar2), cVar6, aVar, cVar7));
            case 3:
                return (IPrintApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var.Z2.get(), IPrintApi.class);
            case 4:
                fa faVar = (fa) w1Var.r8.get();
                faVar.getClass();
                in.swiggy.android.tejas.commons.transformers.c cVar8 = (in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar).s.get();
                com.facebook.appevents.internal.e.i(cVar8);
                return cVar8;
            case 5:
                fa faVar2 = (fa) w1Var.r8.get();
                faVar2.getClass();
                return ((o6) faVar2).P();
            case 6:
                ((fa) w1Var.r8.get()).getClass();
                return new in.swiggy.android.tejas.feature.listing.pagination.transformer.a();
            case 7:
                fa faVar3 = (fa) w1Var.r8.get();
                faVar3.getClass();
                return ((o6) faVar3).N();
            case 8:
                return i9.h((fa) w1Var.r8.get());
            case 9:
                return i9.n((in.swiggy.android.mndutils.interfaces.p) ((dagger.internal.e) t2Var.f40314l).get());
            case 10:
                return k9.r((in.swiggy.android.feature.web.a) w1Var.e1.get(), (AppCompatActivity) y3Var.f40622k.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (ComposeHostRoute) t2Var.f40304a);
            case 11:
                InstamartPrintPreviewRoute instamartPrintPreviewRoute = (InstamartPrintPreviewRoute) t2Var.b;
                instamartPrintPreviewRoute.getClass();
                String str = instamartPrintPreviewRoute.f33954a;
                if (str == null) {
                    return "";
                }
                return str;
            case 12:
                InstamartPrintPreviewRoute instamartPrintPreviewRoute2 = (InstamartPrintPreviewRoute) t2Var.b;
                instamartPrintPreviewRoute2.getClass();
                String str2 = instamartPrintPreviewRoute2.b;
                if (str2 == null) {
                    return "";
                }
                return str2;
            case 13:
                InstamartPrintPreviewRoute instamartPrintPreviewRoute3 = (InstamartPrintPreviewRoute) t2Var.b;
                instamartPrintPreviewRoute3.getClass();
                List list = instamartPrintPreviewRoute3.f33955c;
                com.facebook.appevents.internal.e.i(list);
                return list;
            case 14:
                InstamartPrintPreviewRoute instamartPrintPreviewRoute4 = (InstamartPrintPreviewRoute) t2Var.b;
                instamartPrintPreviewRoute4.getClass();
                List list2 = instamartPrintPreviewRoute4.f33956d;
                com.facebook.appevents.internal.e.i(list2);
                return list2;
            case 15:
                return new in.swiggy.android.compose.instamart.print.viewmodel.y((in.swiggy.android.tejas.print.a) w1Var.h9.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) ((dagger.internal.e) t2Var.r).get(), (String) ((dagger.internal.e) t2Var.n).get(), ((Boolean) ((dagger.internal.e) t2Var.s).get()).booleanValue(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 16:
                return "store-menu-print-customize-instamart";
            case 17:
                return Boolean.FALSE;
            case 18:
                return i9.s(w1Var.o5);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object p() {
        Pair pair;
        j1 j1Var = (j1) this.f40046c;
        u2 u2Var = (u2) this.f40048e;
        int i2 = 3;
        int i3 = 27;
        int i4 = 1;
        int i5 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i6 = this.f40047d;
        switch (i6) {
            case 0:
                return new in.swiggy.android.compose.screen.host.x(1);
            case 1:
                return new in.swiggy.android.compose.screen.host.x(0);
            case 2:
                return new in.swiggy.android.widget.compose.factory.a(u2Var.w());
            case 3:
                return new in.swiggy.android.feature.collection.compose.c((AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get(), (in.swiggy.android.cartkit.interfaces.a) u2Var.s.get(), (j9) u2Var.r.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (dagger.b) u2Var.t.get());
            case 4:
                return i9.n((in.swiggy.android.mndutils.interfaces.p) u2Var.f40369h.get());
            case 5:
                return k9.r((in.swiggy.android.feature.web.a) w1Var.e1.get(), (AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), u2Var.b);
            case 6:
                in.swiggy.android.mvvm.services.g gVarB = u2Var.b();
                j9 j9Var = (j9) u2Var.r.get();
                j9Var.getClass();
                gVarB.f57934j = j9Var;
                return gVarB;
            case 7:
                return in.swiggy.android.analytics_sdk.b.x((String) u2Var.f40372k.get());
            case 8:
                return k9.A((in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get());
            case 9:
                return k9.s(u2Var.f40363a);
            case 10:
                return k9.p((IMroCartService) w1Var.p0.get(), u2Var.b);
            case 11:
                return i9.s(u2Var.q);
            case 12:
                return new dagger.android.c(u2Var.n(), ImmutableMap.k());
            case 13:
                return new b4(w1Var, j1Var, u2Var, i4);
            case 14:
                return new b4(w1Var, j1Var, u2Var, objArr == true ? 1 : 0);
            case 15:
                return new m(w1Var, j1Var, u2Var);
            case 16:
                return new in.swiggy.android.compose.screen.host.j1((in.swiggy.android.compose.screen.host.y5) u2Var.v.get(), (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get(), (in.swiggy.android.widget.list.paging.q) u2Var.z.get(), (Set) u2Var.C.get(), u2Var.x(), (in.swiggy.android.widget.grid.compose.factory.a) u2Var.Z.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (dagger.b) w1Var.F7.get(), (dagger.b) u2Var.a0.get(), (in.swiggy.android.lottieloader.k) w1Var.M2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.x(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get(), u2Var.f(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), u2Var.d(), (a7) u2Var.b0.get(), u2Var.c(), (in.swiggy.android.compose.screen.host.k0) u2Var.w.get(), (in.swiggy.android.compose.screen.host.v) u2Var.x.get(), (in.swiggy.android.compose.screen.host.r) u2Var.c0.get(), (in.swiggy.android.clusterwidget.usecase.a) u2Var.y.get(), (IFeatureFlags) w1Var.f40463h.get(), (ICartServiceProvider) u2Var.f40374m.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), u2Var.l(), u2Var.m(), u2Var.k(), (in.swiggy.android.contextualtriggerkit.interfaces.a) u2Var.d0.get(), (in.swiggy.android.compose.screen.host.h4) u2Var.e0.get(), u2Var.q(), (String) u2Var.f40372k.get(), u2Var.j(), (in.swiggy.android.compose.mrocart.x) u2Var.j0.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (f7) u2Var.k0.get(), u2Var.f40363a, (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get(), (IMroCartService) w1Var.p0.get(), dagger.internal.b.a(u2Var.s), u2Var.a(), dagger.internal.b.a(u2Var.n0), dagger.internal.b.a(u2Var.o0));
            case 17:
                return new in.swiggy.android.compose.screen.host.y5();
            case 18:
                od odVar = new od(j1Var.a());
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                return in.swiggy.android.analytics_sdk.b.C((in.swiggy.android.clusterwidget.usecase.a) u2Var.y.get(), (in.swiggy.android.compose.screen.host.v) u2Var.x.get(), (in.swiggy.android.compose.screen.host.k0) u2Var.w.get(), (in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get(), odVar, bVar);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.compose.screen.host.k0();
            case 20:
                in.swiggy.android.compose.screen.host.v vVar = new in.swiggy.android.compose.screen.host.v();
                vVar.f35759d = new in.swiggy.android.compose.screen.host.u();
                return vVar;
            case 21:
                return new in.swiggy.android.clusterwidget.usecase.a();
            case 22:
                w1 w1Var2 = u2Var.f40364c;
                j1 j1Var2 = u2Var.f40365d;
                w1 w1Var3 = u2Var.f40364c;
                in.swiggy.android.widget.restaurant.card.compose.factory.x xVar = new in.swiggy.android.widget.restaurant.card.compose.factory.x((in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get());
                in.swiggy.android.widget.masthead.compose.factory.b bVar2 = new in.swiggy.android.widget.masthead.compose.factory.b(dagger.internal.b.a(u2Var.C));
                in.swiggy.android.widget.faq.compose.factory.a aVar = new in.swiggy.android.widget.faq.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (String) u2Var.f40372k.get());
                in.swiggy.android.widget.end.image.compose.factory.a aVar2 = new in.swiggy.android.widget.end.image.compose.factory.a();
                in.swiggy.android.widget.supersavings.card.compose.factory.a aVar3 = new in.swiggy.android.widget.supersavings.card.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                in.swiggy.android.widget.primary.filters.compose.factory.d dVar = new in.swiggy.android.widget.primary.filters.compose.factory.d((String) u2Var.f40372k.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.apputils.c0) w1Var3.s3.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get());
                in.swiggy.android.widget.discovery.facets.compose.factory.g gVar = new in.swiggy.android.widget.discovery.facets.compose.factory.g((String) u2Var.f40372k.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get(), (IFeatureFlags) w1Var3.f40463h.get());
                in.swiggy.android.widget.stacked.widget.compose.factory.e eVar = new in.swiggy.android.widget.stacked.widget.compose.factory.e((in.swiggy.android.listingkit.interfaces.e) u2Var.E.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (String) u2Var.f40372k.get(), u2Var.v(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.instamart.repository.e) u2Var.R.get(), (in.swiggy.android.instamart.repository.b) u2Var.S.get(), (in.swiggy.android.instamart.repository.k) w1Var3.Y.get(), dagger.internal.b.a(u2Var.T));
                in.swiggy.android.widget.collection.masthead.compose.factory.c cVar = new in.swiggy.android.widget.collection.masthead.compose.factory.c((in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get());
                in.swiggy.android.widget.rdg.compose.factory.e eVar2 = new in.swiggy.android.widget.rdg.compose.factory.e((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), dagger.internal.b.a(u2Var.f40374m), (io.reactivex.internal.disposables.a) u2Var.H.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get());
                in.swiggy.android.widget.animated.carousel.compose.factory.f fVar = new in.swiggy.android.widget.animated.carousel.compose.factory.f(new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), (Context) w1Var3.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (in.swiggy.android.cartkit.interfaces.a) u2Var.s.get(), (ICartServiceProvider) u2Var.f40374m.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get(), (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get(), (io.reactivex.internal.disposables.a) u2Var.H.get(), (String) u2Var.f40372k.get(), ImmutableSet.o(), dagger.internal.b.a(u2Var.J), dagger.internal.b.a(u2Var.K), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) u2Var.L.get(), dagger.internal.b.a(u2Var.M), dagger.internal.b.a(u2Var.N), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var3.p9.get(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.cappingsdk.b) w1Var3.U7.get(), new in.swiggy.android.dish.impl.a());
                in.swiggy.android.widget.background.layout.compose.factory.g gVar2 = new in.swiggy.android.widget.background.layout.compose.factory.g(dagger.internal.b.a(u2Var.C), new in.swiggy.android.imshoppinglist.databinding.f((in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get()), new in.swiggy.android.widget.background.layout.compose.factory.c((Context) w1Var3.f40460e.f27364a), (in.swiggy.android.tejas.feature.home.grid.service.a) u2Var.F.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.cappingsdk.b) w1Var3.U7.get(), (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get(), (String) u2Var.f40372k.get(), (IFeatureFlags) w1Var3.f40463h.get());
                in.swiggy.android.widget.page.section.navigator.compose.factory.c cVar2 = new in.swiggy.android.widget.page.section.navigator.compose.factory.c((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get());
                in.swiggy.android.widget.deal.and.offer.compose.factory.c cVar3 = new in.swiggy.android.widget.deal.and.offer.compose.factory.c((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.mndutils.interfaces.p) u2Var.f40369h.get());
                in.swiggy.android.widget.rdp.footer.compose.factory.b bVar3 = new in.swiggy.android.widget.rdp.footer.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get(), (dagger.b) u2Var.U.f27364a);
                in.swiggy.android.widget.text.info.widget.compose.factory.b bVar4 = new in.swiggy.android.widget.text.info.widget.compose.factory.b((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                in.swiggy.android.widget.entity.masthead.compose.factory.c cVar4 = new in.swiggy.android.widget.entity.masthead.compose.factory.c((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), u2Var.e());
                in.swiggy.android.widget.menu.cross.sell.compose.factory.b bVar5 = new in.swiggy.android.widget.menu.cross.sell.compose.factory.b((in.swiggy.android.apputils.d0) w1Var3.l3.get());
                in.swiggy.android.widget.deal.note.compose.factory.b bVar6 = new in.swiggy.android.widget.deal.note.compose.factory.b((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.listingkit.interfaces.e) u2Var.B.get());
                in.swiggy.android.widget.staggered.grid.compose.factory.c cVar5 = new in.swiggy.android.widget.staggered.grid.compose.factory.c((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get());
                in.swiggy.android.widget.presearchquery.compose.factory.d dVar2 = new in.swiggy.android.widget.presearchquery.compose.factory.d((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get(), new in.swiggy.android.widget.presearchquery.compose.factory.k((SharedPreferences) w1Var3.f40459d.get(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get()));
                in.swiggy.android.widget.paybill.generation.compose.factory.a aVar4 = new in.swiggy.android.widget.paybill.generation.compose.factory.a((in.swiggy.android.apputils.d0) w1Var3.l3.get());
                in.swiggy.android.widget.dish.compose.factory.m mVar = new in.swiggy.android.widget.dish.compose.factory.m((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (String) u2Var.f40372k.get(), (r6) u2Var.V.get(), (io.reactivex.internal.disposables.a) u2Var.H.get(), dagger.internal.b.a(u2Var.C), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), new in.swiggy.android.widget.menu.category.footer.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (String) u2Var.f40372k.get()), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get(), (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.menucommons.datamodel.h1) j1Var2.F.get(), (in.swiggy.android.differentialapps.b) w1Var3.s.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (ICartServiceProvider) u2Var.f40374m.get(), (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get(), u2Var.h(), Optional.empty(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get());
                in.swiggy.android.widget.didyoumean.v3.compose.factory.c cVar6 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.c((in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                in.swiggy.android.widget.removefilter.v3.compose.factory.b bVar7 = new in.swiggy.android.widget.removefilter.v3.compose.factory.b((in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                in.swiggy.android.widget.menu.filter.badge.compose.factory.c cVar7 = new in.swiggy.android.widget.menu.filter.badge.compose.factory.c((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.menucommons.datamodel.h1) j1Var2.F.get(), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get(), (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (IFeatureFlags) w1Var3.f40463h.get());
                in.swiggy.android.widget.menu.freebie.compose.factory.b bVar8 = new in.swiggy.android.widget.menu.freebie.compose.factory.b((in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (ICartServiceProvider) u2Var.f40374m.get(), (in.swiggy.android.menucommons.datamodel.h1) j1Var2.F.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                in.swiggy.android.widget.menu.reorder.compose.factory.d dVar3 = new in.swiggy.android.widget.menu.reorder.compose.factory.d((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (String) u2Var.f40372k.get(), (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get(), new in.swiggy.android.widget.menu.vertical.item.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (String) u2Var.f40372k.get()), (r6) u2Var.V.get(), (ICartServiceProvider) u2Var.f40374m.get(), (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get(), (in.swiggy.android.menucommons.datamodel.h1) j1Var2.F.get(), (io.reactivex.internal.disposables.a) u2Var.H.get(), (IFeatureFlags) w1Var3.f40463h.get());
                in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a aVar5 = new in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) u2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) u2Var.f40364c.N.get(), (String) u2Var.f40372k.get());
                w1 w1Var4 = u2Var.f40364c;
                in.swiggy.android.widget.restaurant.address.compose.factory.c cVar8 = new in.swiggy.android.widget.restaurant.address.compose.factory.c((in.swiggy.android.mvvm.services.k) w1Var4.r.get(), Optional.empty(), (in.swiggy.android.differentialapps.b) w1Var4.s.get());
                w1 w1Var5 = u2Var.f40364c;
                in.swiggy.android.widget.restaurant.license.compose.factory.e eVar3 = new in.swiggy.android.widget.restaurant.license.compose.factory.e((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.menucommons.datamodel.h1) u2Var.f40365d.F.get(), (in.swiggy.android.differentialapps.b) w1Var5.s.get());
                w1 w1Var6 = u2Var.f40364c;
                in.swiggy.android.widget.menu.combo.item.compose.factory.f fVar2 = new in.swiggy.android.widget.menu.combo.item.compose.factory.f((in.swiggy.android.mvvm.services.k) w1Var6.r.get(), (ICartServiceProvider) u2Var.f40374m.get(), (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get(), (IFeatureFlags) w1Var6.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var6.o.get(), (in.swiggy.android.commons.utils.a) w1Var6.f40467l.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get(), (SharedPreferences) w1Var6.f40459d.get(), (io.reactivex.internal.disposables.a) u2Var.H.get(), ImmutableSet.o());
                w1 w1Var7 = u2Var.f40364c;
                return ImmutableSet.u(xVar, bVar2, aVar, aVar2, aVar3, dVar, gVar, eVar, cVar, eVar2, fVar, gVar2, cVar2, cVar3, bVar3, bVar4, cVar4, bVar5, bVar6, cVar5, dVar2, aVar4, mVar, cVar6, bVar7, cVar7, bVar8, dVar3, aVar5, cVar8, eVar3, fVar2, new in.swiggy.android.widget.menu.combo.item.compose.factory.g((in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (ICartServiceProvider) u2Var.f40374m.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (IFeatureFlags) w1Var7.f40463h.get(), (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.menucommons.datamodel.h1) u2Var.f40365d.F.get(), (SharedPreferences) w1Var7.f40459d.get(), (io.reactivex.internal.disposables.a) u2Var.H.get(), ImmutableSet.o()), new in.swiggy.android.widget.quick.item.compose.factory.d(u2Var.p(), (String) u2Var.f40372k.get()), u2Var.r(), u2Var.s(), new in.swiggy.android.widget.page.header.compose.factory.b((in.swiggy.android.commons.utils.contextservice.c) u2Var.f40364c.t.get()), u2Var.i());
            case 23:
                String str = (String) u2Var.f40372k.get();
                in.swiggy.android.compose.screen.host.i3 i3Var = (in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get();
                in.swiggy.android.mxn.analytics.c cVar9 = (in.swiggy.android.mxn.analytics.c) u2Var.A.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                str.getClass();
                i3Var.getClass();
                cVar9.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.mxn.analytics.d(str, i3Var.f35035e, i3Var.y, cVar9, sharedPreferences);
            case 24:
                String str2 = (String) u2Var.f40372k.get();
                str2.getClass();
                return new in.swiggy.android.mxn.analytics.c(str2);
            case 25:
                return new in.swiggy.android.widget.compose.kit.b2();
            case 26:
                in.swiggy.android.mxn.analytics.c cVar10 = (in.swiggy.android.mxn.analytics.c) u2Var.A.get();
                cVar10.getClass();
                return cVar10;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 28:
                return Boolean.FALSE;
            case 29:
                return new io.reactivex.disposables.a();
            case 30:
                String str3 = (String) u2Var.f40372k.get();
                in.swiggy.android.compose.screen.host.i3 i3Var2 = (in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get();
                in.swiggy.android.repositories.listing.d dVar4 = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
                in.swiggy.android.compose.screen.host.v vVar2 = (in.swiggy.android.compose.screen.host.v) u2Var.x.get();
                str3.getClass();
                i3Var2.getClass();
                dVar4.getClass();
                vVar2.getClass();
                return i3Var2.f35038h ? new in.swiggy.android.feature.landing.analytics.a(str3, null, "dish_view", 0) : new l7(new in.swiggy.android.feature.landing.analytics.a(str3, dVar4, i3Var2.f35035e), vVar2);
            case 31:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 32:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 33:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 34:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.a((Context) w1Var.f40460e.f27364a);
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.b(w1Var.M(), dagger.internal.b.a(w1Var.N));
            case 36:
                return k9.y((AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.cartkit.interfaces.a) u2Var.s.get(), (j9) u2Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get(), Optional.empty());
            case 37:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar4 = u2Var.P;
                w1 w1Var8 = u2Var.f40364c;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar4.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), (in.swiggy.android.tejas.api.c) u2Var.Q.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(objArr2 == true ? 1 : 0, i2), (IFeatureFlags) w1Var.f40463h.get());
            case 38:
                return da.b((fa) w1Var.r8.get());
            case 39:
                return i9.h((fa) w1Var.r8.get());
            case 40:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.widget.stacked.widget.compose.factory.a();
            case 42:
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) u2Var.f40374m.get();
                in.swiggy.android.cartkit.interfaces.a aVar6 = (in.swiggy.android.cartkit.interfaces.a) u2Var.s.get();
                ImmutableSet immutableSetO = ImmutableSet.o();
                iCartServiceProvider.getClass();
                aVar6.getClass();
                immutableSetO.getClass();
                return new r6(aVar6, iCartServiceProvider, immutableSetO);
            case 43:
                return new in.swiggy.android.commonapp.search.compose.result.j((in.swiggy.android.listingkit.interfaces.x) u2Var.v.get(), 1);
            case 44:
                return new in.swiggy.android.compose.screen.host.t5((in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get());
            case 45:
                in.swiggy.android.mxn.feature.menu.a aVar7 = (in.swiggy.android.mxn.feature.menu.a) w1Var.P7.get();
                in.swiggy.android.widget.commons.relevance.b bVar9 = (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get();
                in.swiggy.android.tejas.feature.relevance.b bVar10 = (in.swiggy.android.tejas.feature.relevance.b) u2Var.Y.get();
                in.swiggy.koordinates.compass.core.b bVar11 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                ICartServiceProvider iCartServiceProvider2 = (ICartServiceProvider) u2Var.f40374m.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.perfmetrics.l lVar = new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) u2Var.f40364c.f40465j.get());
                in.swiggy.android.analytics.newrelic.b bVar12 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                aVar7.getClass();
                bVar9.getClass();
                bVar10.getClass();
                bVar11.getClass();
                iCartServiceProvider2.getClass();
                kVar.getClass();
                bVar12.getClass();
                iFeatureFlags.getClass();
                return new in.swiggy.android.widget.grid.compose.factory.a(aVar7, bVar9, bVar10, bVar11, iCartServiceProvider2, kVar, lVar, bVar12, iFeatureFlags);
            case 46:
                w1 w1Var9 = j1Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var9.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var9.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) j1Var.C.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) j1Var.D.get(), (in.swiggy.android.tejas.commons.transformers.c) j1Var.E.get());
            case 47:
                in.swiggy.android.analytics.newrelic.b bVar13 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                in.swiggy.koordinates.compass.core.b bVar14 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                bVar13.getClass();
                bVar14.getClass();
                return new a7(bVar14, bVar13);
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.feature.collection.compose.f((in.swiggy.android.repositories.listing.d) u2Var.f40364c.G7.get());
            case 49:
                in.swiggy.android.commons.utils.contextservice.c cVar11 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get();
                String str4 = (String) u2Var.f40372k.get();
                in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                cVar11.getClass();
                kVar2.getClass();
                str4.getClass();
                aVar8.getClass();
                return new in.swiggy.android.feature.collection.t0(new in.swiggy.android.commonapp.navigator.d(i3), cVar11, kVar2, str4, aVar8, null);
            case 50:
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar3.getClass();
                return new in.swiggy.android.compose.screen.host.h4(in.swiggy.android.commonapp.g.favorites_empty_screen, kVar3.getString(in.swiggy.android.commonapp.m.no_results_found_favourites_title), kVar3.getString(in.swiggy.android.commonapp.m.no_results_found_favourites_message));
            case 51:
                AppCompatActivity appCompatActivity = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.menupage.d dVar5 = (in.swiggy.android.menupage.d) w1Var.i3.get();
                in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                LandingCollectionRoute landingCollectionRoute = u2Var.f40363a;
                in.swiggy.android.compose.screen.host.i3 i3Var3 = (in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get();
                appCompatActivity.getClass();
                dVar5.getClass();
                kVar4.getClass();
                sharedPreferences2.getClass();
                landingCollectionRoute.getClass();
                i3Var3.getClass();
                return new h7(dVar5, appCompatActivity, landingCollectionRoute, i3Var3, kVar4, sharedPreferences2);
            case 52:
                w1 w1Var10 = u2Var.f40364c;
                return new in.swiggy.android.feature.landing.a((in.swiggy.android.repositories.interfaces.a) w1Var10.o.get(), (IFeatureFlags) w1Var10.f40463h.get());
            case 53:
                return new in.swiggy.android.compose.mrocart.x((ICartServiceProvider) u2Var.f40374m.get(), (IMroCartService) w1Var.p0.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.compose.mrocart.j) u2Var.h0.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.compose.mrocart.i) u2Var.i0.get());
            case 54:
                h7 h7Var = (h7) u2Var.f0.get();
                h7Var.getClass();
                return h7Var;
            case 55:
                String str5 = (String) u2Var.f40372k.get();
                in.swiggy.android.compose.screen.host.i3 i3Var4 = (in.swiggy.android.compose.screen.host.i3) u2Var.f40371j.get();
                str5.getClass();
                i3Var4.getClass();
                if (str5.equals(CTAData.TYPE_FAVORITES)) {
                    pair = new Pair("Favourites_Accounts", "Favourites_Accounts");
                } else if (str5.equals("collection-hidden")) {
                    pair = new Pair("Collection_Hidden_Accounts", "Collection_Hidden_Accounts");
                } else {
                    String str6 = i3Var4.f35035e;
                    String str7 = str6 == null ? "" : str6;
                    if (str6 == null) {
                        str6 = "";
                    }
                    pair = new Pair(str7, str6);
                }
                return new in.swiggy.android.compose.mrocart.i(str5, (String) pair.f87263a, (String) pair.b, null);
            case 56:
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.navigation.a aVar9 = (in.swiggy.android.navigation.a) j1Var.G.get();
                appCompatActivity2.getClass();
                aVar9.getClass();
                return new f7(aVar9, appCompatActivity2);
            case 57:
                return Optional.of((in.swiggy.android.floatingcta.g) u2Var.m0.get());
            case 58:
                in.swiggy.android.analytics.interfaces.a aVar10 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.commons.utils.contextservice.c cVar12 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar5 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.floatingcta.d dVar6 = new in.swiggy.android.floatingcta.d((in.swiggy.android.mvvm.services.k) u2Var.f40364c.r.get());
                m7 m7Var = (m7) u2Var.l0.get();
                m7Var.getClass();
                Optional optionalOf = Optional.of(m7Var);
                aVar10.getClass();
                cVar12.getClass();
                kVar5.getClass();
                optionalOf.getClass();
                return new in.swiggy.android.floatingcta.g(aVar10, cVar12, kVar5, dVar6, optionalOf);
            case 59:
                return new m7();
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                m7 m7Var2 = (m7) u2Var.l0.get();
                m7Var2.getClass();
                return Optional.of(m7Var2);
            case 61:
                AppCompatActivity appCompatActivity3 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var2 = (j9) u2Var.r.get();
                appCompatActivity3.getClass();
                j9Var2.getClass();
                return new i7(appCompatActivity3, j9Var2);
            case 62:
                AppCompatActivity appCompatActivity4 = (AppCompatActivity) j1Var.f39790i.get();
                appCompatActivity4.getClass();
                return new c7((in.swiggy.android.feature.menuv2.viewmodel.i) new ViewModelProvider(appCompatActivity4).get(in.swiggy.android.feature.menuv2.viewmodel.i.class));
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                ICartServiceProvider iCartServiceProvider3 = (ICartServiceProvider) u2Var.f40374m.get();
                in.swiggy.android.cartkit.interfaces.a aVar11 = (in.swiggy.android.cartkit.interfaces.a) u2Var.s.get();
                ImmutableSet immutableSetO2 = ImmutableSet.o();
                iCartServiceProvider3.getClass();
                aVar11.getClass();
                immutableSetO2.getClass();
                return new p6(aVar11, iCartServiceProvider3, immutableSetO2);
            case 64:
                ICartServiceProvider iCartServiceProvider4 = (ICartServiceProvider) u2Var.f40374m.get();
                in.swiggy.android.cartkit.interfaces.a aVar12 = (in.swiggy.android.cartkit.interfaces.a) u2Var.s.get();
                ImmutableSet immutableSetO3 = ImmutableSet.o();
                iCartServiceProvider4.getClass();
                aVar12.getClass();
                immutableSetO3.getClass();
                return new n7(immutableSetO3, aVar12);
            case 65:
                AppCompatActivity appCompatActivity5 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var3 = (j9) u2Var.r.get();
                appCompatActivity5.getClass();
                j9Var3.getClass();
                return new z6(appCompatActivity5, j9Var3, i5);
            case 66:
                final AppCompatActivity appCompatActivity6 = (AppCompatActivity) j1Var.f39790i.get();
                final in.swiggy.android.cartkit.interfaces.a aVar13 = (in.swiggy.android.cartkit.interfaces.a) u2Var.s.get();
                final j9 j9Var4 = (j9) u2Var.r.get();
                final in.swiggy.android.listingkit.interfaces.k kVar6 = (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get();
                appCompatActivity6.getClass();
                aVar13.getClass();
                j9Var4.getClass();
                kVar6.getClass();
                return new in.swiggy.android.widget.dish.compose.kit.t() { // from class: in.swiggy.android.dagger.d7
                    @Override // in.swiggy.android.widget.dish.compose.kit.t
                    public final void a(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, Function0 function0) {
                        menuItem.getClass();
                        restaurant.getClass();
                        AppCompatActivity appCompatActivity7 = appCompatActivity6;
                        FragmentManager supportFragmentManager = appCompatActivity7.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity7) && supportFragmentManager.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment") == null) {
                            int i7 = MenuItemDetailsBottomSheetV4Fragment.j2;
                            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, aVar13, false, null, null, function0, null, null, null, null, false, j9Var4, kVar6, 97776), supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", true);
                        }
                    }
                };
            case 67:
                AppCompatActivity appCompatActivity7 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var5 = (j9) u2Var.r.get();
                appCompatActivity7.getClass();
                j9Var5.getClass();
                return new b7(appCompatActivity7, j9Var5);
            case 68:
                w1 w1Var11 = u2Var.f40364c;
                return new in.swiggy.android.foodcart.partialcart.d((SharedPreferences) w1Var11.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var11.f40466k.get(), (IFeatureFlags) w1Var11.f40463h.get(), dagger.internal.b.a(w1Var11.W1), dagger.internal.b.a(w1Var11.X1), dagger.internal.b.a(w1Var11.a2), (in.swiggy.android.navigation.a) u2Var.f40365d.G.get(), (in.swiggy.android.foodcart.overlay.a) w1Var11.nb.get(), (ICartPageLifecycleObserver) w1Var11.ob.get(), (j9) u2Var.r.get());
            case 69:
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.mvvm.services.k kVar7 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                j7 j7Var = (j7) u2Var.y0.get();
                String str8 = (String) u2Var.f40372k.get();
                sharedPreferences3.getClass();
                iFeatureFlags2.getClass();
                kVar7.getClass();
                jVar.getClass();
                j7Var.getClass();
                str8.getClass();
                return new in.swiggy.android.compose.screen.host.x7(sharedPreferences3, iFeatureFlags2, kVar7, jVar, j7Var, str8);
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                AppCompatActivity appCompatActivity8 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var6 = (j9) u2Var.r.get();
                appCompatActivity8.getClass();
                j9Var6.getClass();
                return new j7(appCompatActivity8, j9Var6);
            case 71:
                return new in.swiggy.android.commonapp.providers.a((ICartServiceProvider) u2Var.f40374m.get());
            default:
                defpackage.e.d(i6);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object q() {
        j1 j1Var = (j1) this.f40046c;
        v2 v2Var = (v2) this.f40048e;
        int i2 = 8;
        int i3 = 5;
        int i4 = 6;
        int i5 = 4;
        int i6 = 2;
        int i7 = 3;
        int i8 = 1;
        int i9 = 10;
        int i10 = 7;
        int i11 = 9;
        int i12 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i13 = this.f40047d;
        switch (i13) {
            case 0:
                return new in.swiggy.android.widget.compose.factory.a(v2Var.Q());
            case 1:
                return new pb(v2Var.f40413a, v2Var.y(), (Set) v2Var.r.get(), (in.swiggy.android.widget.compose.kit.b2) v2Var.s.get(), v2Var.E(), v2Var.D(), v2Var.l(), (v7) v2Var.g0.get(), (in.swiggy.android.menucommons.datamodel.h1) j1Var.F.get(), (in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a) w1Var.D8.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (ICartServiceProvider) v2Var.f40423l.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (f9) v2Var.i0.get(), (in.swiggy.android.widget.menu.cross.sell.compose.factory.d) v2Var.f0.get(), (in.swiggy.android.widget.menu.cross.sell.compose.factory.d) v2Var.j0.get(), (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), v2Var.k(), (in.swiggy.android.dish.impl.c) v2Var.U.get(), (in.swiggy.android.mxn.feature.menu.a) w1Var.P7.get(), v2Var.r(), v2Var.u(), (m8) v2Var.s0.get(), (z7) v2Var.t0.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), (in.swiggy.android.lottieloader.k) w1Var.M2.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (e8) v2Var.v0.get(), v2Var.q(), (p7) v2Var.w0.get(), (p8) v2Var.y0.get(), (d9) v2Var.z0.get(), (q7) v2Var.A0.get(), v2Var.B());
            case 2:
                return k9.w(v2Var.f40413a, (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.tejas.feature.menu.usecase.interfaces.a) v2Var.f40422k.get(), (ICartServiceProvider) v2Var.f40423l.get(), v2Var.l(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), dagger.internal.b.a(w1Var.h3), v2Var.A());
            case 3:
                return new in.swiggy.android.menupage.usecase.a((in.swiggy.android.tejas.feature.menu.repository.interfaces.a) v2Var.f40421j.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 4:
                return new in.swiggy.android.tejas.feature.menu.repository.impl.a(v2Var.z());
            case 5:
                fa faVar = (fa) w1Var.r8.get();
                faVar.getClass();
                return new in.swiggy.android.tejas.feature.listing.t(((o6) faVar).Q());
            case 6:
                return v2Var.o();
            case 7:
                return v2Var.x();
            case 8:
                return i9.i((Retrofit) w1Var.Z2.get());
            case 9:
                return k9.p((IMroCartService) w1Var.p0.get(), v2Var.b);
            case 10:
                return new z8(w1Var.i());
            case 11:
                w1 w1Var2 = v2Var.f40414c;
                w1 w1Var3 = v2Var.f40414c;
                in.swiggy.android.widget.restaurant.card.compose.factory.x xVar = new in.swiggy.android.widget.restaurant.card.compose.factory.x((in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.listingkit.interfaces.e) v2Var.q.get());
                in.swiggy.android.widget.masthead.compose.factory.b bVar = new in.swiggy.android.widget.masthead.compose.factory.b(dagger.internal.b.a(v2Var.r));
                in.swiggy.android.widget.faq.compose.factory.a aVar = new in.swiggy.android.widget.faq.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) v2Var.s.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (String) v2Var.o.get());
                in.swiggy.android.widget.end.image.compose.factory.a aVar2 = new in.swiggy.android.widget.end.image.compose.factory.a();
                in.swiggy.android.widget.supersavings.card.compose.factory.a aVar3 = new in.swiggy.android.widget.supersavings.card.compose.factory.a((in.swiggy.android.widget.compose.kit.b2) v2Var.s.get(), (in.swiggy.android.listingkit.interfaces.e) v2Var.q.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get());
                in.swiggy.android.widget.primary.filters.compose.factory.d dVar = new in.swiggy.android.widget.primary.filters.compose.factory.d((String) v2Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (in.swiggy.android.widget.compose.kit.b2) v2Var.s.get(), (in.swiggy.android.apputils.c0) w1Var3.s3.get(), (in.swiggy.android.listingkit.interfaces.e) v2Var.q.get());
                String str = (String) v2Var.o.get();
                w1 w1Var4 = v2Var.f40414c;
                return ImmutableSet.u(xVar, bVar, aVar, aVar2, aVar3, dVar, new in.swiggy.android.widget.discovery.facets.compose.factory.g(str, (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.widget.compose.kit.b2) v2Var.s.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (SharedPreferences) w1Var4.f40459d.get(), (in.swiggy.android.listingkit.interfaces.e) v2Var.q.get(), (IFeatureFlags) w1Var4.f40463h.get()), v2Var.R(), new in.swiggy.android.widget.collection.masthead.compose.factory.c((in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get()), v2Var.I(), v2Var.a(), v2Var.b(), new in.swiggy.android.widget.page.section.navigator.compose.factory.c((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.listingkit.interfaces.e) v2Var.q.get()), v2Var.d(), v2Var.J(), v2Var.T(), v2Var.i(), new in.swiggy.android.widget.menu.cross.sell.compose.factory.b((in.swiggy.android.apputils.d0) w1Var3.l3.get()), v2Var.e(), v2Var.S(), v2Var.F(), new in.swiggy.android.widget.paybill.generation.compose.factory.a((in.swiggy.android.apputils.d0) v2Var.f40414c.l3.get()), v2Var.g(), v2Var.f(), v2Var.K(), v2Var.s(), v2Var.t(), v2Var.C(), v2Var.w(), v2Var.L(), v2Var.M(), v2Var.m(), v2Var.n(), v2Var.G(), v2Var.v(), v2Var.p(), v2Var.j());
            case 12:
                String str2 = (String) v2Var.o.get();
                MenuRoute menuRoute = v2Var.f40413a;
                in.swiggy.android.mxn.analytics.c cVar = (in.swiggy.android.mxn.analytics.c) v2Var.p.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                str2.getClass();
                menuRoute.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                String strD = menuRoute.q;
                if (strD == null) {
                    strD = in.swiggy.android.compose.screen.host.s0.D(menuRoute);
                }
                return new in.swiggy.android.mxn.analytics.d(str2, strD, null, cVar, sharedPreferences);
            case 13:
                return "menu";
            case 14:
                String str3 = (String) v2Var.o.get();
                str3.getClass();
                return new in.swiggy.android.mxn.analytics.c(str3);
            case 15:
                return new in.swiggy.android.widget.compose.kit.b2();
            case 16:
                in.swiggy.android.mxn.analytics.c cVar2 = (in.swiggy.android.mxn.analytics.c) v2Var.p.get();
                cVar2.getClass();
                return cVar2;
            case 17:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 18:
                return Boolean.FALSE;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new io.reactivex.disposables.a();
            case 20:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 21:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 22:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 23:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.a((Context) w1Var.f40460e.f27364a);
            case 24:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.b(w1Var.M(), dagger.internal.b.a(w1Var.N));
            case 25:
                return i9.n((in.swiggy.android.mndutils.interfaces.p) v2Var.C.get());
            case 26:
                return k9.r((in.swiggy.android.feature.web.a) w1Var.e1.get(), (AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), v2Var.b);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                AppCompatActivity appCompatActivity = (AppCompatActivity) v2Var.f40415d.f39790i.get();
                w1 w1Var5 = v2Var.f40414c;
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g(appCompatActivity, (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.analytics.impl.a) w1Var5.Q.get(), (SharedPreferences) w1Var5.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var5.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get(), (in.swiggy.android.commoninterfaces.f) v2Var.E.get(), (in.swiggy.android.differentialapps.b) w1Var5.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var5.W1.get(), (ICartServiceProvider) v2Var.f40423l.get());
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var5.X1.get();
                gVar.q = w1Var5.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var5.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var5.w3.get();
                j9 j9Var = (j9) v2Var.S.get();
                j9Var.getClass();
                gVar.f57934j = j9Var;
                return gVar;
            case 28:
                return new k8(0);
            case 29:
                return i9.s(v2Var.R);
            case 30:
                v2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(109);
                w1 w1Var6 = v2Var.f40414c;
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
                j1 j1Var2 = v2Var.f40415d;
                n0VarA.b(RestaurantListingFragment.class, j1Var2.o);
                n0VarA.b(V2CustomizationHalfFragment.class, j1Var2.p);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, j1Var2.q);
                n0VarA.b(SingleStepCustomizationFragment.class, j1Var2.r);
                n0VarA.b(ComboCustomisationBottomSheet.class, j1Var2.s);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, j1Var2.t);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, j1Var2.u);
                n0VarA.b(OfferInfoPopupFragment.class, j1Var2.v);
                n0VarA.b(VegPopupSelectionFragment.class, j1Var2.w);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, j1Var2.x);
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, j1Var2.y);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, j1Var2.z);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, j1Var2.A);
                n0VarA.b(GroupOrderInteractionFragment.class, v2Var.F);
                n0VarA.b(MenuBadgeInfoBottomSheetFragment.class, v2Var.G);
                n0VarA.b(PocketHeroOfferPopUpFragment.class, v2Var.H);
                n0VarA.b(ProgressiveProfilingMenuBottomSheetFragment.class, v2Var.I);
                n0VarA.b(OfferHalfCardFragment.class, v2Var.J);
                n0VarA.b(VoiceSearchHalfCardFragment.class, v2Var.K);
                n0VarA.b(TooltipHighlightFragment.class, v2Var.L);
                n0VarA.b(MenuV4CouponCardBottomSheetFragment.class, v2Var.M);
                n0VarA.b(ExclusivityCommsBottomSheetFragment.class, v2Var.N);
                n0VarA.b(MenuFasterOutletNudgeFragment.class, v2Var.O);
                n0VarA.b(MenuOutletSelectorFragment.class, v2Var.P);
                n0VarA.b(MenuComboPdpFragment.class, v2Var.Q);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 31:
                return new f4(w1Var, j1Var, v2Var, i8);
            case 32:
                return new f4(w1Var, j1Var, v2Var, i6);
            case 33:
                return new f4(w1Var, j1Var, v2Var, i10);
            case 34:
                return new f4(w1Var, j1Var, v2Var, i2);
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new g0(2);
            case 36:
                return new f4(w1Var, j1Var, v2Var, i9);
            case 37:
                return new f4(w1Var, j1Var, v2Var, i11);
            case 38:
                return new f4(w1Var, j1Var, v2Var, i7);
            case 39:
                return new f4(w1Var, j1Var, v2Var, objArr == true ? 1 : 0);
            case 40:
                return new f4(w1Var, j1Var, v2Var, i3);
            case RequestError.NO_DEV_KEY /* 41 */:
                return new f4(w1Var, j1Var, v2Var, i4);
            case 42:
                return new f4(w1Var, j1Var, v2Var, i5);
            case 43:
                return k9.y((AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.cartkit.interfaces.a) v2Var.T.get(), (j9) v2Var.S.get(), (in.swiggy.android.listingkit.interfaces.k) v2Var.D.get(), Optional.of((in.swiggy.android.dish.impl.c) v2Var.U.get()));
            case 44:
                return new in.swiggy.android.dish.impl.c();
            case 45:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar = v2Var.W;
                w1 w1Var7 = v2Var.f40414c;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.tejas.api.c) v2Var.X.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(objArr2 == true ? 1 : 0, i7), (IFeatureFlags) w1Var.f40463h.get());
            case 46:
                return da.b((fa) w1Var.r8.get());
            case 47:
                return i9.h((fa) w1Var.r8.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 49:
                return new in.swiggy.android.widget.stacked.widget.compose.factory.a();
            case 50:
                in.swiggy.android.dish.impl.c cVar3 = (in.swiggy.android.dish.impl.c) v2Var.U.get();
                cVar3.getClass();
                return new t7(cVar3);
            case 51:
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) v2Var.f40423l.get();
                in.swiggy.android.cartkit.interfaces.a aVar4 = (in.swiggy.android.cartkit.interfaces.a) v2Var.T.get();
                ImmutableSet immutableSet = (ImmutableSet) v2Var.N();
                iCartServiceProvider.getClass();
                aVar4.getClass();
                return new r6(aVar4, iCartServiceProvider, immutableSet);
            case 52:
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                String str4 = (String) v2Var.o.get();
                o8 o8Var = (o8) v2Var.e0.get();
                in.swiggy.android.repositories.interfaces.b bVar2 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                ICartServiceProvider iCartServiceProvider2 = (ICartServiceProvider) v2Var.f40423l.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.repositories.interfaces.a aVar6 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) v2Var.s.get();
                io.reactivex.internal.disposables.a aVar7 = (io.reactivex.internal.disposables.a) v2Var.w.get();
                aVar5.getClass();
                str4.getClass();
                o8Var.getClass();
                bVar2.getClass();
                iCartServiceProvider2.getClass();
                iFeatureFlags.getClass();
                aVar6.getClass();
                b2Var.getClass();
                aVar7.getClass();
                return new in.swiggy.android.widget.menu.cross.sell.compose.factory.d(aVar5, str4, o8Var, new in.swiggy.android.commonsui.utils.dls.f(bVar2, i11), new androidx.camera.core.impl.i0(i10, iCartServiceProvider2, iFeatureFlags, aVar6), aVar7, b2Var, new in.swiggy.android.commonsui.utils.dls.f(iFeatureFlags, i9));
            case 53:
                r6 r6Var = (r6) v2Var.d0.get();
                ICartServiceProvider iCartServiceProvider3 = (ICartServiceProvider) v2Var.f40423l.get();
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                r6Var.getClass();
                iCartServiceProvider3.getClass();
                iFeatureFlags2.getClass();
                return new o8(r6Var, iCartServiceProvider3, iFeatureFlags2);
            case 54:
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                IFeatureFlags iFeatureFlags3 = (IFeatureFlags) w1Var.f40463h.get();
                c0Var.getClass();
                iFeatureFlags3.getClass();
                return new v7(iFeatureFlags3, c0Var);
            case 55:
                MenuRoute menuRoute2 = v2Var.f40413a;
                in.swiggy.koordinates.compass.core.b bVar3 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.tejas.feature.menu.usecase.impl.b bVar4 = (in.swiggy.android.tejas.feature.menu.usecase.impl.b) v2Var.h0.get();
                menuRoute2.getClass();
                bVar3.getClass();
                bVar4.getClass();
                return new f9(bVar4, menuRoute2, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar3).f85010f.getValue()).f84864a);
            case 56:
                return new in.swiggy.android.tejas.feature.menu.usecase.impl.b((in.swiggy.android.tejas.feature.menu.repository.interfaces.a) v2Var.f40421j.get());
            case 57:
                in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                o8 o8Var2 = (o8) v2Var.e0.get();
                in.swiggy.android.repositories.interfaces.b bVar5 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                ICartServiceProvider iCartServiceProvider4 = (ICartServiceProvider) v2Var.f40423l.get();
                IFeatureFlags iFeatureFlags4 = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.repositories.interfaces.a aVar9 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.widget.compose.kit.b2 b2Var2 = (in.swiggy.android.widget.compose.kit.b2) v2Var.s.get();
                io.reactivex.internal.disposables.a aVar10 = (io.reactivex.internal.disposables.a) v2Var.w.get();
                aVar8.getClass();
                o8Var2.getClass();
                bVar5.getClass();
                iCartServiceProvider4.getClass();
                iFeatureFlags4.getClass();
                aVar9.getClass();
                b2Var2.getClass();
                aVar10.getClass();
                return new in.swiggy.android.widget.menu.cross.sell.compose.factory.d(aVar8, "menu-search", o8Var2, new in.swiggy.android.commonsui.utils.dls.f(bVar5, i11), new androidx.camera.core.impl.i0(i10, iCartServiceProvider4, iFeatureFlags4, aVar9), aVar10, b2Var2, new in.swiggy.android.commonsui.utils.dls.f(iFeatureFlags4, i9));
            case 58:
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) j1Var.f39790i.get();
                dagger.a aVarA = dagger.internal.b.a(w1Var.F3);
                in.swiggy.android.cartkit.interfaces.a aVar11 = (in.swiggy.android.cartkit.interfaces.a) v2Var.T.get();
                ICartServiceProvider iCartServiceProvider5 = (ICartServiceProvider) v2Var.f40423l.get();
                MenuRoute menuRoute3 = v2Var.f40413a;
                appCompatActivity2.getClass();
                aVarA.getClass();
                aVar11.getClass();
                iCartServiceProvider5.getClass();
                menuRoute3.getClass();
                return new l8(iCartServiceProvider5, menuRoute3, appCompatActivity2, aVar11);
            case 59:
                MenuRoute menuRoute4 = v2Var.f40413a;
                in.swiggy.koordinates.compass.core.b bVar6 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.tejas.feature.relevance.b bVar7 = (in.swiggy.android.tejas.feature.relevance.b) v2Var.l0.get();
                ICartServiceProvider iCartServiceProvider6 = (ICartServiceProvider) v2Var.f40423l.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.grouporder.a aVar12 = (in.swiggy.grouporder.a) w1Var.V1.get();
                IFeatureFlags iFeatureFlags5 = (IFeatureFlags) w1Var.f40463h.get();
                menuRoute4.getClass();
                bVar6.getClass();
                bVar7.getClass();
                iCartServiceProvider6.getClass();
                sharedPreferences2.getClass();
                aVar12.getClass();
                iFeatureFlags5.getClass();
                return new c9(bVar6, aVar12, iCartServiceProvider6, sharedPreferences2, menuRoute4, iFeatureFlags5, bVar7);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                w1 w1Var8 = j1Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var8.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var8.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) j1Var.C.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) j1Var.D.get(), (in.swiggy.android.tejas.commons.transformers.c) j1Var.E.get());
            case 61:
                return new n8(new in.swiggy.android.feature.menuv2.service.a((dagger.b) v2Var.c0.f27364a));
            case 62:
                w1 w1Var9 = v2Var.f40414c;
                return new in.swiggy.android.feature.landing.a((in.swiggy.android.repositories.interfaces.a) w1Var9.o.get(), (IFeatureFlags) w1Var9.f40463h.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.grouporder.data.usecase.b((in.swiggy.grouporder.data.repository.a) w1Var.v3.get());
            case 64:
                return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 65:
                AppCompatActivity appCompatActivity3 = (AppCompatActivity) j1Var.f39790i.get();
                dagger.a aVarA2 = dagger.internal.b.a(w1Var.F3);
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                j9 j9Var2 = (j9) v2Var.S.get();
                appCompatActivity3.getClass();
                aVarA2.getClass();
                kVar.getClass();
                j9Var2.getClass();
                return new u8(appCompatActivity3, kVar, aVarA2, j9Var2);
            case 66:
                AppCompatActivity appCompatActivity4 = (AppCompatActivity) j1Var.f39790i.get();
                appCompatActivity4.getClass();
                return new m8(appCompatActivity4);
            case 67:
                return new z7();
            case 68:
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.analytics.interfaces.a aVar13 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.commonsui.view.illustration.o oVar = (in.swiggy.android.commonsui.view.illustration.o) w1Var.E7.get();
                in.swiggy.android.flavour.asset.a aVar14 = (in.swiggy.android.flavour.asset.a) w1Var.v8.get();
                dagger.b bVar8 = (dagger.b) v2Var.u0.f27364a;
                kVar2.getClass();
                sharedPreferences3.getClass();
                aVar13.getClass();
                oVar.getClass();
                aVar14.getClass();
                bVar8.getClass();
                return new e8(bVar8, kVar2);
            case 69:
                MenuRoute menuRoute5 = v2Var.f40413a;
                w1 w1Var10 = v2Var.f40414c;
                return new p7(menuRoute5, (SharedPreferences) w1Var10.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get(), (in.swiggy.android.analytics.impl.a) w1Var10.Q.get(), (in.swiggy.android.commons.utils.a) w1Var10.f40467l.get(), w1Var10.A(), (in.swiggy.android.repositories.saveablecontexts.d) w1Var10.I5.get(), (in.swiggy.android.menucommons.datamodel.h1) v2Var.f40415d.F.get(), (in.swiggy.android.discovery.timetracker.a) w1Var10.oa.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                MenuRoute menuRoute6 = v2Var.f40413a;
                in.swiggy.koordinates.compass.core.b bVar9 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.tejas.feature.menu.usecase.impl.a aVar15 = (in.swiggy.android.tejas.feature.menu.usecase.impl.a) v2Var.x0.get();
                menuRoute6.getClass();
                bVar9.getClass();
                aVar15.getClass();
                return new p8(menuRoute6, aVar15, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar9).f85010f.getValue()).f84864a);
            case 71:
                return new in.swiggy.android.tejas.feature.menu.usecase.impl.a((in.swiggy.android.tejas.feature.menu.repository.interfaces.a) v2Var.f40421j.get());
            case 72:
                in.swiggy.koordinates.compass.core.b bVar10 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                in.swiggy.android.tejas.feature.relevance.b bVar11 = (in.swiggy.android.tejas.feature.relevance.b) v2Var.l0.get();
                in.swiggy.grouporder.a aVar16 = (in.swiggy.grouporder.a) w1Var.V1.get();
                bVar10.getClass();
                bVar11.getClass();
                aVar16.getClass();
                return new d9(bVar10, aVar16, bVar11);
            case 73:
                MenuRoute menuRoute7 = v2Var.f40413a;
                IFeatureFlags iFeatureFlags6 = (IFeatureFlags) w1Var.f40463h.get();
                menuRoute7.getClass();
                iFeatureFlags6.getClass();
                return new q7(iFeatureFlags6, menuRoute7);
            case 74:
                AppCompatActivity appCompatActivity5 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.cartkit.interfaces.a aVar17 = (in.swiggy.android.cartkit.interfaces.a) v2Var.T.get();
                j9 j9Var3 = (j9) v2Var.S.get();
                in.swiggy.android.dish.impl.c cVar4 = (in.swiggy.android.dish.impl.c) v2Var.U.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) v2Var.D.get();
                appCompatActivity5.getClass();
                aVar17.getClass();
                j9Var3.getClass();
                cVar4.getClass();
                kVar3.getClass();
                return new g8(appCompatActivity5, aVar17, kVar3, j9Var3, cVar4);
            case 75:
                AppCompatActivity appCompatActivity6 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.analytics.interfaces.a aVar18 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                SharedPreferences sharedPreferences4 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.commons.utils.a aVar19 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                j9 j9Var4 = (j9) v2Var.S.get();
                appCompatActivity6.getClass();
                kVar4.getClass();
                aVar18.getClass();
                sharedPreferences4.getClass();
                aVar19.getClass();
                j9Var4.getClass();
                return new h8(appCompatActivity6, kVar4, aVar18, sharedPreferences4, aVar19, j9Var4);
            case 76:
                AppCompatActivity appCompatActivity7 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.commonapp.navigator.d dVar2 = new in.swiggy.android.commonapp.navigator.d(i12);
                appCompatActivity7.getClass();
                return new u7(dVar2, appCompatActivity7);
            case 77:
                AppCompatActivity appCompatActivity8 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var5 = (j9) v2Var.S.get();
                appCompatActivity8.getClass();
                j9Var5.getClass();
                return new y7(appCompatActivity8, j9Var5);
            case 78:
                AppCompatActivity appCompatActivity9 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.koordinates.compass.core.b bVar12 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                MenuRoute menuRoute8 = v2Var.f40413a;
                j9 j9Var6 = (j9) v2Var.S.get();
                appCompatActivity9.getClass();
                bVar12.getClass();
                menuRoute8.getClass();
                j9Var6.getClass();
                return new x8(menuRoute8, appCompatActivity9, bVar12, j9Var6);
            case 79:
                AppCompatActivity appCompatActivity10 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var7 = (j9) v2Var.S.get();
                appCompatActivity10.getClass();
                j9Var7.getClass();
                return new w8(appCompatActivity10, j9Var7);
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                AppCompatActivity appCompatActivity11 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var8 = (j9) v2Var.S.get();
                appCompatActivity11.getClass();
                j9Var8.getClass();
                return new d8(appCompatActivity11, j9Var8);
            case 81:
                AppCompatActivity appCompatActivity12 = (AppCompatActivity) j1Var.f39790i.get();
                MenuRoute menuRoute9 = v2Var.f40413a;
                j9 j9Var9 = (j9) v2Var.S.get();
                appCompatActivity12.getClass();
                menuRoute9.getClass();
                j9Var9.getClass();
                return new v8(menuRoute9, appCompatActivity12, j9Var9);
            case 82:
                AppCompatActivity appCompatActivity13 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var10 = (j9) v2Var.S.get();
                appCompatActivity13.getClass();
                j9Var10.getClass();
                return new x7(appCompatActivity13, j9Var10);
            case 83:
                AppCompatActivity appCompatActivity14 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.analytics.interfaces.a aVar20 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                appCompatActivity14.getClass();
                aVar20.getClass();
                return new a8(appCompatActivity14, aVar20);
            case 84:
                AppCompatActivity appCompatActivity15 = (AppCompatActivity) j1Var.f39790i.get();
                appCompatActivity15.getClass();
                return new w7(appCompatActivity15);
            case 85:
                AppCompatActivity appCompatActivity16 = (AppCompatActivity) j1Var.f39790i.get();
                appCompatActivity16.getClass();
                return new c8(appCompatActivity16);
            case 86:
                AppCompatActivity appCompatActivity17 = (AppCompatActivity) j1Var.f39790i.get();
                appCompatActivity17.getClass();
                return new r7(appCompatActivity17);
            case 87:
                final AppCompatActivity appCompatActivity18 = (AppCompatActivity) j1Var.f39790i.get();
                final in.swiggy.android.cartkit.interfaces.a aVar21 = (in.swiggy.android.cartkit.interfaces.a) v2Var.T.get();
                final j9 j9Var11 = (j9) v2Var.S.get();
                final in.swiggy.android.dish.impl.c cVar5 = (in.swiggy.android.dish.impl.c) v2Var.U.get();
                final in.swiggy.android.listingkit.interfaces.k kVar5 = (in.swiggy.android.listingkit.interfaces.k) v2Var.D.get();
                appCompatActivity18.getClass();
                aVar21.getClass();
                j9Var11.getClass();
                cVar5.getClass();
                kVar5.getClass();
                return new in.swiggy.android.widget.dish.compose.kit.t() { // from class: in.swiggy.android.dagger.b8
                    @Override // in.swiggy.android.widget.dish.compose.kit.t
                    public final void a(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, Function0 function0) {
                        menuItem.getClass();
                        restaurant.getClass();
                        FragmentManager supportFragmentManager = appCompatActivity18.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        if (supportFragmentManager.isDestroyed() || supportFragmentManager.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment") != null) {
                            return;
                        }
                        int i14 = MenuItemDetailsBottomSheetV4Fragment.j2;
                        MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, aVar21, false, null, null, function0, null, null, null, null, false, null, kVar5, 130544);
                        menuItemDetailsBottomSheetV4FragmentM.i2 = cVar5;
                        menuItemDetailsBottomSheetV4FragmentM.y1 = j9Var11;
                        in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
                    }
                };
            case 88:
                w8 w8Var = (w8) v2Var.H0.get();
                w8Var.getClass();
                return new s7(w8Var);
            case 89:
                r6 r6Var2 = (r6) v2Var.d0.get();
                r6Var2.getClass();
                return new f8(r6Var2);
            case 90:
                ICartServiceProvider iCartServiceProvider7 = (ICartServiceProvider) v2Var.f40423l.get();
                in.swiggy.android.cartkit.interfaces.a aVar22 = (in.swiggy.android.cartkit.interfaces.a) v2Var.T.get();
                ImmutableSet immutableSet2 = (ImmutableSet) v2Var.N();
                iCartServiceProvider7.getClass();
                aVar22.getClass();
                return new p6(aVar22, iCartServiceProvider7, immutableSet2);
            case 91:
                AppCompatActivity appCompatActivity19 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var12 = (j9) v2Var.S.get();
                appCompatActivity19.getClass();
                j9Var12.getClass();
                return new q8(appCompatActivity19, j9Var12, (in.swiggy.android.feature.menuv2.viewmodel.i) new ViewModelProvider(appCompatActivity19).get(in.swiggy.android.feature.menuv2.viewmodel.i.class));
            case 92:
                AppCompatActivity appCompatActivity20 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var13 = (j9) v2Var.S.get();
                appCompatActivity20.getClass();
                j9Var13.getClass();
                return new z6(appCompatActivity20, j9Var13, i8);
            case 93:
                in.swiggy.android.cartkit.interfaces.a aVar23 = (in.swiggy.android.cartkit.interfaces.a) v2Var.T.get();
                aVar23.getClass();
                return new i8(aVar23);
            case 94:
                AppCompatActivity appCompatActivity21 = (AppCompatActivity) j1Var.f39790i.get();
                j9 j9Var14 = (j9) v2Var.S.get();
                appCompatActivity21.getClass();
                j9Var14.getClass();
                return new g9(appCompatActivity21, j9Var14);
            default:
                defpackage.e.d(i13);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object r() {
        x2 x2Var = (x2) this.f40046c;
        w2 w2Var = (w2) this.f40048e;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        w1 w1Var = this.b;
        int i3 = this.f40047d;
        switch (i3) {
            case 0:
                return new in.swiggy.android.compose.search.suggestion.k((in.swiggy.android.commonapp.search.compose.suggestion.e0) w2Var.f40469a.get(), (in.swiggy.android.commonapp.search.compose.suggestion.f0) w2Var.f40472e.get(), (in.swiggy.android.commonapp.search.compose.suggestion.g) w2Var.f40473f.get(), (w9) w2Var.f40474g.get(), (in.swiggy.android.commonapp.search.compose.suggestion.f) w2Var.f40475h.get(), (in.swiggy.android.commonapp.search.compose.suggestion.d) w2Var.f40477j.get(), (u9) w2Var.f40476i.get(), (t9) w2Var.f40478k.get(), (in.swiggy.android.commonapp.search.compose.analytics.c) w2Var.f40479l.get(), (in.swiggy.android.commonapp.search.compose.location.a) w2Var.f40480m.get(), (v9) w2Var.n.get(), (in.swiggy.android.widget.compose.kit.b2) w2Var.b.get());
            case 1:
                return new in.swiggy.android.commonapp.search.compose.suggestion.e0(x2Var.S(), (in.swiggy.android.commonapp.search.compose.suggestion.z) x2Var.r.get(), (in.swiggy.android.searchcommons.emoji.a) x2Var.s.get());
            case 2:
                Set set = (Set) w2Var.f40471d.get();
                in.swiggy.android.widget.compose.factory.a aVar = (in.swiggy.android.widget.compose.factory.a) x2Var.f40545g.get();
                in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                set.getClass();
                aVar.getClass();
                bVar.getClass();
                return new in.swiggy.android.commonapp.search.compose.suggestion.f0(set, aVar, bVar);
            case 3:
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) w2Var.b.get();
                in.swiggy.android.commonapp.search.compose.suggestion.a aVar3 = (in.swiggy.android.commonapp.search.compose.suggestion.a) w2Var.f40470c.get();
                in.swiggy.android.commonapp.search.compose.suggestion.a0 a0Var = (in.swiggy.android.commonapp.search.compose.suggestion.a0) x2Var.v.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.apputils.configurablerating.b bVarE = x2Var.e();
                aVar2.getClass();
                b2Var.getClass();
                aVar3.getClass();
                a0Var.getClass();
                cVar.getClass();
                iFeatureFlags.getClass();
                Set setU = kotlin.collections.x.U(new in.swiggy.android.commonapp.search.compose.suggestion.s[]{new in.swiggy.android.commonapp.search.compose.suggestion.x(new in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory.b(cVar, iFeatureFlags, bVarE), a0Var, aVar3), new in.swiggy.android.commonapp.search.compose.suggestion.c0(new in.swiggy.android.widget.label.compose.factory.b(aVar2, b2Var), a0Var), new in.swiggy.android.commonapp.search.compose.suggestion.x(new in.swiggy.android.widget.searchsuggestion.nudge.compose.factory.c(iFeatureFlags, cVar), a0Var, aVar3), new in.swiggy.android.commonapp.search.compose.suggestion.c0(new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory.b(), a0Var, aVar3), new in.swiggy.android.commonapp.search.compose.suggestion.c0(new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory.b(), a0Var, aVar3), new in.swiggy.android.commonapp.search.compose.suggestion.j(new in.swiggy.android.widget.label.compose.factory.b(aVar2, b2Var), a0Var, aVar2)});
                com.facebook.appevents.internal.e.i(setU);
                return setU;
            case 4:
                return new in.swiggy.android.widget.compose.kit.b2();
            case 5:
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.widget.compose.kit.b2 b2Var2 = (in.swiggy.android.widget.compose.kit.b2) w2Var.b.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                in.swiggy.android.commonapp.search.compose.suggestion.a0 a0Var2 = (in.swiggy.android.commonapp.search.compose.suggestion.a0) x2Var.v.get();
                aVar4.getClass();
                b2Var2.getClass();
                sharedPreferences.getClass();
                bVar2.getClass();
                a0Var2.getClass();
                return new in.swiggy.android.commonapp.search.compose.suggestion.a(aVar4, b2Var2, sharedPreferences, bVar2, a0Var2);
            case 6:
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.searchcommons.emoji.a aVar5 = (in.swiggy.android.searchcommons.emoji.a) x2Var.s.get();
                iFeatureFlags2.getClass();
                aVar5.getClass();
                return new in.swiggy.android.commonapp.search.compose.suggestion.g(iFeatureFlags2, aVar5);
            case 7:
                in.swiggy.koordinates.compass.core.b bVar3 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                bVar3.getClass();
                return new w9(bVar3, objArr == true ? 1 : 0);
            case 8:
                in.swiggy.android.lottieloader.k kVar = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
                kVar.getClass();
                return new in.swiggy.android.commonapp.search.compose.suggestion.f(kVar, new in.swiggy.android.widget.searchsuggestion.loading.compose.factory.a());
            case 9:
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                u9 u9Var = (u9) w2Var.f40476i.get();
                in.swiggy.android.commonapp.search.compose.suggestion.w wVar = (in.swiggy.android.commonapp.search.compose.suggestion.w) x2Var.D.get();
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                kVar2.getClass();
                u9Var.getClass();
                wVar.getClass();
                aVar6.getClass();
                return new in.swiggy.android.commonapp.search.compose.suggestion.d(kVar2, u9Var, new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr2 == true ? 1 : 0, 25), wVar, aVar6);
            case 10:
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                cVar2.getClass();
                return new u9(0, cVar2);
            case 11:
                IFeatureFlags iFeatureFlags3 = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.repositories.interfaces.b bVar4 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                iFeatureFlags3.getClass();
                bVar4.getClass();
                return new t9(iFeatureFlags3, bVar4, objArr3 == true ? 1 : 0);
            case 12:
                in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                in.swiggy.android.analytics.impl.a aVar8 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                aVar7.getClass();
                sharedPreferences2.getClass();
                c0Var.getClass();
                aVar8.getClass();
                return new in.swiggy.android.commonapp.search.compose.analytics.c(aVar7, sharedPreferences2, c0Var, aVar8);
            case 13:
                in.swiggy.koordinates.compass.core.b bVar5 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                bVar5.getClass();
                return new in.swiggy.android.commonapp.search.compose.location.a(bVar5);
            case 14:
                IFeatureFlags iFeatureFlags4 = (IFeatureFlags) w1Var.f40463h.get();
                iFeatureFlags4.getClass();
                return new v9(i2, iFeatureFlags4);
            default:
                defpackage.e.d(i3);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object s() {
        j1 j1Var = (j1) this.f40046c;
        x2 x2Var = (x2) this.f40048e;
        int i2 = 27;
        int i3 = 2;
        int i4 = 3;
        int i5 = 25;
        int i6 = 1;
        boolean z = false;
        w1 w1Var = this.b;
        int i7 = this.f40047d;
        switch (i7) {
            case 0:
                return new in.swiggy.android.widget.compose.factory.a(x2Var.b0());
            case 1:
                return i9.x((Context) w1Var.f40460e.get());
            case 2:
                return i9.u();
            case 3:
                return new in.swiggy.android.compose.search.state.l(x2Var.f40540a, (in.swiggy.android.commonapp.search.compose.presearch.e) x2Var.f40546h.get(), (in.swiggy.android.commonapp.search.compose.presearch.d) x2Var.f40551m.get(), (in.swiggy.android.commonapp.search.compose.presearch.c) x2Var.n.get(), (in.swiggy.android.commonapp.search.compose.location.a) x2Var.o.get(), (in.swiggy.android.commonapp.search.compose.entry.a) x2Var.p.get(), (in.swiggy.android.commonapp.search.compose.analytics.c) x2Var.q.get(), (in.swiggy.android.commonapp.search.compose.suggestion.e0) x2Var.t.get(), (in.swiggy.android.commonapp.search.compose.suggestion.f0) x2Var.y.get(), (in.swiggy.android.commonapp.search.compose.suggestion.g) x2Var.z.get(), (w9) x2Var.A.get(), (in.swiggy.android.commonapp.search.compose.suggestion.f) x2Var.B.get(), (in.swiggy.android.commonapp.search.compose.suggestion.d) x2Var.E.get(), (u9) x2Var.C.get(), x2Var.X(), x2Var.U(), (in.swiggy.android.commonapp.search.compose.result.n0) x2Var.H.get(), (in.swiggy.android.compose.search.result.d0) x2Var.N.get(), (in.swiggy.android.commonapp.search.compose.result.d0) x2Var.s0.get(), (in.swiggy.android.commonapp.search.compose.result.q) x2Var.t0.get(), (in.swiggy.android.commonapp.search.compose.result.q) x2Var.t0.get(), (in.swiggy.android.commonapp.search.compose.result.h0) x2Var.w0.get(), x2Var.Q(), (in.swiggy.android.commonapp.search.compose.result.filters.l) x2Var.x0.get(), (in.swiggy.android.commonapp.search.compose.result.filters.k) x2Var.y0.get(), (in.swiggy.android.commonapp.search.compose.result.overlays.a) x2Var.A0.get(), (in.swiggy.android.commonapp.search.compose.result.overlays.n) x2Var.B0.get(), (in.swiggy.android.commonapp.search.compose.result.overlays.o) x2Var.C0.get(), (in.swiggy.android.commonapp.search.compose.result.overlays.k) x2Var.E0.get(), (in.swiggy.android.commonapp.search.compose.result.overlays.f) x2Var.F0.get(), x2Var.P(), (in.swiggy.android.commonapp.search.compose.result.veg.b) x2Var.G.get(), (in.swiggy.android.commonapp.search.compose.result.g) x2Var.M.get(), x2Var.W(), x2Var.Y(), (in.swiggy.android.widget.compose.kit.b2) x2Var.w.get());
            case 4:
                return new in.swiggy.android.commonapp.search.compose.presearch.e((in.swiggy.android.searchlandingkit.db.a) w1Var.Nb.get(), dagger.internal.b.a(w1Var.Q2), (IFeatureFlags) w1Var.f40463h.get());
            case 5:
                return i9.t(x2Var.z(), (in.swiggy.android.compose.search.navigation.l) x2Var.f40550l.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 6:
                return new in.swiggy.android.compose.search.navigation.l((in.swiggy.android.listingkit.interfaces.k) x2Var.f40548j.get(), new in.swiggy.android.compose.search.navigation.m(), (in.swiggy.android.compose.search.navigation.k0) x2Var.f40549k.get());
            case 7:
                return i9.n((in.swiggy.android.mndutils.interfaces.p) x2Var.f40547i.get());
            case 8:
                return k9.r((in.swiggy.android.feature.web.a) w1Var.e1.get(), (AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), x2Var.b);
            case 9:
                return new in.swiggy.android.compose.search.navigation.k0(x2Var.f40540a);
            case 10:
                return k9.x(new in.swiggy.android.searchlanding.repository.a(x2Var.S()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), x2Var.z(), (in.swiggy.android.compose.search.navigation.l) x2Var.f40550l.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 11:
                return new in.swiggy.android.commonapp.search.compose.location.a((in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 12:
                return new in.swiggy.android.commonapp.search.compose.entry.a((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 13:
                return new in.swiggy.android.commonapp.search.compose.analytics.c((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get());
            case 14:
                return new in.swiggy.android.commonapp.search.compose.suggestion.e0(x2Var.S(), (in.swiggy.android.commonapp.search.compose.suggestion.z) x2Var.r.get(), (in.swiggy.android.searchcommons.emoji.a) x2Var.s.get());
            case 15:
                return da.j();
            case 16:
                return i9.w((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (Context) w1Var.f40460e.get());
            case 17:
                return new in.swiggy.android.commonapp.search.compose.suggestion.f0(x2Var.d0(), (in.swiggy.android.widget.compose.factory.a) x2Var.f40545g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 18:
                return i9.A((String) x2Var.u.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "presearch";
            case 20:
                return new in.swiggy.android.commonapp.search.compose.suggestion.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) x2Var.w.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.commonapp.search.compose.suggestion.a0) x2Var.v.get());
            case 21:
                return k9.C();
            case 22:
                return new in.swiggy.android.commonapp.search.compose.suggestion.g((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.searchcommons.emoji.a) x2Var.s.get());
            case 23:
                return da.h((in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 24:
                return new in.swiggy.android.commonapp.search.compose.suggestion.f((in.swiggy.android.lottieloader.k) w1Var.M2.get(), new in.swiggy.android.widget.searchsuggestion.loading.compose.factory.a());
            case 25:
                return new in.swiggy.android.commonapp.search.compose.suggestion.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (u9) x2Var.C.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(i5), (in.swiggy.android.commonapp.search.compose.suggestion.w) x2Var.D.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 26:
                return i9.z((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return da.i();
            case 28:
                return new in.swiggy.android.commonapp.search.compose.result.veg.b((Application) w1Var.f40460e.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), ((Boolean) x2Var.F.get()).booleanValue());
            case 29:
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                c0Var.getClass();
                return Boolean.valueOf(c0Var.e());
            case 30:
                return new in.swiggy.android.commonapp.search.compose.result.n0(x2Var.S(), j1Var.a());
            case 31:
                return i9.y((in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get(), (ICartServiceProvider) x2Var.I.get(), (in.swiggy.android.listingkit.interfaces.k) x2Var.f40548j.get(), (in.swiggy.android.commonapp.search.compose.result.filters.b) x2Var.K.get(), w1Var.u(), (in.swiggy.android.commonapp.search.compose.result.veg.b) x2Var.G.get(), (in.swiggy.android.commonapp.search.compose.result.g) x2Var.M.get(), (SearchEntryPoint) x2Var.L.get(), ((Boolean) x2Var.F.get()).booleanValue());
            case 32:
                return k9.p((IMroCartService) w1Var.p0.get(), x2Var.b);
            case 33:
                Context context = (Context) w1Var.f40460e.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
                in.swiggy.android.commons.utils.e eVar2 = in.swiggy.android.commons.utils.e.f31961a;
                return da.f(context, aVar, kVar, cVar, sharedPreferences, jVar, x2Var.e0());
            case 34:
                fa faVar = (fa) w1Var.r8.get();
                faVar.getClass();
                return ((o6) faVar).H();
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.commonapp.search.compose.result.g((SearchEntryPoint) x2Var.L.get());
            case 36:
                return da.g(x2Var.f40540a);
            case 37:
                return new in.swiggy.android.commonapp.search.compose.result.d0(x2Var.c0(), (in.swiggy.android.widget.compose.factory.a) x2Var.f40545g.get(), x2Var.N(), x2Var.K(), (in.swiggy.android.commonapp.search.compose.result.p) x2Var.R.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.commonapp.search.compose.result.t) x2Var.O.get(), (Set) x2Var.T.get(), (in.swiggy.android.widget.compose.kit.b2) x2Var.w.get(), ((Boolean) x2Var.F.get()).booleanValue(), x2Var.a0(), (in.swiggy.android.commonapp.search.compose.result.filters.b) x2Var.K.get(), w1Var.u(), x2Var.T(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (io.reactivex.internal.disposables.a) x2Var.X.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 38:
                return new in.swiggy.android.commonapp.search.compose.result.t();
            case 39:
                return new in.swiggy.android.commonapp.search.compose.result.j((in.swiggy.android.listingkit.interfaces.x) x2Var.O.get(), 0);
            case 40:
                return new in.swiggy.android.commonapp.search.compose.result.p((ICartServiceProvider) x2Var.I.get(), (IMroCartService) w1Var.p0.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.listingkit.interfaces.x) x2Var.O.get(), x2Var.G(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.compose.search.cart.a) x2Var.Q.get(), (in.swiggy.android.commonapp.search.compose.result.g) x2Var.M.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return i9.v();
            case 42:
                in.swiggy.android.widget.rig.compose.factory.m mVarN = x2Var.N();
                w1 w1Var2 = x2Var.f40541c;
                return ImmutableSet.u(mVarN, x2Var.K(), x2Var.J(), x2Var.j0(), new in.swiggy.android.widget.restaurant.card.compose.factory.x((in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), new in.swiggy.android.commonapp.search.compose.result.l0(0)), new in.swiggy.android.widget.masthead.compose.factory.b(dagger.internal.b.a(x2Var.T)), x2Var.n(), new in.swiggy.android.widget.end.image.compose.factory.a(), x2Var.h0(), x2Var.B(), x2Var.j(), x2Var.f0(), x2Var.d(), x2Var.E(), x2Var.a(), x2Var.b(), x2Var.x(), x2Var.f(), x2Var.F(), x2Var.i0(), x2Var.m(), x2Var.L(), x2Var.g(), x2Var.g0(), x2Var.y(), x2Var.c(), x2Var.k(), x2Var.i(), x2Var.H(), x2Var.s(), x2Var.t(), x2Var.v(), x2Var.u(), x2Var.I(), x2Var.M(), x2Var.q(), x2Var.r(), x2Var.C(), x2Var.o(), x2Var.p(), new in.swiggy.android.widget.searchsuggestion.nudge.compose.factory.c((IFeatureFlags) w1Var2.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get()), new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory.b(), new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory.b(), new in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory.b((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (IFeatureFlags) w1Var2.f40463h.get(), x2Var.e()));
            case 43:
                SearchRoute searchRoute = x2Var.f40540a;
                searchRoute.getClass();
                in.swiggy.android.searchutils.a aVar2 = SearchEntryPoint.Companion;
                String str = searchRoute.b;
                aVar2.getClass();
                SearchEntryPoint searchEntryPointA = in.swiggy.android.searchutils.a.a(str);
                searchEntryPointA.getClass();
                int i8 = in.swiggy.android.searchutils.b.b[searchEntryPointA.ordinal()];
                if (i8 == 1) {
                    return "DO-presearch";
                }
                if (i8 == 2) {
                    return "DO-Event-presearch";
                }
                if (i8 == 3) {
                    return "store-menu-pre-search-instamart";
                }
                if (i8 != 4) {
                    return i8 != 5 ? "presearch" : "presearch-gifting";
                }
                return "irctc_food_screen";
            case 44:
                in.swiggy.android.mxn.analytics.c cVar2 = (in.swiggy.android.mxn.analytics.c) x2Var.U.get();
                cVar2.getClass();
                return cVar2;
            case 45:
                String str2 = (String) x2Var.S.get();
                str2.getClass();
                return new in.swiggy.android.mxn.analytics.c(str2);
            case 46:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 47:
                return new io.reactivex.disposables.a();
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 49:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 50:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 51:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.a((Context) w1Var.f40460e.f27364a);
            case 52:
                return new in.swiggy.android.widget.dynamic.widget.compose.factory.b(w1Var.M(), dagger.internal.b.a(w1Var.N));
            case 53:
                AppCompatActivity appCompatActivity = (AppCompatActivity) x2Var.f40542d.f39790i.get();
                w1 w1Var3 = x2Var.f40541c;
                in.swiggy.android.mvvm.services.g gVar = new in.swiggy.android.mvvm.services.g(appCompatActivity, (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.analytics.impl.a) w1Var3.Q.get(), (SharedPreferences) w1Var3.f40459d.get(), new in.swiggy.android.customisationsheets.cart.b(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get(), (in.swiggy.android.commoninterfaces.f) x2Var.d0.get(), (in.swiggy.android.differentialapps.b) w1Var3.s.get(), (in.swiggy.android.repositories.cart.interfaces.c) w1Var3.W1.get(), (ICartServiceProvider) x2Var.I.get());
                gVar.p = (in.swiggy.android.repositories.cart.interfaces.f) w1Var3.X1.get();
                gVar.q = w1Var3.k0();
                gVar.u = (in.swiggy.android.apputils.f) w1Var3.H5.get();
                Optional.of(new in.swiggy.android.commonapp.navigator.n());
                gVar.v = (in.swiggy.grouporder.m) w1Var3.w3.get();
                j9 j9Var = (j9) x2Var.i0.get();
                j9Var.getClass();
                gVar.f57934j = j9Var;
                return gVar;
            case 54:
                String str3 = (String) x2Var.S.get();
                str3.getClass();
                return new e7(str3, 1);
            case 55:
                return i9.s(x2Var.h0);
            case 56:
                x2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(100);
                w1 w1Var4 = x2Var.f40541c;
                n0VarA.b(MultiVariantItemImageHalfCard.class, w1Var4.I3);
                n0VarA.b(ChatBubbleService.class, w1Var4.J3);
                n0VarA.b(ForgotPasswordOTPActivityV2.class, w1Var4.K3);
                n0VarA.b(LoginActivity.class, w1Var4.L3);
                n0VarA.b(AddressActivityV5.class, w1Var4.M3);
                n0VarA.b(SearchLocationActivityV3.class, w1Var4.N3);
                n0VarA.b(RequestAddressActivity.class, w1Var4.O3);
                n0VarA.b(AddressFormActivityV2.class, w1Var4.P3);
                n0VarA.b(OrderDetailsActivity.class, w1Var4.Q3);
                n0VarA.b(SignUpActivityV2.class, w1Var4.R3);
                n0VarA.b(SettingsActivity.class, w1Var4.S3);
                n0VarA.b(LoginLimitErrorActivity.class, w1Var4.T3);
                n0VarA.b(WebviewActivity.class, w1Var4.U3);
                n0VarA.b(MultiChatActivity.class, w1Var4.V3);
                n0VarA.b(DeepLinkActivity.class, w1Var4.W3);
                n0VarA.b(ForceUpdateActivity.class, w1Var4.X3);
                n0VarA.b(FullScreenVideoActivityV2.class, w1Var4.Y3);
                n0VarA.b(AccountContainerActivity.class, w1Var4.Z3);
                n0VarA.b(DynamicWidgetFragment.class, w1Var4.a4);
                n0VarA.b(IndividualItemsBottomSheet.class, w1Var4.b4);
                n0VarA.b(SystemCheckActivity.class, w1Var4.c4);
                n0VarA.b(SettingsUpdateActivity.class, w1Var4.d4);
                n0VarA.b(AddressActivityV2.class, w1Var4.e4);
                n0VarA.b(EditReceiverDetailsFragment.class, w1Var4.f4);
                n0VarA.b(PrintActivity.class, w1Var4.g4);
                n0VarA.b(PrintDocumentActivity.class, w1Var4.h4);
                n0VarA.b(RatingSampleHalfCardFragment.class, w1Var4.i4);
                n0VarA.b(LoginActivityV2.class, w1Var4.j4);
                n0VarA.b(SearchOnReorderActivity.class, w1Var4.k4);
                n0VarA.b(FiltersActivityV3.class, w1Var4.l4);
                n0VarA.b(ReelsActivity.class, w1Var4.m4);
                n0VarA.b(HomeActivity.class, w1Var4.n4);
                n0VarA.b(ViewCartLynxActivity.class, w1Var4.o4);
                n0VarA.b(TrackOrderActivity.class, w1Var4.p4);
                n0VarA.b(CombinedInventoryActivity.class, w1Var4.q4);
                n0VarA.b(DineoutScenesActivity.class, w1Var4.r4);
                n0VarA.b(InstamartRatingActivity.class, w1Var4.s4);
                n0VarA.b(RatingActivity.class, w1Var4.t4);
                n0VarA.b(DashActivity.class, w1Var4.u4);
                n0VarA.b(FullScreenVideoActivity.class, w1Var4.v4);
                n0VarA.b(FullScreenPortraitVideoActivity.class, w1Var4.w4);
                n0VarA.b(IMLauncherActivity.class, w1Var4.x4);
                n0VarA.b(LandingCollectionListingActivity.class, w1Var4.y4);
                n0VarA.b(CollectionActivity.class, w1Var4.z4);
                n0VarA.b(IrctcActivity.class, w1Var4.A4);
                n0VarA.b(LynxActivity.class, w1Var4.B4);
                n0VarA.b(LynxActivityTransparent.class, w1Var4.C4);
                n0VarA.b(SearchActivity.class, w1Var4.D4);
                n0VarA.b(SeoDeeplinkCoordinatorActivity.class, w1Var4.E4);
                n0VarA.b(InstamartProductDescriptionActivity.class, w1Var4.F4);
                n0VarA.b(MenuV2Activity.class, w1Var4.G4);
                n0VarA.b(SuggesterActivity.class, w1Var4.H4);
                n0VarA.b(FileStorageListingActivity.class, w1Var4.I4);
                n0VarA.b(ScratchCardsActivity.class, w1Var4.J4);
                n0VarA.b(UserPhoneNumberConsentActivity.class, w1Var4.K4);
                n0VarA.b(ThemeDropPopupDialog.class, w1Var4.L4);
                n0VarA.b(FtuePopupDialog.class, w1Var4.M4);
                n0VarA.b(ReferralActivity.class, w1Var4.N4);
                n0VarA.b(ReferralXMLActivity.class, w1Var4.O4);
                n0VarA.b(ReferralSearchActivity.class, w1Var4.P4);
                n0VarA.b(LatLngCorrectionActivity.class, w1Var4.Q4);
                n0VarA.b(BookingCardListActivity.class, w1Var4.R4);
                n0VarA.b(ShoppingListActivity.class, w1Var4.S4);
                n0VarA.b(QuickOverlayActivity.class, w1Var4.T4);
                n0VarA.b(IMPdpActivity.class, w1Var4.U4);
                n0VarA.b(DataShareActivity.class, w1Var4.V4);
                n0VarA.b(MiniOverlayWrapperActivity.class, w1Var4.W4);
                n0VarA.b(ShoppingListSearchActivity.class, w1Var4.X4);
                n0VarA.b(ShoppingListV2Activity.class, w1Var4.Y4);
                n0VarA.b(ImReelsActivity.class, w1Var4.Z4);
                n0VarA.b(ImBlockingLoaderActivity.class, w1Var4.a5);
                n0VarA.b(ComposeHostActivity.class, w1Var4.b5);
                n0VarA.b(InstamartPrintComposeHostActivity.class, w1Var4.c5);
                n0VarA.b(DineoutMenuActivity.class, w1Var4.d5);
                n0VarA.b(DineoutGalleryActivity.class, w1Var4.e5);
                n0VarA.b(ChatBotScreenActivity.class, w1Var4.f5);
                n0VarA.b(PayBillDineoutActivity.class, w1Var4.g5);
                n0VarA.b(DineoutRestaurantDetailActivity.class, w1Var4.h5);
                n0VarA.b(EventsDetailActivity.class, w1Var4.i5);
                n0VarA.b(ContactPickerActivity.class, w1Var4.j5);
                n0VarA.b(DoDigitalMenuActivity.class, w1Var4.k5);
                n0VarA.b(AppUpdateBroadcastReceiver.class, w1Var4.l5);
                n0VarA.b(ChatNotificationReplyReceiver.class, w1Var4.m5);
                n0VarA.b(MenuSharedReceiver.class, w1Var4.n5);
                j1 j1Var2 = x2Var.f40542d;
                n0VarA.b(RestaurantListingFragment.class, j1Var2.o);
                n0VarA.b(V2CustomizationHalfFragment.class, j1Var2.p);
                n0VarA.b(V2ProgressiveCustomizationFragment.class, j1Var2.q);
                n0VarA.b(SingleStepCustomizationFragment.class, j1Var2.r);
                n0VarA.b(ComboCustomisationBottomSheet.class, j1Var2.s);
                n0VarA.b(MenuItemDetailsBottomSheetV4Fragment.class, j1Var2.t);
                n0VarA.b(MenuItemDetailsBottomSheetFragmentV2.class, j1Var2.u);
                n0VarA.b(OfferInfoPopupFragment.class, j1Var2.v);
                n0VarA.b(VegPopupSelectionFragment.class, j1Var2.w);
                n0VarA.b(ItemQuantityHalfCardBottomSheet.class, j1Var2.x);
                n0VarA.b(SaveRecipientDetailsBottomDialogFragment.class, j1Var2.y);
                n0VarA.b(DirectionsToReachBottomDialogFragment.class, j1Var2.z);
                n0VarA.b(DeleteVDConfirmationDialogFragment.class, j1Var2.A);
                n0VarA.b(VoiceSearchHalfCardFragment.class, x2Var.e0);
                n0VarA.b(MenuOutletSelectorFragment.class, x2Var.f0);
                n0VarA.b(MenuComboPdpFragment.class, x2Var.g0);
                return new dagger.android.c(n0VarA.a(), ImmutableMap.k());
            case 57:
                return new f5(w1Var, j1Var, x2Var, i3);
            case 58:
                return new f5(w1Var, j1Var, x2Var, i6);
            case 59:
                return new f5(w1Var, j1Var, x2Var, null == true ? 1 : 0);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return k9.y((AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.cartkit.interfaces.a) x2Var.j0.get(), (j9) x2Var.i0.get(), (in.swiggy.android.listingkit.interfaces.k) x2Var.f40548j.get(), Optional.empty());
            case 61:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar3 = x2Var.l0;
                w1 w1Var5 = x2Var.f40541c;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), (in.swiggy.android.tejas.api.c) x2Var.m0.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(null == true ? 1 : 0, i4), (IFeatureFlags) w1Var.f40463h.get());
            case 62:
                return da.b((fa) w1Var.r8.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return i9.h((fa) w1Var.r8.get());
            case 64:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case 65:
                return new in.swiggy.android.widget.stacked.widget.compose.factory.a();
            case 66:
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) x2Var.I.get();
                in.swiggy.android.cartkit.interfaces.a aVar3 = (in.swiggy.android.cartkit.interfaces.a) x2Var.j0.get();
                ImmutableSet immutableSetO = ImmutableSet.o();
                iCartServiceProvider.getClass();
                aVar3.getClass();
                immutableSetO.getClass();
                return new r6(aVar3, iCartServiceProvider, immutableSetO);
            case 67:
                return new in.swiggy.android.commonapp.search.compose.result.q((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, i5), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commonsui.view.illustration.o) w1Var.E7.get());
            case 68:
                return new in.swiggy.android.commonapp.search.compose.result.h0((in.swiggy.android.lottieloader.k) w1Var.M2.get(), new in.swiggy.android.widget.searchlanding.loading.compose.factory.a(), w1Var.u(), new in.swiggy.android.searchresults.aisearchloader.f((IFeatureFlags) x2Var.f40541c.f40463h.get()), (in.swiggy.android.searchresults.aisearchloader.g) x2Var.v0.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get());
            case 69:
                return new in.swiggy.android.searchresults.aisearchloader.g(new in.swiggy.android.searchresults.aisearchloader.f((IFeatureFlags) x2Var.f40541c.f40463h.get()), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.apputils.relevance.a) x2Var.u0.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
            case 71:
                return new in.swiggy.android.commonapp.search.compose.result.filters.l(x2Var.e0(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (Application) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 72:
                return new in.swiggy.android.commonapp.search.compose.result.filters.k((in.swiggy.android.smart_filters.f) w1Var.g3.get());
            case 73:
                return new in.swiggy.android.commonapp.search.compose.result.overlays.a((in.swiggy.android.searchresults.n) x2Var.z0.get(), (SharedPreferences) w1Var.f40459d.get(), (Application) w1Var.f40460e.f27364a, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 74:
                return new in.swiggy.android.searchresults.n((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 75:
                return new in.swiggy.android.commonapp.search.compose.result.overlays.n((io.reactivex.processors.c) w1Var.W8.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 76:
                return new in.swiggy.android.commonapp.search.compose.result.overlays.o((in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commonapp.search.compose.result.t) x2Var.O.get(), (SharedPreferences) w1Var.f40459d.get());
            case 77:
                Context context2 = (Context) w1Var.f40460e.f27364a;
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonapp.navigator.d dVar = new in.swiggy.android.commonapp.navigator.d(i2);
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.f fVar = (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.c cVar4 = (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get();
                in.swiggy.android.overlay.handler.b bVar2 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar4 = (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) x2Var.D0.get();
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.discovery.contextualtrigger.triggers.l lVar = (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get();
                in.swiggy.android.discovery.trackers.b bVar3 = (in.swiggy.android.discovery.trackers.b) w1Var.pa.get();
                context2.getClass();
                sharedPreferences2.getClass();
                kVar2.getClass();
                cVar3.getClass();
                bVar.getClass();
                fVar.getClass();
                cVar4.getClass();
                bVar2.getClass();
                aVar4.getClass();
                aVar5.getClass();
                lVar.getClass();
                bVar3.getClass();
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar2 = new in.swiggy.android.discovery.contextualtrigger.triggers.d(kVar2);
                dVar2.f41726k.invoke(0);
                in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar5 = new in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c(dVar2, fVar, bVar2, cVar4, new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar), dVar, cVar3, ContextualTriggerScreen.SEARCH, null);
                Context applicationContext = context2.getApplicationContext();
                applicationContext.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.overlays.k(cVar5, aVar4, aVar5, new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences2, applicationContext, cVar3), kVar2.getString(in.swiggy.android.commonsui.ui.n.close), lVar, bVar3);
            case 78:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 79:
                return new in.swiggy.android.commonapp.search.compose.result.overlays.f((Application) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.feature.search.modular.provider.a) w1Var.Kb.get(), (in.swiggy.android.commonapp.search.compose.result.veg.b) x2Var.G.get(), x2Var.f40540a);
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.tejas.im.feature.g((IInstamartApi) w1Var.z3.get());
            case 81:
                return new in.swiggy.android.compose.search.cart.h((ICartServiceProvider) x2Var.I.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.croutonFramework.a) w1Var.v9.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (aa) x2Var.I0.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 82:
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.menupage.d dVar3 = (in.swiggy.android.menupage.d) w1Var.i3.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) x2Var.f40548j.get();
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                appCompatActivity2.getClass();
                dVar3.getClass();
                kVar3.getClass();
                sharedPreferences3.getClass();
                return new aa(dVar3, appCompatActivity2, kVar3, sharedPreferences3);
            case 83:
                return new in.swiggy.android.compose.mrocart.x((ICartServiceProvider) x2Var.I.get(), (IMroCartService) w1Var.p0.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.compose.mrocart.j) x2Var.K0.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.compose.mrocart.i) x2Var.L0.get());
            case 84:
                AppCompatActivity appCompatActivity3 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.menupage.d dVar4 = (in.swiggy.android.menupage.d) w1Var.i3.get();
                in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) x2Var.f40548j.get();
                SharedPreferences sharedPreferences4 = (SharedPreferences) w1Var.f40459d.get();
                appCompatActivity3.getClass();
                dVar4.getClass();
                kVar4.getClass();
                sharedPreferences4.getClass();
                return new ca(dVar4, appCompatActivity3, kVar4, sharedPreferences4);
            case 85:
                return new in.swiggy.android.compose.mrocart.i("explore", "Search", "Cart_Crouton_Searchpage", "explore");
            case 86:
                return new in.swiggy.android.commonapp.search.compose.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get(), (SearchEntryPoint) x2Var.L.get());
            case 87:
                return new in.swiggy.android.commonapp.search.compose.voice.b((AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.permission.b) j1Var.H.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (j9) x2Var.i0.get());
            case 88:
                AppCompatActivity appCompatActivity4 = (AppCompatActivity) j1Var.f39790i.get();
                in.swiggy.android.restaurantlistingpage.navigator.a aVar6 = new in.swiggy.android.restaurantlistingpage.navigator.a();
                aVar6.f62864a = dagger.internal.b.a(x2Var.f40542d.I);
                return new in.swiggy.android.commonapp.search.compose.result.actions.e(appCompatActivity4, aVar6, x2Var.f40540a);
            case 89:
                return new in.swiggy.android.commonapp.search.compose.result.f((AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.listingkit.interfaces.k) x2Var.f40548j.get(), (in.swiggy.android.cartkit.interfaces.a) x2Var.j0.get(), (j9) x2Var.i0.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (dagger.b) x2Var.Q0.f27364a, (in.swiggy.android.commonapp.search.compose.result.actions.e) x2Var.P0.get());
            default:
                defpackage.e.d(i7);
                return null;
        }
    }

    private final Object t() {
        x2 x2Var = (x2) this.f40046c;
        com.google.android.gms.maps.l lVar = (com.google.android.gms.maps.l) this.f40048e;
        int i2 = this.f40047d;
        switch (i2) {
            case 0:
                return new in.swiggy.android.compose.search.presearch.i((in.swiggy.android.commonapp.search.compose.presearch.e) ((dagger.internal.e) lVar.f21194c).get(), (in.swiggy.android.commonapp.search.compose.presearch.d) ((dagger.internal.e) lVar.f21197f).get(), (in.swiggy.android.commonapp.search.compose.presearch.c) ((dagger.internal.e) lVar.f21198g).get(), (in.swiggy.android.commonapp.search.compose.location.a) ((dagger.internal.e) lVar.f21199h).get(), (in.swiggy.android.widget.compose.kit.b2) ((dagger.internal.e) lVar.f21195d).get());
            case 1:
                w1 w1Var = x2Var.f40541c;
                return new in.swiggy.android.commonapp.search.compose.presearch.e((in.swiggy.android.searchlandingkit.db.a) w1Var.Nb.get(), dagger.internal.b.a(w1Var.Q2), (IFeatureFlags) w1Var.f40463h.get());
            case 2:
                in.swiggy.android.web.intentChooser.b bVarZ = x2Var.z();
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) ((dagger.internal.e) lVar.f21196e).get();
                w1 w1Var2 = this.b;
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var2.f40463h.get();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                kVar.getClass();
                iFeatureFlags.getClass();
                kVar2.getClass();
                return new in.swiggy.android.commonapp.search.compose.presearch.d(bVarZ, kVar, iFeatureFlags, kVar2);
            case 3:
                in.swiggy.android.widget.compose.kit.b2 b2Var = (in.swiggy.android.widget.compose.kit.b2) ((dagger.internal.e) lVar.f21195d).get();
                b2Var.getClass();
                return new o9(b2Var);
            case 4:
                return new in.swiggy.android.widget.compose.kit.b2();
            case 5:
                x2 x2Var2 = (x2) lVar.b;
                in.swiggy.android.searchlanding.repository.a aVar = new in.swiggy.android.searchlanding.repository.a(x2Var2.S());
                w1 w1Var3 = (w1) lVar.f21193a;
                return new in.swiggy.android.commonapp.search.compose.presearch.c(aVar, (in.swiggy.koordinates.compass.core.b) w1Var3.v.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), (IFeatureFlags) w1Var3.f40463h.get(), x2Var2.z(), (in.swiggy.android.listingkit.interfaces.k) ((dagger.internal.e) lVar.f21196e).get(), (in.swiggy.android.instamart.repository.k) w1Var3.Y.get());
            case 6:
                in.swiggy.android.commonapp.search.compose.location.a aVar2 = (in.swiggy.android.commonapp.search.compose.location.a) x2Var.o.get();
                aVar2.getClass();
                return aVar2;
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object u() {
        l lVar = (l) this.f40048e;
        w1 w1Var = lVar.b;
        w1 w1Var2 = this.b;
        int i2 = this.f40047d;
        if (i2 == 0) {
            return new in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j((GiftCardCustomizationLaunchParams) lVar.f39848c.get(), new in.swiggy.android.compose.instamart.giftcard.customization.data.n(new in.swiggy.android.compose.instamart.giftcard.customization.data.l((in.swiggy.android.instamart.repository.e) ((o0) lVar.f39852g).get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get())), (in.swiggy.android.imCart.y) w1Var2.E3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.koordinates.compass.core.b) w1Var2.v.get(), dagger.internal.b.a(((s3) this.f40046c).r), (dagger.b) ((dagger.internal.c) lVar.f39854i).f27364a);
        }
        if (i2 == 1) {
            GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = (GiftCardCustomizationHybridFragment) lVar.f39850e;
            giftCardCustomizationHybridFragment.getClass();
            GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParamsF = androidx.camera.camera2.internal.t1.f(giftCardCustomizationHybridFragment.getArguments());
            if (giftCardCustomizationLaunchParamsF != null) {
                return giftCardCustomizationLaunchParamsF;
            }
            defpackage.e.f("GiftCardCustomizationHybridFragment requires valid launch params");
            return null;
        }
        int i3 = 3;
        if (i2 == 2) {
            return new in.swiggy.android.instamart.repository.e(w1Var2.G(), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) lVar.f39849d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), (in.swiggy.android.tejas.api.c) lVar.f39853h.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i3), (IFeatureFlags) w1Var2.f40463h.get());
        }
        if (i2 == 3) {
            return da.b((fa) w1Var2.r8.get());
        }
        if (i2 == 4) {
            return i9.h((fa) w1Var2.r8.get());
        }
        defpackage.e.d(i2);
        return null;
    }

    private final Object v() {
        int i2 = this.f40047d;
        int i3 = i2 / 100;
        if (i3 == 0) {
            return C();
        }
        if (i3 != 1) {
            defpackage.e.d(i2);
            return null;
        }
        m3 m3Var = (m3) this.f40046c;
        c3 c3Var = (c3) this.f40048e;
        w1 w1Var = this.b;
        switch (i2) {
            case 100:
                return in.swiggy.android.dagger.gifting.a.p((in.swiggy.android.discovery.contextualtrigger.triggers.d) m3Var.B3.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.g) c3Var.R4.get(), new in.swiggy.android.commonapp.navigator.d(27), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 101:
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                bVar.getClass();
                return new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar);
            case 102:
                return new in.swiggy.android.feature.listing.mutator.c(ImmutableSet.p((in.swiggy.android.feature.listing.mutator.b) c3Var.T4.get()));
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                return new in.swiggy.android.feature.landing.mutator.a((String) c3Var.f39404l.get());
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                in.swiggy.android.feature.header.location.b bVar2 = new in.swiggy.android.feature.header.location.b((Fragment) c3Var.W4.get());
                w1 w1Var2 = c3Var.b;
                bVar2.b = (in.swiggy.android.navigation.a) c3Var.f39395c.L3.get();
                bVar2.f48932c = dagger.internal.b.a(w1Var2.f40463h);
                return bVar2;
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                CollectionFragment collectionFragment = c3Var.f39394a;
                collectionFragment.getClass();
                return collectionFragment;
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                in.swiggy.android.discovery.backToTop.b bVar3 = (in.swiggy.android.discovery.backToTop.b) m3Var.C3.get();
                in.swiggy.android.discovery.backToTop.a aVar = (in.swiggy.android.discovery.backToTop.a) c3Var.Z4.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                w1 w1Var3 = c3Var.b;
                return new in.swiggy.android.discovery.backToTop.c(bVar3, aVar, cVar, kVar, new androidx.appcompat.app.t0((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var3.v.get()), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 109:
                return new in.swiggy.android.discovery.backToTop.a((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 110:
                return Optional.of((in.swiggy.android.floatingcta.g) c3Var.c5.get());
            case 111:
                return new in.swiggy.android.floatingcta.g((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.floatingcta.d((in.swiggy.android.mvvm.services.k) c3Var.b.r.get()), Optional.of((in.swiggy.android.floatingcta.kit.c) c3Var.b5.get()));
            case 112:
                return new in.swiggy.android.feature.collection.floatingcta.a();
            case 113:
                return Optional.of((in.swiggy.android.feature.collection.floatingcta.a) c3Var.b5.get());
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                CollectionFragment collectionFragment2 = c3Var.f39394a;
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar2.getClass();
                collectionFragment2.getClass();
                cVar2.getClass();
                sharedPreferences.getClass();
                aVar3.getClass();
                return new in.swiggy.android.discovery.services.a(aVar2, collectionFragment2, cVar2, sharedPreferences, "HomeDiscoveryFragment", aVar3);
            case 115:
                CollectionFragment collectionFragment3 = c3Var.f39394a;
                in.swiggy.koordinates.compass.core.b bVar4 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                collectionFragment3.getClass();
                bVar4.getClass();
                locationManager.getClass();
                aVar4.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(collectionFragment3, bVar4, locationManager, aVar4);
            case 116:
                w1 w1Var4 = c3Var.b;
                return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.u(in.swiggy.android.tejas.dinersone.feature.dineout.a.h((in.swiggy.android.repositories.interfaces.a) w1Var4.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.m(), in.swiggy.android.widget.grid.rxcards.view.di.a.g(), in.swiggy.android.tejas.feature.trackv3.b.f(), in.swiggy.android.tejas.feature.trackv3.b.m(), in.swiggy.android.tejas.feature.trackv3.b.g(), in.swiggy.android.widget.grid.rxcards.view.di.a.h(), in.swiggy.android.tejas.feature.trackv3.b.c(), in.swiggy.android.widget.grid.rxcards.view.di.a.c(), in.swiggy.android.tejas.dinersone.feature.dineout.a.d(), in.swiggy.android.widget.grid.rxcards.view.di.a.p(), in.swiggy.android.tejas.feature.trackv3.b.r(), in.swiggy.android.widget.grid.rxcards.view.di.a.o(), in.swiggy.android.widget.grid.rxcards.view.di.a.d(), in.swiggy.android.widget.list.unserviceable.restaurant.di.a.a(), in.swiggy.android.tejas.feature.trackv3.b.i(), in.swiggy.android.widget.grid.rxcards.view.di.a.k(), in.swiggy.android.tejas.feature.trackv3.b.h((in.swiggy.android.repositories.interfaces.a) w1Var4.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.j(), in.swiggy.android.widget.grid.rxcards.view.di.a.i(), in.swiggy.android.tejas.feature.trackv3.b.j(), in.swiggy.android.feature.suggester.fragment.a.c())), m3Var.b(), (IFeatureFlags) w1Var.f40463h.get());
            case 117:
                return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
            case 118:
                Fragment fragment = (Fragment) c3Var.W4.get();
                in.swiggy.android.feature.landing.service.c cVar3 = (in.swiggy.android.feature.landing.service.c) c3Var.k5.get();
                in.swiggy.android.feature.collection.service.g gVar = new in.swiggy.android.feature.collection.service.g(c3Var.f39394a);
                w1 w1Var5 = c3Var.b;
                gVar.b = (dagger.b) w1Var5.N7.f27364a;
                gVar.f48182c = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                gVar.f48183d = (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get();
                gVar.f48184e = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                in.swiggy.android.commonapp_kit.feature.header.location.a aVar5 = (in.swiggy.android.commonapp_kit.feature.header.location.a) c3Var.X4.get();
                in.swiggy.android.feature.rating.b bVarB0 = w1Var5.B0();
                m3 m3Var2 = c3Var.f39395c;
                in.swiggy.android.feature.landing.service.g gVar2 = new in.swiggy.android.feature.landing.service.g(fragment, cVar3, gVar, aVar5, bVarB0, (in.swiggy.android.cartkit.interfaces.a) m3Var2.y2.get());
                gVar2.f49312d = (SharedPreferences) w1Var5.f40459d.get();
                gVar2.f49317i = (dagger.b) w1Var5.N7.f27364a;
                gVar2.f49318j = (in.swiggy.android.commonsui.view.fonts.d) w1Var5.u5.get();
                gVar2.f49319k = (in.swiggy.android.apputils.d0) w1Var5.l3.get();
                gVar2.f49320l = (in.swiggy.android.menupage.d) w1Var5.i3.get();
                gVar2.f49321m = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var5.U1.get();
                gVar2.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                gVar2.o = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                gVar2.p = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                gVar2.q = (dagger.b) m3Var2.X3.f27364a;
                gVar2.r = (in.swiggy.android.deeplink.c) w1Var5.j3.get();
                gVar2.s = dagger.internal.b.a(w1Var5.O7);
                gVar2.t = (IFeatureFlags) w1Var5.f40463h.get();
                return gVar2;
            default:
                defpackage.e.d(i2);
            case 119:
                return null;
        }
    }

    private final Object w() {
        m3 m3Var = (m3) this.f40046c;
        n nVar = (n) this.f40048e;
        w1 w1Var = this.b;
        int i2 = this.f40047d;
        switch (i2) {
            case 0:
                in.swiggy.android.feature.collection.s0 s0Var = new in.swiggy.android.feature.collection.s0((in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new com.google.common.base.k(3), (in.swiggy.android.discovery.reorder.n) ((o0) nVar.f40017k).get());
                w1 w1Var2 = nVar.b;
                s0Var.f48156g = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                s0Var.f48157h = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
                s0Var.f48158i = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
                s0Var.f48159j = (dagger.b) ((m3) nVar.f40016j).z2.f27364a;
                s0Var.f48160k = (dagger.b) ((dagger.internal.c) nVar.o).f27364a;
                s0Var.f48161l = dagger.internal.b.a((o0) nVar.f40019m);
                s0Var.f48162m = dagger.internal.b.a(w1Var2.E3);
                return s0Var;
            case 1:
                return new in.swiggy.android.discovery.reorder.n((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), new in.swiggy.android.itemcollection.quicks.analytics.a(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY, dagger.internal.b.a(nVar.b.N), in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY), (in.swiggy.android.discovery.reorder.p) w1Var.j9.get());
            case 2:
                in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((o0) nVar.f40018l).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                h1Var.u = dagger.internal.b.a(((m3) nVar.f40016j).A2);
                w1 w1Var3 = nVar.b;
                h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var3.Ba.get();
                h1Var.K = dagger.internal.b.a(w1Var3.v9);
                return h1Var;
            case 3:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 4:
                return nVar.c();
            case 5:
                CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) nVar.f40015i;
                collectionViewPagerFragment.getClass();
                return collectionViewPagerFragment;
            case 6:
                return new in.swiggy.android.discovery.tabs.transformers.a(dagger.internal.b.a(w1Var.x3), dagger.internal.b.a(nVar.f40009c));
            case 7:
                return new in.swiggy.android.discovery.tabs.b(nVar.c());
            case 8:
                Fragment fragment = (Fragment) nVar.f40012f.get();
                in.swiggy.android.feature.landing.service.c cVar = (in.swiggy.android.feature.landing.service.c) nVar.f40013g.get();
                in.swiggy.android.feature.collection.service.g gVar = (in.swiggy.android.feature.collection.service.g) nVar.f40014h.get();
                in.swiggy.android.commonapp_kit.feature.header.location.a aVar = (in.swiggy.android.commonapp_kit.feature.header.location.a) nVar.q.get();
                w1 w1Var4 = nVar.b;
                in.swiggy.android.feature.rating.b bVarB0 = w1Var4.B0();
                m3 m3Var2 = (m3) nVar.f40016j;
                in.swiggy.android.feature.landing.service.g gVar2 = new in.swiggy.android.feature.landing.service.g(fragment, cVar, gVar, aVar, bVarB0, (in.swiggy.android.cartkit.interfaces.a) m3Var2.y2.get());
                gVar2.f49312d = (SharedPreferences) w1Var4.f40459d.get();
                gVar2.f49317i = (dagger.b) w1Var4.N7.f27364a;
                gVar2.f49318j = (in.swiggy.android.commonsui.view.fonts.d) w1Var4.u5.get();
                gVar2.f49319k = (in.swiggy.android.apputils.d0) w1Var4.l3.get();
                gVar2.f49320l = (in.swiggy.android.menupage.d) w1Var4.i3.get();
                gVar2.f49321m = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var4.U1.get();
                gVar2.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                gVar2.o = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                gVar2.p = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                gVar2.q = (dagger.b) m3Var2.X3.f27364a;
                gVar2.r = (in.swiggy.android.deeplink.c) w1Var4.j3.get();
                gVar2.s = dagger.internal.b.a(w1Var4.O7);
                gVar2.t = (IFeatureFlags) w1Var4.f40463h.get();
                return gVar2;
            case 9:
                CollectionViewPagerFragment collectionViewPagerFragment2 = (CollectionViewPagerFragment) nVar.f40015i;
                collectionViewPagerFragment2.getClass();
                return collectionViewPagerFragment2;
            case 10:
            case 11:
            case 12:
                return null;
            case 13:
                in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                CollectionViewPagerFragment collectionViewPagerFragment3 = (CollectionViewPagerFragment) nVar.f40015i;
                in.swiggy.android.deeplink.c cVar2 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar2.getClass();
                collectionViewPagerFragment3.getClass();
                cVar2.getClass();
                sharedPreferences.getClass();
                aVar3.getClass();
                return new in.swiggy.android.discovery.services.a(aVar2, collectionViewPagerFragment3, cVar2, sharedPreferences, "HomeDiscoveryFragment", aVar3);
            case 14:
                return new in.swiggy.android.feature.collection.x0(w1Var.n());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object x() {
        int i2 = this.f40047d;
        int i3 = i2 / 100;
        if (i3 == 0) {
            return D();
        }
        if (i3 != 1) {
            defpackage.e.d(i2);
            return null;
        }
        m3 m3Var = (m3) this.f40046c;
        d3 d3Var = (d3) this.f40048e;
        w1 w1Var = this.b;
        switch (i2) {
            case 100:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) d3Var.X2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 101:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) d3Var.t.get());
            case 102:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                return null;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                in.swiggy.android.mxn.instamart.crossitems.b bVar = new in.swiggy.android.mxn.instamart.crossitems.b();
                in.swiggy.android.instamart.api.b bVarD = in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) d3Var.b.Z2.get());
                m3 m3Var2 = d3Var.f39444c;
                bVar.f59789a = new androidx.camera.core.imagecapture.k(bVarD, m3Var2.h(), (in.swiggy.android.tejas.api.c) m3Var2.c2.get(), m3Var2.g(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3));
                w1 w1Var2 = d3Var.b;
                bVar.b = (in.swiggy.android.imCart.y) w1Var2.E3.get();
                bVar.f59790c = (in.swiggy.android.instamart.repository.k) w1Var2.Y.get();
                bVar.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) d3Var.W3.get();
                bVar.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var2.v.get();
                bVar.f59793f = (IFeatureFlags) w1Var2.f40463h.get();
                bVar.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) d3Var.q2.get();
                bVar.f59795h = (String) d3Var.o.get();
                return bVar;
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                return new in.swiggy.android.discovery.usecases.s((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get());
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                return new in.swiggy.android.mxn.grid.viewmodels.utils.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                return new in.swiggy.android.discovery.reorder.n((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.itemcollection.quicks.analytics.a) d3Var.A1.get(), (in.swiggy.android.discovery.reorder.p) w1Var.j9.get());
            case 109:
                return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) d3Var.X2.get(), (in.swiggy.android.instamart.repository.b) d3Var.X4.get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) d3Var.w2.get(), (in.swiggy.android.dosceneshome.repository.a) m3Var.i2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 110:
                return new in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.b((String) d3Var.o.get(), (in.swiggy.android.feature.listing.factories.c) d3Var.S2.get(), new in.swiggy.android.commonapp.navigator.d(16), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 111:
                w1 w1Var3 = d3Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var3.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
            case 112:
                return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 113:
                return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                return new in.swiggy.android.feature.homevideopopup.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
            case 115:
                return new in.swiggy.android.discovery.permissions.pushnotification.a((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
            case 116:
                in.swiggy.android.discovery.utils.s sVar = new in.swiggy.android.discovery.utils.s();
                w1 w1Var4 = d3Var.b;
                sVar.f43223a = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                sVar.b = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                return sVar;
            case 117:
                in.swiggy.android.discovery.utils.cache.l lVar = new in.swiggy.android.discovery.utils.cache.l((in.swiggy.android.mndutils.e) m3Var.X1.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.f40467l));
                w1 w1Var5 = d3Var.b;
                lVar.f43171h = (in.swiggy.koordinates.compass.core.b) w1Var5.v.get();
                lVar.f43172i = (in.swiggy.android.instamart.repository.e) d3Var.X2.get();
                lVar.f43173j = (in.swiggy.android.instamart.store.j) w1Var5.tb.get();
                lVar.f43174k = (in.swiggy.android.instamart.repository.k) w1Var5.Y.get();
                lVar.f43175l = (in.swiggy.android.imCart.y) w1Var5.E3.get();
                return lVar;
            case 118:
                in.swiggy.android.discovery.backToTop.b bVar2 = (in.swiggy.android.discovery.backToTop.b) m3Var.C3.get();
                in.swiggy.android.discovery.backToTop.a aVar = (in.swiggy.android.discovery.backToTop.a) d3Var.u5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                w1 w1Var6 = d3Var.b;
                return new in.swiggy.android.discovery.backToTop.c(bVar2, aVar, cVar, kVar, new androidx.appcompat.app.t0((in.swiggy.android.analytics.interfaces.a) w1Var6.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var6.v.get()), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            case 119:
                return new in.swiggy.android.discovery.backToTop.a((in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 120:
                return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
            case 121:
                return in.swiggy.android.dagger.appanalytics.b.p((in.swiggy.android.discovery.contextualtrigger.triggers.d) m3Var.B3.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.g) d3Var.x5.get(), new in.swiggy.android.commonapp.navigator.d(27), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get());
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.g();
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
            case 124:
                return new in.swiggy.android.discovery.usecases.a2((in.swiggy.android.instamart.repository.e) d3Var.X2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 125:
                MutableLiveData mutableLiveData = (MutableLiveData) d3Var.y2.get();
                mutableLiveData.getClass();
                kotlinx.coroutines.flow.g gVarAsFlow = FlowLiveDataConversions.asFlow(mutableLiveData);
                com.facebook.appevents.internal.e.i(gVarAsFlow);
                return gVarAsFlow;
            case 126:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) d3Var.J5.get(), (in.swiggy.android.mndutils.interfaces.r) d3Var.F5.get());
            case 127:
                Fragment fragment = (Fragment) d3Var.E5.get();
                dagger.a aVarA = dagger.internal.b.a(d3Var.F5);
                w1 w1Var7 = d3Var.b;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var7.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var7.H3);
                dagger.a aVarA4 = dagger.internal.b.a(d3Var.G5);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var7.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var7.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var7.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var7.Y);
                m3 m3Var3 = d3Var.f39444c;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(m3Var3.y2), (in.swiggy.android.apputils.c0) w1Var7.s3.get(), dagger.internal.b.a(w1Var7.Ga));
                oVar.f42419l = dagger.internal.b.a(d3Var.H5);
                oVar.f42420m = dagger.internal.b.a(w1Var7.j3);
                oVar.n = dagger.internal.b.a(w1Var7.T1);
                oVar.o = dagger.internal.b.a(w1Var7.N);
                oVar.p = dagger.internal.b.a(w1Var7.f40467l);
                oVar.q = new in.swiggy.android.commonapp.navigator.e(5);
                oVar.r = dagger.internal.b.a(w1Var7.r);
                oVar.s = Optional.of(m3Var3.c());
                Optional.of(w1Var7.I0());
                oVar.t = dagger.internal.b.a(w1Var7.f40459d);
                oVar.u = (dagger.b) m3Var3.a4.f27364a;
                oVar.v = (MutableLiveData) d3Var.y2.get();
                oVar.w = dagger.internal.b.a(w1Var7.f40463h);
                dagger.internal.b.a(w1Var7.f40465j);
                oVar.x = dagger.internal.b.a(w1Var7.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get();
                dagger.internal.b.a(w1Var7.v);
                oVar.z = dagger.internal.b.a(w1Var7.db);
                oVar.C = dagger.internal.b.a(d3Var.I5);
                oVar.D = dagger.internal.b.a(w1Var7.O7);
                return oVar;
            case 128:
                DiscoveryFragment discoveryFragment = d3Var.f39443a;
                discoveryFragment.getClass();
                return discoveryFragment;
            case 129:
                return new in.swiggy.android.discovery.services.e(d3Var.f39443a, (in.swiggy.android.differentialapps.b) w1Var.s.get(), Optional.of(new in.swiggy.android.commonapp.navigator.h()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 130:
                in.swiggy.android.feature.header.location.b bVar3 = new in.swiggy.android.feature.header.location.b((Fragment) d3Var.E5.get());
                w1 w1Var8 = d3Var.b;
                bVar3.b = (in.swiggy.android.navigation.a) d3Var.f39444c.L3.get();
                bVar3.f48932c = dagger.internal.b.a(w1Var8.f40463h);
                return bVar3;
            case 131:
                DiscoveryFragment discoveryFragment2 = d3Var.f39443a;
                in.swiggy.koordinates.compass.core.b bVar4 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                discoveryFragment2.getClass();
                bVar4.getClass();
                locationManager.getClass();
                aVar2.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(discoveryFragment2, bVar4, locationManager, aVar2);
            case 132:
                DiscoveryFragment discoveryFragment3 = d3Var.f39443a;
                discoveryFragment3.getClass();
                return new in.swiggy.android.clusterwidget.themedCluster.a(discoveryFragment3);
            case 133:
                DiscoveryFragment discoveryFragment4 = d3Var.f39443a;
                discoveryFragment4.getClass();
                return new in.swiggy.android.discovery.fragmentcallback.e(discoveryFragment4);
            case 134:
                DiscoveryFragment discoveryFragment5 = d3Var.f39443a;
                in.swiggy.android.discovery.usecases.q qVar = (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get();
                discoveryFragment5.getClass();
                qVar.getClass();
                return new in.swiggy.android.discovery.fragmentcallback.c(discoveryFragment5, qVar);
            case 135:
                return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
            case 136:
                w1 w1Var9 = d3Var.b;
                return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.u(in.swiggy.android.tejas.dinersone.feature.dineout.a.h((in.swiggy.android.repositories.interfaces.a) w1Var9.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.m(), in.swiggy.android.widget.grid.rxcards.view.di.a.g(), in.swiggy.android.tejas.feature.trackv3.b.f(), in.swiggy.android.tejas.feature.trackv3.b.m(), in.swiggy.android.tejas.feature.trackv3.b.g(), in.swiggy.android.widget.grid.rxcards.view.di.a.h(), in.swiggy.android.tejas.feature.trackv3.b.c(), in.swiggy.android.widget.grid.rxcards.view.di.a.c(), in.swiggy.android.tejas.dinersone.feature.dineout.a.d(), in.swiggy.android.widget.grid.rxcards.view.di.a.p(), in.swiggy.android.tejas.feature.trackv3.b.r(), in.swiggy.android.widget.grid.rxcards.view.di.a.o(), in.swiggy.android.widget.grid.rxcards.view.di.a.d(), in.swiggy.android.widget.list.unserviceable.restaurant.di.a.a(), in.swiggy.android.tejas.feature.trackv3.b.i(), in.swiggy.android.widget.grid.rxcards.view.di.a.k(), in.swiggy.android.tejas.feature.trackv3.b.h((in.swiggy.android.repositories.interfaces.a) w1Var9.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.j(), in.swiggy.android.widget.grid.rxcards.view.di.a.i(), in.swiggy.android.tejas.feature.trackv3.b.j(), in.swiggy.android.feature.suggester.fragment.a.c())), m3Var.b(), (IFeatureFlags) w1Var.f40463h.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object y() {
        e3 e3Var = (e3) this.f40048e;
        int i2 = this.f40047d;
        int i3 = i2 / 100;
        int i4 = 1;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            if (i2 != 100) {
                defpackage.e.d(i2);
                return null;
            }
            DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) e3Var.V3;
            dineoutScenesFragment.getClass();
            return new in.swiggy.android.clusterwidget.themedCluster.a(dineoutScenesFragment);
        }
        m3 m3Var = (m3) this.f40046c;
        int i5 = 2;
        int i6 = 0;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.dinersone.viewmodel.scenes.i iVar = new in.swiggy.android.dinersone.viewmodel.scenes.i((String) e3Var.f39527d.get(), e3Var.h(), (in.swiggy.android.discovery.usecases.q) e3Var.f39528e.get(), (in.swiggy.android.discovery.pageviewmodels.f0) e3Var.q.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.discovery.models.d) e3Var.C.get(), (IFeatureFlags) w1Var.f40463h.get(), (Map) e3Var.D.get(), dagger.internal.b.a(w1Var.V2), (in.swiggy.android.discovery.dynamicbottombar.d) w1Var.Y7.get());
                e3.b(e3Var, iVar);
                return iVar;
            case 1:
                return "Do-Event-Home";
            case 2:
                DineoutScenesFragment dineoutScenesFragment2 = (DineoutScenesFragment) e3Var.V3;
                dineoutScenesFragment2.getClass();
                in.swiggy.android.discovery.usecases.q qVar = new in.swiggy.android.discovery.usecases.q(dineoutScenesFragment2.getArguments(), false);
                qVar.f42940g = LayoutType.EVENTS;
                qVar.f42943j = dineoutScenesFragment2.getParentFragment() instanceof DiscoveryWrapperFragment;
                return qVar;
            case 3:
                return in.swiggy.android.discovery.utils.cache.k.r((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.clusterwidget.masthead.b) e3Var.f39533j.get(), (in.swiggy.android.discovery.usecases.q) e3Var.f39528e.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (DineoutScenesFragment) e3Var.V3, (IFeatureFlags) w1Var.f40463h.get());
            case 4:
                return in.swiggy.android.discovery.utils.cache.k.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) e3Var.f39529f.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) e3Var.f39531h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (DineoutScenesFragment) e3Var.V3, (in.swiggy.android.apputils.c0) w1Var.s3.get());
            case 5:
                BusinessLine businessLine = BusinessLine.Events;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 6:
                DiscoveryType discoveryType = DiscoveryType.LANDING;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 7:
                return in.swiggy.android.feature.collection.module.a.m((in.swiggy.android.discovery.usecases.q) e3Var.f39528e.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 8:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "dineout-scenes-native"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case 9:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a((o0) e3Var.X3), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(m3Var.O2));
            case 10:
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(e3Var.L(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 11:
                return new io.reactivex.processors.c();
            case 12:
                MutableLiveData mutableLiveData = (MutableLiveData) e3Var.M.get();
                mutableLiveData.getClass();
                kotlinx.coroutines.flow.g gVarAsFlow = FlowLiveDataConversions.asFlow(mutableLiveData);
                com.facebook.appevents.internal.e.i(gVarAsFlow);
                return gVarAsFlow;
            case 13:
                return new MutableLiveData();
            case 14:
                String str = (String) e3Var.f39527d.get();
                Map mapW = e3Var.w();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                ImmutableMap immutableMap = (ImmutableMap) mapW;
                str.getClass();
                immutableMap.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str, immutableMap, bVarT);
            case 15:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) e3Var.E.get();
                bVar.getClass();
                return bVar;
            case 16:
                return new io.reactivex.disposables.a();
            case 17:
                return new MutableLiveData();
            case 18:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 20:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 21:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 22:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 23:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 24:
                DineoutScenesFragment dineoutScenesFragment3 = (DineoutScenesFragment) e3Var.V3;
                dineoutScenesFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) dineoutScenesFragment3.u1();
            case 25:
            case 44:
            case 45:
            case 50:
            case 51:
            case 56:
            case 58:
            case 59:
            case 84:
            case 91:
                return null;
            case 26:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) e3Var.v());
            case 28:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((o0) e3Var.e4).get());
            case 29:
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), e3Var.s());
            case 30:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) e3Var.T1.get());
            case 31:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 32:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar2 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) e3Var.f39536m.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                e3Var.n(bVar2);
                return bVar2;
            case 33:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) e3Var.f39535l.f27364a));
            case 34:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get());
            case 36:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 37:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 38:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 39:
                return new in.swiggy.android.listingkit.utils.f(e3Var.r());
            case 40:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 42:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 43:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) ((o0) e3Var.f4).get());
            case 46:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            case 47:
                Set setJ = e3Var.J();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
                n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) e3Var.K3.f27364a, (String) e3Var.f39527d.get(), 2));
                n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) ((dagger.internal.c) e3Var.H4).f27364a, (String) e3Var.f39527d.get(), (in.swiggy.android.listingkit.interfaces.e) e3Var.t3.get()));
                dagger.b bVar3 = (dagger.b) ((dagger.internal.c) e3Var.I4).f27364a;
                w1 w1Var2 = e3Var.b;
                n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar3, (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (String) e3Var.f39527d.get()));
                n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) ((dagger.internal.c) e3Var.J4).f27364a, (String) e3Var.f39527d.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) ((dagger.internal.c) e3Var.K4).f27364a, (String) e3Var.f39527d.get(), 1));
                n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var2.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (dagger.b) e3Var.K.f27364a, (dagger.b) e3Var.N.f27364a, (dagger.b) e3Var.L.f27364a, (String) e3Var.f39527d.get()));
                n0VarA.b(DineoutRestaurantBigTileEntity.class, e3Var.f());
                n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.listingkit.interfaces.k) e3Var.f39526c.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), e3Var.f(), e3Var.g()));
                n0VarA.b(DineoutRestaurantSmallTileEntity.class, e3Var.g());
                return new in.swiggy.android.viewmodelfactoryutils.l(setJ, n0VarA.a(), w1Var.t(), (String) e3Var.f39527d.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) e3Var.n2.get(), (dagger.b) e3Var.z.f27364a, (dagger.b) e3Var.A.f27364a, (dagger.b) e3Var.B.f27364a, (dagger.b) e3Var.F.f27364a, (String) e3Var.f39527d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) e3Var.T1.get(), (String) e3Var.o2.get(), (String) e3Var.E2.get(), (dagger.b) e3Var.f2.f27364a, (dagger.b) e3Var.i2.f27364a, (dagger.b) e3Var.k2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) e3Var.M.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) e3Var.d2.f27364a, (dagger.b) e3Var.e2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) e3Var.l2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) e3Var.m2.f27364a)), e3Var.D(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) e3Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) e3Var.r2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) e3Var.s2.f27364a)), e3Var.H(), e3Var.E(), e3Var.C(), e3Var.F(), e3Var.G(), dagger.internal.b.a((o0) e3Var.z4), (dagger.b) e3Var.A2.get(), (dagger.b) e3Var.B2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), e3Var.I(), e3Var.t(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) e3Var.b.f40465j.get()), e3Var.q());
                cVarC.W = (in.swiggy.android.apputils.d0) e3Var.b.l3.get();
                return cVarC;
            case 49:
                return new in.swiggy.android.mxn.analytics.c((String) e3Var.f39527d.get());
            case 52:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 53:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 54:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 55:
                return new in.swiggy.android.dish.impl.a();
            case 57:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) e3Var.f39527d.get(), dagger.internal.b.a(e3Var.b.N), (String) e3Var.f39527d.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) e3Var.u());
            case 61:
                return new in.swiggy.android.dovoucher.usecase.f();
            case 62:
                in.swiggy.android.dovoucher.usecase.d dVar = new in.swiggy.android.dovoucher.usecase.d((in.swiggy.android.dovoucher.usecase.b) w1Var.Za.get());
                e3Var.getClass();
                dVar.b = new in.swiggy.android.dovoucher.usecase.f();
                return dVar;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 64:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 65:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 66:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 67:
                e3Var.getClass();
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
            case 68:
                in.swiggy.android.widget.item.meals.d dVar2 = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) e3Var.f39534k.f27364a, (io.reactivex.internal.disposables.a) e3Var.T1.get());
                dVar2.f74521e = e3Var.i();
                dVar2.f74522f = (in.swiggy.android.dish.impl.a) e3Var.F2.get();
                w1 w1Var3 = e3Var.b;
                dVar2.f74523g = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                dVar2.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                dVar2.f74525i = (IFeatureFlags) w1Var3.f40463h.get();
                dVar2.f74526j = (SharedPreferences) w1Var3.f40459d.get();
                dVar2.f74527k = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                dVar2.f74520d = (in.swiggy.android.dishkit.interfaces.a) e3Var.Q2.get();
                dVar2.f74528l = (in.swiggy.android.listingkit.handlers.c) e3Var.X1.get();
                return dVar2;
            case 69:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var.v4).get();
                aVar.getClass();
                bVar4.b = aVar;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var.v4).get();
                aVar2.getClass();
                bVar5.b = aVar2;
                return ImmutableMap.l(rxWidgetType, bVar4, rxWidgetType2, bVar5);
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar2 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar4 = (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar6 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar7 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var4 = e3Var.b;
                w1 w1Var5 = e3Var.b;
                boolean z = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar, jVar, iVar2, aVar3, aVar4, kVar2, bVar6, bVar7, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var4.f40463h.get()), (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) e3Var.j2.get(), (in.swiggy.android.dishkit.interfaces.a) e3Var.Q2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) e3Var.T1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var5.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var5.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) e3Var.X1.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 71:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var.v4).get();
                aVar6.getClass();
                aVar5.b = aVar6;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i6);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var.v4).get();
                aVar8.getClass();
                aVar7.b = aVar8;
                return ImmutableMap.l(rxWidgetType3, aVar5, rxWidgetType4, aVar7);
            case 72:
                e3Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                e3 e3Var2 = (e3) e3Var.W3;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var2.v4).get();
                aVar9.getClass();
                cVar2.b = aVar9;
                n0VarA3.b(rxWidgetType5, cVar2);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var2.v4).get();
                aVar10.getClass();
                cVar3.b = aVar10;
                n0VarA3.b(rxWidgetType6, cVar3);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var2.v4).get();
                aVar11.getClass();
                cVar4.b = aVar11;
                n0VarA3.b(rxWidgetType7, cVar4);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var2.v4).get();
                aVar12.getClass();
                cVar5.b = aVar12;
                n0VarA3.b(rxWidgetType8, cVar5);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var2.v4).get();
                aVar13.getClass();
                cVar6.b = aVar13;
                n0VarA3.b(rxWidgetType9, cVar6);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) ((o0) e3Var2.v4).get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 73:
                e3Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 74:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 75:
                return l0.a();
            case 76:
                w1 w1Var6 = e3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var6.r.get()));
            case 77:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 78:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) e3Var.t3.get(), (in.swiggy.android.listingkit.interfaces.e) e3Var.y3.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) e3Var.f39527d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) e3Var.C2.f27364a, (dagger.b) e3Var.O.f27364a, (dagger.b) e3Var.N.f27364a, (dagger.b) e3Var.D2.f27364a, (dagger.b) e3Var.G2.f27364a, (dagger.b) e3Var.H2.f27364a, (dagger.b) e3Var.y.f27364a, (dagger.b) e3Var.I2.f27364a, (dagger.b) e3Var.U2.f27364a, (dagger.b) e3Var.V2.f27364a, (dagger.b) e3Var.W2.f27364a, (dagger.b) e3Var.X2.f27364a, (dagger.b) e3Var.Y2.f27364a, (dagger.b) e3Var.Z2.f27364a, (dagger.b) e3Var.a3.f27364a, (dagger.b) e3Var.b3.f27364a, (dagger.b) e3Var.c3.f27364a, (dagger.b) e3Var.d3.f27364a, (dagger.b) e3Var.e3.f27364a, (dagger.b) e3Var.f3.f27364a, (dagger.b) e3Var.g3.f27364a, (dagger.b) e3Var.h3.f27364a, (dagger.b) e3Var.i3.f27364a, (dagger.b) e3Var.j3.f27364a, (dagger.b) e3Var.I.f27364a, (dagger.b) e3Var.k3.f27364a, (dagger.b) e3Var.l3.f27364a, (dagger.b) e3Var.m3.f27364a, (dagger.b) e3Var.n3.f27364a, (dagger.b) e3Var.o3.f27364a, (dagger.b) e3Var.p3.f27364a, (dagger.b) e3Var.v3.f27364a, (dagger.b) e3Var.G.f27364a, (dagger.b) e3Var.w3.f27364a, (dagger.b) e3Var.x3.f27364a, (dagger.b) e3Var.C3.f27364a, (dagger.b) e3Var.e1.f27364a, (dagger.b) e3Var.D3.f27364a, (dagger.b) e3Var.E3.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) e3Var.F3.f27364a, (dagger.b) e3Var.H3.f27364a, (dagger.b) e3Var.I3.f27364a, (dagger.b) e3Var.J3.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) ((o0) e3Var.f4).get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) e3Var.j2.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) e3Var.X1.get();
                return fVar;
            case 79:
                return new in.swiggy.android.commonapp.search.compose.result.l0((String) e3Var.f39527d.get(), 2, (String) e3Var.s3.get(), (Map) e3Var.D.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                DineoutScenesFragment dineoutScenesFragment4 = (DineoutScenesFragment) e3Var.V3;
                dineoutScenesFragment4.getClass();
                String str2 = ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment4.u1()).D2;
                com.facebook.appevents.internal.e.i(str2);
                return str2;
            case 81:
                String str3 = (String) e3Var.f39527d.get();
                return m0.z(str3, str3);
            case 82:
                return in.swiggy.android.feature.collection.module.a.k((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 83:
                return new in.swiggy.android.discovery.services.d((String) e3Var.f39527d.get());
            case 85:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((o0) e3Var.e4), dagger.internal.b.a((o0) e3Var.A4));
            case 86:
                e3Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 87:
                return new in.swiggy.android.dovoucher.utils.b();
            case 88:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) e3Var.b.G3.get())));
            case 89:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var7 = e3Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (SharedPreferences) w1Var7.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) e3Var.f39527d.get(), (Handler) e3Var.L3.get());
            case 90:
                return new Handler(Looper.getMainLooper());
            case 92:
                in.swiggy.android.feature.web.a aVar14 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                DineoutScenesFragment dineoutScenesFragment5 = (DineoutScenesFragment) e3Var.V3;
                in.swiggy.android.deeplink.c cVar7 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar15 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar14.getClass();
                dineoutScenesFragment5.getClass();
                cVar7.getClass();
                sharedPreferences2.getClass();
                aVar15.getClass();
                return new in.swiggy.android.discovery.services.a(aVar14, dineoutScenesFragment5, cVar7, sharedPreferences2, "", aVar15);
            case 93:
                return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
            case 94:
                return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) e3Var.U3.get(), (in.swiggy.android.mndutils.interfaces.r) e3Var.Q3.get());
            case 95:
                Fragment fragment = (Fragment) e3Var.P3.get();
                dagger.a aVarA = dagger.internal.b.a(e3Var.Q3);
                w1 w1Var8 = e3Var.b;
                dagger.a aVarA2 = dagger.internal.b.a(w1Var8.K8);
                dagger.a aVarA3 = dagger.internal.b.a(w1Var8.H3);
                dagger.a aVarA4 = dagger.internal.b.a(e3Var.R3);
                dagger.a aVarA5 = dagger.internal.b.a(w1Var8.J6);
                dagger.a aVarA6 = dagger.internal.b.a(w1Var8.N);
                dagger.a aVarA7 = dagger.internal.b.a(w1Var8.E3);
                dagger.a aVarA8 = dagger.internal.b.a(w1Var8.Y);
                m3 m3Var2 = e3Var.f39526c;
                in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(m3Var2.y2), (in.swiggy.android.apputils.c0) w1Var8.s3.get(), dagger.internal.b.a(w1Var8.Ga));
                oVar.f42419l = dagger.internal.b.a(e3Var.S3);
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
                oVar.v = (MutableLiveData) e3Var.M.get();
                oVar.w = dagger.internal.b.a(w1Var8.f40463h);
                dagger.internal.b.a(w1Var8.f40465j);
                oVar.x = dagger.internal.b.a(w1Var8.ta);
                oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get();
                dagger.internal.b.a(w1Var8.v);
                oVar.z = dagger.internal.b.a(w1Var8.db);
                oVar.C = dagger.internal.b.a(e3Var.T3);
                oVar.D = dagger.internal.b.a(w1Var8.O7);
                return oVar;
            case 96:
                DineoutScenesFragment dineoutScenesFragment6 = (DineoutScenesFragment) e3Var.V3;
                dineoutScenesFragment6.getClass();
                return dineoutScenesFragment6;
            case 97:
                return new in.swiggy.android.imOverlay.b((Fragment) e3Var.P3.get());
            case 98:
                in.swiggy.android.feature.header.location.b bVar8 = new in.swiggy.android.feature.header.location.b((Fragment) e3Var.P3.get());
                w1 w1Var9 = e3Var.b;
                bVar8.b = (in.swiggy.android.navigation.a) e3Var.f39526c.L3.get();
                bVar8.f48932c = dagger.internal.b.a(w1Var9.f40463h);
                return bVar8;
            case 99:
                DineoutScenesFragment dineoutScenesFragment7 = (DineoutScenesFragment) e3Var.V3;
                in.swiggy.koordinates.compass.core.b bVar9 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                LocationManager locationManager = (LocationManager) w1Var.g1.get();
                in.swiggy.android.analytics.interfaces.a aVar16 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dineoutScenesFragment7.getClass();
                bVar9.getClass();
                locationManager.getClass();
                aVar16.getClass();
                return new in.swiggy.android.fragmentservices.impl.e(dineoutScenesFragment7, bVar9, locationManager, aVar16);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public Object A() {
        g1 g1Var = (g1) this.f40046c;
        r0 r0Var = (r0) this.f40048e;
        int i2 = 2;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                in.swiggy.android.discovery.pageviewmodels.k kVar = new in.swiggy.android.discovery.pageviewmodels.k((in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(r0Var.f40215f), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.lb), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.discovery.models.d) r0Var.f40216g.get(), (Context) w1Var.f40460e.get(), (in.swiggy.android.discovery.pageviewmodels.f0) r0Var.f40222m.get(), (in.swiggy.android.splashcommon.b) g1Var.y1.get(), dagger.internal.b.a(g1Var.C0), (in.swiggy.android.feature.dineout.loyalty.e) g1Var.Y1.get(), (in.swiggy.android.commonsui.lifecycle.a) r0Var.n.get(), (in.swiggy.android.discovery.dynamicbottombar.d) w1Var.Y7.get());
                r0.c(r0Var, kVar);
                return kVar;
            case 1:
                return in.swiggy.android.dagger.gifting.a.r(r0Var.f40211a, (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 2:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return in.swiggy.android.dagger.appanalytics.b.y((in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 4:
                return in.swiggy.android.dagger.gifting.a.w((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.clusterwidget.masthead.b) r0Var.f40221l.get(), (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), r0Var.f40211a, (IFeatureFlags) w1Var.f40463h.get());
            case 5:
                return in.swiggy.android.dagger.gifting.a.m((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) r0Var.f40217h.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) r0Var.f40218i.get(), ((Boolean) r0Var.f40219j.get()).booleanValue(), (Boolean) r0Var.f40220k.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
            case 6:
                in.swiggy.android.discovery.usecases.q qVar = (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get();
                qVar.getClass();
                BusinessLine businessLineC = qVar.c();
                com.facebook.appevents.internal.e.i(businessLineC);
                return businessLineC;
            case 7:
                in.swiggy.android.discovery.usecases.q qVar2 = (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get();
                qVar2.getClass();
                DiscoveryType discoveryTypeK = qVar2.k();
                com.facebook.appevents.internal.e.i(discoveryTypeK);
                return discoveryTypeK;
            case 8:
                DiscoveryFragment discoveryFragment = r0Var.f40211a;
                discoveryFragment.getClass();
                return Boolean.valueOf(discoveryFragment.getActivity() instanceof HomeActivity);
            case 9:
                in.swiggy.android.discovery.usecases.q qVar3 = (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get();
                qVar3.getClass();
                return Boolean.valueOf(qVar3.E());
            case 10:
                DiscoveryFragment discoveryFragment2 = r0Var.f40211a;
                in.swiggy.android.discovery.usecases.q qVar4 = (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get();
                discoveryFragment2.getClass();
                qVar4.getClass();
                if (qVar4.c() == BusinessLine.Instamart) {
                    return (in.swiggy.android.commonsui.lifecycle.a) discoveryFragment2.r2.getF87262a();
                }
                return null;
            case 11:
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) r0Var.p.get(), (dagger.b) r0Var.v.get(), (dagger.b) r0Var.x.get(), (dagger.b) r0Var.y.get(), (dagger.b) r0Var.z.get(), (String) r0Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) r0Var.B.get(), (String) r0Var.C.get(), (String) r0Var.D.get(), (dagger.b) r0Var.r2.get(), (dagger.b) r0Var.s2.get(), (dagger.b) r0Var.v2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) r0Var.w2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) r0Var.p2.get(), (dagger.b) r0Var.q2.get(), r0Var.B(), r0Var.G(), r0Var.D(), r0Var.I(), r0Var.F(), r0Var.A(), r0Var.K(), r0Var.E(), r0Var.C(), r0Var.H(), r0Var.J(), dagger.internal.b.a(r0Var.M2), (dagger.b) r0Var.N2.get(), (dagger.b) r0Var.O2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), r0Var.L(), r0Var.q(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) r0Var.b.f40465j.get()), r0Var.o());
                r0.b(r0Var, cVarC);
                return cVarC;
            case 12:
                return r0Var.e();
            case 13:
                in.swiggy.android.discovery.usecases.q qVar5 = (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get();
                qVar5.getClass();
                return qVar5.s();
            case 14:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) r0Var.q.get();
                bVar.getClass();
                return bVar;
            case 15:
                return new io.reactivex.processors.c();
            case 16:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) r0Var.s.get());
            case 17:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) r0Var.s());
            case 18:
                DiscoveryFragment discoveryFragment3 = r0Var.f40211a;
                discoveryFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) discoveryFragment3.u1();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DiscoveryFragment discoveryFragment4 = r0Var.f40211a;
                discoveryFragment4.getClass();
                return (in.swiggy.android.listingkit.handlers.a) discoveryFragment4.u1();
            case 20:
                io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) r0Var.A.get();
                aVar.getClass();
                return aVar;
            case 21:
                return new io.reactivex.disposables.a();
            case 22:
                DiscoveryFragment discoveryFragment5 = r0Var.f40211a;
                discoveryFragment5.getClass();
                return ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment5.u1()).f42242d.j();
            case 23:
            case 38:
                return null;
            case 24:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 25:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 26:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 28:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 29:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 30:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 31:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 32:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 33:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 34:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.dish.impl.a();
            case 36:
                DiscoveryFragment discoveryFragment6 = r0Var.f40211a;
                discoveryFragment6.getClass();
                return (in.swiggy.android.dishkit.interfaces.a) discoveryFragment6.u1();
            case 37:
                String str = (String) r0Var.o.get();
                dagger.a aVarA = dagger.internal.b.a(w1Var.N);
                str.getClass();
                aVarA.getClass();
                return new in.swiggy.android.itemcollection.quicks.analytics.a(str, aVarA, "Food");
            case 39:
                return new in.swiggy.android.menu.impl.a();
            case 40:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) r0Var.r());
            case 42:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 43:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 44:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 45:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 46:
                return r0Var.v();
            case 47:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) r0Var.O.get(), (io.reactivex.internal.disposables.a) r0Var.B.get());
                r0.d(r0Var, dVarA);
                return dVarA;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return ImmutableMap.l(RxWidgetType.CHICLET, r0Var.x(), RxWidgetType.GRID_RESTAURANT, r0Var.y());
            case 49:
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cartkit.interfaces.a) g1Var.e1.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) r0Var.b.f40463h.get()), (ICartServiceProvider) g1Var.T.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) r0Var.w.get(), (in.swiggy.android.dishkit.interfaces.a) r0Var.x1.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) r0Var.b.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) r0Var.B.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), r0Var.z(), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(0), new in.swiggy.android.mxn.feature.floatingwidget.view.a(28), new in.swiggy.android.mxn_common.helpers.b(29), new in.swiggy.android.mxn.feature.floatingwidget.view.a(29), w1Var.j0(), w1Var.i0(), r0Var.w(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) r0Var.u.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), r0Var.M(), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 50:
                RxWidgetType rxWidgetType = RxWidgetType.RESTAURANT_COLLECTION;
                r0Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get();
                aVar3.getClass();
                aVar2.b = aVar3;
                RxWidgetType rxWidgetType2 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get();
                aVar5.getClass();
                aVar4.b = aVar5;
                return ImmutableMap.l(rxWidgetType, aVar2, rxWidgetType2, aVar4);
            case 51:
                return r0Var.u();
            case 52:
                r0Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
                m0.B(n0VarA, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 53:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar6 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(24);
                w1 w1Var2 = r0Var.b;
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(aVar6, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var2.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), r0Var.n2, (IFeatureFlags) w1Var2.f40463h.get(), dagger.internal.b.a(w1Var2.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var2.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var2.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), r0Var.u, w1Var2.P0(), (in.swiggy.android.analytics.impl.a) w1Var2.Q.get(), w1Var2.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), dagger.internal.b.a(w1Var2.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) r0Var.Y1.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var2.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var2.Z.get(), w1Var2.n0(), w1Var2.H(), w1Var2.J0(), (in.swiggy.android.imCart.u) w1Var2.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) r0Var.f40212c.X.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var2.y9.get(), w1Var2.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.apputils.c0) w1Var2.s3.get()));
            case 54:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) r0Var.B.get());
            case 55:
                return new in.swiggy.android.listingkit.utils.f(r0Var.p());
            case 56:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 57:
                return new MutableLiveData();
            case 58:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 59:
                return l0.a();
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                w1 w1Var3 = r0Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get()));
            case 61:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 62:
                in.swiggy.android.analytics.impl.a aVar7 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                aVar7.getClass();
                bVar2.getClass();
                return new in.swiggy.android.discovery.instamart.b(aVar7, bVar2);
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.discovery.utils.cache.b((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.dosceneshome.repository.a) r0Var.U2.get(), dagger.internal.b.a(w1Var.Z), dagger.internal.b.a(w1Var.v), dagger.internal.b.a(w1Var.W2), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(w1Var.s3));
            case 64:
                return new in.swiggy.android.dosceneshome.repository.a(w1Var.E(), (in.swiggy.android.dineout.api.e) w1Var.K9.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) r0Var.S2.get()), new in.swiggy.android.donetwork.transformers.d(), (in.swiggy.android.tejas.api.c) r0Var.T2.get(), new in.swiggy.android.donetwork.transformers.a(), new in.swiggy.android.dodigitalmenu.transformers.c(objArr2 == true ? 1 : 0, i3), (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get());
            case 65:
                return i9.j((fa) w1Var.r8.get());
            case 66:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 67:
                return new in.swiggy.android.discovery.utils.cache.h((IFeatureFlags) w1Var.f40463h.get(), r0Var.i(), dagger.internal.b.a(w1Var.v), (in.swiggy.android.discovery.utils.cache.n) w1Var.W2.get(), dagger.internal.b.a(w1Var.s3));
            case 68:
                return g.f((fa) w1Var.r8.get());
            case 69:
                return new in.swiggy.android.discovery.d((in.swiggy.android.discovery.collection.b) r0Var.Y2.get(), r0Var.i(), new com.google.android.gms.dynamic.d((in.swiggy.koordinates.compass.core.b) r0Var.b.v.get(), (in.swiggy.android.tejas.feature.discovery.food.b) r0Var.a3.get()), (in.swiggy.android.dosceneshome.repository.a) r0Var.U2.get(), (in.swiggy.android.instamart.repository.e) r0Var.d3.get(), (in.swiggy.android.instamart.store.d) r0Var.f3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                r0Var.getClass();
                w1 w1Var4 = r0Var.b;
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var4.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) r0Var.S2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) r0Var.T2.get(), (in.swiggy.android.tejas.commons.transformers.c) r0Var.W2.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 71:
                in.swiggy.android.tejas.feature.discovery.food.b bVar3 = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) r0Var.T2.get(), (Map) r0Var.Z2.get());
                bVar3.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) r0Var.b.J9.get();
                return bVar3;
            case 72:
                return da.d((fa) w1Var.r8.get());
            case 73:
                w1 w1Var5 = r0Var.b;
                w1 w1Var6 = r0Var.b;
                return new in.swiggy.android.instamart.repository.e(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) w1Var5.Z2.get()), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) r0Var.b3.get(), (in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.tejas.api.c) r0Var.c3.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, 3), (IFeatureFlags) w1Var.f40463h.get());
            case 74:
                return da.b((fa) w1Var.r8.get());
            case 75:
                return i9.h((fa) w1Var.r8.get());
            case 76:
                return new in.swiggy.android.instamart.store.d(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) r0Var.b.Z2.get()), (in.swiggy.android.instamart.store.f) r0Var.e3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 77:
                return new in.swiggy.android.instamart.store.f((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get());
            case 78:
                in.swiggy.android.commoninterfaces.l lVar = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                DiscoveryFragment discoveryFragment7 = r0Var.f40211a;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar8 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                lVar.getClass();
                discoveryFragment7.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                aVar8.getClass();
                return new in.swiggy.android.discovery.services.a(lVar, discoveryFragment7, cVar, sharedPreferences, "", aVar8);
            case 79:
                return new in.swiggy.android.apputils.l((SharedPreferences) w1Var.f40459d.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                ImmutableSet immutableSetS = ImmutableSet.s((in.swiggy.android.viewmodelfactoryutils.e) r0Var.A4.get(), (in.swiggy.android.viewmodelfactoryutils.e) r0Var.B4.get(), (in.swiggy.android.viewmodelfactoryutils.e) r0Var.H4.get(), (in.swiggy.android.viewmodelfactoryutils.e) r0Var.l5.get());
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(9);
                n0VarA2.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) r0Var.m5.f27364a, (String) r0Var.o.get(), 2));
                n0VarA2.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) r0Var.n5.f27364a, (String) r0Var.o.get(), (in.swiggy.android.listingkit.interfaces.e) r0Var.t3.get()));
                dagger.b bVar4 = (dagger.b) r0Var.o5.f27364a;
                w1 w1Var7 = r0Var.b;
                n0VarA2.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar4, (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (String) r0Var.o.get()));
                n0VarA2.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) r0Var.p5.f27364a, (String) r0Var.o.get(), 0));
                n0VarA2.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) r0Var.q5.f27364a, (String) r0Var.o.get(), 1));
                n0VarA2.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var7.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (dagger.b) r0Var.P.f27364a, (dagger.b) r0Var.R.f27364a, (dagger.b) r0Var.Q.f27364a, (String) r0Var.o.get()));
                n0VarA2.b(DineoutRestaurantBigTileEntity.class, r0Var.f());
                n0VarA2.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.listingkit.interfaces.k) r0Var.f40212c.X.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), r0Var.f(), r0Var.g()));
                n0VarA2.b(DineoutRestaurantSmallTileEntity.class, r0Var.g());
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetS, n0VarA2.a(), w1Var.t(), (String) r0Var.o.get());
            case 81:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) r0Var.t3.get(), (in.swiggy.android.listingkit.interfaces.e) r0Var.u3.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) r0Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) r0Var.v3.f27364a, (dagger.b) r0Var.S.f27364a, (dagger.b) r0Var.R.f27364a, (dagger.b) r0Var.w3.f27364a, (dagger.b) r0Var.x3.f27364a, (dagger.b) r0Var.z3.f27364a, (dagger.b) r0Var.A3.f27364a, (dagger.b) r0Var.B3.f27364a, (dagger.b) r0Var.M3.f27364a, (dagger.b) r0Var.N3.f27364a, (dagger.b) r0Var.O3.f27364a, (dagger.b) r0Var.P3.f27364a, (dagger.b) r0Var.Q3.f27364a, (dagger.b) r0Var.R3.f27364a, (dagger.b) r0Var.S3.f27364a, (dagger.b) r0Var.T3.f27364a, (dagger.b) r0Var.U3.f27364a, (dagger.b) r0Var.V3.f27364a, (dagger.b) r0Var.W3.f27364a, (dagger.b) r0Var.X3.f27364a, (dagger.b) r0Var.Y3.f27364a, (dagger.b) r0Var.Z3.f27364a, (dagger.b) r0Var.a4.f27364a, (dagger.b) r0Var.b4.f27364a, (dagger.b) r0Var.H.f27364a, (dagger.b) r0Var.c4.f27364a, (dagger.b) r0Var.g4.f27364a, (dagger.b) r0Var.h4.f27364a, (dagger.b) r0Var.i4.f27364a, (dagger.b) r0Var.j4.f27364a, (dagger.b) r0Var.k4.f27364a, (dagger.b) r0Var.m4.f27364a, (dagger.b) r0Var.E.f27364a, (dagger.b) r0Var.n4.f27364a, (dagger.b) r0Var.o4.f27364a, (dagger.b) r0Var.t4.f27364a, (dagger.b) r0Var.C1.f27364a, (dagger.b) r0Var.u4.f27364a, (dagger.b) r0Var.v4.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) r0Var.w4.f27364a, (dagger.b) r0Var.x4.f27364a, (dagger.b) r0Var.y4.f27364a, (dagger.b) r0Var.z4.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) r0Var.t.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) r0Var.w.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) r0Var.u.get();
                return fVar;
            case 82:
                String str2 = (String) r0Var.o.get();
                in.swiggy.android.discovery.analytics.a aVar9 = (in.swiggy.android.discovery.analytics.a) r0Var.s3.get();
                String str3 = (String) r0Var.r3.get();
                String str4 = (String) r0Var.C.get();
                str2.getClass();
                aVar9.getClass();
                str3.getClass();
                return new in.swiggy.android.dodineoutwidgets.analytics.a(str2, str3, str4, new in.swiggy.android.dataencryption.c(aVar9, i2));
            case 83:
                DiscoveryFragment discoveryFragment8 = r0Var.f40211a;
                String str5 = (String) r0Var.r3.get();
                discoveryFragment8.getClass();
                str5.getClass();
                return new in.swiggy.android.discovery.analytics.a(discoveryFragment8, str5);
            case 84:
                in.swiggy.android.discovery.usecases.q qVar6 = (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get();
                qVar6.getClass();
                return qVar6.e();
            case 85:
                String str6 = (String) r0Var.o.get();
                return m0.z(str6, str6);
            case 86:
                return in.swiggy.android.dagger.appanalytics.b.x((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 87:
                String str7 = (String) r0Var.o.get();
                return n0.u(str7, str7);
            case 88:
                DiscoveryFragment discoveryFragment9 = r0Var.f40211a;
                discoveryFragment9.getClass();
                return ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment9.u1()).t4().o4();
            case 89:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(r0Var.s), dagger.internal.b.a(r0Var.e4));
            case 90:
                r0Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 91:
                return new in.swiggy.android.dovoucher.utils.b();
            case 92:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) r0Var.b.G3.get())));
            case 93:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var8 = r0Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (SharedPreferences) w1Var8.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) r0Var.o.get(), (Handler) r0Var.q4.get());
            case 94:
                return new Handler(Looper.getMainLooper());
            case 95:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) r0Var.C4.f27364a, (dagger.b) r0Var.D4.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) r0Var.E4.f27364a)), (dagger.b) r0Var.F4.f27364a, (dagger.b) r0Var.G4.f27364a, (String) r0Var.o.get());
            case 96:
                return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) r0Var.h5.f27364a, (dagger.b) r0Var.i5.f27364a, (dagger.b) r0Var.j5.f27364a, (dagger.b) r0Var.k5.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 97:
                String str8 = (String) r0Var.o.get();
                Map mapT = r0Var.t();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                ImmutableMap immutableMap = (ImmutableMap) mapT;
                str8.getClass();
                immutableMap.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str8, immutableMap, bVarT);
            case 98:
                return new MutableLiveData();
            case 99:
                r0Var.f40211a.getClass();
                return null;
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object B() {
        m3 m3Var = (m3) this.f40046c;
        p2 p2Var = (p2) this.f40048e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                in.swiggy.android.food.pageviewmodels.y yVarB = in.swiggy.android.food.pageviewmodels.a0.b((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.compass.defaulting.d) w1Var.x1.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), (IFeatureFlags) w1Var.f40463h.get(), p2Var.m(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.discovery.pageviewmodels.f0) p2Var.f40119i.get(), w1Var.u(), (in.swiggy.android.food.behaviour.b) p2Var.f40120j.get(), (in.swiggy.android.food.interfaces.a) p2Var.f40121k.get(), (in.swiggy.android.discovery.dynamicbottombar.d) w1Var.Y7.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.splashcommon.b) m3Var.C1.get());
                p2.a(p2Var, yVarB);
                return yVarB;
            case 1:
                return in.swiggy.android.feature.collection.module.a.l((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.clusterwidget.masthead.b) p2Var.f40118h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 2:
                return in.swiggy.android.feature.suggester.fragment.a.j((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) p2Var.f40115e.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) p2Var.f40116f.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.clusterwidget.masthead.d) p2Var.f40117g.get());
            case 3:
                return in.swiggy.android.feature.collection.module.a.f();
            case 4:
                return in.swiggy.android.feature.suggester.fragment.a.o();
            case 5:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 6:
                return in.swiggy.android.feature.collection.module.a.r((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.clusterwidget.masthead.b) p2Var.f40118h.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 7:
                return in.swiggy.android.feature.suggester.fragment.a.q((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 8:
                return new in.swiggy.android.discovery.pageskeleton.request.f(dagger.internal.b.a(p2Var.f40123m), dagger.internal.b.a(w1Var.Z), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), dagger.internal.b.a(w1Var.f40467l), dagger.internal.b.a(m3Var.O2));
            case 9:
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.b(p2Var.p(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 10:
                return new MutableLiveData();
            case 11:
                return new in.swiggy.android.viewmodelfactoryutils.l(p2Var.o(), ImmutableMap.k(), w1Var.t(), (String) p2Var.p.get());
            case 12:
                in.swiggy.android.feature.listing.factories.f fVarQ = p2Var.q();
                in.swiggy.android.dagger.appanalytics.b.a(fVarQ, (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get(), (in.swiggy.android.mxn.feature.reels.analytics.b) p2Var.G2.get(), p2Var.f40112a);
                return fVarQ;
            case 13:
                return in.swiggy.android.dagger.appanalytics.b.C((String) p2Var.p.get());
            case 14:
                return "food-page";
            case 15:
                return in.swiggy.android.dagger.gifting.a.A((String) p2Var.p.get());
            case 16:
                return in.swiggy.android.feature.suggester.fragment.a.u((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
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
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 23:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 24:
                return in.swiggy.android.feature.suggester.fragment.a.s();
            case 25:
                FoodDiscoveryFragment foodDiscoveryFragment = p2Var.f40112a;
                foodDiscoveryFragment.getClass();
                return (in.swiggy.android.listingkit.handlers.a) foodDiscoveryFragment.u1();
            case 26:
                return in.swiggy.android.dagger.gifting.a.q((String) p2Var.p.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                FoodDiscoveryFragment foodDiscoveryFragment2 = p2Var.f40112a;
                foodDiscoveryFragment2.getClass();
                return (in.swiggy.android.listingkit.handlers.c) foodDiscoveryFragment2.u1();
            case 28:
                FoodDiscoveryFragment foodDiscoveryFragment3 = p2Var.f40112a;
                foodDiscoveryFragment3.getClass();
                return (in.swiggy.android.facets.a) foodDiscoveryFragment3.u1();
            case 29:
                return in.swiggy.android.feature.suggester.fragment.a.w();
            case 30:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) p2Var.A.get();
                in.swiggy.android.feature.collection.module.a.j(bVar);
                return bVar;
            case 31:
                return new io.reactivex.disposables.a();
            case 32:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 33:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(p2Var.c2), dagger.internal.b.a(p2Var.d2));
            case 34:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) p2Var.j());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                p2Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 36:
                return new in.swiggy.android.dovoucher.utils.b();
            case 37:
                return new in.swiggy.android.discovery.usecases.e((in.swiggy.android.mndutils.h) w1Var.q9.get(), p2Var.n(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) p2Var.p.get(), (Handler) p2Var.p2.get());
            case 38:
                return new Handler(Looper.getMainLooper());
            case 39:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 40:
                return new in.swiggy.android.dish.impl.a();
            case RequestError.NO_DEV_KEY /* 41 */:
                FoodDiscoveryFragment foodDiscoveryFragment4 = p2Var.f40112a;
                foodDiscoveryFragment4.getClass();
                return (in.swiggy.android.dishkit.interfaces.a) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment4.u1()).h5.getF87262a();
            case 42:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) p2Var.p.get(), dagger.internal.b.a(p2Var.b.N), (String) p2Var.p.get());
            case 43:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) p2Var.B.get(), (io.reactivex.internal.disposables.a) p2Var.T1.get());
                p2.b(p2Var, dVarA);
                return dVarA;
            case 44:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) p2Var.c2.get());
            case 45:
                return new in.swiggy.android.mxn.feature.reels.analytics.b((in.swiggy.android.analytics.interfaces.a) p2Var.b.N.get(), (String) p2Var.p.get());
            case 46:
                in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) p2Var.I2.get();
                dagger.b bVar2 = (dagger.b) p2Var.J2.f27364a;
                dagger.b bVar3 = (dagger.b) p2Var.L2.f27364a;
                dagger.b bVar4 = (dagger.b) p2Var.M2.f27364a;
                dagger.b bVar5 = (dagger.b) p2Var.N2.f27364a;
                String str = (String) p2Var.p.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                io.reactivex.internal.disposables.a aVar3 = (io.reactivex.internal.disposables.a) p2Var.T1.get();
                String str2 = (String) p2Var.O2.get();
                String str3 = (String) p2Var.P2.get();
                dagger.b bVar6 = (dagger.b) p2Var.J3.f27364a;
                dagger.b bVar7 = (dagger.b) p2Var.K3.f27364a;
                dagger.b bVar8 = (dagger.b) p2Var.N3.f27364a;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar9 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                MutableLiveData mutableLiveData = (MutableLiveData) p2Var.X.get();
                in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                dagger.b bVar10 = (dagger.b) p2Var.H3.f27364a;
                dagger.b bVar11 = (dagger.b) p2Var.I3.f27364a;
                ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) p2Var.O3.f27364a));
                ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) p2Var.P3.f27364a));
                in.swiggy.android.dynamicwidget.common.theme.d dVarC = p2Var.c();
                dagger.b bVar12 = (dagger.b) p2Var.Q3.f27364a;
                in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar4 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) p2Var.f40113c.o2.get();
                in.swiggy.android.gridsectionfactory.view.a aVar5 = (in.swiggy.android.gridsectionfactory.view.a) p2Var.c2.get();
                w1 w1Var2 = p2Var.b;
                ImmutableSet immutableSetP3 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarC, bVar12, aVar4, kVar3, aVar5, dagger.internal.b.a(w1Var2.E3), dagger.internal.b.a(w1Var2.La), (SharedPreferences) w1Var2.I.get()));
                ImmutableSet immutableSetP4 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) p2Var.R3.f27364a));
                ImmutableSet immutableSetP5 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) p2Var.S3.f27364a));
                ImmutableSet immutableSetP6 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) p2Var.T3.f27364a));
                ImmutableSet immutableSetP7 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) p2Var.W3.f27364a));
                ImmutableSet immutableSetP8 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) p2Var.X3.f27364a));
                ImmutableSet immutableSetP9 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) p2Var.Y3.f27364a));
                w1 w1Var3 = p2Var.b;
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar, bVar2, bVar3, bVar4, bVar5, str, kVar, dVar, aVar, eVar2, eVar3, cVar, aVar2, kVar2, pVar, sharedPreferences, aVar3, str2, str3, bVar6, bVar7, bVar8, bVar9, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar10, bVar11, immutableSetP, immutableSetP2, immutableSetP3, immutableSetP4, immutableSetP5, immutableSetP6, immutableSetP7, immutableSetP8, immutableSetP9, ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (dagger.b) p2Var.Z3.f27364a, (dagger.b) p2Var.a4.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) p2Var.b4.f27364a, (dagger.b) p2Var.c4.f27364a)), dagger.internal.b.a(p2Var.d4), (dagger.b) p2Var.e4.f27364a, (dagger.b) p2Var.f4.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) p2Var.g4.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) p2Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) p2Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(p2Var.i()));
                cVarC.W = (in.swiggy.android.apputils.d0) p2Var.b.l3.get();
                return cVarC;
            case 47:
                return new in.swiggy.android.mxn.analytics.c((String) p2Var.p.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
            case 49:
            case 50:
            case 53:
            case 54:
            case 87:
            case 89:
                return null;
            case 51:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 52:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 55:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 56:
                p2Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar6 = new in.swiggy.android.dovoucher.factory.a(0);
                aVar6.b = (dagger.b) p2Var.p3.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar6);
                bVarN.f73057c = (dagger.b) p2Var.t3.f27364a;
                w1 w1Var4 = p2Var.b;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                n0VarA.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar13 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get());
                bVar13.f72382c = (dagger.b) p2Var.u3.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar13);
                aVarV.b = (dagger.b) p2Var.w3.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) p2Var.x3.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) p2Var.C3.f27364a;
                aVarA.b = (dagger.b) p2Var.D3.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var4.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) p2Var.E3.f27364a;
                n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get()));
                n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get()));
                n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), da.c(w1Var4)));
                n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get(), 0));
                m3 m3Var2 = p2Var.f40113c;
                n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get(), p2Var.i()));
                n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), w1Var4.n0(), dagger.internal.b.a(w1Var4.Y), (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get(), p2Var.i()));
                n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get(), 1));
                n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var4.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get(), (in.swiggy.android.instamart.repository.d) w1Var4.cb.get()));
                n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(p2Var.c(), da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) p2Var.G3.get(), (dagger.b) p2Var.B.f27364a));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA.a());
            case 57:
                return new in.swiggy.android.dovoucher.usecase.f();
            case 58:
                in.swiggy.android.dovoucher.usecase.d dVar2 = new in.swiggy.android.dovoucher.usecase.d((in.swiggy.android.dovoucher.usecase.b) w1Var.Za.get());
                p2Var.getClass();
                dVar2.b = new in.swiggy.android.dovoucher.usecase.f();
                return dVar2;
            case 59:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 61:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 62:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                p2Var.getClass();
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
            case 64:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar14 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var.v3.get();
                aVar7.getClass();
                bVar14.b = aVar7;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar15 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var.v3.get();
                aVar8.getClass();
                bVar15.b = aVar8;
                return ImmutableMap.l(rxWidgetType, bVar14, rxWidgetType2, bVar15);
            case 65:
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
                w1 w1Var5 = p2Var.b;
                w1 w1Var6 = p2Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar4, cVar2, jVar, iVar, aVar9, aVar10, kVar5, bVar16, bVar17, sharedPreferences2, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var5.f40463h.get()), (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) p2Var.C.get(), (in.swiggy.android.dishkit.interfaces.a) p2Var.v2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) p2Var.T1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) p2Var.V.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 66:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar11 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var.v3.get();
                aVar12.getClass();
                aVar11.b = aVar12;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar13 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var.v3.get();
                aVar14.getClass();
                aVar13.b = aVar14;
                return ImmutableMap.l(rxWidgetType3, aVar11, rxWidgetType4, aVar13);
            case 67:
                return Optional.of(dagger.internal.b.a(p2Var.A3));
            case 68:
                in.swiggy.android.widget.grid.rxcards.factory.b bVar18 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) p2Var.y3.get(), (in.swiggy.android.listingkit.interfaces.e) p2Var.z3.get(), (in.swiggy.android.listingkit.handlers.c) p2Var.V.get(), (String) p2Var.p.get(), (io.reactivex.internal.disposables.a) p2Var.T1.get(), ((Boolean) m3Var.S3.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                p2Var.h(bVar18);
                return bVar18;
            case 69:
                String str4 = (String) p2Var.p.get();
                str4.getClass();
                return new in.swiggy.android.feature.landing.analytics.c(str4, 7);
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                String str5 = (String) p2Var.p.get();
                str5.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str5, null, "dish_view", 0);
            case 71:
                p2Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                p2 p2Var2 = p2Var.f40114d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var2.v3.get();
                aVar15.getClass();
                cVar3.b = aVar15;
                n0VarA3.b(obj, cVar3);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var2.v3.get();
                aVar16.getClass();
                cVar4.b = aVar16;
                n0VarA3.b(obj2, cVar4);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var2.v3.get();
                aVar17.getClass();
                cVar5.b = aVar17;
                n0VarA3.b(obj3, cVar5);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar18 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var2.v3.get();
                aVar18.getClass();
                cVar6.b = aVar18;
                n0VarA3.b(obj4, cVar6);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar19 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var2.v3.get();
                aVar19.getClass();
                cVar7.b = aVar19;
                n0VarA3.b(obj5, cVar7);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) p2Var2.v3.get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 72:
                p2Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 73:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar20 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var7 = p2Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar20, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var7.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), p2Var.F3, (IFeatureFlags) w1Var7.f40463h.get(), dagger.internal.b.a(w1Var7.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var7.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var7.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var7.Y.get(), p2Var.V, w1Var7.P0(), (in.swiggy.android.analytics.impl.a) w1Var7.Q.get(), w1Var7.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), dagger.internal.b.a(w1Var7.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) p2Var.k3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var7.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get(), w1Var7.n0(), w1Var7.H(), w1Var7.J0(), (in.swiggy.android.imCart.u) w1Var7.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) p2Var.f40113c.o2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var7.y9.get(), w1Var7.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.android.apputils.c0) w1Var7.s3.get()));
            case 74:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) p2Var.T1.get());
            case 75:
                return new in.swiggy.android.listingkit.utils.f(p2Var.i());
            case 76:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 77:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 78:
                return l0.a();
            case 79:
                w1 w1Var8 = p2Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get()));
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 81:
                in.swiggy.android.viewmodelfactories.c cVar8 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) p2Var.i4.get(), (in.swiggy.android.listingkit.interfaces.e) p2Var.j4.get(), (dagger.b) p2Var.k4.f27364a, (dagger.b) p2Var.l4.f27364a, (dagger.b) p2Var.m4.f27364a, (dagger.b) p2Var.n4.f27364a, (dagger.b) p2Var.o4.f27364a, (io.reactivex.internal.disposables.a) p2Var.T1.get(), (dagger.b) p2Var.p4.f27364a, (dagger.b) p2Var.q4.f27364a, (dagger.b) p2Var.r4.f27364a, (dagger.b) p2Var.t4.f27364a, (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(p2Var.b.l3);
                return cVar8;
            case 82:
                return new in.swiggy.android.feature.landing.analytics.c((String) p2Var.p.get(), 3);
            case 83:
                String str6 = (String) p2Var.p.get();
                str6.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str6, null, "dish_view", 1);
            case 84:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 85:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(p2Var.s3), dagger.internal.b.a(p2Var.v), dagger.internal.b.a(p2Var.z), dagger.internal.b.a(p2Var.w), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(p2Var.y), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 86:
                return 0L;
            case 88:
                String str7 = (String) p2Var.p.get();
                Map mapK = p2Var.k();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                str7.getClass();
                mapK.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str7, mapK, bVarT);
            case 90:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar19 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) p2Var.A4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                p2Var.g(bVar19);
                return bVar19;
            case 91:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) p2Var.g4.f27364a));
            case 92:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 93:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get());
            case 94:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 95:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 96:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 97:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 98:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) p2Var.F2.get());
            case 99:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object C() {
        m3 m3Var = (m3) this.f40046c;
        c3 c3Var = (c3) this.f40048e;
        int i2 = 3;
        int i3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                in.swiggy.android.feature.collection.k0 k0Var = new in.swiggy.android.feature.collection.k0((SharedPreferences) w1Var.f40459d.get(), w1Var.A(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), c3Var.r(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                c3.b(c3Var, k0Var);
                return k0Var;
            case 1:
                return new in.swiggy.android.tejas.feature.relevance.b(c3Var.u(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
            case 2:
                CollectionFragment collectionFragment = c3Var.f39394a;
                collectionFragment.getClass();
                io.reactivex.disposables.a aVar = ((in.swiggy.android.feature.collection.k0) collectionFragment.u1()).a2;
                com.facebook.appevents.internal.e.i(aVar);
                return aVar;
            case 3:
                return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 4:
                return new in.swiggy.android.viewmodelfactoryutils.l(c3Var.x(), c3Var.p(), w1Var.t(), (String) c3Var.f39404l.get());
            case 5:
                in.swiggy.android.feature.listing.factories.f fVarZ = c3Var.z();
                in.swiggy.android.discovery.utils.cache.k.a(fVarZ, (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get(), (in.swiggy.android.mxn.feature.reels.analytics.b) c3Var.D2.get(), c3Var.f39394a);
                return fVarZ;
            case 6:
                String str = (String) c3Var.f39404l.get();
                String str2 = (String) c3Var.f39405m.get();
                String str3 = (String) c3Var.n.get();
                in.swiggy.android.mxn.analytics.c cVar = new in.swiggy.android.mxn.analytics.c((String) c3Var.f39404l.get());
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                str.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.mxn.analytics.d(str, str2, str3, cVar, sharedPreferences);
            case 7:
                return in.swiggy.android.discovery.utils.cache.k.l(c3Var.f39394a, (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 8:
                CollectionFragment collectionFragment2 = c3Var.f39394a;
                collectionFragment2.getClass();
                return ((in.swiggy.android.feature.collection.k0) collectionFragment2.u1()).t3;
            case 9:
                CollectionFragment collectionFragment3 = c3Var.f39394a;
                collectionFragment3.getClass();
                return ((in.swiggy.android.feature.collection.k0) collectionFragment3.u1()).u3;
            case 10:
                String str4 = (String) c3Var.f39404l.get();
                return m0.z(str4, str4);
            case 11:
                return in.swiggy.android.discovery.utils.cache.k.o((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 12:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 13:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 14:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 15:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 16:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 17:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 18:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new io.reactivex.processors.c();
            case 20:
                CollectionFragment collectionFragment4 = c3Var.f39394a;
                collectionFragment4.getClass();
                return (in.swiggy.android.listingkit.handlers.a) collectionFragment4.u1();
            case 21:
                String str5 = (String) c3Var.f39404l.get();
                return n0.u(str5, str5);
            case 22:
                CollectionFragment collectionFragment5 = c3Var.f39394a;
                collectionFragment5.getClass();
                return (in.swiggy.android.listingkit.handlers.c) collectionFragment5.u1();
            case 23:
                CollectionFragment collectionFragment6 = c3Var.f39394a;
                collectionFragment6.getClass();
                return (in.swiggy.android.facets.a) collectionFragment6.u1();
            case 24:
                return new MutableLiveData();
            case 25:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) c3Var.y.get();
                bVar.getClass();
                return bVar;
            case 26:
                CollectionFragment collectionFragment7 = c3Var.f39394a;
                collectionFragment7.getClass();
                io.reactivex.disposables.a aVar2 = ((in.swiggy.android.feature.collection.k0) collectionFragment7.u1()).a2;
                com.facebook.appevents.internal.e.i(aVar2);
                return aVar2;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 28:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(c3Var.a2), dagger.internal.b.a(c3Var.b2));
            case 29:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) c3Var.o());
            case 30:
                return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) c3Var.y());
            case 31:
                return new in.swiggy.android.dovoucher.utils.b();
            case 32:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var2 = c3Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) c3Var.f39404l.get(), (Handler) c3Var.n2.get());
            case 33:
                return new Handler(Looper.getMainLooper());
            case 34:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.dish.impl.a();
            case 36:
                CollectionFragment collectionFragment8 = c3Var.f39394a;
                collectionFragment8.getClass();
                return (in.swiggy.android.dishkit.interfaces.a) collectionFragment8.u1();
            case 37:
                return c3Var.s();
            case 38:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) c3Var.z.get(), (io.reactivex.internal.disposables.a) c3Var.A1.get());
                c3.c(c3Var, dVarA);
                return dVarA;
            case 39:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) c3Var.a2.get());
            case 40:
                return c3Var.t();
            case RequestError.NO_DEV_KEY /* 41 */:
                in.swiggy.android.feature.listing.factories.c cVarD = c3Var.d();
                CollectionFragment collectionFragment9 = c3Var.f39394a;
                collectionFragment9.getClass();
                if (((in.swiggy.android.feature.collection.k0) collectionFragment9.u1()).s7()) {
                    ThemeCategories themeCategories = ThemeCategories.THEME_GOURMET;
                    themeCategories.getClass();
                    cVarD.X = themeCategories;
                }
                return cVarD;
            case 42:
                String str6 = (String) c3Var.f39404l.get();
                String str7 = (String) c3Var.f39405m.get();
                String str8 = (String) c3Var.n.get();
                in.swiggy.android.mxn.analytics.c cVar2 = new in.swiggy.android.mxn.analytics.c((String) c3Var.f39404l.get());
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                str6.getClass();
                sharedPreferences2.getClass();
                return new in.swiggy.android.mxn.analytics.d(str6, str7, str8, cVar2, sharedPreferences2);
            case 43:
            case 47:
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
            case 81:
            case 86:
                return null;
            case 44:
                CollectionFragment collectionFragment10 = c3Var.f39394a;
                collectionFragment10.getClass();
                return ((in.swiggy.android.feature.collection.k0) collectionFragment10.u1()).t3;
            case 45:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 46:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 49:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 50:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) c3Var.n());
            case 51:
                return new in.swiggy.android.dovoucher.usecase.f();
            case 52:
                in.swiggy.android.dovoucher.usecase.d dVarE = in.swiggy.android.discovery.utils.cache.k.e((in.swiggy.android.dovoucher.usecase.b) w1Var.Za.get());
                c3Var.getClass();
                dVarE.b = new in.swiggy.android.dovoucher.usecase.f();
                return dVarE;
            case 53:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 54:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 55:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 56:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 57:
                return c3Var.q();
            case 58:
                return ImmutableMap.l(RxWidgetType.CHICLET, c3Var.v(), RxWidgetType.GRID_RESTAURANT, c3Var.w());
            case 59:
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) c3Var.b.f40463h.get()), (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) c3Var.A.get(), (in.swiggy.android.dishkit.interfaces.a) c3Var.s2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) c3Var.b.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) c3Var.A1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) c3Var.b.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) c3Var.b.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) c3Var.T.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) c3Var.b.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                RxWidgetType rxWidgetType = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var.r3.get();
                aVar4.getClass();
                aVar3.b = aVar4;
                RxWidgetType rxWidgetType2 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var.r3.get();
                aVar6.getClass();
                aVar5.b = aVar6;
                return ImmutableMap.l(rxWidgetType, aVar3, rxWidgetType2, aVar5);
            case 61:
                return Optional.of(dagger.internal.b.a(c3Var.w3));
            case 62:
                in.swiggy.android.widget.grid.rxcards.factory.b bVar2 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) c3Var.u3.get(), (in.swiggy.android.listingkit.interfaces.e) c3Var.v3.get(), (in.swiggy.android.listingkit.handlers.c) c3Var.T.get(), (String) c3Var.f39404l.get(), (io.reactivex.internal.disposables.a) c3Var.A1.get(), ((Boolean) m3Var.S3.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                c3Var.l(bVar2);
                return bVar2;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                String str9 = (String) c3Var.f39404l.get();
                String str10 = (String) c3Var.f39405m.get();
                String str11 = (String) c3Var.n.get();
                in.swiggy.android.mxn.analytics.c cVar3 = new in.swiggy.android.mxn.analytics.c((String) c3Var.f39404l.get());
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                str9.getClass();
                sharedPreferences3.getClass();
                return new in.swiggy.android.mxn.analytics.d(str9, str10, str11, cVar3, sharedPreferences3);
            case 64:
                String str12 = (String) c3Var.f39404l.get();
                in.swiggy.android.repositories.listing.d dVar = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
                String str13 = (String) c3Var.f39405m.get();
                str12.getClass();
                dVar.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str12, dVar, str13);
            case 65:
                c3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                c3 c3Var2 = c3Var.f39396d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var2.r3.get();
                aVar7.getClass();
                cVar4.b = aVar7;
                n0VarA.b(obj, cVar4);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar8 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var2.r3.get();
                aVar8.getClass();
                cVar5.b = aVar8;
                n0VarA.b(obj2, cVar5);
                k0.s(n0VarA, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var2.r3.get();
                aVar9.getClass();
                cVar6.b = aVar9;
                n0VarA.b(obj3, cVar6);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var2.r3.get();
                aVar10.getClass();
                cVar7.b = aVar10;
                n0VarA.b(obj4, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var2.r3.get();
                aVar11.getClass();
                cVar8.b = aVar11;
                n0VarA.b(obj5, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) c3Var2.r3.get(), n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 66:
                c3Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                m0.B(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA2, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA2, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA2, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 67:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar12 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(z, 24);
                w1 w1Var3 = c3Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar12, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var3.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get(), c3Var.B3, (IFeatureFlags) w1Var3.f40463h.get(), dagger.internal.b.a(w1Var3.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var3.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var3.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var3.Y.get(), c3Var.T, w1Var3.P0(), (in.swiggy.android.analytics.impl.a) w1Var3.Q.get(), w1Var3.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), dagger.internal.b.a(w1Var3.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) c3Var.g3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var3.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var3.Z.get(), w1Var3.n0(), w1Var3.H(), w1Var3.J0(), (in.swiggy.android.imCart.u) w1Var3.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) c3Var.f39395c.o2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var3.y9.get(), w1Var3.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get(), (in.swiggy.android.apputils.c0) w1Var3.s3.get()));
            case 68:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) c3Var.A1.get());
            case 69:
                return new in.swiggy.android.listingkit.utils.f(c3Var.m());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 71:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 72:
                return l0.a();
            case 73:
                w1 w1Var4 = c3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var4.r.get()));
            case 74:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 75:
                in.swiggy.android.viewmodelfactories.c cVar9 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) c3Var.e4.get(), (in.swiggy.android.listingkit.interfaces.e) c3Var.f4.get(), (dagger.b) c3Var.g4.f27364a, (dagger.b) c3Var.h4.f27364a, (dagger.b) c3Var.i4.f27364a, (dagger.b) c3Var.j4.f27364a, (dagger.b) c3Var.k4.f27364a, (io.reactivex.internal.disposables.a) c3Var.A1.get(), (dagger.b) c3Var.l4.f27364a, (dagger.b) c3Var.m4.f27364a, (dagger.b) c3Var.n4.f27364a, (dagger.b) c3Var.p4.f27364a, (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(c3Var.b.l3);
                return cVar9;
            case 76:
                return new in.swiggy.android.feature.landing.analytics.c((String) c3Var.f39404l.get(), 3);
            case 77:
                String str14 = (String) c3Var.f39404l.get();
                str14.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str14, null, "dish_view", 1);
            case 78:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 79:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(c3Var.o3), dagger.internal.b.a(c3Var.t), dagger.internal.b.a(c3Var.x), dagger.internal.b.a(c3Var.u), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(c3Var.w), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                CollectionFragment collectionFragment11 = c3Var.f39394a;
                collectionFragment11.getClass();
                return Long.valueOf(((in.swiggy.android.feature.collection.k0) collectionFragment11.u1()).b2);
            case 82:
                dagger.internal.e eVar = c3Var.f39404l;
                w1 w1Var5 = c3Var.b;
                String str15 = (String) eVar.get();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(17);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar13 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                aVar13.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                aVar13.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVar13.f79389c = (IFeatureFlags) w1Var5.f40463h.get();
                aVar13.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var5.f40463h.get());
                aVar13.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get();
                m3 m3Var2 = c3Var.f39395c;
                aVar13.f79392f = (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get();
                aVar13.f79394h = (io.reactivex.internal.disposables.a) c3Var.A1.get();
                aVar13.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                aVar13.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get();
                aVar13.f79397k = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                aVar13.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var5.x9.get();
                aVar13.f79399m = (io.reactivex.processors.b) c3Var.y.get();
                aVar13.n = dagger.internal.b.a(w1Var5.y9);
                aVar13.o = (in.swiggy.android.mndutils.interfaces.p) m3Var2.n2.get();
                aVar13.p = (SharedPreferences) w1Var5.f40459d.get();
                aVar13.f79393g = (in.swiggy.android.listingkit.handlers.a) c3Var.A.get();
                n0VarA3.b(DinersoneRestaurantEntity.class, aVar13);
                n0VarA3.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var5.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) c3Var.f39404l.get()), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var5.l3.get(), dagger.internal.b.a(c3Var.Z1), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var5.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.listingkit.handlers.b) c3Var.y4.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.menucommons.datamodel.h1) m3Var2.W3.get(), (in.swiggy.android.menu.impl.a) c3Var.d3.get(), (in.swiggy.android.differentialapps.b) w1Var5.s.get(), dagger.internal.b.a(c3Var.c2)));
                n0VarA3.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.menu.impl.a) c3Var.d3.get(), (in.swiggy.android.differentialapps.b) w1Var5.s.get()));
                in.swiggy.android.widget.multisizemxn.a aVar14 = new in.swiggy.android.widget.multisizemxn.a((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var2.n2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get(), (SharedPreferences) w1Var5.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var5.f40466k.get(), w1Var5.j0(), w1Var5.i0(), (IFeatureFlags) w1Var5.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var5.u5.get(), (in.swiggy.android.differentialapps.b) w1Var5.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get()), c3Var.m());
                aVar14.s = (io.reactivex.d) c3Var.C0.get();
                aVar14.t = (io.reactivex.internal.disposables.a) c3Var.A1.get();
                aVar14.u = (in.swiggy.android.cappingsdk.b) w1Var5.U7.get();
                aVar14.v = (MutableLiveData) c3Var.V.get();
                aVar14.w = (MutableLiveData) c3Var.z4.get();
                aVar14.x = (in.swiggy.android.mndutils.h) w1Var5.q9.get();
                aVar14.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var5.o.get(), (SharedPreferences) w1Var5.f40459d.get());
                aVar14.z = (BusinessLine) c3Var.A4.get();
                aVar14.A = (in.swiggy.android.apputils.d0) w1Var5.l3.get();
                aVar14.B = (dagger.b) c3Var.z.f27364a;
                aVar14.q = (in.swiggy.android.listingkit.handlers.c) c3Var.T.get();
                aVar14.r = (in.swiggy.android.listingkit.interfaces.v) c3Var.B4.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar14);
                in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) c3Var.G4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var5.l3.get());
                jVar.f69456e = dagger.internal.b.a(w1Var5.L7);
                jVar.f69457f = dagger.internal.b.a(w1Var5.K7);
                n0VarA3.b(ClusterCardContainerEntity.class, jVar);
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar3 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) c3Var.F4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var5.r.get());
                c3Var.k(bVar3);
                n0VarA3.b(ItemsCollectionCardEntity.class, bVar3);
                in.swiggy.android.feature.progressivebanner.b bVar4 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.cappingsdk.b) w1Var5.U7.get());
                bVar4.f49873f = (in.swiggy.android.listingkit.handlers.c) c3Var.T.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar4);
                in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA3, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get(), (SharedPreferences) w1Var5.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var5.U7.get(), (io.reactivex.internal.disposables.a) c3Var.A1.get(), (io.reactivex.processors.a) w1Var5.Y8.get(), (MutableLiveData) c3Var.V.get()));
                aVarX.f31177a = (dagger.b) c3Var.H4.f27364a;
                aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get();
                aVarX.f31178c = (IFeatureFlags) w1Var5.f40463h.get();
                aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                aVarX.f31182g = dagger.internal.b.a(c3Var.K4);
                aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                aVarX.f31184i = (BusinessLine) c3Var.A4.get();
                aVarX.f31185j = dagger.internal.b.a(w1Var5.f40459d);
                aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get();
                aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) c3Var.T.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
                in.swiggy.android.widget.primaryfilters.a aVar15 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (IFeatureFlags) w1Var5.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var5.s3.get(), (in.swiggy.android.commons.utils.a) w1Var5.f40467l.get(), (SharedPreferences) w1Var5.f40459d.get());
                aVar15.f76407h = (in.swiggy.android.listingkit.handlers.c) c3Var.T.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar15);
                in.swiggy.android.feature.progressivebanner.b bVar5 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) c3Var.O4.f27364a);
                bVar5.b = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                bVar5.f49870c = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                bVar5.f49872e = (in.swiggy.android.mndutils.interfaces.p) m3Var2.n2.get();
                bVar5.f49873f = (in.swiggy.android.listingkit.interfaces.k) m3Var2.o2.get();
                n0VarA3.b(StackedDiscoveryWidgetEntity.class, bVar5);
                in.swiggy.android.widget.inlineFilters.utils.b bVar6 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) c3Var.Q4.f27364a);
                bVar6.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                bVar6.f73570c = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA3, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar6);
                aVarV.b = (dagger.b) c3Var.v4.f27364a;
                in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA3, NudgeListingCardEntity.class, aVarV);
                aVarY.b = (dagger.b) c3Var.J.f27364a;
                n0VarA3.b(BalanceSummaryWidgetEntity.class, aVarY);
                ImmutableMap immutableMapA = n0VarA3.a();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                str15.getClass();
                immutableMapA.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str15, immutableMapA, bVarT);
            case 83:
                c3Var.f39394a.getClass();
                return null;
            case 84:
                return new MutableLiveData();
            case 85:
                BusinessLine businessLine = BusinessLine.Food;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 87:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar7 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) c3Var.F4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                c3Var.k(bVar7);
                return bVar7;
            case 88:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) c3Var.c4.f27364a));
            case 89:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 90:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get());
            case 91:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 92:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 93:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 94:
                return in.swiggy.android.dagger.gifting.a.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) c3Var.A4.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) c3Var.I4.get(), ((Boolean) c3Var.J4.get()).booleanValue(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
            case 95:
                DiscoveryType discoveryType = DiscoveryType.COLLECTION;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 96:
                CollectionFragment collectionFragment12 = c3Var.f39394a;
                collectionFragment12.getClass();
                return Boolean.valueOf(collectionFragment12.getActivity() instanceof HomeActivity);
            case 97:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) m3Var.d2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 98:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) c3Var.C2.get());
            case 99:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public Object D() {
        m3 m3Var = (m3) this.f40046c;
        d3 d3Var = (d3) this.f40048e;
        int i2 = 1;
        int i3 = 2;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                in.swiggy.android.discovery.pageviewmodels.k kVar = new in.swiggy.android.discovery.pageviewmodels.k((in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(d3Var.f39447f), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.lb), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.discovery.models.d) d3Var.f39448g.get(), (Context) w1Var.f40460e.get(), (in.swiggy.android.discovery.pageviewmodels.f0) d3Var.f39454m.get(), (in.swiggy.android.splashcommon.b) m3Var.C1.get(), dagger.internal.b.a(m3Var.V3), (in.swiggy.android.feature.dineout.loyalty.e) m3Var.u3.get(), (in.swiggy.android.commonsui.lifecycle.a) d3Var.n.get(), (in.swiggy.android.discovery.dynamicbottombar.d) w1Var.Y7.get());
                d3.c(d3Var, kVar);
                return kVar;
            case 1:
                return in.swiggy.android.dagger.gifting.a.r(d3Var.f39443a, (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get());
            case 2:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 3:
                return in.swiggy.android.dagger.appanalytics.b.y((in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 4:
                return in.swiggy.android.dagger.gifting.a.w((in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.clusterwidget.masthead.b) d3Var.f39453l.get(), (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), d3Var.f39443a, (IFeatureFlags) w1Var.f40463h.get());
            case 5:
                return in.swiggy.android.dagger.gifting.a.m((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) d3Var.f39449h.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) d3Var.f39450i.get(), ((Boolean) d3Var.f39451j.get()).booleanValue(), (Boolean) d3Var.f39452k.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
            case 6:
                in.swiggy.android.discovery.usecases.q qVar = (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get();
                qVar.getClass();
                BusinessLine businessLineC = qVar.c();
                com.facebook.appevents.internal.e.i(businessLineC);
                return businessLineC;
            case 7:
                in.swiggy.android.discovery.usecases.q qVar2 = (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get();
                qVar2.getClass();
                DiscoveryType discoveryTypeK = qVar2.k();
                com.facebook.appevents.internal.e.i(discoveryTypeK);
                return discoveryTypeK;
            case 8:
                DiscoveryFragment discoveryFragment = d3Var.f39443a;
                discoveryFragment.getClass();
                return Boolean.valueOf(discoveryFragment.getActivity() instanceof HomeActivity);
            case 9:
                in.swiggy.android.discovery.usecases.q qVar3 = (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get();
                qVar3.getClass();
                return Boolean.valueOf(qVar3.E());
            case 10:
                DiscoveryFragment discoveryFragment2 = d3Var.f39443a;
                in.swiggy.android.discovery.usecases.q qVar4 = (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get();
                discoveryFragment2.getClass();
                qVar4.getClass();
                if (qVar4.c() == BusinessLine.Instamart) {
                    return (in.swiggy.android.commonsui.lifecycle.a) discoveryFragment2.r2.getF87262a();
                }
                return null;
            case 11:
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c((in.swiggy.android.listingkit.interfaces.e) d3Var.p.get(), (dagger.b) d3Var.v.get(), (dagger.b) d3Var.x.get(), (dagger.b) d3Var.y.get(), (dagger.b) d3Var.z.get(), (String) d3Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) d3Var.B.get(), (String) d3Var.C.get(), (String) d3Var.D.get(), (dagger.b) d3Var.t2.get(), (dagger.b) d3Var.u2.get(), (dagger.b) d3Var.x2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) d3Var.y2.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) d3Var.r2.get(), (dagger.b) d3Var.s2.get(), d3Var.y(), d3Var.D(), d3Var.A(), d3Var.F(), d3Var.C(), d3Var.x(), d3Var.H(), d3Var.B(), d3Var.z(), d3Var.E(), d3Var.G(), dagger.internal.b.a(d3Var.O2), (dagger.b) d3Var.P2.get(), (dagger.b) d3Var.Q2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), d3Var.I(), d3Var.q(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) d3Var.b.f40465j.get()), d3Var.o());
                d3.b(d3Var, cVarC);
                return cVarC;
            case 12:
                return d3Var.e();
            case 13:
                in.swiggy.android.discovery.usecases.q qVar5 = (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get();
                qVar5.getClass();
                return qVar5.s();
            case 14:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) d3Var.q.get();
                bVar.getClass();
                return bVar;
            case 15:
                return new io.reactivex.processors.c();
            case 16:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) d3Var.s.get());
            case 17:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) d3Var.s());
            case 18:
                DiscoveryFragment discoveryFragment3 = d3Var.f39443a;
                discoveryFragment3.getClass();
                return (in.swiggy.android.listingkit.handlers.c) discoveryFragment3.u1();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DiscoveryFragment discoveryFragment4 = d3Var.f39443a;
                discoveryFragment4.getClass();
                return (in.swiggy.android.listingkit.handlers.a) discoveryFragment4.u1();
            case 20:
                io.reactivex.disposables.a aVar = (io.reactivex.disposables.a) d3Var.A.get();
                aVar.getClass();
                return aVar;
            case 21:
                return new io.reactivex.disposables.a();
            case 22:
                DiscoveryFragment discoveryFragment5 = d3Var.f39443a;
                discoveryFragment5.getClass();
                return ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment5.u1()).f42242d.j();
            case 23:
            case 38:
                return null;
            case 24:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 25:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 26:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 28:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 29:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 30:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 31:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 32:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 33:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 34:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.dish.impl.a();
            case 36:
                DiscoveryFragment discoveryFragment6 = d3Var.f39443a;
                discoveryFragment6.getClass();
                return (in.swiggy.android.dishkit.interfaces.a) discoveryFragment6.u1();
            case 37:
                String str = (String) d3Var.o.get();
                dagger.a aVarA = dagger.internal.b.a(w1Var.N);
                str.getClass();
                aVarA.getClass();
                return new in.swiggy.android.itemcollection.quicks.analytics.a(str, aVarA, "Food");
            case 39:
                return new in.swiggy.android.menu.impl.a();
            case 40:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) d3Var.r());
            case 42:
                return new in.swiggy.android.dovoucher.usecase.f();
            case 43:
                in.swiggy.android.dovoucher.usecase.d dVarE = in.swiggy.android.discovery.utils.cache.k.e((in.swiggy.android.dovoucher.usecase.b) w1Var.Za.get());
                d3Var.getClass();
                dVarE.b = new in.swiggy.android.dovoucher.usecase.f();
                return dVarE;
            case 44:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 45:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 46:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 47:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return d3Var.v();
            case 49:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) d3Var.O.get(), (io.reactivex.internal.disposables.a) d3Var.B.get());
                d3.d(d3Var, dVarA);
                return dVarA;
            case 50:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                d3Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
                aVar2.getClass();
                bVar2.b = aVar2;
                return ImmutableMap.l(rxWidgetType, bVar2, RxWidgetType.GRID_RESTAURANT, d3Var.w());
            case 51:
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) d3Var.b.f40463h.get()), (ICartServiceProvider) m3Var.w2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) d3Var.w.get(), (in.swiggy.android.dishkit.interfaces.a) d3Var.x1.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) d3Var.b.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) d3Var.B.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) d3Var.b.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(0), new in.swiggy.android.mxn.feature.floatingwidget.view.a(28), new in.swiggy.android.mxn_common.helpers.b(29), new in.swiggy.android.mxn.feature.floatingwidget.view.a(29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) d3Var.b.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) d3Var.u.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) d3Var.b.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 52:
                RxWidgetType rxWidgetType2 = RxWidgetType.RESTAURANT_COLLECTION;
                d3Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
                aVar4.getClass();
                aVar3.b = aVar4;
                RxWidgetType rxWidgetType3 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
                aVar6.getClass();
                aVar5.b = aVar6;
                return ImmutableMap.l(rxWidgetType2, aVar3, rxWidgetType3, aVar5);
            case 53:
                return d3Var.u();
            case 54:
                d3Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
                m0.B(n0VarA, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 55:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar7 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr2 == true ? 1 : 0, 24);
                w1 w1Var2 = d3Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar7, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var2.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), d3Var.p2, (IFeatureFlags) w1Var2.f40463h.get(), dagger.internal.b.a(w1Var2.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var2.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var2.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var2.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var2.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get(), d3Var.u, w1Var2.P0(), (in.swiggy.android.analytics.impl.a) w1Var2.Q.get(), w1Var2.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), dagger.internal.b.a(w1Var2.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) d3Var.Y1.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var2.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var2.Z.get(), w1Var2.n0(), w1Var2.H(), w1Var2.J0(), (in.swiggy.android.imCart.u) w1Var2.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) d3Var.f39444c.o2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var2.y9.get(), w1Var2.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.apputils.c0) w1Var2.s3.get()));
            case 56:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) d3Var.B.get());
            case 57:
                return new in.swiggy.android.listingkit.utils.f(d3Var.p());
            case 58:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 59:
                return new MutableLiveData();
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 61:
                return l0.a();
            case 62:
                w1 w1Var3 = d3Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get()));
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 64:
                in.swiggy.android.analytics.impl.a aVar8 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                in.swiggy.android.analytics.newrelic.b bVar3 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                aVar8.getClass();
                bVar3.getClass();
                return new in.swiggy.android.discovery.instamart.b(aVar8, bVar3);
            case 65:
                return new in.swiggy.android.discovery.utils.cache.h((IFeatureFlags) w1Var.f40463h.get(), d3Var.i(), dagger.internal.b.a(w1Var.v), (in.swiggy.android.discovery.utils.cache.n) w1Var.W2.get(), dagger.internal.b.a(w1Var.s3));
            case 66:
                return new in.swiggy.android.discovery.d((in.swiggy.android.discovery.collection.b) d3Var.V2.get(), d3Var.i(), new com.google.android.gms.dynamic.d((in.swiggy.koordinates.compass.core.b) d3Var.b.v.get(), (in.swiggy.android.tejas.feature.discovery.food.b) d3Var.W2.get()), (in.swiggy.android.dosceneshome.repository.a) m3Var.i2.get(), (in.swiggy.android.instamart.repository.e) d3Var.X2.get(), (in.swiggy.android.instamart.store.d) d3Var.Y2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), dagger.internal.b.a(w1Var.f40463h), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get());
            case 67:
                d3Var.getClass();
                w1 w1Var4 = d3Var.b;
                in.swiggy.android.tejas.feature.landing.d dVar = new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var4.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get());
                m3 m3Var2 = d3Var.f39444c;
                return new in.swiggy.android.discovery.collection.b(new in.swiggy.android.tejas.feature.landing.a(dVar, (in.swiggy.android.tejas.commons.transformers.c) m3Var2.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var2.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var2.k2.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 68:
                in.swiggy.android.tejas.feature.discovery.food.b bVar4 = new in.swiggy.android.tejas.feature.discovery.food.b((in.swiggy.android.tejas.api.c) m3Var.h2.get(), (Map) m3Var.Q2.get());
                bVar4.foodDiscoveryStoreManager = (in.swiggy.android.tejas.feature.discovery.food.d) d3Var.b.J9.get();
                return bVar4;
            case 69:
                return new in.swiggy.android.instamart.repository.e(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) d3Var.b.Z2.get()), m3Var.h(), (in.swiggy.android.tejas.api.c) m3Var.c2.get(), m3Var.g(), new in.swiggy.android.dodigitalmenu.transformers.c(z, 3), (IFeatureFlags) w1Var.f40463h.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.instamart.store.d(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) d3Var.b.Z2.get()), (in.swiggy.android.instamart.store.f) m3Var.a2.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 71:
                in.swiggy.android.commoninterfaces.l lVar = (in.swiggy.android.commoninterfaces.l) w1Var.e1.get();
                DiscoveryFragment discoveryFragment7 = d3Var.f39443a;
                in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar9 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                lVar.getClass();
                discoveryFragment7.getClass();
                cVar.getClass();
                sharedPreferences.getClass();
                aVar9.getClass();
                return new in.swiggy.android.discovery.services.a(lVar, discoveryFragment7, cVar, sharedPreferences, "", aVar9);
            case 72:
                return new in.swiggy.android.apputils.l((SharedPreferences) w1Var.f40459d.get());
            case 73:
                ImmutableSet immutableSetS = ImmutableSet.s((in.swiggy.android.viewmodelfactoryutils.e) d3Var.t4.get(), (in.swiggy.android.viewmodelfactoryutils.e) d3Var.u4.get(), (in.swiggy.android.viewmodelfactoryutils.e) d3Var.A4.get(), (in.swiggy.android.viewmodelfactoryutils.e) d3Var.c5.get());
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(9);
                n0VarA2.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) d3Var.d5.f27364a, (String) d3Var.o.get(), 2));
                n0VarA2.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) d3Var.e5.f27364a, (String) d3Var.o.get(), (in.swiggy.android.listingkit.interfaces.e) d3Var.m3.get()));
                dagger.b bVar5 = (dagger.b) d3Var.f5.f27364a;
                w1 w1Var5 = d3Var.b;
                n0VarA2.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar5, (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (String) d3Var.o.get()));
                n0VarA2.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) d3Var.g5.f27364a, (String) d3Var.o.get(), 0));
                n0VarA2.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) d3Var.h5.f27364a, (String) d3Var.o.get(), 1));
                n0VarA2.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var5.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (dagger.b) d3Var.P.f27364a, (dagger.b) d3Var.R.f27364a, (dagger.b) d3Var.Q.f27364a, (String) d3Var.o.get()));
                n0VarA2.b(DineoutRestaurantBigTileEntity.class, d3Var.f());
                n0VarA2.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), (in.swiggy.android.listingkit.interfaces.k) d3Var.f39444c.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), d3Var.f(), d3Var.g()));
                n0VarA2.b(DineoutRestaurantSmallTileEntity.class, d3Var.g());
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetS, n0VarA2.a(), w1Var.t(), (String) d3Var.o.get());
            case 74:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) d3Var.m3.get(), (in.swiggy.android.listingkit.interfaces.e) d3Var.n3.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) d3Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) d3Var.o3.f27364a, (dagger.b) d3Var.S.f27364a, (dagger.b) d3Var.R.f27364a, (dagger.b) d3Var.p3.f27364a, (dagger.b) d3Var.q3.f27364a, (dagger.b) d3Var.s3.f27364a, (dagger.b) d3Var.t3.f27364a, (dagger.b) d3Var.u3.f27364a, (dagger.b) d3Var.F3.f27364a, (dagger.b) d3Var.G3.f27364a, (dagger.b) d3Var.H3.f27364a, (dagger.b) d3Var.I3.f27364a, (dagger.b) d3Var.J3.f27364a, (dagger.b) d3Var.K3.f27364a, (dagger.b) d3Var.L3.f27364a, (dagger.b) d3Var.M3.f27364a, (dagger.b) d3Var.N3.f27364a, (dagger.b) d3Var.O3.f27364a, (dagger.b) d3Var.P3.f27364a, (dagger.b) d3Var.Q3.f27364a, (dagger.b) d3Var.R3.f27364a, (dagger.b) d3Var.S3.f27364a, (dagger.b) d3Var.T3.f27364a, (dagger.b) d3Var.U3.f27364a, (dagger.b) d3Var.H.f27364a, (dagger.b) d3Var.V3.f27364a, (dagger.b) d3Var.Z3.f27364a, (dagger.b) d3Var.a4.f27364a, (dagger.b) d3Var.b4.f27364a, (dagger.b) d3Var.c4.f27364a, (dagger.b) d3Var.d4.f27364a, (dagger.b) d3Var.f4.f27364a, (dagger.b) d3Var.E.f27364a, (dagger.b) d3Var.g4.f27364a, (dagger.b) d3Var.h4.f27364a, (dagger.b) d3Var.m4.f27364a, (dagger.b) d3Var.C1.f27364a, (dagger.b) d3Var.n4.f27364a, (dagger.b) d3Var.o4.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) d3Var.p4.f27364a, (dagger.b) d3Var.q4.f27364a, (dagger.b) d3Var.r4.f27364a, (dagger.b) d3Var.s4.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) d3Var.t.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) d3Var.w.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) d3Var.u.get();
                return fVar;
            case 75:
                String str2 = (String) d3Var.o.get();
                in.swiggy.android.discovery.analytics.a aVar10 = (in.swiggy.android.discovery.analytics.a) d3Var.l3.get();
                String str3 = (String) d3Var.k3.get();
                String str4 = (String) d3Var.C.get();
                str2.getClass();
                aVar10.getClass();
                str3.getClass();
                return new in.swiggy.android.dodineoutwidgets.analytics.a(str2, str3, str4, new in.swiggy.android.dataencryption.c(aVar10, i3));
            case 76:
                DiscoveryFragment discoveryFragment8 = d3Var.f39443a;
                String str5 = (String) d3Var.k3.get();
                discoveryFragment8.getClass();
                str5.getClass();
                return new in.swiggy.android.discovery.analytics.a(discoveryFragment8, str5);
            case 77:
                in.swiggy.android.discovery.usecases.q qVar6 = (in.swiggy.android.discovery.usecases.q) d3Var.f39446e.get();
                qVar6.getClass();
                return qVar6.e();
            case 78:
                String str6 = (String) d3Var.o.get();
                return m0.z(str6, str6);
            case 79:
                return in.swiggy.android.dagger.appanalytics.b.x((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                String str7 = (String) d3Var.o.get();
                return n0.u(str7, str7);
            case 81:
                DiscoveryFragment discoveryFragment9 = d3Var.f39443a;
                discoveryFragment9.getClass();
                return ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment9.u1()).t4().o4();
            case 82:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(d3Var.s), dagger.internal.b.a(d3Var.X3));
            case 83:
                d3Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 84:
                return new in.swiggy.android.dovoucher.utils.b();
            case 85:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) d3Var.b.G3.get())));
            case 86:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var6 = d3Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var6.o.get(), (SharedPreferences) w1Var6.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) d3Var.o.get(), (Handler) d3Var.j4.get());
            case 87:
                return new Handler(Looper.getMainLooper());
            case 88:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) d3Var.v4.f27364a, (dagger.b) d3Var.w4.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) d3Var.x4.f27364a)), (dagger.b) d3Var.y4.f27364a, (dagger.b) d3Var.z4.f27364a, (String) d3Var.o.get());
            case 89:
                return new in.swiggy.android.instamartcommons.pathways.a((dagger.b) d3Var.Y4.f27364a, (dagger.b) d3Var.Z4.f27364a, (dagger.b) d3Var.a5.f27364a, (dagger.b) d3Var.b5.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (SharedPreferences) w1Var.f40459d.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 90:
                String str8 = (String) d3Var.o.get();
                Map mapT = d3Var.t();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                ImmutableMap immutableMap = (ImmutableMap) mapT;
                str8.getClass();
                immutableMap.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str8, immutableMap, bVarT);
            case 91:
                return new MutableLiveData();
            case 92:
                d3Var.f39443a.getClass();
                return null;
            case 93:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar6 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) d3Var.F4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                d3Var.n(bVar6);
                return bVar6;
            case 94:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) d3Var.R2.f27364a));
            case 95:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) d3Var.X2.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 96:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) d3Var.X2.get());
            case 97:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 98:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 99:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        Object obj;
        Object cVar;
        Object bVar;
        int i2 = this.f40045a;
        int i3 = 27;
        int i4 = 5;
        int i5 = 3;
        int i6 = this.f40047d;
        w1 w1Var = this.b;
        Object obj2 = this.f40048e;
        Object obj3 = this.f40046c;
        switch (i2) {
            case 0:
                int i7 = i6 / 100;
                if (i7 == 0) {
                    return z();
                }
                if (i7 != 1) {
                    defpackage.e.d(i6);
                    return null;
                }
                g1 g1Var = (g1) obj3;
                p0 p0Var = (p0) obj2;
                switch (i6) {
                    case 100:
                        return in.swiggy.android.dagger.gifting.a.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (BusinessLine) p0Var.F4.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) p0Var.Q4.get(), ((Boolean) p0Var.R4.get()).booleanValue(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
                    case 101:
                        DiscoveryType discoveryType = DiscoveryType.COLLECTION;
                        com.facebook.appevents.internal.e.i(discoveryType);
                        return discoveryType;
                    case 102:
                        CollectionFragment collectionFragment = p0Var.f40088a;
                        collectionFragment.getClass();
                        return Boolean.valueOf(collectionFragment.getActivity() instanceof HomeActivity);
                    case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                        return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) p0Var.L4.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                    case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                        return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) p0Var.I2.get());
                    case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                        return new in.swiggy.android.widget.inlineFilters.utils.a();
                    case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                        return in.swiggy.android.dagger.gifting.a.p((in.swiggy.android.discovery.contextualtrigger.triggers.d) g1Var.x1.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.g) p0Var.Z4.get(), new in.swiggy.android.commonapp.navigator.d(i3), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                    case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                        bVar2.getClass();
                        return new in.swiggy.android.discovery.contextualtrigger.triggers.g(bVar2);
                    case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                        return new in.swiggy.android.feature.listing.mutator.c(ImmutableSet.p((in.swiggy.android.feature.listing.mutator.b) p0Var.b5.get()));
                    case 109:
                        return new in.swiggy.android.feature.landing.mutator.a((String) p0Var.q.get());
                    case 110:
                        return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                    case 111:
                        in.swiggy.android.feature.header.location.b bVar3 = new in.swiggy.android.feature.header.location.b((Fragment) p0Var.e5.get());
                        w1 w1Var2 = p0Var.b;
                        bVar3.b = (in.swiggy.android.navigation.a) p0Var.f40089c.U.get();
                        bVar3.f48932c = dagger.internal.b.a(w1Var2.f40463h);
                        return bVar3;
                    case 112:
                        CollectionFragment collectionFragment2 = p0Var.f40088a;
                        collectionFragment2.getClass();
                        return collectionFragment2;
                    case 113:
                        return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
                    case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                        in.swiggy.android.discovery.backToTop.b bVar4 = (in.swiggy.android.discovery.backToTop.b) g1Var.A1.get();
                        in.swiggy.android.discovery.backToTop.a aVar = (in.swiggy.android.discovery.backToTop.a) p0Var.h5.get();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                        w1 w1Var3 = p0Var.b;
                        cVar = new in.swiggy.android.discovery.backToTop.c(bVar4, aVar, cVar2, kVar, new androidx.appcompat.app.t0((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var3.v.get()), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
                        return cVar;
                    case 115:
                        return new in.swiggy.android.discovery.backToTop.a((in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    case 116:
                        obj = (in.swiggy.android.floatingcta.g) p0Var.k5.get();
                        return Optional.of(obj);
                    case 117:
                        return new in.swiggy.android.floatingcta.g((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.floatingcta.d((in.swiggy.android.mvvm.services.k) p0Var.b.r.get()), Optional.of((in.swiggy.android.floatingcta.kit.c) p0Var.j5.get()));
                    case 118:
                        return new in.swiggy.android.feature.collection.floatingcta.a();
                    case 119:
                        obj = (in.swiggy.android.feature.collection.floatingcta.a) p0Var.j5.get();
                        return Optional.of(obj);
                    case 120:
                        in.swiggy.android.feature.web.a aVar2 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                        CollectionFragment collectionFragment3 = p0Var.f40088a;
                        in.swiggy.android.deeplink.c cVar3 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                        aVar2.getClass();
                        collectionFragment3.getClass();
                        cVar3.getClass();
                        sharedPreferences.getClass();
                        aVar3.getClass();
                        return new in.swiggy.android.discovery.services.a(aVar2, collectionFragment3, cVar3, sharedPreferences, "HomeDiscoveryFragment", aVar3);
                    case 121:
                        CollectionFragment collectionFragment4 = p0Var.f40088a;
                        in.swiggy.koordinates.compass.core.b bVar5 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                        LocationManager locationManager = (LocationManager) w1Var.g1.get();
                        in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        collectionFragment4.getClass();
                        bVar5.getClass();
                        locationManager.getClass();
                        aVar4.getClass();
                        return new in.swiggy.android.fragmentservices.impl.e(collectionFragment4, bVar5, locationManager, aVar4);
                    case ModuleDescriptor.MODULE_VERSION /* 122 */:
                        w1 w1Var4 = p0Var.b;
                        return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.u(in.swiggy.android.tejas.dinersone.feature.dineout.a.h((in.swiggy.android.repositories.interfaces.a) w1Var4.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.m(), in.swiggy.android.widget.grid.rxcards.view.di.a.g(), in.swiggy.android.tejas.feature.trackv3.b.f(), in.swiggy.android.tejas.feature.trackv3.b.m(), in.swiggy.android.tejas.feature.trackv3.b.g(), in.swiggy.android.widget.grid.rxcards.view.di.a.h(), in.swiggy.android.tejas.feature.trackv3.b.c(), in.swiggy.android.widget.grid.rxcards.view.di.a.c(), in.swiggy.android.tejas.dinersone.feature.dineout.a.d(), in.swiggy.android.widget.grid.rxcards.view.di.a.p(), in.swiggy.android.tejas.feature.trackv3.b.r(), in.swiggy.android.widget.grid.rxcards.view.di.a.o(), in.swiggy.android.widget.grid.rxcards.view.di.a.d(), in.swiggy.android.widget.list.unserviceable.restaurant.di.a.a(), in.swiggy.android.tejas.feature.trackv3.b.i(), in.swiggy.android.widget.grid.rxcards.view.di.a.k(), in.swiggy.android.tejas.feature.trackv3.b.h((in.swiggy.android.repositories.interfaces.a) w1Var4.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.j(), in.swiggy.android.widget.grid.rxcards.view.di.a.i(), in.swiggy.android.tejas.feature.trackv3.b.j(), in.swiggy.android.feature.suggester.fragment.a.c())), in.swiggy.android.config.e.c((Application) g1Var.f39619c.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
                    case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                        return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
                    case 124:
                        Fragment fragment = (Fragment) p0Var.e5.get();
                        in.swiggy.android.feature.landing.service.c cVar4 = (in.swiggy.android.feature.landing.service.c) p0Var.s5.get();
                        in.swiggy.android.feature.collection.service.g gVar = new in.swiggy.android.feature.collection.service.g(p0Var.f40088a);
                        w1 w1Var5 = p0Var.b;
                        gVar.b = (dagger.b) w1Var5.N7.f27364a;
                        gVar.f48182c = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                        gVar.f48183d = (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get();
                        gVar.f48184e = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar5 = (in.swiggy.android.commonapp_kit.feature.header.location.a) p0Var.f5.get();
                        in.swiggy.android.feature.rating.b bVarB0 = w1Var5.B0();
                        g1 g1Var2 = p0Var.f40089c;
                        in.swiggy.android.feature.landing.service.g gVar2 = new in.swiggy.android.feature.landing.service.g(fragment, cVar4, gVar, aVar5, bVarB0, (in.swiggy.android.cartkit.interfaces.a) g1Var2.e1.get());
                        gVar2.f49312d = (SharedPreferences) w1Var5.f40459d.get();
                        gVar2.f49317i = (dagger.b) w1Var5.N7.f27364a;
                        gVar2.f49318j = (in.swiggy.android.commonsui.view.fonts.d) w1Var5.u5.get();
                        gVar2.f49319k = (in.swiggy.android.apputils.d0) w1Var5.l3.get();
                        gVar2.f49320l = (in.swiggy.android.menupage.d) w1Var5.i3.get();
                        gVar2.f49321m = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var5.U1.get();
                        gVar2.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get();
                        gVar2.o = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                        gVar2.p = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
                        gVar2.q = (dagger.b) g1Var2.X1.f27364a;
                        gVar2.r = (in.swiggy.android.deeplink.c) w1Var5.j3.get();
                        gVar2.s = dagger.internal.b.a(w1Var5.O7);
                        gVar2.t = (IFeatureFlags) w1Var5.f40463h.get();
                        cVar = gVar2;
                        return cVar;
                    case 125:
                        return null;
                    default:
                        defpackage.e.d(i6);
                        return null;
                }
            case 1:
                g1 g1Var3 = (g1) obj3;
                q0 q0Var = (q0) obj2;
                switch (i6) {
                    case 0:
                        in.swiggy.android.feature.collection.s0 s0Var = new in.swiggy.android.feature.collection.s0((in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new com.google.common.base.k(3), (in.swiggy.android.discovery.reorder.n) ((o0) q0Var.n).get());
                        w1 w1Var6 = q0Var.b;
                        s0Var.f48156g = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
                        s0Var.f48157h = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
                        s0Var.f48158i = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
                        s0Var.f48159j = (dagger.b) ((dagger.internal.c) q0Var.t).f27364a;
                        s0Var.f48160k = (dagger.b) ((dagger.internal.c) q0Var.u).f27364a;
                        s0Var.f48161l = dagger.internal.b.a((o0) q0Var.p);
                        s0Var.f48162m = dagger.internal.b.a(w1Var6.E3);
                        return s0Var;
                    case 1:
                        return new in.swiggy.android.discovery.reorder.n((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var3.X.get(), new in.swiggy.android.itemcollection.quicks.analytics.a(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY, dagger.internal.b.a(q0Var.b.N), in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY), (in.swiggy.android.discovery.reorder.p) w1Var.j9.get());
                    case 2:
                        in.swiggy.android.discovery.usecases.h1 h1Var = new in.swiggy.android.discovery.usecases.h1((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var3.X.get(), dagger.internal.b.a(w1Var.B9), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.couponlessoffers.usecases.a) ((o0) q0Var.o).get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), dagger.internal.b.a(w1Var.mb));
                        h1Var.u = dagger.internal.b.a(((g1) q0Var.f40176m).C1);
                        w1 w1Var7 = q0Var.b;
                        h1Var.v = (in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var7.Ba.get();
                        h1Var.K = dagger.internal.b.a(w1Var7.v9);
                        return h1Var;
                    case 3:
                        return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
                    case 4:
                        return q0Var.c();
                    case 5:
                        CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) q0Var.f40175l;
                        collectionViewPagerFragment.getClass();
                        return collectionViewPagerFragment;
                    case 6:
                        return new in.swiggy.android.discovery.tabs.transformers.a(dagger.internal.b.a(w1Var.x3), dagger.internal.b.a(q0Var.f40166c));
                    case 7:
                        return new in.swiggy.android.discovery.tabs.b(q0Var.c());
                    case 8:
                        Fragment fragment2 = (Fragment) q0Var.f40169f.get();
                        in.swiggy.android.feature.landing.service.c cVar5 = (in.swiggy.android.feature.landing.service.c) q0Var.f40170g.get();
                        in.swiggy.android.feature.collection.service.g gVar3 = (in.swiggy.android.feature.collection.service.g) q0Var.f40171h.get();
                        in.swiggy.android.commonapp_kit.feature.header.location.a aVar6 = (in.swiggy.android.commonapp_kit.feature.header.location.a) q0Var.f40172i.get();
                        w1 w1Var8 = q0Var.b;
                        in.swiggy.android.feature.rating.b bVarB1 = w1Var8.B0();
                        g1 g1Var4 = (g1) q0Var.f40176m;
                        in.swiggy.android.feature.landing.service.g gVar4 = new in.swiggy.android.feature.landing.service.g(fragment2, cVar5, gVar3, aVar6, bVarB1, (in.swiggy.android.cartkit.interfaces.a) g1Var4.e1.get());
                        gVar4.f49312d = (SharedPreferences) w1Var8.f40459d.get();
                        gVar4.f49317i = (dagger.b) w1Var8.N7.f27364a;
                        gVar4.f49318j = (in.swiggy.android.commonsui.view.fonts.d) w1Var8.u5.get();
                        gVar4.f49319k = (in.swiggy.android.apputils.d0) w1Var8.l3.get();
                        gVar4.f49320l = (in.swiggy.android.menupage.d) w1Var8.i3.get();
                        gVar4.f49321m = (in.swiggy.android.feature.payment.services.interfaces.a) w1Var8.U1.get();
                        gVar4.n = (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get();
                        gVar4.o = (in.swiggy.android.mvvm.services.k) w1Var8.r.get();
                        gVar4.p = (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get();
                        gVar4.q = (dagger.b) g1Var4.X1.f27364a;
                        gVar4.r = (in.swiggy.android.deeplink.c) w1Var8.j3.get();
                        gVar4.s = dagger.internal.b.a(w1Var8.O7);
                        gVar4.t = (IFeatureFlags) w1Var8.f40463h.get();
                        return gVar4;
                    case 9:
                        CollectionViewPagerFragment collectionViewPagerFragment2 = (CollectionViewPagerFragment) q0Var.f40175l;
                        collectionViewPagerFragment2.getClass();
                        return collectionViewPagerFragment2;
                    case 10:
                    case 11:
                    case 12:
                        return null;
                    case 13:
                        in.swiggy.android.feature.web.a aVar7 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                        CollectionViewPagerFragment collectionViewPagerFragment3 = (CollectionViewPagerFragment) q0Var.f40175l;
                        in.swiggy.android.deeplink.c cVar6 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                        in.swiggy.android.repositories.interfaces.a aVar8 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                        aVar7.getClass();
                        collectionViewPagerFragment3.getClass();
                        cVar6.getClass();
                        sharedPreferences2.getClass();
                        aVar8.getClass();
                        return new in.swiggy.android.discovery.services.a(aVar7, collectionViewPagerFragment3, cVar6, sharedPreferences2, "HomeDiscoveryFragment", aVar8);
                    case 14:
                        return new in.swiggy.android.feature.collection.x0(w1Var.n());
                    default:
                        defpackage.e.d(i6);
                        return null;
                }
            case 2:
                int i8 = i6 / 100;
                if (i8 == 0) {
                    return A();
                }
                if (i8 != 1) {
                    defpackage.e.d(i6);
                    return null;
                }
                g1 g1Var5 = (g1) obj3;
                r0 r0Var = (r0) obj2;
                switch (i6) {
                    case 100:
                        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar6 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) r0Var.M4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                        r0Var.n(bVar6);
                        return bVar6;
                    case 101:
                        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) r0Var.P2.f27364a));
                    case 102:
                        return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) r0Var.d3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                        return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) r0Var.d3.get());
                    case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                        return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                        return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                        return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) r0Var.d3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                    case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                        return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) r0Var.t.get());
                    case 109:
                        return new in.swiggy.android.widget.inlineFilters.utils.a();
                    case 110:
                        return null;
                    case 111:
                        return new in.swiggy.android.instamart.repository.b((in.swiggy.android.instamart.repository.k) w1Var.Y.get(), dagger.internal.b.a(w1Var.v));
                    case 112:
                        in.swiggy.android.mxn.instamart.crossitems.b bVar7 = new in.swiggy.android.mxn.instamart.crossitems.b();
                        w1 w1Var9 = r0Var.b;
                        w1 w1Var10 = r0Var.b;
                        bVar7.f59789a = new androidx.camera.core.imagecapture.k(in.swiggy.android.feature.suggester.fragment.a.d((Retrofit) w1Var9.Z2.get()), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) r0Var.b3.get(), (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), (in.swiggy.android.tejas.api.c) r0Var.c3.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, i5));
                        bVar7.b = (in.swiggy.android.imCart.y) w1Var10.E3.get();
                        bVar7.f59790c = (in.swiggy.android.instamart.repository.k) w1Var10.Y.get();
                        bVar7.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) r0Var.d4.get();
                        bVar7.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var10.v.get();
                        bVar7.f59793f = (IFeatureFlags) w1Var10.f40463h.get();
                        bVar7.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) r0Var.o2.get();
                        bVar7.f59795h = (String) r0Var.o.get();
                        return bVar7;
                    case 113:
                        return new in.swiggy.android.discovery.usecases.s((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get());
                    case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                        return new in.swiggy.android.mxn.grid.viewmodels.utils.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case 115:
                        return new in.swiggy.android.discovery.reorder.n((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var5.X.get(), (in.swiggy.android.itemcollection.quicks.analytics.a) r0Var.A1.get(), (in.swiggy.android.discovery.reorder.p) w1Var.j9.get());
                    case 116:
                        return new in.swiggy.android.mxn.feature.stackedwidget.lazyload.c((in.swiggy.android.instamart.repository.e) r0Var.d3.get(), (in.swiggy.android.instamart.repository.b) r0Var.g5.get(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.utils.i) r0Var.u2.get(), (in.swiggy.android.dosceneshome.repository.a) r0Var.U2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
                    case 117:
                        return new in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.b((String) r0Var.o.get(), (in.swiggy.android.feature.listing.factories.c) r0Var.Q2.get(), new in.swiggy.android.commonapp.navigator.d(16), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (IFeatureFlags) w1Var.f40463h.get());
                    case 118:
                        w1 w1Var11 = r0Var.b;
                        bVar = new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var11.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var11.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) r0Var.S2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) r0Var.T2.get(), (in.swiggy.android.tejas.commons.transformers.c) r0Var.W2.get());
                        break;
                    case 119:
                        return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case 120:
                        return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
                    case 121:
                        return new in.swiggy.android.feature.homevideopopup.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
                    case ModuleDescriptor.MODULE_VERSION /* 122 */:
                        return new in.swiggy.android.discovery.permissions.pushnotification.a((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
                    case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                        return new in.swiggy.android.discovery.utils.k((IFeatureFlags) w1Var.f40463h.get());
                    case 124:
                        in.swiggy.android.discovery.utils.s sVar = new in.swiggy.android.discovery.utils.s();
                        w1 w1Var12 = r0Var.b;
                        sVar.f43223a = (in.swiggy.android.commons.utils.contextservice.c) w1Var12.t.get();
                        sVar.b = (in.swiggy.android.mvvm.services.k) w1Var12.r.get();
                        return sVar;
                    case 125:
                        in.swiggy.android.discovery.utils.cache.l lVar = new in.swiggy.android.discovery.utils.cache.l((in.swiggy.android.mndutils.e) r0Var.E5.get(), (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get(), (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.f40467l));
                        w1 w1Var13 = r0Var.b;
                        lVar.f43171h = (in.swiggy.koordinates.compass.core.b) w1Var13.v.get();
                        lVar.f43172i = (in.swiggy.android.instamart.repository.e) r0Var.d3.get();
                        lVar.f43173j = (in.swiggy.android.instamart.store.j) w1Var13.tb.get();
                        lVar.f43174k = (in.swiggy.android.instamart.repository.k) w1Var13.Y.get();
                        lVar.f43175l = (in.swiggy.android.imCart.y) w1Var13.E3.get();
                        return lVar;
                    case 126:
                        return new in.swiggy.android.mndutils.e((SharedPreferences) w1Var.f40459d.get());
                    case 127:
                        in.swiggy.android.discovery.backToTop.b bVar8 = (in.swiggy.android.discovery.backToTop.b) g1Var5.A1.get();
                        in.swiggy.android.discovery.backToTop.a aVar9 = (in.swiggy.android.discovery.backToTop.a) r0Var.H5.get();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                        in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                        w1 w1Var14 = r0Var.b;
                        bVar = new in.swiggy.android.discovery.backToTop.c(bVar8, aVar9, cVar7, kVar2, new androidx.appcompat.app.t0((in.swiggy.android.analytics.interfaces.a) w1Var14.N.get(), (in.swiggy.koordinates.compass.core.b) w1Var14.v.get()), (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
                        break;
                    case 128:
                        return new in.swiggy.android.discovery.backToTop.a((in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    case 129:
                        return new in.swiggy.android.couponlessoffers.usecases.a((in.swiggy.android.imCart.y) w1Var.E3.get());
                    case 130:
                        return in.swiggy.android.dagger.appanalytics.b.p((in.swiggy.android.discovery.contextualtrigger.triggers.d) g1Var5.x1.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.f) w1Var.ra.get(), (in.swiggy.android.overlay.handler.b) w1Var.J6.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.c) w1Var.sa.get(), (in.swiggy.android.discovery.contextualtrigger.triggers.g) r0Var.K5.get(), new in.swiggy.android.commonapp.navigator.d(i3), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get());
                    case 131:
                        return new in.swiggy.android.discovery.contextualtrigger.triggers.g();
                    case 132:
                        return new in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                    case 133:
                        return new in.swiggy.android.discovery.usecases.a2((in.swiggy.android.instamart.repository.e) r0Var.d3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get());
                    case 134:
                        MutableLiveData mutableLiveData = (MutableLiveData) r0Var.w2.get();
                        mutableLiveData.getClass();
                        kotlinx.coroutines.flow.g gVarAsFlow = FlowLiveDataConversions.asFlow(mutableLiveData);
                        com.facebook.appevents.internal.e.i(gVarAsFlow);
                        return gVarAsFlow;
                    case 135:
                        return new in.swiggy.android.mndutils.navigation.x4((in.swiggy.android.mndutils.interfaces.s) r0Var.W5.get(), (in.swiggy.android.mndutils.interfaces.r) r0Var.S5.get());
                    case 136:
                        Fragment fragment3 = (Fragment) r0Var.R5.get();
                        dagger.a aVarA = dagger.internal.b.a(r0Var.S5);
                        w1 w1Var15 = r0Var.b;
                        dagger.a aVarA2 = dagger.internal.b.a(w1Var15.K8);
                        dagger.a aVarA3 = dagger.internal.b.a(w1Var15.H3);
                        dagger.a aVarA4 = dagger.internal.b.a(r0Var.T5);
                        dagger.a aVarA5 = dagger.internal.b.a(w1Var15.J6);
                        dagger.a aVarA6 = dagger.internal.b.a(w1Var15.N);
                        dagger.a aVarA7 = dagger.internal.b.a(w1Var15.E3);
                        dagger.a aVarA8 = dagger.internal.b.a(w1Var15.Y);
                        g1 g1Var6 = r0Var.f40212c;
                        in.swiggy.android.discovery.services.o oVar = new in.swiggy.android.discovery.services.o(fragment3, aVarA, aVarA2, aVarA3, aVarA4, aVarA5, aVarA6, aVarA7, aVarA8, dagger.internal.b.a(g1Var6.e1), (in.swiggy.android.apputils.c0) w1Var15.s3.get(), dagger.internal.b.a(w1Var15.Ga));
                        oVar.f42419l = dagger.internal.b.a(r0Var.U5);
                        oVar.f42420m = dagger.internal.b.a(w1Var15.j3);
                        oVar.n = dagger.internal.b.a(w1Var15.T1);
                        oVar.o = dagger.internal.b.a(w1Var15.N);
                        oVar.p = dagger.internal.b.a(w1Var15.f40467l);
                        oVar.q = new in.swiggy.android.commonapp.navigator.e(i4);
                        oVar.r = dagger.internal.b.a(w1Var15.r);
                        oVar.s = Optional.of(g1Var6.a());
                        Optional.of(w1Var15.I0());
                        oVar.t = dagger.internal.b.a(w1Var15.f40459d);
                        oVar.u = (dagger.b) g1Var6.V1.f27364a;
                        oVar.v = (MutableLiveData) r0Var.w2.get();
                        oVar.w = dagger.internal.b.a(w1Var15.f40463h);
                        dagger.internal.b.a(w1Var15.f40465j);
                        oVar.x = dagger.internal.b.a(w1Var15.ta);
                        oVar.y = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var15.Z.get();
                        dagger.internal.b.a(w1Var15.v);
                        oVar.z = dagger.internal.b.a(w1Var15.db);
                        oVar.C = dagger.internal.b.a(r0Var.V5);
                        oVar.D = dagger.internal.b.a(w1Var15.O7);
                        return oVar;
                    case 137:
                        DiscoveryFragment discoveryFragment = r0Var.f40211a;
                        discoveryFragment.getClass();
                        return discoveryFragment;
                    case 138:
                        return new in.swiggy.android.discovery.services.e(r0Var.f40211a, (in.swiggy.android.differentialapps.b) w1Var.s.get(), Optional.of(new in.swiggy.android.commonapp.navigator.h()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                    case 139:
                        in.swiggy.android.feature.header.location.b bVar9 = new in.swiggy.android.feature.header.location.b((Fragment) r0Var.R5.get());
                        w1 w1Var16 = r0Var.b;
                        bVar9.b = (in.swiggy.android.navigation.a) r0Var.f40212c.U.get();
                        bVar9.f48932c = dagger.internal.b.a(w1Var16.f40463h);
                        return bVar9;
                    case 140:
                        DiscoveryFragment discoveryFragment2 = r0Var.f40211a;
                        in.swiggy.koordinates.compass.core.b bVar10 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                        LocationManager locationManager2 = (LocationManager) w1Var.g1.get();
                        in.swiggy.android.analytics.interfaces.a aVar10 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        discoveryFragment2.getClass();
                        bVar10.getClass();
                        locationManager2.getClass();
                        aVar10.getClass();
                        return new in.swiggy.android.fragmentservices.impl.e(discoveryFragment2, bVar10, locationManager2, aVar10);
                    case 141:
                        DiscoveryFragment discoveryFragment3 = r0Var.f40211a;
                        discoveryFragment3.getClass();
                        return new in.swiggy.android.clusterwidget.themedCluster.a(discoveryFragment3);
                    case 142:
                        DiscoveryFragment discoveryFragment4 = r0Var.f40211a;
                        discoveryFragment4.getClass();
                        return new in.swiggy.android.discovery.fragmentcallback.e(discoveryFragment4);
                    case 143:
                        DiscoveryFragment discoveryFragment5 = r0Var.f40211a;
                        in.swiggy.android.discovery.usecases.q qVar = (in.swiggy.android.discovery.usecases.q) r0Var.f40214e.get();
                        discoveryFragment5.getClass();
                        qVar.getClass();
                        return new in.swiggy.android.discovery.fragmentcallback.c(discoveryFragment5, qVar);
                    case 144:
                        return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
                    case 145:
                        w1 w1Var17 = r0Var.b;
                        return new in.swiggy.android.mvvm.o(in.swiggy.android.config.e.f(ImmutableSet.u(in.swiggy.android.tejas.dinersone.feature.dineout.a.h((in.swiggy.android.repositories.interfaces.a) w1Var17.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.m(), in.swiggy.android.widget.grid.rxcards.view.di.a.g(), in.swiggy.android.tejas.feature.trackv3.b.f(), in.swiggy.android.tejas.feature.trackv3.b.m(), in.swiggy.android.tejas.feature.trackv3.b.g(), in.swiggy.android.widget.grid.rxcards.view.di.a.h(), in.swiggy.android.tejas.feature.trackv3.b.c(), in.swiggy.android.widget.grid.rxcards.view.di.a.c(), in.swiggy.android.tejas.dinersone.feature.dineout.a.d(), in.swiggy.android.widget.grid.rxcards.view.di.a.p(), in.swiggy.android.tejas.feature.trackv3.b.r(), in.swiggy.android.widget.grid.rxcards.view.di.a.o(), in.swiggy.android.widget.grid.rxcards.view.di.a.d(), in.swiggy.android.widget.list.unserviceable.restaurant.di.a.a(), in.swiggy.android.tejas.feature.trackv3.b.i(), in.swiggy.android.widget.grid.rxcards.view.di.a.k(), in.swiggy.android.tejas.feature.trackv3.b.h((in.swiggy.android.repositories.interfaces.a) w1Var17.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.j(), in.swiggy.android.widget.grid.rxcards.view.di.a.i(), in.swiggy.android.tejas.feature.trackv3.b.j(), in.swiggy.android.feature.suggester.fragment.a.c())), in.swiggy.android.config.e.c((Application) g1Var5.f39619c.f40460e.f27364a), (IFeatureFlags) w1Var.f40463h.get());
                    default:
                        defpackage.e.d(i6);
                        return null;
                }
                return bVar;
            case 3:
                return a();
            case 4:
                return b();
            case 5:
                if (i6 == 0) {
                    IMroCartService iMroCartService = (IMroCartService) w1Var.p0.get();
                    c cVar8 = (c) ((w0) obj2).f40455c.get();
                    iMroCartService.getClass();
                    cVar8.getClass();
                    return new s9(iMroCartService, cVar8);
                }
                if (i6 != 1) {
                    defpackage.e.d(i6);
                    return null;
                }
                LayoutInflater.Factory factory = (AppCompatActivity) ((j1) obj3).f39790i.get();
                factory.getClass();
                in.swiggy.android.deeplink.interfaces.e eVar = factory instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) factory : null;
                return new a(eVar != null ? eVar.getScope() : null);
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
                j1 j1Var = (j1) obj3;
                ud udVar = (ud) obj2;
                w1 w1Var18 = (w1) udVar.f35723c;
                if (i6 == 0) {
                    return new in.swiggy.android.rating.compose.screen.p((RatingRoute) udVar.f35722a, new in.swiggy.android.tejas.rating.usecase.a(new in.swiggy.android.tejas.rating.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.z((Retrofit) w1Var18.i6.get()), new in.swiggy.android.tejas.rating.f(new in.swiggy.android.tejas.generic.a()))), new in.swiggy.android.dls.titleBar.delegate.f(new in.swiggy.android.mvvm.services.f((in.swiggy.android.commonsui.utils.dls.j) w1Var18.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var18.L7.get()), 15), new in.swiggy.android.mvvm.services.f((in.swiggy.android.commonsui.utils.dls.j) w1Var18.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var18.L7.get()), (q9) ((dagger.internal.e) udVar.f35724d).get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.compose.kit.b2) ((dagger.internal.e) udVar.f35725e).get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), dagger.internal.b.a((dagger.internal.e) udVar.f35726f), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.o), (dagger.b) ((dagger.internal.c) udVar.f35727g).f27364a);
                }
                if (i6 == 1) {
                    Optional optionalOf = Optional.of((in.swiggy.android.services.c) w1Var.Q9.get());
                    optionalOf.getClass();
                    return new q9(optionalOf);
                }
                if (i6 == 2) {
                    return new in.swiggy.android.widget.compose.kit.b2();
                }
                if (i6 == 3) {
                    return k9.r((in.swiggy.android.feature.web.a) w1Var.e1.get(), (AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get(), (ComposeHostRoute) udVar.b);
                }
                if (i6 == 4) {
                    return i9.n((in.swiggy.android.mndutils.interfaces.p) ((dagger.internal.e) udVar.f35726f).get());
                }
                if (i6 == 5) {
                    return i9.s(j1Var.B);
                }
                defpackage.e.d(i6);
                return null;
            case 22:
                return r();
            case 23:
                return s();
            case 24:
                return t();
            case 25:
                return u();
            case 26:
                return v();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return w();
            case 28:
                return x();
            default:
                return y();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object z() {
        g1 g1Var = (g1) this.f40046c;
        p0 p0Var = (p0) this.f40048e;
        int i2 = 1;
        int i3 = 3;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        w1 w1Var = this.b;
        int i4 = this.f40047d;
        switch (i4) {
            case 0:
                in.swiggy.android.feature.collection.k0 k0Var = new in.swiggy.android.feature.collection.k0((SharedPreferences) w1Var.f40459d.get(), w1Var.A(), (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get(), (in.swiggy.android.feature.address.dormantNudges.a) w1Var.d2.get(), (in.swiggy.android.nudgeFramework.d) w1Var.H3.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), p0Var.s(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                p0.b(p0Var, k0Var);
                return k0Var;
            case 1:
                return new in.swiggy.android.ratingkit.a((SharedPreferences) w1Var.f40459d.get());
            case 2:
                return i9.j((fa) w1Var.r8.get());
            case 3:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 4:
                return g.f((fa) w1Var.r8.get());
            case 5:
                return new in.swiggy.android.tejas.feature.relevance.b(p0Var.v(), (in.swiggy.android.tejas.commons.transformers.c) p0Var.f40096j.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) p0Var.f40097k.get(), (in.swiggy.android.tejas.commons.transformers.c) p0Var.f40098l.get());
            case 6:
                CollectionFragment collectionFragment = p0Var.f40088a;
                collectionFragment.getClass();
                io.reactivex.disposables.a aVar = ((in.swiggy.android.feature.collection.k0) collectionFragment.u1()).a2;
                com.facebook.appevents.internal.e.i(aVar);
                return aVar;
            case 7:
                return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 8:
                return new in.swiggy.android.viewmodelfactoryutils.l(p0Var.x(), p0Var.q(), w1Var.t(), (String) p0Var.q.get());
            case 9:
                in.swiggy.android.feature.listing.factories.f fVarZ = p0Var.z();
                in.swiggy.android.discovery.utils.cache.k.a(fVarZ, (in.swiggy.android.cartkit.interfaces.a) g1Var.e1.get(), (in.swiggy.android.mxn.feature.reels.analytics.b) p0Var.J2.get(), p0Var.f40088a);
                return fVarZ;
            case 10:
                String str = (String) p0Var.q.get();
                String str2 = (String) p0Var.r.get();
                String str3 = (String) p0Var.s.get();
                in.swiggy.android.mxn.analytics.c cVar = new in.swiggy.android.mxn.analytics.c((String) p0Var.q.get());
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                str.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.mxn.analytics.d(str, str2, str3, cVar, sharedPreferences);
            case 11:
                return in.swiggy.android.discovery.utils.cache.k.l(p0Var.f40088a, (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 12:
                CollectionFragment collectionFragment2 = p0Var.f40088a;
                collectionFragment2.getClass();
                return ((in.swiggy.android.feature.collection.k0) collectionFragment2.u1()).t3;
            case 13:
                CollectionFragment collectionFragment3 = p0Var.f40088a;
                collectionFragment3.getClass();
                return ((in.swiggy.android.feature.collection.k0) collectionFragment3.u1()).u3;
            case 14:
                String str4 = (String) p0Var.q.get();
                return m0.z(str4, str4);
            case 15:
                return in.swiggy.android.discovery.utils.cache.k.o((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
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
                return new io.reactivex.processors.c();
            case 24:
                CollectionFragment collectionFragment4 = p0Var.f40088a;
                collectionFragment4.getClass();
                return (in.swiggy.android.listingkit.handlers.a) collectionFragment4.u1();
            case 25:
                String str5 = (String) p0Var.q.get();
                return n0.u(str5, str5);
            case 26:
                CollectionFragment collectionFragment5 = p0Var.f40088a;
                collectionFragment5.getClass();
                return (in.swiggy.android.listingkit.handlers.c) collectionFragment5.u1();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                CollectionFragment collectionFragment6 = p0Var.f40088a;
                collectionFragment6.getClass();
                return (in.swiggy.android.facets.a) collectionFragment6.u1();
            case 28:
                return new MutableLiveData();
            case 29:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) p0Var.D.get();
                bVar.getClass();
                return bVar;
            case 30:
                CollectionFragment collectionFragment7 = p0Var.f40088a;
                collectionFragment7.getClass();
                io.reactivex.disposables.a aVar2 = ((in.swiggy.android.feature.collection.k0) collectionFragment7.u1()).a2;
                com.facebook.appevents.internal.e.i(aVar2);
                return aVar2;
            case 31:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 32:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(p0Var.f2), dagger.internal.b.a(p0Var.g2));
            case 33:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) p0Var.p());
            case 34:
                return in.swiggy.android.feature.suggester.fragment.a.i((ImmutableSet) p0Var.y());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.dovoucher.utils.b();
            case 36:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(p0Var.h());
            case 37:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var2 = p0Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) p0Var.q.get(), (Handler) p0Var.t2.get());
            case 38:
                return new Handler(Looper.getMainLooper());
            case 39:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 40:
                return new in.swiggy.android.dish.impl.a();
            case RequestError.NO_DEV_KEY /* 41 */:
                CollectionFragment collectionFragment8 = p0Var.f40088a;
                collectionFragment8.getClass();
                return (in.swiggy.android.dishkit.interfaces.a) collectionFragment8.u1();
            case 42:
                return p0Var.t();
            case 43:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) p0Var.E.get(), (io.reactivex.internal.disposables.a) p0Var.W1.get());
                p0.c(p0Var, dVarA);
                return dVarA;
            case 44:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) p0Var.f2.get());
            case 45:
                return p0Var.u();
            case 46:
                in.swiggy.android.feature.listing.factories.c cVarD = p0Var.d();
                CollectionFragment collectionFragment9 = p0Var.f40088a;
                collectionFragment9.getClass();
                if (((in.swiggy.android.feature.collection.k0) collectionFragment9.u1()).s7()) {
                    ThemeCategories themeCategories = ThemeCategories.THEME_GOURMET;
                    themeCategories.getClass();
                    cVarD.X = themeCategories;
                }
                return cVarD;
            case 47:
                String str6 = (String) p0Var.q.get();
                String str7 = (String) p0Var.r.get();
                String str8 = (String) p0Var.s.get();
                in.swiggy.android.mxn.analytics.c cVar2 = new in.swiggy.android.mxn.analytics.c((String) p0Var.q.get());
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                str6.getClass();
                sharedPreferences2.getClass();
                return new in.swiggy.android.mxn.analytics.d(str6, str7, str8, cVar2, sharedPreferences2);
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
            case 52:
            case 53:
            case 84:
            case 89:
                return null;
            case 49:
                CollectionFragment collectionFragment10 = p0Var.f40088a;
                collectionFragment10.getClass();
                return ((in.swiggy.android.feature.collection.k0) collectionFragment10.u1()).t3;
            case 50:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 51:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 54:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 55:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) p0Var.o());
            case 56:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 57:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 58:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 59:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return p0Var.r();
            case 61:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                p0Var.getClass();
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var.v3.get();
                aVar3.getClass();
                bVar2.b = aVar3;
                return ImmutableMap.l(rxWidgetType, bVar2, RxWidgetType.GRID_RESTAURANT, p0Var.w());
            case 62:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar5 = (in.swiggy.android.cartkit.interfaces.a) g1Var.e1.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar4 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var3 = p0Var.b;
                w1 w1Var4 = p0Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar3, jVar, iVar, aVar4, aVar5, kVar2, bVar3, bVar4, sharedPreferences3, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var3.f40463h.get()), (ICartServiceProvider) g1Var.T.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) p0Var.F.get(), (in.swiggy.android.dishkit.interfaces.a) p0Var.y2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) p0Var.W1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var4.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var4.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) p0Var.Y.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) p0Var.b.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                RxWidgetType rxWidgetType2 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var.v3.get();
                aVar7.getClass();
                aVar6.b = aVar7;
                RxWidgetType rxWidgetType3 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(objArr == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var.v3.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                return ImmutableMap.l(rxWidgetType2, aVar6, rxWidgetType3, aVar8);
            case 64:
                return Optional.of(dagger.internal.b.a(p0Var.A3));
            case 65:
                in.swiggy.android.widget.grid.rxcards.factory.b bVar5 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) p0Var.y3.get(), (in.swiggy.android.listingkit.interfaces.e) p0Var.z3.get(), (in.swiggy.android.listingkit.handlers.c) p0Var.Y.get(), (String) p0Var.q.get(), (io.reactivex.internal.disposables.a) p0Var.W1.get(), ((Boolean) g1Var.g1.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                p0Var.m(bVar5);
                return bVar5;
            case 66:
                String str9 = (String) p0Var.q.get();
                String str10 = (String) p0Var.r.get();
                String str11 = (String) p0Var.s.get();
                in.swiggy.android.mxn.analytics.c cVar4 = new in.swiggy.android.mxn.analytics.c((String) p0Var.q.get());
                SharedPreferences sharedPreferences4 = (SharedPreferences) w1Var.f40459d.get();
                str9.getClass();
                sharedPreferences4.getClass();
                return new in.swiggy.android.mxn.analytics.d(str9, str10, str11, cVar4, sharedPreferences4);
            case 67:
                String str12 = (String) p0Var.q.get();
                in.swiggy.android.repositories.listing.d dVar = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
                String str13 = (String) p0Var.r.get();
                str12.getClass();
                dVar.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str12, dVar, str13);
            case 68:
                p0Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                p0 p0Var2 = p0Var.f40090d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(objArr2 == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var2.v3.get();
                aVar10.getClass();
                cVar5.b = aVar10;
                n0VarA.b(obj, cVar5);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var2.v3.get();
                aVar11.getClass();
                cVar6.b = aVar11;
                n0VarA.b(obj2, cVar6);
                k0.s(n0VarA, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var2.v3.get();
                aVar12.getClass();
                cVar7.b = aVar12;
                n0VarA.b(obj3, cVar7);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i5 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var2.v3.get();
                aVar13.getClass();
                cVar8.b = aVar13;
                n0VarA.b(obj4, cVar8);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var2.v3.get();
                aVar14.getClass();
                cVar9.b = aVar14;
                n0VarA.b(obj5, cVar9);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) p0Var2.v3.get(), n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 69:
                p0Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                m0.B(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA2, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA2, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA2, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA2, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA2, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar15 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(objArr3 == true ? 1 : 0, 24);
                w1 w1Var5 = p0Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar15, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var5.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var5.t.get(), p0Var.G3, (IFeatureFlags) w1Var5.f40463h.get(), dagger.internal.b.a(w1Var5.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (SharedPreferences) w1Var5.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var5.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var5.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var5.Y.get(), p0Var.Y, w1Var5.P0(), (in.swiggy.android.analytics.impl.a) w1Var5.Q.get(), w1Var5.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), dagger.internal.b.a(w1Var5.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) p0Var.m3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var5.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var5.Z.get(), w1Var5.n0(), w1Var5.H(), w1Var5.J0(), (in.swiggy.android.imCart.u) w1Var5.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) p0Var.f40089c.X.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var5.y9.get(), w1Var5.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var5.o.get(), (in.swiggy.android.apputils.c0) w1Var5.s3.get()));
            case 71:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) p0Var.W1.get());
            case 72:
                return new in.swiggy.android.listingkit.utils.f(p0Var.n());
            case 73:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 74:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 75:
                return l0.a();
            case 76:
                w1 w1Var6 = p0Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var6.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var6.r.get()));
            case 77:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 78:
                in.swiggy.android.viewmodelfactories.c cVar10 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) p0Var.k4.get(), (in.swiggy.android.listingkit.interfaces.e) p0Var.l4.get(), (dagger.b) p0Var.m4.f27364a, (dagger.b) p0Var.n4.f27364a, (dagger.b) p0Var.o4.f27364a, (dagger.b) p0Var.p4.f27364a, (dagger.b) p0Var.q4.f27364a, (io.reactivex.internal.disposables.a) p0Var.W1.get(), (dagger.b) p0Var.r4.f27364a, (dagger.b) p0Var.s4.f27364a, (dagger.b) p0Var.t4.f27364a, (dagger.b) p0Var.v4.f27364a, (ICartServiceProvider) g1Var.T.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(p0Var.b.l3);
                return cVar10;
            case 79:
                return new in.swiggy.android.feature.landing.analytics.c((String) p0Var.q.get(), 3);
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                String str14 = (String) p0Var.q.get();
                str14.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str14, null, "dish_view", 1);
            case 81:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 82:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(p0Var.s3), dagger.internal.b.a(p0Var.y), dagger.internal.b.a(p0Var.C), dagger.internal.b.a(p0Var.z), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(p0Var.B), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 83:
                CollectionFragment collectionFragment11 = p0Var.f40088a;
                collectionFragment11.getClass();
                return Long.valueOf(((in.swiggy.android.feature.collection.k0) collectionFragment11.u1()).b2);
            case 85:
                dagger.internal.e eVar = p0Var.q;
                w1 w1Var7 = p0Var.b;
                String str15 = (String) eVar.get();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(17);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar16 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                aVar16.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                aVar16.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                aVar16.f79389c = (IFeatureFlags) w1Var7.f40463h.get();
                aVar16.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var7.f40463h.get());
                aVar16.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get();
                g1 g1Var2 = p0Var.f40089c;
                aVar16.f79392f = (in.swiggy.android.listingkit.interfaces.k) g1Var2.X.get();
                aVar16.f79394h = (io.reactivex.internal.disposables.a) p0Var.W1.get();
                aVar16.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get();
                aVar16.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get();
                aVar16.f79397k = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                aVar16.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var7.x9.get();
                aVar16.f79399m = (io.reactivex.processors.b) p0Var.D.get();
                aVar16.n = dagger.internal.b.a(w1Var7.y9);
                aVar16.o = (in.swiggy.android.mndutils.interfaces.p) g1Var2.W.get();
                aVar16.p = (SharedPreferences) w1Var7.f40459d.get();
                aVar16.f79393g = (in.swiggy.android.listingkit.handlers.a) p0Var.F.get();
                n0VarA3.b(DinersoneRestaurantEntity.class, aVar16);
                n0VarA3.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var7.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) p0Var.q.get()), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var2.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var7.l3.get(), dagger.internal.b.a(p0Var.e2), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var2.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var7.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var2.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.listingkit.handlers.b) p0Var.D4.get()));
                n0VarA3.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.menucommons.datamodel.h1) g1Var2.p1.get(), (in.swiggy.android.menu.impl.a) p0Var.j3.get(), (in.swiggy.android.differentialapps.b) w1Var7.s.get(), dagger.internal.b.a(p0Var.h2)));
                n0VarA3.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.menu.impl.a) p0Var.j3.get(), (in.swiggy.android.differentialapps.b) w1Var7.s.get()));
                in.swiggy.android.widget.multisizemxn.a aVar17 = new in.swiggy.android.widget.multisizemxn.a((in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var2.X.get(), (in.swiggy.android.mndutils.interfaces.p) g1Var2.W.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var7.f40466k.get(), w1Var7.j0(), w1Var7.i0(), (IFeatureFlags) w1Var7.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var7.u5.get(), (in.swiggy.android.differentialapps.b) w1Var7.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), p0Var.n());
                aVar17.s = (io.reactivex.d) p0Var.x1.get();
                aVar17.t = (io.reactivex.internal.disposables.a) p0Var.W1.get();
                aVar17.u = (in.swiggy.android.cappingsdk.b) w1Var7.U7.get();
                aVar17.v = (MutableLiveData) p0Var.c0.get();
                aVar17.w = (MutableLiveData) p0Var.E4.get();
                aVar17.x = (in.swiggy.android.mndutils.h) w1Var7.q9.get();
                aVar17.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (SharedPreferences) w1Var7.f40459d.get());
                aVar17.z = (BusinessLine) p0Var.F4.get();
                aVar17.A = (in.swiggy.android.apputils.d0) w1Var7.l3.get();
                aVar17.B = (dagger.b) p0Var.E.f27364a;
                aVar17.q = (in.swiggy.android.listingkit.handlers.c) p0Var.Y.get();
                aVar17.r = (in.swiggy.android.listingkit.interfaces.v) p0Var.G4.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar17);
                in.swiggy.android.widget.clustercard.j jVar2 = new in.swiggy.android.widget.clustercard.j((dagger.b) p0Var.O4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var7.l3.get());
                jVar2.f69456e = dagger.internal.b.a(w1Var7.L7);
                jVar2.f69457f = dagger.internal.b.a(w1Var7.K7);
                n0VarA3.b(ClusterCardContainerEntity.class, jVar2);
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar6 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) p0Var.N4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var7.r.get());
                p0Var.l(bVar6);
                n0VarA3.b(ItemsCollectionCardEntity.class, bVar6);
                in.swiggy.android.feature.progressivebanner.b bVar7 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.cappingsdk.b) w1Var7.U7.get());
                bVar7.f49873f = (in.swiggy.android.listingkit.handlers.c) p0Var.Y.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar7);
                in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA3, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var2.X.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var7.U7.get(), (io.reactivex.internal.disposables.a) p0Var.W1.get(), (io.reactivex.processors.a) w1Var7.Y8.get(), (MutableLiveData) p0Var.c0.get()));
                aVarX.f31177a = (dagger.b) p0Var.P4.f27364a;
                aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get();
                aVarX.f31178c = (IFeatureFlags) w1Var7.f40463h.get();
                aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get();
                aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                aVarX.f31182g = dagger.internal.b.a(p0Var.S4);
                aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                aVarX.f31184i = (BusinessLine) p0Var.F4.get();
                aVarX.f31185j = dagger.internal.b.a(w1Var7.f40459d);
                aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get();
                aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) p0Var.Y.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
                in.swiggy.android.widget.primaryfilters.a aVar18 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), (IFeatureFlags) w1Var7.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var7.s3.get(), (in.swiggy.android.commons.utils.a) w1Var7.f40467l.get(), (SharedPreferences) w1Var7.f40459d.get());
                aVar18.f76407h = (in.swiggy.android.listingkit.handlers.c) p0Var.Y.get();
                n0VarA3.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar18);
                in.swiggy.android.feature.progressivebanner.b bVar8 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) p0Var.W4.f27364a);
                bVar8.b = (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get();
                bVar8.f49870c = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                bVar8.f49872e = (in.swiggy.android.mndutils.interfaces.p) g1Var2.W.get();
                bVar8.f49873f = (in.swiggy.android.listingkit.interfaces.k) g1Var2.X.get();
                n0VarA3.b(StackedDiscoveryWidgetEntity.class, bVar8);
                in.swiggy.android.widget.inlineFilters.utils.b bVar9 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) p0Var.Y4.f27364a);
                bVar9.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get();
                bVar9.f73570c = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA3, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar9);
                aVarV.b = (dagger.b) p0Var.A4.f27364a;
                in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA3, NudgeListingCardEntity.class, aVarV);
                aVarY.b = (dagger.b) p0Var.O.f27364a;
                n0VarA3.b(BalanceSummaryWidgetEntity.class, aVarY);
                ImmutableMap immutableMapA = n0VarA3.a();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                str15.getClass();
                immutableMapA.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str15, immutableMapA, bVarT);
            case 86:
                p0Var.f40088a.getClass();
                return null;
            case 87:
                return new MutableLiveData();
            case 88:
                BusinessLine businessLine = BusinessLine.Food;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 90:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar10 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) p0Var.N4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                p0Var.l(bVar10);
                return bVar10;
            case 91:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) p0Var.i4.f27364a));
            case 92:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) p0Var.L4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 93:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar2 = p0Var.J4;
                w1 w1Var8 = p0Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), (in.swiggy.android.tejas.api.c) p0Var.K4.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i3), (IFeatureFlags) w1Var.f40463h.get());
            case 94:
                return da.b((fa) w1Var.r8.get());
            case 95:
                return i9.h((fa) w1Var.r8.get());
            case 96:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) p0Var.L4.get());
            case 97:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 98:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 99:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            default:
                defpackage.e.d(i4);
                return null;
        }
    }
}
