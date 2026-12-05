package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonapp.databinding.x;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends z {
    public static final SparseIntArray D;
    public in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h A;
    public final ShimmerFrameLayout B;
    public long C;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_item1, 2);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_item2, 3);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_item3, 4);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_item4, 5);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_item5, 6);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_item6, 7);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_header_image, 8);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_header_title, 9);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_header_subtitle, 10);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.view_similar_shimmer_divider, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, null, D);
        View view2 = (View) objArrX[11];
        View view3 = (View) objArrX[8];
        View view4 = (View) objArrX[10];
        View view5 = (View) objArrX[9];
        Object obj = objArrX[2];
        if (obj != null) {
            x.c((View) obj);
        }
        Object obj2 = objArrX[3];
        if (obj2 != null) {
            x.c((View) obj2);
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
            x.c((View) obj3);
        }
        Object obj4 = objArrX[5];
        if (obj4 != null) {
            x.c((View) obj4);
        }
        Object obj5 = objArrX[6];
        if (obj5 != null) {
            x.c((View) obj5);
        }
        Object obj6 = objArrX[7];
        if (obj6 != null) {
            x.c((View) obj6);
        }
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.C = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.B = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        ((ConstraintLayout) objArrX[1]).setTag(null);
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
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar) {
        this.A = hVar;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.h hVar = this.A;
        long j3 = j2 & 7;
        boolean z = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = hVar != null ? hVar.T : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z = observableBoolean.b;
            }
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.B, z);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.B, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 4L;
        }
        C();
    }
}
