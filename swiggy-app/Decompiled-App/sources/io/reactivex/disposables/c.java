package io.reactivex.disposables;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static EmptyDisposable a() {
        return EmptyDisposable.INSTANCE;
    }

    public static b b(io.reactivex.functions.a aVar) {
        return new ActionDisposable(aVar);
    }

    public static b c(Runnable runnable) {
        return new RunnableDisposable(runnable);
    }
}
