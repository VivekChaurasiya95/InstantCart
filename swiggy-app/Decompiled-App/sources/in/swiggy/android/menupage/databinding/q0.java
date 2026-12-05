package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final View w;
    public final DlsTextView x;
    public in.swiggy.android.menupage.viewmodel.z y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.divider, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        View view2 = (View) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = view2;
        this.x = dlsTextView;
        this.z = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menupage.viewmodel.z) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menupage.viewmodel.z zVar) {
        this.y = zVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.menupage.viewmodel.z zVar = this.y;
        long j3 = j2 & 7;
        CharSequence charSequence = null;
        if (j3 != 0) {
            ObservableField observableField = zVar != null ? zVar.o : null;
            R(0, observableField);
            if (observableField != null) {
                charSequence = (CharSequence) observableField.e();
            }
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.x, charSequence);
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
            this.z = 4L;
        }
        C();
    }
}
