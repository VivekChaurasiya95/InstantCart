package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 extends m0 {
    public static final SparseIntArray Q;
    public long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_card_container, 1);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_card, 2);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_image, 3);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_main_text, 4);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_sub_text, 5);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_buttons_container, 6);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_secondary_button, 7);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_primary_button, 8);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_footer, 9);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_footer_loader_slot, 10);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_footer_loader, 11);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_footer_text, 12);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_bottom_spacer, 13);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_pill_container, 14);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_overlay_image, 15);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_pill_content, 16);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_pill_text, 17);
        sparseIntArray.put(in.swiggy.android.track.j.critical_comms_pill_countdown, 18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 19, null, Q);
        super(gVar, view, (Space) objArrX[13], (LinearLayout) objArrX[6], (CardContainer) objArrX[2], (ConstraintLayout) objArrX[1], (LinearLayout) objArrX[9], (DlsCkProgressWheel) objArrX[11], (FrameLayout) objArrX[10], (DlsTextView) objArrX[12], (ImageView) objArrX[3], (DlsTextView) objArrX[4], (ImageView) objArrX[15], (FrameLayout) objArrX[14], (LinearLayout) objArrX[16], (DlsTextView) objArrX[18], (DlsTextView) objArrX[17], (ComposeView) objArrX[8], (ComposeView) objArrX[7], (DlsTextView) objArrX[5]);
        this.P = -1L;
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
            this.P = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.P != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.P = 1L;
        }
        C();
    }
}
