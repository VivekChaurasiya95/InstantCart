package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final RecyclerView w;
    public final View x;
    public final View y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.features_recycler_view, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.scroll_bar_background, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.scroll_bar, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        View view2 = (View) objArrX[4];
        View view3 = (View) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = recyclerView;
        this.x = view2;
        this.y = view3;
        this.z = dlsTextView;
        this.A = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 1L;
        }
        C();
    }
}
