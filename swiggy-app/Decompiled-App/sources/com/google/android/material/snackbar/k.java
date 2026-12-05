package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.motion.widget.c0;
import androidx.core.view.m0;
import androidx.core.view.o0;
import androidx.core.view.x0;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c0 f22409h = new c0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f22410a;
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f22414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f22415g;

    public k(Context context, AttributeSet attributeSet) {
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, com.google.android.material.l.SnackbarLayout);
        if (typedArrayObtainStyledAttributes.hasValue(com.google.android.material.l.SnackbarLayout_elevation)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.l.SnackbarLayout_elevation, 0);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.k(this, dimensionPixelSize);
        }
        this.f22411c = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.SnackbarLayout_animationMode, 0);
        this.f22412d = typedArrayObtainStyledAttributes.getFloat(com.google.android.material.l.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
        setBackgroundTintList(com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, com.google.android.material.l.SnackbarLayout_backgroundTint));
        setBackgroundTintMode(com.facebook.appevents.c.L(typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
        this.f22413e = typedArrayObtainStyledAttributes.getFloat(com.google.android.material.l.SnackbarLayout_actionTextColorAlpha, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f22409h);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(com.google.android.material.d.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(u.N(getBackgroundOverlayColorAlpha(), u.y(this, com.google.android.material.b.colorSurface), u.y(this, com.google.android.material.b.colorOnSurface)));
            ColorStateList colorStateList = this.f22414f;
            if (colorStateList != null) {
                gradientDrawable.setTintList(colorStateList);
            }
            WeakHashMap weakHashMap2 = x0.f10008a;
            setBackground(gradientDrawable);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f22413e;
    }

    public int getAnimationMode() {
        return this.f22411c;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f22412d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i iVar = this.b;
        if (iVar != null) {
            ((h) iVar).a();
        }
        WeakHashMap weakHashMap = x0.f10008a;
        m0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i iVar = this.b;
        if (iVar != null) {
            h hVar = (h) iVar;
            if (hVar.f22408a.e()) {
                l.q.post(new g(hVar, 0));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        j jVar = this.f22410a;
        if (jVar != null) {
            l lVar = (l) ((com.google.android.exoplayer2.text.cea.i) jVar).b;
            lVar.f22417c.setOnLayoutChangeListener(null);
            lVar.i();
        }
    }

    public void setAnimationMode(int i2) {
        this.f22411c = i2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f22414f != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f22414f);
            drawable.setTintMode(this.f22415g);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f22414f = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintList(colorStateList);
            drawableMutate.setTintMode(this.f22415g);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f22415g = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintMode(mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    public void setOnAttachStateChangeListener(i iVar) {
        this.b = iVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f22409h);
        super.setOnClickListener(onClickListener);
    }

    public void setOnLayoutChangeListener(j jVar) {
        this.f22410a = jVar;
    }
}
