package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class q5 extends p5 {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.onboarding_root, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.widgetSnapshot, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.close, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q5(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        super(gVar, view, (AppCompatImageView) objArrX[4], (DLSLottieAnimationView) objArrX[1], (View) objArrX[2], (ImageView) objArrX[3]);
        this.C = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        this.x.setTag(null);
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
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.viewmodels.x) obj);
        return true;
    }

    @Override // in.swiggy.android.commonapp.databinding.p5
    public final void Z(in.swiggy.android.discovery.viewmodels.x xVar) {
        this.A = xVar;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.discovery.viewmodels.x xVar = this.A;
        long j3 = j2 & 7;
        String str = null;
        if (j3 != 0) {
            ObservableField observableField = xVar != null ? xVar.f43321d : null;
            R(0, observableField);
            in.swiggy.android.mxn.feature.habitforming.c cVar = observableField != null ? (in.swiggy.android.mxn.feature.habitforming.c) observableField.e() : null;
            if (cVar != null) {
                str = cVar.f58892d;
            }
        }
        String str2 = str;
        if (j3 != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str2, 0, 1, null, "habit_formation_onboarding", null, null, null, null, null, Boolean.TRUE);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 4L;
        }
        C();
    }
}
