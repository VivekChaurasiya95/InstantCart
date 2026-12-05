package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import androidx.core.content.res.m;
import com.google.android.material.l;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f22270a;
    public final ColorStateList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f22275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f22276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f22277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f22278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f22280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22281m = false;
    public Typeface n;

    public e(Context context, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, l.TextAppearance);
        this.f22279k = typedArrayObtainStyledAttributes.getDimension(l.TextAppearance_android_textSize, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f22270a = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColor);
        com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorHint);
        com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_textColorLink);
        this.f22272d = typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_textStyle, 0);
        this.f22273e = typedArrayObtainStyledAttributes.getInt(l.TextAppearance_android_typeface, 1);
        int i3 = l.TextAppearance_fontFamily;
        i3 = typedArrayObtainStyledAttributes.hasValue(i3) ? i3 : l.TextAppearance_android_fontFamily;
        this.f22280l = typedArrayObtainStyledAttributes.getResourceId(i3, 0);
        this.f22271c = typedArrayObtainStyledAttributes.getString(i3);
        typedArrayObtainStyledAttributes.getBoolean(l.TextAppearance_textAllCaps, false);
        this.b = com.bumptech.glide.e.m(context, typedArrayObtainStyledAttributes, l.TextAppearance_android_shadowColor);
        this.f22274f = typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDx, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f22275g = typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowDy, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f22276h = typedArrayObtainStyledAttributes.getFloat(l.TextAppearance_android_shadowRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i2, l.MaterialTextAppearance);
        this.f22277i = typedArrayObtainStyledAttributes2.hasValue(l.MaterialTextAppearance_android_letterSpacing);
        this.f22278j = typedArrayObtainStyledAttributes2.getFloat(l.MaterialTextAppearance_android_letterSpacing, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.n;
        int i2 = this.f22272d;
        if (typeface == null && (str = this.f22271c) != null) {
            this.n = Typeface.create(str, i2);
        }
        if (this.n == null) {
            int i3 = this.f22273e;
            if (i3 == 1) {
                this.n = Typeface.SANS_SERIF;
            } else if (i3 == 2) {
                this.n = Typeface.SERIF;
            } else if (i3 != 3) {
                this.n = Typeface.DEFAULT;
            } else {
                this.n = Typeface.MONOSPACE;
            }
            this.n = Typeface.create(this.n, i2);
        }
    }

    public final Typeface b(Context context) {
        if (this.f22281m) {
            return this.n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = m.a(context, this.f22280l);
                this.n = typefaceA;
                if (typefaceA != null) {
                    this.n = Typeface.create(typefaceA, this.f22272d);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e2) {
                LogInstrumentation.d("TextAppearance", "Error loading font " + this.f22271c, e2);
            }
        }
        a();
        this.f22281m = true;
        return this.n;
    }

    public final void c(Context context, in.swiggy.android.widget.instamart.grid.di.a aVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i2 = this.f22280l;
        if (i2 == 0) {
            this.f22281m = true;
        }
        if (this.f22281m) {
            aVar.v(this.n, true);
            return;
        }
        try {
            c cVar = new c(this, aVar);
            ThreadLocal threadLocal = m.f9736a;
            if (context.isRestricted()) {
                cVar.h(-4);
            } else {
                m.b(context, i2, new TypedValue(), 0, cVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f22281m = true;
            aVar.u(1);
        } catch (Exception e2) {
            LogInstrumentation.d("TextAppearance", "Error loading font " + this.f22271c, e2);
            this.f22281m = true;
            aVar.u(-3);
        }
    }

    public final boolean d(Context context) throws Exception {
        Typeface typefaceB = null;
        int i2 = this.f22280l;
        if (i2 != 0) {
            ThreadLocal threadLocal = m.f9736a;
            if (!context.isRestricted()) {
                typefaceB = m.b(context, i2, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, in.swiggy.android.widget.instamart.grid.di.a aVar) {
        f(context, textPaint, aVar);
        ColorStateList colorStateList = this.f22270a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.b;
        textPaint.setShadowLayer(this.f22276h, this.f22274f, this.f22275g, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, in.swiggy.android.widget.instamart.grid.di.a aVar) {
        if (d(context)) {
            g(textPaint, b(context));
            return;
        }
        a();
        g(textPaint, this.n);
        c(context, new d(this, textPaint, aVar));
    }

    public final void g(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i2 = (~typeface.getStyle()) & this.f22272d;
        textPaint.setFakeBoldText((i2 & 1) != 0);
        textPaint.setTextSkewX((i2 & 2) != 0 ? -0.25f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        textPaint.setTextSize(this.f22279k);
        if (this.f22277i) {
            textPaint.setLetterSpacing(this.f22278j);
        }
    }
}
