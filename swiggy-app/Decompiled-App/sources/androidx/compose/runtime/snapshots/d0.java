package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.internal.AtomicInt;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInt f6712a = new AtomicInt(0);

    public final boolean g(int i2) {
        return (this.f6712a.get() & i2) != 0;
    }

    public final void h(int i2) {
        AtomicInt atomicInt;
        int i3;
        do {
            atomicInt = this.f6712a;
            i3 = atomicInt.get();
            if ((i3 & i2) != 0) {
                return;
            }
        } while (!atomicInt.compareAndSet(i3, i3 | i2));
    }
}
