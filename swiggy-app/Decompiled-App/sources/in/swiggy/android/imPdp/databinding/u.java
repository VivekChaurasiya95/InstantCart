package in.swiggy.android.imPdp.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imPdp.viewmodels.i0;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends z {
    public long A;
    public final DlsTextView w;
    public final LinearLayout x;
    public i0 y;
    public w0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = dlsTextView;
        this.x = linearLayout;
        this.A = -1L;
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((i0) obj);
        return true;
    }

    public final void Z(i0 i0Var) {
        this.y = i0Var;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        w0 w0Var;
        String str;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        i0 i0Var = this.y;
        boolean z = false;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = i0Var != null ? i0Var.f52886j : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 12) == 0 || i0Var == null) {
                j3 = 0;
                w0Var = null;
            } else {
                w0Var = this.z;
                if (w0Var == null) {
                    w0Var = new w0(27);
                    this.z = w0Var;
                }
                w0Var.b = i0Var;
            }
            if ((j2 & 14) != j3) {
                ObservableBoolean observableBoolean = i0Var != null ? i0Var.f52885i : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            }
            str2 = str;
        } else {
            j3 = 0;
            w0Var = null;
        }
        if ((j2 & 13) != j3) {
            in.swiggy.android.imPdp.i.f(this.w, str2);
        }
        if ((j2 & 14) != j3) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0(this.x, w0Var);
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
            this.A = 8L;
        }
        C();
    }
}
