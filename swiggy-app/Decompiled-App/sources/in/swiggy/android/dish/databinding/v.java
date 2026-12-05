package in.swiggy.android.dish.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.servesize.ServeSizeWidget;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final DlsStrikethroughTextView A;
    public final ConstraintLayout B;
    public final DlsTextView C;
    public final ServeSizeWidget D;
    public final DlsStrikethroughTextView E;
    public final AppCompatImageView F;
    public in.swiggy.android.dish.dishviewmodels.q G;
    public long H;
    public final DlsTextView w;
    public final DlsTextView x;
    public final View y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.item_price_layout, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, I);
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[10];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[6];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[4];
        ServeSizeWidget serveSizeWidget = (ServeSizeWidget) objArrX[3];
        DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = view2;
        this.z = dlsTextView3;
        this.A = dlsStrikethroughTextView;
        this.B = constraintLayout2;
        this.C = dlsTextView4;
        this.D = serveSizeWidget;
        this.E = dlsStrikethroughTextView2;
        this.F = appCompatImageView;
        this.H = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
        dlsTextView3.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView4.setTag(null);
        serveSizeWidget.setTag(null);
        dlsStrikethroughTextView2.setTag(null);
        appCompatImageView.setTag(null);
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
                this.H |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.dish.dishviewmodels.q) obj;
        synchronized (this) {
            this.H |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        String str2;
        String str3;
        String str4;
        Spanned spanned;
        String str5;
        boolean z5;
        boolean z6;
        synchronized (this) {
            j2 = this.H;
            j3 = 0;
            this.H = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.q qVar = this.G;
        long j6 = 12;
        boolean z7 = false;
        i = 0;
        int i3 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 12) != 0) {
                if (qVar != null) {
                    str2 = qVar.f43656g;
                    z = qVar.s;
                    str = qVar.f43660k;
                    j4 = 14;
                    str3 = qVar.y;
                    str4 = qVar.u;
                    j5 = 13;
                    spanned = qVar.f43657h;
                    z6 = qVar.f43653d;
                    z3 = qVar.t;
                    z4 = qVar.r;
                } else {
                    j4 = 14;
                    j5 = 13;
                    z = false;
                    z6 = false;
                    z3 = false;
                    z4 = false;
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    spanned = null;
                }
                z2 = !z6;
                z5 = !(str3 != null ? str3.isEmpty() : false);
            } else {
                j3 = 0;
                j6 = 12;
                j4 = 14;
                j5 = 13;
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                spanned = null;
            }
            if ((j2 & j5) == j3) {
                str5 = null;
            } else {
                ObservableField observableField = qVar != null ? qVar.w : null;
                R(0, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                } else {
                    str5 = null;
                }
            }
            if ((j2 & j4) != j3) {
                ObservableInt observableInt = qVar != null ? qVar.x : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
            i2 = i3;
            z7 = z5;
        } else {
            j3 = 0;
            j6 = 12;
            j4 = 14;
            j5 = 13;
            i2 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            spanned = null;
            str5 = null;
        }
        if ((j2 & j6) != j3) {
            DlsTextView dlsTextView = this.w;
            dlsTextView.getClass();
            in.swiggy.android.discovery.services.b0.r(dlsTextView, spanned);
            com.bumptech.glide.d.y0(this.x, str3);
            com.facebook.appevents.c.z0(this.x, z7);
            com.facebook.appevents.c.z0(this.y, z2);
            in.swiggy.android.notificationkit.processors.b.j(this.z, str2);
            com.bumptech.glide.d.y0(this.A, str);
            com.facebook.appevents.c.z0(this.B, z);
            com.bumptech.glide.d.y0(this.C, spanned);
            com.facebook.appevents.c.z0(this.C, z4);
            this.D.setDataModel((in.swiggy.dls.componentkit.menuitem.servesize.a) null);
            com.facebook.appevents.c.z0(this.E, z3);
            com.bumptech.glide.d.y0(this.E, str);
            this.F.setImageDrawable(null);
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str4);
            }
        }
        if ((8 & j2) != j3) {
            com.facebook.appevents.c.Q(this.x, true);
        }
        if ((j2 & j5) != j3 && androidx.databinding.z.p >= 4) {
            this.F.setContentDescription(str5);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.l0(this.F, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 8L;
        }
        C();
    }
}
