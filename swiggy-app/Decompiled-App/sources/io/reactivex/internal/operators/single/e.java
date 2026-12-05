package io.reactivex.internal.operators.single;

import io.reactivex.t;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends io.reactivex.d {
    public final t b;

    public e(t tVar) {
        this.b = tVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        this.b.c(new SingleToFlowable$SingleToFlowableObserver(fVar));
    }
}
