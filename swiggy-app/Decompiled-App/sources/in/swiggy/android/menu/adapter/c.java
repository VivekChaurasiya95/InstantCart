package in.swiggy.android.menu.adapter;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import in.swiggy.android.commonsui.view.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55647a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55649d;

    public /* synthetic */ c(int i2, Object obj, Object obj2, Object obj3) {
        this.f55647a = i2;
        this.b = obj;
        this.f55648c = obj2;
        this.f55649d = obj3;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f55647a) {
            case 1:
                animator.getClass();
                ((Ref$BooleanRef) this.f55648c).f87424a = true;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        switch (this.f55647a) {
            case 0:
                animator.getClass();
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                if (!Intrinsics.e((ObjectAnimator) ref$ObjectRef.f87429a, (ObjectAnimator) this.f55648c)) {
                    ref$ObjectRef.f87429a = null;
                } else {
                    ObjectAnimator objectAnimator = (ObjectAnimator) this.f55649d;
                    ref$ObjectRef.f87429a = objectAnimator;
                    objectAnimator.start();
                }
                break;
            default:
                super.onAnimationEnd(animator, z);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f55647a) {
            case 1:
                animator.getClass();
                ((View) this.b).setVisibility(0);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Function0 function0;
        switch (this.f55647a) {
            case 1:
                animator.getClass();
                if (!((Ref$BooleanRef) this.f55648c).f87424a && (function0 = (Function0) this.f55649d) != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }
}
