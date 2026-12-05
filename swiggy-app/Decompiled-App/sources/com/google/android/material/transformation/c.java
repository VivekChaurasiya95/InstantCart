package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.payu.threedsui.constants.UIConstant;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22578a = 1;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f22579c;

    public c(boolean z, View view) {
        this.b = z;
        this.f22579c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f22578a) {
            case 1:
                animator.getClass();
                this.b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f22578a;
        View view = this.f22579c;
        switch (i2) {
            case 0:
                if (!this.b) {
                    view.setVisibility(4);
                }
                break;
            case 1:
                animator.getClass();
                if (!this.b) {
                    view.postDelayed(new in.swiggy.android.commonsui.utils.itemanimators.c(view, animator, false, 7), UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
                    break;
                }
                break;
            default:
                animator.getClass();
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setVisibility(this.b ? 8 : 4);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f22578a) {
            case 0:
                if (this.b) {
                    this.f22579c.setVisibility(0);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public c(View view, boolean z) {
        this.f22579c = view;
        this.b = z;
    }

    public c(View view) {
        this.f22579c = view;
    }
}
