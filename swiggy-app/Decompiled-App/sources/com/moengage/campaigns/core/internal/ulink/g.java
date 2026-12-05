package com.moengage.campaigns.core.internal.ulink;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import androidx.appcompat.app.v;
import androidx.compose.foundation.pager.h0;
import androidx.navigation.internal.i;
import androidx.work.impl.model.z;
import com.google.android.gms.measurement.internal.x;
import com.moengage.core.internal.executor.ExecutorServiceType;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;
import kotlin.ranges.p;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.play.core.integrity.d f23915c = new com.google.android.play.core.integrity.d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f23916a;
    public ScheduledExecutorService b;

    public g(t tVar) {
        this.f23916a = tVar;
    }

    public final String a(Uri uri) {
        String queryParameter;
        t tVar = this.f23916a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(this, 21), 7);
        if (uri != null && (queryParameter = uri.getQueryParameter("moeq")) != null) {
            if (StringsKt.T(queryParameter)) {
                queryParameter = null;
            }
            if (queryParameter != null) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(queryParameter, 3, this), 7);
                return queryParameter;
            }
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(this, 22), 7);
        return null;
    }

    public final void b(Context context) {
        t tVar = this.f23916a;
        context.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 4), 7);
            ScheduledExecutorService scheduledExecutorService = this.b;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            d(context);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 5), 4);
        }
    }

    public final void c(Context context, com.moengage.campaigns.core.internal.model.ulink.g gVar, int i2) {
        Executor executorNewCachedThreadPool;
        kotlinx.serialization.json.d dVarB;
        t tVar = this.f23916a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new h0(this, gVar, i2, 2), 7);
        com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.repository.b.f23898d;
        com.moengage.campaigns.core.internal.repository.b bVarR = com.moengage.firebase.a.r(context, tVar);
        final com.moengage.campaigns.core.internal.model.ulink.f fVarD = gVar.d();
        final int i3 = 0;
        if ((fVarD != null ? fVarD.a() : 0) >= 1000) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.a(this, gVar, 3), 7);
            bVarR.b(gVar.e());
            return;
        }
        final int i4 = 1;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(this) { // from class: com.moengage.campaigns.core.internal.ulink.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                com.moengage.campaigns.core.internal.model.ulink.f fVar = fVarD;
                switch (i5) {
                    case 0:
                        return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler onSyncFailure(): updated debug meta " + fVar;
                    default:
                        return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler getUpdatedDebugMeta(): " + fVar;
                }
            }
        }, 7);
        int iA = fVarD != null ? fVarD.a() : 0;
        ArrayList arrayList = (fVarD == null || (dVarB = fVarD.b()) == null) ? new ArrayList() : new ArrayList(dVarB);
        if (arrayList.size() == 5) {
            arrayList.remove(0);
        }
        if (!arrayList.contains(com.facebook.appevents.c.F0(Integer.valueOf(i2)))) {
            arrayList.add(com.facebook.appevents.c.F0(Integer.valueOf(i2)));
        }
        int i5 = iA + 1;
        com.airbnb.lottie.model.animatable.c cVar = new com.airbnb.lottie.model.animatable.c();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            cVar.b((l) it.next());
        }
        final com.moengage.campaigns.core.internal.model.ulink.f fVar = new com.moengage.campaigns.core.internal.model.ulink.f(i5, cVar.f());
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(this) { // from class: com.moengage.campaigns.core.internal.ulink.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i3;
                com.moengage.campaigns.core.internal.model.ulink.f fVar2 = fVar;
                switch (i6) {
                    case 0:
                        return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler onSyncFailure(): updated debug meta " + fVar2;
                    default:
                        return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler getUpdatedDebugMeta(): " + fVar2;
                }
            }
        }, 7);
        com.moengage.campaigns.core.internal.model.ulink.g gVarA = com.moengage.campaigns.core.internal.model.ulink.g.a(gVar, fVar);
        com.moengage.core.internal.logger.g.a(bVarR.f23900c.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.a(bVarR, gVarA, 2), 7);
        com.moengage.campaigns.core.internal.repository.entity.ulink.a aVarJ0 = com.facebook.appevents.c.J0(gVarA);
        z zVar = bVarR.b;
        t tVar2 = (t) zVar.f12686d;
        int i6 = 29;
        try {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new androidx.navigationevent.compose.c(zVar, i6), 7);
            com.moengage.core.internal.storage.database.g gVar2 = ((com.moengage.core.internal.model.database.a) zVar.f12685c).b;
            ContentValues contentValuesU = x.u(aVarJ0);
            String[] strArr = {String.valueOf(aVarJ0.d())};
            v vVar = gVar2.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                if (writableDatabase == null) {
                    writableDatabase.update("ULINK_DATA_POINTS", contentValuesU, "_id = ?", strArr);
                } else {
                    SQLiteInstrumentation.update(writableDatabase, "ULINK_DATA_POINTS", contentValuesU, "_id = ?", strArr);
                }
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, 14), 4);
            }
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th2, null, new androidx.navigationevent.compose.c(zVar, i6), 4);
        }
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 6), 7);
            if (!com.google.android.play.core.appupdate.b.b) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 7), 7);
                return;
            }
            ScheduledExecutorService scheduledExecutorService = this.b;
            if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                ExecutorServiceType executorServiceType = ExecutorServiceType.SCHEDULED_POOL;
                com.google.android.gms.common.util.concurrent.a aVar = new com.google.android.gms.common.util.concurrent.a(com.facebook.appevents.f.C("CampaignsCore-UniversalLinkClickRetrySync", (String) tVar.f24465e.getF87262a()), 1);
                int i7 = f.f23914a[executorServiceType.ordinal()];
                if (i7 == 1) {
                    executorNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
                } else if (i7 == 2) {
                    executorNewCachedThreadPool = Executors.newFixedThreadPool(1, aVar);
                } else {
                    if (i7 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    executorNewCachedThreadPool = Executors.newScheduledThreadPool(1, aVar);
                }
                if (executorNewCachedThreadPool == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
                }
                this.b = (ScheduledExecutorService) executorNewCachedThreadPool;
            }
            p pVar = new p(180L, 300L);
            Random.Default r4 = Random.f87473a;
            r4.getClass();
            try {
                long jD = h.D(r4, pVar);
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new c(this, jD, 0), 7);
                ScheduledExecutorService scheduledExecutorService2 = this.b;
                if (scheduledExecutorService2 != null) {
                    scheduledExecutorService2.schedule(new d(i3, this, context), jD, TimeUnit.SECONDS);
                }
            } catch (IllegalArgumentException e2) {
                throw new NoSuchElementException(e2.getMessage());
            }
        } catch (Throwable th3) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th3, null, new com.moengage.campaigns.core.internal.repository.local.a(this, 8), 4);
        }
    }

    public final void d(Context context) {
        t tVar = this.f23916a;
        context.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 0), 7);
            tVar.c().c(new com.moengage.core.internal.executor.e("TAG_CAMPAIGNS_CORE_CLICK_TRACK_SYNC", true, new androidx.activity.d(14, this, context)));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.analytics.internal.d(this, 20), 4);
        }
    }
}
