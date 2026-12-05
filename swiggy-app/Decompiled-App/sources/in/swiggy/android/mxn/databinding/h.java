package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final LinearLayout w;
    public final View x;
    public in.swiggy.android.mxn.grid.viewmodels.b y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.view1, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        View view2 = (View) objArrX[2];
        this.w = linearLayout;
        this.x = view2;
        this.z = -1L;
        linearLayout.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.mxn.grid.viewmodels.b) obj;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        int i2;
        Map map;
        in.swiggy.android.commonsui.view.decorations.d dVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.b bVar = this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || bVar == null) {
            str = null;
            i2 = 0;
            map = null;
            dVar = null;
        } else {
            str = bVar.f59517a;
            map = bVar.b;
            dVar = bVar.f59518c;
            i2 = 5;
        }
        if (j3 != 0) {
            in.swiggy.android.listingkit.e.h(this.w, str, map, i2, dVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 2L;
        }
        C();
    }
}
