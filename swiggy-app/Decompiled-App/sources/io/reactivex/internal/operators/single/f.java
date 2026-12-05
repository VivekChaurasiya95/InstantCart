package io.reactivex.internal.operators.single;

import io.reactivex.j;
import io.reactivex.n;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f86769a;

    public f(d dVar) {
        this.f86769a = dVar;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(n nVar) {
        this.f86769a.c(new SingleToObservable$SingleToObservableObserver(nVar));
    }
}
