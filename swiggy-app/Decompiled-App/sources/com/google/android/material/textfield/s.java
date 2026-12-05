package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.d2;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends androidx.appcompat.widget.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d2 f22524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccessibilityManager f22525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f22526g;

    /* JADX WARN: Illegal instructions before constructor call */
    public s(Context context, AttributeSet attributeSet) {
        int i2 = com.google.android.material.b.autoCompleteTextViewStyle;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, 0), attributeSet, i2);
        this.f22526g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = com.google.android.material.internal.k.d(context2, attributeSet, com.google.android.material.l.MaterialAutoCompleteTextView, i2, com.google.android.material.k.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayD.hasValue(com.google.android.material.l.MaterialAutoCompleteTextView_android_inputType) && typedArrayD.getInt(com.google.android.material.l.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
            setKeyListener(null);
        }
        this.f22525f = (AccessibilityManager) context2.getSystemService("accessibility");
        d2 d2Var = new d2(context2, null, androidx.appcompat.a.listPopupWindowStyle, 0);
        this.f22524e = d2Var;
        d2Var.x = true;
        b0 b0Var = d2Var.y;
        b0Var.setFocusable(true);
        d2Var.o = this;
        b0Var.setInputMethodMode(2);
        d2Var.l(getAdapter());
        d2Var.p = new r(this);
        typedArrayD.recycle();
    }

    public static void a(s sVar, Object obj) {
        sVar.setText(sVar.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutB = b();
        return (textInputLayoutB == null || !textInputLayoutB.isProvidingHint()) ? super.getHint() : textInputLayoutB.getHint();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutB = b();
        if (textInputLayoutB != null && textInputLayoutB.isProvidingHint() && super.getHint() == null && Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).equals("meizu")) {
            setHint("");
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout textInputLayoutB = b();
            int measuredWidth2 = 0;
            if (adapter != null && textInputLayoutB != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                d2 d2Var = this.f22524e;
                int iMin = Math.min(adapter.getCount(), Math.max(0, !d2Var.y.isShowing() ? -1 : d2Var.f648c.getSelectedItemPosition()) + 15);
                View view = null;
                int iMax = 0;
                for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
                    int itemViewType = adapter.getItemViewType(iMax2);
                    if (itemViewType != measuredWidth2) {
                        view = null;
                        measuredWidth2 = itemViewType;
                    }
                    view = adapter.getView(iMax2, view, textInputLayoutB);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = Math.max(iMax, view.getMeasuredWidth());
                }
                Drawable background = d2Var.y.getBackground();
                if (background != null) {
                    Rect rect = this.f22526g;
                    background.getPadding(rect);
                    iMax += rect.left + rect.right;
                }
                measuredWidth2 = textInputLayoutB.getEndIconView().getMeasuredWidth() + iMax;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, measuredWidth2), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f22524e.l(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        AccessibilityManager accessibilityManager = this.f22525f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f22524e.m();
        }
    }
}
