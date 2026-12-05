package in.swiggy.android.imOverlay.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public static final SparseIntArray E;
    public final View A;
    public boolean B;
    public in.swiggy.android.imOverlay.multivariant.viewmodel.g C;
    public long D;
    public final ConstraintLayout w;
    public final ShimmerFrameLayout x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view_item1, 2);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view_item2, 3);
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view_item3, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[3];
        View view4 = (View) objArrX[4];
        this.w = constraintLayout;
        this.x = shimmerFrameLayout;
        this.y = view2;
        this.z = view3;
        this.A = view4;
        this.D = -1L;
        constraintLayout.setTag(null);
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
        if (225 == i2) {
            this.C = (in.swiggy.android.imOverlay.multivariant.viewmodel.g) obj;
            synchronized (this) {
                this.D |= 1;
            }
            c(225);
            C();
            return true;
        }
        if (96 != i2) {
            return false;
        }
        this.B = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.D |= 2;
        }
        c(96);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.imOverlay.multivariant.viewmodel.g gVar = this.C;
        boolean z = this.B;
        long j3 = 5 & j2;
        boolean zBooleanValue = (j3 == 0 || gVar == null) ? false : ((Boolean) gVar.b.getF87262a()).booleanValue();
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.x, zBooleanValue);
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
            this.D = 4L;
        }
        C();
    }
}
