package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.viewpager.widget.ViewPager;
import in.swiggy.android.commonsui.view.storyView.progress.StoriesProgressView;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends k {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.storiesViewPager, 1);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.storiesProgressView, 2);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.lottie_name, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 4, null, C);
        super(gVar, view, (ConstraintLayout) objArrX[0], (DLSLottieAnimationView) objArrX[3], (StoriesProgressView) objArrX[2], (ViewPager) objArrX[1]);
        this.B = -1L;
        this.w.setTag(null);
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
