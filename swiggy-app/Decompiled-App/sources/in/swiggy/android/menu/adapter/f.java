package in.swiggy.android.menu.adapter;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import androidx.swiperefreshlayout.widget.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f55655a;
    public final /* synthetic */ RotateAnimation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RotateAnimation f55656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f55657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Animation.AnimationListener f55658e;

    public f(Ref$ObjectRef ref$ObjectRef, RotateAnimation rotateAnimation, RotateAnimation rotateAnimation2, View view, i iVar) {
        this.f55655a = ref$ObjectRef;
        this.b = rotateAnimation;
        this.f55656c = rotateAnimation2;
        this.f55657d = view;
        this.f55658e = iVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        Ref$ObjectRef ref$ObjectRef = this.f55655a;
        if (Intrinsics.e((Animation) ref$ObjectRef.f87429a, this.b)) {
            RotateAnimation rotateAnimation = this.f55656c;
            ref$ObjectRef.f87429a = rotateAnimation;
            this.f55657d.startAnimation(rotateAnimation);
        } else {
            ref$ObjectRef.f87429a = null;
            Animation.AnimationListener animationListener = this.f55658e;
            if (animationListener != null) {
                animationListener.onAnimationEnd(animation);
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
