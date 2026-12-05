package io.ktor.client.plugins.api;

import io.ktor.client.plugins.i0;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f85989a;
    public final CoroutineContext b;

    public f(i0 i0Var, CoroutineContext coroutineContext) {
        i0Var.getClass();
        coroutineContext.getClass();
        this.f85989a = i0Var;
        this.b = coroutineContext;
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }
}
