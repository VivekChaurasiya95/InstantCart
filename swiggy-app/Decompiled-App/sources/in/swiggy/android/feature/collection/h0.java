package in.swiggy.android.feature.collection;

import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends in.swiggy.android.viewutils.k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableFloat f48056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f48057f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k0 k0Var) {
        super(102, 102);
        this.f48057f = k0Var;
        this.f48056e = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // in.swiggy.android.viewutils.k
    public final void c(int i2) {
        k0 k0Var = this.f48057f;
        k0Var.b6 = false;
        if (i2 == 0 && k0Var.l3 && !k0Var.Y4) {
            k0Var.U2.f(8);
            if (!k0Var.g6.b) {
                k0Var.R7(true);
            }
            k0Var.O2.f(8);
            k0Var.M5.f(8);
        }
    }

    @Override // in.swiggy.android.viewutils.k
    public final void e(int i2) {
        k0 k0Var = this.f48057f;
        if (k0Var.l3) {
            if (i2 == 0 && !k0Var.a6 && !k0Var.Y4) {
                k0Var.b6 = true;
                return;
            }
            if (i2 != 0) {
                k0Var.b6 = false;
            }
            ObservableInt observableInt = k0Var.U2;
            if (observableInt.b != 0) {
                observableInt.f(0);
                if (k0Var.g6.b) {
                    return;
                }
                k0Var.R7(false);
            }
        }
    }

    @Override // in.swiggy.android.viewutils.k
    public final void f(int i2) {
        ObservableFloat observableFloat = this.f48056e;
        observableFloat.f(i2 + observableFloat.b);
    }

    @Override // in.swiggy.android.viewutils.k
    public final void a(int i2) {
    }
}
