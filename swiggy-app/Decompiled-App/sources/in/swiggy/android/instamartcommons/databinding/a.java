package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.databinding.z;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray A;
    public final ComposeView w;
    public final DLSLottieAnimationView x;
    public in.swiggy.android.instamartcommons.blockingloader.c y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.lottie_view, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, A);
        ComposeView composeView = (ComposeView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        this.w = composeView;
        this.x = dLSLottieAnimationView;
        this.z = -1L;
        composeView.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.instamartcommons.blockingloader.c) obj;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.instamartcommons.blockingloader.c cVar = this.y;
        long j3 = j2 & 3;
        in.swiggy.android.composer.dls.a aVar = (j3 == 0 || cVar == null) ? null : (in.swiggy.android.composer.dls.a) cVar.f55061f.getF87262a();
        if (j3 != 0) {
            ComposeView composeView = this.w;
            composeView.getClass();
            if (aVar != null) {
                composeView.setViewCompositionStrategy(n2.f8101a);
                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.imshoppinglist.a(aVar, 1), true, 1733786905));
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 2L;
        }
        C();
    }
}
