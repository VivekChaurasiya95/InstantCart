package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class j6 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final RecyclerView w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public in.swiggy.android.feature.search.presearchquery.j z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.recent_searches_icon, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = recyclerView;
        this.x = dlsTextView;
        this.y = constraintLayout;
        this.A = -1L;
        recyclerView.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.feature.search.presearchquery.j) obj;
        synchronized (this) {
            this.A |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d4  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int iIntValue;
        boolean z3;
        in.swiggy.android.mxn.bindingadapters.e0 e0Var;
        String str;
        androidx.databinding.q qVar;
        in.swiggy.android.mxn.bindingadapters.e0 e0Var2;
        boolean z4;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.feature.search.presearchquery.j jVar = this.z;
        long j5 = 97 & j2;
        HashMap mapB = j5 != 0 ? in.swiggy.android.commonapp.a.b() : null;
        long j6 = 100;
        if ((127 & j2) != 0) {
            if (j5 == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = jVar != null ? jVar.v : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 96) == 0 || jVar == null) {
                j3 = 112;
                z2 = false;
                str = null;
                e0Var2 = null;
            } else {
                str = jVar.S;
                j3 = 112;
                e0Var2 = (in.swiggy.android.mxn.bindingadapters.e0) jVar.T.getF87262a();
                z2 = in.swiggy.android.menu.header.s.w(jVar.f50482m) && !jVar.B;
            }
            if ((j2 & 98) != 0) {
                j4 = 104;
                if (jVar != null) {
                    observableBoolean = jVar.P;
                    iIntValue = ((Number) jVar.x.getF87262a()).intValue();
                } else {
                    iIntValue = 0;
                    observableBoolean = null;
                }
                R(1, observableBoolean);
                z4 = observableBoolean != null ? observableBoolean.b : false;
            } else {
                j4 = 104;
                z4 = false;
                iIntValue = 0;
            }
            if ((j2 & 100) != 0) {
                qVar = jVar != null ? jVar.s : null;
                T(2, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j4) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean2 = jVar != null ? jVar.r : null;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & j3) == 0) {
                in.swiggy.android.mxn.bindingadapters.e0 e0Var3 = e0Var2;
                z = z4;
                e0Var = e0Var3;
                i2 = 0;
            } else {
                ObservableInt observableInt2 = jVar != null ? jVar.Q : null;
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                    in.swiggy.android.mxn.bindingadapters.e0 e0Var4 = e0Var2;
                    z = z4;
                    e0Var = e0Var4;
                } else {
                    in.swiggy.android.mxn.bindingadapters.e0 e0Var5 = e0Var2;
                    z = z4;
                    e0Var = e0Var5;
                    i2 = 0;
                }
            }
        } else {
            j6 = 100;
            j3 = 112;
            j4 = 104;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            iIntValue = 0;
            z3 = false;
            e0Var = null;
            str = null;
            qVar = null;
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.e0(this.w, i2);
        }
        if ((j2 & 96) != 0) {
            _COROUTINE.a.E(this.w, e0Var);
            com.bumptech.glide.d.y0(this.x, str);
            ConstraintLayout constraintLayout = this.y;
            constraintLayout.getClass();
            if (z2) {
                constraintLayout.setBackgroundColor(0);
            }
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, qVar);
        }
        if (j5 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.J0(this.w, mapB, i3, false);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.m0(this.y, z3);
        }
        if ((j2 & 98) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.L(this.y, z, Integer.valueOf(iIntValue));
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
            this.A = 64L;
        }
        C();
    }
}
