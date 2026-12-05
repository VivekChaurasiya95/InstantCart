package androidx.datastore.core;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f10306a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f10307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0 f10308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f10309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u1 f10311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.appcompat.app.w f10312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f10313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f10314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f10315k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f10316l;

    public k(v vVar, List list, c cVar, d0 d0Var) {
        list.getClass();
        d0Var.getClass();
        this.f10306a = vVar;
        this.b = cVar;
        this.f10307c = d0Var;
        this.f10308d = new f0(new DataStoreImpl$data$1(this, null));
        this.f10309e = kotlinx.coroutines.sync.d.a();
        this.f10312h = new androidx.appcompat.app.w(9);
        this.f10313i = new i(this, list);
        this.f10314j = LazyKt.lazy(new Function0<w>() { // from class: androidx.datastore.core.DataStoreImpl$storageConnectionDelegate$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.f10306a.a();
            }
        });
        this.f10315k = LazyKt.lazy(new Function0<t>() { // from class: androidx.datastore.core.DataStoreImpl$coordinator$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((w) this.b.f10314j.getF87262a()).e();
            }
        });
        this.f10316l = new i(d0Var, new DataStoreImpl$writeActor$1(this), new DataStoreImpl$writeActor$3(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(k kVar, ContinuationImpl continuationImpl) {
        DataStoreImpl$decrementCollector$1 dataStoreImpl$decrementCollector$1;
        kotlinx.coroutines.sync.c cVar;
        if (continuationImpl instanceof DataStoreImpl$decrementCollector$1) {
            dataStoreImpl$decrementCollector$1 = (DataStoreImpl$decrementCollector$1) continuationImpl;
            int i2 = dataStoreImpl$decrementCollector$1.f10196e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$decrementCollector$1.f10196e = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$decrementCollector$1 = new DataStoreImpl$decrementCollector$1(kVar, continuationImpl);
            }
        } else {
            dataStoreImpl$decrementCollector$1 = new DataStoreImpl$decrementCollector$1(kVar, continuationImpl);
        }
        Object obj = dataStoreImpl$decrementCollector$1.f10194c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreImpl$decrementCollector$1.f10196e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            cVar = kVar.f10309e;
            dataStoreImpl$decrementCollector$1.f10193a = kVar;
            dataStoreImpl$decrementCollector$1.b = cVar;
            dataStoreImpl$decrementCollector$1.f10196e = 1;
            if (cVar.a(dataStoreImpl$decrementCollector$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.coroutines.sync.c cVar2 = dataStoreImpl$decrementCollector$1.b;
            k kVar2 = dataStoreImpl$decrementCollector$1.f10193a;
            kotlin.l.b(obj);
            cVar = cVar2;
            kVar = kVar2;
        }
        try {
            int i4 = kVar.f10310f - 1;
            kVar.f10310f = i4;
            if (i4 == 0) {
                u1 u1Var = kVar.f10311g;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                kVar.f10311g = null;
            }
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b5, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.k] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [androidx.datastore.core.k] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(k kVar, q qVar, ContinuationImpl continuationImpl) {
        DataStoreImpl$handleUpdate$1 dataStoreImpl$handleUpdate$1;
        ?? r9;
        kotlinx.coroutines.t tVar;
        Object objB;
        ?? r10;
        Function2 function2;
        CoroutineContext coroutineContext;
        if (continuationImpl instanceof DataStoreImpl$handleUpdate$1) {
            dataStoreImpl$handleUpdate$1 = (DataStoreImpl$handleUpdate$1) continuationImpl;
            int i2 = dataStoreImpl$handleUpdate$1.f10202f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$handleUpdate$1.f10202f = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$handleUpdate$1 = new DataStoreImpl$handleUpdate$1(kVar, continuationImpl);
            }
        } else {
            dataStoreImpl$handleUpdate$1 = new DataStoreImpl$handleUpdate$1(kVar, continuationImpl);
        }
        Object failure = dataStoreImpl$handleUpdate$1.f10200d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreImpl$handleUpdate$1.f10202f;
        boolean z = true;
        try {
            try {
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            kotlinx.coroutines.t tVar2 = dataStoreImpl$handleUpdate$1.f10199c;
                            k kVar2 = dataStoreImpl$handleUpdate$1.b;
                            q qVar2 = (q) dataStoreImpl$handleUpdate$1.f10198a;
                            kotlin.l.b(failure);
                            tVar = tVar2;
                            r10 = kVar2;
                            qVar = qVar2;
                        } else if (i3 != 3) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) dataStoreImpl$handleUpdate$1.f10198a;
                    kotlin.l.b(failure);
                    kVar = sVar;
                    kotlin.k kVar3 = Result.b;
                    r9 = kVar;
                    Throwable thA = Result.a(failure);
                    kotlinx.coroutines.t tVar3 = (kotlinx.coroutines.t) r9;
                    if (thA == null) {
                        tVar3.W(failure);
                    } else {
                        tVar3.i0(thA);
                    }
                    return Unit.f87273a;
                }
                kotlin.l.b(failure);
                tVar = qVar.b;
                try {
                    kotlin.k kVar4 = Result.b;
                    u uVarR = kVar.f10312h.r();
                    if (uVarR instanceof d) {
                        Function2 function3 = qVar.f10360a;
                        CoroutineContext coroutineContext2 = qVar.f10362d;
                        dataStoreImpl$handleUpdate$1.f10198a = tVar;
                        dataStoreImpl$handleUpdate$1.f10202f = 1;
                        try {
                            objB = kVar.g().b(new DataStoreImpl$transformAndWrite$2(kVar, coroutineContext2, function3, null), dataStoreImpl$handleUpdate$1);
                        } catch (Throwable th) {
                            th = th;
                            th = th;
                            kVar = tVar;
                            kotlin.k kVar5 = Result.b;
                            failure = new Result.Failure(th);
                            r9 = kVar;
                        }
                    } else {
                        if (!(uVarR instanceof r)) {
                            z = uVarR instanceof x;
                        }
                        if (!z) {
                            if (uVarR instanceof p) {
                                throw ((p) uVarR).b;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (uVarR != qVar.f10361c) {
                            uVarR.getClass();
                            throw ((r) uVarR).b;
                        }
                        dataStoreImpl$handleUpdate$1.f10198a = qVar;
                        dataStoreImpl$handleUpdate$1.b = kVar;
                        dataStoreImpl$handleUpdate$1.f10199c = tVar;
                        dataStoreImpl$handleUpdate$1.f10202f = 2;
                        Object objH = kVar.h(dataStoreImpl$handleUpdate$1);
                        r10 = kVar;
                        if (objH == coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th2) {
                    th = th2;
                    kVar = tVar;
                    kotlin.k kVar6 = Result.b;
                    failure = new Result.Failure(th);
                    r9 = kVar;
                }
                objB = r10.g().b(new DataStoreImpl$transformAndWrite$2(r10, coroutineContext, function2, null), dataStoreImpl$handleUpdate$1);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                kVar = tVar;
                kotlin.k kVar7 = Result.b;
                failure = new Result.Failure(th);
                r9 = kVar;
            }
            function2 = qVar.f10360a;
            coroutineContext = qVar.f10362d;
            dataStoreImpl$handleUpdate$1.f10198a = tVar;
            dataStoreImpl$handleUpdate$1.b = null;
            dataStoreImpl$handleUpdate$1.f10199c = null;
            dataStoreImpl$handleUpdate$1.f10202f = 3;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(k kVar, ContinuationImpl continuationImpl) {
        DataStoreImpl$incrementCollector$1 dataStoreImpl$incrementCollector$1;
        kotlinx.coroutines.sync.c cVar;
        if (continuationImpl instanceof DataStoreImpl$incrementCollector$1) {
            dataStoreImpl$incrementCollector$1 = (DataStoreImpl$incrementCollector$1) continuationImpl;
            int i2 = dataStoreImpl$incrementCollector$1.f10206e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$incrementCollector$1.f10206e = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$incrementCollector$1 = new DataStoreImpl$incrementCollector$1(kVar, continuationImpl);
            }
        } else {
            dataStoreImpl$incrementCollector$1 = new DataStoreImpl$incrementCollector$1(kVar, continuationImpl);
        }
        Object obj = dataStoreImpl$incrementCollector$1.f10204c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreImpl$incrementCollector$1.f10206e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            cVar = kVar.f10309e;
            dataStoreImpl$incrementCollector$1.f10203a = kVar;
            dataStoreImpl$incrementCollector$1.b = cVar;
            dataStoreImpl$incrementCollector$1.f10206e = 1;
            if (cVar.a(dataStoreImpl$incrementCollector$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.coroutines.sync.c cVar2 = dataStoreImpl$incrementCollector$1.b;
            k kVar2 = dataStoreImpl$incrementCollector$1.f10203a;
            kotlin.l.b(obj);
            cVar = cVar2;
            kVar = kVar2;
        }
        try {
            int i4 = kVar.f10310f + 1;
            kVar.f10310f = i4;
            if (i4 == 1) {
                kVar.f10311g = kotlinx.coroutines.n.w(kVar.f10307c, null, null, new DataStoreImpl$incrementCollector$2$1(kVar, null), 3);
            }
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(k kVar, boolean z, kotlin.coroutines.d dVar) throws Throwable {
        DataStoreImpl$readDataAndUpdateCache$1 dataStoreImpl$readDataAndUpdateCache$1;
        k kVar2;
        u uVar;
        k kVar3;
        Pair pair;
        u uVar2;
        if (dVar instanceof DataStoreImpl$readDataAndUpdateCache$1) {
            dataStoreImpl$readDataAndUpdateCache$1 = (DataStoreImpl$readDataAndUpdateCache$1) dVar;
            int i2 = dataStoreImpl$readDataAndUpdateCache$1.f10216f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataAndUpdateCache$1.f10216f = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$readDataAndUpdateCache$1 = new DataStoreImpl$readDataAndUpdateCache$1(kVar, dVar);
            }
        } else {
            dataStoreImpl$readDataAndUpdateCache$1 = new DataStoreImpl$readDataAndUpdateCache$1(kVar, dVar);
        }
        Object objC = dataStoreImpl$readDataAndUpdateCache$1.f10214d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreImpl$readDataAndUpdateCache$1.f10216f;
        if (i3 == 0) {
            kotlin.l.b(objC);
            u uVarR = kVar.f10312h.r();
            if (uVarR instanceof x) {
                defpackage.e.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                return null;
            }
            t tVarG = kVar.g();
            dataStoreImpl$readDataAndUpdateCache$1.f10212a = kVar;
            dataStoreImpl$readDataAndUpdateCache$1.b = uVarR;
            dataStoreImpl$readDataAndUpdateCache$1.f10213c = z;
            dataStoreImpl$readDataAndUpdateCache$1.f10216f = 1;
            Integer numA = tVarG.a();
            if (numA != coroutineSingletons) {
                kVar2 = kVar;
                uVar = uVarR;
                objC = numA;
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kVar3 = dataStoreImpl$readDataAndUpdateCache$1.f10212a;
                kotlin.l.b(objC);
                pair = (Pair) objC;
                uVar2 = (u) pair.f87263a;
                if (((Boolean) pair.b).booleanValue()) {
                    kVar3.f10312h.x(uVar2);
                }
                return uVar2;
            }
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kVar3 = dataStoreImpl$readDataAndUpdateCache$1.f10212a;
            kotlin.l.b(objC);
            pair = (Pair) objC;
            uVar2 = (u) pair.f87263a;
            if (((Boolean) pair.b).booleanValue()) {
                kVar3.f10312h.x(uVar2);
            }
            return uVar2;
        }
        z = dataStoreImpl$readDataAndUpdateCache$1.f10213c;
        uVar = dataStoreImpl$readDataAndUpdateCache$1.b;
        kVar2 = dataStoreImpl$readDataAndUpdateCache$1.f10212a;
        kotlin.l.b(objC);
        int iIntValue = ((Number) objC).intValue();
        boolean z2 = uVar instanceof d;
        int i4 = z2 ? uVar.f10365a : -1;
        if (z2 && iIntValue == i4) {
            return uVar;
        }
        if (z) {
            t tVarG2 = kVar2.g();
            DataStoreImpl$readDataAndUpdateCache$3 dataStoreImpl$readDataAndUpdateCache$3 = new DataStoreImpl$readDataAndUpdateCache$3(kVar2, null);
            dataStoreImpl$readDataAndUpdateCache$1.f10212a = kVar2;
            dataStoreImpl$readDataAndUpdateCache$1.b = null;
            dataStoreImpl$readDataAndUpdateCache$1.f10216f = 2;
            objC = tVarG2.b(dataStoreImpl$readDataAndUpdateCache$3, dataStoreImpl$readDataAndUpdateCache$1);
            if (objC != coroutineSingletons) {
                kVar3 = kVar2;
                pair = (Pair) objC;
                uVar2 = (u) pair.f87263a;
                if (((Boolean) pair.b).booleanValue()) {
                    kVar3.f10312h.x(uVar2);
                }
                return uVar2;
            }
        } else {
            t tVarG3 = kVar2.g();
            DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(kVar2, i4, null);
            dataStoreImpl$readDataAndUpdateCache$1.f10212a = kVar2;
            dataStoreImpl$readDataAndUpdateCache$1.b = null;
            dataStoreImpl$readDataAndUpdateCache$1.f10216f = 3;
            objC = tVarG3.c(dataStoreImpl$readDataAndUpdateCache$4, dataStoreImpl$readDataAndUpdateCache$1);
            if (objC != coroutineSingletons) {
                kVar3 = kVar2;
                pair = (Pair) objC;
                uVar2 = (u) pair.f87263a;
                if (((Boolean) pair.b).booleanValue()) {
                    kVar3.f10312h.x(uVar2);
                }
                return uVar2;
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d A[Catch: CorruptionException -> 0x005d, TryCatch #0 {CorruptionException -> 0x005d, blocks: (B:19:0x0058, B:54:0x00fc, B:24:0x0066, B:51:0x00de, B:32:0x0083, B:40:0x009d, B:42:0x00a3, B:36:0x008c, B:48:0x00cb), top: B:78:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:61:0x0127, B:63:0x0139, B:64:0x0141), top: B:81:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0141 A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #2 {all -> 0x0165, blocks: (B:61:0x0127, B:63:0x0139, B:64:0x0141), top: B:81:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:70:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(k kVar, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        DataStoreImpl$readDataOrHandleCorruption$1 dataStoreImpl$readDataOrHandleCorruption$1;
        Ref$ObjectRef ref$ObjectRef;
        CorruptionException corruptionException;
        k kVar2;
        boolean z2;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$IntRef ref$IntRef;
        CorruptionException corruptionException2;
        DataStoreImpl$readDataOrHandleCorruption$3 dataStoreImpl$readDataOrHandleCorruption$3;
        Object objB;
        Ref$IntRef ref$IntRef2;
        Ref$ObjectRef ref$ObjectRef3;
        int iHashCode;
        Integer numA;
        k kVar3;
        int i2;
        Object obj;
        if (continuationImpl instanceof DataStoreImpl$readDataOrHandleCorruption$1) {
            dataStoreImpl$readDataOrHandleCorruption$1 = (DataStoreImpl$readDataOrHandleCorruption$1) continuationImpl;
            int i3 = dataStoreImpl$readDataOrHandleCorruption$1.f10230i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataOrHandleCorruption$1.f10230i = i3 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$readDataOrHandleCorruption$1 = new DataStoreImpl$readDataOrHandleCorruption$1(kVar, continuationImpl);
            }
        } else {
            dataStoreImpl$readDataOrHandleCorruption$1 = new DataStoreImpl$readDataOrHandleCorruption$1(kVar, continuationImpl);
        }
        Object objA = dataStoreImpl$readDataOrHandleCorruption$1.f10228g;
        Object dVar = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (dataStoreImpl$readDataOrHandleCorruption$1.f10230i) {
                case 0:
                    kotlin.l.b(objA);
                    if (z) {
                        dataStoreImpl$readDataOrHandleCorruption$1.f10223a = kVar;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10226e = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 1;
                        objA = kVar.i(dataStoreImpl$readDataOrHandleCorruption$1);
                        if (objA != dVar) {
                            if (objA != null) {
                                iHashCode = objA.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            t tVarG = kVar.g();
                            dataStoreImpl$readDataOrHandleCorruption$1.f10223a = kVar;
                            dataStoreImpl$readDataOrHandleCorruption$1.b = objA;
                            dataStoreImpl$readDataOrHandleCorruption$1.f10226e = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.f10227f = iHashCode;
                            dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 2;
                            numA = tVarG.a();
                            if (numA != dVar) {
                                kVar3 = kVar;
                                i2 = iHashCode;
                                obj = objA;
                                objA = numA;
                                return new d(obj, i2, ((Number) objA).intValue());
                            }
                        }
                    } else {
                        t tVarG2 = kVar.g();
                        dataStoreImpl$readDataOrHandleCorruption$1.f10223a = kVar;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10226e = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 3;
                        objA = tVarG2.a();
                        if (objA != dVar) {
                            int iIntValue = ((Number) objA).intValue();
                            t tVarG3 = kVar.g();
                            DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$2 = new DataStoreImpl$readDataOrHandleCorruption$2(kVar, iIntValue, null);
                            dataStoreImpl$readDataOrHandleCorruption$1.f10223a = kVar;
                            dataStoreImpl$readDataOrHandleCorruption$1.f10226e = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 4;
                            objA = tVarG3.c(dataStoreImpl$readDataOrHandleCorruption$2, dataStoreImpl$readDataOrHandleCorruption$1);
                            if (objA == dVar) {
                            }
                            return (d) objA;
                        }
                    }
                    return dVar;
                case 1:
                    z = dataStoreImpl$readDataOrHandleCorruption$1.f10226e;
                    kVar = (k) dataStoreImpl$readDataOrHandleCorruption$1.f10223a;
                    kotlin.l.b(objA);
                    if (objA != null) {
                        iHashCode = objA.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    t tVarG4 = kVar.g();
                    dataStoreImpl$readDataOrHandleCorruption$1.f10223a = kVar;
                    dataStoreImpl$readDataOrHandleCorruption$1.b = objA;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10226e = z;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10227f = iHashCode;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 2;
                    numA = tVarG4.a();
                    if (numA != dVar) {
                        kVar3 = kVar;
                        i2 = iHashCode;
                        obj = objA;
                        objA = numA;
                        return new d(obj, i2, ((Number) objA).intValue());
                    }
                    return dVar;
                case 2:
                    i2 = dataStoreImpl$readDataOrHandleCorruption$1.f10227f;
                    z = dataStoreImpl$readDataOrHandleCorruption$1.f10226e;
                    obj = dataStoreImpl$readDataOrHandleCorruption$1.b;
                    kVar3 = (k) dataStoreImpl$readDataOrHandleCorruption$1.f10223a;
                    try {
                        kotlin.l.b(objA);
                        return new d(obj, i2, ((Number) objA).intValue());
                    } catch (CorruptionException e2) {
                        e = e2;
                        kVar = kVar3;
                        ref$ObjectRef = new Ref$ObjectRef();
                        c cVar = kVar.b;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10223a = kVar;
                        dataStoreImpl$readDataOrHandleCorruption$1.b = e;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10224c = ref$ObjectRef;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10225d = ref$ObjectRef;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10226e = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 5;
                        Object objP = cVar.p(e);
                        if (objP != dVar) {
                            corruptionException = e;
                            objA = objP;
                            kVar2 = kVar;
                            z2 = z;
                            ref$ObjectRef2 = ref$ObjectRef;
                            ref$ObjectRef2.f87429a = objA;
                            ref$IntRef = new Ref$IntRef();
                            try {
                                dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(ref$ObjectRef, kVar2, ref$IntRef, null);
                                dataStoreImpl$readDataOrHandleCorruption$1.f10223a = corruptionException;
                                dataStoreImpl$readDataOrHandleCorruption$1.b = ref$ObjectRef;
                                dataStoreImpl$readDataOrHandleCorruption$1.f10224c = ref$IntRef;
                                dataStoreImpl$readDataOrHandleCorruption$1.f10225d = null;
                                dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 6;
                                if (z2) {
                                    kVar2.getClass();
                                    objB = dataStoreImpl$readDataOrHandleCorruption$3.invoke(dataStoreImpl$readDataOrHandleCorruption$1);
                                } else {
                                    objB = kVar2.g().b(new DataStoreImpl$doWithWriteFileLock$3(dataStoreImpl$readDataOrHandleCorruption$3, null), dataStoreImpl$readDataOrHandleCorruption$1);
                                }
                                if (objB != dVar) {
                                    ref$IntRef2 = ref$IntRef;
                                    ref$ObjectRef3 = ref$ObjectRef;
                                    Object obj2 = ref$ObjectRef3.f87429a;
                                    dVar = new d(obj2, obj2 != null ? obj2.hashCode() : 0, ref$IntRef2.f87427a);
                                }
                            } catch (Throwable th) {
                                th = th;
                                corruptionException2 = corruptionException;
                                kotlin.e.a(corruptionException2, th);
                                throw corruptionException2;
                            }
                        }
                        return dVar;
                    }
                case 3:
                    z = dataStoreImpl$readDataOrHandleCorruption$1.f10226e;
                    kVar = (k) dataStoreImpl$readDataOrHandleCorruption$1.f10223a;
                    kotlin.l.b(objA);
                    int iIntValue2 = ((Number) objA).intValue();
                    t tVarG5 = kVar.g();
                    DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$4 = new DataStoreImpl$readDataOrHandleCorruption$2(kVar, iIntValue2, null);
                    dataStoreImpl$readDataOrHandleCorruption$1.f10223a = kVar;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10226e = z;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 4;
                    objA = tVarG5.c(dataStoreImpl$readDataOrHandleCorruption$4, dataStoreImpl$readDataOrHandleCorruption$1);
                    if (objA == dVar) {
                        return dVar;
                    }
                    return (d) objA;
                case 4:
                    boolean z3 = dataStoreImpl$readDataOrHandleCorruption$1.f10226e;
                    kotlin.l.b(objA);
                    return (d) objA;
                case 5:
                    z2 = dataStoreImpl$readDataOrHandleCorruption$1.f10226e;
                    ref$ObjectRef2 = dataStoreImpl$readDataOrHandleCorruption$1.f10225d;
                    ref$ObjectRef = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.f10224c;
                    corruptionException = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.b;
                    kVar2 = (k) dataStoreImpl$readDataOrHandleCorruption$1.f10223a;
                    kotlin.l.b(objA);
                    ref$ObjectRef2.f87429a = objA;
                    ref$IntRef = new Ref$IntRef();
                    dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(ref$ObjectRef, kVar2, ref$IntRef, null);
                    dataStoreImpl$readDataOrHandleCorruption$1.f10223a = corruptionException;
                    dataStoreImpl$readDataOrHandleCorruption$1.b = ref$ObjectRef;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10224c = ref$IntRef;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10225d = null;
                    dataStoreImpl$readDataOrHandleCorruption$1.f10230i = 6;
                    if (z2) {
                        kVar2.getClass();
                        objB = dataStoreImpl$readDataOrHandleCorruption$3.invoke(dataStoreImpl$readDataOrHandleCorruption$1);
                    } else {
                        objB = kVar2.g().b(new DataStoreImpl$doWithWriteFileLock$3(dataStoreImpl$readDataOrHandleCorruption$3, null), dataStoreImpl$readDataOrHandleCorruption$1);
                    }
                    if (objB != dVar) {
                        ref$IntRef2 = ref$IntRef;
                        ref$ObjectRef3 = ref$ObjectRef;
                        Object obj3 = ref$ObjectRef3.f87429a;
                        dVar = new d(obj3, obj3 != null ? obj3.hashCode() : 0, ref$IntRef2.f87427a);
                    }
                    return dVar;
                case 6:
                    ref$IntRef2 = (Ref$IntRef) dataStoreImpl$readDataOrHandleCorruption$1.f10224c;
                    ref$ObjectRef3 = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.b;
                    corruptionException2 = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.f10223a;
                    try {
                        kotlin.l.b(objA);
                        Object obj4 = ref$ObjectRef3.f87429a;
                        dVar = new d(obj4, obj4 != null ? obj4.hashCode() : 0, ref$IntRef2.f87427a);
                        return dVar;
                    } catch (Throwable th2) {
                        th = th2;
                        kotlin.e.a(corruptionException2, th);
                        throw corruptionException2;
                    }
                default:
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CorruptionException e3) {
            e = e3;
        }
    }

    @Override // androidx.datastore.core.f
    public final Object a(Function2 function2, ContinuationImpl continuationImpl) {
        a0 a0Var = (a0) continuationImpl.getContext().get(z.f10367a);
        if (a0Var != null) {
            a0Var.b(this);
        }
        return kotlinx.coroutines.n.D(new a0(a0Var, this), new DataStoreImpl$updateData$2(this, function2, null), continuationImpl);
    }

    public final t g() {
        return (t) this.f10315k.getF87262a();
    }

    @Override // androidx.datastore.core.f
    public final kotlinx.coroutines.flow.g getData() {
        return this.f10308d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r2.b(r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ContinuationImpl continuationImpl) throws Throwable {
        DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1;
        int iIntValue;
        k kVar;
        int i2;
        Throwable th;
        if (continuationImpl instanceof DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) {
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 = (DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) continuationImpl;
            int i3 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10211e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10211e = i3 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 = new DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1(this, continuationImpl);
            }
        } else {
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 = new DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1(this, continuationImpl);
        }
        Object objA = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10209c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10211e;
        try {
            if (i4 == 0) {
                kotlin.l.b(objA);
                t tVarG = g();
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10208a = this;
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10211e = 1;
                objA = tVarG.a();
                if (objA != obj) {
                }
                return obj;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.b;
                kVar = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10208a;
                try {
                    kotlin.l.b(objA);
                    return Unit.f87273a;
                } catch (Throwable th2) {
                    th = th2;
                    kVar.f10312h.x(new r(th, i2));
                    throw th;
                }
            }
            this = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10208a;
            kotlin.l.b(objA);
            i iVar = this.f10313i;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10208a = this;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.b = iIntValue;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.f10211e = 2;
        } catch (Throwable th3) {
            kVar = this;
            i2 = iIntValue;
            th = th3;
            kVar.f10312h.x(new r(th, i2));
            throw th;
        }
        iIntValue = ((Number) objA).intValue();
    }

    public final Object i(ContinuationImpl continuationImpl) {
        return ((w) this.f10314j.getF87262a()).b(new StorageConnectionKt$readData$2(3, null), continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Object obj, boolean z, ContinuationImpl continuationImpl) {
        DataStoreImpl$writeData$1 dataStoreImpl$writeData$1;
        Ref$IntRef ref$IntRef;
        if (continuationImpl instanceof DataStoreImpl$writeData$1) {
            dataStoreImpl$writeData$1 = (DataStoreImpl$writeData$1) continuationImpl;
            int i2 = dataStoreImpl$writeData$1.f10253d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$writeData$1.f10253d = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, continuationImpl);
            }
        } else {
            dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, continuationImpl);
        }
        Object obj2 = dataStoreImpl$writeData$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreImpl$writeData$1.f10253d;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            w wVar = (w) this.f10314j.getF87262a();
            DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(ref$IntRef2, this, obj, z, null);
            dataStoreImpl$writeData$1.f10251a = ref$IntRef2;
            dataStoreImpl$writeData$1.f10253d = 1;
            if (wVar.c(dataStoreImpl$writeData$2, dataStoreImpl$writeData$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$IntRef = ref$IntRef2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$IntRef = dataStoreImpl$writeData$1.f10251a;
            kotlin.l.b(obj2);
        }
        return new Integer(ref$IntRef.f87427a);
    }
}
