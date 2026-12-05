package in.swiggy.android.food.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.discovery.pageviewmodels.i0;
import in.swiggy.android.food.pageviewmodels.y;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends z {
    public long A;
    public final LinearLayout w;
    public y x;
    public String y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        LinearLayout linearLayout = (LinearLayout) z.x(gVar, view, 1, null, null)[0];
        this.w = linearLayout;
        this.A = -1L;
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
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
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
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (185 == i2) {
            a0((String) obj);
            return true;
        }
        if (225 == i2) {
            c0((y) obj);
            return true;
        }
        if (99 != i2) {
            return false;
        }
        Z(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z) {
        this.z = z;
        synchronized (this) {
            this.A |= 32;
        }
        c(99);
        C();
    }

    public final void a0(String str) {
        this.y = str;
        synchronized (this) {
            this.A |= 8;
        }
        c(185);
        C();
    }

    public final void c0(y yVar) {
        this.x = yVar;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        boolean zG;
        boolean z;
        boolean z2;
        ObservableInt observableIntM5;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        String str = this.y;
        y yVar = this.x;
        boolean z3 = this.z;
        boolean z4 = false;
        if ((119 & j2) != 0) {
            if ((j2 & 117) != 0) {
                ObservableField observableField = yVar != null ? yVar.U5 : null;
                R(0, observableField);
                zG = z.G(observableField != null ? (Boolean) observableField.e() : null);
            } else {
                zG = false;
            }
            if ((j2 & 82) != 0) {
                if (yVar != null) {
                    observableIntM5 = yVar.m5();
                    j3 = 0;
                } else {
                    j3 = 0;
                    observableIntM5 = null;
                }
                R(1, observableIntM5);
                if (observableIntM5 != null) {
                    i2 = observableIntM5.b;
                }
            } else {
                j3 = 0;
            }
            i2 = 0;
        } else {
            j3 = 0;
            i2 = 0;
            zG = false;
        }
        long j4 = j2 & 117;
        if (j4 != j3) {
            z = z3 == zG;
            if (j4 != j3) {
                j2 = z ? j2 | 256 : j2 | 128;
            }
        } else {
            z = false;
        }
        if ((j2 & 256) == j3) {
            z2 = false;
        } else {
            i0 i0VarN5 = yVar != null ? yVar.n5() : null;
            ObservableBoolean observableBoolean = i0VarN5 != null ? i0VarN5.q : null;
            R(2, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            } else {
                z2 = false;
            }
        }
        long j5 = j2 & 117;
        if (j5 != j3 && z) {
            z4 = z2;
        }
        if ((72 & j2) != j3) {
            this.w.setTag(str);
        }
        if (j5 != j3) {
            com.facebook.appevents.c.z0(this.w, z4);
        }
        if ((j2 & 82) != j3) {
            LinearLayout linearLayout = this.w;
            WeakHashMap weakHashMap = in.swiggy.android.food.utils.f.f51088a;
            linearLayout.getClass();
            if (linearLayout.getPaddingTop() != i2) {
                linearLayout.setPadding(linearLayout.getPaddingLeft(), i2, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
            }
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
            this.A = 64L;
        }
        C();
    }
}
