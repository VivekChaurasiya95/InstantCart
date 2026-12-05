package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes8.dex */
public final class n1 extends androidx.databinding.z {
    public static final SparseIntArray y;
    public final MaterialButton w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.buy_deal_error_image, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.error_header, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.error_description, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n1(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 5, null, y);
        View view = viewArr[0];
        LinearLayout linearLayout = (LinearLayout) objArrY[0];
        MaterialButton materialButton = (MaterialButton) objArrY[1];
        super(0, view, gVar);
        this.w = materialButton;
        this.x = -1L;
        linearLayout.setTag(null);
        materialButton.setTag(null);
        L(viewArr);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        long j3 = j2 & 1;
        int i2 = j3 != 0 ? in.swiggy.android.dls.f.textAppearanceButton3 : 0;
        if (j3 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.w, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 1L;
        }
        C();
    }
}
