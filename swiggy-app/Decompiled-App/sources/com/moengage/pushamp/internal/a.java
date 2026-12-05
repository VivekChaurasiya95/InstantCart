package com.moengage.pushamp.internal;

import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.impl.utils.k;
import androidx.work.u;
import com.facebook.appevents.codeless.i;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import com.moengage.pushamp.internal.work.PushAmpSyncWorker;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f24625a = new Object();

    public static void a(Context context) throws InterruptedException {
        context.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(27), 7);
        if (com.google.android.play.core.appupdate.b.b) {
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(28), 7);
        } else {
            Map map = q.b;
            map.getClass();
            CountDownLatch countDownLatch = new CountDownLatch(map.size());
            for (t tVar : map.values()) {
                if (!tVar.c().e(new com.moengage.core.internal.executor.e("PUSH_AMP_DATA_SYNC_JOB", true, new androidx.camera.camera2.internal.compat.g(29, tVar, context, countDownLatch)))) {
                    countDownLatch.countDown();
                }
            }
            countDownLatch.await();
        }
        b(context);
    }

    public static void b(Context context) {
        context.getClass();
        synchronized (f24625a) {
            try {
                Map map = q.b;
                map.getClass();
                if (!i.z(map)) {
                } else {
                    c(context, i.t(map));
                }
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(23), 4);
            }
        }
    }

    public static void c(Context context, long j2) {
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(24), 7);
            androidx.work.t tVar = (androidx.work.t) new androidx.work.t(PushAmpSyncWorker.class).a("PUSH_AMP_BACKGROUND_DATA_SYNC_WORKER");
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            networkType2.getClass();
            tVar.f12388c.f12662j = new androidx.work.e(new k(null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
            u uVar = (u) ((androidx.work.t) tVar.f(j2, TimeUnit.MILLISECONDS)).b();
            context.getClass();
            androidx.work.impl.q qVarE = androidx.work.impl.q.e(context);
            qVarE.getClass();
            qVarE.c("PUSH_AMP_BACKGROUND_DATA_SYNC_WORKER", ExistingWorkPolicy.REPLACE, uVar);
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(25), 4);
        }
        Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(26), 7);
    }
}
