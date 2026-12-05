package kotlinx.io;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f88452a = new i(new byte[0], 0, 0, null);
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f88453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f88454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f88455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReferenceArray f88456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceArray f88457g;

    static {
        int iIntValue;
        int i2 = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        int i3 = iHighestOneBit / 2;
        int i4 = i3 >= 1 ? i3 : 1;
        f88453c = i4;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", Intrinsics.e(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer intOrNull = StringsKt.toIntOrNull(property);
        if (intOrNull != null && (iIntValue = intOrNull.intValue()) >= 0) {
            i2 = iIntValue;
        }
        f88454d = i2;
        int i5 = i2 / i4;
        if (i5 < 8192) {
            i5 = 8192;
        }
        f88455e = i5;
        f88456f = new AtomicReferenceArray(iHighestOneBit);
        f88457g = new AtomicReferenceArray(i4);
    }

    public static final void a(i iVar) {
        i iVar2 = f88452a;
        iVar.getClass();
        if (iVar.f88450f != null || iVar.f88451g != null) {
            com.google.gson.internal.c.t("Failed requirement.");
            return;
        }
        h hVar = iVar.f88448d;
        if (hVar != null && hVar.f88445a != 0) {
            int iDecrementAndGet = h.b.decrementAndGet(hVar);
            if (iDecrementAndGet >= 0) {
                return;
            }
            if (iDecrementAndGet != -1) {
                a.b(iDecrementAndGet + 1, "Shared copies count is negative: ");
                return;
            }
            hVar.f88445a = 0;
        }
        AtomicReferenceArray atomicReferenceArray = f88456f;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        iVar.b = 0;
        iVar.f88449e = true;
        while (true) {
            i iVar3 = (i) atomicReferenceArray.get(id);
            if (iVar3 != iVar2) {
                int i2 = iVar3 != null ? iVar3.f88447c : 0;
                if (i2 < 65536) {
                    iVar.f88450f = iVar3;
                    iVar.f88447c = i2 + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, iVar3, iVar)) {
                        if (atomicReferenceArray.get(id) != iVar3) {
                        }
                    }
                    return;
                }
                if (f88454d <= 0) {
                    return;
                }
                iVar.b = 0;
                iVar.f88449e = true;
                int id2 = (int) ((((long) f88453c) - 1) & Thread.currentThread().getId());
                AtomicReferenceArray atomicReferenceArray2 = f88457g;
                int i3 = 0;
                while (true) {
                    i iVar4 = (i) atomicReferenceArray2.get(id2);
                    if (iVar4 != iVar2) {
                        int i4 = (iVar4 != null ? iVar4.f88447c : 0) + 8192;
                        if (i4 <= f88455e) {
                            iVar.f88450f = iVar4;
                            iVar.f88447c = i4;
                            while (!atomicReferenceArray2.compareAndSet(id2, iVar4, iVar)) {
                                if (atomicReferenceArray2.get(id2) != iVar4) {
                                }
                            }
                            return;
                        }
                        int i5 = f88453c;
                        if (i3 >= i5) {
                            return;
                        }
                        i3++;
                        id2 = (id2 + 1) & (i5 - 1);
                    }
                }
            }
        }
    }

    public static final i b() {
        AtomicReferenceArray atomicReferenceArray;
        i iVar;
        i iVar2;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f88456f;
            iVar = f88452a;
            iVar2 = (i) atomicReferenceArray.getAndSet(id, iVar);
        } while (Intrinsics.e(iVar2, iVar));
        if (iVar2 != null) {
            atomicReferenceArray.set(id, iVar2.f88450f);
            iVar2.f88450f = null;
            iVar2.f88447c = 0;
            return iVar2;
        }
        atomicReferenceArray.set(id, null);
        if (f88454d <= 0) {
            return new i();
        }
        int i2 = f88453c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i2) - 1));
        int i3 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = f88457g;
            i iVar3 = (i) atomicReferenceArray2.getAndSet(id2, iVar);
            if (!Intrinsics.e(iVar3, iVar)) {
                if (iVar3 != null) {
                    atomicReferenceArray2.set(id2, iVar3.f88450f);
                    iVar3.f88450f = null;
                    iVar3.f88447c = 0;
                    return iVar3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i3 >= i2) {
                    return new i();
                }
                id2 = (id2 + 1) & (i2 - 1);
                i3++;
            }
        }
    }
}
