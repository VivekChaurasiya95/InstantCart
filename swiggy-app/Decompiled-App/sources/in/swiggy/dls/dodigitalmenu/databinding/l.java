package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends z {
    public static final SparseIntArray z;
    public final ShimmerFrameLayout w;
    public in.swiggy.android.dodigitalmenu.viewmodel.l x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.shimmer_guideline, 2);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.categories_shimmer_container, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, z);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.w = shimmerFrameLayout;
        this.y = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
        shimmerFrameLayout.setTag(null);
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
        Z((in.swiggy.android.dodigitalmenu.viewmodel.l) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodigitalmenu.viewmodel.l lVar) {
        this.x = lVar;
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
        in.swiggy.android.dodigitalmenu.viewmodel.l lVar = this.x;
        long j3 = j2 & 7;
        boolean z2 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = lVar != null ? lVar.f46440h : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
        }
        if (j3 != 0) {
            in.swiggy.android.dodigitalmenu.bindings.d.c(this.w, Boolean.valueOf(z2));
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
