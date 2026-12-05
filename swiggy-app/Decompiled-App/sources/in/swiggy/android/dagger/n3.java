package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.feature.calendar.CalendarBottomSheetFragment;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.locationhalfcard.LocationAddressHalfFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class n3 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40024a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z3 f40025c;

    public /* synthetic */ n3(w1 w1Var, z3 z3Var, int i2) {
        this.f40024a = i2;
        this.b = w1Var;
        this.f40025c = z3Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40024a;
        z3 z3Var = this.f40025c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((CalendarBottomSheetFragment) obj).getClass();
                return new c1(w1Var, z3Var, 28);
            case 1:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, z3Var);
            case 2:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new c1(w1Var, z3Var, 29);
            case 3:
                ((MenuItemDetailsBottomSheetFragmentV2) obj).getClass();
                return new s(w1Var, z3Var, 9);
            case 4:
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = (MenuItemDetailsBottomSheetV4Fragment) obj;
                menuItemDetailsBottomSheetV4Fragment.getClass();
                return new s0(w1Var, z3Var, menuItemDetailsBottomSheetV4Fragment);
            case 5:
                LocationAddressHalfFragment locationAddressHalfFragment = (LocationAddressHalfFragment) obj;
                locationAddressHalfFragment.getClass();
                return new x(w1Var, z3Var, locationAddressHalfFragment);
            case 6:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new o3(w1Var, z3Var, 0);
            case 7:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new o3(w1Var, z3Var, 1);
            case 8:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new f0(w1Var, z3Var, voiceSearchHalfCardFragment);
            case 9:
                ((VegPopupSelectionFragment) obj).getClass();
                return new o3(w1Var, z3Var, 2);
            default:
                IrctcFragment irctcFragment = (IrctcFragment) obj;
                irctcFragment.getClass();
                return new a4(w1Var, z3Var, irctcFragment);
        }
    }
}
