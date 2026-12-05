package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final LinearLayout A;
    public final NudgeCallOutView B;
    public final DlsStrikethroughTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public long F;
    public final DlsTextView w;
    public final CardContainer x;
    public final NormalButton y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.nudge_call_out, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.info_container, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.title, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.strike_through_text, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.subtitle, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.description, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.booking_text, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, G);
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        CardContainer cardContainer = (CardContainer) objArrX[0];
        NormalButton normalButton = (NormalButton) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) objArrX[2];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[4];
        this.w = dlsTextView;
        this.x = cardContainer;
        this.y = normalButton;
        this.z = dlsTextView2;
        this.A = linearLayout;
        this.B = nudgeCallOutView;
        this.C = dlsStrikethroughTextView;
        this.D = dlsTextView3;
        this.E = dlsTextView4;
        this.F = -1L;
        cardContainer.setTag(null);
        normalButton.setTag(null);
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
            this.y.setButtonSize(NormalButtonSize.Small);
            this.y.setButtonType(ButtonType.Primary);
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
