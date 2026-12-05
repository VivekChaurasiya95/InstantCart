package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import in.swiggy.dls.do_component_kit.pagesection.ui.PageSectionNavigatorTabLayoutV2;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 extends androidx.databinding.z {
    public final PageSectionNavigatorTabLayoutV2 w;
    public long x;

    /* JADX WARN: Illegal instructions before constructor call */
    public a1(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 1, null, null);
        View view = viewArr[0];
        PageSectionNavigatorTabLayoutV2 pageSectionNavigatorTabLayoutV2 = (PageSectionNavigatorTabLayoutV2) objArrY[0];
        super(0, view, gVar);
        this.w = pageSectionNavigatorTabLayoutV2;
        this.x = -1L;
        pageSectionNavigatorTabLayoutV2.setTag(null);
        L(viewArr);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 1L;
        }
        C();
    }
}
