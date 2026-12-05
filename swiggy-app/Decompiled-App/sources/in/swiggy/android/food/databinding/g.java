package in.swiggy.android.food.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.food.pageviewmodels.y;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final androidx.work.impl.model.z C;
    public boolean A;
    public long B;
    public final f w;
    public final LinearLayout x;
    public y y;
    public boolean z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        C = zVar;
        zVar.Q(0, new String[]{"food_layout_search_bar_item"}, new int[]{1}, new int[]{in.swiggy.android.food.e.food_layout_search_bar_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, C, null);
        f fVar = (f) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = fVar;
        this.x = linearLayout;
        this.B = -1L;
        if (fVar != null) {
            fVar.f10148k = this;
        }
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            c0((y) obj);
            return true;
        }
        if (15 == i2) {
            Z(((Boolean) obj).booleanValue());
            return true;
        }
        if (99 != i2) {
            return false;
        }
        a0(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z) {
        this.A = z;
        synchronized (this) {
            this.B |= 64;
        }
        c(15);
        C();
    }

    public final void a0(boolean z) {
        this.z = z;
        synchronized (this) {
            this.B |= 128;
        }
        c(99);
        C();
    }

    public final void c0(y yVar) {
        this.y = yVar;
        synchronized (this) {
            this.B |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0131  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9 A[PHI: r2 r9
  0x00e9: PHI (r2v3 long) = (r2v2 long), (r2v12 long), (r2v12 long) binds: [B:53:0x00b0, B:67:0x00d2, B:75:0x00e4] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r9v2 boolean) = (r9v1 boolean), (r9v4 boolean), (r9v4 boolean) binds: [B:53:0x00b0, B:67:0x00d2, B:75:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        ObservableBoolean observableBoolean;
        in.swiggy.android.discovery.viewmodels.n nVarZ4;
        in.swiggy.android.pageconfigs.d dVar;
        int i2;
        boolean z3;
        boolean z4;
        in.swiggy.android.pageconfigs.d dVarU5;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        y yVar = this.y;
        boolean z5 = this.A;
        boolean z6 = this.z;
        boolean z7 = false;
        if ((j2 & 427) != 0) {
            if ((j2 & 288) == 0 || yVar == null) {
                nVarZ4 = null;
                dVarU5 = null;
            } else {
                nVarZ4 = yVar.z4();
                dVarU5 = yVar.u5();
            }
            long j5 = j2 & 291;
            j3 = 427;
            if (j5 != 0) {
                observableBoolean = yVar != null ? yVar.L4 : null;
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 = z ? j2 | 65536 : j2 | 32768;
                }
            } else {
                z = false;
                observableBoolean = null;
            }
            j4 = 4096;
            ObservableField observableField = yVar != null ? yVar.U5 : null;
            R(3, observableField);
            z2 = z6 == z.G(observableField != null ? (Boolean) observableField.e() : null);
            if ((j2 & 427) != 0) {
                j2 = z2 ? j2 | 4096 : j2 | 2048;
            }
            dVar = dVarU5;
        } else {
            j3 = 427;
            j4 = 4096;
            z = false;
            z2 = false;
            observableBoolean = null;
            nVarZ4 = null;
            dVar = null;
        }
        long j6 = j2 & 368;
        if (j6 != 0 && j6 != 0) {
            j2 = z5 ? j2 | 16384 : j2 | 8192;
        }
        if ((j2 & 20480) == 0) {
            i2 = 0;
        } else {
            if ((j2 & j4) != 0) {
                if (yVar != null) {
                    observableBoolean = yVar.L4;
                }
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
                if ((j2 & 291) != 0) {
                    j2 = z ? j2 | 65536 : j2 | 32768;
                }
            }
            if ((j2 & 16384) == 0) {
                i2 = 0;
            } else {
                f0 f0Var = yVar != null ? yVar.f50974m : null;
                ObservableInt observableInt = f0Var != null ? f0Var.o : null;
                R(4, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        }
        long j7 = j2 & j3;
        if (j7 != 0) {
            z3 = z2 ? z : false;
            if (j7 != 0) {
                j2 |= z3 ? FileUtils.ONE_KB : 512L;
            }
        } else {
            z3 = false;
        }
        long j8 = j2 & 368;
        if (j8 == 0 || !z5) {
            i2 = 0;
        }
        if ((66560 & j2) != 0) {
            ObservableField observableField2 = yVar != null ? yVar.t4 : null;
            R(1, observableField2);
            String str = observableField2 != null ? (String) observableField2.e() : null;
            z4 = (str != null ? str.length() : 0) > 0;
        }
        long j9 = j2 & j3;
        boolean z8 = (j9 == 0 || !z3) ? false : z4;
        long j10 = j2 & 291;
        if (j10 != 0 && z) {
            z7 = z4;
        }
        if ((384 & j2) != 0) {
            this.w.a0(z6);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z7);
        }
        if ((j2 & 288) != 0) {
            this.w.d0(nVarZ4);
            this.w.Z(yVar);
            this.w.c0(dVar);
        }
        if (j8 != 0) {
            kotlin.jvm.internal.m.j0(this.x, i2);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.x, z8);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 256L;
        }
        this.w.t();
        C();
    }
}
