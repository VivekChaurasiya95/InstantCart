package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.app.w;
import com.google.android.material.internal.h;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import com.google.android.material.shape.q;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends i implements Drawable.Callback, h {
    public static final int[] m2 = {R.attr.state_enabled};
    public static final ShapeDrawable n2 = new ShapeDrawable(new OvalShape());
    public float A;
    public float A0;
    public final com.google.android.material.internal.i A1;
    public ColorStateList B;
    public float C;
    public float C0;
    public int C1;
    public ColorStateList D;
    public CharSequence E;
    public boolean F;
    public Drawable G;
    public ColorStateList H;
    public float I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public RippleDrawable M;
    public ColorStateList N;
    public float O;
    public SpannableStringBuilder P;
    public boolean Q;
    public boolean R;
    public Drawable S;
    public ColorStateList T;
    public int T1;
    public com.google.android.material.animation.e U;
    public int U1;
    public com.google.android.material.animation.e V;
    public int V1;
    public float W;
    public int W1;
    public float X;
    public int X1;
    public float Y;
    public boolean Y1;
    public float Z;
    public int Z1;
    public int a2;
    public ColorFilter b2;
    public float c0;
    public final Context c1;
    public PorterDuffColorFilter c2;
    public ColorStateList d2;
    public final Paint e1;
    public PorterDuff.Mode e2;
    public int[] f2;
    public final Paint.FontMetrics g1;
    public ColorStateList g2;
    public WeakReference h2;
    public TextUtils.TruncateAt i2;
    public boolean j2;
    public int k2;
    public boolean l2;
    public float p0;
    public final RectF p1;
    public ColorStateList x;
    public final PointF x1;
    public ColorStateList y;
    public final Path y1;
    public float z;

    public d(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, Chip.u);
        this.A = -1.0f;
        this.e1 = new Paint(1);
        this.g1 = new Paint.FontMetrics();
        this.p1 = new RectF();
        this.x1 = new PointF();
        this.y1 = new Path();
        this.a2 = 255;
        this.e2 = PorterDuff.Mode.SRC_IN;
        this.h2 = new WeakReference(null);
        i(context);
        this.c1 = context;
        com.google.android.material.internal.i iVar = new com.google.android.material.internal.i(this);
        this.A1 = iVar;
        this.E = "";
        iVar.f22191a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = m2;
        setState(iArr);
        if (!Arrays.equals(this.f2, iArr)) {
            this.f2 = iArr;
            if (Z()) {
                C(getState(), iArr);
            }
        }
        this.j2 = true;
        int[] iArr2 = com.google.android.material.ripple.a.f22282a;
        n2.setTint(-1);
    }

    public static boolean A(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void a0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean z(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public final void B() {
        Chip chip = (Chip) this.h2.get();
        if (chip != null) {
            chip.c(chip.p);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean C(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.x;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.C1) : 0);
        boolean state = true;
        if (this.C1 != iC) {
            this.C1 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.y;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.T1) : 0);
        if (this.T1 != iC2) {
            this.T1 = iC2;
            zOnStateChange = true;
        }
        int iC3 = androidx.core.graphics.b.c(iC2, iC);
        if ((this.U1 != iC3) | (this.f22313a.f22302c == null)) {
            this.U1 = iC3;
            l(ColorStateList.valueOf(iC3));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.B;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.V1) : 0;
        if (this.V1 != colorForState) {
            this.V1 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.g2 == null || !com.google.android.material.ripple.a.b(iArr)) ? 0 : this.g2.getColorForState(iArr, this.W1);
        if (this.W1 != colorForState2) {
            this.W1 = colorForState2;
        }
        com.google.android.material.resources.e eVar = this.A1.f22195f;
        int colorForState3 = (eVar == null || (colorStateList = eVar.f22270a) == null) ? 0 : colorStateList.getColorForState(iArr, this.X1);
        if (this.X1 != colorForState3) {
            this.X1 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    if (state2[i2] != 16842912) {
                        i2++;
                    } else if (this.Q) {
                        z = true;
                        break;
                    }
                }
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        if (this.Y1 == z || this.S == null) {
            z2 = false;
        } else {
            float fW = w();
            this.Y1 = z;
            if (fW != w()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.d2;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.Z1) : 0;
        if (this.Z1 != colorForState4) {
            this.Z1 = colorForState4;
            ColorStateList colorStateList6 = this.d2;
            PorterDuff.Mode mode = this.e2;
            this.c2 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (A(this.G)) {
            state |= this.G.setState(iArr);
        }
        if (A(this.S)) {
            state |= this.S.setState(iArr);
        }
        if (A(this.L)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.L.setState(iArr3);
        }
        int[] iArr4 = com.google.android.material.ripple.a.f22282a;
        if (A(this.M)) {
            state |= this.M.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            B();
        }
        return state;
    }

    public final void D(boolean z) {
        if (this.Q != z) {
            this.Q = z;
            float fW = w();
            if (!z && this.Y1) {
                this.Y1 = false;
            }
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void E(Drawable drawable) {
        if (this.S != drawable) {
            float fW = w();
            this.S = drawable;
            float fW2 = w();
            a0(this.S);
            u(this.S);
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (this.R && (drawable = this.S) != null && this.Q) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void G(boolean z) {
        if (this.R != z) {
            boolean zX = X();
            this.R = z;
            boolean zX2 = X();
            if (zX != zX2) {
                Drawable drawable = this.S;
                if (zX2) {
                    u(drawable);
                } else {
                    a0(drawable);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void H(float f2) {
        if (this.A != f2) {
            this.A = f2;
            m mVarE = this.f22313a.f22301a.e();
            mVarE.b(f2);
            setShapeAppearanceModel(mVarE.a());
        }
    }

    public final void I(Drawable drawable) {
        Drawable drawable2 = this.G;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fW = w();
            this.G = drawable != null ? drawable.mutate() : null;
            float fW2 = w();
            a0(drawable2);
            if (Y()) {
                u(this.G);
            }
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void J(float f2) {
        if (this.I != f2) {
            float fW = w();
            this.I = f2;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void K(ColorStateList colorStateList) {
        this.J = true;
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (Y()) {
                this.G.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void L(boolean z) {
        if (this.F != z) {
            boolean zY = Y();
            this.F = z;
            boolean zY2 = Y();
            if (zY != zY2) {
                Drawable drawable = this.G;
                if (zY2) {
                    u(drawable);
                } else {
                    a0(drawable);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (this.l2) {
                q(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(float f2) {
        if (this.C != f2) {
            this.C = f2;
            this.e1.setStrokeWidth(f2);
            if (this.l2) {
                this.f22313a.f22309j = f2;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void O(Drawable drawable) {
        Drawable drawable2 = this.L;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fX = x();
            this.L = drawable != null ? drawable.mutate() : null;
            int[] iArr = com.google.android.material.ripple.a.f22282a;
            this.M = new RippleDrawable(com.google.android.material.ripple.a.a(this.D), this.L, n2);
            float fX2 = x();
            a0(drawable2);
            if (Z()) {
                u(this.L);
            }
            invalidateSelf();
            if (fX != fX2) {
                B();
            }
        }
    }

    public final void P(float f2) {
        if (this.A0 != f2) {
            this.A0 = f2;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void Q(float f2) {
        if (this.O != f2) {
            this.O = f2;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void R(float f2) {
        if (this.p0 != f2) {
            this.p0 = f2;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void S(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (Z()) {
                this.L.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void T(boolean z) {
        if (this.K != z) {
            boolean Z = Z();
            this.K = z;
            boolean Z2 = Z();
            if (Z != Z2) {
                Drawable drawable = this.L;
                if (Z2) {
                    u(drawable);
                } else {
                    a0(drawable);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void U(float f2) {
        if (this.Y != f2) {
            float fW = w();
            this.Y = f2;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void V(float f2) {
        if (this.X != f2) {
            float fW = w();
            this.X = f2;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void W(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            this.g2 = null;
            onStateChange(getState());
        }
    }

    public final boolean X() {
        return this.R && this.S != null && this.Y1;
    }

    public final boolean Y() {
        return this.F && this.G != null;
    }

    public final boolean Z() {
        return this.K && this.L != null;
    }

    @Override // com.google.android.material.shape.i, com.google.android.material.internal.h
    public final void a() {
        B();
        invalidateSelf();
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2;
        Canvas canvas2;
        int iSaveLayerAlpha;
        int i3;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i2 = this.a2) == 0) {
            return;
        }
        if (i2 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z = this.l2;
        Paint paint = this.e1;
        RectF rectF = this.p1;
        if (!z) {
            paint.setColor(this.C1);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (!this.l2) {
            paint.setColor(this.T1);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.b2;
            if (colorFilter == null) {
                colorFilter = this.c2;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (this.l2) {
            super.draw(canvas);
        }
        if (this.C > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !this.l2) {
            paint.setColor(this.V1);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.l2) {
                ColorFilter colorFilter2 = this.b2;
                if (colorFilter2 == null) {
                    colorFilter2 = this.c2;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f2 = bounds.left;
            float f3 = this.C / 2.0f;
            rectF.set(f2 + f3, bounds.top + f3, bounds.right - f3, bounds.bottom - f3);
            float f4 = this.A - (this.C / 2.0f);
            canvas2.drawRoundRect(rectF, f4, f4, paint);
        }
        paint.setColor(this.W1);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.l2) {
            RectF rectF2 = new RectF(bounds);
            com.google.android.material.shape.h hVar = this.f22313a;
            o oVar = hVar.f22301a;
            float f5 = hVar.f22308i;
            w wVar = this.q;
            q qVar = this.r;
            Path path = this.y1;
            qVar.a(oVar, f5, rectF2, wVar, path);
            e(canvas2, paint, path, this.f22313a.f22301a, f());
        } else {
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (Y()) {
            v(bounds, rectF);
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas2.translate(f6, f7);
            this.G.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.G.draw(canvas2);
            canvas2.translate(-f6, -f7);
        }
        if (X()) {
            v(bounds, rectF);
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas2.translate(f8, f9);
            this.S.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.S.draw(canvas2);
            canvas2.translate(-f8, -f9);
        }
        if (this.j2 && this.E != null) {
            PointF pointF = this.x1;
            pointF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.E;
            com.google.android.material.internal.i iVar = this.A1;
            if (charSequence != null) {
                float fW = w() + this.W + this.Z;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fW;
                } else {
                    pointF.x = bounds.right - fW;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = iVar.f22191a;
                Paint.FontMetrics fontMetrics = this.g1;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.E != null) {
                float fW2 = w() + this.W + this.Z;
                float fX = x() + this.C0 + this.c0;
                int layoutDirection = getLayoutDirection();
                int i4 = bounds.left;
                if (layoutDirection == 0) {
                    rectF.left = i4 + fW2;
                    rectF.right = bounds.right - fX;
                } else {
                    rectF.left = i4 + fX;
                    rectF.right = bounds.right - fW2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            com.google.android.material.resources.e eVar = iVar.f22195f;
            TextPaint textPaint2 = iVar.f22191a;
            if (eVar != null) {
                textPaint2.drawableState = getState();
                iVar.f22195f.e(this.c1, textPaint2, iVar.b);
            }
            textPaint2.setTextAlign(align);
            boolean z2 = Math.round(iVar.a(this.E.toString())) > Math.round(rectF.width());
            if (z2) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i3 = iSave;
            } else {
                i3 = 0;
            }
            CharSequence charSequenceEllipsize = this.E;
            if (z2 && this.i2 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.i2);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i3);
            }
        }
        if (Z()) {
            rectF.setEmpty();
            if (Z()) {
                float f10 = this.C0 + this.A0;
                if (getLayoutDirection() == 0) {
                    float f11 = bounds.right - f10;
                    rectF.right = f11;
                    rectF.left = f11 - this.O;
                } else {
                    float f12 = bounds.left + f10;
                    rectF.left = f12;
                    rectF.right = f12 + this.O;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f13 = this.O;
                float f14 = fExactCenterY - (f13 / 2.0f);
                rectF.top = f14;
                rectF.bottom = f14 + f13;
            }
            float f15 = rectF.left;
            float f16 = rectF.top;
            canvas2.translate(f15, f16);
            this.L.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = com.google.android.material.ripple.a.f22282a;
            this.M.setBounds(this.L.getBounds());
            this.M.jumpToCurrentState();
            this.M.draw(canvas2);
            canvas2.translate(-f15, -f16);
        }
        if (this.a2 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a2;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.b2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(x() + this.A1.a(this.E.toString()) + w() + this.W + this.Z + this.c0 + this.C0), this.k2);
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.l2) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.z, this.A);
        } else {
            outline.setRoundRect(bounds, this.A);
            outline2 = outline;
        }
        outline2.setAlpha(this.a2 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (z(this.x) || z(this.y) || z(this.B)) {
            return true;
        }
        com.google.android.material.resources.e eVar = this.A1.f22195f;
        if (eVar == null || (colorStateList = eVar.f22270a) == null || !colorStateList.isStateful()) {
            return (this.R && this.S != null && this.Q) || A(this.G) || A(this.S) || z(this.d2);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i2) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i2);
        if (Y()) {
            zOnLayoutDirectionChanged |= androidx.transition.h.R(this.G, i2);
        }
        if (X()) {
            zOnLayoutDirectionChanged |= androidx.transition.h.R(this.S, i2);
        }
        if (Z()) {
            zOnLayoutDirectionChanged |= androidx.transition.h.R(this.L, i2);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        boolean zOnLevelChange = super.onLevelChange(i2);
        if (Y()) {
            zOnLevelChange |= this.G.setLevel(i2);
        }
        if (X()) {
            zOnLevelChange |= this.S.setLevel(i2);
        }
        if (Z()) {
            zOnLevelChange |= this.L.setLevel(i2);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable, com.google.android.material.internal.h
    public final boolean onStateChange(int[] iArr) {
        if (this.l2) {
            super.onStateChange(iArr);
        }
        return C(iArr, this.f2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j2);
        }
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        if (this.a2 != i2) {
            this.a2 = i2;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.b2 != colorFilter) {
            this.b2 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.d2 != colorStateList) {
            this.d2 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.i, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.e2 != mode) {
            this.e2 = mode;
            ColorStateList colorStateList = this.d2;
            this.c2 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (Y()) {
            visible |= this.G.setVisible(z, z2);
        }
        if (X()) {
            visible |= this.S.setVisible(z, z2);
        }
        if (Z()) {
            visible |= this.L.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.L) {
            if (drawable.isStateful()) {
                drawable.setState(this.f2);
            }
            drawable.setTintList(this.N);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.G;
        if (drawable == drawable2 && this.J) {
            drawable2.setTintList(this.H);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Y() || X()) {
            float f2 = this.W + this.X;
            Drawable drawable = this.Y1 ? this.S : this.G;
            float intrinsicWidth = this.I;
            if (intrinsicWidth <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f3 = rect.left + f2;
                rectF.left = f3;
                rectF.right = f3 + intrinsicWidth;
            } else {
                float f4 = rect.right - f2;
                rectF.right = f4;
                rectF.left = f4 - intrinsicWidth;
            }
            Drawable drawable2 = this.Y1 ? this.S : this.G;
            float fCeil = this.I;
            if (fCeil <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && drawable2 != null) {
                fCeil = (float) Math.ceil(com.facebook.appevents.c.p(this.c1, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float w() {
        if (!Y() && !X()) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f2 = this.X;
        Drawable drawable = this.Y1 ? this.S : this.G;
        float intrinsicWidth = this.I;
        if (intrinsicWidth <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f2 + this.Y;
    }

    public final float x() {
        return Z() ? this.p0 + this.O + this.A0 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final float y() {
        return this.l2 ? g() : this.A;
    }
}
