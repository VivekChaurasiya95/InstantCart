package io.ktor.utils.io;

import kotlin.Result;

/* JADX INFO: loaded from: classes8.dex */
public interface e extends g {
    default void a(Throwable th) {
        Object failure;
        kotlin.coroutines.d dVarC = c();
        if (th != null) {
            kotlin.k kVar = Result.b;
            failure = new Result.Failure(th);
        } else {
            g.f86384a.getClass();
            failure = b.f86380c;
        }
        dVarC.resumeWith(failure);
    }

    Throwable b();

    kotlin.coroutines.d c();

    default void resume() {
        kotlin.coroutines.d dVarC = c();
        g.f86384a.getClass();
        dVarC.resumeWith(b.f86380c);
    }
}
