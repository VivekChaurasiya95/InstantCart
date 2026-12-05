package in.swiggy.android.menu.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends androidx.databinding.z {
    public in.swiggy.android.menu.header.v A;
    public final ConstraintLayout B;
    public long C;
    public final SwiggyImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
        this.w = swiggyImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = dlsTextView3;
        this.C = -1L;
        swiggyImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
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
            this.C |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.v) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.v vVar) {
        this.A = vVar;
        synchronized (this) {
            this.C |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        String str;
        in.swiggy.android.menu.header.u uVar;
        in.swiggy.android.menu.header.u uVar2;
        in.swiggy.android.menu.header.u uVar3;
        boolean z3;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.menu.header.v vVar = this.A;
        long j5 = 24;
        boolean z4 = false;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                str = null;
            } else {
                ObservableField observableField = vVar != null ? vVar.f56014j : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableBoolean observableBoolean = vVar != null ? vVar.f56013i : null;
                R(1, observableBoolean);
                z3 = observableBoolean != null ? observableBoolean.b : false;
                z2 = !z3;
            } else {
                z3 = false;
                z2 = false;
            }
            if ((j2 & 24) == j3 || vVar == null) {
                j4 = 28;
                uVar = null;
                uVar2 = null;
                uVar3 = null;
            } else {
                j4 = 28;
                uVar = vVar.f56015k;
                uVar2 = vVar.f56016l;
                uVar3 = vVar.f56017m;
            }
            if ((j2 & j4) != j3) {
                ObservableBoolean observableBoolean2 = vVar != null ? vVar.f56012h : null;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                }
            }
            z = z4;
            z4 = z3;
        } else {
            j3 = 0;
            j5 = 24;
            j4 = 28;
            z = false;
            z2 = false;
            str = null;
            uVar = null;
            uVar2 = null;
            uVar3 = null;
        }
        if ((j2 & 26) != j3) {
            com.facebook.appevents.c.z0(this.w, z4);
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j2 & j5) != j3) {
            SwiggyImageView swiggyImageView = this.w;
            Haptic haptic = Haptic.Weak;
            androidx.transition.h.S(swiggyImageView, haptic, uVar3);
            androidx.transition.h.S(this.x, haptic, uVar);
            androidx.transition.h.S(this.y, haptic, uVar2);
        }
        if ((j2 & 25) != j3) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.B, z);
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
            this.C = 16L;
        }
        C();
    }
}
