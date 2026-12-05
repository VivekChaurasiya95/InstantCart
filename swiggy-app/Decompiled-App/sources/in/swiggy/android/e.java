package in.swiggy.android;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.animation.Animation;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutCompat f47591a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Drawable f47592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Drawable f47594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f47595f;

    public e(LinearLayoutCompat linearLayoutCompat, View view, Drawable drawable, String str, Drawable drawable2, String str2) {
        this.f47591a = linearLayoutCompat;
        this.b = view;
        this.f47592c = drawable;
        this.f47593d = str;
        this.f47594e = drawable2;
        this.f47595f = str2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        final int i2 = 0;
        final Drawable drawable = this.f47592c;
        final View view = this.b;
        final String str = this.f47593d;
        view.postOnAnimationDelayed(new Runnable() { // from class: in.swiggy.android.c
            @Override // java.lang.Runnable
            public final void run() {
                Drawable drawableFindDrawableByLayerId;
                Drawable drawableFindDrawableByLayerId2;
                int i3 = i2;
                String str2 = str;
                final View view2 = view;
                Drawable drawable2 = drawable;
                final int i4 = 0;
                switch (i3) {
                    case 0:
                        try {
                            if ((drawable2 instanceof LayerDrawable) && (drawableFindDrawableByLayerId = ((LayerDrawable) drawable2).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_overlay)) != null && (drawableFindDrawableByLayerId instanceof GradientDrawable)) {
                                final GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setShape(0);
                                gradientDrawable.setColor(0);
                                gradientDrawable.setCornerRadius(view2.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                                gradientDrawable.setStroke(4, Color.parseColor(str2));
                                ((LayerDrawable) drawable2).setDrawableByLayerId(in.swiggy.android.filters.f.highlight_overlay, gradientDrawable);
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255, 0);
                                valueAnimatorOfInt.setDuration(1000L);
                                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.d
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        int i5 = i4;
                                        View view3 = view2;
                                        GradientDrawable gradientDrawable2 = gradientDrawable;
                                        Object objF = com.appsflyer.internal.k.f(valueAnimator);
                                        switch (i5) {
                                            case 0:
                                                gradientDrawable2.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                            default:
                                                gradientDrawable2.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                        }
                                    }
                                });
                                valueAnimatorOfInt.start();
                                break;
                            }
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l("BindingAdaptersKt", e2);
                            return;
                        }
                        break;
                    default:
                        try {
                            if ((drawable2 instanceof LayerDrawable) && (drawableFindDrawableByLayerId2 = ((LayerDrawable) drawable2).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_shadow)) != null && (drawableFindDrawableByLayerId2 instanceof GradientDrawable)) {
                                final GradientDrawable gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setShape(0);
                                gradientDrawable2.setColor(0);
                                gradientDrawable2.setCornerRadius(view2.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                                gradientDrawable2.setStroke(16, Color.parseColor(str2));
                                ((LayerDrawable) drawable2).setDrawableByLayerId(in.swiggy.android.filters.f.highlight_shadow, gradientDrawable2);
                                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 255, 0);
                                valueAnimatorOfInt2.setDuration(1000L);
                                final int i5 = 1;
                                valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.d
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        int i6 = i5;
                                        View view3 = view2;
                                        GradientDrawable gradientDrawable3 = gradientDrawable2;
                                        Object objF = com.appsflyer.internal.k.f(valueAnimator);
                                        switch (i6) {
                                            case 0:
                                                gradientDrawable3.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                            default:
                                                gradientDrawable3.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                        }
                                    }
                                });
                                valueAnimatorOfInt2.start();
                                break;
                            }
                        } catch (Exception e3) {
                            in.swiggy.android.commons.utils.w.l("BindingAdaptersKt", e3);
                        }
                        break;
                }
            }
        }, 0L);
        final int i3 = 1;
        final Drawable drawable2 = this.f47594e;
        final String str2 = this.f47595f;
        view.postOnAnimationDelayed(new Runnable() { // from class: in.swiggy.android.c
            @Override // java.lang.Runnable
            public final void run() {
                Drawable drawableFindDrawableByLayerId;
                Drawable drawableFindDrawableByLayerId2;
                int i4 = i3;
                String str3 = str2;
                final View view2 = view;
                Drawable drawable3 = drawable2;
                final int i5 = 0;
                switch (i4) {
                    case 0:
                        try {
                            if ((drawable3 instanceof LayerDrawable) && (drawableFindDrawableByLayerId = ((LayerDrawable) drawable3).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_overlay)) != null && (drawableFindDrawableByLayerId instanceof GradientDrawable)) {
                                final GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setShape(0);
                                gradientDrawable.setColor(0);
                                gradientDrawable.setCornerRadius(view2.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                                gradientDrawable.setStroke(4, Color.parseColor(str3));
                                ((LayerDrawable) drawable3).setDrawableByLayerId(in.swiggy.android.filters.f.highlight_overlay, gradientDrawable);
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255, 0);
                                valueAnimatorOfInt.setDuration(1000L);
                                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.d
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        int i6 = i5;
                                        View view3 = view2;
                                        GradientDrawable gradientDrawable3 = gradientDrawable;
                                        Object objF = com.appsflyer.internal.k.f(valueAnimator);
                                        switch (i6) {
                                            case 0:
                                                gradientDrawable3.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                            default:
                                                gradientDrawable3.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                        }
                                    }
                                });
                                valueAnimatorOfInt.start();
                                break;
                            }
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l("BindingAdaptersKt", e2);
                            return;
                        }
                        break;
                    default:
                        try {
                            if ((drawable3 instanceof LayerDrawable) && (drawableFindDrawableByLayerId2 = ((LayerDrawable) drawable3).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_shadow)) != null && (drawableFindDrawableByLayerId2 instanceof GradientDrawable)) {
                                final GradientDrawable gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setShape(0);
                                gradientDrawable2.setColor(0);
                                gradientDrawable2.setCornerRadius(view2.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                                gradientDrawable2.setStroke(16, Color.parseColor(str3));
                                ((LayerDrawable) drawable3).setDrawableByLayerId(in.swiggy.android.filters.f.highlight_shadow, gradientDrawable2);
                                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 255, 0);
                                valueAnimatorOfInt2.setDuration(1000L);
                                final int i6 = 1;
                                valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.d
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        int i7 = i6;
                                        View view3 = view2;
                                        GradientDrawable gradientDrawable3 = gradientDrawable2;
                                        Object objF = com.appsflyer.internal.k.f(valueAnimator);
                                        switch (i7) {
                                            case 0:
                                                gradientDrawable3.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                            default:
                                                gradientDrawable3.setAlpha(((Integer) objF).intValue());
                                                view3.invalidate();
                                                break;
                                        }
                                    }
                                });
                                valueAnimatorOfInt2.start();
                                break;
                            }
                        } catch (Exception e3) {
                            in.swiggy.android.commons.utils.w.l("BindingAdaptersKt", e3);
                        }
                        break;
                }
            }
        }, 1300L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
        this.f47591a.setVisibility(0);
    }
}
