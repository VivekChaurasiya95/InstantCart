package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final View A;
    public in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a B;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g C;
    public long D;
    public final AppCompatImageView w;
    public final ConstraintLayout x;
    public final DlsCkProgressWheel y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.title_layout, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, E);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsCkProgressWheel dlsCkProgressWheel = (DlsCkProgressWheel) objArrX[3];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        View view2 = (View) objArrX[1];
        this.w = appCompatImageView;
        this.x = constraintLayout;
        this.y = dlsCkProgressWheel;
        this.z = recyclerView;
        this.A = view2;
        this.D = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
        dlsCkProgressWheel.setTag(null);
        recyclerView.setTag(null);
        view2.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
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
            this.D |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a) obj;
        synchronized (this) {
            this.D |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        int i2;
        boolean z2;
        ObservableArrayList observableArrayList;
        ObservableArrayList observableArrayList2;
        boolean z3;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a aVar = this.B;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = aVar != null ? aVar.f56631i : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 24) == 0 || aVar == null) {
                gVar = null;
            } else {
                gVar = this.C;
                if (gVar == null) {
                    gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(12);
                    this.C = gVar;
                }
                gVar.b = aVar;
            }
            if ((j2 & 26) != 0) {
                observableArrayList2 = aVar != null ? aVar.f56630h : null;
                T(1, observableArrayList2);
                z3 = !(observableArrayList2 != null ? observableArrayList2.isEmpty() : false);
            } else {
                observableArrayList2 = null;
                z3 = false;
            }
            if ((j2 & 28) != 0) {
                ObservableInt observableInt = aVar != null ? aVar.f56632j : null;
                j3 = 28;
                R(2, observableInt);
                if (observableInt != null) {
                    observableArrayList = observableArrayList2;
                    i2 = observableInt.b;
                    z = z3;
                }
            } else {
                j3 = 28;
            }
            observableArrayList = observableArrayList2;
            z = z3;
            i2 = 0;
        } else {
            j3 = 28;
            z = false;
            gVar = null;
            i2 = 0;
            z2 = false;
            observableArrayList = null;
        }
        long j4 = j2 & 16;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.menupage.viewprovider.a.f56966a.getF87262a() : null;
        if ((24 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, gVar);
            com.facebook.appevents.c.o0(this.A, gVar);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.Q(this.x, true);
            com.facebook.appevents.c.n0(this.z, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 25) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j2 & 26) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, observableArrayList);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d0(this.A, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 16L;
        }
        C();
    }
}
