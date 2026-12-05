package androidx.compose.animation.core;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {178, 126}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f2408a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p0 f2409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MutatePriority f2412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f2413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f2414h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutatorMutex$mutate$2(MutatePriority mutatePriority, p0 p0Var, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2412f = mutatePriority;
        this.f2413g = p0Var;
        this.f2414h = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.f2412f, this.f2413g, this.f2414h, dVar);
        mutatorMutex$mutate$2.f2411e = obj;
        return mutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MutatorMutex$mutate$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        o0 o0Var;
        p0 p0Var;
        kotlinx.coroutines.sync.a aVar;
        Function1 function1;
        p0 p0Var2;
        Throwable th;
        o0 o0Var2;
        kotlinx.coroutines.sync.a aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r1 = this.f2410d;
        try {
            try {
                if (r1 == 0) {
                    kotlin.l.b(obj);
                    CoroutineContext.Element element = ((kotlinx.coroutines.d0) this.f2411e).getCoroutineContext().get(kotlinx.coroutines.a0.b);
                    element.getClass();
                    o0Var = new o0(this.f2412f, (kotlinx.coroutines.g1) element);
                    p0Var = this.f2413g;
                    AtomicReference atomicReference3 = p0Var.f2616a;
                    loop2: while (true) {
                        o0 o0Var3 = (o0) atomicReference3.get();
                        if (o0Var3 != null && o0Var.f2613a.compareTo(o0Var3.f2613a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(o0Var3, o0Var)) {
                                if (o0Var3 != null) {
                                    o0Var3.b.e(new MutationInterruptedException());
                                }
                                aVar = p0Var.b;
                                this.f2411e = o0Var;
                                this.f2408a = aVar;
                                Function1 function2 = this.f2414h;
                                this.b = function2;
                                this.f2409c = p0Var;
                                this.f2410d = 1;
                                if (aVar.a(this) != coroutineSingletons) {
                                    function1 = function2;
                                    break loop2;
                                }
                                return coroutineSingletons;
                            }
                        } while (atomicReference3.get() == o0Var3);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        p0Var2 = (p0) this.b;
                        aVar2 = this.f2408a;
                        o0Var2 = (o0) this.f2411e;
                        try {
                            kotlin.l.b(obj);
                            atomicReference2 = p0Var2.f2616a;
                            while (!atomicReference2.compareAndSet(o0Var2, null) && atomicReference2.get() == o0Var2) {
                            }
                            aVar2.e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = p0Var2.f2616a;
                            while (!atomicReference.compareAndSet(o0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    p0 p0Var3 = this.f2409c;
                    function1 = (Function1) this.b;
                    aVar = this.f2408a;
                    o0 o0Var4 = (o0) this.f2411e;
                    kotlin.l.b(obj);
                    p0Var = p0Var3;
                    o0Var = o0Var4;
                }
                this.f2411e = o0Var;
                this.f2408a = aVar;
                this.b = p0Var;
                this.f2409c = null;
                this.f2410d = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != coroutineSingletons) {
                    p0Var2 = p0Var;
                    obj = objInvoke;
                    o0Var2 = o0Var;
                    aVar2 = aVar;
                    atomicReference2 = p0Var2.f2616a;
                    while (!atomicReference2.compareAndSet(o0Var2, null)) {
                    }
                    aVar2.e(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                p0Var2 = p0Var;
                th = th3;
                o0Var2 = o0Var;
                atomicReference = p0Var2.f2616a;
                while (!atomicReference.compareAndSet(o0Var2, null) && atomicReference.get() == o0Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.e(null);
            throw th4;
        }
    }
}
