package in.swiggy.android.searchresults.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.searchresults.j;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends z {
    public static final SparseIntArray I;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public in.swiggy.android.searchresults.shimmer.c F;
    public final ShimmerFrameLayout G;
    public long H;
    public final ShimmerFrameLayout w;
    public final ConstraintLayout x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(j.view1, 8);
        sparseIntArray.put(j.view2, 9);
        sparseIntArray.put(j.view3, 10);
        sparseIntArray.put(j.view4, 11);
        sparseIntArray.put(j.view5, 12);
        sparseIntArray.put(j.view5_2, 13);
        sparseIntArray.put(j.guideline_50, 14);
        sparseIntArray.put(j.view6, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 16, null, I);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view2 = (View) objArrX[8];
        View view3 = (View) objArrX[9];
        View view4 = (View) objArrX[10];
        View view5 = (View) objArrX[11];
        View view6 = (View) objArrX[12];
        View view7 = (View) objArrX[13];
        View view8 = (View) objArrX[15];
        this.w = shimmerFrameLayout;
        this.x = constraintLayout;
        this.y = view2;
        this.z = view3;
        this.A = view4;
        this.B = view5;
        this.C = view6;
        this.D = view7;
        this.E = view8;
        this.H = -1L;
        shimmerFrameLayout.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[3];
        this.G = shimmerFrameLayout2;
        shimmerFrameLayout2.setTag(null);
        ((LinearLayout) objArrX[4]).setTag(null);
        Object obj = objArrX[5];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj);
        }
        Object obj2 = objArrX[6];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj2);
        }
        Object obj3 = objArrX[7];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj3);
        }
        constraintLayout.setTag(null);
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
            this.H |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.searchresults.shimmer.c) obj;
        synchronized (this) {
            this.H |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean zG;
        int i2;
        boolean zBooleanValue;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.searchresults.shimmer.c cVar = this.F;
        long j3 = 7 & j2;
        boolean z = false;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || cVar == null) {
                zBooleanValue = false;
                i2 = 0;
            } else {
                zBooleanValue = ((Boolean) cVar.f64115d.getF87262a()).booleanValue();
                i2 = cVar.f64113a;
            }
            ObservableField observableField = cVar != null ? cVar.f64114c : null;
            R(0, observableField);
            zG = z.G(observableField != null ? (Boolean) observableField.e() : null);
            z = zBooleanValue;
        } else {
            zG = false;
            i2 = 0;
        }
        if ((j2 & 6) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.w, z);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.G, z);
            in.swiggy.android.mvvm.bindingadapters.b.A0(this.x, i2);
        }
        if (j3 != 0) {
            in.swiggy.android.instamart_widgets.di.b.e0(this.x, zG);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 4L;
        }
        C();
    }
}
