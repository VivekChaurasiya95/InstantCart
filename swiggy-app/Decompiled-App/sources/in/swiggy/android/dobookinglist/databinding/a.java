package in.swiggy.android.dobookinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray A;
    public final FrameLayout w;
    public final View x;
    public final FrameLayout y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dobookinglist.b.fragment_holder, 1);
        sparseIntArray.put(in.swiggy.android.dobookinglist.b.nav_bar_scrim, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, A);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        View view2 = (View) objArrX[2];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        this.w = frameLayout;
        this.x = view2;
        this.y = frameLayout2;
        this.z = -1L;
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
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.z = 0L;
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
            this.z = 1L;
        }
        C();
    }
}
