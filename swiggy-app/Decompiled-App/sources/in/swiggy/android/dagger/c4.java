package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class c4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39406a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z3 f39407c;

    public /* synthetic */ c4(w1 w1Var, z3 z3Var, int i2) {
        this.f39406a = i2;
        this.b = w1Var;
        this.f39407c = z3Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39406a;
        int i3 = 0;
        z3 z3Var = this.f39407c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((CalendarBottomSheetFragment) obj).getClass();
                return new o3(w1Var, z3Var, 13, false);
            case 1:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, z3Var, (byte) 0);
            case 2:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new o3(w1Var, z3Var, 14, false);
            case 3:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new s0(w1Var, z3Var, menuItemDetailsBottomSheetV4Fragment, (byte) 0);
            case 4:
                LocationAddressHalfFragment locationAddressHalfFragment = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment.getClass();
                return new x(w1Var, z3Var, locationAddressHalfFragment, (byte) 0);
            case 5:
                LandingCollectionFragment landingCollectionFragment = (LandingCollectionFragment) obj;
                landingCollectionFragment.getClass();
                return new d4(w1Var, z3Var, landingCollectionFragment);
            case 6:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new o3(w1Var, z3Var, 15, false);
            case 7:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new o3(w1Var, z3Var, 16, false);
            case 8:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new o5(w1Var, z3Var, i3);
            case 9:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new o5(w1Var, z3Var, 1);
            default:
                ((SaveRecipientDetailsBottomDialogFragment) obj).getClass();
                return new o5(w1Var, z3Var, 2);
        }
    }
}
