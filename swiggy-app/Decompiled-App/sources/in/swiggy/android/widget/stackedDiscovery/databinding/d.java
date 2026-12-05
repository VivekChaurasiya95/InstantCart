package in.swiggy.android.widget.stackedDiscovery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends z {
    public static final SparseIntArray z;
    public in.swiggy.android.widget.stackedDiscovery.viewmodels.e w;
    public final ShimmerFrameLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.stackedDiscovery.b.items_shimmer, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, z);
        Object obj = objArrX[1];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj);
        }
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
        this.w = (in.swiggy.android.widget.stackedDiscovery.viewmodels.e) obj;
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
        in.swiggy.android.widget.stackedDiscovery.viewmodels.e eVar = this.w;
        long j3 = j2 & 3;
        boolean z2 = (j3 == 0 || eVar == null) ? false : eVar.f78627a;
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
