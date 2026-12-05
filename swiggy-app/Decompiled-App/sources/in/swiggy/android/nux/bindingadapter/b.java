package in.swiggy.android.nux.bindingadapter;

import android.animation.Animator;
import android.view.View;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.i;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60548a;
    public final /* synthetic */ View b;

    public /* synthetic */ b(View view, int i2) {
        this.f60548a = i2;
        this.b = view;
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.f60548a;
        View view = this.b;
        switch (i2) {
            case 3:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 4:
                animator.getClass();
                animator.removeAllListeners();
                break;
            case 9:
                animator.getClass();
                animator.removeAllListeners();
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 10:
                animator.getClass();
                animator.removeAllListeners();
                view.setVisibility(0);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.f60548a;
        View view = this.b;
        switch (i2) {
            case 2:
                animator.getClass();
                view.setTranslationX(-view.getContext().getResources().getDimensionPixelSize(g.dimen_16dp));
                animator.removeListener(this);
                break;
            case 3:
                animator.getClass();
                animator.removeListener(this);
                break;
            case 4:
                animator.getClass();
                animator.removeListener(this);
                view.setVisibility(8);
                break;
            case 6:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 8:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 9:
                animator.getClass();
                view.setVisibility(8);
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.view.i, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.f60548a;
        View view = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                view.setVisibility(0);
                break;
            case 1:
                animator.getClass();
                view.setVisibility(0);
                view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 3:
                animator.getClass();
                view.setVisibility(0);
                break;
            case 5:
                animator.getClass();
                view.setVisibility(0);
                break;
            case 7:
                animator.getClass();
                view.setVisibility(0);
                break;
        }
    }
}
