package in.swiggy.android.widget.rxcards.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends z {
    public final SwiggyTextView w;
    public final SwiggyTextView x;
    public in.swiggy.android.widget.commons.offers.b y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[1];
        this.w = swiggyTextView;
        this.x = swiggyTextView2;
        this.z = -1L;
        constraintLayout.setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.commons.offers.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.offers.b bVar) {
        this.y = bVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Font font;
        int iN;
        boolean z;
        int iN2;
        String str;
        Font font2;
        String str2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.commons.offers.b bVar = this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || bVar == null) {
            font = null;
            iN = 0;
            z = false;
            iN2 = 0;
            str = null;
            font2 = null;
            str2 = null;
        } else {
            font = !bVar.f69608e ? Font.DLSGilroyBold : Font.DLSGilroyRegular;
            iN = bVar.b.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            z = bVar.r;
            font2 = bVar.q;
            str2 = bVar.f69612i;
            boolean z2 = bVar.f69608e;
            in.swiggy.android.mvvm.services.k kVar = bVar.b;
            iN2 = !z2 ? kVar.n(bVar.f69607d) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
            str = bVar.f69611h;
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.w, font2);
            com.bumptech.glide.d.y0(this.w, str);
            this.w.setTextSize(0, iN2);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.x, font);
            com.bumptech.glide.d.y0(this.x, str2);
            this.x.setTextSize(0, iN);
            com.facebook.appevents.c.z0(this.x, z);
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
            this.z = 2L;
        }
        C();
    }
}
