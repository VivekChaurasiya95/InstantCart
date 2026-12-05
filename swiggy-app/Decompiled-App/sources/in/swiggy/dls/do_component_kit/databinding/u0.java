package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsTextView w;
    public final DlsTextView x;
    public final RecyclerView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_title_container, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_title, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_title_chevron, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_description, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = recyclerView;
        this.z = -1L;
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
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.z = 0L;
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
            this.z = 1L;
        }
        C();
    }
}
