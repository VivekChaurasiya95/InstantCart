package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class w6 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public Boolean w;
    public final ScrollView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item1, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item2, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item3, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item4, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item5, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item6, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        Object obj = objArrX[2];
        if (obj != null) {
            x.b((View) obj);
        }
        Object obj2 = objArrX[3];
        if (obj2 != null) {
            x.b((View) obj2);
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
            x.b((View) obj3);
        }
        Object obj4 = objArrX[5];
        if (obj4 != null) {
            x.b((View) obj4);
        }
        Object obj5 = objArrX[6];
        if (obj5 != null) {
            x.b((View) obj5);
        }
        Object obj6 = objArrX[7];
        if (obj6 != null) {
            x.b((View) obj6);
        }
        this.y = -1L;
        ScrollView scrollView = (ScrollView) objArrX[0];
        this.x = scrollView;
        scrollView.setTag(null);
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
        if (223 != i2) {
            return false;
        }
        this.w = (Boolean) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(223);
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
        Boolean bool = this.w;
        if ((j2 & 3) != 0) {
            kotlin.jvm.internal.m.e(this.x, bool);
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
