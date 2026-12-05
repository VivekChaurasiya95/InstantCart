package in.swiggy.android.dagger;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.couponlessoffers.ui.CouponLessOfferSuccessFragment;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.instamartcommons.fragments.ItemPassInvalidHalfCardFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39437a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f39438c;

    public /* synthetic */ d0(w1 w1Var, g1 g1Var, int i2) {
        this.f39437a = i2;
        this.b = w1Var;
        this.f39438c = g1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39437a;
        g1 g1Var = this.f39438c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((GiftingIMVariantSelectionFragment) obj).getClass();
                return new s(w1Var, g1Var, 1);
            case 1:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, g1Var);
            case 2:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new r(w1Var, g1Var, 5);
            case 3:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new r(w1Var, g1Var, 6);
            case 4:
                ((IMFeedbackFragment) obj).getClass();
                return new r(w1Var, g1Var, 7);
            case 5:
                ((InstamartVariantSelectionFragment) obj).getClass();
                return new r(w1Var, g1Var, 8);
            case 6:
                LocationAddressHalfFragment locationAddressHalfFragment = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment.getClass();
                return new x(w1Var, g1Var, locationAddressHalfFragment);
            case 7:
                ((LynxFragment) obj).getClass();
                return new r(w1Var, g1Var, 9);
            case 8:
                ((MenuComboPdpFragment) obj).getClass();
                return new f0(w1Var, g1Var);
            case 9:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new r(w1Var, g1Var, 10);
            case 10:
                ((CouponLessOfferSuccessFragment) obj).getClass();
                return new s(w1Var, g1Var, 2);
            case 11:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new r(w1Var, g1Var, 11);
            case 12:
                ((TooltipHighlightFragment) obj).getClass();
                return new s(w1Var, g1Var, 3);
            case 13:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new f0(w1Var, g1Var, voiceSearchHalfCardFragment);
            case 14:
                ((CalendarBottomSheetFragment) obj).getClass();
                return new r(w1Var, g1Var, 14);
            case 15:
                ((MenuV4CouponCardBottomSheetFragment) obj).getClass();
                return new r(w1Var, g1Var, 15);
            case 16:
                CollectionFragment collectionFragment = (CollectionFragment) obj;
                collectionFragment.getClass();
                return new p0(w1Var, g1Var, collectionFragment);
            case 17:
                CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) obj;
                collectionViewPagerFragment.getClass();
                return new q0(w1Var, g1Var, collectionViewPagerFragment);
            case 18:
                DiscoveryFragment discoveryFragment = (DiscoveryFragment) obj;
                discoveryFragment.getClass();
                return new r0(w1Var, g1Var, discoveryFragment);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) obj;
                discoveryWrapperFragment.getClass();
                return new l(w1Var, g1Var, discoveryWrapperFragment);
            case 20:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new s0(w1Var, g1Var, menuItemDetailsBottomSheetV4Fragment);
            case 21:
                ((ItemPassInvalidHalfCardFragment) obj).getClass();
                return new t0(w1Var, g1Var, 0);
            case 22:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.getClass();
                return new x(w1Var, g1Var, menuOutletSelectorFragment);
            case 23:
                ((PCFilterSeeAllBottomSheet) obj).getClass();
                return new r(w1Var, g1Var, 16);
            case 24:
                SplitPageOverlayFragment splitPageOverlayFragment = (SplitPageOverlayFragment) obj;
                splitPageOverlayFragment.getClass();
                return new u0(w1Var, g1Var, splitPageOverlayFragment);
            case 25:
                ((VegPopupSelectionFragment) obj).getClass();
                return new r(w1Var, g1Var, 17);
            case 26:
                VoucherDetailCardFragment voucherDetailCardFragment = (VoucherDetailCardFragment) obj;
                voucherDetailCardFragment.getClass();
                return new x(w1Var, g1Var, voucherDetailCardFragment);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((CartLynxFragment) obj).getClass();
                return new r(w1Var, g1Var, 23);
            default:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new t0(w1Var, g1Var, 1);
        }
    }
}
