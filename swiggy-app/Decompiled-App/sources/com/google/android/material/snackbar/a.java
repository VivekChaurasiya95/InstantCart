package com.google.android.material.snackbar;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22402a;
    public final /* synthetic */ l b;

    public /* synthetic */ a(l lVar, int i2) {
        this.f22402a = i2;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i2 = this.f22402a;
        l lVar = this.b;
        int i3 = 1;
        int i4 = 2;
        switch (i2) {
            case 0:
                k kVar = lVar.f22417c;
                if (kVar != null) {
                    byte b = 0;
                    if (kVar.getParent() != null) {
                        kVar.setVisibility(0);
                    }
                    if (kVar.getAnimationMode() != 1) {
                        int height = kVar.getHeight();
                        ViewGroup.LayoutParams layoutParams = kVar.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        kVar.setTranslationY(height);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height, 0);
                        valueAnimator.setInterpolator(com.google.android.material.animation.a.b);
                        valueAnimator.setDuration(250L);
                        valueAnimator.addListener(new b(lVar, i4));
                        valueAnimator.addUpdateListener(new c(lVar, height));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(com.google.android.material.animation.a.f21828a);
                        valueAnimatorOfFloat.addUpdateListener(new c(lVar, b, b));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(com.google.android.material.animation.a.f21830d);
                        valueAnimatorOfFloat2.addUpdateListener(new c(lVar, i3, b));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(150L);
                        animatorSet.addListener(new b(lVar, b));
                        animatorSet.start();
                    }
                    break;
                }
                break;
            default:
                k kVar2 = lVar.f22417c;
                if (kVar2 != null && (context = lVar.b) != null) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                    int i5 = displayMetrics.heightPixels;
                    int[] iArr = new int[2];
                    kVar2.getLocationOnScreen(iArr);
                    int height2 = (i5 - (kVar2.getHeight() + iArr[1])) + ((int) kVar2.getTranslationY());
                    if (height2 < lVar.f22427m) {
                        ViewGroup.LayoutParams layoutParams2 = kVar2.getLayoutParams();
                        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
                            LogInstrumentation.w(l.s, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        } else {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                            marginLayoutParams.bottomMargin = (lVar.f22427m - height2) + marginLayoutParams.bottomMargin;
                            kVar2.requestLayout();
                        }
                        break;
                    }
                }
                break;
        }
    }
}
