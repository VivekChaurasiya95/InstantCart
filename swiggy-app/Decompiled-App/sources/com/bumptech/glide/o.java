package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.u;
import com.bumptech.glide.manager.q;
import com.bumptech.glide.manager.r;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class o implements ComponentCallbacks2, com.bumptech.glide.manager.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.bumptech.glide.request.g f15521k = (com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().f(Bitmap.class)).n();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.bumptech.glide.request.g f15522l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f15523a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.manager.g f15524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f15525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.manager.m f15526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f15527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f15528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.bumptech.glide.manager.c f15529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f15530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.bumptech.glide.request.g f15531j;

    static {
        f15522l = (com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().g(com.bumptech.glide.load.engine.o.f15275d)).x(Priority.LOW)).D(true);
    }

    public o(c cVar, com.bumptech.glide.manager.g gVar, com.bumptech.glide.manager.m mVar, Context context) {
        com.bumptech.glide.request.g gVar2;
        q qVar = new q(2);
        com.google.android.material.shape.e eVar = cVar.f14984f;
        this.f15527f = new r();
        u uVar = new u(this, 2);
        this.f15528g = uVar;
        this.f15523a = cVar;
        this.f15524c = gVar;
        this.f15526e = mVar;
        this.f15525d = qVar;
        this.b = context;
        Context applicationContext = context.getApplicationContext();
        n nVar = new n(this, qVar);
        eVar.getClass();
        boolean z = androidx.compose.ui.graphics.b.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            LogInstrumentation.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        com.bumptech.glide.manager.c dVar = z ? new com.bumptech.glide.manager.d(applicationContext, nVar) : new com.bumptech.glide.manager.k();
        this.f15529h = dVar;
        synchronized (cVar.f14985g) {
            if (cVar.f14985g.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            cVar.f14985g.add(this);
        }
        if (com.bumptech.glide.util.n.i()) {
            com.bumptech.glide.util.n.f().post(uVar);
        } else {
            gVar.s(this);
        }
        gVar.s(dVar);
        this.f15530i = new CopyOnWriteArrayList(cVar.f14981c.f15078e);
        h hVar = cVar.f14981c;
        synchronized (hVar) {
            try {
                if (hVar.f15083j == null) {
                    hVar.f15083j = (com.bumptech.glide.request.g) hVar.f15077d.build().n();
                }
                gVar2 = hVar.f15083j;
            } catch (Throwable th) {
                throw th;
            }
        }
        w(gVar2);
    }

    @Override // com.bumptech.glide.manager.i
    public final synchronized void b() {
        u();
        this.f15527f.b();
    }

    public l i(Class cls) {
        return new l(this.f15523a, this, cls, this.b);
    }

    public l k() {
        return i(Bitmap.class).a(f15521k);
    }

    public l l() {
        return i(Drawable.class);
    }

    public final void m(View view) {
        n(new m(view));
    }

    public final void n(com.bumptech.glide.request.target.i iVar) {
        if (iVar == null) {
            return;
        }
        boolean zX = x(iVar);
        com.bumptech.glide.request.c cVarA = iVar.a();
        if (zX) {
            return;
        }
        c cVar = this.f15523a;
        synchronized (cVar.f14985g) {
            try {
                Iterator it = cVar.f14985g.iterator();
                while (it.hasNext()) {
                    if (((o) it.next()).x(iVar)) {
                        return;
                    }
                }
                if (cVarA != null) {
                    iVar.h(null);
                    cVarA.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l o() {
        return i(File.class).a(f15522l);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.i
    public final synchronized void onDestroy() {
        try {
            this.f15527f.onDestroy();
            Iterator it = com.bumptech.glide.util.n.e(this.f15527f.f15519a).iterator();
            while (it.hasNext()) {
                n((com.bumptech.glide.request.target.i) it.next());
            }
            this.f15527f.f15519a.clear();
            q qVar = this.f15525d;
            Iterator it2 = com.bumptech.glide.util.n.e((Set) qVar.f15517c).iterator();
            while (it2.hasNext()) {
                qVar.a((com.bumptech.glide.request.c) it2.next());
            }
            ((HashSet) qVar.f15518d).clear();
            this.f15524c.h(this);
            this.f15524c.h(this.f15529h);
            com.bumptech.glide.util.n.f().removeCallbacks(this.f15528g);
            c cVar = this.f15523a;
            synchronized (cVar.f14985g) {
                if (!cVar.f14985g.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                cVar.f14985g.remove(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.i
    public final synchronized void onStart() {
        v();
        this.f15527f.onStart();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
    }

    public l p(Bitmap bitmap) {
        return l().S(bitmap);
    }

    public l q(Drawable drawable) {
        return l().T(drawable);
    }

    public l r(Uri uri) {
        return l().U(uri);
    }

    public l s(Integer num) {
        return l().V(num);
    }

    public l t(String str) {
        return l().X(str);
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f15525d + ", treeNode=" + this.f15526e + "}";
    }

    public final synchronized void u() {
        q qVar = this.f15525d;
        qVar.b = true;
        for (com.bumptech.glide.request.c cVar : com.bumptech.glide.util.n.e((Set) qVar.f15517c)) {
            if (cVar.isRunning()) {
                cVar.pause();
                ((HashSet) qVar.f15518d).add(cVar);
            }
        }
    }

    public final synchronized void v() {
        q qVar = this.f15525d;
        qVar.b = false;
        for (com.bumptech.glide.request.c cVar : com.bumptech.glide.util.n.e((Set) qVar.f15517c)) {
            if (!cVar.b() && !cVar.isRunning()) {
                cVar.h();
            }
        }
        ((HashSet) qVar.f15518d).clear();
    }

    public synchronized void w(com.bumptech.glide.request.g gVar) {
        this.f15531j = (com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) gVar.clone()).b();
    }

    public final synchronized boolean x(com.bumptech.glide.request.target.i iVar) {
        com.bumptech.glide.request.c cVarA = iVar.a();
        if (cVarA == null) {
            return true;
        }
        if (!this.f15525d.a(cVarA)) {
            return false;
        }
        this.f15527f.f15519a.remove(iVar);
        iVar.h(null);
        return true;
    }
}
