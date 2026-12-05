package in.swiggy.android.searchresults.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.z;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.searchresults.j;
import in.swiggy.android.searchresults.p0;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyRecyclerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends z {
    public static final SparseIntArray C;
    public c1 A;
    public long B;
    public final SwiggyImageView w;
    public final View x;
    public final SwiggyRecyclerView y;
    public in.swiggy.android.searchresults.categories.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(j.title, 3);
        sparseIntArray.put(j.divider, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        View view2 = (View) objArrX[4];
        SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) objArrX[2];
        this.w = swiggyImageView;
        this.x = view2;
        this.y = swiggyRecyclerView;
        this.B = -1L;
        constraintLayout.setTag(null);
        swiggyImageView.setTag(null);
        swiggyRecyclerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.searchresults.categories.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.searchresults.categories.a aVar) {
        this.z = aVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableArrayList observableArrayList;
        c1 c1Var;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.searchresults.categories.a aVar = this.z;
        long j3 = 7 & j2;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || aVar == null) {
                c1Var = null;
            } else {
                c1Var = this.A;
                if (c1Var == null) {
                    c1Var = new c1(25);
                    this.A = c1Var;
                }
                c1Var.b = aVar;
            }
            observableArrayList = aVar != null ? aVar.f63968j : null;
            T(0, observableArrayList);
        } else {
            observableArrayList = null;
            c1Var = null;
        }
        long j4 = 4 & j2;
        HashMap map = j4 != 0 ? (HashMap) p0.f64093a.getF87262a() : null;
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.w, c1Var);
        }
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, observableArrayList);
        }
        if (j4 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, true, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 4L;
        }
        C();
    }
}
