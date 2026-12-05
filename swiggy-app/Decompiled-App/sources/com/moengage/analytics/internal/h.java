package com.moengage.analytics.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.foundation.w;
import androidx.compose.ui.node.c1;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.state.UserState;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f23857e = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23858a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f23859c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.moengage.core.internal.model.analytics.d f23860d;

    public h(Context context, t tVar) {
        com.moengage.core.internal.model.database.entity.analytics.f fVar;
        this.f23858a = context;
        this.b = tVar;
        c1 c1Var = com.moengage.core.internal.h.f(context, tVar).b;
        com.moengage.core.internal.model.analytics.d dVar = null;
        try {
            String string = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.getString("user_session", null);
            if (string != null) {
                r rVar = com.moengage.core.internal.utils.g.f24609a;
                rVar.getClass();
                fVar = (com.moengage.core.internal.model.database.entity.analytics.f) rVar.b(string, com.moengage.core.internal.model.database.entity.analytics.f.Companion.serializer());
            } else {
                fVar = null;
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(((t) c1Var.f7782f).a(), 1, th, null, new com.moengage.core.internal.repository.local.f(c1Var, 7), 4);
        }
        if (fVar != null) {
            String str = fVar.f24313a;
            String str2 = fVar.b;
            com.moengage.core.internal.model.database.entity.analytics.c cVar = (com.moengage.core.internal.model.database.entity.analytics.c) CollectionsKt.firstOrNull(fVar.f24314c);
            dVar = new com.moengage.core.internal.model.analytics.d(str, str2, cVar != null ? new com.moengage.core.internal.model.analytics.c(cVar.f24304a, cVar.b, cVar.f24305c, cVar.f24306d, cVar.f24307e, cVar.f24308f, cVar.f24309g, cVar.f24310h) : null, fVar.f24315d);
        }
        this.f23860d = dVar;
    }

    public final void a(Context context, com.moengage.core.internal.model.analytics.c cVar) {
        synchronized (this.f23859c) {
            com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new defpackage.h(this, 29), 7);
            ScheduledExecutorService scheduledExecutorService = com.moengage.core.internal.data.reports.r.f24046a;
            com.moengage.core.internal.data.reports.r.c(context, this.b);
            com.moengage.core.internal.data.reports.r.i(context, this.b, ReportSyncTriggerPoint.USER_SESSION_EXPIRED);
            b(context, cVar);
        }
    }

    public final void b(Context context, com.moengage.core.internal.model.analytics.c cVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.moengage.core.internal.model.analytics.d dVar = new com.moengage.core.internal.model.analytics.d(androidx.compose.ui.unit.a.g(), in.swiggy.android.feature.logout.a.G(jCurrentTimeMillis), cVar, jCurrentTimeMillis);
        this.f23860d = dVar;
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 2), 7);
        f(context, dVar);
        LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.notifier.a(dVar), 7);
        com.moengage.core.internal.notifier.state.d dVarG = com.moengage.core.internal.notifier.c.g(tVar);
        com.moengage.core.internal.logger.g.a(dVarG.f24484a.a(), 0, null, null, new com.moengage.core.internal.notifier.a(dVarG, dVar), 7);
        w wVar = new w(dVar, 18);
        com.moengage.core.internal.collection.impl.a aVar = new com.moengage.core.internal.collection.impl.a();
        wVar.invoke(aVar);
        dVarG.a(new com.moengage.core.internal.notifier.action.a(UserState.SESSION_CHANGED, true, aVar));
    }

    public final void c() {
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.navigationevent.compose.c(this, 16), 7);
        this.f23860d = null;
        com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.h.f24118a;
        com.moengage.core.internal.h.f(this.f23858a, tVar).x();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:8:0x0030, B:10:0x004b, B:19:0x006e, B:13:0x0056, B:15:0x005a, B:18:0x0065), top: B:24:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x005a A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:8:0x0030, B:10:0x004b, B:19:0x006e, B:13:0x0056, B:15:0x005a, B:18:0x0065), top: B:24:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:18:0x0065 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:8:0x0030, B:10:0x004b, B:19:0x006e, B:13:0x0056, B:15:0x005a, B:18:0x0065), top: B:24:0x0030 }] */
    public final void d(com.moengage.core.internal.model.a aVar) {
        Bundle bundle;
        com.moengage.core.internal.model.analytics.c cVarA;
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.compose.foundation.relocation.b(23, this, aVar), 7);
        if (this.f23860d != null) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 3), 7);
        }
        if (com.bumptech.glide.e.L(tVar)) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 5), 7);
                com.moengage.core.internal.b bVar = new com.moengage.core.internal.b(tVar, 1);
                Uri uri = aVar.b;
                if (uri != null) {
                    cVarA = bVar.b(uri);
                    if (in.swiggy.android.feature.logout.a.J(cVarA)) {
                        bundle = aVar.f24199c;
                        if (bundle != null) {
                            cVarA = bVar.a(bundle);
                            if (!in.swiggy.android.feature.logout.a.J(cVarA)) {
                                com.moengage.core.internal.model.analytics.c.Companion.getClass();
                                cVarA = com.moengage.core.internal.model.analytics.b.a();
                            }
                        } else {
                            com.moengage.core.internal.model.analytics.c.Companion.getClass();
                            cVarA = com.moengage.core.internal.model.analytics.b.a();
                        }
                    }
                } else {
                    bundle = aVar.f24199c;
                    if (bundle != null) {
                        cVarA = bVar.a(bundle);
                        if (!in.swiggy.android.feature.logout.a.J(cVarA)) {
                            com.moengage.core.internal.model.analytics.c.Companion.getClass();
                            cVarA = com.moengage.core.internal.model.analytics.b.a();
                        }
                    } else {
                        com.moengage.core.internal.model.analytics.c.Companion.getClass();
                        cVarA = com.moengage.core.internal.model.analytics.b.a();
                    }
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new c(this, cVarA, 1), 7);
                g(this.f23858a, cVarA);
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 6), 4);
            }
        }
    }

    public final void e(com.moengage.core.internal.model.analytics.c cVar) {
        t tVar = this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(2, this, cVar), 7);
            if (com.bumptech.glide.e.L(tVar)) {
                g(this.f23858a, cVar);
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new androidx.navigationevent.compose.c(this, 17), 4);
        }
    }

    public final void f(Context context, com.moengage.core.internal.model.analytics.d dVar) {
        if (dVar != null) {
            com.google.android.play.core.integrity.d dVar2 = com.moengage.core.internal.h.f24118a;
            c1 c1Var = com.moengage.core.internal.h.f(context, this.b).b;
            String str = dVar.f24209a;
            String str2 = dVar.b;
            com.moengage.core.internal.model.analytics.c cVar = dVar.f24210c;
            com.moengage.core.internal.model.database.entity.analytics.f fVar = new com.moengage.core.internal.model.database.entity.analytics.f(str, str2, a0.k(cVar != null ? new com.moengage.core.internal.model.database.entity.analytics.c(cVar.f24202a, cVar.b, cVar.f24203c, cVar.f24204d, cVar.f24205e, cVar.f24206f, cVar.f24207g, cVar.f24208h) : null), dVar.f24211d);
            try {
                com.moengage.core.internal.storage.preference.c cVar2 = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a;
                r rVar = com.moengage.core.internal.utils.g.f24609a;
                rVar.getClass();
                cVar2.putString("user_session", ((z) rVar.c(com.moengage.core.internal.model.database.entity.analytics.f.Companion.serializer(), fVar)).toString());
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(((t) c1Var.f7782f).a(), 1, th, null, new com.moengage.core.internal.repository.local.f(c1Var, 22), 4);
            }
        }
    }

    public final void g(Context context, com.moengage.core.internal.model.analytics.c cVar) {
        synchronized (this.f23859c) {
            com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, cVar, 0), 7);
            com.moengage.core.internal.model.analytics.d dVar = this.f23860d;
            t tVar = this.b;
            if (dVar == null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 0), 7);
                a(context, cVar);
                return;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 0), 7);
            com.moengage.core.internal.model.analytics.d dVar2 = this.f23860d;
            boolean z = dVar2 != null && in.swiggy.android.feature.logout.a.J(dVar2.f24210c) && (System.currentTimeMillis() - com.moengage.core.internal.utils.e.d(dVar2.b).getTime()) / 1000 <= 3;
            t tVar2 = this.b;
            if (z) {
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new d(this, 1), 7);
                com.moengage.core.internal.model.analytics.d dVar3 = this.f23860d;
                if (dVar3 != null) {
                    dVar3.f24210c = cVar;
                }
                com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new e(this, 1), 7);
                return;
            }
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new d(this, 2), 7);
            com.moengage.core.internal.model.analytics.d dVar4 = this.f23860d;
            if ((dVar4 != null ? dVar4.f24211d : 0L) + this.b.b().f24496d.f24430a < System.currentTimeMillis()) {
                com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new d(this, 3), 7);
                a(context, cVar);
                return;
            }
            com.moengage.core.internal.model.analytics.d dVar5 = this.f23860d;
            com.moengage.core.internal.model.analytics.c cVar2 = dVar5 != null ? dVar5.f24210c : null;
            if ((!in.swiggy.android.feature.logout.a.J(cVar2) || !in.swiggy.android.feature.logout.a.J(cVar)) && ((in.swiggy.android.feature.logout.a.J(cVar2) && !in.swiggy.android.feature.logout.a.J(cVar)) || ((in.swiggy.android.feature.logout.a.J(cVar2) || !in.swiggy.android.feature.logout.a.J(cVar)) && !Intrinsics.e(cVar2, cVar)))) {
                com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new d(this, 4), 7);
                a(context, cVar);
            }
        }
    }
}
