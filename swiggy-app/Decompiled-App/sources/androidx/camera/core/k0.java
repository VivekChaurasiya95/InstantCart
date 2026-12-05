package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k0 implements androidx.camera.core.impl.q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f1706a;
    public volatile int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1707c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f1709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f1710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f1711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public defpackage.b f1712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageWriter f1713i;
    public ByteBuffer n;
    public ByteBuffer o;
    public ByteBuffer p;
    public ByteBuffer q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f1708d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f1714j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f1715k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Matrix f1716l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Matrix f1717m = new Matrix();
    public final Object r = new Object();
    public boolean s = true;

    public abstract x0 a(androidx.camera.core.impl.r0 r0Var);

    public final com.google.common.util.concurrent.j b(x0 x0Var) throws Throwable {
        Object obj;
        Executor executor;
        d0 d0Var;
        boolean z;
        defpackage.b bVar;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        n0 n0Var;
        n0 n0VarH;
        int i2 = this.f1709e ? this.b : 0;
        Object obj2 = this.r;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f1711g;
                    d0Var = this.f1706a;
                    z = this.f1709e && i2 != this.f1707c;
                    if (z) {
                        h(x0Var, i2);
                    }
                    if (this.f1709e) {
                        e(x0Var);
                    }
                    try {
                        bVar = this.f1712h;
                        try {
                            imageWriter = this.f1713i;
                            byteBuffer = this.n;
                            try {
                                byteBuffer2 = this.o;
                                byteBuffer3 = this.p;
                                byteBuffer4 = this.q;
                            } catch (Throwable th) {
                                th = th;
                                obj = obj2;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    obj = obj2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        if (d0Var == null || executor == null || !this.s) {
            return new androidx.camera.core.impl.utils.futures.m(new OperationCanceledException("No analyzer or executor currently set."), 1);
        }
        if (bVar == null) {
            n0Var = null;
        } else {
            if (this.f1708d == 2) {
                n0VarH = ImageProcessingUtil.d(x0Var, bVar, byteBuffer, i2, this.f1710f);
            } else {
                if (this.f1708d == 1) {
                    if (this.f1710f) {
                        ImageProcessingUtil.a(x0Var);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        n0VarH = ImageProcessingUtil.h(x0Var, bVar, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i2);
                    }
                }
                n0Var = null;
            }
            n0Var = n0VarH;
        }
        boolean z2 = n0Var == null;
        x0 x0Var2 = z2 ? x0Var : n0Var;
        Rect rect = new Rect();
        Matrix matrix = new Matrix();
        synchronized (this.r) {
            if (z && !z2) {
                try {
                    g(x0Var.getWidth(), x0Var.getHeight(), x0Var2.getWidth(), x0Var2.getHeight());
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            this.f1707c = i2;
            rect.set(this.f1715k);
            matrix.set(this.f1717m);
        }
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            executor.execute(new j0(this, x0Var, matrix, x0Var2, rect, d0Var, jVar));
            jVar.f8880a = "analyzeImage";
            return mVar;
        } catch (Exception e2) {
            mVar.a(e2);
            return mVar;
        }
    }

    public abstract void c();

    @Override // androidx.camera.core.impl.q0
    public final void d(androidx.camera.core.impl.r0 r0Var) {
        try {
            x0 x0VarA = a(r0Var);
            if (x0VarA != null) {
                f(x0VarA);
            }
        } catch (IllegalStateException e2) {
            in.swiggy.android.instamart_widgets.di.b.v("ImageAnalysisAnalyzer", "Failed to acquire image.", e2);
        }
    }

    public final void e(x0 x0Var) {
        if (this.f1708d != 1) {
            if (this.f1708d == 2 && this.n == null) {
                this.n = ByteBuffer.allocateDirect(x0Var.getHeight() * x0Var.getWidth() * 4);
                return;
            }
            return;
        }
        if (this.o == null) {
            this.o = ByteBuffer.allocateDirect(x0Var.getHeight() * x0Var.getWidth());
        }
        this.o.position(0);
        if (this.p == null) {
            this.p = ByteBuffer.allocateDirect((x0Var.getHeight() * x0Var.getWidth()) / 4);
        }
        this.p.position(0);
        if (this.q == null) {
            this.q = ByteBuffer.allocateDirect((x0Var.getHeight() * x0Var.getWidth()) / 4);
        }
        this.q.position(0);
    }

    public abstract void f(x0 x0Var);

    public final void g(int i2, int i3, int i4, int i5) {
        int i6 = this.b;
        Matrix matrix = new Matrix();
        if (i6 > 0) {
            RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2, i3);
            RectF rectF2 = androidx.camera.core.impl.utils.q.f1633a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i6);
            RectF rectF3 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i4, i5);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.f1714j);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.f1715k = rect;
        this.f1717m.setConcat(this.f1716l, matrix);
    }

    public final void h(x0 x0Var, int i2) {
        defpackage.b bVar = this.f1712h;
        if (bVar == null) {
            return;
        }
        bVar.c();
        int width = x0Var.getWidth();
        int height = x0Var.getHeight();
        int iB = this.f1712h.b();
        int iL = this.f1712h.l();
        boolean z = i2 == 90 || i2 == 270;
        int i3 = z ? height : width;
        if (!z) {
            width = height;
        }
        this.f1712h = new defpackage.b(androidx.transition.h.x(i3, width, iB, iL));
        if (this.f1708d == 1) {
            ImageWriter imageWriter = this.f1713i;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.f1713i = ImageWriter.newInstance(this.f1712h.getSurface(), this.f1712h.l());
        }
    }
}
