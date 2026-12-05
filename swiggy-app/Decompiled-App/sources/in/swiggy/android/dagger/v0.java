package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40410a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j1 f40411c;

    public /* synthetic */ v0(w1 w1Var, j1 j1Var, int i2) {
        this.f40410a = i2;
        this.b = w1Var;
        this.f40411c = j1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40410a;
        j1 j1Var = this.f40411c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, j1Var);
            case 1:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new r(w1Var, j1Var, 18);
            case 2:
                ((MenuItemDetailsBottomSheetFragmentV2) obj).getClass();
                return new w0(w1Var, j1Var);
            case 3:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new x0(w1Var, j1Var, menuItemDetailsBottomSheetV4Fragment);
            case 4:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new r(w1Var, j1Var, 19);
            case 5:
                RestaurantListingFragment restaurantListingFragment = (RestaurantListingFragment) obj;
                restaurantListingFragment.getClass();
                return new y0(w1Var, j1Var, restaurantListingFragment);
            case 6:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new r(w1Var, j1Var, 20);
            case 7:
                ((VegPopupSelectionFragment) obj).getClass();
                return new r(w1Var, j1Var, 21);
            case 8:
                ((ItemQuantityHalfCardBottomSheet) obj).getClass();
                return new o3(w1Var, j1Var);
            case 9:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new s5(w1Var, j1Var, 0);
            case 10:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new s5(w1Var, j1Var, 1);
            default:
                ((SaveRecipientDetailsBottomDialogFragment) obj).getClass();
                return new s5(w1Var, j1Var, 2);
        }
    }
}
