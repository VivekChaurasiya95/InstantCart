package retrofit2.adapter.rxjava2;

import in.swiggy.android.widget.grid.rxcards.view.di.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.j;
import io.reactivex.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
final class ResultObservable<T> extends j {
    private final j upstream;

    public static class ResultObserver<R> implements n {
        private final n observer;

        public ResultObserver(n nVar) {
            this.observer = nVar;
        }

        @Override // io.reactivex.n
        public void onComplete() {
            this.observer.onComplete();
        }

        @Override // io.reactivex.n
        public void onError(Throwable th) {
            try {
                this.observer.onNext(Result.error(th));
                this.observer.onComplete();
            } catch (Throwable th2) {
                try {
                    this.observer.onError(th2);
                } catch (Throwable th3) {
                    b.o0(th3);
                    com.facebook.appevents.j.G(new CompositeException(th2, th3));
                }
            }
        }

        @Override // io.reactivex.n
        public void onNext(Response<R> response) {
            this.observer.onNext(Result.response(response));
        }

        @Override // io.reactivex.n
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            this.observer.onSubscribe(bVar);
        }
    }

    public ResultObservable(j jVar) {
        this.upstream = jVar;
    }

    @Override // io.reactivex.j
    public void subscribeActual(n nVar) {
        this.upstream.subscribe(new ResultObserver(nVar));
    }
}
