package in.swiggy.android.widget.restaurant.commons.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public in.swiggy.android.widget.restaurant.commons.k A;
    public long B;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = appCompatImageView2;
        this.z = dlsTextView2;
        this.B = -1L;
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView2.setTag(null);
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
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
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
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.A = kVar;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        Drawable drawable;
        Drawable drawable2;
        String str;
        String str2;
        int iIntValue;
        boolean z;
        boolean z2;
        boolean z3;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.A;
        String str3 = null;
        if ((63 & j2) != 0) {
            long j5 = j2 & 49;
            if (j5 != 0) {
                ObservableBoolean observableBoolean = kVar != null ? kVar.S : null;
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 = z ? j2 | 128 : j2 | 64;
                }
            } else {
                z = false;
            }
            if ((j2 & 48) == 0 || kVar == null) {
                j4 = 56;
                drawable = null;
                drawable2 = null;
                iIntValue = 0;
            } else {
                iIntValue = ((Number) kVar.Z.getF87262a()).intValue();
                drawable = (Drawable) kVar.N.getF87262a();
                j4 = 56;
                drawable2 = (Drawable) kVar.Q.getF87262a();
            }
            if ((j2 & 50) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = kVar != null ? kVar.O : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 52) != 0) {
                j3 = 52;
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.P : null;
                R(2, observableBoolean2);
                z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j2 & j4) == 0) {
                    if (kVar != null) {
                        observableField = kVar.R;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    }
                }
                str2 = str3;
            } else {
                j3 = 52;
            }
            if ((j2 & j4) == 0) {
                if (kVar != null) {
                    observableField = kVar.R;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                }
            }
            str2 = str3;
        } else {
            j3 = 52;
            j4 = 56;
            drawable = null;
            drawable2 = null;
            str = null;
            str2 = null;
            iIntValue = 0;
            z = false;
            z2 = false;
        }
        if ((j2 & 128) != 0) {
            z3 = !(kVar != null ? kVar.h() : false);
        } else {
            z3 = false;
        }
        long j6 = j2 & 49;
        if (j6 == 0 || !z) {
            z3 = false;
        }
        if ((48 & j2) != 0) {
            com.facebook.appevents.c.v0(this.w, drawable);
            float f2 = iIntValue;
            kotlin.jvm.internal.m.i0(this.x, f2);
            com.facebook.appevents.c.v0(this.y, drawable2);
            kotlin.jvm.internal.m.i0(this.z, f2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((j2 & 50) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.y, z3);
            com.facebook.appevents.c.z0(this.z, z3);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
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
