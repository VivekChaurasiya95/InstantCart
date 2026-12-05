package rx.observers;

import java.util.Arrays;
import rx.exceptions.CompositeException;
import rx.exceptions.OnCompletedFailedException;
import rx.exceptions.OnErrorFailedException;
import rx.exceptions.OnErrorNotImplementedException;
import rx.exceptions.UnsubscribeFailedException;
import rx.exceptions.b;
import rx.internal.util.c;
import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f91069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f91070f;

    public a(j jVar) {
        super(jVar, true);
        this.f91070f = false;
        this.f91069e = jVar;
    }

    @Override // rx.e
    public final void d() {
        if (this.f91070f) {
            return;
        }
        this.f91070f = true;
        try {
            this.f91069e.d();
            try {
                b();
            } catch (Throwable th) {
                c.a();
                throw new UnsubscribeFailedException(th.getMessage(), th);
            }
        } catch (Throwable th2) {
            try {
                b.b(th2);
                c.a();
                throw new OnCompletedFailedException(th2.getMessage(), th2);
            } catch (Throwable th3) {
                try {
                    b();
                    throw th3;
                } catch (Throwable th4) {
                    c.a();
                    throw new UnsubscribeFailedException(th4.getMessage(), th4);
                }
            }
        }
    }

    @Override // rx.e
    public final void onError(Throwable th) {
        b.b(th);
        if (this.f91070f) {
            return;
        }
        this.f91070f = true;
        c.a();
        try {
            this.f91069e.onError(th);
            try {
                b();
            } catch (RuntimeException e2) {
                c.a();
                throw new OnErrorFailedException(e2.getMessage(), e2);
            }
        } catch (Throwable th2) {
            if (th2 instanceof OnErrorNotImplementedException) {
                try {
                    b();
                    throw th2;
                } catch (Throwable th3) {
                    c.a();
                    retrofit2.b.c("Observer.onError not implemented and error while unsubscribing.", new CompositeException(Arrays.asList(th, th3)));
                    return;
                }
            }
            c.a();
            try {
                b();
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError", new CompositeException(Arrays.asList(th, th2)));
            } catch (Throwable th4) {
                c.a();
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError and during unsubscription.", new CompositeException(Arrays.asList(th, th2, th4)));
            }
        }
    }

    @Override // rx.e
    public final void onNext(Object obj) {
        try {
            if (this.f91070f) {
                return;
            }
            this.f91069e.onNext(obj);
        } catch (Throwable th) {
            b.b(th);
            onError(th);
        }
    }
}
