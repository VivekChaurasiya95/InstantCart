package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class y3 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatCheckBox w;
    public final ConstraintLayout x;
    public final AppCompatRadioButton y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.barrier, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatCheckBox;
        this.x = constraintLayout;
        this.y = appCompatRadioButton;
        this.z = dlsTextView;
        this.A = -1L;
        appCompatCheckBox.setTag(null);
        constraintLayout.setTag(null);
        appCompatRadioButton.setTag(null);
        dlsTextView.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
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
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                R(0, null);
            }
            if ((j2 & 50) != 0) {
                R(1, null);
            }
            if ((j2 & 52) != 0) {
                R(2, null);
            }
            if ((j2 & 56) != 0) {
                R(3, null);
            }
        }
        if ((52 & j2) != 0) {
            in.swiggy.android.discovery.b.P(this.w, false);
            in.swiggy.android.utils.toolargetool.d.F(this.y, false);
        }
        if ((48 & j2) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(null);
                this.y.setContentDescription(null);
            }
            com.facebook.appevents.c.o0(this.x, null);
            com.bumptech.glide.d.y0(this.z, null);
        }
        if ((56 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.w, 0);
        }
        if ((j2 & 49) != 0) {
            kotlin.jvm.internal.m.d(this.y, 0);
        }
        if ((j2 & 50) != 0) {
            com.facebook.appevents.c.y0(this.z, 0);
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
            this.A = 32L;
        }
        C();
    }
}
