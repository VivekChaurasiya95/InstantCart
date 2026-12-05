package in.swiggy.android.commonapp.databinding;

import android.view.View;
import in.swiggy.android.feature.dbbpopup.view.BottomBarPopup;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends androidx.databinding.z {
    public final BottomBarPopup w;
    public in.swiggy.android.feature.dbbpopup.datamodel.b x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        BottomBarPopup bottomBarPopup = (BottomBarPopup) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = bottomBarPopup;
        this.y = -1L;
        bottomBarPopup.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (126 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.feature.dbbpopup.datamodel.b) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(126);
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
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar = this.x;
        if ((j2 & 3) != 0) {
            BottomBarPopup bottomBarPopup = this.w;
            bottomBarPopup.getClass();
            if (bVar == null || bVar.f48294e <= 0) {
                bottomBarPopup.setVisibility(8);
            } else {
                bottomBarPopup.setVisibility(0);
                bottomBarPopup.setDataModel(bVar);
            }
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
