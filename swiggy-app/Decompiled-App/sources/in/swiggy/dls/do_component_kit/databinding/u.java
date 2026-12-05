package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends androidx.databinding.z {
    public static final SparseIntArray y;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.primary_icon, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.tv_offer_text_icon, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.tvoffer_text, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.line_seperator, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.primary_text, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 6, null, y);
        View view = viewArr[0];
        View view2 = (View) objArrY[4];
        super(0, view, gVar);
        this.w = view2;
        this.x = -1L;
        ((LinearLayout) objArrY[0]).setTag(null);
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
        synchronized (this) {
            this.x = 0L;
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
