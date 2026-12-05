package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f88070a = new AtomicReference(null);

    @Override // kotlinx.coroutines.flow.internal.c
    public final boolean a(kotlinx.coroutines.flow.internal.a aVar) {
        AtomicReference atomicReference = this.f88070a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(i.f87966a);
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public final kotlin.coroutines.d[] b(kotlinx.coroutines.flow.internal.a aVar) {
        this.f88070a.set(null);
        return kotlinx.coroutines.flow.internal.b.f88022a;
    }
}
