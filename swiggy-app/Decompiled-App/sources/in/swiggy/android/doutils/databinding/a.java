package in.swiggy.android.doutils.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.appevents.c;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.doutils.j;
import in.swiggy.android.doutils.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray I;
    public final AppCompatImageView A;
    public final ShimmerFrameLayout B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DLSLottieAnimationView F;
    public final TextButton G;
    public long H;
    public final FrameLayout w;
    public final View x;
    public final AppCompatImageView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(j.parent_constraint_layout, 2);
        sparseIntArray.put(j.shimmer_container, 3);
        sparseIntArray.put(j.header_container, 4);
        sparseIntArray.put(j.tv_toolbar_dls_title, 5);
        sparseIntArray.put(j.subtitle_linear_layout, 6);
        sparseIntArray.put(j.subtitle_icon_iv, 7);
        sparseIntArray.put(j.tv_toolbar_subtitle, 8);
        sparseIntArray.put(j.tv_toolbar_description, 9);
        sparseIntArray.put(j.fav_lottie_container, 10);
        sparseIntArray.put(j.lottie_bg_view, 11);
        sparseIntArray.put(j.vertical_list_fav_icon, 12);
        sparseIntArray.put(j.share_iv, 13);
        sparseIntArray.put(j.view_menu_tv, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 15, null, I);
        FrameLayout frameLayout = (FrameLayout) objArrX[10];
        View view2 = (View) objArrX[11];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[13];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[12];
        TextButton textButton = (TextButton) objArrX[14];
        this.w = frameLayout;
        this.x = view2;
        this.y = appCompatImageView;
        this.z = constraintLayout;
        this.A = appCompatImageView2;
        this.B = shimmerFrameLayout;
        this.C = dlsTextView;
        this.D = dlsTextView2;
        this.E = dlsTextView3;
        this.F = dLSLottieAnimationView;
        this.G = textButton;
        this.H = -1L;
        appCompatImageView.setTag(null);
        frameLayout2.setTag(null);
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
            j2 = this.H;
            this.H = 0L;
        }
        if ((j2 & 1) != 0) {
            AppCompatImageView appCompatImageView = this.y;
            c.W(appCompatImageView, appCompatImageView.getResources().getString(m.home_back_button_content_description), this.y.getResources().getString(m.accessibility_role_button), null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 1L;
        }
        C();
    }
}
