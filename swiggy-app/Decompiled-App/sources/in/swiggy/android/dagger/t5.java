package in.swiggy.android.dagger;

import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.SaveRecipientDetailsBottomDialogFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class t5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40340a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f40341c;

    public /* synthetic */ t5(w1 w1Var, g1 g1Var, int i2) {
        this.f40340a = i2;
        this.b = w1Var;
        this.f40341c = g1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        switch (this.f40340a) {
            case 0:
                ((SaveRecipientDetailsBottomDialogFragment) obj).getClass();
                return new t0(this.b, this.f40341c, 3);
            default:
                ((DeleteVDConfirmationDialogFragment) obj).getClass();
                return new t0(this.b, this.f40341c, 2);
        }
    }
}
