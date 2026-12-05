package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.icon.DlsCkIcon;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsIcon w;
    public final DlsCkIcon x;
    public final DlsTextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.tooltip_icon, 1);
        sparseIntArray.put(in.swiggy.android.track.j.tooltip_text, 2);
        sparseIntArray.put(in.swiggy.android.track.j.clear_tooltip, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        DlsIcon dlsIcon = (DlsIcon) objArrX[3];
        DlsCkIcon dlsCkIcon = (DlsCkIcon) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = dlsIcon;
        this.x = dlsCkIcon;
        this.y = dlsTextView;
        this.z = -1L;
        linearLayout.setTag(null);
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
