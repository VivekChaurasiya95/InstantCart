package androidx.datastore.core;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10302a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10304d;

    public i(d0 d0Var, final Function1 function1, Function2 function2) {
        d0Var.getClass();
        this.f10302a = d0Var;
        this.b = function2;
        this.f10303c = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
        this.f10304d = new androidx.appcompat.app.v(8);
        g1 g1Var = (g1) d0Var.getCoroutineContext().get(kotlinx.coroutines.a0.b);
        if (g1Var != null) {
            g1Var.E(new Function1<Throwable, Unit>() { // from class: androidx.datastore.core.SimpleActor$1

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function2 f10284d = DataStoreImpl$writeActor$2.b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    Throwable th = (Throwable) obj;
                    ((DataStoreImpl$writeActor$1) function1).invoke(th);
                    kotlinx.coroutines.channels.b bVar = (kotlinx.coroutines.channels.b) this.f10303c;
                    bVar.k(th, false);
                    do {
                        Object objB = kotlinx.coroutines.channels.h.b(bVar.i());
                        if (objB != null) {
                            DataStoreImpl$writeActor$2.b.invoke(objB, th);
                            unit = Unit.f87273a;
                        } else {
                            unit = null;
                        }
                    } while (unit != null);
                    return Unit.f87273a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r8 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r8 == r2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(ContinuationImpl continuationImpl) throws Throwable {
        DataStoreImpl$InitDataStore$doRun$1 dataStoreImpl$InitDataStore$doRun$1;
        d dVar;
        k kVar = (k) this.f10304d;
        if (continuationImpl instanceof DataStoreImpl$InitDataStore$doRun$1) {
            dataStoreImpl$InitDataStore$doRun$1 = (DataStoreImpl$InitDataStore$doRun$1) continuationImpl;
            int i2 = dataStoreImpl$InitDataStore$doRun$1.f10168d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$InitDataStore$doRun$1.f10168d = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$InitDataStore$doRun$1 = new DataStoreImpl$InitDataStore$doRun$1(this, continuationImpl);
            }
        } else {
            dataStoreImpl$InitDataStore$doRun$1 = new DataStoreImpl$InitDataStore$doRun$1(this, continuationImpl);
        }
        Object objF = dataStoreImpl$InitDataStore$doRun$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreImpl$InitDataStore$doRun$1.f10168d;
        if (i3 == 0) {
            kotlin.l.b(objF);
            List list = (List) this.f10303c;
            if (list == null || list.isEmpty()) {
                dataStoreImpl$InitDataStore$doRun$1.f10166a = this;
                dataStoreImpl$InitDataStore$doRun$1.f10168d = 1;
                objF = k.f(kVar, false, dataStoreImpl$InitDataStore$doRun$1);
            } else {
                t tVarG = kVar.g();
                DataStoreImpl$InitDataStore$doRun$initData$1 dataStoreImpl$InitDataStore$doRun$initData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1(kVar, this, null);
                dataStoreImpl$InitDataStore$doRun$1.f10166a = this;
                dataStoreImpl$InitDataStore$doRun$1.f10168d = 2;
                objF = tVarG.b(dataStoreImpl$InitDataStore$doRun$initData$1, dataStoreImpl$InitDataStore$doRun$1);
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            this = dataStoreImpl$InitDataStore$doRun$1.f10166a;
            kotlin.l.b(objF);
            dVar = (d) objF;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = dataStoreImpl$InitDataStore$doRun$1.f10166a;
            kotlin.l.b(objF);
            dVar = (d) objF;
        }
        ((k) this.f10304d).f10312h.x(dVar);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(ContinuationImpl continuationImpl) throws Throwable {
        RunOnce$runIfNeeded$1 runOnce$runIfNeeded$1;
        kotlinx.coroutines.sync.a aVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        i iVar;
        if (continuationImpl instanceof RunOnce$runIfNeeded$1) {
            runOnce$runIfNeeded$1 = (RunOnce$runIfNeeded$1) continuationImpl;
            int i2 = runOnce$runIfNeeded$1.f10282e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                runOnce$runIfNeeded$1.f10282e = i2 - Integer.MIN_VALUE;
            } else {
                runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, continuationImpl);
            }
        } else {
            runOnce$runIfNeeded$1 = new RunOnce$runIfNeeded$1(this, continuationImpl);
        }
        Object obj = runOnce$runIfNeeded$1.f10280c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = runOnce$runIfNeeded$1.f10282e;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                if (((kotlinx.coroutines.t) this.b).U()) {
                    return Unit.f87273a;
                }
                aVar = (kotlinx.coroutines.sync.c) this.f10302a;
                runOnce$runIfNeeded$1.f10279a = this;
                runOnce$runIfNeeded$1.b = aVar;
                runOnce$runIfNeeded$1.f10282e = 1;
                if (aVar.a(runOnce$runIfNeeded$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = runOnce$runIfNeeded$1.b;
                iVar = runOnce$runIfNeeded$1.f10279a;
                try {
                    kotlin.l.b(obj);
                    kotlinx.coroutines.t tVar = (kotlinx.coroutines.t) iVar.b;
                    Unit unit = Unit.f87273a;
                    tVar.W(unit);
                    aVar2.e(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar3 = runOnce$runIfNeeded$1.b;
            i iVar2 = runOnce$runIfNeeded$1.f10279a;
            kotlin.l.b(obj);
            aVar = aVar3;
            this = iVar2;
            if (((kotlinx.coroutines.t) this.b).U()) {
                Unit unit2 = Unit.f87273a;
                aVar.e(null);
                return unit2;
            }
            runOnce$runIfNeeded$1.f10279a = this;
            runOnce$runIfNeeded$1.b = aVar;
            runOnce$runIfNeeded$1.f10282e = 2;
            if (this.a(runOnce$runIfNeeded$1) != coroutineSingletons) {
                iVar = this;
                aVar2 = aVar;
                kotlinx.coroutines.t tVar2 = (kotlinx.coroutines.t) iVar.b;
                Unit unit3 = Unit.f87273a;
                tVar2.W(unit3);
                aVar2.e(null);
                return unit3;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.a aVar4 = aVar;
            th = th3;
            aVar2 = aVar4;
            aVar2.e(null);
            throw th;
        }
    }

    public i(k kVar, List list) {
        list.getClass();
        this.f10304d = kVar;
        this.f10302a = kotlinx.coroutines.sync.d.a();
        this.b = new kotlinx.coroutines.t();
        this.f10303c = CollectionsKt.E0(list);
    }
}
