package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import in.swiggy.android.blpathways.view.n;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22446a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22447c;

    public /* synthetic */ f(Object obj, int i2, int i3) {
        this.f22446a = i3;
        this.f22447c = obj;
        this.b = i2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f22446a) {
            case 1:
                animator.getClass();
                n nVar = (n) this.f22447c;
                nVar.f30718d = null;
                nVar.f30719e = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f22446a;
        int i3 = this.b;
        Object obj = this.f22447c;
        switch (i2) {
            case 0:
                ((g) obj).b = i3;
                break;
            default:
                animator.getClass();
                n nVar = (n) obj;
                nVar.f30718d = null;
                nVar.f30717c = Integer.valueOf(i3);
                nVar.d(i3, 10);
                if (nVar.f30719e) {
                    nVar.f30719e = false;
                    nVar.f30716a.post(new in.swiggy.android.blpathways.view.k(nVar, i3, 1));
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f22446a) {
            case 0:
                ((g) this.f22447c).b = this.b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
