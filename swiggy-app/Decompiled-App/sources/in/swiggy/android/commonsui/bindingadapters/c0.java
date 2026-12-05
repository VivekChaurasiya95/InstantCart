package in.swiggy.android.commonsui.bindingadapters;

import android.animation.Animator;
import in.swiggy.android.dls.DLSLottieAnimationView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f32146a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DLSLottieAnimationView f32147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f32148d;

    public c0(boolean z, boolean z2, DLSLottieAnimationView dLSLottieAnimationView, Function0 function0) {
        this.f32146a = z;
        this.b = z2;
        this.f32147c = dLSLottieAnimationView;
        this.f32148d = function0;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        boolean z = this.f32146a;
        DLSLottieAnimationView dLSLottieAnimationView = this.f32147c;
        if (!z || !this.b) {
            dLSLottieAnimationView.i();
        }
        this.f32148d.invoke();
        dLSLottieAnimationView.k();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
        boolean z = this.f32146a;
        DLSLottieAnimationView dLSLottieAnimationView = this.f32147c;
        if (!z || !this.b) {
            dLSLottieAnimationView.i();
        }
        this.f32148d.invoke();
        dLSLottieAnimationView.k();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
