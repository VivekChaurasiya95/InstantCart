package io.reactivex;

/* JADX INFO: loaded from: classes8.dex */
public interface h {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(io.reactivex.disposables.b bVar);

    void onSuccess(Object obj);
}
