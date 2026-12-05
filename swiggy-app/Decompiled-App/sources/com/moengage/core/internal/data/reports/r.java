package com.moengage.core.internal.data.reports;

import android.content.Context;
import androidx.appcompat.app.v;
import com.google.android.exoplayer2.source.l0;
import com.google.mlkit.common.MlKitException;
import com.moengage.core.internal.executor.ExecutorServiceType;
import com.moengage.core.internal.model.t;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ScheduledExecutorService f24046a;
    public static final v b = new v(28);

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(Context context, String str, ReportSyncTriggerPoint reportSyncTriggerPoint) {
        context.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 7), 7);
        if (com.google.android.play.core.appupdate.b.b && str.equals("SYNC_TYPE_APP_BACKGROUND_FALLBACK_SYNC")) {
            com.moengage.firebase.a.q(0, null, null, new h(11), 7);
            b.y(context, "SYNC_TYPE_APP_BACKGROUND_FALLBACK_SYNC");
            return true;
        }
        try {
            com.moengage.firebase.a.q(0, null, null, new h(12), 7);
            boolean zJ = j(context, reportSyncTriggerPoint, str.equals("SYNC_TYPE_APP_BACKGROUND_SYNC"));
            com.moengage.firebase.a.q(0, null, null, new q(zJ, 0), 7);
            com.moengage.firebase.a.q(0, null, null, new h(13), 7);
            return zJ;
        } catch (Throwable th) {
            try {
                Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new h(14), 4);
                return false;
            } finally {
                Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new h(13), 7);
            }
        }
    }

    public static void b(Context context, t tVar, ReportSyncTriggerPoint reportSyncTriggerPoint, boolean z) {
        context.getClass();
        tVar.getClass();
        reportSyncTriggerPoint.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new o(z, 0), 7);
        m mVarE = com.moengage.core.internal.h.e(tVar);
        int i2 = 1;
        if (z) {
            tVar.c().e(new com.moengage.core.internal.executor.e("BATCH_DATA", true, new g(mVarE, context, reportSyncTriggerPoint, i2)));
        } else if (z) {
            androidx.work.impl.model.p.j();
        } else {
            mVarE.b(context, false);
            mVarE.d(context, reportSyncTriggerPoint, com.google.android.play.core.appupdate.b.b);
        }
    }

    public static void c(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(20), 7);
        com.moengage.core.internal.h.e(tVar).b(context, false);
    }

    public static void d(Context context, t tVar, ReportSyncTriggerPoint reportSyncTriggerPoint, boolean z) {
        context.getClass();
        tVar.getClass();
        reportSyncTriggerPoint.getClass();
        com.moengage.core.internal.h.e(tVar).b(context, z);
        i(context, tVar, reportSyncTriggerPoint);
    }

    public static void e(Context context) {
        context.getClass();
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new h(6), 7);
            h();
            androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
            qVarE.getClass();
            androidx.work.impl.utils.d.e(qVarE, "SYNC_TYPE_APP_BACKGROUND_FALLBACK_SYNC");
            androidx.work.impl.utils.d.e(qVarE, "SYNC_TYPE_BACKGROUND_MODE_PERIODIC_SYNC");
            androidx.work.impl.utils.d.e(qVarE, "SYNC_TYPE_APP_BACKGROUND_SYNC");
            androidx.work.impl.utils.d.e(qVarE, "SYNC_TYPE_PERIODIC_BACKGROUND_SYNC");
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new h(6), 4);
        }
    }

    public static void f(Context context) {
        boolean z;
        Executor executorNewCachedThreadPool;
        context.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new b(19), 7);
        try {
            com.moengage.firebase.a.q(0, null, null, new b(21), 7);
            Map map = com.moengage.core.internal.q.b;
            map.getClass();
            if (!map.isEmpty()) {
                Iterator it = map.values().iterator();
                loop0: while (true) {
                    z = true;
                    while (true) {
                        if (!it.hasNext()) {
                            break loop0;
                        }
                        t tVar = (t) it.next();
                        if (!z || !tVar.b.a().f23934a || !tVar.b().f24495c.f24438i) {
                            z = false;
                        }
                    }
                }
                if (z) {
                    androidx.profileinstaller.f fVar = new androidx.profileinstaller.f(context, 3);
                    Map map2 = com.moengage.core.internal.q.b;
                    map2.getClass();
                    final long jL0 = com.google.android.gms.dynamite.f.l0(map2);
                    Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new Function0() { // from class: com.moengage.core.internal.data.reports.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return androidx.camera.camera2.internal.l.k(jL0, "Core_ReportsManager setupForegroundPeriodicFlush() : Scheduling sync, time: ");
                        }
                    }, 7);
                    ScheduledExecutorService scheduledExecutorService = f24046a;
                    if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                        ExecutorServiceType executorServiceType = ExecutorServiceType.SCHEDULED_POOL;
                        com.google.android.gms.common.util.concurrent.a aVar = new com.google.android.gms.common.util.concurrent.a(com.facebook.appevents.f.C("Core-DataSync", null), 1);
                        int i2 = com.moengage.core.internal.executor.d.f24084a[executorServiceType.ordinal()];
                        if (i2 == 1) {
                            executorNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
                        } else if (i2 == 2) {
                            executorNewCachedThreadPool = Executors.newFixedThreadPool(1, aVar);
                        } else {
                            if (i2 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            executorNewCachedThreadPool = Executors.newScheduledThreadPool(1, aVar);
                        }
                        if (executorNewCachedThreadPool == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.util.concurrent.ScheduledExecutorService");
                        }
                        f24046a = (ScheduledExecutorService) executorNewCachedThreadPool;
                    }
                    ScheduledExecutorService scheduledExecutorService2 = f24046a;
                    if (scheduledExecutorService2 != null) {
                        scheduledExecutorService2.scheduleWithFixedDelay(fVar, jL0, jL0, TimeUnit.SECONDS);
                    }
                }
            }
        } catch (Throwable th) {
            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new b(21), 4);
        }
        b.y(context, "SYNC_TYPE_APP_BACKGROUND_FALLBACK_SYNC");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    public static void g(Context context, int i2) {
        int iD;
        long j2;
        long j3;
        context.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new h(15), 7);
        int i3 = i2 == -1 ? 1 : i2 + 1;
        if (i2 != -1) {
            if (i2 != 1) {
                j2 = -1;
            } else {
                Random.f87473a.getClass();
                iD = Random.b.d(180, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            }
            j3 = j2;
            if (i3 > 2) {
                com.moengage.firebase.a.q(0, null, null, new h(16), 7);
            } else {
                b.A(context, new com.moengage.core.internal.model.reports.c(j3, "SYNC_TYPE_BACKGROUND_SYNC_RETRY", ReportSyncTriggerPoint.BACKGROUND_SYNC_RETRY, o0.b(new Pair("ATTEMPT_COUNT", Integer.valueOf(i3)))));
            }
        }
        Random.f87473a.getClass();
        iD = Random.b.d(60, 180);
        j2 = iD;
        j3 = j2;
        if (i3 > 2) {
            com.moengage.firebase.a.q(0, null, null, new h(16), 7);
        } else {
            b.A(context, new com.moengage.core.internal.model.reports.c(j3, "SYNC_TYPE_BACKGROUND_SYNC_RETRY", ReportSyncTriggerPoint.BACKGROUND_SYNC_RETRY, o0.b(new Pair("ATTEMPT_COUNT", Integer.valueOf(i3)))));
        }
    }

    public static void h() {
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new h(7), 7);
        ScheduledExecutorService scheduledExecutorService = f24046a;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        com.moengage.firebase.a.q(0, null, null, new h(8), 7);
        ScheduledExecutorService scheduledExecutorService2 = f24046a;
        if (scheduledExecutorService2 != null) {
            scheduledExecutorService2.shutdownNow();
        }
    }

    public static void i(Context context, t tVar, ReportSyncTriggerPoint reportSyncTriggerPoint) {
        context.getClass();
        tVar.getClass();
        reportSyncTriggerPoint.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(18), 7);
        com.moengage.core.internal.h.e(tVar).e(context, reportSyncTriggerPoint);
    }

    public static boolean j(Context context, ReportSyncTriggerPoint reportSyncTriggerPoint, boolean z) throws InterruptedException {
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new h(4), 7);
        if (com.google.android.play.core.appupdate.b.b) {
            com.moengage.firebase.a.q(0, null, null, new h(5), 7);
            return true;
        }
        Map map = com.moengage.core.internal.q.b;
        map.getClass();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        CountDownLatch countDownLatch = new CountDownLatch(map.size());
        for (t tVar : map.values()) {
            Context context2 = context;
            ReportSyncTriggerPoint reportSyncTriggerPoint2 = reportSyncTriggerPoint;
            boolean z2 = z;
            if (!tVar.c().e(new com.moengage.core.internal.executor.e("CORE_BACKGROUND_DATA_SYNC", true, new l0(ref$BooleanRef, tVar, context2, z2, reportSyncTriggerPoint2, countDownLatch)))) {
                countDownLatch.countDown();
            }
            context = context2;
            z = z2;
            reportSyncTriggerPoint = reportSyncTriggerPoint2;
        }
        countDownLatch.await();
        return ref$BooleanRef.f87424a;
    }
}
