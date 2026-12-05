package com.google.android.material.snackbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22403a;
    public final /* synthetic */ l b;

    public /* synthetic */ b(l lVar, int i2) {
        this.f22403a = i2;
        this.b = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f22403a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.g();
                break;
            case 1:
                lVar.f();
                break;
            case 2:
                lVar.g();
                break;
            default:
                lVar.f();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.f22403a;
        l lVar = this.b;
        switch (i2) {
            case 2:
                lVar.f22418d.b();
                break;
            case 3:
                lVar.f22418d.a();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ b(l lVar, int i2, int i3) {
        this.f22403a = i3;
        this.b = lVar;
    }
}
