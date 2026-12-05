package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.w;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.x0;
import androidx.recyclerview.widget.v;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.n;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.o;
import com.google.android.material.shape.z;
import com.google.android.material.stateful.ExtendableSavedState;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends n implements com.google.android.material.expandable.a, z, androidx.coordinatorlayout.widget.a {
    public static final int q = k.Widget_Design_FloatingActionButton;
    public ColorStateList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f22121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f22122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f22123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f22124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f22130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f22131m;
    public final androidx.appcompat.widget.z n;
    public final androidx.appcompat.widget.a o;
    public j p;

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i2) {
        Drawable drawable;
        Drawable layerDrawable;
        int i3 = q;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f22199a = getVisibility();
        this.f22130l = new Rect();
        this.f22131m = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = com.google.android.material.internal.k.d(context2, attributeSet, l.FloatingActionButton, i2, i3, new int[0]);
        this.b = com.bumptech.glide.e.m(context2, typedArrayD, l.FloatingActionButton_backgroundTint);
        this.f22121c = com.facebook.appevents.c.L(typedArrayD.getInt(l.FloatingActionButton_backgroundTintMode, -1), null);
        this.f22124f = com.bumptech.glide.e.m(context2, typedArrayD, l.FloatingActionButton_rippleColor);
        this.f22125g = typedArrayD.getInt(l.FloatingActionButton_fabSize, -1);
        this.f22126h = typedArrayD.getDimensionPixelSize(l.FloatingActionButton_fabCustomSize, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(l.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayD.getDimension(l.FloatingActionButton_elevation, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float dimension2 = typedArrayD.getDimension(l.FloatingActionButton_hoveredFocusedTranslationZ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float dimension3 = typedArrayD.getDimension(l.FloatingActionButton_pressedTranslationZ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f22129k = typedArrayD.getBoolean(l.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_fab_min_touch_target);
        int dimensionPixelSize3 = typedArrayD.getDimensionPixelSize(l.FloatingActionButton_maxImageSize, 0);
        this.f22128j = dimensionPixelSize3;
        com.google.android.material.animation.e eVarA = com.google.android.material.animation.e.a(context2, typedArrayD, l.FloatingActionButton_showMotionSpec);
        com.google.android.material.animation.e eVarA2 = com.google.android.material.animation.e.a(context2, typedArrayD, l.FloatingActionButton_hideMotionSpec);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, l.MaterialShape, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(l.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(l.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        o oVarA = o.a(context2, resourceId, resourceId2, o.f22338m).a();
        boolean z = typedArrayD.getBoolean(l.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayD.getBoolean(l.FloatingActionButton_android_enabled, true));
        typedArrayD.recycle();
        androidx.appcompat.widget.z zVar = new androidx.appcompat.widget.z(this);
        this.n = zVar;
        zVar.b(attributeSet, i2);
        androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a();
        aVar.b = false;
        aVar.f631a = 0;
        aVar.f632c = this;
        this.o = aVar;
        getImpl().f(oVarA);
        h impl = getImpl();
        ColorStateList colorStateList = this.b;
        PorterDuff.Mode mode = this.f22121c;
        ColorStateList colorStateList2 = this.f22124f;
        j jVar = (j) impl;
        FloatingActionButton floatingActionButton = jVar.t;
        o oVar = jVar.f22154a;
        oVar.getClass();
        i iVar = new i(oVar);
        jVar.b = iVar;
        iVar.setTintList(colorStateList);
        if (mode != null) {
            jVar.b.setTintMode(mode);
        }
        jVar.b.i(floatingActionButton.getContext());
        if (dimensionPixelSize > 0) {
            Context context3 = floatingActionButton.getContext();
            o oVar2 = jVar.f22154a;
            oVar2.getClass();
            a aVar2 = new a(oVar2);
            int color = context3.getColor(com.google.android.material.c.design_fab_stroke_top_outer_color);
            int color2 = context3.getColor(com.google.android.material.c.design_fab_stroke_top_inner_color);
            int color3 = context3.getColor(com.google.android.material.c.design_fab_stroke_end_inner_color);
            int color4 = context3.getColor(com.google.android.material.c.design_fab_stroke_end_outer_color);
            aVar2.f22140i = color;
            aVar2.f22141j = color2;
            aVar2.f22142k = color3;
            aVar2.f22143l = color4;
            float f2 = dimensionPixelSize;
            if (aVar2.f22139h != f2) {
                aVar2.f22139h = f2;
                aVar2.b.setStrokeWidth(f2 * 1.3333f);
                aVar2.n = true;
                aVar2.invalidateSelf();
            }
            if (colorStateList != null) {
                aVar2.f22144m = colorStateList.getColorForState(aVar2.getState(), aVar2.f22144m);
            }
            aVar2.p = colorStateList;
            aVar2.n = true;
            aVar2.invalidateSelf();
            jVar.f22156d = aVar2;
            a aVar3 = jVar.f22156d;
            aVar3.getClass();
            i iVar2 = jVar.b;
            iVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{aVar3, iVar2});
            drawable = null;
        } else {
            drawable = null;
            jVar.f22156d = null;
            layerDrawable = jVar.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.a.a(colorStateList2), layerDrawable, drawable);
        jVar.f22155c = rippleDrawable;
        jVar.f22157e = rippleDrawable;
        getImpl().f22163k = dimensionPixelSize2;
        h impl2 = getImpl();
        if (impl2.f22160h != dimension) {
            impl2.f22160h = dimension;
            impl2.d(dimension, impl2.f22161i, impl2.f22162j);
        }
        h impl3 = getImpl();
        if (impl3.f22161i != dimension2) {
            impl3.f22161i = dimension2;
            impl3.d(impl3.f22160h, dimension2, impl3.f22162j);
        }
        h impl4 = getImpl();
        if (impl4.f22162j != dimension3) {
            impl4.f22162j = dimension3;
            impl4.d(impl4.f22160h, impl4.f22161i, dimension3);
        }
        h impl5 = getImpl();
        if (impl5.r != dimensionPixelSize3) {
            impl5.r = dimensionPixelSize3;
            float f3 = impl5.q;
            impl5.q = f3;
            Matrix matrix = impl5.y;
            impl5.a(f3, matrix);
            impl5.t.setImageMatrix(matrix);
        }
        getImpl().o = eVarA;
        getImpl().p = eVarA2;
        getImpl().f22158f = z;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private h getImpl() {
        if (this.p == null) {
            this.p = new j(this, new com.google.android.exoplayer2.text.cea.i(this, 6));
        }
        return this.p;
    }

    public final int c(int i2) {
        int i3 = this.f22126h;
        if (i3 != 0) {
            return i3;
        }
        Resources resources = getResources();
        if (i2 != -1) {
            return i2 != 1 ? resources.getDimensionPixelSize(com.google.android.material.d.design_fab_size_normal) : resources.getDimensionPixelSize(com.google.android.material.d.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? c(1) : c(0);
    }

    public final void d() {
        h impl = getImpl();
        FloatingActionButton floatingActionButton = impl.t;
        int visibility = floatingActionButton.getVisibility();
        int i2 = impl.s;
        int i3 = 1;
        if (visibility == 0) {
            if (i2 == 1) {
                return;
            }
        } else if (i2 != 2) {
            return;
        }
        Animator animator = impl.n;
        if (animator != null) {
            animator.cancel();
        }
        FloatingActionButton floatingActionButton2 = impl.t;
        WeakHashMap weakHashMap = x0.f10008a;
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(4, false);
            return;
        }
        com.google.android.material.animation.e eVar = impl.p;
        if (eVar == null) {
            if (impl.f22165m == null) {
                impl.f22165m = com.google.android.material.animation.e.b(floatingActionButton.getContext(), com.google.android.material.a.design_fab_hide_motion_spec);
            }
            eVar = impl.f22165m;
            eVar.getClass();
        }
        AnimatorSet animatorSetB = impl.b(eVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        animatorSetB.addListener(new v(impl, i3));
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        h impl = getImpl();
        getDrawableState();
        impl.getClass();
    }

    public final void e() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f22122d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f22123e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(w.c(colorForState, mode));
    }

    public final void f() {
        h impl = getImpl();
        FloatingActionButton floatingActionButton = impl.t;
        Matrix matrix = impl.y;
        FloatingActionButton floatingActionButton2 = impl.t;
        int visibility = floatingActionButton.getVisibility();
        int i2 = impl.s;
        if (visibility != 0) {
            if (i2 == 2) {
                return;
            }
        } else if (i2 != 1) {
            return;
        }
        Animator animator = impl.n;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = x0.f10008a;
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(0, false);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.q = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            floatingActionButton.setScaleY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            floatingActionButton.setScaleX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            impl.q = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            impl.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, matrix);
            floatingActionButton2.setImageMatrix(matrix);
        }
        com.google.android.material.animation.e eVar = impl.o;
        if (eVar == null) {
            if (impl.f22164l == null) {
                impl.f22164l = com.google.android.material.animation.e.b(floatingActionButton.getContext(), com.google.android.material.a.design_fab_show_motion_spec);
            }
            eVar = impl.f22164l;
            eVar.getClass();
        }
        AnimatorSet animatorSetB = impl.b(eVar, 1.0f, 1.0f, 1.0f);
        animatorSetB.addListener(new androidx.appcompat.widget.c(impl, 4));
        animatorSetB.start();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f22121c;
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NonNull
    public androidx.coordinatorlayout.widget.b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return ((j) getImpl()).t.getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f22161i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f22162j;
    }

    public Drawable getContentBackground() {
        return getImpl().f22157e;
    }

    public int getCustomSize() {
        return this.f22126h;
    }

    public int getExpandedComponentIdHint() {
        return this.o.f631a;
    }

    public com.google.android.material.animation.e getHideMotionSpec() {
        return getImpl().p;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f22124f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f22124f;
    }

    @Override // com.google.android.material.shape.z
    @NonNull
    public o getShapeAppearanceModel() {
        o oVar = getImpl().f22154a;
        oVar.getClass();
        return oVar;
    }

    public com.google.android.material.animation.e getShowMotionSpec() {
        return getImpl().o;
    }

    public int getSize() {
        return this.f22125g;
    }

    public int getSizeDimension() {
        return c(this.f22125g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f22122d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f22123e;
    }

    public boolean getUseCompatPadding() {
        return this.f22129k;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().getClass();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h impl = getImpl();
        i iVar = impl.b;
        if (iVar != null) {
            com.facebook.appevents.internal.e.U(impl.t, iVar);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().t.getViewTreeObserver();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        int sizeDimension = getSizeDimension();
        this.f22127i = (sizeDimension - this.f22128j) / 2;
        getImpl().g();
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(sizeDimension, size);
        } else if (mode == 0) {
            size = sizeDimension;
        } else if (mode != 1073741824) {
            kotlinx.io.a.w();
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode2 == Integer.MIN_VALUE) {
            sizeDimension = Math.min(sizeDimension, size2);
        } else if (mode2 != 0) {
            if (mode2 != 1073741824) {
                kotlinx.io.a.w();
                return;
            }
            sizeDimension = size2;
        }
        int iMin = Math.min(size, sizeDimension);
        Rect rect = this.f22130l;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.f10073a);
        Object obj = extendableSavedState.f22430c.get("expandableWidgetHelper");
        obj.getClass();
        Bundle bundle = (Bundle) obj;
        androidx.appcompat.widget.a aVar = this.o;
        aVar.getClass();
        aVar.b = bundle.getBoolean("expanded", false);
        aVar.f631a = bundle.getInt("expandedComponentIdHint", 0);
        if (aVar.b) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) aVar.f632c;
            ViewParent parent = floatingActionButton.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).g(floatingActionButton);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        androidx.appcompat.widget.a aVar = this.o;
        aVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", aVar.b);
        bundle.putInt("expandedComponentIdHint", aVar.f631a);
        extendableSavedState.f22430c.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            WeakHashMap weakHashMap = x0.f10008a;
            if (isLaidOut()) {
                int width = getWidth();
                int height = getHeight();
                Rect rect = this.f22131m;
                rect.set(0, 0, width, height);
                int i2 = rect.left;
                Rect rect2 = this.f22130l;
                rect.left = i2 + rect2.left;
                rect.top += rect2.top;
                rect.right -= rect2.right;
                rect.bottom -= rect2.bottom;
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        LogInstrumentation.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        LogInstrumentation.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        LogInstrumentation.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.b != colorStateList) {
            this.b = colorStateList;
            h impl = getImpl();
            i iVar = impl.b;
            if (iVar != null) {
                iVar.setTintList(colorStateList);
            }
            a aVar = impl.f22156d;
            if (aVar != null) {
                if (colorStateList != null) {
                    aVar.f22144m = colorStateList.getColorForState(aVar.getState(), aVar.f22144m);
                }
                aVar.p = colorStateList;
                aVar.n = true;
                aVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f22121c != mode) {
            this.f22121c = mode;
            i iVar = getImpl().b;
            if (iVar != null) {
                iVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f2) {
        h impl = getImpl();
        if (impl.f22160h != f2) {
            impl.f22160h = f2;
            impl.d(f2, impl.f22161i, impl.f22162j);
        }
    }

    public void setCompatElevationResource(int i2) {
        setCompatElevation(getResources().getDimension(i2));
    }

    public void setCompatHoveredFocusedTranslationZ(float f2) {
        h impl = getImpl();
        if (impl.f22161i != f2) {
            impl.f22161i = f2;
            impl.d(impl.f22160h, f2, impl.f22162j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i2) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i2));
    }

    public void setCompatPressedTranslationZ(float f2) {
        h impl = getImpl();
        if (impl.f22162j != f2) {
            impl.f22162j = f2;
            impl.d(impl.f22160h, impl.f22161i, f2);
        }
    }

    public void setCompatPressedTranslationZResource(int i2) {
        setCompatPressedTranslationZ(getResources().getDimension(i2));
    }

    public void setCustomSize(int i2) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("Custom size must be non-negative");
        } else if (i2 != this.f22126h) {
            this.f22126h = i2;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        i iVar = getImpl().b;
        if (iVar != null) {
            iVar.k(f2);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().f22158f) {
            getImpl().f22158f = z;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i2) {
        this.o.f631a = i2;
    }

    public void setHideMotionSpec(com.google.android.material.animation.e eVar) {
        getImpl().p = eVar;
    }

    public void setHideMotionSpecResource(int i2) {
        setHideMotionSpec(com.google.android.material.animation.e.b(getContext(), i2));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            h impl = getImpl();
            float f2 = impl.q;
            impl.q = f2;
            Matrix matrix = impl.y;
            impl.a(f2, matrix);
            impl.t.setImageMatrix(matrix);
            if (this.f22122d != null) {
                e();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        this.n.c(i2);
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f22124f != colorStateList) {
            this.f22124f = colorStateList;
            h impl = getImpl();
            ColorStateList colorStateList2 = this.f22124f;
            RippleDrawable rippleDrawable = ((j) impl).f22155c;
            if (rippleDrawable != null) {
                rippleDrawable.setColor(com.google.android.material.ripple.a.a(colorStateList2));
            } else if (rippleDrawable != null) {
                rippleDrawable.setTintList(com.google.android.material.ripple.a.a(colorStateList2));
            }
        }
    }

    @Override // android.view.View
    public void setScaleX(float f2) {
        super.setScaleX(f2);
        getImpl().getClass();
    }

    @Override // android.view.View
    public void setScaleY(float f2) {
        super.setScaleY(f2);
        getImpl().getClass();
    }

    public void setShadowPaddingEnabled(boolean z) {
        h impl = getImpl();
        impl.f22159g = z;
        impl.g();
    }

    @Override // com.google.android.material.shape.z
    public void setShapeAppearanceModel(@NonNull o oVar) {
        getImpl().f(oVar);
    }

    public void setShowMotionSpec(com.google.android.material.animation.e eVar) {
        getImpl().o = eVar;
    }

    public void setShowMotionSpecResource(int i2) {
        setShowMotionSpec(com.google.android.material.animation.e.b(getContext(), i2));
    }

    public void setSize(int i2) {
        this.f22126h = 0;
        if (i2 != this.f22125g) {
            this.f22125g = i2;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f22122d != colorStateList) {
            this.f22122d = colorStateList;
            e();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f22123e != mode) {
            this.f22123e = mode;
            e();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f2) {
        super.setTranslationX(f2);
        getImpl().e();
    }

    @Override // android.view.View
    public void setTranslationY(float f2) {
        super.setTranslationY(f2);
        getImpl().e();
    }

    @Override // android.view.View
    public void setTranslationZ(float f2) {
        super.setTranslationZ(f2);
        getImpl().e();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f22129k != z) {
            this.f22129k = z;
            ((j) getImpl()).g();
        }
    }

    @Override // com.google.android.material.internal.n, android.widget.ImageView, android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends androidx.coordinatorlayout.widget.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f22132a;
        public final boolean b;

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.FloatingActionButton_Behavior_Layout);
            this.b = typedArrayObtainStyledAttributes.getBoolean(l.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean a(Rect rect, View view) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f22130l;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void c(androidx.coordinatorlayout.widget.e eVar) {
            if (eVar.f9573h == 0) {
                eVar.f9573h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                s(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof androidx.coordinatorlayout.widget.e ? ((androidx.coordinatorlayout.widget.e) layoutParams).f9567a instanceof BottomSheetBehavior : false) {
                    t(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListI = coordinatorLayout.i(floatingActionButton);
            int size = arrayListI.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayListI.get(i4);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof androidx.coordinatorlayout.widget.e ? ((androidx.coordinatorlayout.widget.e) layoutParams).f9567a instanceof BottomSheetBehavior : false) && t(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (s(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.r(floatingActionButton, i2);
            Rect rect = floatingActionButton.f22130l;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                androidx.coordinatorlayout.widget.e eVar = (androidx.coordinatorlayout.widget.e) floatingActionButton.getLayoutParams();
                int i5 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) eVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) eVar).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) {
                    i3 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) eVar).topMargin) {
                    i3 = -rect.top;
                }
                if (i3 != 0) {
                    WeakHashMap weakHashMap = x0.f10008a;
                    floatingActionButton.offsetTopAndBottom(i3);
                }
                if (i5 != 0) {
                    WeakHashMap weakHashMap2 = x0.f10008a;
                    floatingActionButton.offsetLeftAndRight(i5);
                }
            }
            return true;
        }

        public final boolean s(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            androidx.coordinatorlayout.widget.e eVar = (androidx.coordinatorlayout.widget.e) floatingActionButton.getLayoutParams();
            if (!this.b || eVar.f9571f != appBarLayout.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (this.f22132a == null) {
                this.f22132a = new Rect();
            }
            Rect rect = this.f22132a;
            ThreadLocal threadLocal = com.google.android.material.internal.b.f22185a;
            rect.set(0, 0, appBarLayout.getWidth(), appBarLayout.getHeight());
            com.google.android.material.internal.b.b(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.d();
                return true;
            }
            floatingActionButton.f();
            return true;
        }

        public final boolean t(View view, FloatingActionButton floatingActionButton) {
            androidx.coordinatorlayout.widget.e eVar = (androidx.coordinatorlayout.widget.e) floatingActionButton.getLayoutParams();
            if (!this.b || eVar.f9571f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((androidx.coordinatorlayout.widget.e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.d();
                return true;
            }
            floatingActionButton.f();
            return true;
        }

        public BaseBehavior() {
            this.b = true;
        }
    }

    public void setRippleColor(int i2) {
        setRippleColor(ColorStateList.valueOf(i2));
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.floatingActionButtonStyle);
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }
}
