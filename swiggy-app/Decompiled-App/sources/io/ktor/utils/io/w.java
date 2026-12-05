package io.ktor.utils.io;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f86425a;
    public final CoroutineContext b;

    public w(o oVar, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.f86425a = oVar;
        this.b = coroutineContext;
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }
}
