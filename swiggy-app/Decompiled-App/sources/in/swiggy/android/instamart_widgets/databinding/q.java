package in.swiggy.android.instamart_widgets.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends z {
    public static final androidx.work.impl.model.z A;
    public final in.swiggy.android.widget.commons.databinding.c w;
    public final LinearLayout x;
    public in.swiggy.android.instamart_widgets.multivariant.viewmodel.g y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"card_header_dls"}, new int[]{2}, new int[]{in.swiggy.android.widget.commons.g.card_header_dls});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, A, null);
        in.swiggy.android.widget.commons.databinding.c cVar = (in.swiggy.android.widget.commons.databinding.c) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = cVar;
        this.x = linearLayout;
        this.z = -1L;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        ((LinearLayout) objArrX[0]).setTag(null);
        linearLayout.setTag(null);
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
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.g) obj;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        float top;
        float bottom;
        in.swiggy.android.commonsui.view.decorations.d dVar;
        Map map;
        in.swiggy.android.widget.commons.cardheader.b bVar;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        String str;
        float f2;
        Map map2;
        in.swiggy.android.commonsui.view.decorations.d dVar2;
        Padding padding;
        boolean z;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.g gVar2 = this.y;
        long j4 = 6 & j2;
        boolean z2 = false;
        int i3 = 0;
        float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            if (gVar2 != null) {
                i3 = gVar2.f54711c;
                z = gVar2.f54714f;
                dVar2 = gVar2.f54713e;
                bVar = gVar2.b;
                gVar = gVar2.f54710a;
                padding = gVar2.f54712d;
                str = gVar2.f54715g;
                map2 = gVar2.f54716h;
            } else {
                map2 = null;
                dVar2 = null;
                bVar = null;
                gVar = null;
                padding = null;
                str = null;
                z = false;
            }
            if (padding != null) {
                left = padding.getLeft();
                bottom = padding.getBottom();
                float right = padding.getRight();
                top = padding.getTop();
                in.swiggy.android.commonsui.view.decorations.d dVar3 = dVar2;
                map = map2;
                i2 = i3;
                z2 = z;
                f2 = right;
                j3 = 0;
                dVar = dVar3;
            } else {
                top = 0.0f;
                bottom = 0.0f;
                dVar = dVar2;
                map = map2;
                i2 = i3;
                z2 = z;
            }
            if (j4 != 0) {
                this.w.e0(Boolean.valueOf(z2));
                this.w.f0(gVar);
                this.w.Z(bVar);
                in.swiggy.android.network.interceptors.v.E(this.x, left);
                in.swiggy.android.network.interceptors.v.F(this.x, top);
                in.swiggy.android.network.interceptors.v.B(this.x, f2);
                in.swiggy.android.network.interceptors.v.A(this.x, bottom);
                in.swiggy.android.listingkit.e.h(this.x, str, map, i2, dVar);
            }
            if ((j2 & 4) != j3) {
                this.w.c0(Boolean.FALSE);
            }
            this.w.h();
        }
        i2 = 0;
        top = 0.0f;
        bottom = 0.0f;
        dVar = null;
        map = null;
        bVar = null;
        gVar = null;
        str = null;
        f2 = bottom;
        if (j4 != 0) {
            this.w.e0(Boolean.valueOf(z2));
            this.w.f0(gVar);
            this.w.Z(bVar);
            in.swiggy.android.network.interceptors.v.E(this.x, left);
            in.swiggy.android.network.interceptors.v.F(this.x, top);
            in.swiggy.android.network.interceptors.v.B(this.x, f2);
            in.swiggy.android.network.interceptors.v.A(this.x, bottom);
            in.swiggy.android.listingkit.e.h(this.x, str, map, i2, dVar);
        }
        if ((j2 & 4) != j3) {
            this.w.c0(Boolean.FALSE);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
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
            this.z = 4L;
        }
        this.w.t();
        C();
    }
}
