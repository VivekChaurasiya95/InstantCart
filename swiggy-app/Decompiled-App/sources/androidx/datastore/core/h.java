package androidx.datastore.core;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.sync.a f10298a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f10299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f10300d;

    public h(kotlinx.coroutines.sync.a aVar, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, k kVar) {
        this.f10298a = aVar;
        this.b = ref$BooleanRef;
        this.f10299c = ref$ObjectRef;
        this.f10300d = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00a8, B:37:0x00b0), top: B:52:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1;
        kotlinx.coroutines.sync.a aVar;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef;
        k kVar;
        kotlinx.coroutines.sync.a aVar2;
        kotlinx.coroutines.sync.a aVar3;
        Ref$ObjectRef ref$ObjectRef2;
        Object obj;
        if (continuationImpl instanceof DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) {
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = (DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) continuationImpl;
            int i2 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10183h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10183h = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1(this, continuationImpl);
            }
        } else {
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1(this, continuationImpl);
        }
        Object obj2 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10181f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10183h;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj2);
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10177a = function2;
                aVar = this.f10298a;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.b = aVar;
                ref$BooleanRef = this.b;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10178c = ref$BooleanRef;
                ref$ObjectRef = this.f10299c;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10179d = ref$ObjectRef;
                kVar = this.f10300d;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10180e = kVar;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10183h = 1;
                if (aVar.a(dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10178c;
                    ref$ObjectRef2 = (Ref$ObjectRef) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.b;
                    aVar2 = (kotlinx.coroutines.sync.a) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10177a;
                    try {
                        kotlin.l.b(obj2);
                        ref$ObjectRef2.f87429a = obj;
                        Object obj3 = ref$ObjectRef2.f87429a;
                        aVar2.e(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        aVar2.e(null);
                        throw th;
                    }
                }
                kVar = (k) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10178c;
                ref$ObjectRef2 = (Ref$ObjectRef) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.b;
                aVar3 = (kotlinx.coroutines.sync.a) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10177a;
                try {
                    kotlin.l.b(obj2);
                    if (!Intrinsics.e(obj2, ref$ObjectRef2.f87429a)) {
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10177a = aVar3;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.b = ref$ObjectRef2;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10178c = obj2;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10183h = 3;
                        if (kVar.j(obj2, false, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) != coroutineSingletons) {
                            obj = obj2;
                            aVar2 = aVar3;
                            ref$ObjectRef2.f87429a = obj;
                        }
                        return coroutineSingletons;
                    }
                    aVar2 = aVar3;
                    Object obj4 = ref$ObjectRef2.f87429a;
                    aVar2.e(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2 = aVar3;
                    aVar2.e(null);
                    throw th;
                }
            }
            kVar = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10180e;
            Ref$ObjectRef ref$ObjectRef3 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10179d;
            ref$BooleanRef = (Ref$BooleanRef) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10178c;
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.b;
            Function2 function3 = (Function2) dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10177a;
            kotlin.l.b(obj2);
            ref$ObjectRef = ref$ObjectRef3;
            function2 = function3;
            aVar = aVar4;
            if (ref$BooleanRef.f87424a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = ref$ObjectRef.f87429a;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10177a = aVar;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.b = ref$ObjectRef;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10178c = kVar;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10179d = null;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10180e = null;
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10183h = 2;
            Object objInvoke = function2.invoke(obj5, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1);
            if (objInvoke != coroutineSingletons) {
                aVar3 = aVar;
                obj2 = objInvoke;
                ref$ObjectRef2 = ref$ObjectRef;
                if (!Intrinsics.e(obj2, ref$ObjectRef2.f87429a)) {
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10177a = aVar3;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.b = ref$ObjectRef2;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10178c = obj2;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1.f10183h = 3;
                    if (kVar.j(obj2, false, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$1) != coroutineSingletons) {
                        obj = obj2;
                        aVar2 = aVar3;
                        ref$ObjectRef2.f87429a = obj;
                    }
                } else {
                    aVar2 = aVar3;
                }
                Object obj6 = ref$ObjectRef2.f87429a;
                aVar2.e(null);
                return obj6;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            th = th3;
            aVar2 = aVar;
            aVar2.e(null);
            throw th;
        }
    }
}
