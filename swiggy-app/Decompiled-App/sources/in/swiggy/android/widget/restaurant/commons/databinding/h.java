package in.swiggy.android.widget.restaurant.commons.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends z {
    public final DlsTextView w;
    public final AppCompatImageView x;
    public in.swiggy.android.widget.restaurant.commons.m y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.z = -1L;
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.m) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.m mVar) {
        this.y = mVar;
        synchronized (this) {
            this.z |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        int i3;
        int i4;
        int iIntValue;
        boolean z;
        int i5;
        String str;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.m mVar = this.y;
        String str2 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt = mVar != null ? mVar.o : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 26) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt2 = mVar != null ? mVar.p : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 24) == 0 || mVar == null) {
                j3 = 28;
                str = null;
                iIntValue = 0;
                z = false;
            } else {
                str = mVar.f77223e;
                j3 = 28;
                iIntValue = ((Number) mVar.r.getF87262a()).intValue();
                z = mVar.f77224f;
            }
            if ((j2 & j3) == 0) {
                i2 = i5;
                str2 = str;
                i3 = 0;
            } else {
                ObservableInt observableInt3 = mVar != null ? mVar.q : null;
                R(2, observableInt3);
                if (observableInt3 != null) {
                    int i6 = observableInt3.b;
                    int i7 = i5;
                    i3 = i6;
                    i2 = i7;
                    str2 = str;
                } else {
                    i2 = i5;
                    str2 = str;
                    i3 = 0;
                }
            }
        } else {
            j3 = 28;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            iIntValue = 0;
            z = false;
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.i0(this.w, i3);
        }
        if ((24 & j2) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.i0(this.x, iIntValue);
        }
        if ((j2 & 26) != 0) {
            kotlin.jvm.internal.m.i0(this.x, i2);
        }
        if ((j2 & 25) != 0) {
            com.facebook.appevents.c.l0(this.x, i4);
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
            this.z = 16L;
        }
        C();
    }
}
