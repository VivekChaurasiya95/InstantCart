package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class t2 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public in.swiggy.android.mxn.feature.stackedwidget.cta.a x;
    public in.swiggy.android.widget.commons.cardheader.b y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.chevron_right_1, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.A = -1L;
        dlsTextView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.z = linearLayout;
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
        if (225 == i2) {
            a0((in.swiggy.android.mxn.feature.stackedwidget.cta.a) obj);
            return true;
        }
        if (3 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.commons.cardheader.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.b bVar) {
        this.y = bVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(3);
        C();
    }

    public final void a0(in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar) {
        this.x = aVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar = this.x;
        in.swiggy.android.widget.commons.cardheader.b bVar = this.y;
        long j3 = 5 & j2;
        String str = null;
        in.swiggy.android.mxn.bindingadapters.x xVar = (j3 == 0 || aVar == null) ? null : aVar.J;
        long j4 = j2 & 6;
        if (j4 != 0 && bVar != null) {
            str = bVar.s;
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.z, xVar);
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
