package in.swiggy.android.food.pageviewmodels;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f50962a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f50963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f50964d;

    public x(Ref$BooleanRef ref$BooleanRef, y yVar, int i2, int i3) {
        this.f50962a = ref$BooleanRef;
        this.b = yVar;
        this.f50963c = i2;
        this.f50964d = i3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        this.f50962a.f87424a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        if (this.f50962a.f87424a) {
            return;
        }
        this.b.o6(this.f50963c, this.f50964d);
    }
}
