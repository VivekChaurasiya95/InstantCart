package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.reels.fragment.ReelsFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class z4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40698a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f40699c;

    public /* synthetic */ z4(w1 w1Var, n nVar, int i2) {
        this.f40698a = i2;
        this.b = w1Var;
        this.f40699c = nVar;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40698a;
        n nVar = this.f40699c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, nVar, (byte) 0);
            case 1:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new k4(w1Var, nVar, 12);
            case 2:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new s0(w1Var, nVar, menuItemDetailsBottomSheetV4Fragment);
            case 3:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new k4(w1Var, nVar, 13);
            case 4:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new k4(w1Var, nVar, 14);
            default:
                ReelsFragment reelsFragment = (ReelsFragment) obj;
                reelsFragment.getClass();
                return new v(w1Var, nVar, reelsFragment);
        }
    }
}
