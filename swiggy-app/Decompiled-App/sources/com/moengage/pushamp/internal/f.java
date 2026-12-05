package com.moengage.pushamp.internal;

import android.content.Context;
import androidx.work.impl.q;
import com.moengage.campaigns.core.internal.observers.j;
import com.moengage.core.internal.model.t;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24632a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.model.c f24633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f24634d;

    public f(t tVar) {
        tVar.getClass();
        this.f24632a = tVar;
        tVar.getClass();
        androidx.work.impl.model.c cVar = new androidx.work.impl.model.c();
        cVar.f12620a = tVar;
        cVar.b = new Object();
        this.f24633c = cVar;
    }

    public final void a(Context context) {
        t tVar = this.f24632a;
        context.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 1), 7);
            com.google.android.play.core.integrity.d dVar = g.f24635a;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ((com.moengage.core.internal.model.database.a) ((com.moengage.pushamp.internal.repository.a) g.b.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(context, tVar, 7))).f24651a.f16241c).f24296a.e("last_message_sync");
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 1), 4);
        }
    }

    public final void b(Context context, boolean z) {
        t tVar = this.f24632a;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 2), 7);
            if (z) {
                q qVarE = q.e(context);
                qVarE.getClass();
                androidx.work.impl.utils.d.e(qVarE, "PUSH_AMP_BACKGROUND_DATA_SYNC_WORKER");
            }
            com.google.android.play.core.integrity.d dVar = g.f24635a;
            String str = tVar.f24462a.f24344a;
            str.getClass();
            g.f24635a.m(str);
            g.b.m(str);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 3), 4);
        }
    }

    public final void c(Context context, boolean z) {
        context.getClass();
        androidx.work.impl.model.c cVar = this.f24633c;
        t tVar = (t) cVar.f12620a;
        try {
            tVar.c().c(new com.moengage.core.internal.executor.e("PUSH_AMP_DATA_SYNC_JOB", true, new b(cVar, context, z, 0)));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new c(cVar, 0), 4);
        }
    }

    public final void d(Context context) {
        try {
            a(context);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(this.f24632a.a(), 1, th, null, new d(this, 0), 4);
        }
    }
}
