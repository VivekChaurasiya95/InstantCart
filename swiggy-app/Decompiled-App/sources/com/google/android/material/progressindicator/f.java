package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22223a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.f22223a = i2;
        this.b = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f22223a) {
            case 1:
                super.onAnimationEnd(animator);
                g gVar = this.b;
                ObjectAnimator objectAnimator = gVar.f22228d;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                gVar.f22235k.a();
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f22223a) {
            case 0:
                super.onAnimationRepeat(animator);
                g gVar = this.b;
                gVar.f22232h = (gVar.f22232h + 4) % gVar.f22231g.f22237c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
