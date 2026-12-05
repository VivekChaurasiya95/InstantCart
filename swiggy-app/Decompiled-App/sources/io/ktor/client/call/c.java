package io.ktor.client.call;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85817f;

    public c(io.ktor.client.a aVar, io.ktor.client.request.b bVar, e eVar, byte[] bArr) {
        super(aVar);
        this.b = new d(this, bVar);
        this.f85816c = new e(this, bArr, eVar);
        in.swiggy.android.feature.fingerprint.e.D(in.swiggy.android.listingkit.e.s(eVar), bArr.length, bVar.getMethod());
        this.f85817f = true;
    }

    @Override // io.ktor.client.call.a
    public final boolean b() {
        return this.f85817f;
    }
}
