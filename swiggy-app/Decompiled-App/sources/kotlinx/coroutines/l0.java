package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends kotlinx.coroutines.internal.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88152e = AtomicIntegerFieldUpdater.newUpdater(l0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // kotlinx.coroutines.internal.q, kotlinx.coroutines.m1
    public final void p(Object obj) {
        t(obj);
    }

    @Override // kotlinx.coroutines.internal.q, kotlinx.coroutines.m1
    public final void t(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f88152e;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 != 0) {
                if (i2 != 1) {
                    defpackage.e.f("Already resumed");
                    return;
                } else {
                    kotlinx.coroutines.internal.f.d(n.x(obj), kotlin.coroutines.intrinsics.a.c(this.f88131d));
                    return;
                }
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
