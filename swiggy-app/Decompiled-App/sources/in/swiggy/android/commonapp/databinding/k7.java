package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class k7 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final androidx.compose.runtime.internal.b A;
    public final FrameLayout B;
    public in.swiggy.android.mxn.feature.stackedwidget.tabs.r C;
    public long D;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.stacked_widget_tabs_v1_layout, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.stacked_widget_themed_tabs_layout, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.stacked_widget_dineout_custom_tabs_layout, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.stacked_widget_tabs_v2_layout, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.stacked_widget_square_tabs_v2_layout, 5);
    }

    public k7(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, E);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        super(0, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.y = bVar3;
        this.z = bVar4;
        this.A = bVar5;
        this.B = frameLayout;
        this.D = -1L;
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        bVar5.f6555e = this;
        frameLayout.setTag(null);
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
        Z((in.swiggy.android.mxn.feature.stackedwidget.tabs.r) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.stackedwidget.tabs.r rVar) {
        this.C = rVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        boolean z6;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.tabs.r rVar = this.C;
        long j4 = j2 & 3;
        boolean z7 = false;
        if (j4 != 0) {
            if (rVar != null) {
                i2 = rVar.c1;
                z4 = rVar.H;
                z = rVar.F;
                z2 = rVar.C;
            } else {
                z = false;
                z2 = false;
                i2 = 0;
                z4 = false;
            }
            if (j4 != 0) {
                j2 = z ? j2 | 136 : j2 | 68;
            }
            z3 = !z;
            if ((j2 & 3) != j3) {
                j2 = !z ? j2 | 32 : j2 | 16;
            }
        } else {
            j3 = 0;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            z4 = false;
        }
        boolean z8 = (32 & j2) != j3 ? !z2 : false;
        if ((j2 & 136) != j3) {
            z5 = rVar != null ? rVar.G : false;
            z6 = (8 & j2) != j3 ? !z5 : false;
        } else {
            z5 = false;
            z6 = false;
        }
        long j5 = j2 & 3;
        if (j5 != j3) {
            if (!z) {
                z6 = false;
            }
            if (!z3) {
                z8 = false;
            }
            if (!z) {
                z5 = false;
            }
            if (j5 != j3) {
                j2 = z8 ? j2 | 512 : j2 | 256;
            }
        } else {
            z8 = false;
            z5 = false;
            z6 = false;
        }
        boolean z9 = (j2 & 512) != j3 ? !z4 : false;
        long j6 = j2 & 3;
        if (j6 != j3 && z8) {
            z7 = z9;
        }
        if (j6 != j3) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z2);
            }
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, rVar);
            }
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z5);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, rVar);
            }
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z7);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, rVar);
            }
            if (!this.z.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.z.f6552a, z6);
            }
            if (this.z.m()) {
                ((androidx.databinding.z) this.z.b).N(225, rVar);
            }
            if (!this.A.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.A.f6552a, z4);
            }
            if (this.A.m()) {
                ((androidx.databinding.z) this.A.b).N(225, rVar);
            }
            in.swiggy.android.network.interceptors.v.A(this.B, i2);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.w.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.x.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        androidx.databinding.z zVar3 = (androidx.databinding.z) this.y.b;
        if (zVar3 != null) {
            zVar3.h();
        }
        androidx.databinding.z zVar4 = (androidx.databinding.z) this.z.b;
        if (zVar4 != null) {
            zVar4.h();
        }
        androidx.databinding.z zVar5 = (androidx.databinding.z) this.A.b;
        if (zVar5 != null) {
            zVar5.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2L;
        }
        C();
    }
}
