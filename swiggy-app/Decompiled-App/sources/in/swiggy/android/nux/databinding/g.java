package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.nux.onboarding.a A;
    public final ConstraintLayout B;
    public long C;
    public final View w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.flag_code_container, 3);
        sparseIntArray.put(in.swiggy.android.nux.f.separator, 4);
        sparseIntArray.put(in.swiggy.android.nux.f.bottom_separator, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        View view2 = (View) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        View view3 = (View) objArrX[4];
        this.w = view2;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = view3;
        this.C = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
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
        this.A = (in.swiggy.android.nux.onboarding.a) obj;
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
        in.swiggy.android.feature.bottombar.c cVar;
        String str;
        in.swiggy.android.nux.onboarding.d dVar;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.nux.onboarding.a aVar = this.A;
        long j3 = j2 & 3;
        String str2 = null;
        if (j3 != 0) {
            if (aVar != null) {
                cVar = aVar.f60870e;
                dVar = aVar.f60867a;
                str = aVar.f60869d;
            } else {
                cVar = null;
                dVar = null;
                str = null;
            }
            if (dVar != null) {
                str2 = dVar.b;
            }
        } else {
            cVar = null;
            str = null;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
            com.bumptech.glide.d.y0(this.y, str);
            com.facebook.appevents.c.o0(this.B, cVar);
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
