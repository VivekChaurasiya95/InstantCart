package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.bumptech.glide.e;
import com.google.android.material.b;
import com.google.android.material.k;
import com.google.android.material.l;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends AppCompatRadioButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f22260g = k.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[][] f22261h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f22262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22263f;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet) {
        int i2 = b.radioButtonStyle;
        int i3 = f22260g;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        Context context2 = getContext();
        TypedArray typedArrayD = com.google.android.material.internal.k.d(context2, attributeSet, l.MaterialRadioButton, i2, i3, new int[0]);
        if (typedArrayD.hasValue(l.MaterialRadioButton_buttonTint)) {
            setButtonTintList(e.m(context2, typedArrayD, l.MaterialRadioButton_buttonTint));
        }
        this.f22263f = typedArrayD.getBoolean(l.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f22262e == null) {
            int iY = u.y(this, b.colorControlActivated);
            int iY2 = u.y(this, b.colorOnSurface);
            int iY3 = u.y(this, b.colorSurface);
            this.f22262e = new ColorStateList(f22261h, new int[]{u.N(1.0f, iY3, iY), u.N(0.54f, iY3, iY2), u.N(0.38f, iY3, iY2), u.N(0.38f, iY3, iY2)});
        }
        return this.f22262e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22263f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f22263f = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
