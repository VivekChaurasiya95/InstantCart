package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout w;
    public final View x;
    public final DlsTextView y;
    public in.swiggy.android.menu.header.t z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.square_arrow, 2);
        sparseIntArray.put(in.swiggy.android.menu.e.nearest_outlet_banner, 3);
        sparseIntArray.put(in.swiggy.android.menu.e.icon_locator_left, 4);
        sparseIntArray.put(in.swiggy.android.menu.e.icon_arrow_right, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = constraintLayout;
        this.x = view2;
        this.y = dlsTextView;
        this.A = -1L;
        constraintLayout.setTag(null);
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
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (175 == i2) {
            return true;
        }
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.t) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.t tVar) {
        this.z = tVar;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.menu.header.t tVar = this.z;
        long j3 = 13 & j2;
        in.swiggy.android.menu.header.r rVar = null;
        if (j3 != 0) {
            ObservableField observableField = tVar != null ? tVar.Y : null;
            R(0, observableField);
            str = observableField != null ? (String) observableField.e() : null;
            if ((j2 & 12) != 0 && tVar != null) {
                rVar = tVar.r2;
            }
        } else {
            str = null;
        }
        if ((12 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, rVar);
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & 8) != 0) {
            com.facebook.appevents.c.Q(this.y, true);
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
            this.A = 8L;
        }
        C();
    }
}
