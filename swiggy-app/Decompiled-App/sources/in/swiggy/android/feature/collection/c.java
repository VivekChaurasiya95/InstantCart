package in.swiggy.android.feature.collection;

import androidx.lifecycle.ViewModelKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.base.g {
    public dagger.a D;
    public dagger.a E;
    public u1 F;
    public u1 G;
    public boolean H;
    public boolean I;

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        super.P3();
        if (this.I && a4().getBoolean("fire_launch_api_after_order_placed", false) && this.H) {
            this.H = false;
            q4();
            p4();
        }
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void Q3() {
        this.H = true;
        u1 u1Var = this.F;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.G;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    public final void p4() {
        u1 u1Var = this.G;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.G = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().getDefault(), null, new CollectionActivityViewModel$initOverlayApiLogs$1(this, null), 2);
    }

    public final void q4() {
        u1 u1Var = this.F;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).T()) {
            this.F = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new CollectionActivityViewModel$initOverlaysApiPolling$1(this, null), 2);
        }
    }

    public final void r4() {
        this.I = true;
    }
}
