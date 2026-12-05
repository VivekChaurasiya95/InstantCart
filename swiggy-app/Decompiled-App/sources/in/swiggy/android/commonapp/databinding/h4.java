package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class h4 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final androidx.compose.runtime.internal.b w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public in.swiggy.android.searchpagecommons.o z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_query_stub_food, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_query_stub_food_veg_mode_enhancements, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_query_stub_im, 3);
    }

    public h4(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        super(0, view, gVar);
        this.w = bVar;
        this.x = bVar2;
        this.y = bVar3;
        this.A = -1L;
        frameLayout.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            Z((in.swiggy.android.searchpagecommons.o) obj);
            return true;
        }
        if (163 != i2) {
            return false;
        }
        ((Boolean) obj).booleanValue();
        return true;
    }

    public final void Z(in.swiggy.android.searchpagecommons.o oVar) {
        this.z = oVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.searchpagecommons.o oVar = this.z;
        long j3 = j2 & 5;
        boolean z6 = false;
        if (j3 != 0) {
            z = oVar != null ? oVar.O : false;
            z2 = !z;
            if (j3 != 0) {
                j2 = !z ? j2 | 80 : j2 | 40;
            }
        } else {
            z = false;
            z2 = false;
        }
        if ((j2 & 80) != 0) {
            in.swiggy.android.pageconfigs.d dVar = oVar != null ? oVar.f63865k : null;
            z3 = dVar != null ? dVar.n : false;
            z4 = (16 & j2) != 0 ? !z3 : false;
        } else {
            z3 = false;
            z4 = false;
        }
        long j4 = j2 & 5;
        if (j4 != 0) {
            if (!z2) {
                z4 = false;
            }
            z5 = z2 ? z3 : false;
            z6 = z4;
        } else {
            z5 = false;
        }
        if (j4 != 0) {
            if (!this.w.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z6);
            }
            if (this.w.m()) {
                ((androidx.databinding.z) this.w.b).N(225, oVar);
            }
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z5);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, oVar);
            }
            if (!this.y.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.y.f6552a, z);
            }
            if (this.y.m()) {
                ((androidx.databinding.z) this.y.b).N(225, oVar);
            }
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
            this.A = 4L;
        }
        C();
    }
}
