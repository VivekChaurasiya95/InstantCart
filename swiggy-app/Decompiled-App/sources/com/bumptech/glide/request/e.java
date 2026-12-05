package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.camera.camera2.internal.l;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.util.n;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements f, Future, com.bumptech.glide.request.target.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15556a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f15558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public GlideException f15562h;

    public e(int i2, int i3) {
        this.f15556a = i2;
        this.b = i3;
    }

    @Override // com.bumptech.glide.request.target.i
    public final synchronized c a() {
        return this.f15558d;
    }

    @Override // com.bumptech.glide.manager.i
    public final void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f15559e = true;
                notifyAll();
                c cVar = null;
                if (z) {
                    c cVar2 = this.f15558d;
                    this.f15558d = null;
                    cVar = cVar2;
                }
                if (cVar != null) {
                    cVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void d(h hVar) {
        hVar.l(this.f15556a, this.b);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void e(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final synchronized void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        return l(Long.valueOf(timeUnit.toMillis(j2)));
    }

    @Override // com.bumptech.glide.request.target.i
    public final synchronized void h(c cVar) {
        this.f15558d = cVar;
    }

    @Override // com.bumptech.glide.request.f
    public final synchronized boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        this.f15561g = true;
        this.f15562h = glideException;
        notifyAll();
        return false;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.f15559e;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.f15559e || this.f15560f || this.f15561g;
    }

    @Override // com.bumptech.glide.request.target.i
    public final synchronized void j(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.f
    public final synchronized boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        this.f15560f = true;
        this.f15557c = obj;
        notifyAll();
        return false;
    }

    public final synchronized Object l(Long l2) {
        if (!isDone() && !n.i()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
        if (this.f15559e) {
            throw new CancellationException();
        }
        if (this.f15561g) {
            throw new ExecutionException(this.f15562h);
        }
        if (this.f15560f) {
            return this.f15557c;
        }
        if (l2 == null) {
            wait(0L);
        } else if (l2.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l2.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                wait(jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.f15561g) {
            throw new ExecutionException(this.f15562h);
        }
        if (this.f15559e) {
            throw new CancellationException();
        }
        if (!this.f15560f) {
            throw new TimeoutException();
        }
        return this.f15557c;
    }

    @Override // com.bumptech.glide.manager.i
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.i
    public final void onStart() {
    }

    public final String toString() {
        c cVar;
        String str;
        String strV = l.v(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                cVar = null;
                if (this.f15559e) {
                    str = "CANCELLED";
                } else if (this.f15561g) {
                    str = APIConstants.FAILURE;
                } else if (this.f15560f) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    cVar = this.f15558d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVar == null) {
            return w.m(strV, str, "]");
        }
        return strV + str + ", request=[" + cVar + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            return l(null);
        } catch (TimeoutException e2) {
            kotlinx.io.a.d(e2);
            return null;
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void c(h hVar) {
    }
}
