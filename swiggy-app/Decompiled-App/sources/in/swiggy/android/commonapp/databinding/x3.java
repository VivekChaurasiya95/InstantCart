package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class x3 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final View A;
    public long B;
    public final View w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.separator, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        View view2 = (View) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = view2;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        View view3 = (View) objArrX[1];
        this.A = view3;
        view3.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (obj != null) {
                defpackage.e.c();
                return false;
            }
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        if (obj != null) {
            defpackage.e.c();
            return false;
        }
        R(2, null);
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        if ((63 & j2) != 0) {
            if ((j2 & 37) != 0) {
                R(0, null);
            }
            j3 = 0;
            z = true;
            if ((j2 & 38) != 0) {
                R(1, null);
            }
            if ((j2 & 44) != 0) {
                R(3, null);
            }
            if ((j2 & 52) != 0) {
                R(4, null);
            }
            if ((j2 & 36) != j3) {
                this.z.setOnClickListener(null);
            }
            if ((44 & j2) != j3) {
                kotlin.jvm.internal.m.Y(this.z, 0);
            }
            if ((j2 & 38) != j3) {
                kotlin.jvm.internal.m.d(this.A, 0);
            }
            if ((j2 & 52) != j3) {
                com.bumptech.glide.d.y0(this.x, null);
                com.facebook.appevents.c.z0(this.x, z);
            }
            if ((j2 & 37) != j3) {
                com.bumptech.glide.d.y0(this.y, null);
            }
        }
        j3 = 0;
        z = false;
        if ((j2 & 36) != j3) {
            this.z.setOnClickListener(null);
        }
        if ((44 & j2) != j3) {
            kotlin.jvm.internal.m.Y(this.z, 0);
        }
        if ((j2 & 38) != j3) {
            kotlin.jvm.internal.m.d(this.A, 0);
        }
        if ((j2 & 52) != j3) {
            com.bumptech.glide.d.y0(this.x, null);
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 37) != j3) {
            com.bumptech.glide.d.y0(this.y, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 32L;
        }
        C();
    }
}
