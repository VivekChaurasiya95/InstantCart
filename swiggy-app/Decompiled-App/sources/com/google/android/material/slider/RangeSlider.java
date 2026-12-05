package com.google.android.material.slider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.core.view.x0;
import com.google.android.material.internal.k;
import com.google.android.material.l;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class RangeSlider extends c {
    public int A0;
    public float p0;

    public RangeSlider(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        int[] iArr = l.RangeSlider;
        int i3 = c.c0;
        k.a(context, attributeSet, i2, i3);
        k.b(context, attributeSet, iArr, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
        if (typedArrayObtainStyledAttributes.hasValue(l.RangeSlider_values)) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(typedArrayObtainStyledAttributes.getResourceId(l.RangeSlider_values, 0));
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < typedArrayObtainTypedArray.length(); i4++) {
                arrayList.add(Float.valueOf(typedArrayObtainTypedArray.getFloat(i4, -1.0f)));
            }
            setValues(arrayList);
        }
        this.p0 = typedArrayObtainStyledAttributes.getDimension(l.RangeSlider_minSeparation, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public int getActiveThumbIndex() {
        return this.H;
    }

    public int getFocusedThumbIndex() {
        return this.I;
    }

    public int getHaloRadius() {
        return this.z;
    }

    @NonNull
    public ColorStateList getHaloTintList() {
        return this.P;
    }

    public int getLabelBehavior() {
        return this.u;
    }

    @Override // com.google.android.material.slider.c
    public float getMinSeparation() {
        return this.p0;
    }

    public float getStepSize() {
        return this.J;
    }

    public float getThumbElevation() {
        return this.U.f22313a.f22312m;
    }

    public int getThumbRadius() {
        return this.y;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.U.f22313a.f22303d;
    }

    public float getThumbStrokeWidth() {
        return this.U.f22313a.f22309j;
    }

    @NonNull
    public ColorStateList getThumbTintList() {
        return this.U.f22313a.f22302c;
    }

    @NonNull
    public ColorStateList getTickActiveTintList() {
        return this.Q;
    }

    @NonNull
    public ColorStateList getTickInactiveTintList() {
        return this.R;
    }

    @NonNull
    public ColorStateList getTickTintList() {
        if (this.R.equals(this.Q)) {
            return this.Q;
        }
        defpackage.e.f("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
        return null;
    }

    @NonNull
    public ColorStateList getTrackActiveTintList() {
        return this.S;
    }

    public int getTrackHeight() {
        return this.v;
    }

    @NonNull
    public ColorStateList getTrackInactiveTintList() {
        return this.T;
    }

    public int getTrackSidePadding() {
        return this.w;
    }

    @NonNull
    public ColorStateList getTrackTintList() {
        if (this.T.equals(this.S)) {
            return this.S;
        }
        defpackage.e.f("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
        return null;
    }

    public int getTrackWidth() {
        return this.M;
    }

    public float getValueFrom() {
        return this.E;
    }

    public float getValueTo() {
        return this.F;
    }

    @Override // com.google.android.material.slider.c
    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.G);
    }

    @Override // com.google.android.material.slider.c, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        RangeSliderState rangeSliderState = (RangeSliderState) parcelable;
        super.onRestoreInstanceState(rangeSliderState.getSuperState());
        this.p0 = rangeSliderState.f22385a;
        int i2 = rangeSliderState.b;
        this.A0 = i2;
        setSeparationUnit(i2);
    }

    @Override // com.google.android.material.slider.c, android.view.View
    public final Parcelable onSaveInstanceState() {
        RangeSliderState rangeSliderState = new RangeSliderState(super.onSaveInstanceState());
        rangeSliderState.f22385a = this.p0;
        rangeSliderState.b = this.A0;
        return rangeSliderState;
    }

    @Override // com.google.android.material.slider.c, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setFocusedThumbIndex(int i2) {
        if (i2 < 0 || i2 >= this.G.size()) {
            com.google.gson.internal.c.t("index out of range");
            return;
        }
        this.I = i2;
        this.f22391g.n(i2);
        postInvalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setHaloRadius(int i2) {
        if (i2 == this.z) {
            return;
        }
        this.z = i2;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.z);
        } else {
            postInvalidate();
        }
    }

    public void setHaloRadiusResource(int i2) {
        setHaloRadius(getResources().getDimensionPixelSize(i2));
    }

    @Override // com.google.android.material.slider.c
    public void setHaloTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.P)) {
            return;
        }
        this.P = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        int iF = f(colorStateList);
        Paint paint = this.f22388d;
        paint.setColor(iF);
        paint.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i2) {
        if (this.u != i2) {
            this.u = i2;
            requestLayout();
        }
    }

    public /* bridge */ /* synthetic */ void setLabelFormatter(d dVar) {
    }

    public void setMinSeparation(float f2) {
        this.p0 = f2;
        this.A0 = 0;
        setSeparationUnit(0);
    }

    public void setMinSeparationValue(float f2) {
        this.p0 = f2;
        this.A0 = 1;
        setSeparationUnit(1);
    }

    public void setStepSize(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            String string = Float.toString(f2);
            String string2 = Float.toString(this.E);
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.v(w.w("The stepSize(", string, ") must be 0, or a factor of the valueFrom(", string2, ")-valueTo("), Float.toString(this.F), ") range"));
            return;
        }
        if (this.J != f2) {
            this.J = f2;
            this.O = true;
            postInvalidate();
        }
    }

    @Override // com.google.android.material.slider.c
    public void setThumbElevation(float f2) {
        this.U.k(f2);
    }

    public void setThumbElevationResource(int i2) {
        setThumbElevation(getResources().getDimension(i2));
    }

    @Override // com.google.android.material.slider.c
    public void setThumbRadius(int i2) {
        if (i2 == this.y) {
            return;
        }
        this.y = i2;
        this.w = this.r + Math.max(i2 - this.s, 0);
        WeakHashMap weakHashMap = x0.f10008a;
        if (isLaidOut()) {
            this.M = Math.max(getWidth() - (this.w * 2), 0);
            i();
        }
        m mVar = new m();
        mVar.c(this.y);
        o oVarA = mVar.a();
        i iVar = this.U;
        iVar.setShapeAppearanceModel(oVarA);
        int i3 = this.y * 2;
        iVar.setBounds(0, 0, i3, i3);
        postInvalidate();
    }

    public void setThumbRadiusResource(int i2) {
        setThumbRadius(getResources().getDimensionPixelSize(i2));
    }

    @Override // com.google.android.material.slider.c
    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.U.q(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i2) {
        if (i2 != 0) {
            setThumbStrokeColor(androidx.compose.ui.graphics.b.b(getContext(), i2));
        }
    }

    @Override // com.google.android.material.slider.c
    public void setThumbStrokeWidth(float f2) {
        i iVar = this.U;
        iVar.f22313a.f22309j = f2;
        iVar.invalidateSelf();
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i2) {
        if (i2 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i2));
        }
    }

    public void setThumbTintList(@NonNull ColorStateList colorStateList) {
        i iVar = this.U;
        if (colorStateList.equals(iVar.f22313a.f22302c)) {
            return;
        }
        iVar.l(colorStateList);
        invalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setTickActiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.Q)) {
            return;
        }
        this.Q = colorStateList;
        this.f22390f.setColor(f(colorStateList));
        invalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setTickInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.R)) {
            return;
        }
        this.R = colorStateList;
        this.f22389e.setColor(f(colorStateList));
        invalidate();
    }

    public void setTickTintList(@NonNull ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.L != z) {
            this.L = z;
            postInvalidate();
        }
    }

    @Override // com.google.android.material.slider.c
    public void setTrackActiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.S)) {
            return;
        }
        this.S = colorStateList;
        this.b.setColor(f(colorStateList));
        invalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setTrackHeight(int i2) {
        if (this.v != i2) {
            this.v = i2;
            this.f22386a.setStrokeWidth(i2);
            this.b.setStrokeWidth(this.v);
            this.f22389e.setStrokeWidth(this.v / 2.0f);
            this.f22390f.setStrokeWidth(this.v / 2.0f);
            postInvalidate();
        }
    }

    @Override // com.google.android.material.slider.c
    public void setTrackInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.equals(this.T)) {
            return;
        }
        this.T = colorStateList;
        this.f22386a.setColor(f(colorStateList));
        invalidate();
    }

    public void setTrackTintList(@NonNull ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f2) {
        this.E = f2;
        this.O = true;
        postInvalidate();
    }

    public void setValueTo(float f2) {
        this.F = f2;
        this.O = true;
        postInvalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        p(arrayList);
    }

    public void setValues(@NonNull List<Float> list) {
        p(new ArrayList(list));
    }

    public static class RangeSliderState extends AbsSavedState {
        public static final Parcelable.Creator<RangeSliderState> CREATOR = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f22385a;
        public int b;

        public RangeSliderState(Parcel parcel) {
            super(parcel.readParcelable(RangeSliderState.class.getClassLoader()));
            this.f22385a = parcel.readFloat();
            this.b = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeFloat(this.f22385a);
            parcel.writeInt(this.b);
        }

        public RangeSliderState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RangeSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.sliderStyle);
    }

    public RangeSlider(Context context) {
        this(context, null);
    }
}
