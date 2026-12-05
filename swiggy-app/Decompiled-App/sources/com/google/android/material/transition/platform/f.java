package com.google.android.material.transition.platform;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.PathMotion;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.widget.a1;
import androidx.camera.core.imagecapture.k;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import com.google.android.material.shape.q;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends Drawable {
    public final androidx.appcompat.view.f A;
    public final a B;
    public final c C;
    public com.google.android.exoplayer2.metadata.id3.a D;
    public androidx.core.content.res.a E;
    public RectF F;
    public float G;
    public float H;
    public float I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f22584a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f22585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f22587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f22588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f22589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f22590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f22591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f22592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f22593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f22594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f22595m;
    public final k n;
    public final PathMeasure o;
    public final float p;
    public final float[] q;
    public final boolean r;
    public final float s;
    public final float t;
    public final boolean u;
    public final i v;
    public final RectF w;
    public final RectF x;
    public final RectF y;
    public final RectF z;

    public f(PathMotion pathMotion, View view, RectF rectF, o oVar, float f2, View view2, RectF rectF2, o oVar2, float f3, int i2, boolean z, boolean z2, a aVar, c cVar, androidx.appcompat.view.f fVar) {
        Paint paint = new Paint();
        this.f22591i = paint;
        Paint paint2 = new Paint();
        this.f22592j = paint2;
        Paint paint3 = new Paint();
        this.f22593k = paint3;
        this.f22594l = new Paint();
        Paint paint4 = new Paint();
        this.f22595m = paint4;
        this.n = new k();
        this.q = new float[]{rectF.centerX(), rectF.top};
        i iVar = new i();
        this.v = iVar;
        Paint paint5 = new Paint();
        new Path();
        this.f22584a = view;
        this.b = rectF;
        this.f22585c = oVar;
        this.f22586d = f2;
        this.f22587e = view2;
        this.f22588f = rectF2;
        this.f22589g = oVar2;
        this.f22590h = f3;
        this.r = z;
        this.u = z2;
        this.B = aVar;
        this.C = cVar;
        this.A = fVar;
        WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.s = displayMetrics.widthPixels;
        this.t = displayMetrics.heightPixels;
        paint.setColor(0);
        paint2.setColor(0);
        paint3.setColor(0);
        iVar.l(ColorStateList.valueOf(0));
        iVar.o();
        iVar.v = false;
        iVar.n(-7829368);
        RectF rectF3 = new RectF(rectF);
        this.w = rectF3;
        this.x = new RectF(rectF3);
        RectF rectF4 = new RectF(rectF3);
        this.y = rectF4;
        this.z = new RectF(rectF4);
        PointF pointF = new PointF(rectF.centerX(), rectF.top);
        PointF pointF2 = new PointF(rectF2.centerX(), rectF2.top);
        PathMeasure pathMeasure = new PathMeasure(pathMotion.getPath(pointF.x, pointF.y, pointF2.x, pointF2.y), false);
        this.o = pathMeasure;
        this.p = pathMeasure.getLength();
        paint4.setStyle(Paint.Style.FILL);
        RectF rectF5 = h.f22608a;
        paint4.setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2, i2, Shader.TileMode.CLAMP));
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeWidth(10.0f);
        d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void a(Canvas canvas) {
        c(canvas, this.f22593k);
        Rect bounds = getBounds();
        RectF rectF = this.y;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = this.E.b;
        int i2 = this.D.b;
        if (i2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(f2, f3);
        canvas.scale(f4, f4);
        if (i2 < 255) {
            RectF rectF2 = h.f22608a;
            rectF2.set(bounds);
            canvas.saveLayerAlpha(rectF2, i2);
        }
        this.f22587e.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final void b(Canvas canvas) {
        c(canvas, this.f22592j);
        Rect bounds = getBounds();
        RectF rectF = this.w;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = this.E.f9711a;
        int i2 = this.D.f18010a;
        if (i2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(f2, f3);
        canvas.scale(f4, f4);
        if (i2 < 255) {
            RectF rectF2 = h.f22608a;
            rectF2.set(bounds);
            canvas.saveLayerAlpha(rectF2, i2);
        }
        this.f22584a.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public final void c(Canvas canvas, Paint paint) {
        if (paint.getColor() == 0 || paint.getAlpha() <= 0) {
            return;
        }
        canvas.drawRect(getBounds(), paint);
    }

    public final void d(float f2) {
        float f3;
        float f4;
        float f5;
        this.I = f2;
        this.f22595m.setAlpha((int) (this.r ? h.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 255.0f, f2) : h.e(255.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2)));
        float f6 = this.p;
        PathMeasure pathMeasure = this.o;
        float[] fArr = this.q;
        pathMeasure.getPosTan(f6 * f2, fArr, null);
        float fA = fArr[0];
        float fA2 = fArr[1];
        if (f2 > 1.0f || f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (f2 > 1.0f) {
                f4 = (f2 - 1.0f) / 0.00999999f;
                f3 = 0.99f;
            } else {
                f3 = 0.01f;
                f4 = (f2 / 0.01f) * (-1.0f);
            }
            pathMeasure.getPosTan(f6 * f3, fArr, null);
            float f7 = fArr[0];
            float f8 = fArr[1];
            fA = a1.a(fA, f7, f4, fA);
            fA2 = a1.a(fA2, f8, f4, fA2);
        }
        float f9 = fA2;
        float f10 = fA;
        androidx.appcompat.view.f fVar = this.A;
        androidx.compose.material.pullrefresh.a aVar = (androidx.compose.material.pullrefresh.a) fVar.f369c;
        androidx.compose.material.pullrefresh.a aVar2 = (androidx.compose.material.pullrefresh.a) fVar.b;
        androidx.compose.material.pullrefresh.a aVar3 = (androidx.compose.material.pullrefresh.a) fVar.f370d;
        float f11 = aVar.f5831a;
        float f12 = ((androidx.compose.material.pullrefresh.a) fVar.f369c).b;
        RectF rectF = this.b;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        RectF rectF2 = this.f22588f;
        androidx.core.content.res.a aVarL = this.C.l(f2, f11, f12, fWidth, fHeight, rectF2.width(), rectF2.height());
        this.E = aVarL;
        float f13 = aVarL.f9712c / 2.0f;
        float f14 = aVarL.f9713d + f9;
        RectF rectF3 = this.w;
        rectF3.set(f10 - f13, f9, f13 + f10, f14);
        androidx.core.content.res.a aVar4 = this.E;
        float f15 = aVar4.f9714e / 2.0f;
        float f16 = aVar4.f9715f + f9;
        RectF rectF4 = this.y;
        rectF4.set(f10 - f15, f9, f15 + f10, f16);
        RectF rectF5 = this.x;
        rectF5.set(rectF3);
        RectF rectF6 = this.z;
        rectF6.set(rectF4);
        float f17 = aVar3.f5831a;
        float f18 = aVar3.b;
        androidx.core.content.res.a aVar5 = this.E;
        c cVar = this.C;
        boolean zA = cVar.a(aVar5);
        RectF rectF7 = zA ? rectF5 : rectF6;
        float f19 = h.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, f17, f18, f2, false);
        if (!zA) {
            f19 = 1.0f - f19;
        }
        cVar.b(rectF7, f19, this.E);
        this.F = new RectF(Math.min(rectF5.left, rectF6.left), Math.min(rectF5.top, rectF6.top), Math.max(rectF5.right, rectF6.right), Math.max(rectF5.bottom, rectF6.bottom));
        androidx.compose.material.pullrefresh.a aVar6 = (androidx.compose.material.pullrefresh.a) fVar.f371e;
        k kVar = this.n;
        Path path = (Path) kVar.f1367e;
        Path path2 = (Path) kVar.f1366d;
        float f20 = aVar6.f5831a;
        float f21 = aVar6.b;
        o oVarA = this.f22585c;
        if (f2 < f20) {
            f5 = f2;
        } else {
            o oVar = this.f22589g;
            if (f2 > f21) {
                f5 = f2;
                oVarA = oVar;
            } else {
                com.google.android.material.shape.c cVar2 = oVarA.f22342e;
                com.google.android.material.shape.c cVar3 = oVarA.f22345h;
                com.google.android.material.shape.c cVar4 = oVarA.f22344g;
                com.google.android.material.shape.c cVar5 = oVarA.f22343f;
                m mVarE = ((cVar2.a(rectF3) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && cVar5.a(rectF3) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && cVar4.a(rectF3) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && cVar3.a(rectF3) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? oVar : oVarA).e();
                mVarE.f22330e = new com.google.android.material.shape.a(h.f(oVarA.f22342e.a(rectF3), oVar.f22342e.a(rectF6), f20, f21, f2, false));
                mVarE.f22331f = new com.google.android.material.shape.a(h.f(cVar5.a(rectF3), oVar.f22343f.a(rectF6), f20, f21, f2, false));
                mVarE.f22333h = new com.google.android.material.shape.a(h.f(cVar3.a(rectF3), oVar.f22345h.a(rectF6), f20, f21, f2, false));
                f5 = f2;
                mVarE.f22332g = new com.google.android.material.shape.a(h.f(cVar4.a(rectF3), oVar.f22344g.a(rectF6), f20, f21, f5, false));
                oVarA = mVarE.a();
            }
        }
        kVar.f1368f = oVarA;
        ((q) kVar.b).a(oVarA, 1.0f, rectF5, null, path2);
        ((q) kVar.b).a((o) kVar.f1368f, 1.0f, rectF6, null, path);
        ((Path) kVar.f1365c).op(path2, path, Path.Op.UNION);
        this.G = h.e(this.f22586d, this.f22590h, f5);
        float fCenterX = ((this.F.centerX() / (this.s / 2.0f)) - 1.0f) * 0.3f;
        float fCenterY = (this.F.centerY() / this.t) * 1.5f;
        float f22 = this.G;
        float f23 = (int) (fCenterY * f22);
        this.H = f23;
        this.f22594l.setShadowLayer(f22, (int) (fCenterX * f22), f23, 754974720);
        this.D = this.B.k(f5, aVar2.f5831a, aVar2.b);
        Paint paint = this.f22592j;
        if (paint.getColor() != 0) {
            paint.setAlpha(this.D.f18010a);
        }
        Paint paint2 = this.f22593k;
        if (paint2.getColor() != 0) {
            paint2.setAlpha(this.D.b);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = this.f22595m;
        if (paint.getAlpha() > 0) {
            canvas.drawRect(getBounds(), paint);
        }
        boolean z = this.u;
        k kVar = this.n;
        if (z && this.G > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            canvas.save();
            canvas.clipPath((Path) kVar.f1365c, Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                o oVar = (o) kVar.f1368f;
                boolean zD = oVar.d(this.F);
                Paint paint2 = this.f22594l;
                if (zD) {
                    float fA = oVar.f22342e.a(this.F);
                    canvas.drawRoundRect(this.F, fA, fA, paint2);
                } else {
                    canvas.drawPath((Path) kVar.f1365c, paint2);
                }
            } else {
                RectF rectF = this.F;
                int i2 = (int) rectF.left;
                int i3 = (int) rectF.top;
                int i4 = (int) rectF.right;
                int i5 = (int) rectF.bottom;
                i iVar = this.v;
                iVar.setBounds(i2, i3, i4, i5);
                iVar.k(this.G);
                iVar.p((int) this.H);
                iVar.setShapeAppearanceModel((o) kVar.f1368f);
                iVar.draw(canvas);
            }
            canvas.restore();
        }
        canvas.clipPath((Path) kVar.f1365c);
        c(canvas, this.f22591i);
        if (this.D.f18011c) {
            b(canvas);
            a(canvas);
        } else {
            a(canvas);
            b(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        throw new UnsupportedOperationException("Setting alpha on is not supported");
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException("Setting a color filter is not supported");
    }
}
