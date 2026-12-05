package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsTextView w;
    public in.swiggy.android.dash.orderdetails.refund.e x;
    public final DlsTextView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.revised_date_text, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = dlsTextView;
        this.z = -1L;
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.y = dlsTextView2;
        dlsTextView2.setTag(null);
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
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
        Z((in.swiggy.android.dash.orderdetails.refund.e) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dash.orderdetails.refund.e eVar) {
        this.x = eVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        String str2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.dash.orderdetails.refund.e eVar = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || eVar == null) {
            str = null;
            str2 = null;
        } else {
            str = eVar.f40866l;
            str2 = eVar.f40859e;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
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
            this.z = 2L;
        }
        C();
    }
}
