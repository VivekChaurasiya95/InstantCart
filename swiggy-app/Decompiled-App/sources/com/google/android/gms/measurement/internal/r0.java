package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21598a;
    public /* synthetic */ Object b;

    public r0(o0 o0Var, boolean z) {
        this.f21598a = 0;
        this.b = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = 1;
        switch (this.f21598a) {
            case 0:
                ((o0) this.b).f21543a.A();
                break;
            case 1:
                j3 j3Var = (j3) this.b;
                in.swiggy.android.web.intentChooser.b bVar = j3Var.f21493c;
                long j2 = j3Var.f21492a;
                long j3 = j3Var.b;
                ((i3) bVar.f68557c).v();
                i3 i3Var = (i3) bVar.f68557c;
                androidx.compose.animation.core.d2 d2Var = i3Var.f21475g;
                i3Var.zzj().n.b("Application going to the background");
                i3Var.t().u.a(true);
                i3Var.v();
                i3Var.f21473e = true;
                f1 f1Var = (f1) i3Var.b;
                if (!f1Var.f21416g.L()) {
                    if (f1Var.f21416g.I(null, t.N0)) {
                        d2Var.n(j3, false, false);
                        ((k3) d2Var.f2506c).a();
                    } else {
                        ((k3) d2Var.f2506c).a();
                        d2Var.n(j3, false, false);
                    }
                }
                i3Var.zzj().f21449m.c("Application backgrounded at: timestamp_millis", Long.valueOf(j2));
                f fVar = f1Var.f21416g;
                a0 a0Var = t.g1;
                if (fVar.I(null, a0Var)) {
                    x1 x1VarW = i3Var.w();
                    x1VarW.v();
                    x1VarW.z();
                    f1 f1Var2 = (f1) x1VarW.b;
                    if (f1Var2.f21416g.I(null, a0Var)) {
                        u2 u2VarM = f1Var2.m();
                        u2VarM.v();
                        u2VarM.z();
                        if (!u2VarM.L() || u2VarM.u().A0() >= 242600) {
                            u2 u2VarM2 = f1Var2.m();
                            u2VarM2.v();
                            u2VarM2.z();
                            u2VarM2.E(new y2(u2VarM2, u2VarM2.O(true), i2));
                            break;
                        }
                    }
                }
                break;
            case 2:
                u3 u3Var = (u3) this.b;
                u3Var.zzl().v();
                u3Var.f21668k = new u0(u3Var);
                i iVar = new i(u3Var);
                iVar.A();
                u3Var.f21660c = iVar;
                f fVarM = u3Var.M();
                v0 v0Var = u3Var.f21659a;
                com.google.android.gms.common.internal.c0.i(v0Var);
                fVarM.f21407e = v0Var;
                e3 e3Var = new e3(u3Var);
                e3Var.A();
                u3Var.f21666i = e3Var;
                c4 c4Var = new c4(u3Var);
                c4Var.A();
                u3Var.f21663f = c4Var;
                p2 p2Var = new p2(u3Var);
                p2Var.A();
                u3Var.f21665h = p2Var;
                m3 m3Var = new m3(u3Var);
                m3Var.A();
                u3Var.f21662e = m3Var;
                u3Var.f21661d = new o0(u3Var);
                if (u3Var.r != u3Var.s) {
                    u3Var.zzj().f21443g.a(Integer.valueOf(u3Var.r), "Not all upload components initialized", Integer.valueOf(u3Var.s));
                }
                u3Var.f21670m = true;
                u3Var.zzl().v();
                i iVar2 = u3Var.f21660c;
                u3.p(iVar2);
                iVar2.G0();
                i iVar3 = u3Var.f21660c;
                u3.p(iVar3);
                iVar3.v();
                iVar3.z();
                if (iVar3.h0()) {
                    a0 a0Var2 = t.h0;
                    if (((Long) a0Var2.a(null)).longValue() != 0) {
                        SQLiteDatabase sQLiteDatabaseD = iVar3.D();
                        ((f1) iVar3.b).n.getClass();
                        String[] strArr = {String.valueOf(System.currentTimeMillis()), String.valueOf(a0Var2.a(null))};
                        int iDelete = sQLiteDatabaseD == null ? sQLiteDatabaseD.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseD, "trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", strArr);
                        if (iDelete > 0) {
                            iVar3.zzj().o.c("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
                        }
                    }
                }
                if (u3Var.f21666i.f21402i.f() == 0) {
                    com.google.android.exoplayer2.util.s sVar = u3Var.f21666i.f21402i;
                    ((com.google.android.gms.common.util.c) u3Var.zzb()).getClass();
                    sVar.g(System.currentTimeMillis());
                }
                u3Var.A();
                break;
            default:
                f1 f1Var3 = (f1) this.b;
                a4 a4Var = f1Var3.f21421l;
                f1.b(a4Var);
                a4Var.v();
                if (a4Var.C0() != 1) {
                    h0 h0Var = f1Var3.f21418i;
                    f1.d(h0Var);
                    h0Var.f21446j.b("registerTrigger called but app not eligible");
                } else {
                    x1 x1Var = f1Var3.p;
                    f1.c(x1Var);
                    e1 e1Var = new e1(3);
                    e1Var.b = x1Var;
                    new Thread(e1Var).start();
                }
                break;
        }
    }

    public /* synthetic */ r0(int i2) {
        this.f21598a = i2;
    }

    public r0(u3 u3Var, g gVar) {
        this.f21598a = 2;
        this.b = u3Var;
    }
}
