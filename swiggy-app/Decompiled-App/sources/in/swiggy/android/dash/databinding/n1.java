package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final IconTextView A;
    public in.swiggy.android.dash.orderdetails.viewmodels.r B;
    public long C;
    public final TextView w;
    public final TextView x;
    public final DlsTextView y;
    public final TextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.order_summary_layout, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        TextView textView = (TextView) objArrX[3];
        TextView textView2 = (TextView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        TextView textView3 = (TextView) objArrX[2];
        IconTextView iconTextView = (IconTextView) objArrX[1];
        this.w = textView;
        this.x = textView2;
        this.y = dlsTextView;
        this.z = textView3;
        this.A = iconTextView;
        this.C = -1L;
        textView.setTag(null);
        textView2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
        textView3.setTag(null);
        iconTextView.setTag(null);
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
        this.B = (in.swiggy.android.dash.orderdetails.viewmodels.r) obj;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        String str2;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.r rVar = this.B;
        long j3 = j2 & 3;
        String str3 = null;
        boolean z3 = false;
        if (j3 != 0) {
            if (rVar != null) {
                int i6 = rVar.f40908a;
                boolean z4 = rVar.f40912f;
                String str4 = rVar.f40910d;
                i5 = rVar.b;
                str2 = rVar.f40909c;
                str = rVar.f40911e;
                i4 = i6;
                str3 = str4;
                z2 = z4;
            } else {
                str = null;
                str2 = null;
                i4 = 0;
                z2 = false;
                i5 = 0;
            }
            int length = str3 != null ? str3.length() : 0;
            int length2 = str != null ? str.length() : 0;
            boolean z5 = length > 0;
            int i7 = i4;
            z = length2 > 0;
            z3 = z5;
            i3 = i5;
            i2 = i7;
        } else {
            str = null;
            str2 = null;
            z = false;
            z2 = false;
            i2 = 0;
            i3 = 0;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
            com.google.android.gms.common.wrappers.b.e(this.w, z3);
            com.google.android.gms.common.wrappers.b.e(this.x, z);
            com.bumptech.glide.d.y0(this.x, str);
            com.google.android.gms.common.wrappers.b.e(this.y, z2);
            com.bumptech.glide.d.y0(this.z, str2);
            this.A.setTextColor(i2);
            this.A.setFontIcon(i3);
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
            this.C = 2L;
        }
        C();
    }
}
