package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 extends kotlin.coroutines.a implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q1 f88180a = new q1(a0.b);

    @Override // kotlinx.coroutines.g1
    public final q0 E(Function1 function1) {
        return r1.f88184a;
    }

    @Override // kotlinx.coroutines.g1
    public final Object M(kotlin.coroutines.d dVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.g1
    public final q0 Q(Function1 function1, boolean z, boolean z2) {
        return r1.f88184a;
    }

    @Override // kotlinx.coroutines.g1
    public final boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.g1
    public final Sequence d() {
        return kotlin.sequences.h.f87518a;
    }

    @Override // kotlinx.coroutines.g1, kotlinx.coroutines.channels.e
    public final void e(CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.g1
    public final boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.g1
    public final CancellationException q() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.g1
    public final q r(m1 m1Var) {
        return r1.f88184a;
    }

    @Override // kotlinx.coroutines.g1
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
