package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class z6 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public in.swiggy.android.feature.collection.viewmodel.d w;
    public final ShimmerFrameLayout x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item1, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item2, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item3, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item4, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item5, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item6, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item7, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item8, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        Object obj = objArrX[3];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj);
        }
        Object obj2 = objArrX[4];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj2);
        }
        Object obj3 = objArrX[5];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj3);
        }
        Object obj4 = objArrX[6];
        if (obj4 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj4);
        }
        Object obj5 = objArrX[7];
        if (obj5 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj5);
        }
        Object obj6 = objArrX[8];
        if (obj6 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj6);
        }
        Object obj7 = objArrX[9];
        if (obj7 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj7);
        }
        Object obj8 = objArrX[10];
        if (obj8 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj8);
        }
        this.y = -1L;
        ((ScrollView) objArrX[0]).setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.x = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        constraintLayout.setTag(null);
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
        this.w = (in.swiggy.android.feature.collection.viewmodel.d) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.collection.viewmodel.d dVar = this.w;
        long j3 = j2 & 3;
        boolean zBooleanValue = (j3 == 0 || dVar == null) ? false : ((Boolean) dVar.f48266h.getF87262a()).booleanValue();
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.x, zBooleanValue);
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
