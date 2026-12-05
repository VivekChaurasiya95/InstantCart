package in.swiggy.android.discovery.fragment;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41934a;
    public final /* synthetic */ HabitFormationOnboardingFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f41935c;

    public /* synthetic */ u(HabitFormationOnboardingFragment habitFormationOnboardingFragment, float f2, int i2) {
        this.f41934a = i2;
        this.b = habitFormationOnboardingFragment;
        this.f41935c = f2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f41934a;
        float f2 = this.f41935c;
        HabitFormationOnboardingFragment habitFormationOnboardingFragment = this.b;
        switch (i2) {
            case 0:
                HabitFormationOnboardingFragment.u1(habitFormationOnboardingFragment, f2);
                break;
            default:
                HabitFormationOnboardingFragment.u1(habitFormationOnboardingFragment, f2);
                break;
        }
    }
}
