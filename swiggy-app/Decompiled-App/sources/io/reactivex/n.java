package io.reactivex;

/* JADX INFO: loaded from: classes3.dex */
public interface n {
    void onComplete();

    void onError(Throwable th);

    void onNext(Object obj);

    void onSubscribe(io.reactivex.disposables.b bVar);
}
