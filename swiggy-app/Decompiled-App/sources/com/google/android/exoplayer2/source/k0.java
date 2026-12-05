package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18607a;
    public final /* synthetic */ com.android.volley.toolbox.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f18608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f18609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f18610e;

    public /* synthetic */ k0(com.android.volley.toolbox.d dVar, n0 n0Var, u uVar, c0 c0Var, int i2) {
        this.f18607a = i2;
        this.b = dVar;
        this.f18608c = n0Var;
        this.f18609d = uVar;
        this.f18610e = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f18607a;
        c0 c0Var = this.f18610e;
        u uVar = this.f18609d;
        n0 n0Var = this.f18608c;
        com.android.volley.toolbox.d dVar = this.b;
        switch (i2) {
            case 0:
                n0Var.h(dVar.f14933a, (h0) dVar.f14934c, uVar, c0Var);
                break;
            case 1:
                n0Var.q(dVar.f14933a, (h0) dVar.f14934c, uVar, c0Var);
                break;
            default:
                n0Var.d(dVar.f14933a, (h0) dVar.f14934c, uVar, c0Var);
                break;
        }
    }
}
