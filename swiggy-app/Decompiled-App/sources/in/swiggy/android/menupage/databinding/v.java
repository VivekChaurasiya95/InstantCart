package in.swiggy.android.menupage.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends androidx.databinding.z {
    public static final androidx.work.impl.model.z C;
    public q A;
    public long B;
    public final p w;
    public final LinearLayout x;
    public final DlsTextView y;
    public in.swiggy.android.mvvm.viewmodels.k z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        C = zVar;
        zVar.Q(0, new String[]{"layout_cart_crouton_v4"}, new int[]{2}, new int[]{in.swiggy.android.menupage.j.layout_cart_crouton_v4});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, C, null);
        p pVar = (p) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = pVar;
        this.x = linearLayout;
        this.y = dlsTextView;
        this.B = -1L;
        if (pVar != null) {
            pVar.f10148k = this;
        }
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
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
            this.B |= 8;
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
        Z((in.swiggy.android.mvvm.viewmodels.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mvvm.viewmodels.k kVar) {
        R(1, kVar);
        this.z = kVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[PHI: r2
  0x0042: PHI (r2v3 long) = (r2v0 long), (r2v5 long) binds: [B:9:0x001f, B:22:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String string;
        q qVar;
        int i2;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.k kVar = this.z;
        int i3 = 0;
        if ((23 & j2) != 0) {
            long j4 = j2 & 19;
            if (j4 == 0) {
                i2 = 0;
            } else {
                ObservableBoolean observableBoolean = kVar != null ? kVar.H : null;
                R(0, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j4 != 0) {
                    j2 |= z ? 64L : 32L;
                }
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            if ((j2 & 22) != 0) {
                ObservableInt observableInt = kVar != null ? kVar.G : null;
                R(2, observableInt);
                string = this.y.getResources().getString(in.swiggy.android.menupage.k.menu_view_all_carts, Integer.valueOf(observableInt != null ? observableInt.b : 0));
            } else {
                string = null;
            }
            if ((j2 & 18) == j3 || kVar == null) {
                i3 = i2;
                qVar = null;
            } else {
                qVar = this.A;
                if (qVar == null) {
                    qVar = new q(1);
                    this.A = qVar;
                }
                qVar.b = kVar;
                i3 = i2;
            }
        } else {
            j3 = 0;
            string = null;
            qVar = null;
        }
        if ((j2 & 18) != j3) {
            this.w.Z(kVar);
            androidx.transition.h.S(this.y, Haptic.Weak, qVar);
        }
        if ((16 & j2) != j3) {
            com.facebook.appevents.c.o0(this.x, null);
            com.facebook.appevents.cloudbridge.c.F(this.y);
            DlsTextView dlsTextView = this.y;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
        }
        if ((j2 & 22) != j3) {
            if (androidx.databinding.z.p >= 4) {
                this.y.setContentDescription(string);
            }
            com.bumptech.glide.d.y0(this.y, string);
        }
        if ((j2 & 19) != j3) {
            kotlin.jvm.internal.m.d(this.y, i3);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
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
            this.B = 16L;
        }
        this.w.t();
        C();
    }
}
