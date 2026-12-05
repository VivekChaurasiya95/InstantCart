package in.swiggy.android.menu.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.SpannableTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends androidx.databinding.z {
    public final SpannableTextView w;
    public in.swiggy.android.menu.header.o x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        SpannableTextView spannableTextView = (SpannableTextView) objArrX[1];
        this.w = spannableTextView;
        this.y = -1L;
        spannableTextView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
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
            this.y |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.o) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.o oVar) {
        this.x = oVar;
        synchronized (this) {
            this.y |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.menu.header.o oVar = this.x;
        int i2 = 0;
        in.swiggy.android.dls.textview.q qVar = null;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = oVar != null ? oVar.r : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableInt observableInt = oVar != null ? oVar.o : null;
                j3 = 0;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                }
            } else {
                j3 = 0;
            }
            if ((j2 & 28) != j3) {
                ObservableField observableField = oVar != null ? oVar.f55955m : null;
                R(2, observableField);
                if (observableField != null) {
                    qVar = (in.swiggy.android.dls.textview.q) observableField.e();
                }
            }
        } else {
            j3 = 0;
            z = false;
        }
        if ((j2 & 26) != j3) {
            this.w.setGravity(i2);
        }
        if ((j2 & 28) != j3) {
            this.w.setDataModel(qVar);
        }
        if ((j2 & 25) != j3) {
            com.facebook.appevents.c.z0(this.w, z);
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
            this.y = 16L;
        }
        C();
    }
}
