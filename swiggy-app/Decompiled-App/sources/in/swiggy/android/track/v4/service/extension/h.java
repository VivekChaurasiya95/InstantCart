package in.swiggy.android.track.v4.service.extension;

import android.animation.Animator;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67219a;
    public final /* synthetic */ Ref$BooleanRef b;

    public /* synthetic */ h(Ref$BooleanRef ref$BooleanRef, int i2) {
        this.f67219a = i2;
        this.b = ref$BooleanRef;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f67219a;
        Ref$BooleanRef ref$BooleanRef = this.b;
        switch (i2) {
            case 0:
                ref$BooleanRef.f87424a = true;
                break;
            default:
                ref$BooleanRef.f87424a = true;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f67219a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i2 = this.f67219a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.f67219a;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }
}
