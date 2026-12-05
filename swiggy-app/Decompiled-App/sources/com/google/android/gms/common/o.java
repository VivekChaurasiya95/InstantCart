package com.google.android.gms.common;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f20845e;

    public /* synthetic */ o(l lVar) {
        super(null, null, false);
        this.f20845e = lVar;
    }

    @Override // com.google.android.gms.common.p
    public final String a() {
        try {
            return (String) this.f20845e.call();
        } catch (Exception e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }
}
