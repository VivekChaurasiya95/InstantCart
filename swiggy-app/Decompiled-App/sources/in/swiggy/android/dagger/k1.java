package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dodigitalmenu.ui.bottomsheet.TablePinBottomSheetFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuSearchFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class k1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39819a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e2 f39820c;

    public /* synthetic */ k1(w1 w1Var, e2 e2Var, int i2) {
        this.f39819a = i2;
        this.b = w1Var;
        this.f39820c = e2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39819a;
        e2 e2Var = this.f39820c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, e2Var);
            case 1:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new c1(w1Var, e2Var, 4);
            case 2:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new l1(w1Var, e2Var, menuItemDetailsBottomSheetV4Fragment);
            case 3:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new c1(w1Var, e2Var, 5);
            case 4:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new c1(w1Var, e2Var, 6);
            case 5:
                DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) obj;
                doDigitalMenuFragment.getClass();
                return new g2(w1Var, e2Var, doDigitalMenuFragment);
            case 6:
                ((DoDigitalMenuSearchFragment) obj).getClass();
                return new h2(w1Var, e2Var);
            default:
                ((TablePinBottomSheetFragment) obj).getClass();
                return new j5(w1Var, e2Var);
        }
    }
}
