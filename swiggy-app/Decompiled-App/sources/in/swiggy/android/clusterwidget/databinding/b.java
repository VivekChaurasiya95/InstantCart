package in.swiggy.android.clusterwidget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.clusterwidget.p;
import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends z {
    public static final SparseIntArray B;
    public long A;
    public final ShimmerFrameLayout w;
    public final View x;
    public ObservableBoolean y;
    public ObservableInt z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(p.imClusterView1, 2);
        sparseIntArray.put(p.imClusterView2, 3);
        sparseIntArray.put(p.imClusterView3, 4);
        sparseIntArray.put(p.imClusterView4, 5);
        sparseIntArray.put(p.topImShimmer, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, B);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        Object obj = objArrX[2];
        if (obj != null) {
            a.a((View) obj);
        }
        Object obj2 = objArrX[3];
        if (obj2 != null) {
            a.a((View) obj2);
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
            a.a((View) obj3);
        }
        Object obj4 = objArrX[5];
        if (obj4 != null) {
            a.a((View) obj4);
        }
        View view2 = (View) objArrX[6];
        this.w = shimmerFrameLayout;
        this.x = view2;
        this.A = -1L;
        shimmerFrameLayout.setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (96 == i2) {
            Z((ObservableBoolean) obj);
            return true;
        }
        if (124 != i2) {
            return false;
        }
        a0((ObservableInt) obj);
        return true;
    }

    public final void Z(ObservableBoolean observableBoolean) {
        R(0, observableBoolean);
        this.y = observableBoolean;
        synchronized (this) {
            this.A |= 1;
        }
        c(96);
        C();
    }

    public final void a0(ObservableInt observableInt) {
        R(1, observableInt);
        this.z = observableInt;
        synchronized (this) {
            this.A |= 2;
        }
        c(124);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        boolean z;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        ObservableBoolean observableBoolean = this.y;
        ObservableInt observableInt = this.z;
        int i3 = 0;
        boolean z2 = ((j2 & 5) == 0 || observableBoolean == null) ? false : observableBoolean.b;
        long j3 = j2 & 6;
        if (j3 != 0) {
            i2 = observableInt != null ? observableInt.b : 0;
            z = i2 > 0;
            if (j3 != 0) {
                j2 |= z ? 16L : 8L;
            }
        } else {
            i2 = 0;
            z = false;
        }
        long j4 = 6 & j2;
        if (j4 != 0) {
            if (!z) {
                i2 = -2;
            }
            i3 = i2;
        }
        if ((j2 & 5) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            n.I(this.w, observableBoolean);
        }
        if (j4 != 0) {
            m.c0(i3, this.w);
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
