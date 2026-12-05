package androidx.datastore.core;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Landroidx/datastore/core/d;", "<anonymous>", "()Landroidx/datastore/core/d;"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl$InitDataStore$doRun$initData$1 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10169a;
    public Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f10172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f10175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f10176i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$initData$1(k kVar, i iVar, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.f10175h = kVar;
        this.f10176i = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new DataStoreImpl$InitDataStore$doRun$initData$1(this.f10175h, this.f10176i, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DataStoreImpl$InitDataStore$doRun$initData$1) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x00a0->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.sync.a aVarA;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        kotlinx.coroutines.sync.a aVar;
        Iterator it;
        kotlinx.coroutines.sync.a aVar2;
        Ref$BooleanRef ref$BooleanRef2;
        Ref$ObjectRef ref$ObjectRef3;
        h hVar;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$BooleanRef ref$BooleanRef3;
        Function2 function2;
        Object obj2;
        int iHashCode;
        Integer numA;
        Object obj3;
        int i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f10174g;
        i iVar = this.f10176i;
        k kVar = this.f10175h;
        if (i3 == 0) {
            kotlin.l.b(obj);
            aVarA = kotlinx.coroutines.sync.d.a();
            ref$BooleanRef = new Ref$BooleanRef();
            ref$ObjectRef = new Ref$ObjectRef();
            this.f10169a = aVarA;
            this.b = ref$BooleanRef;
            this.f10170c = ref$ObjectRef;
            this.f10171d = ref$ObjectRef;
            this.f10174g = 1;
            obj = k.f(kVar, true, this);
            if (obj != coroutineSingletons) {
                ref$ObjectRef2 = ref$ObjectRef;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            ref$ObjectRef = (Ref$ObjectRef) this.f10171d;
            ref$ObjectRef2 = (Ref$ObjectRef) this.f10170c;
            ref$BooleanRef = (Ref$BooleanRef) this.b;
            aVarA = (kotlinx.coroutines.sync.a) this.f10169a;
            kotlin.l.b(obj);
        } else {
            if (i3 == 2) {
                it = this.f10172e;
                hVar = (h) this.f10171d;
                ref$ObjectRef3 = (Ref$ObjectRef) this.f10170c;
                ref$BooleanRef2 = (Ref$BooleanRef) this.b;
                aVar2 = (kotlinx.coroutines.sync.a) this.f10169a;
                kotlin.l.b(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.f10169a = aVar2;
                    this.b = ref$BooleanRef2;
                    this.f10170c = ref$ObjectRef3;
                    this.f10171d = hVar;
                    this.f10172e = it;
                    this.f10174g = 2;
                    if (function2.invoke(hVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                ref$ObjectRef2 = ref$ObjectRef3;
                ref$BooleanRef = ref$BooleanRef2;
                aVar = aVar2;
                iVar.f10303c = null;
                this.f10169a = ref$BooleanRef;
                this.b = ref$ObjectRef2;
                this.f10170c = aVar;
                this.f10171d = null;
                this.f10172e = null;
                this.f10174g = 3;
                if (aVar.a(this) != coroutineSingletons) {
                    ref$ObjectRef4 = ref$ObjectRef2;
                    ref$BooleanRef3 = ref$BooleanRef;
                    ref$BooleanRef3.f87424a = true;
                    aVar.e(null);
                    obj2 = ref$ObjectRef4.f87429a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    t tVarG = kVar.g();
                    this.f10169a = obj2;
                    this.b = null;
                    this.f10170c = null;
                    this.f10173f = iHashCode;
                    this.f10174g = 4;
                    numA = tVarG.a();
                    if (numA != coroutineSingletons) {
                        obj = numA;
                        obj3 = obj2;
                        i2 = iHashCode;
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                aVar = (kotlinx.coroutines.sync.a) this.f10170c;
                ref$ObjectRef4 = (Ref$ObjectRef) this.b;
                ref$BooleanRef3 = (Ref$BooleanRef) this.f10169a;
                kotlin.l.b(obj);
                try {
                    ref$BooleanRef3.f87424a = true;
                    aVar.e(null);
                    obj2 = ref$ObjectRef4.f87429a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    t tVarG2 = kVar.g();
                    this.f10169a = obj2;
                    this.b = null;
                    this.f10170c = null;
                    this.f10173f = iHashCode;
                    this.f10174g = 4;
                    numA = tVarG2.a();
                    if (numA != coroutineSingletons) {
                        obj = numA;
                        obj3 = obj2;
                        i2 = iHashCode;
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    aVar.e(null);
                    throw th;
                }
            }
            if (i3 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.f10173f;
            obj3 = this.f10169a;
            kotlin.l.b(obj);
        }
        return new d(obj3, i2, ((Number) obj).intValue());
        ref$ObjectRef.f87429a = ((d) obj).b;
        h hVar2 = new h(aVarA, ref$BooleanRef, ref$ObjectRef2, kVar);
        List list = (List) iVar.f10303c;
        if (list != null) {
            it = list.iterator();
            aVar2 = aVarA;
            ref$BooleanRef2 = ref$BooleanRef;
            ref$ObjectRef3 = ref$ObjectRef2;
            hVar = hVar2;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.f10169a = aVar2;
                this.b = ref$BooleanRef2;
                this.f10170c = ref$ObjectRef3;
                this.f10171d = hVar;
                this.f10172e = it;
                this.f10174g = 2;
                if (function2.invoke(hVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            ref$ObjectRef2 = ref$ObjectRef3;
            ref$BooleanRef = ref$BooleanRef2;
            aVar = aVar2;
        } else {
            aVar = aVarA;
        }
        iVar.f10303c = null;
        this.f10169a = ref$BooleanRef;
        this.b = ref$ObjectRef2;
        this.f10170c = aVar;
        this.f10171d = null;
        this.f10172e = null;
        this.f10174g = 3;
        if (aVar.a(this) != coroutineSingletons) {
            ref$ObjectRef4 = ref$ObjectRef2;
            ref$BooleanRef3 = ref$BooleanRef;
            ref$BooleanRef3.f87424a = true;
            aVar.e(null);
            obj2 = ref$ObjectRef4.f87429a;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            t tVarG3 = kVar.g();
            this.f10169a = obj2;
            this.b = null;
            this.f10170c = null;
            this.f10173f = iHashCode;
            this.f10174g = 4;
            numA = tVarG3.a();
            if (numA != coroutineSingletons) {
                obj = numA;
                obj3 = obj2;
                i2 = iHashCode;
                return new d(obj3, i2, ((Number) obj).intValue());
            }
        }
        return coroutineSingletons;
    }
}
