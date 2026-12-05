package in.swiggy.android.dagger;

import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dogallery.ui.DineoutMenuFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class m1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39960a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f39961c;

    public /* synthetic */ m1(w1 w1Var, a0 a0Var, int i2) {
        this.f39960a = i2;
        this.b = w1Var;
        this.f39961c = a0Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39960a;
        a0 a0Var = this.f39961c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                DineoutHalfCardDialogFragment dineoutHalfCardDialogFragment = (DineoutHalfCardDialogFragment) obj;
                dineoutHalfCardDialogFragment.getClass();
                return new f0(w1Var, a0Var, dineoutHalfCardDialogFragment);
            default:
                ((DineoutMenuFragment) obj).getClass();
                return new f0(w1Var, a0Var);
        }
    }
}
