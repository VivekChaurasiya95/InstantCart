package in.swiggy.android.foodcartcommons.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.feature.landing.viewmodel.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public long A;
    public final CardView w;
    public k0 x;
    public final DlsIcon y;
    public b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        CardView cardView = (CardView) objArrX[0];
        this.w = cardView;
        this.A = -1L;
        cardView.setTag(null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        this.y = dlsIcon;
        dlsIcon.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((k0) obj);
        return true;
    }

    public final void Z(k0 k0Var) {
        this.x = k0Var;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        boolean z;
        int i2;
        int iF;
        b bVar;
        int iF2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        k0 k0Var = this.x;
        long j4 = 63 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            if ((j2 & 49) != 0) {
                ObservableField observableField = k0Var != null ? k0Var.X1 : null;
                R(0, observableField);
                iF2 = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 50) != 0) {
                ObservableField observableField2 = k0Var != null ? k0Var.Y1 : null;
                R(1, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                iF = 0;
            }
            long j5 = j2 & 52;
            j3 = 56;
            if (j5 != 0) {
                ObservableBoolean observableBoolean = k0Var != null ? k0Var.f49390h : null;
                R(2, observableBoolean);
                boolean z2 = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 |= z2 ? 128L : 64L;
                }
                f3 = z2 ? 0.6f : 1.0f;
            }
            if ((j2 & 48) == 0 || k0Var == null) {
                bVar = null;
            } else {
                bVar = this.z;
                if (bVar == null) {
                    bVar = new b(1);
                    this.z = bVar;
                }
                bVar.b = k0Var;
            }
            if ((j2 & 56) == 0) {
                i2 = iF2;
                f2 = f3;
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = k0Var != null ? k0Var.D2 : null;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                    i2 = iF2;
                    f2 = f3;
                } else {
                    i2 = iF2;
                    f2 = f3;
                    z = false;
                }
            }
        } else {
            j3 = 56;
            f2 = 0.0f;
            z = false;
            i2 = 0;
            iF = 0;
            bVar = null;
        }
        if ((49 & j2) != 0) {
            this.w.setRadius(i2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((50 & j2) != 0) {
            CardView cardView = this.w;
            cardView.b(iF, cardView.getContentPaddingTop(), cardView.getContentPaddingRight(), cardView.getContentPaddingBottom());
            CardView cardView2 = this.w;
            cardView2.b(cardView2.getContentPaddingLeft(), cardView2.getContentPaddingTop(), iF, cardView2.getContentPaddingBottom());
        }
        if ((j2 & 52) != 0) {
            this.w.setAlpha(f2);
        }
        if ((j2 & 48) != 0) {
            androidx.transition.h.S(this.w, Haptic.Weak, bVar);
        }
        if ((j2 & 32) != 0) {
            DlsIcon dlsIcon = this.y;
            com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.foodcartcommons.f.action_clear_cart_content_description), this.y.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 32L;
        }
        C();
    }
}
