package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dish.pdp.views.RxBasicInfoRowView;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final View w;
    public final RxBasicInfoRowView x;
    public Restaurant y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.aip_row_divider, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        View view2 = (View) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        RxBasicInfoRowView rxBasicInfoRowView = (RxBasicInfoRowView) objArrX[1];
        this.w = view2;
        this.x = rxBasicInfoRowView;
        this.z = -1L;
        linearLayout.setTag(null);
        rxBasicInfoRowView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (158 != i2) {
            return false;
        }
        this.y = (Restaurant) obj;
        synchronized (this) {
            this.z |= 1;
        }
        c(158);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        Restaurant restaurant = this.y;
        if ((j2 & 3) != 0) {
            this.x.setDataModel(restaurant);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 2L;
        }
        C();
    }
}
