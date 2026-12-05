package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.z;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends g {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.player_view, 1);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.overlayLayout, 2);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.image_view, 3);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.controlsLayout, 4);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.emptyOverlayLayout, 5);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.bottom_control_layout, 6);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.mute_view, 7);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.unmute_view, 8);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.position_text, 9);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.timebar_progress, 10);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.duration_text, 11);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.fullscreen_button, 12);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.pause_video_view, 13);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.play_video_view, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 15, null, L);
        super(gVar, view, (LinearLayout) objArrX[6], (FrameLayout) objArrX[4], (DlsTextView) objArrX[11], (FrameLayout) objArrX[5], (FrameLayout) objArrX[12], (ImageView) objArrX[3], (FrameLayout) objArrX[7], (FrameLayout) objArrX[2], (ImageView) objArrX[13], (ImageView) objArrX[14], (StyledPlayerView) objArrX[1], (DlsTextView) objArrX[9], (DefaultTimeBar) objArrX[10], (FrameLayout) objArrX[8]);
        this.K = -1L;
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
            this.K = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 1L;
        }
        C();
    }
}
