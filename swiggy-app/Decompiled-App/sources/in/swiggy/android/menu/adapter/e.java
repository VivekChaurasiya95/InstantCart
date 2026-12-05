package in.swiggy.android.menu.adapter;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.a1;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55651a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f55654e;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f55651a = i2;
        this.b = obj;
        this.f55652c = obj2;
        this.f55653d = obj3;
        this.f55654e = obj4;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f55651a) {
            case 1:
                animator.getClass();
                animator.removeAllListeners();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator, boolean z) {
        switch (this.f55651a) {
            case 0:
                animator.getClass();
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                if (!Intrinsics.e((ObjectAnimator) ref$ObjectRef.f87429a, (ObjectAnimator) this.f55652c)) {
                    ref$ObjectRef.f87429a = null;
                    Animation.AnimationListener animationListener = (Animation.AnimationListener) this.f55654e;
                    if (animationListener != null) {
                        animationListener.onAnimationEnd(null);
                    }
                } else {
                    ObjectAnimator objectAnimator = (ObjectAnimator) this.f55653d;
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
        switch (this.f55651a) {
            case 1:
                LinearLayout linearLayout = (LinearLayout) this.b;
                animator.getClass();
                if (com.bumptech.glide.d.g0((AppType) this.f55653d)) {
                    Object objH = s.h(new a1(linearLayout));
                    AppCompatImageView appCompatImageView = objH instanceof AppCompatImageView ? (AppCompatImageView) objH : null;
                    if (appCompatImageView != null) {
                        appCompatImageView.setColorFilter(linearLayout.getContext().getColor(((in.swiggy.android.splashcommon.models.a) this.f55654e).f64517a));
                    }
                }
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f55651a) {
            case 1:
                animator.getClass();
                animator.removeListener(this);
                ((LinearLayout) this.b).setVisibility(8);
                ((Function0) this.f55652c).invoke();
                break;
        }
    }
}
