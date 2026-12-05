package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;

/* JADX INFO: loaded from: classes4.dex */
public final class q3 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40190a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x5 f40191c;

    public /* synthetic */ q3(w1 w1Var, x5 x5Var, int i2) {
        this.f40190a = i2;
        this.b = w1Var;
        this.f40191c = x5Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40190a;
        x5 x5Var = this.f40191c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new q(w1Var, x5Var, menuItemDetailsBottomSheetV4Fragment);
            case 1:
                ((MenuComboPdpFragment) obj).getClass();
                return new f0(w1Var, x5Var);
            case 2:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, x5Var);
            case 3:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new k4(w1Var, x5Var);
            case 4:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new m5(w1Var, x5Var, 0);
            default:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new m5(w1Var, x5Var, 1);
        }
    }
}
