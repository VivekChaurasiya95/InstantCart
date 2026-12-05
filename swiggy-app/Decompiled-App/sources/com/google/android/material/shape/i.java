package com.google.android.material.shape;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class i extends Drawable implements z {
    public static final Paint w = new Paint(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f22313a;
    public final x[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x[] f22314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f22315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f22317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f22318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f22319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f22320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f22321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f22322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f22323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o f22324m;
    public final Paint n;
    public final Paint o;
    public final com.google.android.material.shadow.a p;
    public final androidx.appcompat.app.w q;
    public final q r;
    public PorterDuffColorFilter s;
    public PorterDuffColorFilter t;
    public final RectF u;
    public boolean v;

    public i(h hVar) {
        this.b = new x[4];
        this.f22314c = new x[4];
        this.f22315d = new BitSet(8);
        this.f22317f = new Matrix();
        this.f22318g = new Path();
        this.f22319h = new Path();
        this.f22320i = new RectF();
        this.f22321j = new RectF();
        this.f22322k = new Region();
        this.f22323l = new Region();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.o = paint2;
        this.p = new com.google.android.material.shadow.a();
        this.r = Looper.getMainLooper().getThread() == Thread.currentThread() ? p.f22350a : new q();
        this.u = new RectF();
        this.v = true;
        this.f22313a = hVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = w;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        s();
        r(getState());
        this.q = new androidx.appcompat.app.w(this);
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        h hVar = this.f22313a;
        this.r.a(hVar.f22301a, hVar.f22308i, rectF, this.q, path);
        if (this.f22313a.f22307h != 1.0f) {
            Matrix matrix = this.f22317f;
            matrix.reset();
            float f2 = this.f22313a.f22307h;
            matrix.setScale(f2, f2, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.u, true);
    }

    public final int c(int i2) {
        h hVar = this.f22313a;
        float f2 = hVar.f22312m + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO + hVar.f22311l;
        com.google.android.material.elevation.a aVar = hVar.b;
        return aVar != null ? aVar.a(f2, i2) : i2;
    }

    public final void d(Canvas canvas) {
        if (this.f22315d.cardinality() > 0) {
            LogInstrumentation.w("i", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i2 = this.f22313a.p;
        Path path = this.f22318g;
        com.google.android.material.shadow.a aVar = this.p;
        if (i2 != 0) {
            canvas.drawPath(path, aVar.f22290a);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            x xVar = this.b[i3];
            int i4 = this.f22313a.o;
            Matrix matrix = x.f22373a;
            xVar.a(matrix, aVar, i4, canvas);
            this.f22314c[i3].a(matrix, aVar, this.f22313a.o, canvas);
        }
        if (this.v) {
            int iSin = (int) (Math.sin(Math.toRadians(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) * ((double) this.f22313a.p));
            int iCos = (int) (Math.cos(Math.toRadians(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) * ((double) this.f22313a.p));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, w);
            canvas.translate(iSin, iCos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF;
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.s;
        Paint paint2 = this.n;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i2 = this.f22313a.f22310k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        Paint paint3 = this.o;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.f22313a.f22309j);
        int alpha2 = paint3.getAlpha();
        int i3 = this.f22313a.f22310k;
        paint3.setAlpha(((i3 + (i3 >>> 7)) * alpha2) >>> 8);
        boolean z = this.f22316e;
        RectF rectF2 = this.f22321j;
        float strokeWidth = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Path path = this.f22319h;
        Path path2 = this.f22318g;
        if (z) {
            o oVarF = this.f22313a.f22301a.f(new g(-(h() ? paint3.getStrokeWidth() / 2.0f : 0.0f)));
            this.f22324m = oVarF;
            float f2 = this.f22313a.f22308i;
            rectF2.set(f());
            float strokeWidth2 = h() ? paint3.getStrokeWidth() / 2.0f : 0.0f;
            rectF2.inset(strokeWidth2, strokeWidth2);
            rectF = rectF2;
            this.r.a(oVarF, f2, rectF, null, path);
            b(f(), path2);
            this.f22316e = false;
        } else {
            rectF = rectF2;
        }
        h hVar = this.f22313a;
        int i4 = hVar.n;
        if (i4 != 1 && hVar.o > 0 && (i4 == 2 || (!j() && !path2.isConvex() && Build.VERSION.SDK_INT < 29))) {
            canvas.save();
            canvas.translate((int) (((double) this.f22313a.p) * Math.sin(Math.toRadians(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))), (int) (((double) this.f22313a.p) * Math.cos(Math.toRadians(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))));
            if (this.v) {
                RectF rectF3 = this.u;
                int iWidth = (int) (rectF3.width() - getBounds().width());
                int iHeight = (int) (rectF3.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    defpackage.e.f("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(androidx.compose.ui.unit.a.a(this.f22313a.o, 2, (int) rectF3.width(), iWidth), androidx.compose.ui.unit.a.a(this.f22313a.o, 2, (int) rectF3.height(), iHeight), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f3 = (getBounds().left - this.f22313a.o) - iWidth;
                float f4 = (getBounds().top - this.f22313a.o) - iHeight;
                canvas2.translate(-f3, -f4);
                d(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                bitmapCreateBitmap.recycle();
                canvas.restore();
            } else {
                d(canvas);
                canvas.restore();
            }
        }
        h hVar2 = this.f22313a;
        Paint.Style style = hVar2.q;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint2, path2, hVar2.f22301a, f());
        }
        if (h()) {
            o oVar = this.f22324m;
            rectF.set(f());
            if (h()) {
                strokeWidth = paint3.getStrokeWidth() / 2.0f;
            }
            rectF.inset(strokeWidth, strokeWidth);
            paint = paint3;
            e(canvas, paint, path, oVar, rectF);
        } else {
            paint = paint3;
        }
        paint2.setAlpha(alpha);
        paint.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, o oVar, RectF rectF) {
        if (!oVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = oVar.f22343f.a(rectF) * this.f22313a.f22308i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public final RectF f() {
        Rect bounds = getBounds();
        RectF rectF = this.f22320i;
        rectF.set(bounds);
        return rectF;
    }

    public final float g() {
        return this.f22313a.f22301a.f22342e.a(f());
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f22313a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f22313a.n == 2) {
            return;
        }
        if (j()) {
            outline.setRoundRect(getBounds(), g() * this.f22313a.f22308i);
            return;
        }
        RectF rectFF = f();
        Path path = this.f22318g;
        b(rectFF, path);
        if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f22313a.f22306g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // com.google.android.material.shape.z
    public final o getShapeAppearanceModel() {
        return this.f22313a.f22301a;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f22322k;
        region.set(bounds);
        RectF rectFF = f();
        Path path = this.f22318g;
        b(rectFF, path);
        Region region2 = this.f22323l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        Paint.Style style = this.f22313a.q;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.o.getStrokeWidth() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void i(Context context) {
        this.f22313a.b = new com.google.android.material.elevation.a(context);
        t();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f22316e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f22313a.f22304e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f22313a.getClass();
        ColorStateList colorStateList2 = this.f22313a.f22303d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f22313a.f22302c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final boolean j() {
        return this.f22313a.f22301a.d(f());
    }

    public final void k(float f2) {
        h hVar = this.f22313a;
        if (hVar.f22312m != f2) {
            hVar.f22312m = f2;
            t();
        }
    }

    public final void l(ColorStateList colorStateList) {
        h hVar = this.f22313a;
        if (hVar.f22302c != colorStateList) {
            hVar.f22302c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void m(float f2) {
        h hVar = this.f22313a;
        if (hVar.f22308i != f2) {
            hVar.f22308i = f2;
            this.f22316e = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        h hVar = this.f22313a;
        h hVar2 = new h();
        hVar2.f22302c = null;
        hVar2.f22303d = null;
        hVar2.f22304e = null;
        hVar2.f22305f = PorterDuff.Mode.SRC_IN;
        hVar2.f22306g = null;
        hVar2.f22307h = 1.0f;
        hVar2.f22308i = 1.0f;
        hVar2.f22310k = 255;
        hVar2.f22311l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        hVar2.f22312m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        hVar2.n = 0;
        hVar2.o = 0;
        hVar2.p = 0;
        hVar2.q = Paint.Style.FILL_AND_STROKE;
        hVar2.f22301a = hVar.f22301a;
        hVar2.b = hVar.b;
        hVar2.f22309j = hVar.f22309j;
        hVar2.f22302c = hVar.f22302c;
        hVar2.f22303d = hVar.f22303d;
        hVar2.f22305f = hVar.f22305f;
        hVar2.f22304e = hVar.f22304e;
        hVar2.f22310k = hVar.f22310k;
        hVar2.f22307h = hVar.f22307h;
        hVar2.p = hVar.p;
        hVar2.n = hVar.n;
        hVar2.f22308i = hVar.f22308i;
        hVar2.f22311l = hVar.f22311l;
        hVar2.f22312m = hVar.f22312m;
        hVar2.o = hVar.o;
        hVar2.q = hVar.q;
        if (hVar.f22306g != null) {
            hVar2.f22306g = new Rect(hVar.f22306g);
        }
        this.f22313a = hVar2;
        return this;
    }

    public final void n(int i2) {
        this.p.a(i2);
        this.f22313a.getClass();
        super.invalidateSelf();
    }

    public final void o() {
        h hVar = this.f22313a;
        if (hVar.n != 2) {
            hVar.n = 2;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f22316e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.h
    public boolean onStateChange(int[] iArr) {
        boolean z = r(iArr) || s();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final void p(int i2) {
        h hVar = this.f22313a;
        if (hVar.p != i2) {
            hVar.p = i2;
            super.invalidateSelf();
        }
    }

    public final void q(ColorStateList colorStateList) {
        h hVar = this.f22313a;
        if (hVar.f22303d != colorStateList) {
            hVar.f22303d = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean r(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f22313a.f22302c == null || color2 == (colorForState2 = this.f22313a.f22302c.getColorForState(iArr, (color2 = (paint2 = this.n).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.f22313a.f22303d == null || color == (colorForState = this.f22313a.f22303d.getColorForState(iArr, (color = (paint = this.o).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean s() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.t;
        h hVar = this.f22313a;
        ColorStateList colorStateList = hVar.f22304e;
        PorterDuff.Mode mode = hVar.f22305f;
        if (colorStateList == null || mode == null) {
            int color = this.n.getColor();
            int iC = c(color);
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(c(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.s = porterDuffColorFilter;
        this.f22313a.getClass();
        this.t = null;
        this.f22313a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.s) && Objects.equals(porterDuffColorFilter3, this.t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        h hVar = this.f22313a;
        if (hVar.f22310k != i2) {
            hVar.f22310k = i2;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f22313a.getClass();
        super.invalidateSelf();
    }

    @Override // com.google.android.material.shape.z
    public final void setShapeAppearanceModel(o oVar) {
        this.f22313a.f22301a = oVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f22313a.f22304e = colorStateList;
        s();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        h hVar = this.f22313a;
        if (hVar.f22305f != mode) {
            hVar.f22305f = mode;
            s();
            super.invalidateSelf();
        }
    }

    public final void t() {
        h hVar = this.f22313a;
        float f2 = hVar.f22312m + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        hVar.o = (int) Math.ceil(0.75f * f2);
        this.f22313a.p = (int) Math.ceil(f2 * 0.25f);
        s();
        super.invalidateSelf();
    }

    public i(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(o.b(context, attributeSet, i2, i3).a());
    }

    public i(o oVar) {
        h hVar = new h();
        hVar.f22302c = null;
        hVar.f22303d = null;
        hVar.f22304e = null;
        hVar.f22305f = PorterDuff.Mode.SRC_IN;
        hVar.f22306g = null;
        hVar.f22307h = 1.0f;
        hVar.f22308i = 1.0f;
        hVar.f22310k = 255;
        hVar.f22311l = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        hVar.f22312m = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        hVar.n = 0;
        hVar.o = 0;
        hVar.p = 0;
        hVar.q = Paint.Style.FILL_AND_STROKE;
        hVar.f22301a = oVar;
        hVar.b = null;
        this(hVar);
    }

    public i() {
        this(new o());
    }
}
