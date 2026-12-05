package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.material.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {180, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class InternalMutatorMutex$mutate$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f5380a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o1 f5381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MutatePriority f5384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o1 f5385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f5386h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalMutatorMutex$mutate$2(MutatePriority mutatePriority, o1 o1Var, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f5384f = mutatePriority;
        this.f5385g = o1Var;
        this.f5386h = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InternalMutatorMutex$mutate$2 internalMutatorMutex$mutate$2 = new InternalMutatorMutex$mutate$2(this.f5384f, this.f5385g, this.f5386h, dVar);
        internalMutatorMutex$mutate$2.f5383e = obj;
        return internalMutatorMutex$mutate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InternalMutatorMutex$mutate$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        n1 n1Var;
        o1 o1Var;
        kotlinx.coroutines.sync.a aVar;
        Function1 function1;
        o1 o1Var2;
        Throwable th;
        n1 n1Var2;
        kotlinx.coroutines.sync.a aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r1 = this.f5382d;
        try {
            try {
                if (r1 == 0) {
                    kotlin.l.b(obj);
                    CoroutineContext.Element element = ((kotlinx.coroutines.d0) this.f5383e).getCoroutineContext().get(kotlinx.coroutines.a0.b);
                    element.getClass();
                    n1Var = new n1(this.f5384f, (kotlinx.coroutines.g1) element);
                    o1Var = this.f5385g;
                    AtomicReference atomicReference3 = o1Var.f5794a;
                    loop2: while (true) {
                        n1 n1Var3 = (n1) atomicReference3.get();
                        if (n1Var3 != null && n1Var.f5778a.compareTo(n1Var3.f5778a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(n1Var3, n1Var)) {
                                if (n1Var3 != null) {
                                    n1Var3.b.e(null);
                                }
                                aVar = o1Var.b;
                                this.f5383e = n1Var;
                                this.f5380a = aVar;
                                Function1 function2 = this.f5386h;
                                this.b = function2;
                                this.f5381c = o1Var;
                                this.f5382d = 1;
                                if (aVar.a(this) != coroutineSingletons) {
                                    function1 = function2;
                                    break loop2;
                                }
                                return coroutineSingletons;
                            }
                        } while (atomicReference3.get() == n1Var3);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        o1Var2 = (o1) this.b;
                        aVar2 = this.f5380a;
                        n1Var2 = (n1) this.f5383e;
                        try {
                            kotlin.l.b(obj);
                            atomicReference2 = o1Var2.f5794a;
                            while (!atomicReference2.compareAndSet(n1Var2, null) && atomicReference2.get() == n1Var2) {
                            }
                            aVar2.e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = o1Var2.f5794a;
                            while (!atomicReference.compareAndSet(n1Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    o1 o1Var3 = this.f5381c;
                    function1 = (Function1) this.b;
                    aVar = this.f5380a;
                    n1 n1Var4 = (n1) this.f5383e;
                    kotlin.l.b(obj);
                    o1Var = o1Var3;
                    n1Var = n1Var4;
                }
                this.f5383e = n1Var;
                this.f5380a = aVar;
                this.b = o1Var;
                this.f5381c = null;
                this.f5382d = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != coroutineSingletons) {
                    o1Var2 = o1Var;
                    obj = objInvoke;
                    n1Var2 = n1Var;
                    aVar2 = aVar;
                    atomicReference2 = o1Var2.f5794a;
                    while (!atomicReference2.compareAndSet(n1Var2, null)) {
                    }
                    aVar2.e(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                o1Var2 = o1Var;
                th = th3;
                n1Var2 = n1Var;
                atomicReference = o1Var2.f5794a;
                while (!atomicReference.compareAndSet(n1Var2, null) && atomicReference.get() == n1Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            r1.e(null);
            throw th4;
        }
    }
}
