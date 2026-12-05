package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class h3 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final View w;
    public final RecyclerView x;
    public final LinearLayout y;
    public in.swiggy.android.feature.collection.n0 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shadow, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, B);
        View view2 = (View) objArrX[2];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = view2;
        this.x = recyclerView;
        this.y = linearLayout;
        this.A = -1L;
        recyclerView.setTag(null);
        linearLayout.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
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
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.collection.n0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.collection.n0 n0Var) {
        this.z = n0Var;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        androidx.databinding.q qVar;
        in.swiggy.android.listingkit.c cVar;
        boolean z2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.feature.collection.n0 n0Var = this.z;
        boolean z3 = false;
        if ((31 & j2) != 0) {
            cVar = ((j2 & 24) == 0 || n0Var == null) ? null : n0Var.r;
            if ((j2 & 25) != 0) {
                qVar = n0Var != null ? n0Var.f48088m : null;
                T(0, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & 26) != j3) {
                ObservableBoolean observableBoolean2 = n0Var != null ? n0Var.s : null;
                j4 = 28;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
                if ((j2 & j4) != j3) {
                    if (n0Var != null) {
                        observableBoolean = n0Var.f48080e;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    }
                }
                z = z3;
                z3 = z2;
            } else {
                j4 = 28;
            }
            z2 = false;
            if ((j2 & j4) != j3) {
                if (n0Var != null) {
                    observableBoolean = n0Var.f48080e;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                }
            }
            z = z3;
            z3 = z2;
        } else {
            j3 = 0;
            j4 = 28;
            z = false;
            qVar = null;
            cVar = null;
        }
        long j5 = 16 & j2;
        HashMap map = j5 != j3 ? (HashMap) in.swiggy.android.searchcommons.m.f63498a.getF87262a() : null;
        if ((j2 & 24) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.x, cVar);
        }
        if (j5 != j3) {
            in.swiggy.android.g.a(this.x);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 25) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar);
        }
        if ((j2 & 26) != j3) {
            in.swiggy.android.commonsui.bindingadapters.g.q0(this.x, z3);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.y, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 16L;
        }
        C();
    }
}
