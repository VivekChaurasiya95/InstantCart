package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final LinearLayout w;
    public in.swiggy.android.web.loader.b x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.search_progress_wheel, 1);
        sparseIntArray.put(in.swiggy.android.dash.h.all_out_of_stock_layout, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = linearLayout;
        this.y = -1L;
        linearLayout.setTag(null);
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
        Z((in.swiggy.android.web.loader.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.web.loader.b bVar) {
        this.x = bVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.web.loader.b bVar = this.x;
        long j3 = j2 & 7;
        boolean z2 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = bVar != null ? bVar.f68598a : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
        }
        if (j3 != 0) {
            com.google.android.gms.common.wrappers.b.e(this.w, z2);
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
