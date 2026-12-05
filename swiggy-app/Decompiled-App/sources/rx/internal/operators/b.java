package rx.internal.operators;

import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements rx.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final rx.plugins.a f90986c = rx.plugins.c.f91072d.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rx.b f90987a;
    public final rx.c b;

    public b(rx.b bVar, rx.c cVar) {
        this.f90987a = bVar;
        this.b = cVar;
    }

    @Override // rx.b
    public final void f(j jVar) {
        try {
            rx.plugins.a aVar = f90986c;
            rx.c cVar = this.b;
            aVar.getClass();
            j jVar2 = (j) cVar.f(jVar);
            try {
                jVar2.c();
                this.f90987a.f(jVar2);
            } catch (Throwable th) {
                rx.exceptions.b.b(th);
                jVar2.onError(th);
            }
        } catch (Throwable th2) {
            rx.exceptions.b.b(th2);
            jVar.onError(th2);
        }
    }
}
