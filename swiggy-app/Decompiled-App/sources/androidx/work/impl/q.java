package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.lifecycle.MediatorLiveData;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.e0;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import in.swiggy.android.CommonAppApplication;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class q extends e0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f12698l = androidx.work.r.g("WorkManagerImpl");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static q f12699m = null;
    public static q n = null;
    public static final Object o = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12700a;
    public final androidx.work.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkDatabase f12701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.utils.taskexecutor.a f12702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f12703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f12704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.appcompat.app.v f12705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12706h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f12707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile androidx.work.multiprocess.p f12708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.work.impl.constraints.trackers.k f12709k;

    public q(Context context, final androidx.work.b bVar, androidx.work.impl.utils.taskexecutor.a aVar, final WorkDatabase workDatabase, final List list, e eVar, androidx.work.impl.constraints.trackers.k kVar) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            defpackage.e.f("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        androidx.work.r rVar = new androidx.work.r(bVar.f12360k);
        synchronized (androidx.work.r.b) {
            try {
                if (androidx.work.r.f12905c == null) {
                    androidx.work.r.f12905c = rVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12700a = applicationContext;
        this.f12702d = aVar;
        this.f12701c = workDatabase;
        this.f12704f = eVar;
        this.f12709k = kVar;
        this.b = bVar;
        this.f12703e = list;
        androidx.work.impl.utils.taskexecutor.c cVar = (androidx.work.impl.utils.taskexecutor.c) aVar;
        kotlinx.coroutines.z zVar = cVar.b;
        zVar.getClass();
        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(zVar);
        this.f12705g = new androidx.appcompat.app.v(workDatabase, 14);
        final androidx.appcompat.app.r rVar2 = cVar.f12776a;
        String str = j.f12609a;
        eVar.a(new a() { // from class: androidx.work.impl.h
            @Override // androidx.work.impl.a
            public final void c(androidx.work.impl.model.k kVar2, boolean z) {
                rVar2.execute(new i(list, kVar2, bVar, workDatabase, 0));
            }
        });
        aVar.a(new androidx.work.impl.utils.f(applicationContext, this));
        String str2 = m.f12612a;
        if (androidx.work.impl.utils.m.a(applicationContext, bVar)) {
            androidx.work.impl.model.x xVarD = workDatabase.D();
            xVarD.getClass();
            kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(kotlinx.coroutines.flow.i.i(kotlinx.coroutines.flow.i.e(new kotlinx.coroutines.flow.n(androidx.room.b.b(xVarD.f12671a, false, new String[]{"workspec"}, new androidx.work.impl.model.w(xVarD, androidx.room.x.a(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"))), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1(4, null), 2), -1, BufferOverflow.SUSPEND)), new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2(applicationContext, null), 3), qVarA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static q e(Context context) {
        q qVarE;
        Object obj = o;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        qVarE = f12699m;
                        if (qVarE == null) {
                            qVarE = n;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return qVarE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (qVarE == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof androidx.work.a)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            g(applicationContext, ((CommonAppApplication) ((androidx.work.a) applicationContext)).p());
            qVarE = e(applicationContext);
        }
        return qVarE;
    }

    public static void g(Context context, androidx.work.b bVar) {
        synchronized (o) {
            try {
                q qVar = f12699m;
                if (qVar != null && n != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (qVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (n == null) {
                        n = r.a(applicationContext, bVar);
                    }
                    f12699m = n;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.e0
    public final androidx.work.y b(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.a0 a0Var) {
        return existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.UPDATE ? u.a(a0Var, this, str) : d(str, existingPeriodicWorkPolicy, a0Var).a();
    }

    public final n d(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.a0 a0Var) {
        return new n(this, str, existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP ? ExistingWorkPolicy.KEEP : ExistingWorkPolicy.REPLACE, Collections.singletonList(a0Var), null);
    }

    public final MediatorLiveData f(UUID uuid) {
        androidx.work.impl.model.x xVarD = this.f12701c.D();
        List listSingletonList = Collections.singletonList(uuid.toString());
        xVarD.getClass();
        StringBuilder sbI = coil3.svg.internal.a.I();
        sbI.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = listSingletonList.size();
        coil3.svg.internal.a.f(size, sbI);
        sbI.append(")");
        androidx.room.x xVarA = androidx.room.x.a(size, sbI.toString());
        Iterator it = listSingletonList.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            xVarA.n0(i2, (String) it.next());
            i2++;
        }
        androidx.room.i iVarJ = xVarD.f12671a.j();
        String[] strArr = {"WorkTag", "WorkProgress", "workspec"};
        androidx.work.impl.model.v vVar = new androidx.work.impl.model.v(xVarD, xVarA, 0);
        iVarJ.b.g(strArr);
        androidx.compose.foundation.text.input.internal.n nVar = iVarJ.f11822g;
        nVar.getClass();
        return androidx.work.impl.utils.n.a(new androidx.room.o((androidx.room.u) nVar.b, nVar, strArr, vVar), new com.moengage.core.internal.utils.a(15), this.f12702d);
    }

    public final void h() {
        synchronized (o) {
            try {
                this.f12706h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f12707i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f12707i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        androidx.work.s sVar = this.b.p;
        androidx.compose.foundation.relocation.b bVar = new androidx.compose.foundation.relocation.b(this, 22);
        sVar.getClass();
        boolean zB0 = com.bumptech.glide.d.b0();
        if (zB0) {
            try {
                Trace.beginSection(com.bumptech.glide.d.E0("ReschedulingWork"));
            } finally {
                if (zB0) {
                    Trace.endSection();
                }
            }
        }
        bVar.invoke();
    }

    public final void j() {
        try {
            String str = RemoteWorkManagerClient.f12849j;
            this.f12708j = (androidx.work.multiprocess.p) RemoteWorkManagerClient.class.getConstructor(Context.class, q.class).newInstance(this.f12700a, this);
        } catch (Throwable th) {
            androidx.work.r.e().b(f12698l, "Unable to initialize multi-process support", th);
        }
    }
}
