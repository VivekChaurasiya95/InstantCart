package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public final HorizontalScrollView A;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.i B;
    public long C;
    public final n w;
    public final FrameLayout x;
    public final LinearLayout y;
    public final LinearLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        D = zVar;
        zVar.Q(1, new String[]{"dineout_restaurant_collection_header"}, new int[]{4}, new int[]{in.swiggy.android.dodineoutwidgets.e.dineout_restaurant_collection_header});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, D, null);
        n nVar = (n) objArrX[4];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[0];
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) objArrX[2];
        this.w = nVar;
        this.x = frameLayout;
        this.y = linearLayout;
        this.z = linearLayout2;
        this.A = horizontalScrollView;
        this.C = -1L;
        if (nVar != null) {
            nVar.f10148k = this;
        }
        frameLayout.setTag(null);
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
        horizontalScrollView.setTag(null);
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
            this.C |= 1;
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
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.i) obj;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.i iVar = this.B;
        long j3 = j2 & 6;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b bVar = null;
        int i6 = 0;
        if (j3 != 0) {
            if (iVar != null) {
                bVar = iVar.o;
                i2 = iVar.s;
                arrayList = iVar.u;
                i3 = iVar.q;
                i4 = iVar.r;
                i5 = iVar.t;
                z = iVar.p;
            } else {
                arrayList = null;
                z = false;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            if (j3 != 0) {
                j2 |= z ? 16L : 8L;
            }
            if (!z) {
                i6 = 8;
            }
        } else {
            arrayList = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if ((j2 & 6) != 0) {
            this.w.Z(bVar);
            kotlin.jvm.internal.m.d(this.x, i6);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.e(this.y, arrayList);
            in.swiggy.android.network.interceptors.v.F(this.z, i3);
            in.swiggy.android.network.interceptors.v.A(this.z, i4);
            in.swiggy.android.network.interceptors.v.E(this.A, i2);
            in.swiggy.android.network.interceptors.v.B(this.A, i5);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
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
            this.C = 4L;
        }
        this.w.t();
        C();
    }
}
