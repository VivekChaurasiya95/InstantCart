package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTextInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 extends c1 {
    public static final SparseIntArray E;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.item_container, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, E);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        View view2 = (View) objArrX[3];
        super(gVar, view, dlsTextView, view2, (ConstraintLayout) objArrX[0], (DlsTextView) objArrX[2]);
        this.D = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (174 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (225 != i2) {
            return false;
        }
        a0((in.swiggy.android.fragments.outletTiming.d) obj);
        return true;
    }

    @Override // in.swiggy.android.databinding.c1
    public final void Z(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.D |= 1;
        }
        c(174);
        C();
    }

    @Override // in.swiggy.android.databinding.c1
    public final void a0(in.swiggy.android.fragments.outletTiming.d dVar) {
        this.A = dVar;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        TextColor textColor;
        String str;
        TextColor textColor2;
        OutletTextInfo outletTextInfo;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        Boolean bool = this.B;
        in.swiggy.android.fragments.outletTiming.d dVar = this.A;
        long j3 = 5 & j2;
        long j4 = j2 & 6;
        String str2 = null;
        if (j4 != 0) {
            if (dVar != null) {
                textColor = dVar.b;
                outletTextInfo = dVar.f51439a;
                textColor2 = dVar.f51440c;
            } else {
                textColor = null;
                outletTextInfo = null;
                textColor2 = null;
            }
            if (outletTextInfo != null) {
                str2 = outletTextInfo.f81600a;
                str = outletTextInfo.b;
            } else {
                str = null;
            }
        } else {
            textColor = null;
            str = null;
            textColor2 = null;
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
            this.w.setTextColor(textColor);
            com.bumptech.glide.d.y0(this.z, str);
            this.z.setTextColor(textColor2);
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.e(this.x, bool);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 4L;
        }
        C();
    }
}
