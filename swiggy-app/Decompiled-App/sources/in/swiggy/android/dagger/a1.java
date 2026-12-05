package in.swiggy.android.dagger;

import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class a1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39302a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c6 f39303c;

    public /* synthetic */ a1(w1 w1Var, c6 c6Var, int i2) {
        this.f39302a = i2;
        this.b = w1Var;
        this.f39303c = c6Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39302a;
        c6 c6Var = this.f39303c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((CartLynxFragment) obj).getClass();
                return new r(w1Var, c6Var, 24);
            case 1:
                ((ComboCustomisationBottomSheet) obj).getClass();
                return new a0(w1Var, c6Var);
            case 2:
                ((V2CustomizationHalfFragment) obj).getClass();
                return new r(w1Var, c6Var, 27);
            case 3:
                ((V2ProgressiveCustomizationFragment) obj).getClass();
                return new r(w1Var, c6Var, 29);
            case 4:
                ((SingleStepCustomizationFragment) obj).getClass();
                return new c1(w1Var, c6Var);
            case 5:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new c5(w1Var, c6Var, voiceSearchHalfCardFragment);
            case 6:
                ((DirectionsToReachBottomDialogFragment) obj).getClass();
                return new r5(w1Var, c6Var, 0);
            case 7:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new r5(w1Var, c6Var, 1);
            case 8:
                ((SaveRecipientDetailsBottomDialogFragment) obj).getClass();
                return new r5(w1Var, c6Var, 2);
            default:
                SuggesterFragment suggesterFragment = (SuggesterFragment) obj;
                suggesterFragment.getClass();
                return new d6(w1Var, c6Var, suggesterFragment);
        }
    }
}
