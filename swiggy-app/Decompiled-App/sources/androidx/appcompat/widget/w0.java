package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f841a;
    public u2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u2 f842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u2 f843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u2 f844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u2 f845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u2 f846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u2 f847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f1 f848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f849j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f850k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f852m;

    public w0(TextView textView) {
        this.f841a = textView;
        this.f848i = new f1(textView);
    }

    public static u2 c(Context context, w wVar, int i2) {
        ColorStateList colorStateListG;
        synchronized (wVar) {
            colorStateListG = wVar.f840a.g(context, i2);
        }
        if (colorStateListG == null) {
            return null;
        }
        u2 u2Var = new u2();
        u2Var.b = true;
        u2Var.f832c = colorStateListG;
        return u2Var;
    }

    public final void a(Drawable drawable, u2 u2Var) {
        if (drawable == null || u2Var == null) {
            return;
        }
        w.e(drawable, u2Var, this.f841a.getDrawableState());
    }

    public final void b() {
        u2 u2Var = this.b;
        TextView textView = this.f841a;
        if (u2Var != null || this.f842c != null || this.f843d != null || this.f844e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.f842c);
            a(compoundDrawables[2], this.f843d);
            a(compoundDrawables[3], this.f844e);
        }
        if (this.f845f == null && this.f846g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f845f);
        a(compoundDrawablesRelative[2], this.f846g);
    }

    public final ColorStateList d() {
        u2 u2Var = this.f847h;
        if (u2Var != null) {
            return (ColorStateList) u2Var.f832c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        u2 u2Var = this.f847h;
        if (u2Var != null) {
            return (PorterDuff.Mode) u2Var.f833d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:229:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:231:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:234:0x03e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:239:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:241:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:244:? A[RETURN, SYNTHETIC] */
    public final void f(AttributeSet attributeSet, int i2) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        float f2;
        int i3;
        int i4;
        float dimensionPixelSize;
        int i5;
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        TextView textView = this.f841a;
        Context context = textView.getContext();
        w wVarA = w.a();
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(context, attributeSet, androidx.appcompat.j.AppCompatTextHelper, i2);
        androidx.core.view.x0.n(textView, textView.getContext(), androidx.appcompat.j.AppCompatTextHelper, attributeSet, (TypedArray) zVarJ.f12685c, i2);
        int i6 = androidx.appcompat.j.AppCompatTextHelper_android_textAppearance;
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        int resourceId3 = typedArray.getResourceId(i6, -1);
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatTextHelper_android_drawableLeft)) {
            this.b = c(context, wVarA, typedArray.getResourceId(androidx.appcompat.j.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatTextHelper_android_drawableTop)) {
            this.f842c = c(context, wVarA, typedArray.getResourceId(androidx.appcompat.j.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatTextHelper_android_drawableRight)) {
            this.f843d = c(context, wVarA, typedArray.getResourceId(androidx.appcompat.j.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatTextHelper_android_drawableBottom)) {
            this.f844e = c(context, wVarA, typedArray.getResourceId(androidx.appcompat.j.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatTextHelper_android_drawableStart)) {
            this.f845f = c(context, wVarA, typedArray.getResourceId(androidx.appcompat.j.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (typedArray.hasValue(androidx.appcompat.j.AppCompatTextHelper_android_drawableEnd)) {
            this.f846g = c(context, wVarA, typedArray.getResourceId(androidx.appcompat.j.AppCompatTextHelper_android_drawableEnd, 0));
        }
        zVarJ.K();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, androidx.appcompat.j.TextAppearance);
            androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(context, typedArrayObtainStyledAttributes);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.TextAppearance_textAllCaps)) {
                z = false;
                z2 = false;
            } else {
                z = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.TextAppearance_textAllCaps, false);
                z2 = true;
            }
            m(context, zVar);
            string2 = typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.TextAppearance_textLocale) ? typedArrayObtainStyledAttributes.getString(androidx.appcompat.j.TextAppearance_textLocale) : null;
            string = (Build.VERSION.SDK_INT < 26 || !typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.TextAppearance_fontVariationSettings)) ? null : typedArrayObtainStyledAttributes.getString(androidx.appcompat.j.TextAppearance_fontVariationSettings);
            zVar.K();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.TextAppearance, i2, 0);
        androidx.work.impl.model.z zVar2 = new androidx.work.impl.model.z(context, typedArrayObtainStyledAttributes2);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.TextAppearance_textAllCaps)) {
            z = typedArrayObtainStyledAttributes2.getBoolean(androidx.appcompat.j.TextAppearance_textAllCaps, false);
            z2 = true;
        }
        if (typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.TextAppearance_textLocale)) {
            string2 = typedArrayObtainStyledAttributes2.getString(androidx.appcompat.j.TextAppearance_textLocale);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26 && typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.TextAppearance_fontVariationSettings)) {
            string = typedArrayObtainStyledAttributes2.getString(androidx.appcompat.j.TextAppearance_fontVariationSettings);
        }
        if (i7 >= 28 && typedArrayObtainStyledAttributes2.hasValue(androidx.appcompat.j.TextAppearance_android_textSize) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.j.TextAppearance_android_textSize, -1) == 0) {
            textView.setTextSize(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        m(context, zVar2);
        zVar2.K();
        if (!z3 && z2) {
            textView.setAllCaps(z);
        }
        Typeface typeface = this.f851l;
        if (typeface != null) {
            if (this.f850k == -1) {
                textView.setTypeface(typeface, this.f849j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            u0.d(textView, string);
        }
        if (string2 != null) {
            t0.b(textView, t0.a(string2));
        }
        f1 f1Var = this.f848i;
        Context context2 = f1Var.f682j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, androidx.appcompat.j.AppCompatTextView, i2, 0);
        TextView textView2 = f1Var.f681i;
        androidx.core.view.x0.n(textView2, textView2.getContext(), androidx.appcompat.j.AppCompatTextView, attributeSet, typedArrayObtainStyledAttributes3, i2);
        if (typedArrayObtainStyledAttributes3.hasValue(androidx.appcompat.j.AppCompatTextView_autoSizeTextType)) {
            f1Var.f674a = typedArrayObtainStyledAttributes3.getInt(androidx.appcompat.j.AppCompatTextView_autoSizeTextType, 0);
        }
        float f3 = -1.0f;
        float dimension = typedArrayObtainStyledAttributes3.hasValue(androidx.appcompat.j.AppCompatTextView_autoSizeStepGranularity) ? typedArrayObtainStyledAttributes3.getDimension(androidx.appcompat.j.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(androidx.appcompat.j.AppCompatTextView_autoSizeMinTextSize) ? typedArrayObtainStyledAttributes3.getDimension(androidx.appcompat.j.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(androidx.appcompat.j.AppCompatTextView_autoSizeMaxTextSize) ? typedArrayObtainStyledAttributes3.getDimension(androidx.appcompat.j.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (!typedArrayObtainStyledAttributes3.hasValue(androidx.appcompat.j.AppCompatTextView_autoSizePresetSizes) || (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(androidx.appcompat.j.AppCompatTextView_autoSizePresetSizes, 0)) <= 0) {
            f2 = -1.0f;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            if (length > 0) {
                int i8 = 0;
                while (i8 < length) {
                    iArr[i8] = typedArrayObtainTypedArray.getDimensionPixelSize(i8, -1);
                    i8++;
                    f3 = f3;
                }
                f2 = f3;
                f1Var.f678f = f1.b(iArr);
                f1Var.i();
            } else {
                f2 = -1.0f;
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!f1Var.j()) {
            f1Var.f674a = 0;
        } else if (f1Var.f674a == 1) {
            if (!f1Var.f679g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == f2) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == f2) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == f2) {
                    dimension = 1.0f;
                }
                f1Var.k(dimension2, dimension3, dimension);
            }
            f1Var.h();
        }
        if (l3.f740c && f1Var.f674a != 0) {
            int[] iArr2 = f1Var.f678f;
            if (iArr2.length > 0) {
                if (u0.a(textView) != f2) {
                    u0.b(textView, Math.round(f1Var.f676d), Math.round(f1Var.f677e), Math.round(f1Var.f675c), 0);
                } else {
                    u0.c(textView, iArr2, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.AppCompatTextView);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(androidx.appcompat.j.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableB = resourceId4 != -1 ? wVarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(androidx.appcompat.j.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableB2 = resourceId5 != -1 ? wVarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(androidx.appcompat.j.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableB3 = resourceId6 != -1 ? wVarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(androidx.appcompat.j.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableB4 = resourceId7 != -1 ? wVarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(androidx.appcompat.j.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableB5 = resourceId8 != -1 ? wVarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(androidx.appcompat.j.AppCompatTextView_drawableEndCompat, -1);
        Drawable drawableB6 = resourceId9 != -1 ? wVarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(androidx.appcompat.j.AppCompatTextView_drawableTint)) {
            int i9 = androidx.appcompat.j.AppCompatTextView_drawableTint;
            if (!typedArrayObtainStyledAttributes4.hasValue(i9) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(i9, 0)) == 0 || (colorStateList = androidx.compose.ui.graphics.b.b(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(i9);
            }
            com.payu.otpparser.d.X(textView, colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(androidx.appcompat.j.AppCompatTextView_drawableTintMode)) {
            i3 = -1;
            com.payu.otpparser.d.Y(textView, l1.c(typedArrayObtainStyledAttributes4.getInt(androidx.appcompat.j.AppCompatTextView_drawableTintMode, -1), null));
        } else {
            i3 = -1;
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(androidx.appcompat.j.AppCompatTextView_firstBaselineToTopHeight, i3);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(androidx.appcompat.j.AppCompatTextView_lastBaselineToBottomHeight, i3);
        if (typedArrayObtainStyledAttributes4.hasValue(androidx.appcompat.j.AppCompatTextView_lineHeight)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(androidx.appcompat.j.AppCompatTextView_lineHeight);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i4 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(androidx.appcompat.j.AppCompatTextView_lineHeight, -1);
            } else {
                int I = com.google.android.play.core.splitinstall.o.I(typedValuePeekValue.data);
                dimensionPixelSize = TypedValue.complexToFloat(typedValuePeekValue.data);
                i5 = I;
                i4 = -1;
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != i4) {
                com.facebook.internal.x.B0(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i4) {
                com.facebook.internal.x.C0(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != f2) {
                if (i5 == i4) {
                    com.facebook.internal.x.D0(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    androidx.camera.core.imagecapture.g.j(dimensionPixelSize, i5, textView);
                } else {
                    com.facebook.internal.x.D0(textView, Math.round(TypedValue.applyDimension(i5, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i4 = -1;
        dimensionPixelSize = f2;
        i5 = i4;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i4) {
            com.facebook.internal.x.B0(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i4) {
            com.facebook.internal.x.C0(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != f2) {
            if (i5 == i4) {
                com.facebook.internal.x.D0(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                androidx.camera.core.imagecapture.g.j(dimensionPixelSize, i5, textView);
            } else {
                com.facebook.internal.x.D0(textView, Math.round(TypedValue.applyDimension(i5, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(Context context, int i2) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, androidx.appcompat.j.TextAppearance);
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.TextAppearance_textAllCaps);
        TextView textView = this.f841a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.TextAppearance_textAllCaps, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.TextAppearance_android_textSize) && typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.j.TextAppearance_android_textSize, -1) == 0) {
            textView.setTextSize(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        m(context, zVar);
        if (Build.VERSION.SDK_INT >= 26 && typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.TextAppearance_fontVariationSettings) && (string = typedArrayObtainStyledAttributes.getString(androidx.appcompat.j.TextAppearance_fontVariationSettings)) != null) {
            u0.d(textView, string);
        }
        zVar.K();
        Typeface typeface = this.f851l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f849j);
        }
    }

    public final void h(int i2, int i3, int i4, int i5) {
        f1 f1Var = this.f848i;
        if (f1Var.j()) {
            DisplayMetrics displayMetrics = f1Var.f682j.getResources().getDisplayMetrics();
            f1Var.k(TypedValue.applyDimension(i5, i2, displayMetrics), TypedValue.applyDimension(i5, i3, displayMetrics), TypedValue.applyDimension(i5, i4, displayMetrics));
            if (f1Var.h()) {
                f1Var.a();
            }
        }
    }

    public final void i(int[] iArr, int i2) {
        f1 f1Var = this.f848i;
        if (f1Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i2 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = f1Var.f682j.getResources().getDisplayMetrics();
                    for (int i3 = 0; i3 < length; i3++) {
                        iArrCopyOf[i3] = Math.round(TypedValue.applyDimension(i2, iArr[i3], displayMetrics));
                    }
                }
                f1Var.f678f = f1.b(iArrCopyOf);
                if (!f1Var.i()) {
                    androidx.core.view.d2.q(Arrays.toString(iArr), "None of the preset sizes is valid: ");
                    return;
                }
            } else {
                f1Var.f679g = false;
            }
            if (f1Var.h()) {
                f1Var.a();
            }
        }
    }

    public final void j(int i2) {
        f1 f1Var = this.f848i;
        if (f1Var.j()) {
            if (i2 == 0) {
                f1Var.f674a = 0;
                f1Var.f676d = -1.0f;
                f1Var.f677e = -1.0f;
                f1Var.f675c = -1.0f;
                f1Var.f678f = new int[0];
                f1Var.b = false;
                return;
            }
            if (i2 != 1) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown auto-size text type: "));
                return;
            }
            DisplayMetrics displayMetrics = f1Var.f682j.getResources().getDisplayMetrics();
            f1Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (f1Var.h()) {
                f1Var.a();
            }
        }
    }

    public final void k(ColorStateList colorStateList) {
        if (this.f847h == null) {
            this.f847h = new u2();
        }
        u2 u2Var = this.f847h;
        u2Var.f832c = colorStateList;
        u2Var.b = colorStateList != null;
        this.b = u2Var;
        this.f842c = u2Var;
        this.f843d = u2Var;
        this.f844e = u2Var;
        this.f845f = u2Var;
        this.f846g = u2Var;
    }

    public final void l(PorterDuff.Mode mode) {
        if (this.f847h == null) {
            this.f847h = new u2();
        }
        u2 u2Var = this.f847h;
        u2Var.f833d = mode;
        u2Var.f831a = mode != null;
        this.b = u2Var;
        this.f842c = u2Var;
        this.f843d = u2Var;
        this.f844e = u2Var;
        this.f845f = u2Var;
        this.f846g = u2Var;
    }

    public final void m(Context context, androidx.work.impl.model.z zVar) {
        String string;
        int i2 = androidx.appcompat.j.TextAppearance_android_textStyle;
        int i3 = this.f849j;
        TypedArray typedArray = (TypedArray) zVar.f12685c;
        this.f849j = typedArray.getInt(i2, i3);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int i5 = typedArray.getInt(androidx.appcompat.j.TextAppearance_android_textFontWeight, -1);
            this.f850k = i5;
            if (i5 != -1) {
                this.f849j &= 2;
            }
        }
        if (!typedArray.hasValue(androidx.appcompat.j.TextAppearance_android_fontFamily) && !typedArray.hasValue(androidx.appcompat.j.TextAppearance_fontFamily)) {
            if (typedArray.hasValue(androidx.appcompat.j.TextAppearance_android_typeface)) {
                this.f852m = false;
                int i6 = typedArray.getInt(androidx.appcompat.j.TextAppearance_android_typeface, 1);
                if (i6 == 1) {
                    this.f851l = Typeface.SANS_SERIF;
                    return;
                } else if (i6 == 2) {
                    this.f851l = Typeface.SERIF;
                    return;
                } else {
                    if (i6 != 3) {
                        return;
                    }
                    this.f851l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f851l = null;
        int i7 = typedArray.hasValue(androidx.appcompat.j.TextAppearance_fontFamily) ? androidx.appcompat.j.TextAppearance_fontFamily : androidx.appcompat.j.TextAppearance_android_fontFamily;
        int i8 = this.f850k;
        int i9 = this.f849j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceV = zVar.v(i7, this.f849j, new r0(this, i8, i9, new WeakReference(this.f841a)));
                if (typefaceV != null) {
                    if (i4 < 28 || this.f850k == -1) {
                        this.f851l = typefaceV;
                    } else {
                        this.f851l = v0.a(Typeface.create(typefaceV, 0), this.f850k, (this.f849j & 2) != 0);
                    }
                }
                this.f852m = this.f851l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f851l != null || (string = typedArray.getString(i7)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f850k == -1) {
            this.f851l = Typeface.create(string, this.f849j);
        } else {
            this.f851l = v0.a(Typeface.create(string, 0), this.f850k, (this.f849j & 2) != 0);
        }
    }
}
