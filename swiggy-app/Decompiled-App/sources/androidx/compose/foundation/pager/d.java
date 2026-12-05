package androidx.compose.foundation.pager;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4353a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ d(f0 f0Var, int i2) {
        this.f4353a = i2;
        this.b = f0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iD;
        int i2 = this.f4353a;
        f0 f0Var = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(f0Var.n());
            case 1:
                return Integer.valueOf(f0Var.n());
            case 2:
                return Integer.valueOf(f0Var.f4377k.a() ? ((s2) f0Var.r).i() : f0Var.f4370d.d());
            case 3:
                g1 g1Var = f0Var.q;
                boolean zA = f0Var.f4377k.a();
                androidx.camera.view.c cVar = f0Var.f4370d;
                if (!zA) {
                    iD = cVar.d();
                } else if (((s2) g1Var).i() != -1) {
                    iD = ((s2) g1Var).i();
                } else {
                    float fAbs = Math.abs(f0Var.k());
                    androidx.compose.ui.unit.d dVar = f0Var.n;
                    j0 j0Var = k0.f4397a;
                    if (fAbs >= Math.abs(Math.min(dVar.v0(56.0f), f0Var.o() / 2.0f) / f0Var.o())) {
                        boolean zL = f0Var.l();
                        int i3 = f0Var.f4371e;
                        iD = zL ? i3 + 1 : i3;
                    } else {
                        iD = cVar.d();
                    }
                }
                return Integer.valueOf(f0Var.j(iD));
            case 4:
                return Integer.valueOf(f0Var.n());
            case 5:
                return Integer.valueOf(f0Var.f4370d.d());
            case 6:
                return Integer.valueOf(f0Var.q());
            case 7:
                return Boolean.valueOf(f0Var.f4377k.a());
            case 8:
                return Integer.valueOf(f0Var.q());
            case 9:
                return Integer.valueOf(f0Var.q());
            default:
                return Integer.valueOf(f0Var.q());
        }
    }
}
