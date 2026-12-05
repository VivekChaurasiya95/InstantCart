package io.reactivex.internal.disposables;

import io.reactivex.h;
import io.reactivex.n;
import io.reactivex.u;

/* JADX INFO: loaded from: classes3.dex */
public enum EmptyDisposable implements io.reactivex.internal.fuseable.b {
    INSTANCE,
    NEVER;

    public static void complete(io.reactivex.b bVar) {
        io.reactivex.internal.observers.b bVar2 = (io.reactivex.internal.observers.b) bVar;
        bVar2.onSubscribe(INSTANCE);
        bVar2.onComplete();
    }

    public static void error(Throwable th, io.reactivex.b bVar) {
        io.reactivex.internal.observers.b bVar2 = (io.reactivex.internal.observers.b) bVar;
        bVar2.onSubscribe(INSTANCE);
        bVar2.onError(th);
    }

    @Override // io.reactivex.internal.fuseable.g
    public void clear() {
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // io.reactivex.internal.fuseable.g
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.g
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.g
    public Object poll() throws Exception {
        return null;
    }

    @Override // io.reactivex.internal.fuseable.c
    public int requestFusion(int i2) {
        return i2 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(h hVar) {
        hVar.onSubscribe(INSTANCE);
        hVar.onComplete();
    }

    public static void error(Throwable th, n nVar) {
        nVar.onSubscribe(INSTANCE);
        nVar.onError(th);
    }

    public static void complete(n nVar) {
        nVar.onSubscribe(INSTANCE);
        nVar.onComplete();
    }

    public static void error(Throwable th, u uVar) {
        uVar.onSubscribe(INSTANCE);
        uVar.onError(th);
    }

    public static void error(Throwable th, h hVar) {
        hVar.onSubscribe(INSTANCE);
        hVar.onError(th);
    }
}
