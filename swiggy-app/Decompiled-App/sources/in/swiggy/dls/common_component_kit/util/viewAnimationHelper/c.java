package in.swiggy.dls.common_component_kit.util.viewAnimationHelper;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewTreeObserver;
import in.swiggy.android.widget.menu.header.compose.a0;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f79787a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TimeInterpolator f79788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f79789d;

    public c(View view, View view2, TimeInterpolator timeInterpolator, a0 a0Var) {
        this.f79787a = view;
        this.b = view2;
        this.f79788c = timeInterpolator;
        this.f79789d = a0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f79787a;
        if (!view.isAttachedToWindow()) {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
        int width = view.getWidth();
        if (width > 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(width, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            View view2 = this.b;
            view2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredHeight = view2.getMeasuredHeight();
            if (measuredHeight > 1) {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                int height = view.getHeight() > 1 ? view.getHeight() : 1;
                view.getLayoutParams().height = height;
                view.requestLayout();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, measuredHeight);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.setInterpolator(this.f79788c);
                valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 25));
                this.f79789d.invoke(valueAnimatorOfInt);
                valueAnimatorOfInt.start();
                return true;
            }
        }
        return true;
    }
}
