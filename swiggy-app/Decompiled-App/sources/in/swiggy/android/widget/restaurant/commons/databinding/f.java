package in.swiggy.android.widget.restaurant.commons.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends z {
    public final DlsTextView A;
    public final AppCompatImageView B;
    public in.swiggy.android.widget.restaurant.commons.m C;
    public long D;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final LinearLayout y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = linearLayout;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = appCompatImageView3;
        this.D = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView3.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 2;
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
        this.C = mVar;
        synchronized (this) {
            this.D |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int i3;
        int iIntValue;
        int i4;
        int i5;
        boolean z;
        String str;
        String str2;
        int iIntValue2;
        Drawable drawable;
        boolean z2;
        int iIntValue3;
        boolean zBooleanValue;
        boolean z3;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.m mVar = this.C;
        long j6 = 12;
        if ((15 & j2) != 0) {
            long j7 = j2 & 12;
            if (j7 != 0) {
                if (mVar != null) {
                    iIntValue3 = ((Number) mVar.f77222d.getF87262a()).intValue();
                    z3 = mVar.f77226h;
                    iIntValue = ((Number) mVar.r.getF87262a()).intValue();
                    j4 = 14;
                    zBooleanValue = ((Boolean) mVar.f77230l.getF87262a()).booleanValue();
                    i5 = mVar.f77229k;
                    j5 = 13;
                    z = mVar.f77224f;
                    str = mVar.f77223e;
                    str2 = mVar.f77225g;
                    iIntValue2 = ((Number) mVar.f77221c.getF87262a()).intValue();
                    drawable = mVar.f77227i;
                } else {
                    j4 = 14;
                    j5 = 13;
                    z3 = false;
                    iIntValue = 0;
                    zBooleanValue = false;
                    i5 = 0;
                    z = false;
                    iIntValue2 = 0;
                    iIntValue3 = 0;
                    str = null;
                    str2 = null;
                    drawable = null;
                }
                if (j7 != 0) {
                    j2 |= z3 ? 32L : 16L;
                }
                i3 = z3 ? 0 : 8;
            } else {
                j3 = 0;
                j6 = 12;
                j4 = 14;
                j5 = 13;
                i3 = 0;
                iIntValue = 0;
                zBooleanValue = false;
                i5 = 0;
                z = false;
                iIntValue2 = 0;
                iIntValue3 = 0;
                str = null;
                str2 = null;
                drawable = null;
            }
            if ((j2 & j5) == j3) {
                i4 = 0;
            } else {
                ObservableInt observableInt = mVar != null ? mVar.f77231m : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j4) == j3) {
                z2 = zBooleanValue;
                i2 = 0;
            } else {
                ObservableInt observableInt2 = mVar != null ? mVar.n : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                    z2 = zBooleanValue;
                } else {
                    z2 = zBooleanValue;
                    i2 = 0;
                }
            }
        } else {
            j3 = 0;
            j6 = 12;
            j4 = 14;
            j5 = 13;
            i2 = 0;
            i3 = 0;
            iIntValue = 0;
            i4 = 0;
            i5 = 0;
            z = false;
            str = null;
            str2 = null;
            iIntValue2 = 0;
            drawable = null;
            z2 = false;
            iIntValue3 = 0;
        }
        if ((j2 & j6) != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
            androidx.compose.foundation.text.contextmenu.internal.z.P(this.x, drawable, i5);
            com.facebook.appevents.c.z0(this.y, z2);
            com.bumptech.glide.d.y0(this.z, str2);
            kotlin.jvm.internal.m.d(this.z, i3);
            com.bumptech.glide.d.y0(this.A, str);
            com.facebook.appevents.c.z0(this.A, z);
            kotlin.jvm.internal.m.i0(this.B, iIntValue2);
            kotlin.jvm.internal.m.j0(this.B, iIntValue3);
            com.facebook.appevents.c.i0(this.B, iIntValue);
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.i0(this.A, i2);
        }
        if ((j2 & j5) != j3) {
            com.facebook.appevents.c.k0(this.B, i4);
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
            this.D = 8L;
        }
        C();
    }
}
