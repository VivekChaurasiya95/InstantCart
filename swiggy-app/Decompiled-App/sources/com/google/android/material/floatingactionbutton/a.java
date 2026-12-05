package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.google.android.material.shape.o;
import com.google.android.material.shape.p;
import com.google.android.material.shape.q;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Drawable {
    public final Paint b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22141j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22142k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f22143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22144m;
    public o o;
    public ColorStateList p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f22133a = p.f22350a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f22134c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f22135d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f22136e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f22137f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.vectordrawable.graphics.drawable.e f22138g = new androidx.vectordrawable.graphics.drawable.e(this);
    public boolean n = true;

    public a(o oVar) {
        this.o = oVar;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z = this.n;
        Rect rect = this.f22135d;
        Paint paint = this.b;
        if (z) {
            copyBounds(rect);
            float fHeight = this.f22139h / rect.height();
            paint.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rect.top, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rect.bottom, new int[]{androidx.core.graphics.b.c(this.f22140i, this.f22144m), androidx.core.graphics.b.c(this.f22141j, this.f22144m), androidx.core.graphics.b.c(androidx.core.graphics.b.e(this.f22141j, 0), this.f22144m), androidx.core.graphics.b.c(androidx.core.graphics.b.e(this.f22143l, 0), this.f22144m), androidx.core.graphics.b.c(this.f22143l, this.f22144m), androidx.core.graphics.b.c(this.f22142k, this.f22144m)}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f22136e;
        rectF.set(rect);
        com.google.android.material.shape.c cVar = this.o.f22342e;
        Rect bounds = getBounds();
        RectF rectF2 = this.f22137f;
        rectF2.set(bounds);
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        o oVar = this.o;
        rectF2.set(getBounds());
        if (oVar.d(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f22138g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f22139h > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        o oVar = this.o;
        Rect bounds = getBounds();
        RectF rectF = this.f22137f;
        rectF.set(bounds);
        if (oVar.d(rectF)) {
            com.google.android.material.shape.c cVar = this.o.f22342e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f22135d;
        copyBounds(rect);
        RectF rectF2 = this.f22136e;
        rectF2.set(rect);
        o oVar2 = this.o;
        q qVar = this.f22133a;
        Path path = this.f22134c;
        qVar.a(oVar2, 1.0f, rectF2, null, path);
        if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        o oVar = this.o;
        Rect bounds = getBounds();
        RectF rectF = this.f22137f;
        rectF.set(bounds);
        if (!oVar.d(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f22139h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f22144m)) != this.f22144m) {
            this.n = true;
            this.f22144m = colorForState;
        }
        if (this.n) {
            invalidateSelf();
        }
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.b.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
