package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.CommonTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends z {
    public static final SparseIntArray C;
    public final CommonTextView A;
    public long B;
    public final View w;
    public final ImageView x;
    public final LinearLayout y;
    public final CommonTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_parent_view, 1);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_image, 2);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_title, 3);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_text, 4);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_action, 5);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.offset_view, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, C);
        View view2 = (View) objArrX[6];
        ImageView imageView = (ImageView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        CommonTextView commonTextView = (CommonTextView) objArrX[4];
        CommonTextView commonTextView2 = (CommonTextView) objArrX[3];
        this.w = view2;
        this.x = imageView;
        this.y = linearLayout;
        this.z = commonTextView;
        this.A = commonTextView2;
        this.B = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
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
            this.B = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 1L;
        }
        C();
    }
}
