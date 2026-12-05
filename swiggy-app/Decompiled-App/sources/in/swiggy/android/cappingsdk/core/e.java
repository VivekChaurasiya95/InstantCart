package in.swiggy.android.cappingsdk.core;

import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.a0;
import androidx.work.e0;
import androidx.work.z;
import in.swiggy.android.cappingsdk.workers.CappingCleanupWorker;
import in.swiggy.android.cappingsdk.workers.SyncCappingWorker;
import in.swiggy.android.commons.utils.t;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f30862a;
    public final in.swiggy.android.cappingsdk.data.models.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.data.b f30863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f30864d;

    public e(e0 e0Var, in.swiggy.android.cappingsdk.data.models.d dVar, in.swiggy.android.cappingsdk.data.b bVar, d dVar2) {
        e0Var.getClass();
        dVar.getClass();
        bVar.getClass();
        dVar2.getClass();
        this.f30862a = e0Var;
        this.b = dVar;
        this.f30863c = bVar;
        this.f30864d = dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0165  */
    /* JADX WARN: Code duplicated, block: B:51:0x016f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0179  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0179, please report this as an issue */
    public final Object a(ContinuationImpl continuationImpl) throws Throwable {
        SchedulerImpl$scheduleWorkersIfRequired$1 schedulerImpl$scheduleWorkersIfRequired$1;
        Object failure;
        in.swiggy.android.cappingsdk.data.models.d dVar;
        in.swiggy.android.cappingsdk.data.models.d dVar2;
        String str;
        in.swiggy.android.cappingsdk.data.b bVar;
        String str2;
        in.swiggy.android.cappingsdk.data.models.d dVar3;
        in.swiggy.android.cappingsdk.data.models.d dVar4;
        String str3 = "";
        if (continuationImpl instanceof SchedulerImpl$scheduleWorkersIfRequired$1) {
            schedulerImpl$scheduleWorkersIfRequired$1 = (SchedulerImpl$scheduleWorkersIfRequired$1) continuationImpl;
            int i2 = schedulerImpl$scheduleWorkersIfRequired$1.f30853e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                schedulerImpl$scheduleWorkersIfRequired$1.f30853e = i2 - Integer.MIN_VALUE;
            } else {
                schedulerImpl$scheduleWorkersIfRequired$1 = new SchedulerImpl$scheduleWorkersIfRequired$1(this, continuationImpl);
            }
        } else {
            schedulerImpl$scheduleWorkersIfRequired$1 = new SchedulerImpl$scheduleWorkersIfRequired$1(this, continuationImpl);
        }
        Object objD = schedulerImpl$scheduleWorkersIfRequired$1.f30851c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = schedulerImpl$scheduleWorkersIfRequired$1.f30853e;
        e0 e0Var = this.f30862a;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        in.swiggy.android.cappingsdk.data.b bVar2 = this.f30863c;
        in.swiggy.android.cappingsdk.data.models.d dVar5 = this.b;
        d dVar6 = this.f30864d;
        if (i3 != 0) {
            if (i3 == 1) {
                dVar2 = schedulerImpl$scheduleWorkersIfRequired$1.b;
                dVar = schedulerImpl$scheduleWorkersIfRequired$1.f30850a;
                l.b(objD);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dVar3 = schedulerImpl$scheduleWorkersIfRequired$1.b;
                dVar4 = schedulerImpl$scheduleWorkersIfRequired$1.f30850a;
                l.b(objD);
                str2 = "cappingsdk_config";
                bVar = bVar2;
            }
            if (((Boolean) objD).booleanValue() || dVar4 == null || dVar4.f30892c != dVar3.f30892c) {
                z zVar = new z(SyncCappingWorker.class, dVar5.f30892c, timeUnit);
                NetworkType networkType = NetworkType.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                NetworkType networkType2 = NetworkType.CONNECTED;
                zVar.f12388c.f12662j = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
                e0Var.b("SyncCappingWorker_periodic", ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, (a0) ((z) zVar.a("SyncCappingWorker")).b());
                dVar6.a("scheduled SyncCappingWorker_periodic every " + dVar5.f30892c);
            }
            r rVar = t.f32023a;
            rVar.getClass();
            String strD = rVar.d(in.swiggy.android.cappingsdk.data.models.d.Companion.serializer(), dVar3);
            bVar.getClass();
            bVar.f30868a.edit().putString(str2, strD).apply();
            return Unit.f87273a;
        }
        l.b(objD);
        try {
            k kVar = Result.b;
            r rVar2 = t.f32023a;
            String string = bVar2.f30868a.getString("cappingsdk_config", "");
            if (string != null) {
                str3 = string;
            }
            rVar2.getClass();
            failure = (in.swiggy.android.cappingsdk.data.models.d) rVar2.b(str3, in.swiggy.android.cappingsdk.data.models.d.Companion.serializer());
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        in.swiggy.android.cappingsdk.data.models.d dVar7 = (in.swiggy.android.cappingsdk.data.models.d) failure;
        dVar6.a("prefsJson:" + (dVar7 != null ? dVar7.toString() : null));
        dVar6.a("serverJson:" + dVar5);
        schedulerImpl$scheduleWorkersIfRequired$1.f30850a = dVar7;
        schedulerImpl$scheduleWorkersIfRequired$1.b = dVar5;
        schedulerImpl$scheduleWorkersIfRequired$1.f30853e = 1;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD2 = n.D(kotlinx.coroutines.scheduling.d.f88225a, new SchedulerImpl$isWorkerScheduledBefore$2(this, "CappingCleanupWorker", null), schedulerImpl$scheduleWorkersIfRequired$1);
        if (objD2 != coroutineSingletons) {
            dVar = dVar7;
            objD = objD2;
            dVar2 = dVar5;
        }
        return coroutineSingletons;
        if (((Boolean) objD).booleanValue() && dVar != null) {
            str = "cappingsdk_config";
            bVar = bVar2;
            if (dVar.b == dVar2.b) {
                str2 = str;
            }
            schedulerImpl$scheduleWorkersIfRequired$1.f30850a = dVar;
            schedulerImpl$scheduleWorkersIfRequired$1.b = dVar2;
            schedulerImpl$scheduleWorkersIfRequired$1.f30853e = 2;
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new SchedulerImpl$isWorkerScheduledBefore$2(this, "SyncCappingWorker", null), schedulerImpl$scheduleWorkersIfRequired$1);
            if (objD != coroutineSingletons) {
                dVar3 = dVar2;
                dVar4 = dVar;
                if (((Boolean) objD).booleanValue()) {
                    z zVar2 = new z(SyncCappingWorker.class, dVar5.f30892c, timeUnit);
                    NetworkType networkType3 = NetworkType.NOT_REQUIRED;
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    NetworkType networkType4 = NetworkType.CONNECTED;
                    zVar2.f12388c.f12662j = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType4, null), networkType4, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet2));
                    e0Var.b("SyncCappingWorker_periodic", ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, (a0) ((z) zVar2.a("SyncCappingWorker")).b());
                    dVar6.a("scheduled SyncCappingWorker_periodic every " + dVar5.f30892c);
                } else {
                    z zVar3 = new z(SyncCappingWorker.class, dVar5.f30892c, timeUnit);
                    NetworkType networkType5 = NetworkType.NOT_REQUIRED;
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    NetworkType networkType6 = NetworkType.CONNECTED;
                    zVar3.f12388c.f12662j = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType6, null), networkType6, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet3));
                    e0Var.b("SyncCappingWorker_periodic", ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, (a0) ((z) zVar3.a("SyncCappingWorker")).b());
                    dVar6.a("scheduled SyncCappingWorker_periodic every " + dVar5.f30892c);
                }
                r rVar3 = t.f32023a;
                rVar3.getClass();
                String strD2 = rVar3.d(in.swiggy.android.cappingsdk.data.models.d.Companion.serializer(), dVar3);
                bVar.getClass();
                bVar.f30868a.edit().putString(str2, strD2).apply();
                return Unit.f87273a;
            }
            return coroutineSingletons;
        }
        str = "cappingsdk_config";
        bVar = bVar2;
        str2 = str;
        z zVar4 = new z(CappingCleanupWorker.class, dVar5.b, timeUnit);
        NetworkType networkType7 = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        NetworkType networkType8 = NetworkType.CONNECTED;
        zVar4.f12388c.f12662j = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType8, null), networkType8, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet4));
        e0Var.b("CappingCleanupWorker", ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, (a0) ((z) zVar4.a("CappingCleanupWorker")).b());
        dVar6.a("scheduled CappingCleanupWorker every " + dVar5.b);
        schedulerImpl$scheduleWorkersIfRequired$1.f30850a = dVar;
        schedulerImpl$scheduleWorkersIfRequired$1.b = dVar2;
        schedulerImpl$scheduleWorkersIfRequired$1.f30853e = 2;
        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
        objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new SchedulerImpl$isWorkerScheduledBefore$2(this, "SyncCappingWorker", null), schedulerImpl$scheduleWorkersIfRequired$1);
        if (objD != coroutineSingletons) {
            dVar3 = dVar2;
            dVar4 = dVar;
            if (((Boolean) objD).booleanValue()) {
                z zVar5 = new z(SyncCappingWorker.class, dVar5.f30892c, timeUnit);
                NetworkType networkType9 = NetworkType.NOT_REQUIRED;
                LinkedHashSet linkedHashSet5 = new LinkedHashSet();
                NetworkType networkType10 = NetworkType.CONNECTED;
                zVar5.f12388c.f12662j = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType10, null), networkType10, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet5));
                e0Var.b("SyncCappingWorker_periodic", ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, (a0) ((z) zVar5.a("SyncCappingWorker")).b());
                dVar6.a("scheduled SyncCappingWorker_periodic every " + dVar5.f30892c);
            } else {
                z zVar6 = new z(SyncCappingWorker.class, dVar5.f30892c, timeUnit);
                NetworkType networkType11 = NetworkType.NOT_REQUIRED;
                LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                NetworkType networkType12 = NetworkType.CONNECTED;
                zVar6.f12388c.f12662j = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType12, null), networkType12, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet6));
                e0Var.b("SyncCappingWorker_periodic", ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, (a0) ((z) zVar6.a("SyncCappingWorker")).b());
                dVar6.a("scheduled SyncCappingWorker_periodic every " + dVar5.f30892c);
            }
            r rVar4 = t.f32023a;
            rVar4.getClass();
            String strD3 = rVar4.d(in.swiggy.android.cappingsdk.data.models.d.Companion.serializer(), dVar3);
            bVar.getClass();
            bVar.f30868a.edit().putString(str2, strD3).apply();
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}
