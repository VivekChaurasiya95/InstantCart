package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends z {
    public static final SparseIntArray B;
    public long A;
    public final IconTextView w;
    public final TextView x;
    public final DlsTextView y;
    public final IconTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.navigation_up_button, 1);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.trailing_button, 2);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.toolbar_title, 3);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.toolbar_subtitle, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, B);
        IconTextView iconTextView = (IconTextView) objArrX[1];
        TextView textView = (TextView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        IconTextView iconTextView2 = (IconTextView) objArrX[2];
        this.w = iconTextView;
        this.x = textView;
        this.y = dlsTextView;
        this.z = iconTextView2;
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
