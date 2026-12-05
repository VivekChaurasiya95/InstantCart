package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.t0;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.google.android.material.internal.i;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.o;
import com.google.android.material.shape.z;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public class Chip extends AppCompatCheckBox implements z {
    public static final int u = k.Widget_MaterialComponents_Chip_Action;
    public static final Rect v = new Rect();
    public static final int[] w = {R.attr.state_selected};
    public static final int[] x = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f22026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f22027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f22028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f22029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f22030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22033l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22034m;
    public boolean n;
    public int o;
    public int p;
    public final c q;
    public final Rect r;
    public final RectF s;
    public final a t;

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i2) {
        int resourceId;
        int i3 = u;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.r = new Rect();
        this.s = new RectF();
        this.t = new a(this, 0);
        Context context2 = getContext();
        com.google.android.material.resources.e eVar = null;
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME) != null) {
                LogInstrumentation.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                kotlinx.io.a.y("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                kotlinx.io.a.y("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                kotlinx.io.a.y("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                kotlinx.io.a.y("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                kotlinx.io.a.y("Chip does not support multi-line text");
                throw null;
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                LogInstrumentation.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        d dVar = new d(context2, attributeSet, i2);
        TypedArray typedArrayD = com.google.android.material.internal.k.d(dVar.c1, attributeSet, l.Chip, i2, i3, new int[0]);
        dVar.l2 = typedArrayD.hasValue(l.Chip_shapeAppearance);
        int i4 = l.Chip_chipSurfaceColor;
        Context context3 = dVar.c1;
        ColorStateList colorStateListM = com.bumptech.glide.e.m(context3, typedArrayD, i4);
        if (dVar.x != colorStateListM) {
            dVar.x = colorStateListM;
            dVar.onStateChange(dVar.getState());
        }
        ColorStateList colorStateListM2 = com.bumptech.glide.e.m(context3, typedArrayD, l.Chip_chipBackgroundColor);
        if (dVar.y != colorStateListM2) {
            dVar.y = colorStateListM2;
            dVar.onStateChange(dVar.getState());
        }
        float dimension = typedArrayD.getDimension(l.Chip_chipMinHeight, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (dVar.z != dimension) {
            dVar.z = dimension;
            dVar.invalidateSelf();
            dVar.B();
        }
        if (typedArrayD.hasValue(l.Chip_chipCornerRadius)) {
            dVar.H(typedArrayD.getDimension(l.Chip_chipCornerRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        }
        dVar.M(com.bumptech.glide.e.m(context3, typedArrayD, l.Chip_chipStrokeColor));
        dVar.N(typedArrayD.getDimension(l.Chip_chipStrokeWidth, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        dVar.W(com.bumptech.glide.e.m(context3, typedArrayD, l.Chip_rippleColor));
        String text = typedArrayD.getText(l.Chip_android_text);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(dVar.E, text);
        i iVar = dVar.A1;
        if (!zEquals) {
            dVar.E = text;
            iVar.f22193d = true;
            dVar.invalidateSelf();
            dVar.B();
        }
        int i5 = l.Chip_android_textAppearance;
        if (typedArrayD.hasValue(i5) && (resourceId = typedArrayD.getResourceId(i5, 0)) != 0) {
            eVar = new com.google.android.material.resources.e(context3, resourceId);
        }
        eVar.f22279k = typedArrayD.getDimension(l.Chip_android_textSize, eVar.f22279k);
        iVar.b(eVar, context3);
        int i6 = typedArrayD.getInt(l.Chip_android_ellipsize, 0);
        if (i6 == 1) {
            dVar.i2 = TextUtils.TruncateAt.START;
        } else if (i6 == 2) {
            dVar.i2 = TextUtils.TruncateAt.MIDDLE;
        } else if (i6 == 3) {
            dVar.i2 = TextUtils.TruncateAt.END;
        }
        dVar.L(typedArrayD.getBoolean(l.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            dVar.L(typedArrayD.getBoolean(l.Chip_chipIconEnabled, false));
        }
        dVar.I(com.bumptech.glide.e.r(context3, typedArrayD, l.Chip_chipIcon));
        if (typedArrayD.hasValue(l.Chip_chipIconTint)) {
            dVar.K(com.bumptech.glide.e.m(context3, typedArrayD, l.Chip_chipIconTint));
        }
        dVar.J(typedArrayD.getDimension(l.Chip_chipIconSize, -1.0f));
        dVar.T(typedArrayD.getBoolean(l.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            dVar.T(typedArrayD.getBoolean(l.Chip_closeIconEnabled, false));
        }
        dVar.O(com.bumptech.glide.e.r(context3, typedArrayD, l.Chip_closeIcon));
        dVar.S(com.bumptech.glide.e.m(context3, typedArrayD, l.Chip_closeIconTint));
        dVar.Q(typedArrayD.getDimension(l.Chip_closeIconSize, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        dVar.D(typedArrayD.getBoolean(l.Chip_android_checkable, false));
        dVar.G(typedArrayD.getBoolean(l.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            dVar.G(typedArrayD.getBoolean(l.Chip_checkedIconEnabled, false));
        }
        dVar.E(com.bumptech.glide.e.r(context3, typedArrayD, l.Chip_checkedIcon));
        if (typedArrayD.hasValue(l.Chip_checkedIconTint)) {
            dVar.F(com.bumptech.glide.e.m(context3, typedArrayD, l.Chip_checkedIconTint));
        }
        dVar.U = com.google.android.material.animation.e.a(context3, typedArrayD, l.Chip_showMotionSpec);
        dVar.V = com.google.android.material.animation.e.a(context3, typedArrayD, l.Chip_hideMotionSpec);
        float dimension2 = typedArrayD.getDimension(l.Chip_chipStartPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (dVar.W != dimension2) {
            dVar.W = dimension2;
            dVar.invalidateSelf();
            dVar.B();
        }
        dVar.V(typedArrayD.getDimension(l.Chip_iconStartPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        dVar.U(typedArrayD.getDimension(l.Chip_iconEndPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        float dimension3 = typedArrayD.getDimension(l.Chip_textStartPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (dVar.Z != dimension3) {
            dVar.Z = dimension3;
            dVar.invalidateSelf();
            dVar.B();
        }
        float dimension4 = typedArrayD.getDimension(l.Chip_textEndPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (dVar.c0 != dimension4) {
            dVar.c0 = dimension4;
            dVar.invalidateSelf();
            dVar.B();
        }
        dVar.R(typedArrayD.getDimension(l.Chip_closeIconStartPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        dVar.P(typedArrayD.getDimension(l.Chip_closeIconEndPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        float dimension5 = typedArrayD.getDimension(l.Chip_chipEndPadding, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (dVar.C0 != dimension5) {
            dVar.C0 = dimension5;
            dVar.invalidateSelf();
            dVar.B();
        }
        dVar.k2 = typedArrayD.getDimensionPixelSize(l.Chip_android_maxWidth, Integer.MAX_VALUE);
        typedArrayD.recycle();
        int[] iArr = l.Chip;
        com.google.android.material.internal.k.a(context2, attributeSet, i2, i3);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i2, i3);
        this.n = typedArrayObtainStyledAttributes.getBoolean(l.Chip_ensureMinTouchTargetSize, false);
        this.p = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(l.Chip_chipMinTouchTargetSize, (float) Math.ceil(com.facebook.appevents.c.p(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(dVar);
        WeakHashMap weakHashMap = x0.f10008a;
        dVar.k(o0.e(this));
        int[] iArr2 = l.Chip;
        com.google.android.material.internal.k.a(context2, attributeSet, i2, i3);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr2, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr2, i2, i3);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(l.Chip_shapeAppearance);
        typedArrayObtainStyledAttributes2.recycle();
        this.q = new c(this, this);
        f();
        if (!zHasValue) {
            setOutlineProvider(new b(this, 0));
        }
        setChecked(this.f22031j);
        setText(dVar.E);
        setEllipsize(dVar.i2);
        i();
        if (!this.f22026e.j2) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        h();
        if (this.n) {
            setMinHeight(this.p);
        }
        this.o = getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.s;
        rectF.setEmpty();
        if (d() && this.f22029h != null) {
            d dVar = this.f22026e;
            Rect bounds = dVar.getBounds();
            rectF.setEmpty();
            if (dVar.Z()) {
                float f2 = dVar.C0 + dVar.A0 + dVar.O + dVar.p0 + dVar.c0;
                if (dVar.getLayoutDirection() == 0) {
                    float f3 = bounds.right;
                    rectF.right = f3;
                    rectF.left = f3 - f2;
                } else {
                    float f4 = bounds.left;
                    rectF.left = f4;
                    rectF.right = f4 + f2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i2 = (int) closeIconTouchBounds.left;
        int i3 = (int) closeIconTouchBounds.top;
        int i4 = (int) closeIconTouchBounds.right;
        int i5 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.r;
        rect.set(i2, i3, i4, i5);
        return rect;
    }

    private com.google.android.material.resources.e getTextAppearance() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.A1.f22195f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f22033l != z) {
            this.f22033l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f22032k != z) {
            this.f22032k = z;
            refreshDrawableState();
        }
    }

    public final void c(int i2) {
        this.p = i2;
        if (!this.n) {
            InsetDrawable insetDrawable = this.f22027f;
            if (insetDrawable == null) {
                int[] iArr = com.google.android.material.ripple.a.f22282a;
                g();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f22027f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = com.google.android.material.ripple.a.f22282a;
                    g();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i2 - ((int) this.f22026e.z));
        int iMax2 = Math.max(0, i2 - this.f22026e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f22027f;
            if (insetDrawable2 == null) {
                int[] iArr3 = com.google.android.material.ripple.a.f22282a;
                g();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f22027f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = com.google.android.material.ripple.a.f22282a;
                    g();
                    return;
                }
                return;
            }
        }
        int i3 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i4 = iMax > 0 ? iMax / 2 : 0;
        if (this.f22027f != null) {
            Rect rect = new Rect();
            this.f22027f.getPadding(rect);
            if (rect.top == i4 && rect.bottom == i4 && rect.left == i3 && rect.right == i3) {
                int[] iArr5 = com.google.android.material.ripple.a.f22282a;
                g();
                return;
            }
        }
        if (getMinHeight() != i2) {
            setMinHeight(i2);
        }
        if (getMinWidth() != i2) {
            setMinWidth(i2);
        }
        this.f22027f = new InsetDrawable((Drawable) this.f22026e, i3, i4, i3, i4);
        int[] iArr6 = com.google.android.material.ripple.a.f22282a;
        g();
    }

    public final boolean d() {
        d dVar = this.f22026e;
        if (dVar == null) {
            return false;
        }
        Drawable drawable = dVar.L;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        c cVar = this.q;
        if (action == 10) {
            try {
                Field declaredField = androidx.customview.widget.b.class.getDeclaredField("j");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(cVar)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = androidx.customview.widget.b.class.getDeclaredMethod("p", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(cVar, Integer.MIN_VALUE);
                    return true;
                }
            } catch (IllegalAccessException e2) {
                LogInstrumentation.e("Chip", "Unable to send Accessibility Exit event", e2);
            } catch (NoSuchFieldException e3) {
                LogInstrumentation.e("Chip", "Unable to send Accessibility Exit event", e3);
            } catch (NoSuchMethodException e4) {
                LogInstrumentation.e("Chip", "Unable to send Accessibility Exit event", e4);
            } catch (InvocationTargetException e5) {
                LogInstrumentation.e("Chip", "Unable to send Accessibility Exit event", e5);
            }
        }
        return cVar.d(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i2;
        c cVar = this.q;
        cVar.getClass();
        boolean zH = false;
        int i3 = 0;
        zH = false;
        zH = false;
        zH = false;
        zH = false;
        zH = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i4 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i4 = 33;
                                } else if (keyCode == 21) {
                                    i4 = 17;
                                } else if (keyCode != 22) {
                                    i4 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i3 < repeatCount && cVar.h(i4, null)) {
                                    i3++;
                                    z = true;
                                }
                                zH = z;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i2 = cVar.f10084i;
                                if (i2 != Integer.MIN_VALUE) {
                                    cVar.j(i2, 16, null);
                                }
                                zH = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i2 = cVar.f10084i;
                    if (i2 != Integer.MIN_VALUE) {
                        cVar.j(i2, 16, null);
                    }
                    zH = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zH = cVar.h(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zH = cVar.h(1, null);
            }
        }
        if (!zH || cVar.f10084i == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i2;
        super.drawableStateChanged();
        d dVar = this.f22026e;
        boolean zC = false;
        if (dVar != null && d.A(dVar.L)) {
            d dVar2 = this.f22026e;
            ?? IsEnabled = isEnabled();
            int i3 = IsEnabled;
            if (this.f22034m) {
                i3 = IsEnabled + 1;
            }
            int i4 = i3;
            if (this.f22033l) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (this.f22032k) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (isChecked()) {
                i6 = i5 + 1;
            }
            int[] iArr = new int[i6];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (this.f22034m) {
                iArr[i2] = 16842908;
                i2++;
            }
            if (this.f22033l) {
                iArr[i2] = 16843623;
                i2++;
            }
            if (this.f22032k) {
                iArr[i2] = 16842919;
                i2++;
            }
            if (isChecked()) {
                iArr[i2] = 16842913;
            }
            if (!Arrays.equals(dVar2.f2, iArr)) {
                dVar2.f2 = iArr;
                if (dVar2.Z()) {
                    zC = dVar2.C(dVar2.getState(), iArr);
                }
            }
        }
        if (zC) {
            invalidate();
        }
    }

    public final boolean e() {
        d dVar = this.f22026e;
        return dVar != null && dVar.Q;
    }

    public final void f() {
        d dVar;
        if (!d() || (dVar = this.f22026e) == null || !dVar.K || this.f22029h == null) {
            x0.o(this, null);
        } else {
            x0.o(this, this.q);
        }
    }

    public final void g() {
        this.f22028g = new RippleDrawable(com.google.android.material.ripple.a.a(this.f22026e.D), getBackgroundDrawable(), null);
        this.f22026e.getClass();
        RippleDrawable rippleDrawable = this.f22028g;
        WeakHashMap weakHashMap = x0.f10008a;
        setBackground(rippleDrawable);
        h();
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f22027f;
        return insetDrawable == null ? this.f22026e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.S;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.T;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.y;
        }
        return null;
    }

    public float getChipCornerRadius() {
        d dVar = this.f22026e;
        return dVar != null ? Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar.y()) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public Drawable getChipDrawable() {
        return this.f22026e;
    }

    public float getChipEndPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.C0 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        d dVar = this.f22026e;
        if (dVar == null || (drawable = dVar.G) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.I : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getChipIconTint() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.H;
        }
        return null;
    }

    public float getChipMinHeight() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.z : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public float getChipStartPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.W : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getChipStrokeColor() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.B;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.C : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        d dVar = this.f22026e;
        if (dVar == null || (drawable = dVar.L) == null) {
            return null;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.P;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.A0 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public float getCloseIconSize() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.O : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public float getCloseIconStartPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.p0 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getCloseIconTint() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.N;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.i2;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        c cVar = this.q;
        if (cVar.f10084i == 1 || cVar.f10083h == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public com.google.android.material.animation.e getHideMotionSpec() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.V;
        }
        return null;
    }

    public float getIconEndPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.Y : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public float getIconStartPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.X : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public ColorStateList getRippleColor() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.D;
        }
        return null;
    }

    @Override // com.google.android.material.shape.z
    @NonNull
    public o getShapeAppearanceModel() {
        return this.f22026e.f22313a.f22301a;
    }

    public com.google.android.material.animation.e getShowMotionSpec() {
        d dVar = this.f22026e;
        if (dVar != null) {
            return dVar.U;
        }
        return null;
    }

    public float getTextEndPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.c0 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public float getTextStartPadding() {
        d dVar = this.f22026e;
        return dVar != null ? dVar.Z : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void h() {
        d dVar;
        if (TextUtils.isEmpty(getText()) || (dVar = this.f22026e) == null) {
            return;
        }
        int iX = (int) (dVar.x() + dVar.C0 + dVar.c0);
        d dVar2 = this.f22026e;
        int iW = (int) (dVar2.w() + dVar2.W + dVar2.Z);
        if (this.f22027f != null) {
            Rect rect = new Rect();
            this.f22027f.getPadding(rect);
            iW += rect.left;
            iX += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = x0.f10008a;
        setPaddingRelative(iW, paddingTop, iX, paddingBottom);
    }

    public final void i() {
        TextPaint paint = getPaint();
        d dVar = this.f22026e;
        if (dVar != null) {
            paint.drawableState = dVar.getState();
        }
        com.google.android.material.resources.e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.t);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.facebook.appevents.internal.e.U(this, this.f22026e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i2 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, w);
        }
        if (e()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, x);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        c cVar = this.q;
        int i3 = cVar.f10084i;
        if (i3 != Integer.MIN_VALUE) {
            cVar.a(i3);
        }
        if (z) {
            cVar.h(i2, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (e() || isClickable()) {
            accessibilityNodeInfo.setClassName(e() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            accessibilityNodeInfo.setClassName("android.view.View");
        }
        accessibilityNodeInfo.setCheckable(e());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (!chipGroup.f22187c) {
                i2 = -1;
                break;
            }
            int i3 = 0;
            i2 = 0;
            while (true) {
                if (i3 >= chipGroup.getChildCount()) {
                    i2 = -1;
                    break;
                }
                if (chipGroup.getChildAt(i3) instanceof Chip) {
                    if (((Chip) chipGroup.getChildAt(i3)) == this) {
                        break;
                    } else {
                        i2++;
                    }
                }
                i3++;
            }
            Object tag = getTag(com.google.android.material.f.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.e.a(isChecked(), tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i2, 1).f6452a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i2) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        if (this.o != i2) {
            this.o = i2;
            h();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f22032k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.f22032k) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f22029h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.q.o(1, 1);
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f22028g) {
            super.setBackground(drawable);
        } else {
            LogInstrumentation.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        LogInstrumentation.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f22028g) {
            super.setBackgroundDrawable(drawable);
        } else {
            LogInstrumentation.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i2) {
        LogInstrumentation.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        LogInstrumentation.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        LogInstrumentation.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.D(z);
        }
    }

    public void setCheckableResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.D(dVar.c1.getResources().getBoolean(i2));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        d dVar = this.f22026e;
        if (dVar == null) {
            this.f22031j = z;
            return;
        }
        if (dVar.Q) {
            boolean zIsChecked = isChecked();
            super.setChecked(z);
            if (zIsChecked == z || (onCheckedChangeListener = this.f22030i) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.E(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i2) {
        setCheckedIconVisible(i2);
    }

    public void setCheckedIconResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.E(com.bumptech.glide.e.q(dVar.c1, i2));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.F(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.F(androidx.compose.ui.graphics.b.b(dVar.c1, i2));
        }
    }

    public void setCheckedIconVisible(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.G(dVar.c1.getResources().getBoolean(i2));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        d dVar = this.f22026e;
        if (dVar == null || dVar.y == colorStateList) {
            return;
        }
        dVar.y = colorStateList;
        dVar.onStateChange(dVar.getState());
    }

    public void setChipBackgroundColorResource(int i2) {
        ColorStateList colorStateListB;
        d dVar = this.f22026e;
        if (dVar == null || dVar.y == (colorStateListB = androidx.compose.ui.graphics.b.b(dVar.c1, i2))) {
            return;
        }
        dVar.y = colorStateListB;
        dVar.onStateChange(dVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.H(f2);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.H(dVar.c1.getResources().getDimension(i2));
        }
    }

    public void setChipDrawable(@NonNull d dVar) {
        d dVar2 = this.f22026e;
        if (dVar2 != dVar) {
            if (dVar2 != null) {
                dVar2.h2 = new WeakReference(null);
            }
            this.f22026e = dVar;
            dVar.j2 = false;
            dVar.h2 = new WeakReference(this);
            c(this.p);
        }
    }

    public void setChipEndPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar == null || dVar.C0 == f2) {
            return;
        }
        dVar.C0 = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setChipEndPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            float dimension = dVar.c1.getResources().getDimension(i2);
            if (dVar.C0 != dimension) {
                dVar.C0 = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.I(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i2) {
        setChipIconVisible(i2);
    }

    public void setChipIconResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.I(com.bumptech.glide.e.q(dVar.c1, i2));
        }
    }

    public void setChipIconSize(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.J(f2);
        }
    }

    public void setChipIconSizeResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.J(dVar.c1.getResources().getDimension(i2));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.K(colorStateList);
        }
    }

    public void setChipIconTintResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.K(androidx.compose.ui.graphics.b.b(dVar.c1, i2));
        }
    }

    public void setChipIconVisible(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.L(dVar.c1.getResources().getBoolean(i2));
        }
    }

    public void setChipMinHeight(float f2) {
        d dVar = this.f22026e;
        if (dVar == null || dVar.z == f2) {
            return;
        }
        dVar.z = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setChipMinHeightResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            float dimension = dVar.c1.getResources().getDimension(i2);
            if (dVar.z != dimension) {
                dVar.z = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setChipStartPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar == null || dVar.W == f2) {
            return;
        }
        dVar.W = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setChipStartPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            float dimension = dVar.c1.getResources().getDimension(i2);
            if (dVar.W != dimension) {
                dVar.W = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.M(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.M(androidx.compose.ui.graphics.b.b(dVar.c1, i2));
        }
    }

    public void setChipStrokeWidth(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.N(f2);
        }
    }

    public void setChipStrokeWidthResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.N(dVar.c1.getResources().getDimension(i2));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i2) {
        setText(getResources().getString(i2));
    }

    public void setCloseIcon(Drawable drawable) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.O(drawable);
        }
        f();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        d dVar = this.f22026e;
        if (dVar == null || dVar.P == charSequence) {
            return;
        }
        String str = androidx.core.text.b.b;
        androidx.core.text.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? androidx.core.text.b.f9849e : androidx.core.text.b.f9848d;
        bVar.getClass();
        t0 t0Var = androidx.core.text.f.f9855a;
        dVar.P = bVar.c(charSequence);
        dVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i2) {
        setCloseIconVisible(i2);
    }

    public void setCloseIconEndPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.P(f2);
        }
    }

    public void setCloseIconEndPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.P(dVar.c1.getResources().getDimension(i2));
        }
    }

    public void setCloseIconResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.O(com.bumptech.glide.e.q(dVar.c1, i2));
        }
        f();
    }

    public void setCloseIconSize(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.Q(f2);
        }
    }

    public void setCloseIconSizeResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.Q(dVar.c1.getResources().getDimension(i2));
        }
    }

    public void setCloseIconStartPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.R(f2);
        }
    }

    public void setCloseIconStartPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.R(dVar.c1.getResources().getDimension(i2));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.S(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.S(androidx.compose.ui.graphics.b.b(dVar.c1, i2));
        }
    }

    public void setCloseIconVisible(int i2) {
        setCloseIconVisible(getResources().getBoolean(i2));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            kotlinx.io.a.y("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            kotlinx.io.a.y("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            kotlinx.io.a.y("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            kotlinx.io.a.y("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            kotlinx.io.a.y("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            kotlinx.io.a.y("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i2, int i3, int i4, int i5) {
        if (i2 != 0) {
            kotlinx.io.a.y("Please set start drawable using R.attr#chipIcon.");
        } else if (i4 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i2, i3, i4, i5);
        } else {
            kotlinx.io.a.y("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.k(f2);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f22026e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            kotlinx.io.a.y("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.i2 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.n = z;
        c(this.p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i2) {
        if (i2 != 8388627) {
            LogInstrumentation.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i2);
        }
    }

    public void setHideMotionSpec(com.google.android.material.animation.e eVar) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.V = eVar;
        }
    }

    public void setHideMotionSpecResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.V = com.google.android.material.animation.e.b(dVar.c1, i2);
        }
    }

    public void setIconEndPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.U(f2);
        }
    }

    public void setIconEndPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.U(dVar.c1.getResources().getDimension(i2));
        }
    }

    public void setIconStartPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.V(f2);
        }
    }

    public void setIconStartPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.V(dVar.c1.getResources().getDimension(i2));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        if (this.f22026e == null) {
            return;
        }
        super.setLayoutDirection(i2);
    }

    @Override // android.widget.TextView
    public void setLines(int i2) {
        if (i2 <= 1) {
            super.setLines(i2);
        } else {
            kotlinx.io.a.y("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        if (i2 <= 1) {
            super.setMaxLines(i2);
        } else {
            kotlinx.io.a.y("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i2) {
        super.setMaxWidth(i2);
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.k2 = i2;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i2) {
        if (i2 <= 1) {
            super.setMinLines(i2);
        } else {
            kotlinx.io.a.y("Chip does not support multi-line text");
        }
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f22030i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f22029h = onClickListener;
        f();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.W(colorStateList);
        }
        this.f22026e.getClass();
        g();
    }

    public void setRippleColorResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.W(androidx.compose.ui.graphics.b.b(dVar.c1, i2));
            this.f22026e.getClass();
            g();
        }
    }

    @Override // com.google.android.material.shape.z
    public void setShapeAppearanceModel(@NonNull o oVar) {
        this.f22026e.setShapeAppearanceModel(oVar);
    }

    public void setShowMotionSpec(com.google.android.material.animation.e eVar) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.U = eVar;
        }
    }

    public void setShowMotionSpecResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.U = com.google.android.material.animation.e.b(dVar.c1, i2);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
        } else {
            kotlinx.io.a.y("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        d dVar = this.f22026e;
        if (dVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(dVar.j2 ? null : charSequence, bufferType);
        d dVar2 = this.f22026e;
        if (dVar2 == null || TextUtils.equals(dVar2.E, charSequence)) {
            return;
        }
        dVar2.E = charSequence;
        dVar2.A1.f22193d = true;
        dVar2.invalidateSelf();
        dVar2.B();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        d dVar = this.f22026e;
        if (dVar != null) {
            Context context2 = dVar.c1;
            dVar.A1.b(new com.google.android.material.resources.e(context2, i2), context2);
        }
        i();
    }

    public void setTextAppearanceResource(int i2) {
        setTextAppearance(getContext(), i2);
    }

    public void setTextEndPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar == null || dVar.c0 == f2) {
            return;
        }
        dVar.c0 = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setTextEndPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            float dimension = dVar.c1.getResources().getDimension(i2);
            if (dVar.c0 != dimension) {
                dVar.c0 = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setTextStartPadding(float f2) {
        d dVar = this.f22026e;
        if (dVar == null || dVar.Z == f2) {
            return;
        }
        dVar.Z = f2;
        dVar.invalidateSelf();
        dVar.B();
    }

    public void setTextStartPaddingResource(int i2) {
        d dVar = this.f22026e;
        if (dVar != null) {
            float dimension = dVar.c1.getResources().getDimension(i2);
            if (dVar.Z != dimension) {
                dVar.Z = dimension;
                dVar.invalidateSelf();
                dVar.B();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.T(z);
        }
        f();
    }

    public void setCheckedIconVisible(boolean z) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.G(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.L(z);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            kotlinx.io.a.y("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            kotlinx.io.a.y("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            kotlinx.io.a.y("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            kotlinx.io.a.y("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setTextAppearance(com.google.android.material.resources.e eVar) {
        d dVar = this.f22026e;
        if (dVar != null) {
            dVar.A1.b(eVar, dVar.c1);
        }
        i();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i2) {
        super.setTextAppearance(i2);
        d dVar = this.f22026e;
        if (dVar != null) {
            Context context = dVar.c1;
            dVar.A1.b(new com.google.android.material.resources.e(context, i2), context);
        }
        i();
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.chipStyle);
    }

    public Chip(Context context) {
        this(context, null);
    }
}
