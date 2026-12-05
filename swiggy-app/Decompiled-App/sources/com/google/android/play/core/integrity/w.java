package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f22717a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f22718c;

    public /* synthetic */ w(x xVar, long j2, long j3) {
        this.f22717a = xVar;
        this.b = j2;
        this.f22718c = j3;
    }

    public final com.google.android.gms.tasks.q a(z zVar) {
        t tVar = this.f22717a.f22719a;
        long j2 = this.f22718c;
        tVar.f22711a.b("requestExpressIntegrityToken(%s)", Long.valueOf(j2));
        com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
        q qVar = new q(tVar, iVar, zVar, this.b, j2, iVar);
        com.google.android.play.integrity.internal.e eVar = tVar.f22714e;
        eVar.getClass();
        eVar.a().post(new com.google.android.play.integrity.internal.v(eVar, iVar, iVar, qVar));
        return iVar.f21802a;
    }
}
