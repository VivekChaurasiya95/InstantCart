package in.swiggy.dls.dodigitalmenu.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.mxn.bindingadapters.w;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends z {
    public final SwiggyCommonRecyclerView w;
    public e0 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[1];
        this.w = swiggyCommonRecyclerView;
        this.y = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((e0) obj);
        return true;
    }

    public final void Z(e0 e0Var) {
        this.x = e0Var;
        synchronized (this) {
            this.y |= 8;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        androidx.databinding.q qVar;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        HashMap map;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        e0 e0Var = this.x;
        boolean z2 = false;
        HashMap map2 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                if (e0Var != null) {
                    fVar = e0Var.j2;
                    observableBoolean = e0Var.M;
                } else {
                    observableBoolean = null;
                    fVar = null;
                }
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
            } else {
                j3 = 0;
                z = false;
                fVar = null;
            }
            if ((j2 & 26) != j3) {
                ObservableBoolean observableBoolean2 = e0Var != null ? e0Var.q2 : null;
                j4 = 24;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
            } else {
                j4 = 24;
            }
            if ((j2 & 28) != j3) {
                qVar = e0Var != null ? e0Var.K : null;
                T(2, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j4) != j3 && e0Var != null) {
                map2 = (HashMap) e0Var.j3.getF87262a();
            }
            map = map2;
        } else {
            j3 = 0;
            j4 = 24;
            z = false;
            qVar = null;
            fVar = null;
            map = null;
        }
        if ((j2 & 26) != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((j2 & 28) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if ((j2 & 25) != j3) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.w, z);
            w.u(this.w, fVar, z);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.w, map, true, false, null, null, 0, 0, null, false, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 16L;
        }
        C();
    }
}
