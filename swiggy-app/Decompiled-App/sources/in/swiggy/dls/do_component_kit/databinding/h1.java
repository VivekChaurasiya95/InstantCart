package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.nudgecallout.ui.NudgeCallOutView;

/* JADX INFO: loaded from: classes8.dex */
public final class h1 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final LinearLayout A;
    public final FrameLayout B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final View E;
    public long F;
    public final NormalButton w;
    public final NudgeCallOutView x;
    public final LinearLayout y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.top_shadow, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.nudge_container, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.nudge_call_out, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.parent_linear_layout, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.price_info, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.sub_title, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, G);
        NormalButton normalButton = (NormalButton) objArrX[1];
        NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[5];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[6];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        View view2 = (View) objArrX[2];
        this.w = normalButton;
        this.x = nudgeCallOutView;
        this.y = linearLayout;
        this.z = linearLayout2;
        this.A = linearLayout3;
        this.B = frameLayout;
        this.C = dlsTextView;
        this.D = dlsTextView2;
        this.E = view2;
        this.F = -1L;
        normalButton.setTag(null);
        frameLayout.setTag(null);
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
        long j2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        if ((j2 & 1) != 0) {
            this.w.setButtonType(ButtonType.Positive);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 1L;
        }
        C();
    }
}
