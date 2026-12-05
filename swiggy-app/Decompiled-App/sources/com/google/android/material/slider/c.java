package com.google.android.material.slider;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends View {
    public static final int c0 = k.Widget_MaterialComponents_Slider;
    public final int A;
    public float B;
    public MotionEvent C;
    public boolean D;
    public float E;
    public float F;
    public ArrayList G;
    public int H;
    public int I;
    public float J;
    public float[] K;
    public boolean L;
    public int M;
    public boolean N;
    public boolean O;
    public ColorStateList P;
    public ColorStateList Q;
    public ColorStateList R;
    public ColorStateList S;
    public ColorStateList T;
    public final i U;
    public float V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f22386a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f22387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f22388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f22389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f22390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f22391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f22392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.core.provider.a f22393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f22394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f22395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f22396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f22397m;
    public boolean n;
    public ValueAnimator o;
    public ValueAnimator p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public int u;
    public int v;
    public int w;
    public final int x;
    public int y;
    public int z;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, AttributeSet attributeSet, int i2) {
        int i3 = c0;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f22395k = new ArrayList();
        this.f22396l = new ArrayList();
        this.f22397m = new ArrayList();
        this.n = false;
        this.D = false;
        this.G = new ArrayList();
        this.H = -1;
        this.I = -1;
        this.J = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.L = true;
        this.N = false;
        i iVar = new i();
        this.U = iVar;
        this.W = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f22386a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.f22387c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f22388d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f22389e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f22390f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.t = resources.getDimensionPixelSize(com.google.android.material.d.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_slider_track_side_padding);
        this.r = dimensionPixelOffset;
        this.w = dimensionPixelOffset;
        this.s = resources.getDimensionPixelSize(com.google.android.material.d.mtrl_slider_thumb_radius);
        this.x = resources.getDimensionPixelOffset(com.google.android.material.d.mtrl_slider_track_top);
        this.A = resources.getDimensionPixelSize(com.google.android.material.d.mtrl_slider_label_padding);
        RangeSlider rangeSlider = (RangeSlider) this;
        j jVar = new j();
        jVar.f4174c = rangeSlider;
        jVar.b = attributeSet;
        jVar.f4173a = i2;
        this.f22394j = jVar;
        int[] iArr = l.Slider;
        com.google.android.material.internal.k.a(context2, attributeSet, i2, i3);
        com.google.android.material.internal.k.b(context2, attributeSet, iArr, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i2, i3);
        this.E = typedArrayObtainStyledAttributes.getFloat(l.Slider_android_valueFrom, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.F = typedArrayObtainStyledAttributes.getFloat(l.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.E));
        this.J = typedArrayObtainStyledAttributes.getFloat(l.Slider_android_stepSize, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(l.Slider_trackColor);
        int i4 = zHasValue ? l.Slider_trackColor : l.Slider_trackColorInactive;
        int i5 = zHasValue ? l.Slider_trackColor : l.Slider_trackColorActive;
        ColorStateList colorStateListM = com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, i4);
        setTrackInactiveTintList(colorStateListM == null ? androidx.compose.ui.graphics.b.b(context2, com.google.android.material.c.material_slider_inactive_track_color) : colorStateListM);
        ColorStateList colorStateListM2 = com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, i5);
        setTrackActiveTintList(colorStateListM2 == null ? androidx.compose.ui.graphics.b.b(context2, com.google.android.material.c.material_slider_active_track_color) : colorStateListM2);
        iVar.l(com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, l.Slider_thumbColor));
        if (typedArrayObtainStyledAttributes.hasValue(l.Slider_thumbStrokeColor)) {
            setThumbStrokeColor(com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, l.Slider_thumbStrokeColor));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(l.Slider_thumbStrokeWidth, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        ColorStateList colorStateListM3 = com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, l.Slider_haloColor);
        setHaloTintList(colorStateListM3 == null ? androidx.compose.ui.graphics.b.b(context2, com.google.android.material.c.material_slider_halo_color) : colorStateListM3);
        this.L = typedArrayObtainStyledAttributes.getBoolean(l.Slider_tickVisible, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(l.Slider_tickColor);
        int i6 = zHasValue2 ? l.Slider_tickColor : l.Slider_tickColorInactive;
        int i7 = zHasValue2 ? l.Slider_tickColor : l.Slider_tickColorActive;
        ColorStateList colorStateListM4 = com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, i6);
        setTickInactiveTintList(colorStateListM4 == null ? androidx.compose.ui.graphics.b.b(context2, com.google.android.material.c.material_slider_inactive_tick_marks_color) : colorStateListM4);
        ColorStateList colorStateListM5 = com.bumptech.glide.e.m(context2, typedArrayObtainStyledAttributes, i7);
        setTickActiveTintList(colorStateListM5 == null ? androidx.compose.ui.graphics.b.b(context2, com.google.android.material.c.material_slider_active_tick_marks_color) : colorStateListM5);
        setThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.Slider_thumbRadius, 0));
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.Slider_haloRadius, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(l.Slider_thumbElevation, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(l.Slider_trackHeight, 0));
        this.u = typedArrayObtainStyledAttributes.getInt(l.Slider_labelBehavior, 0);
        if (!typedArrayObtainStyledAttributes.getBoolean(l.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        iVar.o();
        this.q = ViewConfiguration.get(context2).getScaledTouchSlop();
        a aVar = new a(rangeSlider);
        this.f22391g = aVar;
        x0.o(this, aVar);
        this.f22392h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public final int a() {
        return this.x + (this.u == 1 ? ((com.google.android.material.tooltip.a) this.f22395k.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator b(boolean z) {
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.p : this.o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setDuration(z ? 83L : 117L);
        valueAnimatorOfFloat.setInterpolator(z ? com.google.android.material.animation.a.f21831e : com.google.android.material.animation.a.f21829c);
        valueAnimatorOfFloat.addUpdateListener(new w(this, 4));
        return valueAnimatorOfFloat;
    }

    public final void c() {
        for (in.swiggy.android.mvvm.bindingadapters.a aVar : this.f22396l) {
            Iterator it = this.G.iterator();
            while (it.hasNext()) {
                ((Float) it.next()).getClass();
                aVar.a(this, false);
            }
        }
    }

    public final void d() {
        if (this.n) {
            this.n = false;
            ValueAnimator valueAnimatorB = b(false);
            this.p = valueAnimatorB;
            this.o = null;
            valueAnimatorB.addListener(new androidx.appcompat.widget.c(this, 5));
            this.p.start();
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f22391g.d(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f22386a.setColor(f(this.T));
        this.b.setColor(f(this.S));
        this.f22389e.setColor(f(this.R));
        this.f22390f.setColor(f(this.Q));
        for (com.google.android.material.tooltip.a aVar : this.f22395k) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        i iVar = this.U;
        if (iVar.isStateful()) {
            iVar.setState(getDrawableState());
        }
        int iF = f(this.P);
        Paint paint = this.f22388d;
        paint.setColor(iF);
        paint.setAlpha(63);
    }

    public final float[] e() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.G.size() == 1) {
            fFloatValue2 = this.E;
        }
        float fL = l(fFloatValue2);
        float fL2 = l(fFloatValue);
        return h() ? new float[]{fL2, fL} : new float[]{fL, fL2};
    }

    public final int f(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean g() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f22391g.f10083h;
    }

    public abstract float getMinSeparation();

    public abstract List getValues();

    public final boolean h() {
        WeakHashMap weakHashMap = x0.f10008a;
        return getLayoutDirection() == 1;
    }

    public final void i() {
        if (this.J <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        u();
        int iMin = Math.min((int) (((this.F - this.E) / this.J) + 1.0f), (this.M / (this.v * 2)) + 1);
        float[] fArr = this.K;
        if (fArr == null || fArr.length != iMin * 2) {
            this.K = new float[iMin * 2];
        }
        float f2 = this.M / (iMin - 1);
        for (int i2 = 0; i2 < iMin * 2; i2 += 2) {
            float[] fArr2 = this.K;
            fArr2[i2] = ((i2 / 2) * f2) + this.w;
            fArr2[i2 + 1] = a();
        }
    }

    public final boolean j(int i2) {
        int i3 = this.I;
        long j2 = ((long) i3) + ((long) i2);
        long size = this.G.size() - 1;
        if (j2 < 0) {
            j2 = 0;
        } else if (j2 > size) {
            j2 = size;
        }
        int i4 = (int) j2;
        this.I = i4;
        if (i4 == i3) {
            return false;
        }
        if (this.H != -1) {
            this.H = i4;
        }
        t();
        postInvalidate();
        return true;
    }

    public final void k(int i2) {
        if (h()) {
            i2 = i2 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i2;
        }
        j(i2);
    }

    public final float l(float f2) {
        float f3 = this.E;
        float f4 = (f2 - f3) / (this.F - f3);
        return h() ? 1.0f - f4 : f4;
    }

    public final void m() {
        Iterator it = this.f22397m.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            defpackage.e.c();
        }
    }

    public final boolean n() {
        if (this.H == -1) {
            float f2 = this.V;
            if (h()) {
                f2 = 1.0f - f2;
            }
            float f3 = this.F;
            float f4 = this.E;
            float fA = a1.a(f3, f4, f2, f4);
            float fL = (l(fA) * this.M) + this.w;
            this.H = 0;
            float fAbs = Math.abs(((Float) this.G.get(0)).floatValue() - fA);
            for (int i2 = 1; i2 < this.G.size(); i2++) {
                float fAbs2 = Math.abs(((Float) this.G.get(i2)).floatValue() - fA);
                float fL2 = (l(((Float) this.G.get(i2)).floatValue()) * this.M) + this.w;
                if (Float.compare(fAbs2, fAbs) > 1) {
                    break;
                }
                boolean z = !h() ? fL2 - fL >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fL2 - fL <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (Float.compare(fAbs2, fAbs) < 0) {
                    this.H = i2;
                } else {
                    if (Float.compare(fAbs2, fAbs) != 0) {
                        continue;
                    } else {
                        if (Math.abs(fL2 - fL) < this.q) {
                            this.H = -1;
                            return false;
                        }
                        if (z) {
                            this.H = i2;
                        }
                    }
                }
                fAbs = fAbs2;
            }
            if (this.H == -1) {
                return false;
            }
        }
        return true;
    }

    public final void o(com.google.android.material.tooltip.a aVar, float f2) {
        String str = String.format(((float) ((int) f2)) == f2 ? "%.0f" : ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Float.valueOf(f2));
        if (!TextUtils.equals(aVar.x, str)) {
            aVar.x = str;
            aVar.A.f22193d = true;
            aVar.invalidateSelf();
        }
        int iL = (this.w + ((int) (l(f2) * this.M))) - (aVar.getIntrinsicWidth() / 2);
        int iA = a() - (this.A + this.y);
        aVar.setBounds(iL, iA - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + iL, iA);
        Rect rect = new Rect(aVar.getBounds());
        com.google.android.material.internal.b.b(com.facebook.appevents.c.w(this), this, rect);
        aVar.setBounds(rect);
        ViewGroup viewGroupW = com.facebook.appevents.c.w(this);
        ((ViewOverlay) (viewGroupW == null ? null : new com.google.android.material.internal.l(viewGroupW)).b).add(aVar);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (com.google.android.material.tooltip.a aVar : this.f22395k) {
            ViewGroup viewGroupW = com.facebook.appevents.c.w(this);
            if (viewGroupW == null) {
                aVar.getClass();
            } else {
                aVar.getClass();
                int[] iArr = new int[2];
                viewGroupW.getLocationOnScreen(iArr);
                aVar.I = iArr[0];
                viewGroupW.getWindowVisibleDisplayFrame(aVar.C);
                viewGroupW.addOnLayoutChangeListener(aVar.B);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        androidx.core.provider.a aVar = this.f22393i;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
        this.n = false;
        for (com.google.android.material.tooltip.a aVar2 : this.f22395k) {
            ViewGroup viewGroupW = com.facebook.appevents.c.w(this);
            com.google.android.material.internal.l lVar = viewGroupW == null ? null : new com.google.android.material.internal.l(viewGroupW);
            if (lVar != null) {
                ((ViewOverlay) lVar.b).remove(aVar2);
                ViewGroup viewGroupW2 = com.facebook.appevents.c.w(this);
                if (viewGroupW2 == null) {
                    aVar2.getClass();
                } else {
                    viewGroupW2.removeOnLayoutChangeListener(aVar2.B);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.O) {
            u();
            i();
        }
        super.onDraw(canvas);
        int iA = a();
        int i2 = this.M;
        float[] fArrE = e();
        int i3 = this.w;
        float f2 = i2;
        float f3 = (fArrE[1] * f2) + i3;
        float f4 = i3 + i2;
        Paint paint = this.f22386a;
        if (f3 < f4) {
            float f5 = iA;
            canvas.drawLine(f3, f5, f4, f5, paint);
        }
        float f6 = this.w;
        float f7 = (fArrE[0] * f2) + f6;
        if (f7 > f6) {
            float f8 = iA;
            canvas.drawLine(f6, f8, f7, f8, paint);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.E) {
            int i4 = this.M;
            float[] fArrE2 = e();
            float f9 = this.w;
            float f10 = i4;
            float f11 = (fArrE2[1] * f10) + f9;
            float f12 = (fArrE2[0] * f10) + f9;
            float f13 = iA;
            canvas.drawLine(f12, f13, f11, f13, this.b);
        }
        if (this.L && this.J > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            float[] fArrE3 = e();
            int iRound = Math.round(fArrE3[0] * ((this.K.length / 2) - 1));
            int iRound2 = Math.round(fArrE3[1] * ((this.K.length / 2) - 1));
            float[] fArr = this.K;
            int i5 = iRound * 2;
            Paint paint2 = this.f22389e;
            canvas.drawPoints(fArr, 0, i5, paint2);
            int i6 = iRound2 * 2;
            canvas.drawPoints(this.K, i5, i6 - i5, this.f22390f);
            float[] fArr2 = this.K;
            canvas.drawPoints(fArr2, i6, fArr2.length - i6, paint2);
        }
        if ((this.D || isFocused()) && isEnabled()) {
            int i7 = this.M;
            if (!(getBackground() instanceof RippleDrawable)) {
                int iL = (int) ((l(((Float) this.G.get(this.I)).floatValue()) * i7) + this.w);
                if (Build.VERSION.SDK_INT < 28) {
                    int i8 = this.z;
                    canvas.clipRect(iL - i8, iA - i8, iL + i8, i8 + iA, Region.Op.UNION);
                }
                canvas.drawCircle(iL, iA, this.z, this.f22388d);
            }
            if (this.H != -1 && this.u != 2) {
                if (!this.n) {
                    this.n = true;
                    ValueAnimator valueAnimatorB = b(true);
                    this.o = valueAnimatorB;
                    this.p = null;
                    valueAnimatorB.start();
                }
                ArrayList arrayList = this.f22395k;
                Iterator it = arrayList.iterator();
                for (int i9 = 0; i9 < this.G.size() && it.hasNext(); i9++) {
                    if (i9 != this.I) {
                        o((com.google.android.material.tooltip.a) it.next(), ((Float) this.G.get(i9)).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.G.size())));
                }
                o((com.google.android.material.tooltip.a) it.next(), ((Float) this.G.get(this.I)).floatValue());
            }
        }
        int i10 = this.M;
        if (!isEnabled()) {
            Iterator it2 = this.G.iterator();
            while (it2.hasNext()) {
                canvas.drawCircle((l(((Float) it2.next()).floatValue()) * i10) + this.w, iA, this.y, this.f22387c);
            }
        }
        for (Float f14 : this.G) {
            canvas.save();
            int iL2 = this.w + ((int) (l(f14.floatValue()) * i10));
            int i11 = this.y;
            canvas.translate(iL2 - i11, iA - i11);
            this.U.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        a aVar = this.f22391g;
        if (!z) {
            this.H = -1;
            d();
            aVar.a(this.I);
            return;
        }
        if (i2 == 1) {
            j(Integer.MAX_VALUE);
        } else if (i2 == 2) {
            j(Integer.MIN_VALUE);
        } else if (i2 == 17) {
            k(Integer.MAX_VALUE);
        } else if (i2 == 66) {
            k(Integer.MIN_VALUE);
        }
        aVar.n(this.I);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i2, keyEvent);
        }
        if (this.G.size() == 1) {
            this.H = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.H == -1) {
            if (i2 != 61) {
                if (i2 == 66) {
                    this.H = this.I;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i2 == 81) {
                    j(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i2 == 69) {
                    j(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i2 != 70) {
                    switch (i2) {
                        case 21:
                            k(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            k(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.H = this.I;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    j(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(j(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(j(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i2, keyEvent);
        }
        boolean zIsLongPress = this.N | keyEvent.isLongPress();
        this.N = zIsLongPress;
        float fRound = this.J;
        if (zIsLongPress) {
            if (fRound == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fRound = 1.0f;
            }
            float f2 = (this.F - this.E) / fRound;
            if (f2 > 20.0f) {
                fRound *= Math.round(f2 / 20.0f);
            }
        } else if (fRound == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fRound = 1.0f;
        }
        if (i2 == 21) {
            if (!h()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i2 == 22) {
            if (h()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i2 == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i2 == 70 || i2 == 81) {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (q(fValueOf.floatValue() + ((Float) this.G.get(this.H)).floatValue(), this.H)) {
                t();
                postInvalidate();
            }
            return true;
        }
        if (i2 != 23) {
            if (i2 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return j(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return j(-1);
                }
                return false;
            }
            if (i2 != 66) {
                return super.onKeyDown(i2, keyEvent);
            }
        }
        this.H = -1;
        d();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        this.N = false;
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(this.t + (this.u == 1 ? ((com.google.android.material.tooltip.a) this.f22395k.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        BaseSlider$SliderState baseSlider$SliderState = (BaseSlider$SliderState) parcelable;
        super.onRestoreInstanceState(baseSlider$SliderState.getSuperState());
        this.E = baseSlider$SliderState.f22381a;
        this.F = baseSlider$SliderState.b;
        p(baseSlider$SliderState.f22382c);
        this.J = baseSlider$SliderState.f22383d;
        if (baseSlider$SliderState.f22384e) {
            requestFocus();
        }
        c();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        BaseSlider$SliderState baseSlider$SliderState = new BaseSlider$SliderState(super.onSaveInstanceState());
        baseSlider$SliderState.f22381a = this.E;
        baseSlider$SliderState.b = this.F;
        baseSlider$SliderState.f22382c = new ArrayList(this.G);
        baseSlider$SliderState.f22383d = this.J;
        baseSlider$SliderState.f22384e = hasFocus();
        return baseSlider$SliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        this.M = Math.max(i2 - (this.w * 2), 0);
        i();
        t();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            float x = motionEvent.getX();
            float f2 = (x - this.w) / this.M;
            this.V = f2;
            float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2);
            this.V = fMax;
            this.V = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i2 = this.q;
                if (actionMasked == 1) {
                    this.D = false;
                    MotionEvent motionEvent2 = this.C;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        float f3 = i2;
                        if (Math.abs(this.C.getX() - motionEvent.getX()) <= f3 && Math.abs(this.C.getY() - motionEvent.getY()) <= f3 && n()) {
                            m();
                        }
                    }
                    if (this.H != -1) {
                        r();
                        this.H = -1;
                        Iterator it = this.f22397m.iterator();
                        if (it.hasNext()) {
                            it.next().getClass();
                            defpackage.e.c();
                            return false;
                        }
                    }
                    d();
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.D) {
                        if (!g() || Math.abs(x - this.B) >= i2) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            m();
                        }
                    }
                    if (n()) {
                        this.D = true;
                        r();
                        t();
                        invalidate();
                    }
                }
            } else {
                this.B = x;
                if (!g()) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (n()) {
                        requestFocus();
                        this.D = true;
                        r();
                        t();
                        invalidate();
                        m();
                    }
                }
            }
            setPressed(this.D);
            this.C = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    public final void p(ArrayList arrayList) {
        ViewGroup viewGroupW;
        int resourceId;
        if (arrayList.isEmpty()) {
            com.google.gson.internal.c.t("At least one value must be set");
            return;
        }
        Collections.sort(arrayList);
        if (this.G.size() == arrayList.size() && this.G.equals(arrayList)) {
            return;
        }
        this.G = arrayList;
        this.O = true;
        this.I = 0;
        t();
        ArrayList<com.google.android.material.tooltip.a> arrayList2 = this.f22395k;
        if (arrayList2.size() > this.G.size()) {
            List<com.google.android.material.tooltip.a> listSubList = arrayList2.subList(this.G.size(), arrayList2.size());
            for (com.google.android.material.tooltip.a aVar : listSubList) {
                WeakHashMap weakHashMap = x0.f10008a;
                if (isAttachedToWindow()) {
                    ViewGroup viewGroupW2 = com.facebook.appevents.c.w(this);
                    com.google.android.material.internal.l lVar = viewGroupW2 == null ? null : new com.google.android.material.internal.l(viewGroupW2);
                    if (lVar != null) {
                        ((ViewOverlay) lVar.b).remove(aVar);
                        ViewGroup viewGroupW3 = com.facebook.appevents.c.w(this);
                        if (viewGroupW3 == null) {
                            aVar.getClass();
                        } else {
                            viewGroupW3.removeOnLayoutChangeListener(aVar.B);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.G.size()) {
            j jVar = this.f22394j;
            RangeSlider rangeSlider = (RangeSlider) jVar.f4174c;
            TypedArray typedArrayD = com.google.android.material.internal.k.d(rangeSlider.getContext(), (AttributeSet) jVar.b, l.Slider, jVar.f4173a, c0, new int[0]);
            Context context = rangeSlider.getContext();
            int resourceId2 = typedArrayD.getResourceId(l.Slider_labelStyle, k.Widget_MaterialComponents_Tooltip);
            com.google.android.material.tooltip.a aVar2 = new com.google.android.material.tooltip.a(context, resourceId2);
            TypedArray typedArrayD2 = com.google.android.material.internal.k.d(aVar2.y, null, l.Tooltip, 0, resourceId2, new int[0]);
            Context context2 = aVar2.y;
            aVar2.H = context2.getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_tooltip_arrowSize);
            m mVarE = aVar2.f22313a.f22301a.e();
            mVarE.f22336k = aVar2.v();
            aVar2.setShapeAppearanceModel(mVarE.a());
            CharSequence text = typedArrayD2.getText(l.Tooltip_android_text);
            boolean zEquals = TextUtils.equals(aVar2.x, text);
            com.google.android.material.internal.i iVar = aVar2.A;
            if (!zEquals) {
                aVar2.x = text;
                iVar.f22193d = true;
                aVar2.invalidateSelf();
            }
            int i2 = l.Tooltip_android_textAppearance;
            iVar.b((!typedArrayD2.hasValue(i2) || (resourceId = typedArrayD2.getResourceId(i2, 0)) == 0) ? null : new com.google.android.material.resources.e(context2, resourceId), context2);
            aVar2.l(ColorStateList.valueOf(typedArrayD2.getColor(l.Tooltip_backgroundTint, androidx.core.graphics.b.c(androidx.core.graphics.b.e(com.facebook.appevents.cloudbridge.c.U(context2, com.google.android.material.b.colorOnBackground, com.google.android.material.tooltip.a.class.getCanonicalName()), 153), androidx.core.graphics.b.e(com.facebook.appevents.cloudbridge.c.U(context2, R.attr.colorBackground, com.google.android.material.tooltip.a.class.getCanonicalName()), 229)))));
            aVar2.q(ColorStateList.valueOf(com.facebook.appevents.cloudbridge.c.U(context2, com.google.android.material.b.colorSurface, com.google.android.material.tooltip.a.class.getCanonicalName())));
            aVar2.D = typedArrayD2.getDimensionPixelSize(l.Tooltip_android_padding, 0);
            aVar2.E = typedArrayD2.getDimensionPixelSize(l.Tooltip_android_minWidth, 0);
            aVar2.F = typedArrayD2.getDimensionPixelSize(l.Tooltip_android_minHeight, 0);
            aVar2.G = typedArrayD2.getDimensionPixelSize(l.Tooltip_android_layout_margin, 0);
            typedArrayD2.recycle();
            typedArrayD.recycle();
            arrayList2.add(aVar2);
            WeakHashMap weakHashMap2 = x0.f10008a;
            if (isAttachedToWindow() && (viewGroupW = com.facebook.appevents.c.w(this)) != null) {
                int[] iArr = new int[2];
                viewGroupW.getLocationOnScreen(iArr);
                aVar2.I = iArr[0];
                viewGroupW.getWindowVisibleDisplayFrame(aVar2.C);
                viewGroupW.addOnLayoutChangeListener(aVar2.B);
            }
        }
        int i3 = arrayList2.size() == 1 ? 0 : 1;
        for (com.google.android.material.tooltip.a aVar3 : arrayList2) {
            aVar3.f22313a.f22309j = i3;
            aVar3.invalidateSelf();
        }
        c();
        postInvalidate();
    }

    public final boolean q(float f2, int i2) {
        if (Math.abs(f2 - ((Float) this.G.get(i2)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float f3 = this.J;
        float fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float minSeparation = f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? getMinSeparation() : 0.0f;
        if (this.W == 0) {
            if (minSeparation != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f4 = (minSeparation - this.w) / this.M;
                float f5 = this.E;
                fA = a1.a(f5, this.F, f4, f5);
            }
            minSeparation = fA;
        }
        if (h()) {
            minSeparation = -minSeparation;
        }
        int i3 = i2 + 1;
        float fFloatValue = i3 >= this.G.size() ? this.F : ((Float) this.G.get(i3)).floatValue() - minSeparation;
        int i4 = i2 - 1;
        float fFloatValue2 = i4 < 0 ? this.E : minSeparation + ((Float) this.G.get(i4)).floatValue();
        if (f2 < fFloatValue2) {
            f2 = fFloatValue2;
        } else if (f2 > fFloatValue) {
            f2 = fFloatValue;
        }
        this.G.set(i2, Float.valueOf(f2));
        this.I = i2;
        for (in.swiggy.android.mvvm.bindingadapters.a aVar : this.f22396l) {
            ((Float) this.G.get(i2)).getClass();
            aVar.a(this, true);
        }
        AccessibilityManager accessibilityManager = this.f22392h;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Runnable runnable = this.f22393i;
            if (runnable == null) {
                this.f22393i = new androidx.core.provider.a(this);
            } else {
                removeCallbacks(runnable);
            }
            androidx.core.provider.a aVar2 = this.f22393i;
            aVar2.b = i2;
            postDelayed(aVar2, 200L);
        }
        return true;
    }

    public final void r() {
        double dRound;
        float f2 = this.V;
        float f3 = this.J;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            int i2 = (int) ((this.F - this.E) / f3);
            dRound = ((double) Math.round(f2 * i2)) / ((double) i2);
        } else {
            dRound = f2;
        }
        if (h()) {
            dRound = 1.0d - dRound;
        }
        float f4 = this.F;
        float f5 = this.E;
        q((float) ((dRound * ((double) (f4 - f5))) + ((double) f5)), this.H);
    }

    public final void s(int i2, Rect rect) {
        int iL = this.w + ((int) (l(((Float) getValues().get(i2)).floatValue()) * this.M));
        int iA = a();
        int i3 = this.y;
        rect.set(iL - i3, iA - i3, iL + i3, iA + i3);
    }

    public void setActiveThumbIndex(int i2) {
        this.H = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public abstract void setHaloRadius(int i2);

    public abstract void setHaloTintList(ColorStateList colorStateList);

    public void setSeparationUnit(int i2) {
        this.W = i2;
    }

    public abstract void setThumbElevation(float f2);

    public abstract void setThumbRadius(int i2);

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f2);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public abstract void setTrackHeight(int i2);

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public abstract void setValues(Float... fArr);

    public final void t() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iL = (int) ((l(((Float) this.G.get(this.I)).floatValue()) * this.M) + this.w);
            int iA = a();
            int i2 = this.z;
            background.setHotspotBounds(iL - i2, iA - i2, iL + i2, iA + i2);
        }
    }

    public final void u() {
        if (this.O) {
            float f2 = this.E;
            float f3 = this.F;
            if (f2 >= f3) {
                defpackage.e.f(androidx.camera.camera2.internal.l.q("valueFrom(", Float.toString(f2), ") must be smaller than valueTo(", Float.toString(this.F), ")"));
                return;
            }
            if (f3 <= f2) {
                defpackage.e.f(androidx.camera.camera2.internal.l.q("valueTo(", Float.toString(f3), ") must be greater than valueFrom(", Float.toString(this.E), ")"));
                return;
            }
            if (this.J > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !v(f3)) {
                defpackage.e.f(androidx.camera.camera2.internal.l.v(defpackage.w.w("The stepSize(", Float.toString(this.J), ") must be 0, or a factor of the valueFrom(", Float.toString(this.E), ")-valueTo("), Float.toString(this.F), ") range"));
                return;
            }
            for (Float f4 : this.G) {
                if (f4.floatValue() < this.E || f4.floatValue() > this.F) {
                    defpackage.e.f(androidx.camera.camera2.internal.l.v(defpackage.w.w("Slider value(", Float.toString(f4.floatValue()), ") must be greater or equal to valueFrom(", Float.toString(this.E), "), and lower or equal to valueTo("), Float.toString(this.F), ")"));
                    return;
                }
                if (this.J > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !v(f4.floatValue())) {
                    defpackage.e.f(androidx.camera.camera2.internal.l.w(defpackage.w.w("Value(", Float.toString(f4.floatValue()), ") must be equal to valueFrom(", Float.toString(this.E), ") plus a multiple of stepSize("), Float.toString(this.J), ") when using stepSize(", Float.toString(this.J), ")"));
                    return;
                }
            }
            float f5 = this.J;
            if (f5 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (((int) f5) != f5) {
                    LogInstrumentation.w("c", "Floating point value used for stepSize(" + f5 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.");
                }
                float f6 = this.E;
                if (((int) f6) != f6) {
                    LogInstrumentation.w("c", "Floating point value used for valueFrom(" + f6 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.");
                }
                float f7 = this.F;
                if (((int) f7) != f7) {
                    LogInstrumentation.w("c", "Floating point value used for valueTo(" + f7 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.");
                }
            }
            this.O = false;
        }
    }

    public final boolean v(float f2) {
        double dDoubleValue = new BigDecimal(Float.toString(f2)).subtract(new BigDecimal(Float.toString(this.E))).divide(new BigDecimal(Float.toString(this.J)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }
}
