package in.swiggy.android.widget.item.meals.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.mxn.feature.dynamicwidget.e;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.widget.item.meals.c;
import in.swiggy.android.widget.item.meals.i;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public static final androidx.work.impl.model.z A;
    public c w;
    public final b x;
    public final LinearLayout y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        A = zVar;
        zVar.Q(0, new String[]{"grid_meal_item"}, new int[]{1}, new int[]{i.grid_meal_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, A, null);
        this.z = -1L;
        b bVar = (b) objArrX[1];
        this.x = bVar;
        if (bVar != null) {
            bVar.f10148k = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.y = linearLayout;
        linearLayout.setTag(null);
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
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.w = (c) obj;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String altTextCta;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        c cVar = this.w;
        long j3 = j2 & 3;
        String altText = null;
        if (j3 == 0) {
            altTextCta = null;
        } else {
            e eVar = cVar != null ? cVar.f74515a : null;
            DynamicCreativeConfig dynamicCreativeConfig = eVar != null ? eVar.f58776k : null;
            AccessibilityData accessibility = dynamicCreativeConfig != null ? dynamicCreativeConfig.getAccessibility() : null;
            if (accessibility != null) {
                altTextCta = accessibility.getAltTextCta();
                altText = accessibility.getAltText();
            } else {
                altTextCta = null;
            }
        }
        if (j3 != 0) {
            this.x.Z(cVar);
            com.facebook.appevents.c.W(this.y, altTextCta, null, null, null, null);
            if (z.p >= 4) {
                this.y.setContentDescription(altText);
            }
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.x.p();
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
        this.x.t();
        C();
    }
}
