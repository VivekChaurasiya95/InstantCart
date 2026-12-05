package org.reactivestreams;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void onComplete();

    void onError(Throwable th);

    void onNext(Object obj);

    void onSubscribe(c cVar);
}
