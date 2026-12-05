package com.moengage.core.internal;

import android.app.Application;
import android.content.Context;
import androidx.compose.runtime.snapshots.x;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moengage.core.internal.model.t;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24093a;
    public final androidx.work.impl.model.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.core.internal.initialisation.b f24094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f24095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.moengage.core.internal.lifecycle.g f24096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.moengage.core.internal.lifecycle.b f24097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f24098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f24099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f24100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f24102k;

    public f(t tVar) {
        tVar.getClass();
        this.f24093a = tVar;
        tVar.getClass();
        androidx.work.impl.model.j jVar = new androidx.work.impl.model.j();
        jVar.f12629a = tVar;
        jVar.b = new b(tVar, 2);
        jVar.f12630c = LazyKt.lazy(new com.moengage.core.internal.data.c(jVar, 0));
        jVar.f12631d = LazyKt.lazy(new com.moengage.core.internal.data.c(jVar, 1));
        this.b = jVar;
        this.f24094c = new com.moengage.core.internal.initialisation.b(tVar, 1);
        this.f24095d = LazyKt.lazy(new androidx.compose.foundation.relocation.b(this, 24));
        this.f24098g = new b(tVar, 3);
        tVar.getClass();
        x xVar = new x();
        xVar.b = tVar;
        this.f24099h = xVar;
        this.f24100i = new Object();
        this.f24102k = new Object();
    }

    public final void a(Context context) {
        try {
            synchronized (this.f24102k) {
                if (this.f24101j) {
                    com.moengage.core.internal.logger.g.a(this.f24093a.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, 5), 7);
                    return;
                }
                if (this.f24096e != null) {
                    com.moengage.core.internal.logger.g.a(this.f24093a.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, 6), 7);
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                com.moengage.core.internal.lifecycle.g gVar = new com.moengage.core.internal.lifecycle.g(applicationContext, this.f24093a);
                com.moengage.core.internal.logger.g.a(this.f24093a.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, 7), 7);
                ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(gVar);
                this.f24096e = gVar;
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24093a.a(), 1, th, null, new com.moengage.campaigns.core.internal.ulink.e(this, 8), 4);
        }
    }

    public final void b(Application application) {
        application.getClass();
        int i2 = 13;
        try {
            synchronized (this.f24102k) {
                com.moengage.core.internal.logger.g.a(this.f24093a.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, i2), 7);
                if (this.f24101j) {
                    com.moengage.core.internal.logger.g.a(this.f24093a.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, 14), 7);
                } else {
                    com.moengage.core.internal.lifecycle.b bVar = this.f24097f;
                    t tVar = this.f24093a;
                    if (bVar != null) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, 15), 7);
                    } else {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, 16), 7);
                        com.moengage.core.internal.lifecycle.b bVar2 = new com.moengage.core.internal.lifecycle.b(this.f24093a, this.f24099h);
                        this.f24097f = bVar2;
                        application.registerActivityLifecycleCallbacks(bVar2);
                    }
                }
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24093a.a(), 1, th, null, new com.moengage.campaigns.core.internal.ulink.e(this, i2), 4);
        }
        Context applicationContext = application.getApplicationContext();
        applicationContext.getClass();
        t tVar2 = this.f24093a;
        int i3 = 4;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, i3), 7);
            if (com.moengage.core.internal.utils.d.q()) {
                a(applicationContext);
            } else {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, 9), 7);
                com.moengage.core.internal.utils.d.v(new androidx.compose.animation.core.d(7, this, applicationContext));
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th2, null, new com.moengage.campaigns.core.internal.ulink.e(this, i3), 4);
        }
    }

    public final void c(Application application) {
        application.getClass();
        t tVar = this.f24093a;
        int i2 = 14;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 14), 7);
        try {
            this.f24101j = true;
            com.moengage.core.internal.utils.d.v(new androidx.activity.compose.g(i2, this, application));
            e(application);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 14), 4);
        }
    }

    public final void d(Context context, long j2) {
        context.getClass();
        synchronized (this.f24100i) {
            int i2 = 10;
            try {
                com.moengage.core.internal.logger.g.a(this.f24093a.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.e(this, i2), 7);
                com.google.android.play.core.integrity.d dVar = h.f24118a;
                if (((com.moengage.core.internal.model.database.a) h.f(context, this.f24093a).b.f7781e).f24296a.getLong("last_config_sync_time") + j2 < System.currentTimeMillis()) {
                    this.f24093a.c().c(new com.moengage.core.internal.executor.e("SYNC_CONFIG", true, new e(context, this)));
                }
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(this.f24093a.a(), 1, th, null, new com.moengage.campaigns.core.internal.ulink.e(this, i2), 4);
            }
        }
    }

    public final void e(Application application) {
        try {
            synchronized (this.f24102k) {
                com.moengage.core.internal.logger.g.a(this.f24093a.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 15), 7);
                com.moengage.core.internal.lifecycle.b bVar = this.f24097f;
                t tVar = this.f24093a;
                if (bVar == null) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 16), 7);
                    return;
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 17), 7);
                application.unregisterActivityLifecycleCallbacks(bVar);
                this.f24097f = null;
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24093a.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 18), 4);
        }
    }
}
