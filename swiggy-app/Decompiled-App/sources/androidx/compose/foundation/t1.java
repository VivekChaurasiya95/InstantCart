package androidx.compose.foundation;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f4516a = new AtomicReference(null);
    public final kotlinx.coroutines.sync.c b = kotlinx.coroutines.sync.d.a();

    public static final void a(t1 t1Var, s1 s1Var) {
        s1 s1Var2;
        AtomicReference atomicReference = t1Var.f4516a;
        do {
            s1Var2 = (s1) atomicReference.get();
            if (s1Var2 != null && !s1Var.a(s1Var2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!androidx.appcompat.widget.a1.C(atomicReference, s1Var2, s1Var));
        if (s1Var2 != null) {
            s1Var2.b();
        }
    }

    public static Object b(t1 t1Var, Function1 function1, kotlin.coroutines.d dVar) {
        MutatePriority mutatePriority = MutatePriority.Default;
        t1Var.getClass();
        return kotlinx.coroutines.n.k(new MutatorMutex$mutate$2(mutatePriority, t1Var, function1, null), dVar);
    }

    public final Object c(androidx.compose.foundation.gestures.k kVar, MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) {
        return kotlinx.coroutines.n.k(new MutatorMutex$mutateWith$2(mutatePriority, this, function2, kVar, null), dVar);
    }
}
