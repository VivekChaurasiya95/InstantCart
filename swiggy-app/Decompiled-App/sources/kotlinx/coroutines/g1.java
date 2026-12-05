package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes3.dex */
public interface g1 extends CoroutineContext.Element {
    q0 E(Function1 function1);

    Object M(kotlin.coroutines.d dVar);

    q0 Q(Function1 function1, boolean z, boolean z2);

    boolean a();

    Sequence d();

    void e(CancellationException cancellationException);

    boolean isCancelled();

    CancellationException q();

    q r(m1 m1Var);

    boolean start();
}
