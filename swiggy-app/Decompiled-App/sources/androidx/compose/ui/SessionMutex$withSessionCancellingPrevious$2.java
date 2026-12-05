package androidx.compose.ui;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", f = "SessionMutex.kt", l = {61, SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class SessionMutex$withSessionCancellingPrevious$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6849a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f6850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f6851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f6852e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionMutex$withSessionCancellingPrevious$2(Function1 function1, AtomicReference atomicReference, Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f6850c = function1;
        this.f6851d = atomicReference;
        this.f6852e = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SessionMutex$withSessionCancellingPrevious$2 sessionMutex$withSessionCancellingPrevious$2 = new SessionMutex$withSessionCancellingPrevious$2(this.f6850c, this.f6851d, this.f6852e, dVar);
        sessionMutex$withSessionCancellingPrevious$2.b = obj;
        return sessionMutex$withSessionCancellingPrevious$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SessionMutex$withSessionCancellingPrevious$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        v vVar;
        v vVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f6849a;
        AtomicReference atomicReference = this.f6851d;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                d0 d0Var = (d0) this.b;
                vVar = new v(kotlinx.coroutines.n.r(d0Var.getCoroutineContext()), this.f6850c.invoke(d0Var));
                v vVar3 = (v) atomicReference.getAndSet(vVar);
                if (vVar3 != null) {
                    g1 g1Var = vVar3.f8743a;
                    this.b = vVar;
                    this.f6849a = 1;
                    if (kotlinx.coroutines.n.i(g1Var, this) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vVar2 = (v) this.b;
                try {
                    kotlin.l.b(obj);
                    while (!atomicReference.compareAndSet(vVar2, null) && atomicReference.get() == vVar2) {
                    }
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    while (!atomicReference.compareAndSet(vVar2, null)) {
                    }
                    throw th;
                }
            }
            vVar = (v) this.b;
            kotlin.l.b(obj);
            Function2 function2 = this.f6852e;
            Object obj2 = vVar.b;
            this.b = vVar;
            this.f6849a = 2;
            obj = function2.invoke(obj2, this);
            if (obj != coroutineSingletons) {
                vVar2 = vVar;
                while (!atomicReference.compareAndSet(vVar2, null)) {
                }
                return obj;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            vVar2 = vVar;
            while (!atomicReference.compareAndSet(vVar2, null) && atomicReference.get() == vVar2) {
            }
            throw th;
        }
    }
}
