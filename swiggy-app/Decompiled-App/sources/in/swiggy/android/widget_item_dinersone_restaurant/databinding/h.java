package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.widget_item_dinersone_restaurant.q;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import in.swiggy.android.widget_item_dinersone_restaurant.y;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends z {
    public static final androidx.work.impl.model.z C;
    public f A;
    public long B;
    public final NormalButton w;
    public final g x;
    public q y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        C = zVar;
        zVar.Q(0, new String[]{"item_generic_dinersone_rx_mini"}, new int[]{2}, new int[]{x.item_generic_dinersone_rx_mini});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, C, null);
        NormalButton normalButton = (NormalButton) objArrX[1];
        g gVar2 = (g) objArrX[2];
        this.w = normalButton;
        this.x = gVar2;
        this.B = -1L;
        normalButton.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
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
            this.B |= 1;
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
        this.y = (q) obj;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        int iIntValue;
        f fVar;
        String str2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        q qVar = this.y;
        long j3 = 6 & j2;
        if (j3 == 0 || qVar == null) {
            str = null;
            iIntValue = 0;
            fVar = null;
            str2 = null;
        } else {
            str = (String) qVar.J.getF87262a();
            fVar = this.A;
            if (fVar == null) {
                fVar = new f(1);
                this.A = fVar;
            }
            fVar.b = qVar;
            iIntValue = ((Number) qVar.Q.getF87262a()).intValue();
            str2 = qVar.W;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            com.facebook.appevents.c.o0(this.w, fVar);
            com.facebook.appevents.c.l0(this.z, iIntValue);
            this.x.Z(qVar);
            if (z.p >= 4) {
                this.w.setContentDescription(str2);
            }
        }
        if ((j2 & 4) != 0) {
            this.w.setButtonType(ButtonType.Secondary);
            this.w.setButtonSize(NormalButtonSize.Small);
            NormalButton normalButton = this.w;
            com.facebook.appevents.c.W(normalButton, null, normalButton.getResources().getString(y.accessibility_role_button), null, null, null);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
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
            this.B = 4L;
        }
        this.x.t();
        C();
    }
}
