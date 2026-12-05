package kotlinx.coroutines.selects;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(d dVar, long j2, Function1 function1) {
        a aVar = new a(j2);
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.b;
        u.m(3, onTimeout$selectClause$1);
        c cVar = new c(dVar, aVar, onTimeout$selectClause$1, f.f88256a, g.f88260e, (SuspendLambda) function1, null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f88251f;
        dVar.f(cVar, false);
    }
}
