package androidx.work.impl;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.h0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.h1;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.model.s f12503a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.model.z f12505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.impl.utils.taskexecutor.c f12506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.b f12507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.work.s f12508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f12509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WorkDatabase f12510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.work.impl.model.x f12511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.work.impl.model.c f12512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f12513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f12514m;
    public final h1 n;

    public c0(w wVar) {
        androidx.work.impl.model.s sVar = wVar.f12788e;
        this.f12503a = sVar;
        this.b = wVar.f12790g;
        String str = sVar.f12654a;
        this.f12504c = str;
        this.f12505d = wVar.f12791h;
        this.f12506e = wVar.b;
        androidx.work.b bVar = wVar.f12785a;
        this.f12507f = bVar;
        this.f12508g = bVar.f12353d;
        this.f12509h = wVar.f12786c;
        WorkDatabase workDatabase = wVar.f12787d;
        this.f12510i = workDatabase;
        this.f12511j = workDatabase.D();
        this.f12512k = workDatabase.x();
        ArrayList arrayList = wVar.f12789f;
        this.f12513l = arrayList;
        this.f12514m = androidx.camera.camera2.internal.l.v(defpackage.w.v("Work [ id=", str, ", tags={ "), CollectionsKt.b0(arrayList, ",", null, null, null, 62), " } ]");
        this.n = kotlinx.coroutines.n.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static final Object a(c0 c0Var, ContinuationImpl continuationImpl) throws Throwable {
        WorkerWrapper$runWorker$1 workerWrapper$runWorker$1;
        WorkerWrapper$runWorker$1 workerWrapper$runWorker$2;
        CoroutineSingletons coroutineSingletons;
        OverwritingInputMerger overwritingInputMerger;
        androidx.work.g gVarA;
        String str;
        final c0 c0Var2 = c0Var;
        String str2 = c0Var2.f12504c;
        androidx.work.impl.utils.taskexecutor.c cVar = c0Var2.f12506e;
        WorkDatabase workDatabase = c0Var2.f12510i;
        androidx.work.b bVar = c0Var2.f12507f;
        androidx.work.s sVar = bVar.p;
        androidx.work.impl.model.s sVar2 = c0Var2.f12503a;
        if (continuationImpl instanceof WorkerWrapper$runWorker$1) {
            workerWrapper$runWorker$1 = (WorkerWrapper$runWorker$1) continuationImpl;
            int i2 = workerWrapper$runWorker$1.f12410d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                workerWrapper$runWorker$1.f12410d = i2 - Integer.MIN_VALUE;
            } else {
                workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(c0Var2, continuationImpl);
            }
        } else {
            workerWrapper$runWorker$1 = new WorkerWrapper$runWorker$1(c0Var2, continuationImpl);
        }
        Object objD = workerWrapper$runWorker$1.b;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = workerWrapper$runWorker$1.f12410d;
        try {
            if (i3 == 0) {
                kotlin.l.b(objD);
                h0 h0Var = bVar.f12354e;
                sVar.getClass();
                final boolean zB0 = com.bumptech.glide.d.b0();
                final String str3 = sVar2.x;
                String str4 = sVar2.f12655c;
                if (!zB0 || str3 == null) {
                    workerWrapper$runWorker$2 = workerWrapper$runWorker$1;
                    coroutineSingletons = coroutineSingletons2;
                } else {
                    int iHashCode = sVar2.hashCode();
                    if (Build.VERSION.SDK_INT >= 29) {
                        androidx.tracing.a.a(iHashCode, com.bumptech.glide.d.E0(str3));
                        workerWrapper$runWorker$2 = workerWrapper$runWorker$1;
                        coroutineSingletons = coroutineSingletons2;
                    } else {
                        String strE0 = com.bumptech.glide.d.E0(str3);
                        try {
                            if (com.bumptech.glide.d.f14987d == null) {
                                coroutineSingletons = coroutineSingletons2;
                                workerWrapper$runWorker$2 = workerWrapper$runWorker$1;
                                try {
                                    com.bumptech.glide.d.f14987d = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                                } catch (Exception e2) {
                                    e = e2;
                                    com.bumptech.glide.d.W("asyncTraceBegin", e);
                                }
                            } else {
                                workerWrapper$runWorker$2 = workerWrapper$runWorker$1;
                                coroutineSingletons = coroutineSingletons2;
                            }
                            Method method = com.bumptech.glide.d.f14987d;
                            if (method == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            method.invoke(null, Long.valueOf(com.bumptech.glide.d.b), strE0, Integer.valueOf(iHashCode));
                        } catch (Exception e3) {
                            e = e3;
                            workerWrapper$runWorker$2 = workerWrapper$runWorker$1;
                            coroutineSingletons = coroutineSingletons2;
                        }
                    }
                }
                final int i4 = 0;
                Boolean bool = (Boolean) workDatabase.u(new androidx.compose.foundation.relocation.b(new Callable(c0Var2) { // from class: androidx.work.impl.v
                    public final /* synthetic */ c0 b;

                    {
                        this.b = c0Var2;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z;
                        int i5 = i4;
                        c0 c0Var3 = this.b;
                        switch (i5) {
                            case 0:
                                androidx.work.impl.model.s sVar3 = c0Var3.f12503a;
                                WorkInfo$State workInfo$State = sVar3.b;
                                String str5 = sVar3.f12655c;
                                WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
                                if (workInfo$State != workInfo$State2) {
                                    String str6 = d0.f12575a;
                                    androidx.work.r.e().a(str6, str5 + " is not in ENQUEUED state. Nothing more to do");
                                    return Boolean.TRUE;
                                }
                                if (sVar3.d() || (sVar3.b == workInfo$State2 && sVar3.f12663k > 0)) {
                                    c0Var3.f12508g.getClass();
                                    if (System.currentTimeMillis() < sVar3.a()) {
                                        androidx.work.r.e().a(d0.f12575a, "Delaying execution for " + str5 + " because it is being executed before schedule.");
                                        return Boolean.TRUE;
                                    }
                                }
                                return Boolean.FALSE;
                            default:
                                androidx.work.impl.model.x xVar = c0Var3.f12511j;
                                String str7 = c0Var3.f12504c;
                                if (xVar.i(str7) == WorkInfo$State.ENQUEUED) {
                                    xVar.p(WorkInfo$State.RUNNING, str7);
                                    WorkDatabase_Impl workDatabase_Impl = xVar.f12671a;
                                    workDatabase_Impl.b();
                                    androidx.work.impl.model.i iVar = xVar.f12679j;
                                    androidx.sqlite.db.framework.h hVarG = iVar.g();
                                    z = true;
                                    hVarG.n0(1, str7);
                                    try {
                                        workDatabase_Impl.c();
                                        try {
                                            hVarG.a();
                                            workDatabase_Impl.v();
                                            workDatabase_Impl.r();
                                            iVar.p(hVarG);
                                            xVar.q(-256, str7);
                                        } catch (Throwable th) {
                                            workDatabase_Impl.r();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        iVar.p(hVarG);
                                        throw th2;
                                    }
                                } else {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                        }
                    }
                }, 17));
                bool.getClass();
                if (bool.booleanValue()) {
                    return new z();
                }
                if (sVar2.d()) {
                    gVarA = sVar2.f12657e;
                } else {
                    androidx.work.s sVar3 = bVar.f12355f;
                    String str5 = sVar2.f12656d;
                    sVar3.getClass();
                    str5.getClass();
                    String str6 = androidx.work.k.f12829a;
                    try {
                        Object objNewInstance = Class.forName(str5).getDeclaredConstructor(null).newInstance(null);
                        objNewInstance.getClass();
                        overwritingInputMerger = (OverwritingInputMerger) objNewInstance;
                    } catch (Exception e4) {
                        androidx.work.r.e().d(androidx.work.k.f12829a, "Trouble instantiating ".concat(str5), e4);
                        overwritingInputMerger = null;
                    }
                    if (overwritingInputMerger == null) {
                        String str7 = d0.f12575a;
                        androidx.work.r.e().c(str7, "Could not create Input Merger " + sVar2.f12656d);
                        return new x();
                    }
                    List listC = kotlin.collections.z.c(sVar2.f12657e);
                    androidx.work.impl.model.x xVar = c0Var2.f12511j;
                    xVar.getClass();
                    androidx.room.x xVarA = androidx.room.x.a(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    xVarA.n0(1, str2);
                    WorkDatabase_Impl workDatabase_Impl = xVar.f12671a;
                    workDatabase_Impl.b();
                    Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
                    try {
                        ArrayList arrayList = new ArrayList(cursorG.getCount());
                        while (cursorG.moveToNext()) {
                            byte[] blob = cursorG.getBlob(0);
                            androidx.work.g gVar = androidx.work.g.b;
                            arrayList.add(com.bumptech.glide.e.j(blob));
                        }
                        cursorG.close();
                        xVarA.k();
                        ArrayList arrayListJ0 = CollectionsKt.j0(arrayList, listC);
                        androidx.work.y yVar = new androidx.work.y();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it = arrayListJ0.iterator();
                        while (it.hasNext()) {
                            Map mapUnmodifiableMap = Collections.unmodifiableMap(((androidx.work.g) it.next()).f12390a);
                            mapUnmodifiableMap.getClass();
                            linkedHashMap.putAll(mapUnmodifiableMap);
                        }
                        yVar.c(linkedHashMap);
                        gVarA = yVar.a();
                    } catch (Throwable th) {
                        cursorG.close();
                        xVarA.k();
                        throw th;
                    }
                }
                UUID uuidFromString = UUID.fromString(str2);
                ArrayList arrayList2 = c0Var2.f12513l;
                androidx.work.impl.model.z zVar = c0Var2.f12505d;
                int i5 = sVar2.f12663k;
                int i6 = sVar2.t;
                ExecutorService executorService = bVar.f12351a;
                kotlinx.coroutines.scheduling.e eVar = bVar.b;
                androidx.work.impl.utils.t tVar = new androidx.work.impl.utils.t(workDatabase, cVar);
                androidx.work.impl.utils.s sVar4 = new androidx.work.impl.utils.s(workDatabase, c0Var2.f12509h, cVar);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.f12340a = uuidFromString;
                workerParameters.b = gVarA;
                workerParameters.f12341c = new HashSet(arrayList2);
                workerParameters.f12342d = zVar;
                workerParameters.f12343e = i5;
                workerParameters.f12350l = i6;
                workerParameters.f12344f = executorService;
                workerParameters.f12345g = eVar;
                workerParameters.f12346h = cVar;
                workerParameters.f12347i = h0Var;
                workerParameters.f12348j = tVar;
                workerParameters.f12349k = sVar4;
                try {
                    str = str4;
                    try {
                        final androidx.work.q qVarB = h0Var.b(c0Var2.b, str, workerParameters);
                        qVarB.setUsed();
                        CoroutineContext.Element element = workerWrapper$runWorker$2.getContext().get(kotlinx.coroutines.a0.b);
                        element.getClass();
                        g1 g1Var = (g1) element;
                        g1Var.E(new Function1<Throwable, Unit>() { // from class: androidx.work.impl.WorkerWrapper$runWorker$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) throws Throwable {
                                String str8;
                                Throwable th2 = (Throwable) obj;
                                if (th2 instanceof WorkerStoppedException) {
                                    qVarB.stop(((WorkerStoppedException) th2).f12401a);
                                }
                                if (zB0 && (str8 = str3) != null) {
                                    c0 c0Var3 = c0Var2;
                                    androidx.work.s sVar5 = c0Var3.f12507f.p;
                                    int iHashCode2 = c0Var3.f12503a.hashCode();
                                    sVar5.getClass();
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        androidx.tracing.a.b(iHashCode2, com.bumptech.glide.d.E0(str8));
                                    } else {
                                        String strE1 = com.bumptech.glide.d.E0(str8);
                                        try {
                                            if (com.bumptech.glide.d.f14988e == null) {
                                                com.bumptech.glide.d.f14988e = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                                            }
                                            Method method2 = com.bumptech.glide.d.f14988e;
                                            if (method2 == null) {
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                            method2.invoke(null, Long.valueOf(com.bumptech.glide.d.b), strE1, Integer.valueOf(iHashCode2));
                                        } catch (Exception e5) {
                                            com.bumptech.glide.d.W("asyncTraceEnd", e5);
                                        }
                                    }
                                }
                                return Unit.f87273a;
                            }
                        });
                        final int i7 = 1;
                        Object objU = workDatabase.u(new androidx.compose.foundation.relocation.b(new Callable(c0Var2) { // from class: androidx.work.impl.v
                            public final /* synthetic */ c0 b;

                            {
                                this.b = c0Var2;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                boolean z;
                                int i8 = i7;
                                c0 c0Var3 = this.b;
                                switch (i8) {
                                    case 0:
                                        androidx.work.impl.model.s sVar5 = c0Var3.f12503a;
                                        WorkInfo$State workInfo$State = sVar5.b;
                                        String str8 = sVar5.f12655c;
                                        WorkInfo$State workInfo$State2 = WorkInfo$State.ENQUEUED;
                                        if (workInfo$State != workInfo$State2) {
                                            String str9 = d0.f12575a;
                                            androidx.work.r.e().a(str9, str8 + " is not in ENQUEUED state. Nothing more to do");
                                            return Boolean.TRUE;
                                        }
                                        if (sVar5.d() || (sVar5.b == workInfo$State2 && sVar5.f12663k > 0)) {
                                            c0Var3.f12508g.getClass();
                                            if (System.currentTimeMillis() < sVar5.a()) {
                                                androidx.work.r.e().a(d0.f12575a, "Delaying execution for " + str8 + " because it is being executed before schedule.");
                                                return Boolean.TRUE;
                                            }
                                        }
                                        return Boolean.FALSE;
                                    default:
                                        androidx.work.impl.model.x xVar2 = c0Var3.f12511j;
                                        String str10 = c0Var3.f12504c;
                                        if (xVar2.i(str10) == WorkInfo$State.ENQUEUED) {
                                            xVar2.p(WorkInfo$State.RUNNING, str10);
                                            WorkDatabase_Impl workDatabase_Impl2 = xVar2.f12671a;
                                            workDatabase_Impl2.b();
                                            androidx.work.impl.model.i iVar = xVar2.f12679j;
                                            androidx.sqlite.db.framework.h hVarG = iVar.g();
                                            z = true;
                                            hVarG.n0(1, str10);
                                            try {
                                                workDatabase_Impl2.c();
                                                try {
                                                    hVarG.a();
                                                    workDatabase_Impl2.v();
                                                    workDatabase_Impl2.r();
                                                    iVar.p(hVarG);
                                                    xVar2.q(-256, str10);
                                                } catch (Throwable th2) {
                                                    workDatabase_Impl2.r();
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                iVar.p(hVarG);
                                                throw th3;
                                            }
                                        } else {
                                            z = false;
                                        }
                                        return Boolean.valueOf(z);
                                }
                            }
                        }, 17));
                        objU.getClass();
                        if (!((Boolean) objU).booleanValue()) {
                            return new z();
                        }
                        if (g1Var.isCancelled()) {
                            return new z();
                        }
                        androidx.work.impl.utils.taskexecutor.b bVar2 = cVar.f12778d;
                        bVar2.getClass();
                        kotlinx.coroutines.z zVarP = kotlinx.coroutines.n.p(bVar2);
                        WorkerWrapper$runWorker$result$1 workerWrapper$runWorker$result$1 = new WorkerWrapper$runWorker$result$1(c0Var2, qVarB, sVar4, null);
                        WorkerWrapper$runWorker$1 workerWrapper$runWorker$3 = workerWrapper$runWorker$2;
                        workerWrapper$runWorker$3.f12408a = c0Var2;
                        workerWrapper$runWorker$3.f12410d = 1;
                        objD = kotlinx.coroutines.n.D(zVarP, workerWrapper$runWorker$result$1, workerWrapper$runWorker$3);
                        CoroutineSingletons coroutineSingletons3 = coroutineSingletons;
                        if (objD == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    } catch (Throwable unused) {
                        String str8 = d0.f12575a;
                        androidx.work.r.e().c(str8, "Could not create Worker " + str);
                        return new x();
                    }
                } catch (Throwable unused2) {
                    str = str4;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c0Var2 = workerWrapper$runWorker$1.f12408a;
                kotlin.l.b(objD);
            }
            androidx.work.p pVar = (androidx.work.p) objD;
            pVar.getClass();
            return new y(pVar);
        } catch (CancellationException e5) {
            String str9 = d0.f12575a;
            androidx.work.r rVarE = androidx.work.r.e();
            String strV = androidx.camera.camera2.internal.l.v(new StringBuilder(), c0Var2.f12514m, " was cancelled");
            if (rVarE.f12906a <= 4) {
                Log.i(str9, strV, e5);
            }
            throw e5;
        } catch (Throwable th2) {
            androidx.work.r.e().d(d0.f12575a, androidx.camera.camera2.internal.l.v(new StringBuilder(), c0Var2.f12514m, " failed because it threw an exception/error"), th2);
            return new x();
        }
    }

    public final void b(int i2) {
        WorkInfo$State workInfo$State = WorkInfo$State.ENQUEUED;
        androidx.work.impl.model.x xVar = this.f12511j;
        String str = this.f12504c;
        xVar.p(workInfo$State, str);
        this.f12508g.getClass();
        xVar.n(System.currentTimeMillis(), str);
        xVar.m(this.f12503a.v, str);
        xVar.l(-1L, str);
        xVar.q(i2, str);
    }

    public final void c() {
        this.f12508g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        androidx.work.impl.model.x xVar = this.f12511j;
        String str = this.f12504c;
        xVar.n(jCurrentTimeMillis, str);
        xVar.p(WorkInfo$State.ENQUEUED, str);
        WorkDatabase_Impl workDatabase_Impl = xVar.f12671a;
        workDatabase_Impl.b();
        androidx.work.impl.model.i iVar = xVar.f12680k;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.n0(1, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
                xVar.m(this.f12503a.v, str);
                workDatabase_Impl.b();
                androidx.work.impl.model.i iVar2 = xVar.f12676g;
                androidx.sqlite.db.framework.h hVarG2 = iVar2.g();
                hVarG2.n0(1, str);
                try {
                    workDatabase_Impl.c();
                    try {
                        hVarG2.a();
                        workDatabase_Impl.v();
                        workDatabase_Impl.r();
                        iVar2.p(hVarG2);
                        xVar.l(-1L, str);
                    } catch (Throwable th) {
                        workDatabase_Impl.r();
                        throw th;
                    }
                } catch (Throwable th2) {
                    iVar2.p(hVarG2);
                    throw th2;
                }
            } catch (Throwable th3) {
                workDatabase_Impl.r();
                throw th3;
            }
        } catch (Throwable th4) {
            iVar.p(hVarG);
            throw th4;
        }
    }

    public final void d(androidx.work.p pVar) {
        pVar.getClass();
        String str = this.f12504c;
        ArrayList arrayListL = kotlin.collections.a0.l(str);
        while (true) {
            boolean zIsEmpty = arrayListL.isEmpty();
            androidx.work.impl.model.x xVar = this.f12511j;
            if (zIsEmpty) {
                androidx.work.g gVarA = ((androidx.work.m) pVar).a();
                gVarA.getClass();
                xVar.m(this.f12503a.v, str);
                xVar.o(str, gVarA);
                return;
            }
            String str2 = (String) f0.C(arrayListL);
            if (xVar.i(str2) != WorkInfo$State.CANCELLED) {
                xVar.p(WorkInfo$State.FAILED, str2);
            }
            arrayListL.addAll(this.f12512k.g(str2));
        }
    }
}
