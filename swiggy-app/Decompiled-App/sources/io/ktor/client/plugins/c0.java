package io.ktor.client.plugins;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.functions.c f85999a;
    public final i0 b;

    public c0(kotlin.jvm.functions.c cVar, i0 i0Var) {
        cVar.getClass();
        this.f85999a = cVar;
        this.b = i0Var;
    }

    @Override // io.ktor.client.plugins.i0
    public final Object a(io.ktor.client.request.c cVar, ContinuationImpl continuationImpl) {
        return this.f85999a.invoke(this.b, cVar, continuationImpl);
    }
}
