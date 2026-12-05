package arrow.typeclasses;

import java.util.List;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements kotlin.coroutines.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public arrow.a f12925a;
    public final CoroutineContext b;

    public c() {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        emptyCoroutineContext.getClass();
        this.b = emptyCoroutineContext;
    }

    public final CoroutineSingletons a(arrow.core.c cVar, final kotlin.coroutines.d dVar) throws IllegalAccessException {
        final List listA = a.a(dVar);
        arrow.core.c cVarA = arrow.core.extensions.a.a(cVar, new Function1<Object, arrow.a>() { // from class: arrow.typeclasses.MonadContinuation$bind$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws IllegalAccessException {
                List list = listA;
                kotlin.coroutines.d dVar2 = dVar;
                a.b(list, dVar2);
                k kVar = Result.b;
                dVar2.resumeWith(obj);
                arrow.a aVar = this.f12925a;
                if (aVar != null) {
                    return aVar;
                }
                Intrinsics.l("returnedMonad");
                throw null;
            }
        });
        cVarA.getClass();
        this.f12925a = cVarA;
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.b;
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) throws Throwable {
        Throwable thA = Result.a(obj);
        if (thA != null) {
            throw thA;
        }
        arrow.a aVar = (arrow.a) obj;
        aVar.getClass();
        this.f12925a = aVar;
    }
}
