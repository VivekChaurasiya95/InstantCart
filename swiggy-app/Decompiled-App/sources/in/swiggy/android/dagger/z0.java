package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.grouporder.GroupOrderInteractionFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40670a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l6 f40671c;

    public /* synthetic */ z0(w1 w1Var, l6 l6Var, int i2) {
        this.f40670a = i2;
        this.b = w1Var;
        this.f40671c = l6Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40670a;
        int i3 = 0;
        int i4 = 2;
        l6 l6Var = this.f40671c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((CartLynxFragment) obj).getClass();
                return new r(w1Var, l6Var, 22);
            case 1:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, l6Var);
            case 2:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new r(w1Var, l6Var, 28);
            case 3:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new c1(w1Var, l6Var, 0);
            case 4:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new c1(w1Var, l6Var, 2);
            case 5:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new f0(w1Var, l6Var, menuItemDetailsBottomSheetV4Fragment);
            case 6:
                ((MenuComboPdpFragment) obj).getClass();
                return new f0(w1Var, l6Var);
            case 7:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new n5(w1Var, l6Var, i3);
            case 8:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new n5(w1Var, l6Var, 1);
            case 9:
                ((SaveRecipientDetailsBottomDialogFragment) obj).getClass();
                return new n5(w1Var, l6Var, i4);
            default:
                ((GroupOrderInteractionFragment) obj).getClass();
                return new m5(w1Var, l6Var);
        }
    }
}
