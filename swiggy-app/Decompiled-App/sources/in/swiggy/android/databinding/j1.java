package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final View x;
    public final DlsTextView y;
    public in.swiggy.android.searchresults.removefilter.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.line_divider, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        View view2 = (View) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = view2;
        this.y = dlsTextView2;
        this.A = -1L;
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
        dlsTextView2.setTag(null);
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
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.searchresults.removefilter.b) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        CharSequence charSequence;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.searchresults.removefilter.b bVar = this.z;
        long j3 = 7 & j2;
        CharSequence charSequence2 = null;
        if (j3 != 0) {
            ObservableField observableField = bVar != null ? bVar.f64103h : null;
            R(0, observableField);
            String str = observableField != null ? (String) observableField.e() : null;
            if ((j2 & 6) != 0 && bVar != null) {
                charSequence2 = bVar.f64102g;
            }
            charSequence = charSequence2;
            charSequence2 = str;
        } else {
            charSequence = null;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, charSequence2);
        }
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0(this.y, charSequence);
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
            this.A = 4L;
        }
        C();
    }
}
