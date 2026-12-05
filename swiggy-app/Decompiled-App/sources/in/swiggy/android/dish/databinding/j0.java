package in.swiggy.android.dish.databinding;

import android.view.View;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends androidx.databinding.z {
    public final UnavailableItemButton w;
    public in.swiggy.android.dish.dishviewmodels.c0 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = unavailableItemButton;
        this.y = -1L;
        unavailableItemButton.setTag(null);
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
        Z((in.swiggy.android.dish.dishviewmodels.c0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.dishviewmodels.c0 c0Var) {
        this.x = c0Var;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean zO4;
        String str;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || c0Var == null) {
            zO4 = false;
            str = null;
        } else {
            zO4 = c0Var.o4();
            str = c0Var.s;
        }
        if (j3 != 0) {
            this.w.setLabel(str);
            com.facebook.appevents.c.z0(this.w, zO4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
