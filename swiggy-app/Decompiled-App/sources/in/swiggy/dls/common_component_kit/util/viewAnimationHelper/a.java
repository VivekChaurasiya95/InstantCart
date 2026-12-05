package in.swiggy.dls.common_component_kit.util.viewAnimationHelper;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.BalanceSummaryWidget;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BalanceSummaryWidget f79775a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.orderitemcard.ui.c f79776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f79777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f79778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f79779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f79780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f79781h;

    public a(BalanceSummaryWidget balanceSummaryWidget, View view, in.swiggy.dls.componentkit.orderitemcard.ui.c cVar) {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        this.f79775a = balanceSummaryWidget;
        this.b = view;
        this.f79776c = cVar;
        this.f79777d = 200L;
        this.f79778e = decelerateInterpolator;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[PHI: r1
  0x002a: PHI (r1v14 java.lang.Integer) = (r1v4 java.lang.Integer), (r1v6 java.lang.Integer) binds: [B:12:0x0028, B:18:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    public static int c(a aVar) {
        Integer numValueOf;
        int iIntValue;
        View view = aVar.b;
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            int width = (view2.getWidth() - view2.getPaddingStart()) - view2.getPaddingEnd();
            numValueOf = Integer.valueOf(width);
            if (width <= 0) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            int width2 = view.getWidth();
            numValueOf = Integer.valueOf(width2);
            if (width2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                int width3 = aVar.f79775a.getWidth();
                Integer numValueOf2 = width3 > 0 ? Integer.valueOf(width3) : null;
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
            }
        }
        View view3 = aVar.b;
        if (iIntValue <= 0) {
            return 0;
        }
        if (view3.getVisibility() == 0 && !view3.isLayoutRequested() && view3.getHeight() > 0) {
            return view3.getHeight();
        }
        int i2 = view3.getLayoutParams().height;
        boolean z = view3.getVisibility() == 0;
        view3.setVisibility(0);
        view3.getLayoutParams().height = -2;
        view3.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view3.getMeasuredHeight();
        view3.getLayoutParams().height = i2;
        view3.setVisibility(z ? 0 : 8);
        return measuredHeight;
    }

    public final void a(int i2) {
        View view = this.b;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height == i2 && this.f79780g == i2) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams2.height = i2;
        view.setLayoutParams(layoutParams2);
        int i3 = i2 - this.f79780g;
        this.f79780g = i2;
        if (i3 != 0) {
            this.f79776c.invoke(Integer.valueOf(i3));
        }
    }

    public final void b() {
        ValueAnimator valueAnimator = this.f79779f;
        if (valueAnimator == null) {
            return;
        }
        this.f79779f = null;
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.removeAllListeners();
        valueAnimator.cancel();
        a(this.f79781h);
        d(this.f79781h > 0);
    }

    public final void d(boolean z) {
        int i2 = z ? 0 : 8;
        View view = this.b;
        view.setVisibility(i2);
        int i3 = z ? -2 : 0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height != i3) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            } else {
                layoutParams2.height = i3;
                view.setLayoutParams(layoutParams2);
            }
        }
    }
}
