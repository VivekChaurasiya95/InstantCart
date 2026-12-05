package in.swiggy.android.food.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.view.VisibilityControlledShimmerFrameLayout;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public static final SparseIntArray P;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public final View H;
    public final View I;
    public final View J;
    public final View K;
    public final View L;
    public y M;
    public final VisibilityControlledShimmerFrameLayout N;
    public long O;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_containerr, 4);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_search_bar, 5);
        sparseIntArray.put(in.swiggy.android.food.d.linear_easy_access, 6);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view, 7);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view2, 8);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view3, 9);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view4, 10);
        sparseIntArray.put(in.swiggy.android.food.d.linear_easy_access2, 11);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view5, 12);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view6, 13);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view7, 14);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view8, 15);
        sparseIntArray.put(in.swiggy.android.food.d.linear_layout, 16);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view9, 17);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view10, 18);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view11, 19);
        sparseIntArray.put(in.swiggy.android.food.d.shimmer_facets_bg_view12, 20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 21, null, P);
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[7];
        View view4 = (View) objArrX[18];
        View view5 = (View) objArrX[19];
        View view6 = (View) objArrX[20];
        View view7 = (View) objArrX[8];
        View view8 = (View) objArrX[9];
        View view9 = (View) objArrX[10];
        View view10 = (View) objArrX[12];
        View view11 = (View) objArrX[13];
        View view12 = (View) objArrX[14];
        View view13 = (View) objArrX[15];
        View view14 = (View) objArrX[17];
        View view15 = (View) objArrX[1];
        View view16 = (View) objArrX[2];
        View view17 = (View) objArrX[5];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = view9;
        this.E = view10;
        this.F = view11;
        this.G = view12;
        this.H = view13;
        this.I = view14;
        this.J = view15;
        this.K = view16;
        this.L = view17;
        this.O = -1L;
        VisibilityControlledShimmerFrameLayout visibilityControlledShimmerFrameLayout = (VisibilityControlledShimmerFrameLayout) objArrX[0];
        this.N = visibilityControlledShimmerFrameLayout;
        visibilityControlledShimmerFrameLayout.setTag(null);
        view2.setTag(null);
        view15.setTag(null);
        view16.setTag(null);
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
                this.O |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.O |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.M = (y) obj;
        synchronized (this) {
            this.O |= 32;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        y yVar = this.M;
        boolean z6 = false;
        if ((127 & j2) != 0) {
            long j5 = j2 & 118;
            j4 = 256;
            if (j5 != 0) {
                ObservableBoolean observableBoolean = yVar != null ? yVar.I : null;
                R(1, observableBoolean);
                z3 = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 = z3 ? j2 | 4096 : j2 | 2048;
                }
                z2 = (j2 & 98) != 0 ? !z3 : false;
            } else {
                z2 = false;
                z3 = false;
            }
            long j6 = j2 & 105;
            if (j6 != 0) {
                ObservableBoolean observableBoolean2 = yVar != null ? yVar.S3 : null;
                j3 = 98;
                R(3, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j6 != 0) {
                    j2 = z ? j2 | 256 : j2 | 128;
                }
            } else {
                j3 = 98;
                z = false;
            }
        } else {
            j3 = 98;
            j4 = 256;
            z = false;
            z2 = false;
            z3 = false;
        }
        if ((j2 & j4) != 0) {
            ObservableField observableField = yVar != null ? yVar.K : null;
            R(0, observableField);
            z4 = !z.G(observableField != null ? (Boolean) observableField.e() : null);
        } else {
            z4 = false;
        }
        if ((j2 & 4096) != 0) {
            f0 f0Var = yVar != null ? yVar.f50974m : null;
            if (f0Var != null) {
                observableInt2 = f0Var.n;
                observableInt = (ObservableInt) f0Var.q.getF87262a();
            } else {
                observableInt = null;
                observableInt2 = null;
            }
            R(2, observableInt2);
            R(4, observableInt);
            i2 = (observableInt != null ? observableInt.b : 0) + (observableInt2 != null ? observableInt2.b : 0);
        } else {
            i2 = 0;
        }
        long j7 = j2 & 105;
        if (j7 != 0) {
            if (!z) {
                z4 = false;
            }
            if (j7 != 0) {
                j2 = z4 ? j2 | FileUtils.ONE_KB : j2 | 512;
            }
        } else {
            z4 = false;
        }
        long j8 = 118 & j2;
        if (j8 == 0 || !z3) {
            i2 = 0;
        }
        if ((j2 & FileUtils.ONE_KB) != 0) {
            z5 = !(yVar != null ? ((in.swiggy.android.discovery.datamanager.c) yVar.Y4()).t() : false);
        } else {
            z5 = false;
        }
        long j9 = j2 & 105;
        if (j9 != 0 && z4) {
            z6 = z5;
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.N, z6);
        }
        if (j8 != 0) {
            kotlin.jvm.internal.m.j0(this.N, i2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.facebook.appevents.c.z0(this.J, z2);
            com.facebook.appevents.c.z0(this.K, z2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 64L;
        }
        C();
    }
}
