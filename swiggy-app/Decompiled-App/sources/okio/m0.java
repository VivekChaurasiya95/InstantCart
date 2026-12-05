package okio;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f88896a = new l0(new byte[0], 0, 0, false, false);
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f88897c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i2 = 0; i2 < iHighestOneBit; i2++) {
            atomicReferenceArr[i2] = new AtomicReference();
        }
        f88897c = atomicReferenceArr;
    }

    public static final void a(l0 l0Var) {
        l0Var.getClass();
        if (l0Var.f88894f != null || l0Var.f88895g != null) {
            com.google.gson.internal.c.t("Failed requirement.");
            return;
        }
        if (l0Var.f88892d) {
            return;
        }
        AtomicReference atomicReference = f88897c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        l0 l0Var2 = f88896a;
        l0 l0Var3 = (l0) atomicReference.getAndSet(l0Var2);
        if (l0Var3 == l0Var2) {
            return;
        }
        int i2 = l0Var3 != null ? l0Var3.f88891c : 0;
        if (i2 >= 65536) {
            atomicReference.set(l0Var3);
            return;
        }
        l0Var.f88894f = l0Var3;
        l0Var.b = 0;
        l0Var.f88891c = i2 + 8192;
        atomicReference.set(l0Var);
    }

    public static final l0 b() {
        AtomicReference atomicReference = f88897c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        l0 l0Var = f88896a;
        l0 l0Var2 = (l0) atomicReference.getAndSet(l0Var);
        if (l0Var2 == l0Var) {
            return new l0();
        }
        if (l0Var2 == null) {
            atomicReference.set(null);
            return new l0();
        }
        atomicReference.set(l0Var2.f88894f);
        l0Var2.f88894f = null;
        l0Var2.f88891c = 0;
        return l0Var2;
    }
}
