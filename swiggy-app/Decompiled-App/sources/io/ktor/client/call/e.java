package io.ktor.client.call;

import io.ktor.client.engine.okhttp.f;
import io.ktor.http.m;
import io.ktor.http.q;
import io.ktor.http.t;
import io.ktor.http.u;
import io.ktor.utils.io.l;
import io.ktor.utils.io.v;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements q, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85819a = 1;
    public final CoroutineContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f85820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f85821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.ktor.util.date.d f85822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.ktor.util.date.d f85823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f85824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f85825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f85826i;

    public e(c cVar, byte[] bArr, e eVar) {
        t tVar;
        this.f85824g = cVar;
        this.f85825h = bArr;
        this.f85820c = eVar.d();
        switch (eVar.f85819a) {
            case 0:
                tVar = eVar.f85821d;
                break;
            default:
                tVar = eVar.f85821d;
                break;
        }
        this.f85821d = tVar;
        this.f85822e = eVar.b();
        this.f85823f = eVar.c();
        this.f85826i = eVar.getHeaders();
        this.b = eVar.getCoroutineContext();
    }

    public final a J2() {
        int i2 = this.f85819a;
        a aVar = this.f85824g;
        switch (i2) {
            case 0:
                return (c) aVar;
            default:
                return aVar;
        }
    }

    public final io.ktor.utils.io.m a() {
        int i2 = this.f85819a;
        Object obj = this.f85825h;
        switch (i2) {
            case 0:
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                kotlinx.io.b bVar = new kotlinx.io.b();
                bVar.v(length, bArr);
                return new v(bVar);
            default:
                return (io.ktor.utils.io.m) obj;
        }
    }

    public final io.ktor.util.date.d b() {
        switch (this.f85819a) {
            case 0:
                break;
        }
        return this.f85822e;
    }

    public final io.ktor.util.date.d c() {
        switch (this.f85819a) {
            case 0:
                break;
        }
        return this.f85823f;
    }

    public final u d() {
        int i2 = this.f85819a;
        return this.f85820c;
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        switch (this.f85819a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // io.ktor.http.q
    public final m getHeaders() {
        switch (this.f85819a) {
            case 0:
                return this.f85826i;
            default:
                return (f) this.f85826i;
        }
    }

    public final String toString() {
        return "HttpResponse[" + J2().c().getUrl() + ", " + d() + ']';
    }

    public e(a aVar, io.ktor.client.request.f fVar) {
        this.f85824g = aVar;
        this.b = fVar.f86067f;
        this.f85820c = fVar.f86063a;
        this.f85821d = fVar.f86065d;
        this.f85822e = fVar.b;
        this.f85823f = fVar.f86068g;
        Object obj = fVar.f86066e;
        io.ktor.utils.io.m mVar = obj instanceof io.ktor.utils.io.m ? (io.ktor.utils.io.m) obj : null;
        if (mVar == null) {
            io.ktor.utils.io.m.f86411a.getClass();
            mVar = l.b;
        }
        this.f85825h = mVar;
        this.f85826i = fVar.f86064c;
    }
}
