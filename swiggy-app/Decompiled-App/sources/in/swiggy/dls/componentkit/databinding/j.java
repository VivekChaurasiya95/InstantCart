package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends androidx.databinding.z {
    public static final /* synthetic */ int D = 0;
    public DealRushOfferDataModel A;
    public final ConstraintLayout B;
    public long C;
    public final DlsTextView w;
    public final DlsStrikethroughTextView x;
    public final AppCompatTextView y;
    public final AppCompatTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[1];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[3];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX[4];
        this.w = dlsTextView;
        this.x = dlsStrikethroughTextView;
        this.y = appCompatTextView;
        this.z = appCompatTextView2;
        this.C = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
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
        Z((DealRushOfferDataModel) obj);
        return true;
    }

    public final void Z(DealRushOfferDataModel dealRushOfferDataModel) {
        this.A = dealRushOfferDataModel;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str4;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        DealRushOfferDataModel dealRushOfferDataModel = this.A;
        long j4 = j2 & 3;
        String str5 = null;
        boolean z6 = false;
        if (j4 != 0) {
            z2 = dealRushOfferDataModel != null;
            if (dealRushOfferDataModel != null) {
                String str6 = dealRushOfferDataModel.f80926d;
                z3 = dealRushOfferDataModel.f80927e;
                String str7 = dealRushOfferDataModel.f80924a;
                str3 = dealRushOfferDataModel.b;
                str = dealRushOfferDataModel.f80925c;
                str5 = str7;
                str4 = str6;
            } else {
                str = null;
                str4 = null;
                str3 = null;
                z3 = false;
            }
            boolean zIsEmpty = str5 != null ? str5.isEmpty() : false;
            boolean zIsEmpty2 = str != null ? str.isEmpty() : false;
            boolean z7 = !zIsEmpty;
            z4 = !zIsEmpty2;
            if (j4 != 0) {
                j2 = !zIsEmpty2 ? j2 | 8 : j2 | 4;
            }
            String str8 = str5;
            str5 = str4;
            str2 = str8;
            z = z7;
        } else {
            j3 = 0;
            str = null;
            str2 = null;
            str3 = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if ((8 & j2) != j3) {
            z5 = !(str5 != null ? str5.isEmpty() : false);
        } else {
            z5 = false;
        }
        long j5 = j2 & 3;
        if (j5 != j3 && z4) {
            z6 = z5;
        }
        if (j5 != j3) {
            com.bumptech.glide.d.y0(this.w, str3);
            in.swiggy.android.discovery.services.b0.Y(this.w, z3);
            com.bumptech.glide.d.y0(this.x, str2);
            com.google.android.gms.common.wrappers.b.e(this.x, z);
            com.google.android.gms.common.wrappers.b.e(this.B, z2);
            com.bumptech.glide.d.y0(this.y, str);
            com.google.android.gms.common.wrappers.b.e(this.y, z6);
            com.bumptech.glide.d.y0(this.z, str5);
            com.google.android.gms.common.wrappers.b.e(this.z, z6);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2L;
        }
        C();
    }
}
