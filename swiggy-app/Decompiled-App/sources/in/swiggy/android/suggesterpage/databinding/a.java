package in.swiggy.android.suggesterpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray z;
    public final View w;
    public final FrameLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.suggester_frame_layout, 1);
        sparseIntArray.put(in.swiggy.android.suggesterpage.b.dummy_navigation_bar, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, z);
        View view2 = (View) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        this.w = view2;
        this.x = frameLayout;
        this.y = -1L;
        frameLayout2.setTag(null);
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
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.y = 0L;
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
