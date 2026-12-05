package io.reactivex.internal.operators.observable;

import androidx.compose.runtime.t0;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends io.reactivex.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.j f86706a;
    public final io.reactivex.m b;

    public c(io.reactivex.j jVar, io.reactivex.m mVar) {
        this.f86706a = jVar;
        this.b = mVar;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        nVar.onSubscribe(sequentialDisposable);
        this.b.subscribe(new t0(this, sequentialDisposable, nVar));
    }
}
