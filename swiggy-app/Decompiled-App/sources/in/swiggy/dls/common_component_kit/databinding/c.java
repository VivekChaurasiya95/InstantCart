package in.swiggy.dls.common_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.ui.NudgeV2BackgroundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final SparseIntArray Q;
    public final DLSLottieAnimationView A;
    public final AppCompatImageView B;
    public final DLSLottieAnimationView C;
    public final AppCompatImageView D;
    public final AppCompatImageView E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final LinearLayout H;
    public final LinearLayout I;
    public final FrameLayout J;
    public final MaterialCardView K;
    public final DlsTextView L;
    public final ConstraintLayout M;
    public final View N;
    public final View O;
    public long P;
    public final NudgeV2BackgroundImageView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.page_container, 1);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.top_shadow, 2);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.nudgeContainer, 3);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.background_image, 4);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.nudge_box, 5);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_icon_start, 6);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_icon_start_lottie, 7);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_text_container, 8);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_text, 9);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_description, 10);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_icon_end, 11);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_icon_end_lottie, 12);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.separator_view, 13);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_sub_icon_start, 14);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_sub_text, 15);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.info_sub_icon_end, 16);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.nudge_cta, 17);
        sparseIntArray.put(in.swiggy.dls.common_component_kit.d.chevron, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 19, null, Q);
        NudgeV2BackgroundImageView nudgeV2BackgroundImageView = (NudgeV2BackgroundImageView) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[18];
        DlsTextView dlsTextView = (DlsTextView) objArrX[10];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[11];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[12];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[6];
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[7];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[16];
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrX[14];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[15];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        LinearLayout linearLayout = (LinearLayout) objArrX[8];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[3];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[17];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view2 = (View) objArrX[13];
        View view3 = (View) objArrX[2];
        this.w = nudgeV2BackgroundImageView;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.z = appCompatImageView2;
        this.A = dLSLottieAnimationView;
        this.B = appCompatImageView3;
        this.C = dLSLottieAnimationView2;
        this.D = appCompatImageView4;
        this.E = appCompatImageView5;
        this.F = dlsTextView2;
        this.G = dlsTextView3;
        this.H = linearLayout;
        this.I = linearLayout2;
        this.J = frameLayout;
        this.K = materialCardView;
        this.L = dlsTextView4;
        this.M = constraintLayout;
        this.N = view2;
        this.O = view3;
        this.P = -1L;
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
