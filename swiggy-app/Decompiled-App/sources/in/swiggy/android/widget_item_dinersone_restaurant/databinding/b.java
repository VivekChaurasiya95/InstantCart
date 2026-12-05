package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.widget_item_dinersone_restaurant.n;
import in.swiggy.android.widget_item_dinersone_restaurant.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final SparseIntArray z;
    public final androidx.compose.runtime.internal.b w;
    public n x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(w.viewStub2, 1);
    }

    public b(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 2, null, z);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        super(1, view, gVar);
        this.w = bVar;
        this.y = -1L;
        frameLayout.setTag(null);
        bVar.f6555e = this;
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
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (n) obj;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        n nVar = this.x;
        long j3 = 7 & j2;
        boolean z2 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = nVar != null ? nVar.Y : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
        }
        if (j3 != 0 && !this.w.m()) {
            com.facebook.appevents.c.z0((ViewStub) this.w.f6552a, z2);
        }
        if ((j2 & 6) != 0 && this.w.m()) {
            ((z) this.w.b).N(225, nVar);
        }
        z zVar = (z) this.w.b;
        if (zVar != null) {
            zVar.h();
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
            this.y = 4L;
        }
        C();
    }
}
