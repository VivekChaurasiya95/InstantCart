package in.swiggy.android.commonapp.databinding;

import android.view.View;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;

/* JADX INFO: loaded from: classes4.dex */
public final class n7 extends androidx.databinding.z {
    public boolean w;
    public final SwipeSliderView x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
        this.y = -1L;
        SwipeSliderView swipeSliderView = (SwipeSliderView) objArrX[0];
        this.x = swipeSliderView;
        swipeSliderView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (182 != i2) {
            return false;
        }
        this.w = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.y |= 1;
        }
        c(182);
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
        boolean z = this.w;
        if ((j2 & 3) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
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
            this.y = 2L;
        }
        C();
    }
}
