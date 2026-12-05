package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableBoolean;
import java.util.List;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49374a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ j0(k0 k0Var, int i2) {
        this.f49374a = i2;
        this.b = k0Var;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        in.swiggy.android.menu.componentviewmodel.pop.c cVarP4;
        ObservableBoolean observableBoolean;
        int i3 = this.f49374a;
        k0 k0Var = this.b;
        switch (i3) {
            case 0:
                u1 u1Var = k0Var.T1;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                if (k0Var.k2.b && (cVarP4 = k0Var.C().p4()) != null && (observableBoolean = cVarP4.C) != null && observableBoolean.b) {
                    k0Var.T1 = kotlinx.coroutines.n.w(k0Var.C1, null, null, new LandingViewCartViewModel$updateDelayedNudgeVisibility$1(k0Var, null), 3);
                } else {
                    k0Var.V1.f(false);
                }
                break;
            default:
                if (!k0Var.Z) {
                    k0Var.V((List) k0Var.T.getValue(), false);
                }
                break;
        }
    }
}
