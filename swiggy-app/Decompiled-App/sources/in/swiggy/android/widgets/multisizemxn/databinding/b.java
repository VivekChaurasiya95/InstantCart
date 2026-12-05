package in.swiggy.android.widgets.multisizemxn.databinding;

import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.mxn.feature.dynamicwidget.e;
import in.swiggy.android.widget.multisizemxn.item.h;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z A;
    public final MaterialCardView w;
    public h x;
    public final in.swiggy.android.dynamicwidget.shared.databinding.b y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        A = zVar;
        zVar.Q(0, new String[]{"grid_dynamic_widget_card_wrapper"}, new int[]{1}, new int[]{in.swiggy.android.dynamicwidget.shared.c.grid_dynamic_widget_card_wrapper});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, A, null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.w = materialCardView;
        this.z = -1L;
        in.swiggy.android.dynamicwidget.shared.databinding.b bVar = (in.swiggy.android.dynamicwidget.shared.databinding.b) objArrX[1];
        this.y = bVar;
        if (bVar != null) {
            bVar.f10148k = this;
        }
        materialCardView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (h) obj;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float f2;
        e eVar;
        float f3;
        float f4;
        float f5;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        h hVar = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || hVar == null) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            eVar = null;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
        } else {
            f2 = hVar.f75946f;
            f3 = hVar.f75945e;
            f4 = hVar.f75947g;
            eVar = hVar.f75948h;
            f5 = hVar.f75944d;
        }
        if (j3 != 0) {
            this.y.Z(eVar);
            androidx.compose.foundation.text.contextmenu.internal.z.M(this.w, Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f2), null, null);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.y.p();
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
        this.y.t();
        C();
    }
}
