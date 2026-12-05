package in.swiggy.android.nux.loginsignup;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60651a;
    public final /* synthetic */ e0 b;

    public /* synthetic */ d0(e0 e0Var, int i2) {
        this.f60651a = i2;
        this.b = e0Var;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        String str;
        int i3 = this.f60651a;
        e0 e0Var = this.b;
        nVar.getClass();
        switch (i3) {
            case 0:
                boolean zB = e0Var.Y1.b(e0Var.Y.b);
                e0Var.g1.f(zB);
                if (zB) {
                    e0Var.A1.f(false);
                }
                e0Var.V1.f(e0.r4(e0Var));
                break;
            case 1:
                ObservableBoolean observableBoolean = e0Var.C1;
                ObservableField observableField = e0Var.Z;
                if (e0Var.v4() && (str = (String) observableField.b) != null && str.length() == 0) {
                    observableBoolean.f(false);
                } else {
                    boolean zB2 = e0Var.Z1.b(observableField.b);
                    e0Var.p1.f(zB2);
                    if (zB2) {
                        observableBoolean.f(false);
                    }
                }
                e0Var.V1.f(e0.r4(e0Var));
                break;
            case 2:
                boolean zB3 = e0Var.a2.b(e0Var.c0.b);
                e0Var.x1.f(zB3);
                if (zB3) {
                    e0Var.T1.f(false);
                }
                e0Var.V1.f(e0.r4(e0Var));
                break;
            case 3:
                boolean zB4 = e0Var.b2.b(e0Var.p0.b);
                e0Var.y1.f(zB4);
                if (zB4) {
                    e0Var.U1.f(false);
                }
                e0Var.V1.f(e0.r4(e0Var));
                break;
            default:
                String str2 = (String) e0Var.A0.b;
                if (str2 != null) {
                    ((in.swiggy.android.commons.utils.contextservice.b) e0Var.V3()).M(e0.class, str2);
                }
                break;
        }
    }
}
