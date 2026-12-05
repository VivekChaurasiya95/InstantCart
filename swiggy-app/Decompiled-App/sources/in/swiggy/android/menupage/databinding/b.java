package in.swiggy.android.menupage.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends androidx.databinding.z {
    public final LinearLayout w;
    public final NormalButton x;
    public in.swiggy.android.menupage.subpages.badgeinfo.viewmodel.a y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        NormalButton normalButton = (NormalButton) objArrX[2];
        this.w = linearLayout;
        this.x = normalButton;
        this.z = -1L;
        linearLayout.setTag(null);
        normalButton.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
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
            return false;
        }
        this.y = (in.swiggy.android.menupage.subpages.badgeinfo.viewmodel.a) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableArrayList observableArrayList;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.menupage.subpages.badgeinfo.viewmodel.a aVar = this.y;
        long j3 = 7 & j2;
        HashMap map = null;
        if (j3 != 0) {
            HashMap map2 = (HashMap) in.swiggy.android.menupage.subpages.badgeinfo.viewprovider.a.f56555a.getF87262a();
            ObservableArrayList observableArrayList2 = aVar != null ? aVar.f56551f : null;
            T(0, observableArrayList2);
            observableArrayList = observableArrayList2;
            map = map2;
        } else {
            observableArrayList = null;
        }
        if (j3 != 0) {
            in.swiggy.android.menu.adapter.h.a(this.w, map, observableArrayList);
        }
        if ((j2 & 4) != 0) {
            this.x.setButtonType(ButtonType.Primary);
            this.x.setButtonSize(NormalButtonSize.Medium);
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
            this.z = 4L;
        }
        C();
    }
}
