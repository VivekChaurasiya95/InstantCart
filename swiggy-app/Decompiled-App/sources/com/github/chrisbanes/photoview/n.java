package com.github.chrisbanes.photoview;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PhotoView f16508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final GestureDetector f16509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f16510j;
    public View.OnClickListener p;
    public View.OnLongClickListener q;
    public m r;
    public final com.google.android.gms.auth.api.signin.internal.h w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccelerateDecelerateInterpolator f16502a = new AccelerateDecelerateInterpolator();
    public int b = 200;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16503c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16504d = 1.75f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16505e = 3.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16506f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16507g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f16511k = new Matrix();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f16512l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f16513m = new Matrix();
    public final RectF n = new RectF();
    public final float[] o = new float[9];
    public int s = 2;
    public int t = 2;
    public boolean u = true;
    public ImageView.ScaleType v = ImageView.ScaleType.FIT_CENTER;

    public n(PhotoView photoView) {
        int i2 = 1;
        com.google.android.gms.auth.api.signin.internal.h hVar = new com.google.android.gms.auth.api.signin.internal.h(this, 25);
        this.w = hVar;
        this.f16508h = photoView;
        photoView.setOnTouchListener(this);
        photoView.addOnLayoutChangeListener(this);
        if (photoView.isInEditMode()) {
            return;
        }
        this.f16510j = new b(photoView.getContext(), hVar);
        GestureDetector gestureDetector = new GestureDetector(photoView.getContext(), new androidx.camera.view.impl.a(this, i2));
        this.f16509i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new j(this));
    }

    public final void a() {
        if (b()) {
            this.f16508h.setImageMatrix(c());
        }
    }

    public final boolean b() {
        RectF rectF;
        float f2;
        Matrix matrixC = c();
        PhotoView photoView = this.f16508h;
        Drawable drawable = photoView.getDrawable();
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            rectF = this.n;
            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, intrinsicWidth, intrinsicHeight);
            matrixC.mapRect(rectF);
        } else {
            rectF = null;
        }
        if (rectF == null) {
            return false;
        }
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        if (fHeight <= height) {
            int i2 = k.f16492a[this.v.ordinal()];
            float f4 = rectF.top;
            if (i2 != 2) {
                f2 = (i2 != 3 ? (height - fHeight) / 2.0f : height - fHeight) - f4;
            } else {
                f2 = -f4;
            }
            this.t = 2;
        } else {
            float f5 = rectF.top;
            if (f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                this.t = 0;
                f2 = -f5;
            } else {
                float f6 = rectF.bottom;
                if (f6 < height) {
                    this.t = 1;
                    f2 = height - f6;
                } else {
                    this.t = -1;
                    f2 = 0.0f;
                }
            }
        }
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        if (fWidth <= width) {
            int i3 = k.f16492a[this.v.ordinal()];
            float f7 = rectF.left;
            if (i3 != 2) {
                f3 = (i3 != 3 ? (width - fWidth) / 2.0f : width - fWidth) - f7;
            } else {
                f3 = -f7;
            }
            this.s = 2;
        } else {
            float f8 = rectF.left;
            if (f8 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                this.s = 0;
                f3 = -f8;
            } else {
                float f9 = rectF.right;
                if (f9 < width) {
                    f3 = width - f9;
                    this.s = 1;
                } else {
                    this.s = -1;
                }
            }
        }
        this.f16513m.postTranslate(f3, f2);
        return true;
    }

    public final Matrix c() {
        Matrix matrix = this.f16511k;
        Matrix matrix2 = this.f16512l;
        matrix2.set(matrix);
        matrix2.postConcat(this.f16513m);
        return matrix2;
    }

    public final float d() {
        Matrix matrix = this.f16513m;
        float[] fArr = this.o;
        matrix.getValues(fArr);
        float fPow = (float) Math.pow(fArr[0], 2.0d);
        matrix.getValues(fArr);
        return (float) Math.sqrt(fPow + ((float) Math.pow(fArr[3], 2.0d)));
    }

    public final void e(float f2, float f3, float f4, boolean z) {
        if (f2 < this.f16503c || f2 > this.f16505e) {
            com.google.gson.internal.c.t("Scale must be within the range of minScale and maxScale");
        } else if (z) {
            this.f16508h.post(new l(this, d(), f2, f3, f4));
        } else {
            this.f16513m.setScale(f2, f2, f3, f4);
            a();
        }
    }

    public final void f() {
        boolean z = this.u;
        PhotoView photoView = this.f16508h;
        if (z) {
            g(photoView.getDrawable());
            return;
        }
        Matrix matrix = this.f16513m;
        matrix.reset();
        matrix.postRotate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        a();
        photoView.setImageMatrix(c());
        b();
    }

    public final void g(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        PhotoView photoView = this.f16508h;
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Matrix matrix = this.f16511k;
        matrix.reset();
        float f2 = intrinsicWidth;
        float f3 = width / f2;
        float f4 = intrinsicHeight;
        float f5 = height / f4;
        ImageView.ScaleType scaleType = this.v;
        if (scaleType == ImageView.ScaleType.CENTER) {
            matrix.postTranslate((width - f2) / 2.0f, (height - f4) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f3, f5);
            matrix.postScale(fMax, fMax);
            matrix.postTranslate((width - (f2 * fMax)) / 2.0f, (height - (f4 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f3, f5));
            matrix.postScale(fMin, fMin);
            matrix.postTranslate((width - (f2 * fMin)) / 2.0f, (height - (f4 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f4);
            RectF rectF2 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
            int i2 = k.f16492a[this.v.ordinal()];
            if (i2 == 1) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i2 == 2) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i2 == 3) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i2 == 4) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        Matrix matrix2 = this.f16513m;
        matrix2.reset();
        matrix2.postRotate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        a();
        photoView.setImageMatrix(c());
        b();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i2 == i6 && i3 == i7 && i4 == i8 && i5 == i9) {
            return;
        }
        g(this.f16508h.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        b bVar;
        GestureDetector gestureDetector;
        ScaleGestureDetector scaleGestureDetector;
        boolean zIsInProgress;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (!this.u || ((ImageView) view).getDrawable() == null) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = null;
        if (action != 0) {
            if (action == 1 || action == 3) {
                float fD = d();
                float f2 = this.f16503c;
                PhotoView photoView = this.f16508h;
                RectF rectF2 = this.n;
                if (fD < f2) {
                    b();
                    Matrix matrixC = c();
                    Drawable drawable = photoView.getDrawable();
                    if (drawable != null) {
                        rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        matrixC.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        RectF rectF3 = rectF;
                        view.post(new l(this, d(), this.f16503c, rectF3.centerX(), rectF3.centerY()));
                        z = true;
                    }
                } else if (d() > this.f16505e) {
                    b();
                    Matrix matrixC2 = c();
                    Drawable drawable2 = photoView.getDrawable();
                    if (drawable2 != null) {
                        rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                        matrixC2.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        RectF rectF4 = rectF;
                        view.post(new l(this, d(), this.f16505e, rectF4.centerX(), rectF4.centerY()));
                        z = true;
                    }
                }
            }
            bVar = this.f16510j;
            if (bVar != null) {
                scaleGestureDetector = bVar.f16483c;
                zIsInProgress = scaleGestureDetector.isInProgress();
                z2 = bVar.f16485e;
                try {
                    scaleGestureDetector.onTouchEvent(motionEvent);
                    bVar.a(motionEvent);
                } catch (IllegalArgumentException unused) {
                }
                if (!zIsInProgress || scaleGestureDetector.isInProgress()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z2 || bVar.f16485e) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z3 && z4) {
                    z5 = true;
                }
                this.f16507g = z5;
                z = true;
            }
            gestureDetector = this.f16509i;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return z;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        m mVar = this.r;
        if (mVar != null) {
            ((OverScroller) mVar.f16500d).forceFinished(true);
            this.r = null;
        }
        z = false;
        bVar = this.f16510j;
        if (bVar != null) {
            scaleGestureDetector = bVar.f16483c;
            zIsInProgress = scaleGestureDetector.isInProgress();
            z2 = bVar.f16485e;
            scaleGestureDetector.onTouchEvent(motionEvent);
            bVar.a(motionEvent);
            if (zIsInProgress) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z2) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z3) {
                z5 = true;
            }
            this.f16507g = z5;
            z = true;
        }
        gestureDetector = this.f16509i;
        if (gestureDetector == null) {
        }
        return z;
    }
}
