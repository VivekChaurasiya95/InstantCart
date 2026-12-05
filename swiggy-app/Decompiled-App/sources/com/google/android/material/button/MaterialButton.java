package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.x0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import com.google.android.material.shape.z;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, z {
    public static final int[] q = {R.attr.state_checkable};
    public static final int[] r = {R.attr.state_checked};
    public static final int s = k.Widget_MaterialComponents_Button;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f21965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f21966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f21967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f21968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f21969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f21970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f21972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f21974m;
    public boolean n;
    public boolean o;
    public int p;

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i2) {
        int i3 = s;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f21966e = new LinkedHashSet();
        this.n = false;
        this.o = false;
        Context context2 = getContext();
        TypedArray typedArrayD = com.google.android.material.internal.k.d(context2, attributeSet, l.MaterialButton, i2, i3, new int[0]);
        this.f21974m = typedArrayD.getDimensionPixelSize(l.MaterialButton_iconPadding, 0);
        int i4 = typedArrayD.getInt(l.MaterialButton_iconTintMode, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f21968g = com.facebook.appevents.c.L(i4, mode);
        this.f21969h = com.bumptech.glide.e.m(getContext(), typedArrayD, l.MaterialButton_iconTint);
        this.f21970i = com.bumptech.glide.e.r(getContext(), typedArrayD, l.MaterialButton_icon);
        this.p = typedArrayD.getInteger(l.MaterialButton_iconGravity, 1);
        this.f21971j = typedArrayD.getDimensionPixelSize(l.MaterialButton_iconSize, 0);
        c cVar = new c(this, o.b(context2, attributeSet, i2, i3).a());
        this.f21965d = cVar;
        cVar.f21987c = typedArrayD.getDimensionPixelOffset(l.MaterialButton_android_insetLeft, 0);
        cVar.f21988d = typedArrayD.getDimensionPixelOffset(l.MaterialButton_android_insetRight, 0);
        cVar.f21989e = typedArrayD.getDimensionPixelOffset(l.MaterialButton_android_insetTop, 0);
        cVar.f21990f = typedArrayD.getDimensionPixelOffset(l.MaterialButton_android_insetBottom, 0);
        if (typedArrayD.hasValue(l.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(l.MaterialButton_cornerRadius, -1);
            cVar.f21991g = dimensionPixelSize;
            m mVarE = cVar.b.e();
            mVarE.b(dimensionPixelSize);
            cVar.c(mVarE.a());
            cVar.p = true;
        }
        cVar.f21992h = typedArrayD.getDimensionPixelSize(l.MaterialButton_strokeWidth, 0);
        cVar.f21993i = com.facebook.appevents.c.L(typedArrayD.getInt(l.MaterialButton_backgroundTintMode, -1), mode);
        cVar.f21994j = com.bumptech.glide.e.m(getContext(), typedArrayD, l.MaterialButton_backgroundTint);
        cVar.f21995k = com.bumptech.glide.e.m(getContext(), typedArrayD, l.MaterialButton_strokeColor);
        cVar.f21996l = com.bumptech.glide.e.m(getContext(), typedArrayD, l.MaterialButton_rippleColor);
        cVar.q = typedArrayD.getBoolean(l.MaterialButton_android_checkable, false);
        cVar.s = typedArrayD.getDimensionPixelSize(l.MaterialButton_elevation, 0);
        WeakHashMap weakHashMap = x0.f10008a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(l.MaterialButton_android_background)) {
            cVar.o = true;
            setSupportBackgroundTintList(cVar.f21994j);
            setSupportBackgroundTintMode(cVar.f21993i);
        } else {
            cVar.e();
        }
        setPaddingRelative(paddingStart + cVar.f21987c, paddingTop + cVar.f21989e, paddingEnd + cVar.f21988d, paddingBottom + cVar.f21990f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f21974m);
        c(this.f21970i != null);
    }

    @NonNull
    private String getA11yClassName() {
        c cVar = this.f21965d;
        return ((cVar == null || !cVar.q) ? Button.class : CompoundButton.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    public final boolean a() {
        c cVar = this.f21965d;
        return (cVar == null || cVar.o) ? false : true;
    }

    public final void b() {
        int i2 = this.p;
        if (i2 == 1 || i2 == 2) {
            setCompoundDrawablesRelative(this.f21970i, null, null, null);
            return;
        }
        if (i2 == 3 || i2 == 4) {
            setCompoundDrawablesRelative(null, null, this.f21970i, null);
        } else if (i2 == 16 || i2 == 32) {
            setCompoundDrawablesRelative(null, this.f21970i, null, null);
        }
    }

    public final void c(boolean z) {
        Drawable drawable = this.f21970i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f21970i = drawableMutate;
            drawableMutate.setTintList(this.f21969h);
            PorterDuff.Mode mode = this.f21968g;
            if (mode != null) {
                this.f21970i.setTintMode(mode);
            }
            int intrinsicWidth = this.f21971j;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f21970i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f21971j;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f21970i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f21970i;
            int i2 = this.f21972k;
            int i3 = this.f21973l;
            drawable2.setBounds(i2, i3, intrinsicWidth + i2, intrinsicHeight + i3);
        }
        if (z) {
            b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i4 = this.p;
        if (((i4 == 1 || i4 == 2) && drawable3 != this.f21970i) || (((i4 == 3 || i4 == 4) && drawable5 != this.f21970i) || ((i4 == 16 || i4 == 32) && drawable4 != this.f21970i))) {
            b();
        }
    }

    public final void d(int i2, int i3) {
        if (this.f21970i == null || getLayout() == null) {
            return;
        }
        int i4 = this.p;
        if (i4 != 1 && i4 != 2 && i4 != 3 && i4 != 4) {
            if (i4 == 16 || i4 == 32) {
                this.f21972k = 0;
                if (i4 == 16) {
                    this.f21973l = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.f21971j;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f21970i.getIntrinsicHeight();
                }
                int textHeight = (((((i3 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f21974m) - getPaddingBottom()) / 2;
                if (this.f21973l != textHeight) {
                    this.f21973l = textHeight;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f21973l = 0;
        if (i4 == 1 || i4 == 3) {
            this.f21972k = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.f21971j;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f21970i.getIntrinsicWidth();
        }
        int textWidth = i2 - getTextWidth();
        WeakHashMap weakHashMap = x0.f10008a;
        int paddingEnd = ((((textWidth - getPaddingEnd()) - intrinsicWidth) - this.f21974m) - getPaddingStart()) / 2;
        if ((getLayoutDirection() == 1) != (this.p == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f21972k != paddingEnd) {
            this.f21972k = paddingEnd;
            c(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f21965d.f21991g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f21970i;
    }

    public int getIconGravity() {
        return this.p;
    }

    public int getIconPadding() {
        return this.f21974m;
    }

    public int getIconSize() {
        return this.f21971j;
    }

    public ColorStateList getIconTint() {
        return this.f21969h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f21968g;
    }

    public int getInsetBottom() {
        return this.f21965d.f21990f;
    }

    public int getInsetTop() {
        return this.f21965d.f21989e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f21965d.f21996l;
        }
        return null;
    }

    @Override // com.google.android.material.shape.z
    @NonNull
    public o getShapeAppearanceModel() {
        if (a()) {
            return this.f21965d.b;
        }
        defpackage.e.f("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f21965d.f21995k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f21965d.f21992h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f21965d.f21994j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f21965d.f21993i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.n;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            com.facebook.appevents.internal.e.U(this, this.f21965d.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        c cVar = this.f21965d;
        if (cVar != null && cVar.q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, q);
        }
        if (this.n) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, r);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.n);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        c cVar = this.f21965d;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.q);
        accessibilityNodeInfo.setChecked(this.n);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setChecked(savedState.f21975c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f21975c = this.n;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        d(i2, i3);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        if (!a()) {
            super.setBackgroundColor(i2);
            return;
        }
        c cVar = this.f21965d;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i2);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        LogInstrumentation.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.f21965d;
        cVar.o = true;
        MaterialButton materialButton = cVar.f21986a;
        materialButton.setSupportBackgroundTintList(cVar.f21994j);
        materialButton.setSupportBackgroundTintMode(cVar.f21993i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i2) {
        setBackgroundDrawable(i2 != 0 ? com.bumptech.glide.e.q(getContext(), i2) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (a()) {
            this.f21965d.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        c cVar = this.f21965d;
        if (cVar == null || !cVar.q || !isEnabled() || this.n == z) {
            return;
        }
        this.n = z;
        refreshDrawableState();
        if (this.o) {
            return;
        }
        this.o = true;
        Iterator it = this.f21966e.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a(this, this.n);
        }
        this.o = false;
    }

    public void setCornerRadius(int i2) {
        if (a()) {
            c cVar = this.f21965d;
            if (cVar.p && cVar.f21991g == i2) {
                return;
            }
            cVar.f21991g = i2;
            cVar.p = true;
            m mVarE = cVar.b.e();
            mVarE.b(i2);
            cVar.c(mVarE.a());
        }
    }

    public void setCornerRadiusResource(int i2) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i2));
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        if (a()) {
            this.f21965d.b(false).k(f2);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f21970i != drawable) {
            this.f21970i = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i2) {
        if (this.p != i2) {
            this.p = i2;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i2) {
        if (this.f21974m != i2) {
            this.f21974m = i2;
            setCompoundDrawablePadding(i2);
        }
    }

    public void setIconResource(int i2) {
        setIcon(i2 != 0 ? com.bumptech.glide.e.q(getContext(), i2) : null);
    }

    public void setIconSize(int i2) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("iconSize cannot be less than 0");
        } else if (this.f21971j != i2) {
            this.f21971j = i2;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f21969h != colorStateList) {
            this.f21969h = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f21968g != mode) {
            this.f21968g = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i2) {
        setIconTint(androidx.compose.ui.graphics.b.b(getContext(), i2));
    }

    public void setInsetBottom(int i2) {
        c cVar = this.f21965d;
        cVar.d(cVar.f21989e, i2);
    }

    public void setInsetTop(int i2) {
        c cVar = this.f21965d;
        cVar.d(i2, cVar.f21990f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f21967f = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        a aVar = this.f21967f;
        if (aVar != null) {
            ((com.airbnb.lottie.network.d) aVar).w();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f21965d;
            MaterialButton materialButton = cVar.f21986a;
            if (cVar.f21996l != colorStateList) {
                cVar.f21996l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(com.google.android.material.ripple.a.a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i2) {
        if (a()) {
            setRippleColor(androidx.compose.ui.graphics.b.b(getContext(), i2));
        }
    }

    @Override // com.google.android.material.shape.z
    public void setShapeAppearanceModel(@NonNull o oVar) {
        if (a()) {
            this.f21965d.c(oVar);
        } else {
            defpackage.e.f("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (a()) {
            c cVar = this.f21965d;
            cVar.n = z;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f21965d;
            if (cVar.f21995k != colorStateList) {
                cVar.f21995k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i2) {
        if (a()) {
            setStrokeColor(androidx.compose.ui.graphics.b.b(getContext(), i2));
        }
    }

    public void setStrokeWidth(int i2) {
        if (a()) {
            c cVar = this.f21965d;
            if (cVar.f21992h != i2) {
                cVar.f21992h = i2;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i2) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i2));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.f21965d;
        if (cVar.f21994j != colorStateList) {
            cVar.f21994j = colorStateList;
            if (cVar.b(false) != null) {
                cVar.b(false).setTintList(cVar.f21994j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.f21965d;
        if (cVar.f21993i != mode) {
            cVar.f21993i = mode;
            if (cVar.b(false) == null || cVar.f21993i == null) {
                return;
            }
            cVar.b(false).setTintMode(cVar.f21993i);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.n);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f21975c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.f21975c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f21975c ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.materialButtonStyle);
    }

    public MaterialButton(Context context) {
        this(context, null);
    }
}
