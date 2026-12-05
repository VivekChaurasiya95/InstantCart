package androidx.camera.core.processing.concurrent;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.appcompat.app.q;
import androidx.camera.camera2.internal.compat.g;
import androidx.camera.camera2.internal.i;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.l1;
import androidx.camera.core.processing.n;
import androidx.camera.core.processing.o;
import androidx.camera.core.processing.util.h;
import androidx.camera.core.r1;
import androidx.camera.core.w;
import androidx.camera.core.z0;
import androidx.concurrent.futures.j;
import androidx.concurrent.futures.m;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements o, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1753a;
    public final HandlerThread b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.d f1754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f1758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f1759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SurfaceTexture f1760i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SurfaceTexture f1761j;

    public e(w wVar, z0 z0Var, z0 z0Var2) {
        Map map = Collections.EMPTY_MAP;
        this.f1756e = 0;
        this.f1757f = false;
        this.f1758g = new AtomicBoolean(false);
        this.f1759h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f1755d = handler;
        this.f1754c = new androidx.camera.core.impl.utils.executor.d(handler);
        this.f1753a = new c(z0Var, z0Var2);
        try {
            Map map2 = Collections.EMPTY_MAP;
            j jVar = new j();
            jVar.f8881c = new androidx.concurrent.futures.o();
            m mVar = new m(jVar);
            jVar.b = mVar;
            jVar.f8880a = l.class;
            try {
                Map map3 = Collections.EMPTY_MAP;
                d(new g(this, wVar, jVar), new i(0));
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
        if (this.f1758g.get()) {
            r1Var.c();
        } else {
            d(new q(21, this, r1Var), new l1(r1Var, 1));
        }
    }

    @Override // androidx.camera.core.processing.o
    public final void b(n nVar) {
        if (this.f1758g.get()) {
            nVar.close();
            return;
        }
        q qVar = new q(22, this, nVar);
        Objects.requireNonNull(nVar);
        d(qVar, new androidx.activity.o(nVar, 11));
    }

    public final void c() {
        if (this.f1757f && this.f1756e == 0) {
            LinkedHashMap linkedHashMap = this.f1759h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((n) it.next()).close();
            }
            linkedHashMap.clear();
            c cVar = this.f1753a;
            if (cVar.f1779a.getAndSet(false)) {
                h.c(cVar.f1780c);
                cVar.h();
            }
            cVar.n = -1;
            cVar.o = -1;
            this.b.quit();
        }
    }

    public final void d(Runnable runnable, Runnable runnable2) {
        try {
            this.f1754c.execute(new g(7, this, runnable2, runnable));
        } catch (RejectedExecutionException e2) {
            in.swiggy.android.instamart_widgets.di.b.i0("DualSurfaceProcessor", "Unable to executor runnable", e2);
            runnable2.run();
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f1758g.get() || (surfaceTexture2 = this.f1760i) == null || this.f1761j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f1761j.updateTexImage();
        for (Map.Entry entry : this.f1759h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            n nVar = (n) entry.getKey();
            if (nVar.f1814c == 34) {
                try {
                    this.f1753a.l(surfaceTexture.getTimestamp(), surface, nVar, this.f1760i, this.f1761j);
                } catch (RuntimeException e2) {
                    in.swiggy.android.instamart_widgets.di.b.v("DualSurfaceProcessor", "Failed to render with OpenGL.", e2);
                }
            }
        }
    }

    @Override // androidx.camera.core.processing.o
    public final void release() {
        if (this.f1758g.getAndSet(true)) {
            return;
        }
        d(new androidx.activity.o(this, 14), new i(0));
    }
}
