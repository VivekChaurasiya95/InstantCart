package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final View A;
    public in.swiggy.android.mxn.instamart.grid.viewModel.marker.b B;
    public long C;
    public final View w;
    public final RecyclerView x;
    public final View y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.divider, 4);
        sparseIntArray.put(in.swiggy.android.mxn.k.bottomGradient, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        View view2 = (View) objArrX[5];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        View view3 = (View) objArrX[4];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[1];
        View view4 = (View) objArrX[2];
        this.w = view2;
        this.x = recyclerView;
        this.y = view3;
        this.z = recyclerView2;
        this.A = view4;
        this.C = -1L;
        recyclerView.setTag(null);
        recyclerView2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        view4.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.mxn.instamart.grid.viewModel.marker.b) obj;
        synchronized (this) {
            this.C |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int i2;
        ArrayList arrayList;
        HashMap map;
        int iIntValue;
        HashMap map2;
        androidx.databinding.q qVar;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.marker.b bVar = this.B;
        int i3 = 0;
        androidx.databinding.q qVar2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || bVar == null) {
                iIntValue = 0;
                map2 = null;
                arrayList = null;
            } else {
                arrayList = bVar.f59832e;
                iIntValue = ((Number) bVar.o.getF87262a()).intValue();
                map2 = (HashMap) bVar.f59837j.getF87262a();
            }
            if ((j2 & 13) != j3) {
                j4 = 14;
                qVar = bVar != null ? bVar.f59834g : null;
                T(0, qVar);
            } else {
                j4 = 14;
                qVar = null;
            }
            if ((j2 & j4) != j3) {
                ObservableInt observableInt = bVar != null ? bVar.f59835h : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
            map = map2;
            qVar2 = qVar;
            i2 = i3;
            i3 = iIntValue;
        } else {
            j3 = 0;
            j4 = 14;
            i2 = 0;
            arrayList = null;
            map = null;
        }
        if ((j2 & 13) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, qVar2);
        }
        if ((j2 & 12) != j3) {
            kotlin.jvm.internal.m.c0(i3, this.x);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, arrayList);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((8 & j2) != j3) {
            com.facebook.appevents.c.n0(this.x, true);
        }
        if ((j2 & j4) != j3) {
            View view = this.A;
            int i4 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            view.getClass();
            if (i2 == 0) {
                return;
            }
            view.animate().translationX(i2).setDuration(200L).start();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 8L;
        }
        C();
    }
}
