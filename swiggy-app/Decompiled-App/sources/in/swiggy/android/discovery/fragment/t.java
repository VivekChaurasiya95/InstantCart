package in.swiggy.android.discovery.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commonapp.databinding.p5;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HabitFormationOnboardingFragment f41932a;
    public final /* synthetic */ p5 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f41933c;

    public t(HabitFormationOnboardingFragment habitFormationOnboardingFragment, p5 p5Var, float f2) {
        this.f41932a = habitFormationOnboardingFragment;
        this.b = p5Var;
        this.f41933c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        HabitFormationOnboardingFragment habitFormationOnboardingFragment = this.f41932a;
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(habitFormationOnboardingFragment), null, null, new HabitFormationOnboardingFragment$onViewCreated$2$1$1$onAnimationEnd$1(this.b, habitFormationOnboardingFragment, this.f41933c, null), 3);
    }
}
