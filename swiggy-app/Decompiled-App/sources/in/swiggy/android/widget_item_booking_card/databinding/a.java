package in.swiggy.android.widget_item_booking_card.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.widget.commons.databinding.c;
import in.swiggy.android.widget.commons.g;
import in.swiggy.dls.componentkit.deals.DealInfoCard;
import in.swiggy.dls.componentkit.deals.datamodels.b;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final DealInfoCard w;
    public final c x;
    public in.swiggy.android.widget_item_booking_card.a y;
    public in.swiggy.android.splash_revamped.databinding.c z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        B = zVar;
        zVar.Q(0, new String[]{"card_header_dls"}, new int[]{2}, new int[]{g.card_header_dls});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, B, null);
        DealInfoCard dealInfoCard = (DealInfoCard) objArrX[1];
        c cVar = (c) objArrX[2];
        this.w = dealInfoCard;
        this.x = cVar;
        this.A = -1L;
        dealInfoCard.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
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
            this.A |= 1;
        }
        return true;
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
        this.y = (in.swiggy.android.widget_item_booking_card.a) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        b bVarF0;
        in.swiggy.android.widget.commons.cardheader.b bVarM0;
        in.swiggy.android.widget.commons.cardheader.g gVar;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        boolean z2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.widget_item_booking_card.a aVar = this.y;
        long j3 = j2 & 6;
        if (j3 == 0 || aVar == null) {
            z = false;
            bVarF0 = null;
            bVarM0 = null;
            gVar = null;
            cVar = null;
            z2 = false;
        } else {
            bVarF0 = aVar.F0();
            bVarM0 = aVar.M0();
            gVar = (in.swiggy.android.widget.commons.cardheader.g) aVar.r.getF87262a();
            cVar = this.z;
            if (cVar == null) {
                cVar = new in.swiggy.android.splash_revamped.databinding.c(29);
                this.z = cVar;
            }
            cVar.b = aVar;
            z = aVar.s;
            z2 = aVar.u;
        }
        if (j3 != 0) {
            this.w.setDataModel(bVarF0);
            this.x.Z(bVarM0);
            com.facebook.appevents.c.o0(this.x.f10142e, cVar);
            this.x.d0(Boolean.valueOf(z2));
            this.x.e0(Boolean.valueOf(z));
            this.x.f0(gVar);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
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
            this.A = 4L;
        }
        this.x.t();
        C();
    }
}
