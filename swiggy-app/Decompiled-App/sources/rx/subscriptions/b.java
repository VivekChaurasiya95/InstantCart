package rx.subscriptions;

import java.util.concurrent.atomic.AtomicReference;
import rx.k;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f91080c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91081a;
    public final AtomicReference b;

    public b(int i2) {
        this.f91081a = i2;
        switch (i2) {
            case 1:
                this.b = new AtomicReference(new c(false, new b(0)));
                break;
            default:
                this.b = new AtomicReference();
                break;
        }
    }

    @Override // rx.k
    public final boolean a() {
        int i2 = this.f91081a;
        AtomicReference atomicReference = this.b;
        switch (i2) {
            case 0:
                return atomicReference.get() == f91080c;
            default:
                return ((c) atomicReference.get()).f91082a;
        }
    }

    @Override // rx.k
    public final void b() {
        rx.functions.a aVar;
        int i2 = this.f91081a;
        AtomicReference atomicReference = this.b;
        switch (i2) {
            case 0:
                rx.functions.a aVar2 = (rx.functions.a) atomicReference.get();
                a aVar3 = f91080c;
                if (aVar2 == aVar3 || (aVar = (rx.functions.a) atomicReference.getAndSet(aVar3)) == null || aVar == aVar3) {
                    return;
                }
                aVar.call();
                return;
        }
        while (true) {
            c cVar = (c) atomicReference.get();
            boolean z = cVar.f91082a;
            k kVar = cVar.b;
            if (z) {
                return;
            }
            c cVar2 = new c(true, kVar);
            do {
                if (atomicReference.compareAndSet(cVar, cVar2)) {
                    kVar.b();
                    return;
                }
            } while (atomicReference.get() == cVar);
        }
    }

    public void c(k kVar) {
        if (kVar == null) {
            com.google.gson.internal.c.t("Subscription can not be null");
            return;
        }
        while (true) {
            AtomicReference atomicReference = this.b;
            c cVar = (c) atomicReference.get();
            boolean z = cVar.f91082a;
            if (z) {
                kVar.b();
                return;
            }
            c cVar2 = new c(z, kVar);
            while (!atomicReference.compareAndSet(cVar, cVar2)) {
                if (atomicReference.get() != cVar) {
                }
            }
            return;
        }
    }
}
