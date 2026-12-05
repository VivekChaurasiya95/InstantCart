package io.ktor.client.plugins;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends io.ktor.http.content.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86004a = 1;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.ktor.http.e f86005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f86006d;

    public e(io.ktor.util.pipeline.d dVar, io.ktor.http.e eVar, Object obj) {
        this.f86006d = obj;
        String strZ = ((io.ktor.client.request.c) dVar.f86292a).f86049c.z(Constants.Network.CONTENT_LENGTH_HEADER);
        this.b = strZ != null ? Long.valueOf(Long.parseLong(strZ)) : null;
        if (eVar == null) {
            io.ktor.http.e eVar2 = io.ktor.http.b.f86125a;
            eVar = io.ktor.http.b.f86125a;
        }
        this.f86005c = eVar;
    }

    @Override // io.ktor.http.content.c
    public final Long a() {
        switch (this.f86004a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // io.ktor.http.content.c
    public final io.ktor.http.e b() {
        switch (this.f86004a) {
            case 0:
                break;
        }
        return this.f86005c;
    }

    public e(io.ktor.client.request.c cVar, io.ktor.http.e eVar, Object obj) {
        this.f86006d = obj;
        String strZ = cVar.f86049c.z(Constants.Network.CONTENT_LENGTH_HEADER);
        this.b = strZ != null ? Long.valueOf(Long.parseLong(strZ)) : null;
        if (eVar == null) {
            io.ktor.http.e eVar2 = io.ktor.http.b.f86125a;
            eVar = io.ktor.http.b.f86125a;
        }
        this.f86005c = eVar;
    }
}
