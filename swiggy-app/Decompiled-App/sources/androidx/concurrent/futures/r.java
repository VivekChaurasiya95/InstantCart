package androidx.concurrent.futures;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.b2;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f8887a = new q();
    public static final b2 b = o0.b;

    public static p a(CoroutineContext coroutineContext, boolean z, Function2 function2) {
        CoroutineStart coroutineStart = z ? CoroutineStart.UNDISPATCHED : CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextB = x.b(f8887a, coroutineContext);
        j0 n1Var = coroutineStart.isLazy() ? new n1(coroutineContextB, function2) : new j0(coroutineContextB, true, true);
        coroutineStart.invoke(function2, n1Var, n1Var);
        p pVar = new p(n1Var);
        kotlin.coroutines.j jVar = new kotlin.coroutines.j(kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.a(new SuspendToFutureAdapter$launchFuture$1$1(1, n1Var, i0.class, "await", "await(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), pVar)), CoroutineSingletons.COROUTINE_SUSPENDED);
        kotlin.k kVar = Result.b;
        jVar.resumeWith(Unit.f87273a);
        return pVar;
    }
}
