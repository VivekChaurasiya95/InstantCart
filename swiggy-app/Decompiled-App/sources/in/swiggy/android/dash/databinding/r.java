package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final RecyclerView w;
    public in.swiggy.android.dash.photosdetailbottomsheet.b x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.title, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = recyclerView;
        this.y = -1L;
        recyclerView.setTag(null);
        constraintLayout.setTag(null);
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
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.dash.photosdetailbottomsheet.b) obj;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.photosdetailbottomsheet.b bVar = this.x;
        long j3 = 4 & j2;
        ObservableArrayList observableArrayList = null;
        HashMap mapA = j3 != 0 ? in.swiggy.android.dash.binding.c.a() : null;
        long j4 = j2 & 7;
        if (j4 != 0) {
            observableArrayList = bVar != null ? bVar.f40934a : null;
            T(0, observableArrayList);
        }
        if (j3 != 0) {
            androidx.camera.core.impl.utils.executor.i.W(this.w, mapA);
            androidx.camera.core.impl.utils.executor.i.d0(this.w, false);
        }
        if (j4 != 0) {
            androidx.camera.core.impl.utils.executor.i.b0(this.w, observableArrayList);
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
            this.y = 4L;
        }
        C();
    }
}
