package in.swiggy.android.dynamicwidget.shared.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dynamicwidget.shared.c;
import in.swiggy.android.mxn.feature.dynamicwidget.e;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z A;
    public final LinearLayout w;
    public e x;
    public final a y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        A = zVar;
        zVar.Q(0, new String[]{"grid_dynamic_widget_card"}, new int[]{1}, new int[]{c.grid_dynamic_widget_card});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, A, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = linearLayout;
        this.z = -1L;
        linearLayout.setTag(null);
        a aVar = (a) objArrX[1];
        this.y = aVar;
        if (aVar != null) {
            aVar.f10148k = this;
        }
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
        Z((e) obj);
        return true;
    }

    public final void Z(e eVar) {
        this.x = eVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String altTextCta;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        e eVar = this.x;
        long j3 = j2 & 3;
        String altText = null;
        if (j3 == 0) {
            altTextCta = null;
        } else {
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
            if (z.p >= 4) {
                this.w.setContentDescription(altText);
            }
            com.facebook.appevents.c.W(this.w, altTextCta, null, null, null, null);
            this.y.Z(eVar);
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
