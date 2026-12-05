package androidx.camera.core.processing;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.v;
import in.swiggy.android.dish.dishviewmodels.h0;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Closeable {
    public final Surface b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f1815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f1816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.core.util.a f1817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f1818g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1821j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1822k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1813a = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1819h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1820i = false;

    public n(Surface surface, int i2, Size size, androidx.camera.core.h hVar, androidx.camera.core.h hVar2) {
        float[] fArr = new float[16];
        this.f1816e = fArr;
        this.b = surface;
        this.f1814c = i2;
        this.f1815d = size;
        a(fArr, new float[16], hVar);
        a(new float[16], new float[16], hVar2);
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        try {
            this.f1822k = jVar;
            jVar.f8880a = "SurfaceOutputImpl close future complete";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        this.f1821j = mVar;
    }

    public static void a(float[] fArr, float[] fArr2, androidx.camera.core.h hVar) {
        Matrix.setIdentityM(fArr, 0);
        if (hVar == null) {
            return;
        }
        Size size = hVar.f1327a;
        boolean z = hVar.f1330e;
        int i2 = hVar.f1329d;
        h0.Y(fArr);
        h0.X(fArr, i2);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeF = q.f(size, i2);
        android.graphics.Matrix matrixA = q.a(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, size.getWidth(), size.getHeight()), new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, sizeF.getWidth(), sizeF.getHeight()), i2, z);
        RectF rectF = new RectF(hVar.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeF.getWidth();
        float height = ((sizeF.getHeight() - rectF.height()) - rectF.top) / sizeF.getHeight();
        float fWidth = rectF.width() / sizeF.getWidth();
        float fHeight = rectF.height() / sizeF.getHeight();
        Matrix.translateM(fArr, 0, width, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        v vVar = hVar.f1328c;
        Matrix.setIdentityM(fArr2, 0);
        h0.Y(fArr2);
        if (vVar != null) {
            in.swiggy.android.feature.logout.a.o(vVar.n(), "Camera has no transform.");
            h0.X(fArr2, vVar.h().a());
            if (vVar.h().c() == 0) {
                Matrix.translateM(fArr2, 0, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f1813a) {
            try {
                if (!this.f1820i) {
                    this.f1820i = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1822k.b(null);
    }

    public final Surface d(androidx.camera.core.impl.utils.executor.d dVar, androidx.core.util.a aVar) {
        boolean z;
        synchronized (this.f1813a) {
            this.f1818g = dVar;
            this.f1817f = aVar;
            z = this.f1819h;
        }
        if (z) {
            e();
        }
        return this.b;
    }

    public final void e() {
        Executor executor;
        androidx.core.util.a aVar;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f1813a) {
            try {
                if (this.f1818g == null || (aVar = this.f1817f) == null) {
                    this.f1819h = true;
                } else if (!this.f1820i) {
                    atomicReference.set(aVar);
                    executor = this.f1818g;
                    this.f1819h = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new androidx.appcompat.app.q(20, this, atomicReference));
            } catch (RejectedExecutionException e2) {
                String strF0 = in.swiggy.android.instamart_widgets.di.b.f0("SurfaceOutputImpl");
                if (in.swiggy.android.instamart_widgets.di.b.O(3, strF0)) {
                    Log.d(strF0, "Processor executor closed. Close request not posted.", e2);
                }
            }
        }
    }
}
