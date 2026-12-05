package in.swiggy.android.dish.databinding;

import android.view.View;
import androidx.databinding.ObservableInt;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends androidx.databinding.z {
    public final AddItemButtonV2ToingVariant w;
    public in.swiggy.android.dish.dishviewmodels.c0 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = (AddItemButtonV2ToingVariant) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = addItemButtonV2ToingVariant;
        this.y = -1L;
        addItemButtonV2ToingVariant.setTag(null);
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
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.x;
        long j3 = 7 & j2;
        int i2 = 0;
        in.swiggy.android.dls.addbutton.g gVar = null;
        if (j3 != 0) {
            ObservableInt observableInt = c0Var != null ? c0Var.x : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            if ((j2 & 6) != 0 && c0Var != null) {
                gVar = (in.swiggy.android.dls.addbutton.g) c0Var.m3.getF87262a();
            }
        }
        if ((j2 & 6) != 0) {
            this.w.setDataModel(gVar);
        }
        if (j3 != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.w, i2);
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
