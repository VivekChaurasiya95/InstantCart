package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.fasteroutletnudge.fragment.MenuFasterOutletNudgeFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class h4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39708a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n4 f39709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l4 f39710d;

    public /* synthetic */ h4(w1 w1Var, n4 n4Var, l4 l4Var, int i2) {
        this.f39708a = i2;
        this.b = w1Var;
        this.f39709c = n4Var;
        this.f39710d = l4Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39708a;
        l4 l4Var = this.f39710d;
        n4 n4Var = this.f39709c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((MenuV4CouponCardBottomSheetFragment) obj).getClass();
                return new o3(w1Var, n4Var, l4Var, 24);
            case 1:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, n4Var, l4Var);
            case 2:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new o3(w1Var, n4Var, l4Var, 25);
            case 3:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new x0(w1Var, n4Var, l4Var, menuItemDetailsBottomSheetV4Fragment);
            case 4:
                ((MenuComboPdpFragment) obj).getClass();
                return new q(w1Var, n4Var, l4Var);
            case 5:
                MenuFasterOutletNudgeFragment menuFasterOutletNudgeFragment = (MenuFasterOutletNudgeFragment) obj;
                menuFasterOutletNudgeFragment.getClass();
                return new f0(w1Var, n4Var, l4Var, menuFasterOutletNudgeFragment);
            case 6:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.getClass();
                return new q(w1Var, n4Var, l4Var, menuOutletSelectorFragment);
            case 7:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new o3(w1Var, n4Var, l4Var, 26);
            case 8:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new o3(w1Var, n4Var, l4Var, 27);
            case 9:
                ((in.swiggy.android.menupage.viewmodel.v) obj).getClass();
                return new m4(w1Var, n4Var, l4Var);
            default:
                in.swiggy.android.menupage.provider.e eVar = (in.swiggy.android.menupage.provider.e) obj;
                eVar.getClass();
                return new o4(w1Var, n4Var, l4Var, eVar);
        }
    }
}
