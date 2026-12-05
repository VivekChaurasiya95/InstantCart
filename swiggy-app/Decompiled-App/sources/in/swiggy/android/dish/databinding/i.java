package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public final View y;
    public in.swiggy.android.dish.dishviewmodels.p0 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.combo_item, 1);
        sparseIntArray.put(in.swiggy.android.dish.g.combo_item_bigcard, 2);
    }

    public i(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        View view2 = (View) objArrX[3];
        super(3, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.y = view2;
        this.A = -1L;
        bVar.f6555e = this;
        bVar2.f6555e = this;
        view2.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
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
        this.z = (in.swiggy.android.dish.dishviewmodels.p0) obj;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.p0 p0Var = this.z;
        long j4 = 31 & j2;
        long j5 = 28;
        long j6 = 30;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z3 = false;
        if (j4 != 0) {
            if ((j2 & 25) != 0) {
                ObservableBoolean observableBoolean = p0Var != null ? p0Var.P : null;
                R(0, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                z2 = !z;
            } else {
                z = false;
                z2 = false;
            }
            if ((j2 & 30) != 0) {
                j3 = 0;
                ObservableField observableField = p0Var != null ? p0Var.S : null;
                R(2, observableField);
                in.swiggy.android.widget.commons.i iVar = observableField != null ? (in.swiggy.android.widget.commons.i) observableField.e() : null;
                if ((j2 & 28) == 0 || iVar == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                    i3 = 0;
                } else {
                    f5 = iVar.f69586g;
                    i3 = iVar.f69583d;
                    f2 = iVar.f69588i;
                    f3 = iVar.f69585f;
                    f4 = iVar.f69587h;
                }
                ObservableInt observableInt = iVar != null ? iVar.f69584e : null;
                R(1, observableInt);
                i2 = observableInt != null ? observableInt.b : 0;
            } else {
                j3 = 0;
                j5 = 28;
                j6 = 30;
                f2 = 0.0f;
                f3 = 0.0f;
                f4 = 0.0f;
                i2 = 0;
                i3 = 0;
            }
            z3 = z2;
        } else {
            j3 = 0;
            j5 = 28;
            j6 = 30;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            i2 = 0;
            i3 = 0;
            z = false;
        }
        if ((j2 & 25) != j3) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z3);
            }
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z);
            }
        }
        if ((24 & j2) != j3) {
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, p0Var);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, p0Var);
            }
        }
        if ((j2 & j5) != j3) {
            kotlin.jvm.internal.m.g0(this.y, f4);
            kotlin.jvm.internal.m.j0(this.y, f3);
            kotlin.jvm.internal.m.h0(this.y, f2);
            kotlin.jvm.internal.m.e0(this.y, f5);
            this.y.setBackgroundColor(i3);
        }
        if ((j2 & j6) != j3) {
            com.facebook.appevents.c.k0(this.y, i2);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.x.b;
        if (zVar2 != null) {
            zVar2.h();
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
