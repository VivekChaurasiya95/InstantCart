package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class v2 extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f21690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f21691f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v2(u2 u2Var, f1 f1Var, int i2) {
        super(f1Var);
        this.f21690e = i2;
        this.f21691f = u2Var;
    }

    @Override // com.google.android.gms.measurement.internal.m
    public final void c() {
        int i2 = this.f21690e;
        u2 u2Var = this.f21691f;
        switch (i2) {
            case 0:
                u2Var.v();
                if (u2Var.J()) {
                    u2Var.zzj().o.b("Inactivity, disconnecting from the service");
                    u2Var.I();
                }
                break;
            default:
                u2Var.zzj().f21446j.b("Tasks have been queued for a long time");
                break;
        }
    }
}
