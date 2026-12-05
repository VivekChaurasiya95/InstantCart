package rx;

import androidx.compose.foundation.gestures.k0;
import rx.exceptions.OnErrorFailedException;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    public static final rx.plugins.a b = rx.plugins.c.f91072d.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f90972a;

    public d(b bVar) {
        this.f90972a = bVar;
    }

    public static d a(b bVar) {
        b.getClass();
        return new d(bVar);
    }

    public final d b(rx.android.schedulers.d dVar) {
        return new d(new rx.internal.operators.b(this.f90972a, new k0(dVar, rx.internal.util.e.b)));
    }

    public final k c(e eVar) {
        return eVar instanceof j ? d((j) eVar) : d(new rx.internal.util.a(eVar));
    }

    public final k d(j jVar) {
        jVar.c();
        if (!(jVar instanceof rx.observers.a)) {
            jVar = new rx.observers.a(jVar);
        }
        try {
            rx.plugins.a aVar = b;
            b bVar = this.f90972a;
            aVar.getClass();
            bVar.f(jVar);
            return jVar;
        } catch (Throwable th) {
            rx.exceptions.b.b(th);
            if (jVar.f91066a.b) {
                b.getClass();
                rx.internal.util.c.a();
            } else {
                try {
                    b.getClass();
                    ((rx.observers.a) jVar).onError(th);
                } catch (Throwable th2) {
                    rx.exceptions.b.b(th2);
                    OnErrorFailedException onErrorFailedException = new OnErrorFailedException("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                    b.getClass();
                    throw onErrorFailedException;
                }
            }
            return rx.subscriptions.e.f91083a;
        }
    }

    public final d e(i iVar) {
        return a(new in.swiggy.android.web.intentChooser.a(this, iVar, false, 28));
    }
}
