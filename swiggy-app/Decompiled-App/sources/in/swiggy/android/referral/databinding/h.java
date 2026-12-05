package in.swiggy.android.referral.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.icon.DlsIcon;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public static final SparseIntArray H;
    public final DlsIcon A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final ConstraintLayout F;
    public long G;
    public final ShimmerFrameLayout w;
    public final ShimmerFrameLayout x;
    public final ShimmerFrameLayout y;
    public final ShimmerFrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerTopBar, 1);
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerBackButton, 2);
        sparseIntArray.put(in.swiggy.android.referral.e.referralShimmerNavTitleFrame, 3);
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerNavTitle, 4);
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerTopBarSpacer, 5);
        sparseIntArray.put(in.swiggy.android.referral.e.referralShimmerHeaderFrame, 6);
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerHeader, 7);
        sparseIntArray.put(in.swiggy.android.referral.e.referralShimmerSubheaderFrame, 8);
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerSubheader, 9);
        sparseIntArray.put(in.swiggy.android.referral.e.referralShimmerBoxFrame, 10);
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerBox, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, null, H);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[10];
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[6];
        ShimmerFrameLayout shimmerFrameLayout3 = (ShimmerFrameLayout) objArrX[3];
        ShimmerFrameLayout shimmerFrameLayout4 = (ShimmerFrameLayout) objArrX[8];
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        View view2 = (View) objArrX[11];
        View view3 = (View) objArrX[7];
        View view4 = (View) objArrX[4];
        View view5 = (View) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.w = shimmerFrameLayout;
        this.x = shimmerFrameLayout2;
        this.y = shimmerFrameLayout3;
        this.z = shimmerFrameLayout4;
        this.A = dlsIcon;
        this.B = view2;
        this.C = view3;
        this.D = view4;
        this.E = view5;
        this.F = constraintLayout;
        this.G = -1L;
        ((ScrollView) objArrX[0]).setTag(null);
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
            this.G = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 1L;
        }
        C();
    }
}
