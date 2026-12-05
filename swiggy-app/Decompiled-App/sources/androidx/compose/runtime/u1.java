package androidx.compose.runtime;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements t1, h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f6815a;
    public final CoroutineContext b;

    public u1(h1 h1Var, CoroutineContext coroutineContext) {
        this.f6815a = h1Var;
        this.b = coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final CoroutineSingletons b(Function0 function0, ContinuationImpl continuationImpl) {
        ProduceStateScopeImpl$awaitDispose$1 produceStateScopeImpl$awaitDispose$1;
        if (continuationImpl instanceof ProduceStateScopeImpl$awaitDispose$1) {
            produceStateScopeImpl$awaitDispose$1 = (ProduceStateScopeImpl$awaitDispose$1) continuationImpl;
            int i2 = produceStateScopeImpl$awaitDispose$1.f6227d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                produceStateScopeImpl$awaitDispose$1.f6227d = i2 - Integer.MIN_VALUE;
            } else {
                produceStateScopeImpl$awaitDispose$1 = new ProduceStateScopeImpl$awaitDispose$1(this, continuationImpl);
            }
        } else {
            produceStateScopeImpl$awaitDispose$1 = new ProduceStateScopeImpl$awaitDispose$1(this, continuationImpl);
        }
        Object obj = produceStateScopeImpl$awaitDispose$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = produceStateScopeImpl$awaitDispose$1.f6227d;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                produceStateScopeImpl$awaitDispose$1.f6225a = (Lambda) function0;
                produceStateScopeImpl$awaitDispose$1.f6227d = 1;
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(produceStateScopeImpl$awaitDispose$1));
                mVar.t();
                function0 = function0;
                if (mVar.s() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Function0 function1 = (Function0) produceStateScopeImpl$awaitDispose$1.f6225a;
                kotlin.l.b(obj);
                function0 = function1;
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return this.f6815a.getValue();
    }

    @Override // androidx.compose.runtime.h1
    public final void setValue(Object obj) {
        this.f6815a.setValue(obj);
    }
}
