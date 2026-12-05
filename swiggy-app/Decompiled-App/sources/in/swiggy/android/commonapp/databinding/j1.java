package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class j1 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final ShimmerFrameLayout A;
    public final ShimmerFrameLayout B;
    public final LinearLayout C;
    public final ShimmerFrameLayout D;
    public final FrameLayout E;
    public Boolean F;
    public long G;
    public final LinearLayout w;
    public final ShimmerFrameLayout x;
    public final ShimmerFrameLayout y;
    public final ShimmerFrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.linear_shimmer_container, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.disc_shimmer_item_7, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, H);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[2];
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[3];
        ShimmerFrameLayout shimmerFrameLayout3 = (ShimmerFrameLayout) objArrX[4];
        ShimmerFrameLayout shimmerFrameLayout4 = (ShimmerFrameLayout) objArrX[6];
        ShimmerFrameLayout shimmerFrameLayout5 = (ShimmerFrameLayout) objArrX[5];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[7];
        ShimmerFrameLayout shimmerFrameLayout6 = (ShimmerFrameLayout) objArrX[8];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = linearLayout;
        this.x = shimmerFrameLayout;
        this.y = shimmerFrameLayout2;
        this.z = shimmerFrameLayout3;
        this.A = shimmerFrameLayout4;
        this.B = shimmerFrameLayout5;
        this.C = linearLayout2;
        this.D = shimmerFrameLayout6;
        this.E = frameLayout;
        this.G = -1L;
        linearLayout.setTag(null);
        shimmerFrameLayout.setTag(null);
        shimmerFrameLayout2.setTag(null);
        shimmerFrameLayout3.setTag(null);
        shimmerFrameLayout4.setTag(null);
        shimmerFrameLayout5.setTag(null);
        linearLayout2.setTag(null);
        shimmerFrameLayout6.setTag(null);
        frameLayout.setTag(null);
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
            return true;
        }
        if (223 != i2) {
            return false;
        }
        this.F = (Boolean) obj;
        synchronized (this) {
            this.G |= 2;
        }
        c(223);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        Boolean bool = this.F;
        long j3 = 6 & j2;
        boolean zG = j3 != 0 ? androidx.databinding.z.G(bool) : false;
        if ((j2 & 4) != 0) {
            LinearLayout linearLayout = this.w;
            _COROUTINE.a.D(linearLayout, linearLayout.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp), androidx.databinding.z.n(this.w, in.swiggy.android.commonapp.e.dark_shimmer_variant));
            ShimmerFrameLayout shimmerFrameLayout = this.x;
            _COROUTINE.a.D(shimmerFrameLayout, shimmerFrameLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp), androidx.databinding.z.n(this.x, in.swiggy.android.commonapp.e.dark_shimmer_variant2));
            LinearLayout linearLayout2 = this.C;
            _COROUTINE.a.H(linearLayout2, linearLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp), androidx.databinding.z.n(this.C, in.swiggy.android.commonapp.e.dark_shimmer_variant));
            ShimmerFrameLayout shimmerFrameLayout2 = this.D;
            _COROUTINE.a.H(shimmerFrameLayout2, shimmerFrameLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp), androidx.databinding.z.n(this.D, in.swiggy.android.commonapp.e.dark_shimmer_variant2));
        }
        if (j3 != 0) {
            com.facebook.appevents.c.s0(this.x, zG);
            com.facebook.appevents.c.s0(this.y, zG);
            com.facebook.appevents.c.s0(this.z, zG);
            com.facebook.appevents.c.s0(this.A, zG);
            com.facebook.appevents.c.s0(this.B, zG);
            com.facebook.appevents.c.s0(this.D, zG);
            kotlin.jvm.internal.m.e(this.E, bool);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 4L;
        }
        C();
    }
}
