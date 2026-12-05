package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.payu.threedsui.constants.UIConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19446a;
    public final /* synthetic */ t0 b;

    public /* synthetic */ p0(t0 t0Var, int i2) {
        this.f19446a = i2;
        this.b = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[LOOP:3: B:37:0x00af->B:39:0x00b5, LOOP_END] */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f19446a;
        t0 t0Var = this.b;
        switch (i2) {
            case 0:
                t0Var.k();
                break;
            case 1:
                View view = t0Var.f19459j;
                ViewGroup viewGroup = t0Var.f19454e;
                if (viewGroup != null) {
                    viewGroup.setVisibility(t0Var.A ? 0 : 4);
                }
                if (view != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int dimensionPixelSize = t0Var.f19451a.getResources().getDimensionPixelSize(n.exo_styled_progress_margin_bottom);
                    if (t0Var.A) {
                        dimensionPixelSize = 0;
                    }
                    marginLayoutParams.bottomMargin = dimensionPixelSize;
                    view.setLayoutParams(marginLayoutParams);
                    if (view instanceof DefaultTimeBar) {
                        DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                        Rect rect = defaultTimeBar.f19328a;
                        ValueAnimator valueAnimator = defaultTimeBar.E;
                        if (t0Var.A) {
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            defaultTimeBar.G = true;
                            defaultTimeBar.F = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            defaultTimeBar.invalidate(rect);
                        } else {
                            int i3 = t0Var.z;
                            if (i3 == 1) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                defaultTimeBar.G = false;
                                defaultTimeBar.F = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                defaultTimeBar.invalidate(rect);
                            } else if (i3 != 3) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                defaultTimeBar.G = false;
                                defaultTimeBar.F = 1.0f;
                                defaultTimeBar.invalidate(rect);
                            }
                        }
                    }
                }
                for (View view2 : t0Var.y) {
                    view2.setVisibility((t0Var.A && t0.j(view2)) ? 4 : 0);
                }
                break;
            case 2:
                ValueAnimator valueAnimator2 = t0Var.r;
                View view3 = t0Var.f19460k;
                o0 o0Var = t0Var.f19451a;
                ViewGroup viewGroup2 = t0Var.f19456g;
                ViewGroup viewGroup3 = t0Var.f19455f;
                if (viewGroup3 != null && viewGroup2 != null) {
                    int width = (o0Var.getWidth() - o0Var.getPaddingLeft()) - o0Var.getPaddingRight();
                    while (viewGroup2.getChildCount() > 1) {
                        int childCount = viewGroup2.getChildCount() - 2;
                        View childAt = viewGroup2.getChildAt(childCount);
                        viewGroup2.removeViewAt(childCount);
                        viewGroup3.addView(childAt, 0);
                    }
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    int iC = t0.c(t0Var.f19458i);
                    int childCount2 = viewGroup3.getChildCount() - 1;
                    for (int i4 = 0; i4 < childCount2; i4++) {
                        iC += t0.c(viewGroup3.getChildAt(i4));
                    }
                    if (iC > width) {
                        if (view3 != null) {
                            view3.setVisibility(0);
                            iC += t0.c(view3);
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i5 = 0; i5 < childCount2; i5++) {
                            View childAt2 = viewGroup3.getChildAt(i5);
                            iC -= t0.c(childAt2);
                            arrayList.add(childAt2);
                            if (iC <= width) {
                                if (!arrayList.isEmpty()) {
                                    viewGroup3.removeViews(0, arrayList.size());
                                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                        viewGroup2.addView((View) arrayList.get(i6), viewGroup2.getChildCount() - 1);
                                    }
                                }
                            }
                            break;
                        }
                        if (!arrayList.isEmpty()) {
                            viewGroup3.removeViews(0, arrayList.size());
                            while (i6 < arrayList.size()) {
                                viewGroup2.addView((View) arrayList.get(i6), viewGroup2.getChildCount() - 1);
                            }
                        }
                        break;
                    } else {
                        ViewGroup viewGroup4 = t0Var.f19457h;
                        if (viewGroup4 != null && viewGroup4.getVisibility() == 0 && !valueAnimator2.isStarted()) {
                            t0Var.q.cancel();
                            valueAnimator2.start();
                            break;
                        }
                    }
                }
                break;
            case 3:
                t0Var.n.start();
                break;
            case 4:
                t0Var.f19462m.start();
                break;
            case 5:
                t0Var.f19461l.start();
                t0Var.e(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, t0Var.u);
                break;
            default:
                t0Var.i(2);
                break;
        }
    }
}
