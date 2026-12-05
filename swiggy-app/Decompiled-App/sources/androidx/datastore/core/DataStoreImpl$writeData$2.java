package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/datastore/core/b0;", "", "<anonymous>", "(Landroidx/datastore/core/b0;)V"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl$writeData$2 extends SuspendLambda implements Function2<b0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$IntRef f10254a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f10256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f10257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f10258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f10259g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(Ref$IntRef ref$IntRef, k kVar, Object obj, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f10256d = ref$IntRef;
        this.f10257e = kVar;
        this.f10258f = obj;
        this.f10259g = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(this.f10256d, this.f10257e, this.f10258f, this.f10259g, dVar);
        dataStoreImpl$writeData$2.f10255c = obj;
        return dataStoreImpl$writeData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataStoreImpl$writeData$2) create((b0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
    
        if (r7.d(r3, r8) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        b0 b0Var;
        Ref$IntRef ref$IntRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Object obj2 = this.f10258f;
        k kVar = this.f10257e;
        Ref$IntRef ref$IntRef2 = this.f10256d;
        if (i2 != 0) {
            if (i2 == 1) {
                ref$IntRef = this.f10254a;
                b0Var = (b0) this.f10255c;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            if (this.f10259g) {
                kVar.f10312h.x(new d(obj2, obj2 != null ? obj2.hashCode() : 0, ref$IntRef2.f87427a));
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        b0 b0Var2 = (b0) this.f10255c;
        t tVarG = kVar.g();
        this.f10255c = b0Var2;
        this.f10254a = ref$IntRef2;
        this.b = 1;
        Integer num = new Integer(((AtomicInteger) tVarG.b.b).incrementAndGet());
        if (num != coroutineSingletons) {
            b0Var = b0Var2;
            obj = num;
            ref$IntRef = ref$IntRef2;
        }
        return coroutineSingletons;
        ref$IntRef.f87427a = ((Number) obj).intValue();
        this.f10255c = null;
        this.f10254a = null;
        this.b = 2;
    }
}
