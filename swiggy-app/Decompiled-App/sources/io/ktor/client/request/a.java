package io.ktor.client.request;

import io.ktor.http.Url;
import io.ktor.http.m;
import io.ktor.http.o;
import io.ktor.http.r;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.client.call.a f86044a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Url f86045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f86046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.ktor.util.e f86047e;

    public a(io.ktor.client.call.a aVar, com.google.android.gms.ads.internal.client.r rVar) {
        this.f86044a = aVar;
        this.b = (r) rVar.f20123c;
        this.f86045c = (Url) rVar.b;
        this.f86046d = (o) rVar.f20124d;
        this.f86047e = (io.ktor.util.e) rVar.f20127g;
    }

    @Override // io.ktor.client.request.b
    public final io.ktor.client.call.a J2() {
        return this.f86044a;
    }

    @Override // io.ktor.client.request.b
    public final io.ktor.util.e getAttributes() {
        return this.f86047e;
    }

    @Override // io.ktor.client.request.b, kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f86044a.getCoroutineContext();
    }

    @Override // io.ktor.http.q
    public final m getHeaders() {
        return this.f86046d;
    }

    @Override // io.ktor.client.request.b
    public final r getMethod() {
        return this.b;
    }

    @Override // io.ktor.client.request.b
    public final Url getUrl() {
        return this.f86045c;
    }
}
