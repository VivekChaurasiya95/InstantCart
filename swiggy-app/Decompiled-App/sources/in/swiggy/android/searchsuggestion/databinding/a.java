package in.swiggy.android.searchsuggestion.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.searchsuggestion.j;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray z;
    public in.swiggy.android.searchsuggestion.d w;
    public final ShimmerFrameLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(j.image, 1);
        sparseIntArray.put(j.title, 2);
        sparseIntArray.put(j.endImage, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, z);
        this.y = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.x = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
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
        this.w = (in.swiggy.android.searchsuggestion.d) obj;
        synchronized (this) {
            this.y |= 1;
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
        in.swiggy.android.searchsuggestion.d dVar = this.w;
        long j3 = j2 & 3;
        boolean z2 = (j3 == 0 || dVar == null) ? false : dVar.f64176a;
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.x, z2);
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
            this.y = 2L;
        }
        C();
    }
}
