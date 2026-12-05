package retrofit2.adapter.rxjava2;

import in.swiggy.android.widget.grid.rxcards.view.di.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.j;
import io.reactivex.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
final class BodyObservable<T> extends j {
    private final j upstream;

    public static class BodyObserver<R> implements n {
        private final n observer;
        private boolean terminated;

        public BodyObserver(n nVar) {
            this.observer = nVar;
        }

        @Override // io.reactivex.n
        public void onComplete() {
            if (this.terminated) {
                return;
            }
            this.observer.onComplete();
        }

        @Override // io.reactivex.n
        public void onError(Throwable th) {
            if (!this.terminated) {
                this.observer.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            com.facebook.appevents.j.G(assertionError);
        }

        @Override // io.reactivex.n
        public void onNext(Response<R> response) {
            if (response.isSuccessful()) {
                this.observer.onNext(response.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(response);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th) {
                b.o0(th);
                com.facebook.appevents.j.G(new CompositeException(httpException, th));
            }
        }

        @Override // io.reactivex.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.observer.onSubscribe(bVar);
        }
    }

    public BodyObservable(j jVar) {
        this.upstream = jVar;
    }

    @Override // io.reactivex.j
    public void subscribeActual(n nVar) {
        this.upstream.subscribe(new BodyObserver(nVar));
    }
}
