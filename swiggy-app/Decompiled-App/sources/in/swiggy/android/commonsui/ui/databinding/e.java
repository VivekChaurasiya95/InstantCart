package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.SwiggyFontTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends z {
    public static final SparseIntArray F;
    public final SwiggyFontTextView A;
    public final SwiggyFontTextView B;
    public final LinearLayout C;
    public final ConstraintLayout D;
    public long E;
    public final RelativeLayout w;
    public final SwiggyFontTextView x;
    public final SwiggyFontTextView y;
    public final SwiggyFontTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.dialog_header_image, 1);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.dialog_title, 2);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.dialog_message, 3);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.positiveNegativeLayout, 4);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.dialog_negative_layout_text, 5);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.dialog_positive_layout_text, 6);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.neutralLayout, 7);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.dialog_neutral_layout_text, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, F);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        SwiggyFontTextView swiggyFontTextView = (SwiggyFontTextView) objArrX[3];
        SwiggyFontTextView swiggyFontTextView2 = (SwiggyFontTextView) objArrX[5];
        SwiggyFontTextView swiggyFontTextView3 = (SwiggyFontTextView) objArrX[8];
        SwiggyFontTextView swiggyFontTextView4 = (SwiggyFontTextView) objArrX[6];
        SwiggyFontTextView swiggyFontTextView5 = (SwiggyFontTextView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[4];
        this.w = relativeLayout;
        this.x = swiggyFontTextView;
        this.y = swiggyFontTextView2;
        this.z = swiggyFontTextView3;
        this.A = swiggyFontTextView4;
        this.B = swiggyFontTextView5;
        this.C = linearLayout;
        this.D = constraintLayout;
        this.E = -1L;
        relativeLayout.setTag(null);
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
            this.E = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 1L;
        }
        C();
    }
}
