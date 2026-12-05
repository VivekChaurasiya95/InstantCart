package in.swiggy.android.dagger;

import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.searchresults.instamartoos.OutOfStockFragment;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class s4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40284a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f40285c;

    public /* synthetic */ s4(w1 w1Var, y0 y0Var, int i2) {
        this.f40284a = i2;
        this.b = w1Var;
        this.f40285c = y0Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40284a;
        y0 y0Var = this.f40285c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                OutOfStockFragment outOfStockFragment = (OutOfStockFragment) obj;
                outOfStockFragment.getClass();
                return new t4(w1Var, y0Var, outOfStockFragment);
            case 1:
                ((GiftingIMVariantSelectionFragment) obj).getClass();
                return new s(w1Var, y0Var, 26);
            case 2:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, y0Var);
            case 3:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new k4(w1Var, y0Var, 17);
            case 4:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new k4(w1Var, y0Var, 18);
            case 5:
                ((MenuItemDetailsBottomSheetFragmentV2) obj).getClass();
                return new s(w1Var, (dagger.android.b) y0Var, 27);
            case 6:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new s0(w1Var, y0Var, menuItemDetailsBottomSheetV4Fragment);
            case 7:
                ((IMFeedbackFragment) obj).getClass();
                return new k4(w1Var, y0Var, 19);
            case 8:
                ((InstamartVariantSelectionFragment) obj).getClass();
                return new k4(w1Var, y0Var, 20);
            case 9:
                ((LynxFragment) obj).getClass();
                return new k4(w1Var, y0Var, 21);
            case 10:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.getClass();
                return new x(w1Var, y0Var, menuOutletSelectorFragment);
            case 11:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new k4(w1Var, y0Var, 22);
            case 12:
                ((CouponLessOfferSuccessFragment) obj).getClass();
                return new s(w1Var, y0Var, 28);
            case 13:
                SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
                splitPageOverlayFragment.getClass();
                return new d5(w1Var, y0Var, splitPageOverlayFragment);
            case 14:
                ((VegPopupSelectionFragment) obj).getClass();
                return new k4(w1Var, y0Var, 23);
            case 15:
                RestaurantListingFragment restaurantListingFragment = (RestaurantListingFragment) obj;
                restaurantListingFragment.getClass();
                return new e5(w1Var, y0Var, restaurantListingFragment);
            case 16:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new k4(w1Var, y0Var, 24);
            case 17:
                ((TooltipHighlightFragment) obj).getClass();
                return new s(w1Var, y0Var, 29);
            case 18:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new c5(w1Var, y0Var, voiceSearchHalfCardFragment);
            default:
                SearchFragment searchFragment = (SearchFragment) obj;
                searchFragment.getClass();
                return new u5(w1Var, y0Var, searchFragment);
        }
    }
}
