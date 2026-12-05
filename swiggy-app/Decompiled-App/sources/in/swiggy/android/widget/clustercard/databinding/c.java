package in.swiggy.android.widget.clustercard.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.widget.clustercard.r;
import in.swiggy.android.widget.clustercard.x;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final SparseIntArray F;
    public final View A;
    public final View B;
    public r C;
    public final ShimmerFrameLayout D;
    public long E;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(x.top_header, 1);
        sparseIntArray.put(x.bottom_header, 2);
        sparseIntArray.put(x.c1, 3);
        sparseIntArray.put(x.c2, 4);
        sparseIntArray.put(x.c3, 5);
        sparseIntArray.put(x.c4, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, F);
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[3];
        View view4 = (View) objArrX[4];
        View view5 = (View) objArrX[5];
        View view6 = (View) objArrX[6];
        View view7 = (View) objArrX[1];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.E = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.D = shimmerFrameLayout;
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
        this.C = (r) obj;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        boolean z;
        int i3;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        r rVar = this.C;
        long j3 = j2 & 3;
        if (j3 == 0 || rVar == null) {
            i2 = 0;
            z = false;
            i3 = 0;
        } else {
            i2 = rVar.b;
            z = rVar.f69485c;
            i3 = rVar.f69484a;
        }
        if (j3 != 0) {
            m.c0(i3, this.D);
            m.k0(i2, this.D);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.D, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 2L;
        }
        C();
    }
}
