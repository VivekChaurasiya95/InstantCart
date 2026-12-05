package in.swiggy.android.widgets.multisizemxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public static final SparseIntArray B;
    public long A;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public in.swiggy.android.widget.multisizemxn.d z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widgets.multisizemxn.c.staggered_image_layout, 1);
        sparseIntArray.put(in.swiggy.android.widgets.multisizemxn.c.staggered_lottie_layout, 2);
        sparseIntArray.put(in.swiggy.android.widgets.multisizemxn.c.staggered_video_layout, 3);
    }

    public a(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        super(3, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.y = bVar3;
        this.A = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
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
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.widget.multisizemxn.d) obj;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.widget.multisizemxn.d dVar = this.z;
        boolean z4 = false;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean2 = dVar != null ? dVar.M : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 26) != 0) {
                ObservableBoolean observableBoolean3 = dVar != null ? dVar.L : null;
                j3 = 0;
                R(1, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                }
                if ((j2 & 28) != j3) {
                    observableBoolean = dVar != null ? dVar.K : null;
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    }
                }
                z2 = z4;
                z4 = z3;
            } else {
                j3 = 0;
            }
            z = false;
            if ((j2 & 28) != j3) {
                if (dVar != null) {
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                }
            }
            z2 = z4;
            z4 = z3;
        } else {
            j3 = 0;
            z = false;
            z2 = false;
        }
        if ((25 & j2) != j3 && !this.w.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z4);
        }
        if ((24 & j2) != j3) {
            if (this.w.m()) {
                ((z) this.w.b).N(225, dVar);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(225, dVar);
            }
            if (this.y.m()) {
                ((z) this.y.b).N(225, dVar);
            }
        }
        if ((26 & j2) != j3 && !this.x.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
        }
        if ((j2 & 28) != j3 && !this.y.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z2);
        }
        z zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.x.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        z zVar3 = (z) this.y.b;
        if (zVar3 != null) {
            zVar3.h();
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
            this.A = 16L;
        }
        C();
    }
}
