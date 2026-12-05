package com.google.android.gms.measurement.internal;

import com.payu.threedsui.constants.UIConstant;

/* JADX INFO: loaded from: classes4.dex */
public final class h3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21457a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i3 f21458c;

    public /* synthetic */ h3(i3 i3Var, long j2, int i2) {
        this.f21457a = i2;
        this.b = j2;
        this.f21458c = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21457a;
        i3 i3Var = this.f21458c;
        switch (i2) {
            case 0:
                i3Var.v();
                androidx.compose.animation.core.d2 d2Var = i3Var.f21475g;
                i3Var.C();
                j0 j0Var = i3Var.zzj().o;
                long j2 = this.b;
                j0Var.c("Activity resumed, time", Long.valueOf(j2));
                f1 f1Var = (f1) i3Var.b;
                boolean zI = f1Var.f21416g.I(null, t.M0);
                f fVar = f1Var.f21416g;
                if (zI) {
                    if (fVar.L() || i3Var.f21473e) {
                        ((i3) d2Var.f2507d).v();
                        ((k3) d2Var.f2506c).a();
                        d2Var.f2505a = j2;
                        d2Var.b = j2;
                    }
                } else if (fVar.L() || i3Var.t().u.b()) {
                    ((i3) d2Var.f2507d).v();
                    ((k3) d2Var.f2506c).a();
                    d2Var.f2505a = j2;
                    d2Var.b = j2;
                }
                in.swiggy.android.web.intentChooser.b bVar = i3Var.f21476h;
                i3 i3Var2 = (i3) bVar.f68557c;
                i3Var2.v();
                j3 j3Var = (j3) bVar.b;
                if (j3Var != null) {
                    i3Var2.f21472d.removeCallbacks(j3Var);
                }
                i3Var2.t().u.a(false);
                i3Var2.v();
                i3Var2.f21473e = false;
                if (((f1) i3Var2.b).f21416g.I(null, t.J0) && i3Var2.w().n) {
                    i3Var2.zzj().o.b("Retrying trigger URI registration in foreground");
                    i3Var2.w().X();
                }
                g gVar = i3Var.f21474f;
                i3 i3Var3 = (i3) gVar.b;
                f1 f1Var2 = (f1) i3Var3.b;
                i3Var3.v();
                if (f1Var2.e()) {
                    f1Var2.n.getClass();
                    gVar.c(System.currentTimeMillis());
                }
                break;
            default:
                i3Var.v();
                i3Var.C();
                j0 j0Var2 = i3Var.zzj().o;
                long j3 = this.b;
                j0Var2.c("Activity paused, time", Long.valueOf(j3));
                in.swiggy.android.web.intentChooser.b bVar2 = i3Var.f21476h;
                i3 i3Var4 = (i3) bVar2.f68557c;
                ((f1) i3Var4.b).n.getClass();
                j3 j3Var2 = new j3(bVar2, System.currentTimeMillis(), j3);
                bVar2.b = j3Var2;
                i3Var4.f21472d.postDelayed(j3Var2, UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
                if (((f1) i3Var.b).f21416g.L()) {
                    ((k3) i3Var.f21475g.f2506c).a();
                }
                break;
        }
    }
}
