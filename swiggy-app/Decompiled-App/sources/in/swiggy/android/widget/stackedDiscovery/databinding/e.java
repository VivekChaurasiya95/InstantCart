package in.swiggy.android.widget.stackedDiscovery.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends z {
    public final View w;
    public final View x;
    public Float y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[2];
        this.w = view2;
        this.x = view3;
        this.z = -1L;
        view2.setTag(null);
        view3.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (160 != i2) {
            return false;
        }
        this.y = (Float) obj;
        synchronized (this) {
            this.z |= 1;
        }
        c(160);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        long j3 = j2 & 3;
        float fD = j3 != 0 ? z.D(this.y) : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j3 == 0 || z.p < 11) {
            return;
        }
        this.w.setRotation(fD);
        this.x.setRotation(fD);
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
            this.z = 2L;
        }
        C();
    }
}
