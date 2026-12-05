package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.appcompat.app.q;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.l1;
import androidx.camera.core.r1;
import androidx.camera.core.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements o, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f1768a;
    public final HandlerThread b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.d f1769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f1771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f1772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f1773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f1774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f1777k;

    public d(w wVar) {
        Map map = Collections.EMPTY_MAP;
        this.f1771e = new AtomicBoolean(false);
        this.f1772f = new float[16];
        this.f1773g = new float[16];
        this.f1774h = new LinkedHashMap();
        this.f1775i = 0;
        this.f1776j = false;
        this.f1777k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f1770d = handler;
        this.f1769c = new androidx.camera.core.impl.utils.executor.d(handler);
        this.f1768a = new f();
        try {
            Map map2 = Collections.EMPTY_MAP;
            androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
            jVar.f8881c = new androidx.concurrent.futures.o();
            androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
            jVar.b = mVar;
            jVar.f8880a = androidx.camera.camera2.internal.l.class;
            try {
                Map map3 = Collections.EMPTY_MAP;
                d(new androidx.camera.camera2.internal.compat.g(this, wVar, jVar), new androidx.camera.camera2.internal.i(0));
                jVar.f8880a = "Init GlRenderer";
            } catch (Exception e2) {
                mVar.a(e2);
            }
            try {
                mVar.get();
            } catch (InterruptedException | ExecutionException e3) {
                e = e3;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e4) {
            release();
            throw e4;
        }
    }

    @Override // androidx.camera.core.processing.o
    public final void a(r1 r1Var) {
        if (this.f1771e.get()) {
            r1Var.c();
        } else {
            d(new q(19, this, r1Var), new l1(r1Var, 1));
        }
    }

    @Override // androidx.camera.core.processing.o
    public final void b(n nVar) {
        if (this.f1771e.get()) {
            nVar.close();
            return;
        }
        q qVar = new q(17, this, nVar);
        Objects.requireNonNull(nVar);
        d(qVar, new androidx.activity.o(nVar, 11));
    }

    public final void c() {
        if (this.f1776j && this.f1775i == 0) {
            LinkedHashMap linkedHashMap = this.f1774h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((n) it.next()).close();
            }
            Iterator it2 = this.f1777k.iterator();
            while (it2.hasNext()) {
                ((a) it2.next()).f1737c.d(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            f fVar = this.f1768a;
            if (fVar.f1779a.getAndSet(false)) {
                androidx.camera.core.processing.util.h.c(fVar.f1780c);
                fVar.h();
            }
            this.b.quit();
        }
    }

    public final void d(Runnable runnable, Runnable runnable2) {
        try {
            this.f1769c.execute(new androidx.camera.camera2.internal.compat.g(4, this, runnable2, runnable));
        } catch (RejectedExecutionException e2) {
            in.swiggy.android.instamart_widgets.di.b.i0("DefaultSurfaceProcessor", "Unable to executor runnable", e2);
            runnable2.run();
        }
    }

    public final void e(Exception exc) {
        ArrayList arrayList = this.f1777k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).f1737c.d(exc);
        }
        arrayList.clear();
    }

    public final Bitmap f(Size size, float[] fArr, int i2) {
        float[] fArr2 = (float[]) fArr.clone();
        h0.X(fArr2, i2);
        h0.Y(fArr2);
        Size sizeF = androidx.camera.core.impl.utils.q.f(size, i2);
        f fVar = this.f1768a;
        fVar.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeF.getHeight() * sizeF.getWidth() * 4);
        in.swiggy.android.feature.logout.a.j(byteBufferAllocateDirect.capacity() == (sizeF.getHeight() * sizeF.getWidth()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        in.swiggy.android.feature.logout.a.j(byteBufferAllocateDirect.isDirect(), "ByteBuffer is not direct.");
        int[] iArr = androidx.camera.core.processing.util.h.f1842a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        androidx.camera.core.processing.util.h.b("glGenTextures");
        int i3 = iArr2[0];
        GLES20.glActiveTexture(33985);
        androidx.camera.core.processing.util.h.b("glActiveTexture");
        GLES20.glBindTexture(3553, i3);
        androidx.camera.core.processing.util.h.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeF.getWidth(), sizeF.getHeight(), 0, 6407, 5121, null);
        androidx.camera.core.processing.util.h.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        androidx.camera.core.processing.util.h.b("glGenFramebuffers");
        int i4 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i4);
        androidx.camera.core.processing.util.h.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i3, 0);
        androidx.camera.core.processing.util.h.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        androidx.camera.core.processing.util.h.b("glActiveTexture");
        GLES20.glBindTexture(36197, fVar.f1790m);
        androidx.camera.core.processing.util.h.b("glBindTexture");
        fVar.f1786i = null;
        GLES20.glViewport(0, 0, sizeF.getWidth(), sizeF.getHeight());
        GLES20.glScissor(0, 0, sizeF.getWidth(), sizeF.getHeight());
        androidx.camera.core.processing.util.f fVar2 = fVar.f1788k;
        fVar2.getClass();
        if (fVar2 instanceof androidx.camera.core.processing.util.g) {
            GLES20.glUniformMatrix4fv(((androidx.camera.core.processing.util.g) fVar2).f1840f, 1, false, fArr2, 0);
            androidx.camera.core.processing.util.h.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        androidx.camera.core.processing.util.h.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeF.getWidth(), sizeF.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        androidx.camera.core.processing.util.h.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i3}, 0);
        androidx.camera.core.processing.util.h.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i4}, 0);
        androidx.camera.core.processing.util.h.b("glDeleteFramebuffers");
        int i5 = fVar.f1790m;
        GLES20.glActiveTexture(33984);
        androidx.camera.core.processing.util.h.b("glActiveTexture");
        GLES20.glBindTexture(36197, i5);
        androidx.camera.core.processing.util.h.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeF.getWidth(), sizeF.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.f(byteBufferAllocateDirect, sizeF.getWidth() * 4, bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public final void g(Triple triple) {
        ArrayList arrayList = this.f1777k;
        if (arrayList.isEmpty()) {
            return;
        }
        if (triple == null) {
            e(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                int i2 = -1;
                int i3 = -1;
                Bitmap bitmapF = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    int i4 = aVar.b;
                    int i5 = aVar.f1736a;
                    if (i2 != i4 || bitmapF == null) {
                        if (bitmapF != null) {
                            bitmapF.recycle();
                        }
                        bitmapF = f((Size) triple.b, (float[]) triple.f87272c, i4);
                        i3 = -1;
                        i2 = i4;
                    }
                    if (i3 != i5) {
                        byteArrayOutputStream.reset();
                        bitmapF.compress(Bitmap.CompressFormat.JPEG, i5, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                        i3 = i5;
                    }
                    Surface surface = (Surface) triple.f87271a;
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.i(byteArray, surface);
                    aVar.f1737c.b(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            e(e2);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f1771e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.f1772f;
        surfaceTexture.getTransformMatrix(fArr);
        Triple triple = null;
        for (Map.Entry entry : this.f1774h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            n nVar = (n) entry.getKey();
            float[] fArr2 = nVar.f1816e;
            float[] fArr3 = this.f1773g;
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
            int i2 = nVar.f1814c;
            if (i2 == 34) {
                try {
                    this.f1768a.j(surfaceTexture.getTimestamp(), fArr3, surface);
                } catch (RuntimeException e2) {
                    in.swiggy.android.instamart_widgets.di.b.v("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e2);
                }
            } else {
                in.swiggy.android.feature.logout.a.o(i2 == 256, "Unsupported format: " + i2);
                in.swiggy.android.feature.logout.a.o(triple == null, "Only one JPEG output is supported.");
                triple = new Triple(surface, nVar.f1815d, (float[]) fArr3.clone());
            }
        }
        try {
            g(triple);
        } catch (RuntimeException e3) {
            e(e3);
        }
    }

    @Override // androidx.camera.core.processing.o
    public final void release() {
        if (this.f1771e.getAndSet(true)) {
            return;
        }
        d(new androidx.activity.o(this, 12), new androidx.camera.camera2.internal.i(0));
    }
}
