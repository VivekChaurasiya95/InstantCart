package in.swiggy.android.dagger;

import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class o1 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40049a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f40050c;

    public /* synthetic */ o1(w1 w1Var, c2 c2Var, int i2) {
        this.f40049a = i2;
        this.b = w1Var;
        this.f40050c = c2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40049a;
        c2 c2Var = this.f40050c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = (ScenesOnboardingDialogFragment) obj;
                scenesOnboardingDialogFragment.getClass();
                return new p1(w1Var, c2Var, scenesOnboardingDialogFragment);
            default:
                DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) obj;
                dineoutScenesFragment.getClass();
                return new q1(w1Var, c2Var, dineoutScenesFragment);
        }
    }
}
