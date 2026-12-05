package rx.schedulers;

import java.util.concurrent.atomic.AtomicReference;
import rx.android.schedulers.d;
import rx.internal.schedulers.e;
import rx.internal.schedulers.h;
import rx.internal.schedulers.l;
import rx.internal.util.RxThreadFactory;
import rx.plugins.c;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReference f91077d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f91078a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f91079c;

    public a() {
        c.f91072d.d().getClass();
        this.f91078a = new h(new RxThreadFactory("RxComputationScheduler-"));
        this.b = new e(new RxThreadFactory("RxIoScheduler-"));
        this.f91079c = new d(new RxThreadFactory("RxNewThreadScheduler-"));
    }

    public static a a() {
        while (true) {
            AtomicReference atomicReference = f91077d;
            a aVar = (a) atomicReference.get();
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            while (!atomicReference.compareAndSet(null, aVar2)) {
                if (atomicReference.get() != null) {
                    synchronized (aVar2) {
                        try {
                            h hVar = aVar2.f91078a;
                            if (hVar != null) {
                                hVar.shutdown();
                            }
                            e eVar = aVar2.b;
                            if (eVar != null) {
                                eVar.shutdown();
                            }
                            Object obj = aVar2.f91079c;
                            if (obj instanceof l) {
                                ((l) obj).shutdown();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            return aVar2;
        }
    }
}
