package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends u {
    public final /* synthetic */ d b;

    public c(d dVar) {
        this.b = dVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        e eVar = this.b.f22871a;
        eVar.b.b("unlinkToDeath", new Object[0]);
        eVar.n.asBinder().unlinkToDeath(eVar.f22881k, 0);
        eVar.n = null;
        eVar.f22877g = false;
    }
}
