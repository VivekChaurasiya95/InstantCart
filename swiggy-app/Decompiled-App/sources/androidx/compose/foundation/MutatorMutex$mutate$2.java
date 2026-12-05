package androidx.compose.foundation;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", l = {212, 127}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f2949a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t1 f2950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MutatePriority f2953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t1 f2954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f2955h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutatorMutex$mutate$2(MutatePriority mutatePriority, t1 t1Var, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2953f = mutatePriority;
        this.f2954g = t1Var;
        this.f2955h = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.f2953f, this.f2954g, this.f2955h, dVar);
        mutatorMutex$mutate$2.f2952e = obj;
        return mutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutatorMutex$mutate$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        s1 s1Var;
        t1 t1Var;
        kotlinx.coroutines.sync.a aVar;
        Function1 function1;
        t1 t1Var2;
        Throwable th;
        s1 s1Var2;
        kotlinx.coroutines.sync.a aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r1 = this.f2951d;
        try {
            try {
                if (r1 == 0) {
                    kotlin.l.b(obj);
                    CoroutineContext.Element element = ((kotlinx.coroutines.d0) this.f2952e).getCoroutineContext().get(kotlinx.coroutines.a0.b);
                    element.getClass();
                    s1Var = new s1(this.f2953f, (kotlinx.coroutines.g1) element);
                    t1Var = this.f2954g;
                    t1.a(t1Var, s1Var);
                    aVar = t1Var.b;
                    this.f2952e = s1Var;
                    this.f2949a = aVar;
                    Function1 function2 = this.f2955h;
                    this.b = function2;
                    this.f2950c = t1Var;
                    this.f2951d = 1;
                    if (aVar.a(this) != coroutineSingletons) {
                        function1 = function2;
                    }
                    return coroutineSingletons;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    t1Var2 = (t1) this.b;
                    aVar2 = this.f2949a;
                    s1Var2 = (s1) this.f2952e;
                    try {
                        kotlin.l.b(obj);
                        atomicReference2 = t1Var2.f4516a;
                        while (!atomicReference2.compareAndSet(s1Var2, null) && atomicReference2.get() == s1Var2) {
                        }
                        aVar2.e(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = t1Var2.f4516a;
                        while (!atomicReference.compareAndSet(s1Var2, null)) {
                        }
                        throw th;
                    }
                }
                t1 t1Var3 = this.f2950c;
                function1 = (Function1) this.b;
                aVar = this.f2949a;
                s1 s1Var3 = (s1) this.f2952e;
                kotlin.l.b(obj);
                t1Var = t1Var3;
                s1Var = s1Var3;
                this.f2952e = s1Var;
                this.f2949a = aVar;
                this.b = t1Var;
                this.f2950c = null;
                this.f2951d = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != coroutineSingletons) {
                    t1Var2 = t1Var;
                    obj = objInvoke;
                    s1Var2 = s1Var;
                    aVar2 = aVar;
                    atomicReference2 = t1Var2.f4516a;
                    while (!atomicReference2.compareAndSet(s1Var2, null)) {
                    }
                    aVar2.e(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                t1Var2 = t1Var;
                th = th3;
                s1Var2 = s1Var;
                atomicReference = t1Var2.f4516a;
                while (!atomicReference.compareAndSet(s1Var2, null) && atomicReference.get() == s1Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.e(null);
            throw th4;
        }
    }
}
