package kotlinx.coroutines;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends m1 implements s {
    public t() {
        super(true);
        R(null);
    }

    public final boolean i0(Throwable th) {
        return W(new v(th, false));
    }

    @Override // kotlinx.coroutines.i0
    public final Object s(kotlin.coroutines.d dVar) throws Throwable {
        Object objW = w(dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objW;
    }
}
