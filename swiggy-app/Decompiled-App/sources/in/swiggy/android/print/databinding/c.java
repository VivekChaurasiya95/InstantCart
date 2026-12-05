package in.swiggy.android.print.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.b0;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.feature.print.viewmodels.p;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.print.s;
import in.swiggy.android.print.t;
import java.util.HashMap;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final CoordinatorLayout A;
    public in.swiggy.android.feature.print.viewmodels.z B;
    public final ConstraintLayout C;
    public c1 D;
    public long E;
    public final ComposeView w;
    public final AppCompatImageView x;
    public final g y;
    public final SwiggyCommonRecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        F = zVar;
        zVar.Q(4, new String[]{"print_cart_crouton_layout"}, new int[]{6}, new int[]{t.print_cart_crouton_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(s.print_app_bar_layout, 7);
        sparseIntArray.put(s.heading, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, F, G);
        ComposeView composeView = (ComposeView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        g gVar2 = (g) objArrX[6];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[5];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        this.w = composeView;
        this.x = appCompatImageView;
        this.y = gVar2;
        this.z = swiggyCommonRecyclerView;
        this.A = coordinatorLayout;
        this.E = -1L;
        composeView.setTag(null);
        appCompatImageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        ((ConstraintLayout) objArrX[4]).setTag(null);
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        coordinatorLayout.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.feature.print.viewmodels.z) obj;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        q0 q0Var;
        p pVar;
        c1 c1Var;
        q qVar;
        in.swiggy.android.commonsui.ui.binding.a aVar;
        q0 q0VarT3;
        q qVar2;
        p pVarU3;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.feature.print.viewmodels.z zVar = this.B;
        long j4 = 32 & j2;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.feature.print.g.b.getF87262a() : null;
        if ((59 & j2) != 0) {
            if ((j2 & 49) != 0) {
                q0VarT3 = zVar != null ? zVar.T3() : null;
                b0.a(this, 0, q0VarT3);
                if (q0VarT3 != null) {
                }
            } else {
                q0VarT3 = null;
            }
            if ((j2 & 50) != 0) {
                qVar2 = zVar != null ? zVar.r : null;
                T(1, qVar2);
            } else {
                qVar2 = null;
            }
            if ((j2 & 48) == 0 || zVar == null) {
                j3 = 56;
                c1Var = null;
                pVarU3 = null;
            } else {
                pVarU3 = zVar.U3();
                j3 = 56;
                c1Var = this.D;
                if (c1Var == null) {
                    c1Var = new c1(15);
                    this.D = c1Var;
                }
                c1Var.b = zVar;
            }
            if ((j2 & j3) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = zVar != null ? zVar.s : null;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            qVar = qVar2;
            q0Var = q0VarT3;
            pVar = pVarU3;
        } else {
            j3 = 56;
            z = false;
            q0Var = null;
            pVar = null;
            c1Var = null;
            qVar = null;
        }
        if ((j2 & 49) != 0) {
            com.facebook.appevents.ml.g.O(this.w, q0Var);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.o0(this.x, c1Var);
            this.y.Z(pVar);
        }
        if (j4 != 0) {
            u.h(this.C, true, false, false);
            com.facebook.appevents.c.A0(this.z, map);
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.z;
            swiggyCommonRecyclerView.getClass();
            swiggyCommonRecyclerView.setLayoutManager(new LinearLayoutManager(swiggyCommonRecyclerView.getContext(), 1, false));
            u.g(this.A, false, true);
        }
        if ((j2 & 50) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = this.z;
            swiggyCommonRecyclerView2.getClass();
            qVar.getClass();
            if (swiggyCommonRecyclerView2.getAdapter() != null && (aVar = (in.swiggy.android.commonsui.ui.binding.a) swiggyCommonRecyclerView2.getAdapter()) != null) {
                aVar.x(qVar);
            }
            swiggyCommonRecyclerView2.setTag(-201, qVar);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 32L;
        }
        this.y.t();
        C();
    }
}
