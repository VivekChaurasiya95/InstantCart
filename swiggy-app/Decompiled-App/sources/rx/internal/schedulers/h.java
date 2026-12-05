package rx.internal.schedulers;

import java.util.concurrent.atomic.AtomicReference;
import rx.internal.util.RxThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends rx.i implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f91031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f91032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f91033e;
    public final AtomicReference b;

    static {
        int iIntValue = Integer.getInteger("rx.scheduler.max-computation-threads", 0).intValue();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iIntValue <= 0 || iIntValue > iAvailableProcessors) {
            iIntValue = iAvailableProcessors;
        }
        f91031c = iIntValue;
        g gVar = new g(RxThreadFactory.b);
        f91032d = gVar;
        gVar.b();
        f91033e = new f(null, 0);
    }

    public h(RxThreadFactory rxThreadFactory) {
        f fVar = f91033e;
        AtomicReference atomicReference = new AtomicReference(fVar);
        this.b = atomicReference;
        f fVar2 = new f(rxThreadFactory, f91031c);
        while (!atomicReference.compareAndSet(fVar, fVar2)) {
            if (atomicReference.get() != fVar) {
                for (g gVar : fVar2.b) {
                    gVar.b();
                }
                return;
            }
        }
    }

    @Override // rx.i
    public final rx.h a() {
        g gVar;
        f fVar = (f) this.b.get();
        int i2 = fVar.f91029a;
        if (i2 == 0) {
            gVar = f91032d;
        } else {
            g[] gVarArr = fVar.b;
            long j2 = fVar.f91030c;
            fVar.f91030c = 1 + j2;
            gVar = gVarArr[(int) (j2 % ((long) i2))];
        }
        return new c(gVar);
    }

    @Override // rx.internal.schedulers.l
    public final void shutdown() {
        while (true) {
            AtomicReference atomicReference = this.b;
            f fVar = (f) atomicReference.get();
            f fVar2 = f91033e;
            if (fVar == fVar2) {
                return;
            }
            do {
                if (atomicReference.compareAndSet(fVar, fVar2)) {
                    g[] gVarArr = fVar.b;
                    for (g gVar : gVarArr) {
                        gVar.b();
                    }
                    return;
                }
            } while (atomicReference.get() == fVar);
        }
    }
}
