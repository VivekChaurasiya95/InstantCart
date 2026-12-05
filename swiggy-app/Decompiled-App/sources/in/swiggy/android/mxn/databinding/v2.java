package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableArrayList;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class v2 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final LinearLayout A;
    public final DlsTextView B;
    public final AppCompatImageView C;
    public in.swiggy.android.mxn.feature.container.model.b D;
    public long E;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final DLSLottieAnimationView y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.tooltip_image, 2);
        sparseIntArray.put(in.swiggy.android.mxn.k.lottie, 3);
        sparseIntArray.put(in.swiggy.android.mxn.k.fallback_bg_image, 4);
        sparseIntArray.put(in.swiggy.android.mxn.k.fallback_image, 5);
        sparseIntArray.put(in.swiggy.android.mxn.k.title, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[3];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[2];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = dLSLottieAnimationView;
        this.z = recyclerView;
        this.A = linearLayout;
        this.B = dlsTextView;
        this.C = appCompatImageView3;
        this.E = -1L;
        recyclerView.setTag(null);
        linearLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.feature.container.model.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.container.model.b bVar) {
        this.D = bVar;
        synchronized (this) {
            this.E |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        HashMap map;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.mxn.feature.container.model.b bVar = this.D;
        long j3 = 7 & j2;
        ObservableArrayList observableArrayList = null;
        map = null;
        HashMap map2 = null;
        if (j3 != 0) {
            ObservableArrayList observableArrayList2 = bVar != null ? bVar.f58465i : null;
            T(0, observableArrayList2);
            if ((j2 & 6) != 0 && bVar != null) {
                map2 = bVar.u;
            }
            map = map2;
            observableArrayList = observableArrayList2;
        } else {
            map = null;
        }
        if (j3 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, observableArrayList);
        }
        if ((j2 & 6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, true, false, null, null, 0, 0, null, false, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 4L;
        }
        C();
    }
}
