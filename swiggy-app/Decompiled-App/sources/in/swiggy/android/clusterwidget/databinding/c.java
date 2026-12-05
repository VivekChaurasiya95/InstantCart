package in.swiggy.android.clusterwidget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.clusterwidget.p;
import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends z {
    public static final SparseIntArray B;
    public long A;
    public final ShimmerFrameLayout w;
    public final View x;
    public Integer y;
    public ObservableBoolean z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(p.view0, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, B);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        this.w = shimmerFrameLayout;
        this.x = view2;
        this.A = -1L;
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
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (166 == i2) {
            Z((Integer) obj);
            return true;
        }
        if (179 != i2) {
            return false;
        }
        a0((ObservableBoolean) obj);
        return true;
    }

    public final void Z(Integer num) {
        this.y = num;
        synchronized (this) {
            this.A |= 2;
        }
        c(166);
        C();
    }

    public final void a0(ObservableBoolean observableBoolean) {
        R(0, observableBoolean);
        this.z = observableBoolean;
        synchronized (this) {
            this.A |= 1;
        }
        c(179);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        Integer num = this.y;
        ObservableBoolean observableBoolean = this.z;
        long j3 = j2 & 6;
        int iIntValue = 0;
        if (j3 != 0) {
            z = num != null;
            if (j3 != 0) {
                j2 |= z ? 16L : 8L;
            }
        } else {
            z = false;
        }
        long j4 = 5 & j2;
        long j5 = j2 & 6;
        if (j5 != 0) {
            iIntValue = z ? num.intValue() : -2;
        }
        if (j5 != 0) {
            m.c0(iIntValue, this.w);
        }
        if (j4 != 0) {
            n.I(this.w, observableBoolean);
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
            this.A = 4L;
        }
        C();
    }
}
