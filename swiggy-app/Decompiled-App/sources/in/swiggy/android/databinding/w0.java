package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.feature.search.clearfilter.a A;
    public in.swiggy.android.dash.databinding.h1 B;
    public long C;
    public final DlsTextView w;
    public final View x;
    public final View y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.line, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = view2;
        this.y = view3;
        this.z = dlsTextView2;
        this.C = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        view2.setTag(null);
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
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.feature.search.clearfilter.a) obj;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[PHI: r8
  0x004d: PHI (r8v1 boolean) = (r8v0 boolean), (r8v4 boolean), (r8v4 boolean) binds: [B:6:0x0013, B:17:0x0034, B:18:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.span.e eVar;
        String str;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.search.clearfilter.a aVar = this.A;
        long j3 = 7 & j2;
        boolean z = false;
        in.swiggy.android.dash.databinding.h1 h1Var = null;
        if (j3 == 0) {
            eVar = null;
            str = null;
        } else {
            ObservableField observableField = aVar != null ? aVar.f64103h : null;
            R(0, observableField);
            String str2 = observableField != null ? (String) observableField.e() : null;
            z = !(str2 != null ? str2.isEmpty() : false);
            if ((j2 & 6) == 0 || aVar == null) {
                eVar = null;
                str = null;
            } else {
                in.swiggy.android.dls.span.e eVar2 = aVar.f50187m;
                str = aVar.n;
                in.swiggy.android.dash.databinding.h1 h1Var2 = this.B;
                if (h1Var2 == null) {
                    h1Var2 = new in.swiggy.android.dash.databinding.h1(7);
                    this.B = h1Var2;
                }
                h1Var2.b = aVar;
                eVar = eVar2;
                h1Var = h1Var2;
            }
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.w, h1Var);
            com.bumptech.glide.d.y0(this.w, str);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.z, eVar);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.x, z);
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
