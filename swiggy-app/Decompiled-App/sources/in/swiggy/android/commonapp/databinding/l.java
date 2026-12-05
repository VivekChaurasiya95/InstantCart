package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends androidx.databinding.z {
    public in.swiggy.android.mvvm.viewmodels.account.c w;
    public final LinearLayout x;
    public k y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        this.z = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.x = linearLayout;
        linearLayout.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mvvm.viewmodels.account.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mvvm.viewmodels.account.c cVar) {
        R(0, cVar);
        this.w = cVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Drawable drawableQ;
        in.swiggy.android.commons.utils.e0 e0Var;
        Boolean boolValueOf;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.account.c cVar = this.w;
        long j3 = j2 & 3;
        k kVar = null;
        if (j3 != 0) {
            if (cVar != null) {
                boolValueOf = Boolean.valueOf(AppType.Toing == null);
                e0Var = cVar.v;
            } else {
                e0Var = null;
                boolValueOf = null;
            }
            boolean zG = androidx.databinding.z.G(boolValueOf);
            if (j3 != 0) {
                j2 |= zG ? 8L : 4L;
            }
            if (e0Var != null) {
                k kVar2 = this.y;
                if (kVar2 == null) {
                    kVar2 = new k(0);
                    this.y = kVar2;
                }
                kVar = kVar2;
                kVar.b = e0Var;
            }
            drawableQ = com.bumptech.glide.e.q(this.x.getContext(), zG ? in.swiggy.android.commonapp.g.v2_button_transparent_bg_special_positive_border_toing : in.swiggy.android.commonapp.g.v2_button_transparent_bg_special_positive_border);
        } else {
            drawableQ = null;
        }
        if ((j2 & 3) != 0) {
            com.facebook.appevents.c.o0(this.x, kVar);
            this.x.setBackground(drawableQ);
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
            this.z = 2L;
        }
        C();
    }
}
