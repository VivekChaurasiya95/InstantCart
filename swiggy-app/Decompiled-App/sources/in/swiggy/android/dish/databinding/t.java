package in.swiggy.android.dish.databinding;

import android.view.View;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.addbutton.AddItemButton;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends androidx.databinding.z {
    public final AddItemButton w;
    public in.swiggy.android.dish.dishviewmodels.c0 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        AddItemButton addItemButton = (AddItemButton) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = addItemButton;
        this.y = -1L;
        addItemButton.setTag(null);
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
            this.y |= 1;
        }
        return true;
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
            this.y |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.x;
        long j3 = 7 & j2;
        in.swiggy.android.dls.addbutton.f fVar = null;
        boolean zD4 = false;
        if (j3 != 0) {
            ObservableInt observableInt = c0Var != null ? c0Var.x : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            if ((j2 & 6) != 0 && c0Var != null) {
                fVar = (in.swiggy.android.dls.addbutton.f) c0Var.l3.getF87262a();
                zD4 = c0Var.d4();
            }
        } else {
            i2 = 0;
        }
        if ((j2 & 6) != 0) {
            this.w.setDataModel(fVar);
            com.facebook.appevents.c.z0(this.w, zD4);
        }
        if (j3 != 0) {
            this.w.o(i2);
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
            this.y = 4L;
        }
        C();
    }
}
