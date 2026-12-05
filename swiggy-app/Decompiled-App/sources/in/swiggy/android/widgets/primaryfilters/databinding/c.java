package in.swiggy.android.widgets.primaryfilters.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final SparseIntArray A;
    public final FrameLayout w;
    public Boolean x;
    public in.swiggy.android.widget.primaryfilters.b y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widgets.primaryfilters.d.shimmer_layout_root, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, A);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = frameLayout;
        this.z = -1L;
        linearLayoutCompat.setTag(null);
        Object obj = objArrX[2];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.d((View) obj);
        }
        Object obj2 = objArrX[3];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.d((View) obj2);
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.d((View) obj3);
        }
        Object obj4 = objArrX[5];
        if (obj4 != null) {
            in.swiggy.android.clusterwidget.databinding.a.d((View) obj4);
        }
        Object obj5 = objArrX[6];
        if (obj5 != null) {
            in.swiggy.android.clusterwidget.databinding.a.d((View) obj5);
        }
        Object obj6 = objArrX[7];
        if (obj6 != null) {
            in.swiggy.android.clusterwidget.databinding.a.d((View) obj6);
        }
        frameLayout.setTag(null);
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
            this.z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (168 != i2) {
                return false;
            }
            Z((Boolean) obj);
            return true;
        }
        this.y = (in.swiggy.android.widget.primaryfilters.b) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    public final void Z(Boolean bool) {
        this.x = bool;
        synchronized (this) {
            this.z |= 4;
        }
        c(168);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.primaryfilters.b bVar = this.y;
        Boolean bool = this.x;
        long j3 = j2 & 15;
        boolean z2 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = bVar != null ? bVar.J : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 = z ? j2 | 32 : j2 | 16;
            }
        } else {
            z = false;
        }
        boolean zG = (j2 & 16) != 0 ? z.G(bool) : false;
        long j4 = j2 & 15;
        if (j4 != 0) {
            z2 = z ? true : zG;
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 8L;
        }
        C();
    }
}
