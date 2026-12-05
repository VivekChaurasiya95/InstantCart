package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsTextView w;
    public final View x;
    public in.swiggy.android.menu.header.j y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.divider, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        View view2 = (View) objArrX[2];
        this.w = dlsTextView;
        this.x = view2;
        this.z = -1L;
        dlsTextView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
        Z((in.swiggy.android.menu.header.j) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.j jVar) {
        this.y = jVar;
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
        in.swiggy.android.menu.header.j jVar = this.y;
        long j3 = j2 & 7;
        String str = null;
        if (j3 != 0) {
            ObservableField observableField = jVar != null ? jVar.E : null;
            R(0, observableField);
            if (observableField != null) {
                str = (String) observableField.e();
            }
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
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
