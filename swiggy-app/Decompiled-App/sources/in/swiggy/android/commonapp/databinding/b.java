package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final FrameLayout w;
    public final AppCompatImageView x;
    public final View y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.frame, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.botdOnboardingImage, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        View view2 = (View) objArrX[1];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[3];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[0];
        this.w = frameLayout;
        this.x = appCompatImageView;
        this.y = view2;
        this.z = frameLayout2;
        this.A = -1L;
        frameLayout.setTag(null);
        view2.setTag(null);
        frameLayout3.setTag(null);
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
            j2 = this.A;
            this.A = 0L;
        }
        if ((j2 & 1) != 0) {
            kotlin.jvm.internal.u.f(this.w, false, true);
            com.bumptech.glide.d.v0(this.y);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 1L;
        }
        C();
    }
}
