package in.swiggy.dls.common_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends d {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.fake_view, 1);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.gradientOverlay, 2);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.radial_recycler_view, 3);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.filter_icon_container, 4);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.filter_icon, 5);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.badge_count, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 7, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        View view2 = (View) objArrX[1];
        ToggleCrossView toggleCrossView = (ToggleCrossView) objArrX[5];
        super(gVar, view, dlsTextView, view2, toggleCrossView, (View) objArrX[2], (RecyclerView) objArrX[3]);
        this.C = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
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
            this.C = 0L;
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
            this.C = 1L;
        }
        C();
    }
}
