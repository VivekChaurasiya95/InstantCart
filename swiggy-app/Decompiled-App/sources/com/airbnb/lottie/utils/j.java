package com.airbnb.lottie.utils;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.foundation.gestures.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final Matrix B = new Matrix();
    public b A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f14557a;
    public k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OffscreenLayer$RenderStrategy f14558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f14559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f14560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f14561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f14562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f14563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f14564i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f14565j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.airbnb.lottie.animation.a f14566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f14567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Canvas f14568m;
    public Rect n;
    public com.airbnb.lottie.animation.a o;
    public Matrix p;
    public float[] q;
    public Bitmap r;
    public Bitmap s;
    public Canvas t;
    public Canvas u;
    public com.airbnb.lottie.animation.a v;
    public BlurMaskFilter w;
    public float x = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public RenderNode y;
    public RenderNode z;

    public static Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    public static boolean d(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    public final RectF b(RectF rectF, b bVar) {
        if (this.f14560e == null) {
            this.f14560e = new RectF();
        }
        if (this.f14562g == null) {
            this.f14562g = new RectF();
        }
        this.f14560e.set(rectF);
        this.f14560e.offsetTo(rectF.left + bVar.b, rectF.top + bVar.f14536c);
        RectF rectF2 = this.f14560e;
        float f2 = bVar.f14535a;
        rectF2.inset(-f2, -f2);
        this.f14562g.set(rectF);
        this.f14560e.union(this.f14562g);
        return this.f14560e;
    }

    public final void c() {
        float f2;
        com.airbnb.lottie.animation.a aVar;
        if (this.f14557a == null || this.b == null || this.q == null || this.f14559d == null) {
            defpackage.e.f("OffscreenBitmap: finish() call without matching start()");
            return;
        }
        int i2 = i.f14556a[this.f14558c.ordinal()];
        if (i2 == 1 || i2 == 2) {
            this.f14557a.restore();
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    if (this.y == null) {
                        defpackage.e.f("RenderNode is not ready; should've been initialized at start() time");
                        return;
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 < 29) {
                        defpackage.e.f("RenderNode not supported but we chose it as render strategy");
                        return;
                    }
                    this.f14557a.save();
                    Canvas canvas = this.f14557a;
                    float[] fArr = this.q;
                    canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                    this.y.endRecording();
                    if (this.b.h()) {
                        Canvas canvas2 = this.f14557a;
                        b bVar = (b) this.b.f3388c;
                        if (this.y == null || this.z == null) {
                            defpackage.e.f("Cannot render to render node outside a start()/finish() block");
                            return;
                        }
                        if (i3 < 31) {
                            kotlinx.io.a.s("RenderEffect is not supported on API level <31");
                            return;
                        }
                        float[] fArr2 = this.q;
                        float f3 = fArr2 != null ? fArr2[0] : 1.0f;
                        f2 = fArr2 != null ? fArr2[4] : 1.0f;
                        b bVar2 = this.A;
                        if (bVar2 == null || bVar.f14535a != bVar2.f14535a || bVar.b != bVar2.b || bVar.f14536c != bVar2.f14536c || bVar.f14537d != bVar2.f14537d) {
                            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(bVar.f14537d, PorterDuff.Mode.SRC_IN));
                            float f4 = bVar.f14535a;
                            if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                float f5 = ((f3 + f2) * f4) / 2.0f;
                                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(f5, f5, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
                            }
                            this.z.setRenderEffect(renderEffectCreateColorFilterEffect);
                            this.A = bVar;
                        }
                        RectF rectFB = b(this.f14559d, bVar);
                        RectF rectF = new RectF(rectFB.left * f3, rectFB.top * f2, rectFB.right * f3, rectFB.bottom * f2);
                        this.z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
                        RecordingCanvas recordingCanvasBeginRecording = this.z.beginRecording((int) rectF.width(), (int) rectF.height());
                        recordingCanvasBeginRecording.translate((bVar.b * f3) + (-rectF.left), (bVar.f14536c * f2) + (-rectF.top));
                        recordingCanvasBeginRecording.drawRenderNode(this.y);
                        this.z.endRecording();
                        canvas2.save();
                        canvas2.translate(rectF.left, rectF.top);
                        canvas2.drawRenderNode(this.z);
                        canvas2.restore();
                    }
                    this.f14557a.drawRenderNode(this.y);
                    this.f14557a.restore();
                }
            } else {
                if (this.f14567l == null) {
                    defpackage.e.f("Bitmap is not ready; should've been initialized at start() time");
                    return;
                }
                if (this.b.h()) {
                    Canvas canvas3 = this.f14557a;
                    b bVar3 = (b) this.b.f3388c;
                    RectF rectF2 = this.f14559d;
                    if (rectF2 == null || this.f14567l == null) {
                        defpackage.e.f("Cannot render to bitmap outside a start()/finish() block");
                        return;
                    }
                    RectF rectFB2 = b(rectF2, bVar3);
                    if (this.f14561f == null) {
                        this.f14561f = new Rect();
                    }
                    this.f14561f.set((int) Math.floor(rectFB2.left), (int) Math.floor(rectFB2.top), (int) Math.ceil(rectFB2.right), (int) Math.ceil(rectFB2.bottom));
                    float[] fArr3 = this.q;
                    float f6 = fArr3 != null ? fArr3[0] : 1.0f;
                    f2 = fArr3 != null ? fArr3[4] : 1.0f;
                    if (this.f14563h == null) {
                        this.f14563h = new RectF();
                    }
                    this.f14563h.set(rectFB2.left * f6, rectFB2.top * f2, rectFB2.right * f6, rectFB2.bottom * f2);
                    if (this.f14564i == null) {
                        this.f14564i = new Rect();
                    }
                    this.f14564i.set(0, 0, Math.round(this.f14563h.width()), Math.round(this.f14563h.height()));
                    if (d(this.r, this.f14563h)) {
                        Bitmap bitmap = this.r;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        Bitmap bitmap2 = this.s;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.r = a(this.f14563h, Bitmap.Config.ARGB_8888);
                        this.s = a(this.f14563h, Bitmap.Config.ALPHA_8);
                        this.t = new Canvas(this.r);
                        this.u = new Canvas(this.s);
                    } else {
                        Canvas canvas4 = this.t;
                        if (canvas4 == null || this.u == null || (aVar = this.o) == null) {
                            defpackage.e.f("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                            return;
                        } else {
                            canvas4.drawRect(this.f14564i, aVar);
                            this.u.drawRect(this.f14564i, this.o);
                        }
                    }
                    if (this.s == null) {
                        defpackage.e.f("Expected to have allocated a shadow mask bitmap");
                        return;
                    }
                    if (this.v == null) {
                        this.v = new com.airbnb.lottie.animation.a(1, 0);
                    }
                    RectF rectF3 = this.f14559d;
                    this.u.drawBitmap(this.f14567l, Math.round((rectF3.left - rectFB2.left) * f6), Math.round((rectF3.top - rectFB2.top) * f2), (Paint) null);
                    if (this.w == null || this.x != bVar3.f14535a) {
                        float f7 = ((f6 + f2) * bVar3.f14535a) / 2.0f;
                        if (f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            this.w = new BlurMaskFilter(f7, BlurMaskFilter.Blur.NORMAL);
                        } else {
                            this.w = null;
                        }
                        this.x = bVar3.f14535a;
                    }
                    this.v.setColor(bVar3.f14537d);
                    float f8 = bVar3.f14535a;
                    com.airbnb.lottie.animation.a aVar2 = this.v;
                    if (f8 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        aVar2.setMaskFilter(this.w);
                    } else {
                        aVar2.setMaskFilter(null);
                    }
                    this.v.setFilterBitmap(true);
                    this.t.drawBitmap(this.s, Math.round(bVar3.b * f6), Math.round(bVar3.f14536c * f2), this.v);
                    canvas3.drawBitmap(this.r, this.f14564i, this.f14561f, this.f14566k);
                }
                if (this.n == null) {
                    this.n = new Rect();
                }
                this.n.set(0, 0, (int) (this.f14559d.width() * this.q[0]), (int) (this.f14559d.height() * this.q[4]));
                this.f14557a.drawBitmap(this.f14567l, this.n, this.f14559d, this.f14566k);
            }
        }
        this.f14557a = null;
    }

    public final Canvas e(Canvas canvas, RectF rectF, k0 k0Var) {
        OffscreenLayer$RenderStrategy offscreenLayer$RenderStrategy;
        if (this.f14557a != null) {
            defpackage.e.f("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
            return null;
        }
        if (this.q == null) {
            this.q = new float[9];
        }
        if (this.p == null) {
            this.p = new Matrix();
        }
        canvas.getMatrix(this.p);
        this.p.getValues(this.q);
        float[] fArr = this.q;
        float f2 = fArr[0];
        float f3 = fArr[4];
        if (this.f14565j == null) {
            this.f14565j = new RectF();
        }
        this.f14565j.set(rectF.left * f2, rectF.top * f3, rectF.right * f2, rectF.bottom * f3);
        this.f14557a = canvas;
        this.b = k0Var;
        if (k0Var.b >= 255 && !k0Var.h()) {
            offscreenLayer$RenderStrategy = OffscreenLayer$RenderStrategy.DIRECT;
        } else if (k0Var.h()) {
            int i2 = Build.VERSION.SDK_INT;
            offscreenLayer$RenderStrategy = (i2 < 29 || !canvas.isHardwareAccelerated() || i2 <= 31) ? OffscreenLayer$RenderStrategy.BITMAP : OffscreenLayer$RenderStrategy.RENDER_NODE;
        } else {
            offscreenLayer$RenderStrategy = OffscreenLayer$RenderStrategy.SAVE_LAYER;
        }
        this.f14558c = offscreenLayer$RenderStrategy;
        if (this.f14559d == null) {
            this.f14559d = new RectF();
        }
        this.f14559d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f14566k == null) {
            this.f14566k = new com.airbnb.lottie.animation.a();
        }
        this.f14566k.reset();
        int i3 = i.f14556a[this.f14558c.ordinal()];
        if (i3 == 1) {
            canvas.save();
            return canvas;
        }
        if (i3 == 2) {
            this.f14566k.setAlpha(k0Var.b);
            this.f14566k.setColorFilter(null);
            k.f(canvas, rectF, this.f14566k);
            return canvas;
        }
        Matrix matrix = B;
        if (i3 == 3) {
            if (this.o == null) {
                com.airbnb.lottie.animation.a aVar = new com.airbnb.lottie.animation.a();
                this.o = aVar;
                aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (d(this.f14567l, this.f14565j)) {
                Bitmap bitmap = this.f14567l;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.f14567l = a(this.f14565j, Bitmap.Config.ARGB_8888);
                this.f14568m = new Canvas(this.f14567l);
            } else {
                Canvas canvas2 = this.f14568m;
                if (canvas2 == null) {
                    defpackage.e.f("If needNewBitmap() returns true, we should have a canvas ready");
                    return null;
                }
                canvas2.setMatrix(matrix);
                this.f14568m.drawRect(-1.0f, -1.0f, this.f14565j.width() + 1.0f, this.f14565j.height() + 1.0f, this.o);
            }
            androidx.core.graphics.d.b(this.f14566k, null);
            this.f14566k.setColorFilter(null);
            this.f14566k.setAlpha(k0Var.b);
            Canvas canvas3 = this.f14568m;
            canvas3.scale(f2, f3);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (i3 != 4) {
            kotlinx.io.a.s("Invalid render strategy for OffscreenLayer");
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            defpackage.e.f("RenderNode not supported but we chose it as render strategy");
            return null;
        }
        if (this.y == null) {
            this.y = new RenderNode("OffscreenLayer.main");
        }
        if (k0Var.h() && this.z == null) {
            this.z = new RenderNode("OffscreenLayer.shadow");
            this.A = null;
        }
        this.y.setAlpha(k0Var.b / 255.0f);
        if (k0Var.h()) {
            RenderNode renderNode = this.z;
            if (renderNode == null) {
                defpackage.e.f("Must initialize shadowRenderNode when we have shadow");
                return null;
            }
            renderNode.setAlpha(k0Var.b / 255.0f);
        }
        this.y.setHasOverlappingRendering(true);
        RenderNode renderNode2 = this.y;
        RectF rectF2 = this.f14565j;
        renderNode2.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.y.beginRecording((int) this.f14565j.width(), (int) this.f14565j.height());
        recordingCanvasBeginRecording.setMatrix(matrix);
        recordingCanvasBeginRecording.scale(f2, f3);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
