package in.swiggy.android.food.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51081a;
    public final /* synthetic */ View b;

    public /* synthetic */ c(View view, int i2) {
        this.f51081a = i2;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.f51081a;
        View view = this.b;
        switch (i2) {
            case 0:
                animator.getClass();
                view.setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, null);
                break;
            case 1:
            case 5:
            case 6:
            case 9:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                animator.getClass();
                view.setVisibility(4);
                break;
            case 3:
                animator.getClass();
                view.setVisibility(8);
                break;
            case 4:
                animator.getClass();
                super.onAnimationEnd(animator);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                Integer numValueOf = marginLayoutParams != null ? Integer.valueOf(marginLayoutParams.bottomMargin) : null;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(numValueOf != null ? numValueOf.intValue() : 0, (int) TypedValue.applyDimension(1, 4.0f, view.getContext().getResources().getDisplayMetrics()));
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
                valueAnimatorOfInt.setStartDelay(100L);
                valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.commonapp.bindingadapters.a(marginLayoutParams, view, 1));
                valueAnimatorOfInt.start();
                break;
            case 7:
                animator.getClass();
                view.setAlpha(1.0f);
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.animate().setListener(null);
                break;
            case 8:
                animator.getClass();
                super.onAnimationEnd(animator);
                view.setVisibility(8);
                break;
            case 10:
                animator.getClass();
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.f51081a;
        View view = this.b;
        switch (i2) {
            case 1:
                animator.getClass();
                view.setVisibility(0);
                break;
            case 2:
            case 3:
            case 4:
            case 8:
            default:
                super.onAnimationStart(animator);
                break;
            case 5:
                animator.getClass();
                super.onAnimationStart(animator);
                view.setVisibility(0);
                break;
            case 6:
                animator.getClass();
                super.onAnimationStart(animator);
                view.setVisibility(0);
                break;
            case 7:
                animator.getClass();
                break;
            case 9:
                animator.getClass();
                super.onAnimationStart(animator);
                view.setVisibility(0);
                break;
        }
    }
}
