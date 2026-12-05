package io.ktor.client.plugins;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends io.ktor.http.content.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.http.e f86000a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f86001c;

    public d(io.ktor.http.e eVar, Object obj) {
        this.f86001c = obj;
        if (eVar == null) {
            io.ktor.http.e eVar2 = io.ktor.http.b.f86125a;
            eVar = io.ktor.http.b.f86125a;
        }
        this.f86000a = eVar;
        this.b = ((byte[]) obj).length;
    }

    @Override // io.ktor.http.content.c
    public final Long a() {
        return Long.valueOf(this.b);
    }

    @Override // io.ktor.http.content.c
    public final io.ktor.http.e b() {
        return this.f86000a;
    }

    @Override // io.ktor.http.content.b
    public final byte[] d() {
        return (byte[]) this.f86001c;
    }
}
