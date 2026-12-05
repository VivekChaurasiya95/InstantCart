package in.swiggy.android.dash.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public in.swiggy.android.dash.timeline.list.viewModel.component.t w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.end_guide, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        this.z = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.x = constraintLayout;
        constraintLayout.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.y = dlsTextView;
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.w = (in.swiggy.android.dash.timeline.list.viewModel.component.t) obj;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        SpannableString spannableString;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.t tVar = this.w;
        int iF = 0;
        SpannableString spannableString2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                spannableString = null;
            } else {
                ObservableField observableField = tVar != null ? tVar.f41109c : null;
                R(0, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.e();
                } else {
                    spannableString = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = tVar != null ? tVar.f41110d : null;
                R(1, observableField2);
                iF = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            }
            spannableString2 = spannableString;
        }
        if ((j2 & 14) != 0) {
            kotlin.jvm.internal.m.Y(this.x, iF);
        }
        if ((j2 & 13) != 0) {
            com.bumptech.glide.d.y0(this.y, spannableString2);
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
            this.z = 8L;
        }
        C();
    }
}
