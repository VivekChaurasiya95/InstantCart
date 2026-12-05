package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final LinearLayoutCompat w;
    public final FrameLayout x;
    public Boolean y;
    public in.swiggy.android.feature.search.facets.u z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_layout_root, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, B);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = linearLayoutCompat;
        this.x = frameLayout;
        this.A = -1L;
        linearLayoutCompat.setTag(null);
        Object obj = objArrX[2];
        if (obj != null) {
        }
        Object obj2 = objArrX[3];
        if (obj2 != null) {
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
        }
        Object obj4 = objArrX[5];
        if (obj4 != null) {
        }
        Object obj5 = objArrX[6];
        if (obj5 != null) {
        }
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
        if (225 == i2) {
            Z((in.swiggy.android.feature.search.facets.u) obj);
            return true;
        }
        if (168 != i2) {
            return false;
        }
        this.y = (Boolean) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(168);
        C();
        return true;
    }

    public final void Z(in.swiggy.android.feature.search.facets.u uVar) {
        this.z = uVar;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.feature.search.facets.u uVar = this.z;
        Boolean bool = this.y;
        long j3 = 5 & j2;
        float f2 = (j3 == 0 || uVar == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : uVar.f50377a;
        long j4 = j2 & 6;
        if (j3 != 0) {
            kotlin.jvm.internal.m.j0(this.w, f2);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.e(this.x, bool);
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
