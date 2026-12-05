package in.swiggy.android.mvvm.bindingadapters;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import in.swiggy.android.commonapp.h;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f57529a = {0.3f, 0.2f};
    public static final ArgbEvaluator b = new ArgbEvaluator();

    public static final int a(float f2, int i2) {
        float f3 = (1.0f - f2) * 255.0f;
        return Color.argb(255, r.d((int) ((Color.red(i2) * f2) + f3), 0, 255), r.d((int) ((Color.green(i2) * f2) + f3), 0, 255), r.d((int) ((Color.blue(i2) * f2) + f3), 0, 255));
    }

    public static final GradientDrawable b(int i2, float[] fArr) {
        int[] iArr = new int[fArr.length + 1];
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = Color.argb((int) (255.0f * fArr[i3]), Color.red(i2), Color.green(i2), Color.blue(i2));
        }
        iArr[fArr.length] = -1;
        return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
    }

    public static final void c(View view, int i2, boolean z, boolean z2, boolean z3) {
        view.getClass();
        Object tag = view.getTag(h.appbar_overlay_animator_tag);
        ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (i2 == 0) {
            Object tag2 = view.getTag(h.appbar_original_bg_tag);
            Drawable drawable = tag2 instanceof Drawable ? (Drawable) tag2 : null;
            if (drawable != null) {
                view.setBackground(drawable);
            } else {
                view.setBackground(null);
            }
            view.setTag(h.appbar_original_bg_tag, null);
            view.setTag(h.appbar_overlay_color_tag, null);
            view.setTag(h.appbar_overlay_animator_tag, null);
            return;
        }
        if (view.getTag(h.appbar_original_bg_tag) == null && view.getBackground() != null) {
            view.setTag(h.appbar_original_bg_tag, view.getBackground());
        }
        if (z2) {
            view.setBackgroundColor(z3 ? a(0.3f, i2) : in.swiggy.android.widget.grid.rxcards.view.di.b.Z("#F4F9FF", -1));
            view.setTag(h.appbar_overlay_color_tag, null);
            return;
        }
        int iA = a(0.2f, i2);
        Object tag3 = view.getTag(h.appbar_overlay_color_tag);
        Integer num = tag3 instanceof Integer ? (Integer) tag3 : null;
        if (!z || num == null || num.intValue() == iA) {
            view.setBackgroundColor(iA);
        } else {
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(num.intValue(), iA);
            valueAnimatorOfArgb.setDuration(200L);
            valueAnimatorOfArgb.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 13));
            valueAnimatorOfArgb.start();
            view.setTag(h.appbar_overlay_animator_tag, valueAnimatorOfArgb);
        }
        view.setTag(h.appbar_overlay_color_tag, Integer.valueOf(iA));
    }

    public static final void d(DlsIcon dlsIcon, Icon icon) {
        dlsIcon.getClass();
        if (icon != null) {
            dlsIcon.setIcon(icon);
        }
    }

    public static final void e(View view, Integer num) {
        view.getClass();
        view.setBackgroundColor(num.intValue());
    }

    public static final void f(View view, int i2, boolean z, boolean z2, boolean z3) {
        view.getClass();
        Object tag = view.getTag(h.search_bar_solid_animator_tag);
        ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (i2 == 0) {
            view.setBackground(null);
            view.setTag(h.search_bar_solid_color_tag, null);
            view.setTag(h.search_bar_solid_animator_tag, null);
            return;
        }
        if (z2) {
            int iA = z3 ? a(0.3f, i2) : in.swiggy.android.widget.grid.rxcards.view.di.b.Z("#F4F9FF", -1);
            view.setBackgroundColor(iA);
            view.setTag(h.search_bar_solid_color_tag, Integer.valueOf(iA));
            return;
        }
        int iA2 = a(0.15f, i2);
        Object tag2 = view.getTag(h.search_bar_solid_color_tag);
        Integer num = tag2 instanceof Integer ? (Integer) tag2 : null;
        if (!z || num == null || num.intValue() == iA2) {
            view.setBackgroundColor(iA2);
        } else {
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(num.intValue(), iA2);
            valueAnimatorOfArgb.setDuration(200L);
            valueAnimatorOfArgb.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 12));
            valueAnimatorOfArgb.start();
            view.setTag(h.search_bar_solid_animator_tag, valueAnimatorOfArgb);
        }
        view.setTag(h.search_bar_solid_color_tag, Integer.valueOf(iA2));
    }
}
