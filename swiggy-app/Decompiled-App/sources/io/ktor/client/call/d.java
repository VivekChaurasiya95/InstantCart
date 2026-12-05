package io.ktor.client.call;

import io.ktor.http.Url;
import io.ktor.http.m;
import io.ktor.http.r;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements io.ktor.client.request.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.request.b f85818a;
    public final c b;

    public d(c cVar, io.ktor.client.request.b bVar) {
        this.f85818a = bVar;
        this.b = cVar;
    }

    @Override // io.ktor.client.request.b
    public final a J2() {
        return this.b;
    }

    @Override // io.ktor.client.request.b
    public final io.ktor.util.e getAttributes() {
        return this.f85818a.getAttributes();
    }

    @Override // io.ktor.client.request.b, kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f85818a.getCoroutineContext();
    }

    @Override // io.ktor.http.q
    public final m getHeaders() {
        return this.f85818a.getHeaders();
    }

    @Override // io.ktor.client.request.b
    public final r getMethod() {
        return this.f85818a.getMethod();
    }

    @Override // io.ktor.client.request.b
    public final Url getUrl() {
        return this.f85818a.getUrl();
    }
}
