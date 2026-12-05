package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.apputils.ScreenConfiguration;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class j5 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final DlsTextView A;
    public in.swiggy.android.mvvm.viewmodels.address.a B;
    public ScreenConfiguration C;
    public final LinearLayout D;
    public i5 E;
    public i5 F;
    public long G;
    public final DlsTextView w;
    public final ImageView x;
    public final ConstraintLayout y;
    public final MaterialCardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_icon, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, H);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        ImageView imageView = (ImageView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        this.w = dlsTextView;
        this.x = imageView;
        this.y = constraintLayout;
        this.z = materialCardView;
        this.A = dlsTextView2;
        this.G = -1L;
        dlsTextView.setTag(null);
        imageView.setTag(null);
        constraintLayout.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.D = linearLayout;
        linearLayout.setTag(null);
        materialCardView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.mvvm.viewmodels.address.a) obj);
            return true;
        }
        if (161 != i2) {
            return false;
        }
        Z((ScreenConfiguration) obj);
        return true;
    }

    public final void Z(ScreenConfiguration screenConfiguration) {
        this.C = screenConfiguration;
        synchronized (this) {
            this.G |= 2;
        }
        c(161);
        C();
    }

    public final void a0(in.swiggy.android.mvvm.viewmodels.address.a aVar) {
        this.B = aVar;
        synchronized (this) {
            this.G |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        i5 i5Var;
        boolean z;
        boolean z2;
        long j3;
        boolean f30254g;
        boolean z3;
        boolean z4;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.address.a aVar = this.B;
        ScreenConfiguration screenConfiguration = this.C;
        long j4 = j2 & 7;
        i5 i5Var2 = null;
        if (j4 != 0) {
            if ((j2 & 5) == 0 || aVar == null) {
                i5Var = null;
                z2 = false;
            } else {
                i5 i5Var3 = this.E;
                if (i5Var3 == null) {
                    i5Var3 = new i5(1);
                    this.E = i5Var3;
                }
                i5Var2 = i5Var3;
                i5Var2.b = aVar;
                i5Var = this.F;
                if (i5Var == null) {
                    i5Var = new i5(0);
                    this.F = i5Var;
                }
                i5Var.b = aVar;
                z2 = aVar.f58030d;
            }
            z = aVar != null ? aVar.f58030d : false;
            if (j4 != 0) {
                j2 = z ? j2 | 16 : j2 | 8;
            }
        } else {
            i5Var = null;
            z = false;
            z2 = false;
        }
        long j5 = j2 & 6;
        if (j5 == 0 || screenConfiguration == null) {
            j3 = 7;
            f30254g = false;
        } else {
            f30254g = screenConfiguration.getF30254g();
            j3 = 7;
        }
        if ((16 & j2) != 0) {
            z3 = !(screenConfiguration != null ? screenConfiguration.getF30244e() : false);
        } else {
            z3 = false;
        }
        long j6 = j2 & j3;
        if (j6 != 0) {
            z4 = z ? z3 : false;
        } else {
            z4 = false;
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0(this.w, f30254g);
        }
        if ((4 & j2) != 0) {
            DlsTextView dlsTextView = this.w;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.commonapp.m.sel_del_loc_low), null, null, null, null);
            ImageView imageView = this.x;
            com.facebook.appevents.c.W(imageView, null, imageView.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
            DlsTextView dlsTextView2 = this.A;
            com.facebook.appevents.c.W(dlsTextView2, dlsTextView2.getResources().getString(in.swiggy.android.commonapp.m.map_search_hint), null, null, null, null);
        }
        if ((j2 & 5) != 0) {
            com.facebook.appevents.c.o0(this.x, i5Var2);
            com.facebook.appevents.c.o0(this.y, i5Var);
            com.facebook.appevents.c.z0(this.z, z2);
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.D, z4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 4L;
        }
        C();
    }
}
