package io.ktor.client.plugins;

import io.ktor.http.Url;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements io.ktor.client.request.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.http.r f86024a;
    public final Url b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.ktor.util.e f86025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.ktor.http.o f86026d;

    public k(io.ktor.client.request.c cVar) {
        this.f86024a = cVar.b;
        this.b = cVar.f86048a.b();
        this.f86025c = cVar.f86052f;
        io.ktor.http.n nVar = cVar.f86049c;
        nVar.getClass();
        Map map = (Map) nVar.b;
        map.getClass();
        this.f86026d = new io.ktor.http.o(map, true);
    }

    @Override // io.ktor.client.request.b
    public final io.ktor.client.call.a J2() {
        throw new IllegalStateException("Call is not initialized");
    }

    @Override // io.ktor.client.request.b
    public final io.ktor.util.e getAttributes() {
        return this.f86025c;
    }

    @Override // io.ktor.http.q
    public final io.ktor.http.m getHeaders() {
        return this.f86026d;
    }

    @Override // io.ktor.client.request.b
    public final io.ktor.http.r getMethod() {
        return this.f86024a;
    }

    @Override // io.ktor.client.request.b
    public final Url getUrl() {
        return this.b;
    }
}
