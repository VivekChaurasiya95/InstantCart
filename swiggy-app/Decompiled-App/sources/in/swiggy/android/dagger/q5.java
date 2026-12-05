package in.swiggy.android.dagger;

import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.DirectionsToReachBottomDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class q5 implements dagger.android.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40195a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y3 f40196c;

    public /* synthetic */ q5(w1 w1Var, y3 y3Var, int i2) {
        this.f40195a = i2;
        this.b = w1Var;
        this.f40196c = y3Var;
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f40195a;
        w1 w1Var = this.b;
        y3 y3Var = this.f40196c;
        switch (i2) {
            case 0:
                DirectionsToReachBottomDialogFragment directionsToReachBottomDialogFragment = (DirectionsToReachBottomDialogFragment) obj;
                directionsToReachBottomDialogFragment.x1 = (dagger.android.c) ((v3) y3Var.p).get();
                directionsToReachBottomDialogFragment.A1 = w1Var.g8;
                directionsToReachBottomDialogFragment.f2 = (dagger.b) w1Var.h8.f27364a;
                directionsToReachBottomDialogFragment.g2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                break;
            case 1:
                DeleteVDConfirmationDialogFragment deleteVDConfirmationDialogFragment = (DeleteVDConfirmationDialogFragment) obj;
                deleteVDConfirmationDialogFragment.N = (dagger.android.c) ((v3) y3Var.p).get();
                deleteVDConfirmationDialogFragment.P = w1Var.Z7;
                break;
            default:
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = (SaveRecipientDetailsBottomDialogFragment) obj;
                saveRecipientDetailsBottomDialogFragment.x1 = (dagger.android.c) ((v3) y3Var.p).get();
                saveRecipientDetailsBottomDialogFragment.A1 = w1Var.z5;
                saveRecipientDetailsBottomDialogFragment.e2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                saveRecipientDetailsBottomDialogFragment.f2 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
                break;
        }
    }
}
