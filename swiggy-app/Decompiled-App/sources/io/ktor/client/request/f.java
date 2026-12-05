package io.ktor.client.request;

import io.ktor.http.t;
import io.ktor.http.u;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86063a;
    public final io.ktor.util.date.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.ktor.client.engine.okhttp.f f86064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f86065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f86066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CoroutineContext f86067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.ktor.util.date.d f86068g;

    public f(u uVar, io.ktor.util.date.d dVar, io.ktor.client.engine.okhttp.f fVar, t tVar, Object obj, CoroutineContext coroutineContext) {
        dVar.getClass();
        tVar.getClass();
        obj.getClass();
        coroutineContext.getClass();
        this.f86063a = uVar;
        this.b = dVar;
        this.f86064c = fVar;
        this.f86065d = tVar;
        this.f86066e = obj;
        this.f86067f = coroutineContext;
        this.f86068g = io.ktor.util.date.a.a(null);
    }

    public final String toString() {
        return "HttpResponseData=(statusCode=" + this.f86063a + ')';
    }
}
