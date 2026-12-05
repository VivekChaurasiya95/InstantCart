package rx.internal.operators;

import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements rx.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f91010a;
    public final /* synthetic */ rx.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.web.intentChooser.a f91011c;

    public i(in.swiggy.android.web.intentChooser.a aVar, j jVar, rx.h hVar) {
        this.f91011c = aVar;
        this.f91010a = jVar;
        this.b = hVar;
    }

    @Override // rx.functions.a
    public final void call() {
        h hVar = new h(this, this.f91010a, Thread.currentThread());
        rx.d dVar = (rx.d) this.f91011c.f68555c;
        rx.plugins.a aVar = rx.d.b;
        try {
            rx.b bVar = dVar.f90972a;
            aVar.getClass();
            bVar.f(hVar);
        } catch (Throwable th) {
            rx.exceptions.b.b(th);
            try {
                aVar.getClass();
                hVar.onError(th);
            } catch (Throwable th2) {
                rx.exceptions.b.b(th2);
                RuntimeException runtimeException = new RuntimeException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                aVar.getClass();
                throw runtimeException;
            }
        }
    }
}
