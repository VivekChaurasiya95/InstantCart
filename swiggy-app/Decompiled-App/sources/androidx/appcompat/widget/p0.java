package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f769i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f770a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f776h;

    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Illegal instructions before constructor call */
    public p0(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        int i2 = androidx.appcompat.a.spinnerStyle;
        super(context, attributeSet, i2);
        this.f776h = new Rect();
        s2.a(getContext(), this);
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(context, attributeSet, androidx.appcompat.j.Spinner, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        this.f770a = new s(this);
        int resourceId = typedArray.getResourceId(androidx.appcompat.j.Spinner_popupTheme, 0);
        if (resourceId != 0) {
            this.b = new androidx.appcompat.view.d(context, resourceId);
        } else {
            this.b = context;
        }
        int i3 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f769i, i2, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i3 != 0) {
                        j0 j0Var = new j0(this);
                        this.f774f = j0Var;
                        j0Var.f719c = typedArray.getString(androidx.appcompat.j.Spinner_android_prompt);
                    } else if (i3 == 1) {
                        n0 n0Var = new n0(this, this.b, attributeSet, i2);
                        androidx.work.impl.model.z zVarJ2 = androidx.work.impl.model.z.J(this.b, attributeSet, androidx.appcompat.j.Spinner, i2);
                        this.f775g = ((TypedArray) zVarJ2.f12685c).getLayoutDimension(androidx.appcompat.j.Spinner_android_dropDownWidth, -2);
                        n0Var.p(zVarJ2.t(androidx.appcompat.j.Spinner_android_popupBackground));
                        n0Var.B = typedArray.getString(androidx.appcompat.j.Spinner_android_prompt);
                        zVarJ2.K();
                        this.f774f = n0Var;
                        this.f771c = new h0(this, this, n0Var);
                    }
                    textArray = typedArray.getTextArray(androidx.appcompat.j.Spinner_android_entries);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(androidx.appcompat.g.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    zVarJ.K();
                    this.f773e = true;
                    spinnerAdapter = this.f772d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f772d = null;
                    }
                    this.f770a.d(attributeSet, i2);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i3 != 0) {
            j0 j0Var2 = new j0(this);
            this.f774f = j0Var2;
            j0Var2.f719c = typedArray.getString(androidx.appcompat.j.Spinner_android_prompt);
        } else if (i3 == 1) {
            n0 n0Var2 = new n0(this, this.b, attributeSet, i2);
            androidx.work.impl.model.z zVarJ3 = androidx.work.impl.model.z.J(this.b, attributeSet, androidx.appcompat.j.Spinner, i2);
            this.f775g = ((TypedArray) zVarJ3.f12685c).getLayoutDimension(androidx.appcompat.j.Spinner_android_dropDownWidth, -2);
            n0Var2.p(zVarJ3.t(androidx.appcompat.j.Spinner_android_popupBackground));
            n0Var2.B = typedArray.getString(androidx.appcompat.j.Spinner_android_prompt);
            zVarJ3.K();
            this.f774f = n0Var2;
            this.f771c = new h0(this, this, n0Var2);
        }
        textArray = typedArray.getTextArray(androidx.appcompat.j.Spinner_android_entries);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(androidx.appcompat.g.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        zVarJ.K();
        this.f773e = true;
        spinnerAdapter = this.f772d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f772d = null;
        }
        this.f770a.d(attributeSet, i2);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f776h;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        s sVar = this.f770a;
        if (sVar != null) {
            sVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        o0 o0Var = this.f774f;
        return o0Var != null ? o0Var.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        o0 o0Var = this.f774f;
        return o0Var != null ? o0Var.k() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f774f != null ? this.f775g : super.getDropDownWidth();
    }

    public final o0 getInternalPopup() {
        return this.f774f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        o0 o0Var = this.f774f;
        return o0Var != null ? o0Var.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        o0 o0Var = this.f774f;
        return o0Var != null ? o0Var.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        s sVar = this.f770a;
        if (sVar != null) {
            return sVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        s sVar = this.f770a;
        if (sVar != null) {
            return sVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o0 o0Var = this.f774f;
        if (o0Var == null || !o0Var.a()) {
            return;
        }
        o0Var.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f774f == null || View.MeasureSpec.getMode(i2) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        AppCompatSpinner$SavedState appCompatSpinner$SavedState = (AppCompatSpinner$SavedState) parcelable;
        super.onRestoreInstanceState(appCompatSpinner$SavedState.getSuperState());
        if (!appCompatSpinner$SavedState.f570a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new androidx.appcompat.view.menu.d(this, 2));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        AppCompatSpinner$SavedState appCompatSpinner$SavedState = new AppCompatSpinner$SavedState(super.onSaveInstanceState());
        o0 o0Var = this.f774f;
        appCompatSpinner$SavedState.f570a = o0Var != null && o0Var.a();
        return appCompatSpinner$SavedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h0 h0Var = this.f771c;
        if (h0Var == null || !h0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        o0 o0Var = this.f774f;
        if (o0Var == null) {
            return super.performClick();
        }
        if (o0Var.a()) {
            return true;
        }
        o0Var.j(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f773e) {
            this.f772d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        o0 o0Var = this.f774f;
        if (o0Var != null) {
            Context context = this.b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            k0 k0Var = new k0();
            k0Var.f727a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                k0Var.b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                i0.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            o0Var.l(k0Var);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        s sVar = this.f770a;
        if (sVar != null) {
            sVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        s sVar = this.f770a;
        if (sVar != null) {
            sVar.f(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i2) {
        o0 o0Var = this.f774f;
        if (o0Var == null) {
            super.setDropDownHorizontalOffset(i2);
        } else {
            o0Var.i(i2);
            o0Var.c(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i2) {
        o0 o0Var = this.f774f;
        if (o0Var != null) {
            o0Var.h(i2);
        } else {
            super.setDropDownVerticalOffset(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i2) {
        if (this.f774f != null) {
            this.f775g = i2;
        } else {
            super.setDropDownWidth(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        o0 o0Var = this.f774f;
        if (o0Var != null) {
            o0Var.p(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(com.bumptech.glide.e.q(getPopupContext(), i2));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        o0 o0Var = this.f774f;
        if (o0Var != null) {
            o0Var.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        s sVar = this.f770a;
        if (sVar != null) {
            sVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        s sVar = this.f770a;
        if (sVar != null) {
            sVar.i(mode);
        }
    }
}
