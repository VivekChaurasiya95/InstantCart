package in.swiggy.android.dagger;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.address.dormantNudges.DormantAddressNudgeFragment;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.fraudDetection.ClonedAppDetectFragment;
import in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.instamartcommons.fragments.ItemPassInvalidHalfCardFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39346a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3 f39347c;

    public /* synthetic */ b1(w1 w1Var, m3 m3Var, int i2) {
        this.f39346a = i2;
        this.b = w1Var;
        this.f39347c = m3Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39346a;
        m3 m3Var = this.f39347c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((CartLynxFragment) obj).getClass();
                return new r(w1Var, m3Var);
            case 1:
                ((ClonedAppDetectFragment) obj).getClass();
                return new c1(w1Var, m3Var, 3);
            case 2:
                ((DormantAddressNudgeFragment) obj).getClass();
                return new c1(w1Var, m3Var, 10);
            case 3:
                ((FloatingVideoFragment) obj).getClass();
                return new o2(w1Var, m3Var, 0);
            case 4:
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) obj;
                foodDiscoveryFragment.getClass();
                return new p2(w1Var, m3Var, foodDiscoveryFragment);
            case 5:
                ((AppUpdateFragment) obj).getClass();
                return new c1(w1Var, m3Var, 18);
            case 6:
                ((GiftingIMVariantSelectionFragment) obj).getClass();
                return new s(w1Var, m3Var, 6);
            case 7:
                ((MenuV4CouponCardBottomSheetFragment) obj).getClass();
                return new c1(w1Var, m3Var, 19);
            case 8:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, m3Var, 12);
            case 9:
                CollectionFragment collectionFragment = (CollectionFragment) obj;
                collectionFragment.getClass();
                return new c3(w1Var, m3Var, collectionFragment);
            case 10:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new c1(w1Var, m3Var, 20);
            case 11:
                CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) obj;
                collectionViewPagerFragment.getClass();
                return new n(w1Var, m3Var, collectionViewPagerFragment);
            case 12:
                DiscoveryFragment discoveryFragment = (DiscoveryFragment) obj;
                discoveryFragment.getClass();
                return new d3(w1Var, m3Var, discoveryFragment);
            case 13:
                DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) obj;
                dineoutScenesFragment.getClass();
                return new e3(w1Var, m3Var, dineoutScenesFragment);
            case 14:
                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) obj;
                discoveryWrapperFragment.getClass();
                return new l(w1Var, m3Var, discoveryWrapperFragment);
            case 15:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new s0(w1Var, m3Var, menuItemDetailsBottomSheetV4Fragment);
            case 16:
                ((IMFeedbackFragment) obj).getClass();
                return new c1(w1Var, m3Var, 21);
            case 17:
                ((ItemPassInvalidHalfCardFragment) obj).getClass();
                return new o2(w1Var, m3Var, 1);
            case 18:
                ((InstamartVariantSelectionFragment) obj).getClass();
                return new c1(w1Var, m3Var, 22);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                LocationAddressHalfFragment locationAddressHalfFragment = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment.getClass();
                return new x(w1Var, m3Var, locationAddressHalfFragment);
            case 20:
                LandingCollectionFragment landingCollectionFragment = (LandingCollectionFragment) obj;
                landingCollectionFragment.getClass();
                return new g3(w1Var, m3Var, landingCollectionFragment);
            case 21:
                ((MenuComboPdpFragment) obj).getClass();
                return new f0(w1Var, m3Var);
            case 22:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.getClass();
                return new q(w1Var, m3Var, menuOutletSelectorFragment);
            case 23:
                ((PCFilterSeeAllBottomSheet) obj).getClass();
                return new c1(w1Var, m3Var, 23);
            case 24:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new c1(w1Var, m3Var, 24);
            case 25:
                ((CouponLessOfferSuccessFragment) obj).getClass();
                return new s(w1Var, m3Var, 7);
            case 26:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new c1(w1Var, m3Var, 25);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((OfferInfoPopupFragment) obj).getClass();
                return new j0(w1Var, m3Var);
            case 28:
                SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
                splitPageOverlayFragment.getClass();
                return new i3(w1Var, m3Var, splitPageOverlayFragment);
            default:
                ((VegPopupSelectionFragment) obj).getClass();
                return new c1(w1Var, m3Var, 26);
        }
    }
}
