package in.swiggy.android.dagger;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;
import in.swiggy.android.instamartcommons.fragments.ItemPassInvalidHalfCardFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40301a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f40302c;

    public /* synthetic */ t0(w1 w1Var, g1 g1Var, int i2) {
        this.f40301a = i2;
        this.b = w1Var;
        this.f40302c = g1Var;
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40301a;
        w1 w1Var = this.b;
        g1 g1Var = this.f40302c;
        switch (i2) {
            case 0:
                ItemPassInvalidHalfCardFragment itemPassInvalidHalfCardFragment = (ItemPassInvalidHalfCardFragment) obj;
                itemPassInvalidHalfCardFragment.N = (dagger.android.c) g1Var.K.get();
                itemPassInvalidHalfCardFragment.O = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                itemPassInvalidHalfCardFragment.P = (IFeatureFlags) w1Var.f40463h.get();
                break;
            case 1:
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = (DirectionsToReachBottomDialogFragment) obj;
                directionsToReachBottomDialogFragment.x1 = (dagger.android.c) g1Var.K.get();
                directionsToReachBottomDialogFragment.A1 = w1Var.g8;
                directionsToReachBottomDialogFragment.f2 = (dagger.b) w1Var.h8.f27364a;
                directionsToReachBottomDialogFragment.g2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                break;
            case 2:
                DeleteVDConfirmationDialogFragment deleteVDConfirmationDialogFragment = (DeleteVDConfirmationDialogFragment) obj;
                deleteVDConfirmationDialogFragment.N = (dagger.android.c) g1Var.K.get();
                deleteVDConfirmationDialogFragment.P = w1Var.Z7;
                break;
            default:
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = (SaveRecipientDetailsBottomDialogFragment) obj;
                saveRecipientDetailsBottomDialogFragment.x1 = (dagger.android.c) g1Var.K.get();
                saveRecipientDetailsBottomDialogFragment.A1 = w1Var.z5;
                saveRecipientDetailsBottomDialogFragment.e2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                saveRecipientDetailsBottomDialogFragment.f2 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                break;
        }
    }
}
