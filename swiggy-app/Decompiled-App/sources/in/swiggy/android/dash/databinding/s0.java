package in.swiggy.android.dash.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 extends r0 {
    public static final androidx.work.impl.model.z P;
    public long O;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(17);
        P = zVar;
        zVar.Q(0, new String[]{"refund_delayed_message_bar"}, new int[]{16}, new int[]{in.swiggy.android.dash.i.refund_delayed_message_bar});
        zVar.Q(1, new String[]{"status_processing_layout", "status_completed_layout"}, new int[]{14, 15}, new int[]{in.swiggy.android.dash.i.status_processing_layout, in.swiggy.android.dash.i.status_completed_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 17, P, null);
        super(gVar, view, (RelativeLayout) objArrX[6], (View) objArrX[13], (DlsTextView) objArrX[10], (DlsTextView) objArrX[8], (DlsTextView) objArrX[12], (DlsTextView) objArrX[11], (q0) objArrX[16], (z0) objArrX[15], (a1) objArrX[14], (DlsTextView) objArrX[2], (LinearLayout) objArrX[0], (RelativeLayout) objArrX[1], (RelativeLayout) objArrX[9], (RelativeLayout) objArrX[3], (DlsTextView) objArrX[5], (DlsTextView) objArrX[4], (DlsTextView) objArrX[7]);
        this.O = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        q0 q0Var = this.C;
        if (q0Var != null) {
            q0Var.f10148k = this;
        }
        z0 z0Var = this.D;
        if (z0Var != null) {
            z0Var.f10148k = this;
        }
        a1 a1Var = this.E;
        if (a1Var != null) {
            a1Var.f10148k = this;
        }
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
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
                this.O |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.O |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.O |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.N = (in.swiggy.android.dash.orderdetails.refund.e) obj;
        synchronized (this) {
            this.O |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        long j4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z5;
        in.swiggy.android.tejas.feature.order.refund.b.a aVar;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String heading;
        synchronized (this) {
            j2 = this.O;
            j3 = 0;
            this.O = 0L;
        }
        in.swiggy.android.dash.orderdetails.refund.e eVar = this.N;
        long j5 = 24;
        long j6 = j2 & 24;
        boolean z6 = false;
        String str14 = null;
        if (j6 != 0) {
            if (eVar != null) {
                boolean z7 = eVar.f40862h;
                boolean z8 = eVar.f40861g;
                str10 = eVar.f40864j;
                str11 = eVar.f40863i;
                str6 = eVar.f40860f;
                str12 = eVar.f40858d;
                boolean z9 = eVar.f40857c;
                aVar = eVar.f40856a;
                str9 = eVar.f40865k;
                z3 = eVar.b;
                z4 = z9;
                z5 = z7;
                z6 = z8;
            } else {
                z5 = false;
                z3 = false;
                z4 = false;
                aVar = null;
                str9 = null;
                str10 = null;
                str11 = null;
                str6 = null;
                str12 = null;
            }
            if (j6 != 0) {
                j2 |= z6 ? 64L : 32L;
            }
            f2 = z6 ? 0.6f : 1.0f;
            boolean z10 = !z3;
            if (aVar != null) {
                String paymentMethodDisplayName = aVar.getPaymentMethodDisplayName();
                String amount = aVar.getAmount();
                heading = aVar.getHeading();
                str13 = paymentMethodDisplayName;
                str14 = amount;
            } else {
                str13 = null;
                heading = null;
            }
            long j7 = j2;
            StringBuilder sb = new StringBuilder();
            boolean z11 = z5;
            sb.append(this.A.getResources().getString(in.swiggy.android.commonsui.ui.n.rupee_symbol));
            sb.append(str14);
            String string = sb.toString();
            z = z6;
            str = this.K.getResources().getString(in.swiggy.android.commonsui.ui.n.rupee_symbol) + str14;
            str2 = str11;
            str8 = str12;
            z6 = z10;
            str7 = heading;
            j4 = j7;
            str14 = str9;
            str5 = str10;
            str4 = string;
            str3 = str13;
            z2 = z11;
        } else {
            j3 = 0;
            j5 = 24;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            j4 = j2;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        if ((j4 & j5) != j3) {
            com.google.android.gms.common.wrappers.b.e(this.w, z6);
            com.google.android.gms.common.wrappers.b.e(this.x, z6);
            com.bumptech.glide.d.y0(this.y, str14);
            com.bumptech.glide.d.y0(this.z, str3);
            com.bumptech.glide.d.y0(this.A, str4);
            com.bumptech.glide.d.y0(this.B, str5);
            this.B.setAlpha(f2);
            androidx.camera.core.impl.utils.executor.i.g0(this.B, z);
            com.google.android.gms.common.wrappers.b.e(this.C.f10142e, z);
            this.C.Z(eVar);
            com.google.android.gms.common.wrappers.b.e(this.D.f10142e, z4);
            com.google.android.gms.common.wrappers.b.e(this.E.f10142e, z2);
            this.E.Z(str6);
            com.bumptech.glide.d.y0(this.F, str7);
            com.google.android.gms.common.wrappers.b.e(this.I, z6);
            com.google.android.gms.common.wrappers.b.e(this.J, z3);
            com.bumptech.glide.d.y0(this.K, str);
            com.bumptech.glide.d.y0(this.L, str2);
            com.bumptech.glide.d.y0(this.M, str8);
        }
        this.E.h();
        this.D.h();
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.E.p() || this.D.p() || this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 16L;
        }
        this.E.t();
        this.D.t();
        this.C.t();
        C();
    }
}
