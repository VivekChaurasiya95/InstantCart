package androidx.work.impl;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.WorkManager$UpdateResult;
import androidx.work.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {
    public static final androidx.work.y a(final g0 g0Var, final q qVar, final String str) {
        qVar.getClass();
        str.getClass();
        g0Var.getClass();
        androidx.work.s sVar = qVar.b.p;
        String strConcat = "enqueueUniquePeriodic_".concat(str);
        androidx.appcompat.app.r rVar = ((androidx.work.impl.utils.taskexecutor.c) qVar.f12702d).f12776a;
        rVar.getClass();
        return com.facebook.appevents.internal.e.N(sVar, strConcat, rVar, new Function0<Unit>() { // from class: androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                final g0 g0Var2 = g0Var;
                final q qVar2 = qVar;
                final String str2 = str;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.work.impl.WorkerUpdater$enqueueUniquelyNamedPeriodic$1$enqueueNew$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        List listC = kotlin.collections.z.c(g0Var2);
                        androidx.work.impl.utils.e.a(new n(qVar2, str2, ExistingWorkPolicy.KEEP, listC, null));
                        return Unit.f87273a;
                    }
                };
                androidx.work.impl.model.x xVarD = qVar2.f12701c.D();
                ArrayList arrayListK = xVarD.k(str2);
                if (arrayListK.size() > 1) {
                    kotlinx.io.a.y("Can't apply UPDATE policy to the chains of work.");
                    return null;
                }
                androidx.work.impl.model.q qVar3 = (androidx.work.impl.model.q) CollectionsKt.firstOrNull(arrayListK);
                if (qVar3 == null) {
                    function0.invoke();
                } else {
                    String str3 = qVar3.f12641a;
                    androidx.work.impl.model.s sVarJ = xVarD.j(str3);
                    if (sVarJ == null) {
                        defpackage.e.f(androidx.camera.camera2.internal.l.q("WorkSpec with ", str3, ", that matches a name \"", str2, "\", wasn't found"));
                        return null;
                    }
                    if (!sVarJ.d()) {
                        kotlinx.io.a.y("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                        return null;
                    }
                    if (qVar3.b == WorkInfo$State.CANCELLED) {
                        xVarD.c(str3);
                        function0.invoke();
                    } else {
                        final androidx.work.impl.model.s sVarB = androidx.work.impl.model.s.b(g0Var2.b, qVar3.f12641a, null, null, null, 0, 0L, 0, 0, 0L, 0, 16777214);
                        e eVar = qVar2.f12704f;
                        eVar.getClass();
                        final WorkDatabase workDatabase = qVar2.f12701c;
                        workDatabase.getClass();
                        androidx.work.b bVar = qVar2.b;
                        bVar.getClass();
                        final List list = qVar2.f12703e;
                        list.getClass();
                        final Set set = g0Var2.f12392c;
                        final String str4 = sVarB.f12654a;
                        final androidx.work.impl.model.s sVarJ2 = workDatabase.D().j(str4);
                        if (sVarJ2 == null) {
                            com.google.gson.internal.c.t(defpackage.w.D("Worker with ", str4, " doesn't exist"));
                            return null;
                        }
                        if (sVarJ2.b.isFinished()) {
                            WorkManager$UpdateResult workManager$UpdateResult = WorkManager$UpdateResult.NOT_APPLIED;
                        } else {
                            if (sVarJ2.d() ^ sVarB.d()) {
                                StringBuilder sb = new StringBuilder("Can't update ");
                                WorkerUpdater$updateWorkImpl$type$1 workerUpdater$updateWorkImpl$type$1 = WorkerUpdater$updateWorkImpl$type$1.b;
                                sb.append((String) workerUpdater$updateWorkImpl$type$1.invoke(sVarJ2));
                                sb.append(" Worker to ");
                                kotlinx.io.a.y(androidx.camera.camera2.internal.l.v(sb, (String) workerUpdater$updateWorkImpl$type$1.invoke(sVarB), " Worker. Update operation must preserve worker's type."));
                                return null;
                            }
                            final boolean zE = eVar.e(str4);
                            if (!zE) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((g) it.next()).a(str4);
                                }
                            }
                            workDatabase.u(new androidx.compose.foundation.relocation.b(new Runnable() { // from class: androidx.work.impl.t
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WorkDatabase workDatabase2 = workDatabase;
                                    androidx.work.impl.model.x xVarD2 = workDatabase2.D();
                                    androidx.work.impl.model.z zVarE = workDatabase2.E();
                                    androidx.work.impl.model.s sVar2 = sVarJ2;
                                    WorkInfo$State workInfo$State = sVar2.b;
                                    int i2 = sVar2.f12663k;
                                    long j2 = sVar2.n;
                                    int i3 = sVar2.t + 1;
                                    int i4 = sVar2.s;
                                    long j3 = sVar2.u;
                                    int i5 = sVar2.v;
                                    androidx.work.impl.model.s sVar3 = sVarB;
                                    androidx.work.impl.model.s sVarB2 = androidx.work.impl.model.s.b(sVar3, null, workInfo$State, null, null, i2, j2, i4, i3, j3, i5, 12835837);
                                    if (sVar3.v == 1) {
                                        sVarB2.u = sVar3.u;
                                        sVarB2.v++;
                                    }
                                    androidx.work.impl.model.s sVarH0 = com.bumptech.glide.d.H0(list, sVarB2);
                                    WorkDatabase_Impl workDatabase_Impl = xVarD2.f12671a;
                                    workDatabase_Impl.b();
                                    workDatabase_Impl.c();
                                    try {
                                        androidx.work.impl.model.i iVar = xVarD2.f12672c;
                                        androidx.sqlite.db.framework.h hVarG = iVar.g();
                                        try {
                                            iVar.r(hVarG, sVarH0);
                                            hVarG.a();
                                            iVar.p(hVarG);
                                            workDatabase_Impl.v();
                                            workDatabase_Impl.r();
                                            WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) zVarE.b;
                                            workDatabase_Impl2.b();
                                            androidx.work.impl.model.i iVar2 = (androidx.work.impl.model.i) zVarE.f12686d;
                                            androidx.sqlite.db.framework.h hVarG2 = iVar2.g();
                                            String str5 = str4;
                                            hVarG2.n0(1, str5);
                                            try {
                                                workDatabase_Impl2.c();
                                                try {
                                                    hVarG2.a();
                                                    workDatabase_Impl2.v();
                                                    workDatabase_Impl2.r();
                                                    iVar2.p(hVarG2);
                                                    zVarE.H(str5, set);
                                                    if (zE) {
                                                        return;
                                                    }
                                                    xVarD2.l(-1L, str5);
                                                    workDatabase2.C().f(str5);
                                                } catch (Throwable th) {
                                                    workDatabase_Impl2.r();
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                iVar2.p(hVarG2);
                                                throw th2;
                                            }
                                        } catch (Throwable th3) {
                                            iVar.p(hVarG);
                                            throw th3;
                                        }
                                    } catch (Throwable th4) {
                                        workDatabase_Impl.r();
                                        throw th4;
                                    }
                                }
                            }, 16));
                            if (!zE) {
                                j.b(bVar, workDatabase, list);
                            }
                            WorkManager$UpdateResult workManager$UpdateResult2 = WorkManager$UpdateResult.NOT_APPLIED;
                        }
                    }
                }
                return Unit.f87273a;
            }
        });
    }
}
