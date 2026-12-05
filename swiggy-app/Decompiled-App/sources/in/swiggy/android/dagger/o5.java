package in.swiggy.android.dagger;

import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class o5 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40068a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z3 f40069c;

    public /* synthetic */ o5(w1 w1Var, z3 z3Var, int i2) {
        this.f40068a = i2;
        this.b = w1Var;
        this.f40069c = z3Var;
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40068a;
        w1 w1Var = this.b;
        z3 z3Var = this.f40069c;
        switch (i2) {
            case 0:
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = (DirectionsToReachBottomDialogFragment) obj;
                directionsToReachBottomDialogFragment.x1 = (dagger.android.c) ((v3) z3Var.L).get();
                directionsToReachBottomDialogFragment.A1 = w1Var.g8;
                directionsToReachBottomDialogFragment.f2 = (dagger.b) w1Var.h8.f27364a;
                directionsToReachBottomDialogFragment.g2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                break;
            case 1:
                DeleteVDConfirmationDialogFragment deleteVDConfirmationDialogFragment = (DeleteVDConfirmationDialogFragment) obj;
                deleteVDConfirmationDialogFragment.N = (dagger.android.c) ((v3) z3Var.L).get();
                deleteVDConfirmationDialogFragment.P = w1Var.Z7;
                break;
            default:
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = (SaveRecipientDetailsBottomDialogFragment) obj;
                saveRecipientDetailsBottomDialogFragment.x1 = (dagger.android.c) ((v3) z3Var.L).get();
                saveRecipientDetailsBottomDialogFragment.A1 = w1Var.z5;
                saveRecipientDetailsBottomDialogFragment.e2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                saveRecipientDetailsBottomDialogFragment.f2 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                break;
        }
    }
}
