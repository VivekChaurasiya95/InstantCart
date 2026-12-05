package rx.internal.schedulers;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.util.RxThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends rx.i implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f91027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f91028d;
    public final AtomicReference b;

    static {
        d dVar = new d(RxThreadFactory.b);
        f91027c = dVar;
        dVar.b();
        a aVar = new a(null, 0L, null);
        f91028d = aVar;
        aVar.a();
    }

    public e(RxThreadFactory rxThreadFactory) {
        a aVar = f91028d;
        AtomicReference atomicReference = new AtomicReference(aVar);
        this.b = atomicReference;
        a aVar2 = new a(rxThreadFactory, 60L, TimeUnit.SECONDS);
        while (!atomicReference.compareAndSet(aVar, aVar2)) {
            if (atomicReference.get() != aVar) {
                aVar2.a();
                return;
            }
        }
    }

    @Override // rx.i
    public final rx.h a() {
        return new c((a) this.b.get());
    }

    @Override // rx.internal.schedulers.l
    public final void shutdown() {
        while (true) {
            AtomicReference atomicReference = this.b;
            a aVar = (a) atomicReference.get();
            a aVar2 = f91028d;
            if (aVar == aVar2) {
                return;
            }
            do {
                if (atomicReference.compareAndSet(aVar, aVar2)) {
                    aVar.a();
                    return;
                }
            } while (atomicReference.get() == aVar);
        }
    }
}
