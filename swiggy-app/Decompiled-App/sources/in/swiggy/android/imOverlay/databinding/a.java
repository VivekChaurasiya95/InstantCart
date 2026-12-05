package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.z;
import in.swiggy.dls.im.componentkit.items.AutoScrollRecyclerView;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray B;
    public long A;
    public final ImageButton w;
    public final AutoScrollRecyclerView x;
    public final AutoScrollRecyclerView y;
    public final CoordinatorLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.full_screen_preview_recycler_view, 1);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.full_screen_thumbnail_recycler_view, 2);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.close_icon, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        ImageButton imageButton = (ImageButton) objArrX[3];
        AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) objArrX[1];
        AutoScrollRecyclerView autoScrollRecyclerView2 = (AutoScrollRecyclerView) objArrX[2];
        this.w = imageButton;
        this.x = autoScrollRecyclerView;
        this.y = autoScrollRecyclerView2;
        this.A = -1L;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        this.z = coordinatorLayout;
        coordinatorLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        if ((j2 & 1) != 0) {
            u.h(this.z, true, true, false);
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
            this.A = 1L;
        }
        C();
    }
}
