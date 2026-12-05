package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends androidx.databinding.z {
    public static final SparseIntArray K;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public final DlsTextView H;
    public in.swiggy.android.feature.menuv2.viewmodel.shimmer.b I;
    public long J;
    public final View w;
    public final View x;
    public final AppCompatImageView y;
    public final DLSLottieAnimationView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.shimmer_layout_root, 4);
        sparseIntArray.put(in.swiggy.android.menupage.i.menu_shimmer_layout, 5);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_bg, 6);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card, 7);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_name, 8);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_cuisine, 9);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_outlet, 10);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_address, 11);
        sparseIntArray.put(in.swiggy.android.menupage.i.offer_widget, 12);
        sparseIntArray.put(in.swiggy.android.menupage.i.filter1, 13);
        sparseIntArray.put(in.swiggy.android.menupage.i.filter2, 14);
        sparseIntArray.put(in.swiggy.android.menupage.i.shimmer_asset, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 16, null, K);
        View view2 = (View) objArrX[13];
        View view3 = (View) objArrX[14];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        View view4 = (View) objArrX[12];
        View view5 = (View) objArrX[6];
        View view6 = (View) objArrX[7];
        View view7 = (View) objArrX[11];
        View view8 = (View) objArrX[9];
        View view9 = (View) objArrX[8];
        View view10 = (View) objArrX[10];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = view2;
        this.x = view3;
        this.y = appCompatImageView;
        this.z = dLSLottieAnimationView;
        this.A = view4;
        this.B = view5;
        this.C = view6;
        this.D = view7;
        this.E = view8;
        this.F = view9;
        this.G = view10;
        this.H = dlsTextView;
        this.J = -1L;
        appCompatImageView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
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
        this.I = (in.swiggy.android.feature.menuv2.viewmodel.shimmer.b) obj;
        synchronized (this) {
            this.J |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean zBooleanValue;
        String str;
        boolean zBooleanValue2;
        String str2;
        String str3;
        String str4;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.feature.menuv2.viewmodel.shimmer.b bVar = this.I;
        long j3 = 3 & j2;
        if (j3 == 0 || bVar == null) {
            zBooleanValue = false;
            str = null;
            zBooleanValue2 = false;
            str2 = null;
            str3 = null;
            str4 = null;
        } else {
            zBooleanValue = ((Boolean) bVar.f49613g.getF87262a()).booleanValue();
            str = (String) bVar.f49617k.getF87262a();
            zBooleanValue2 = ((Boolean) bVar.f49615i.getF87262a()).booleanValue();
            str3 = (String) bVar.f49616j.getF87262a();
            str4 = (String) bVar.f49614h.getF87262a();
            str2 = (String) bVar.f49612f.getF87262a();
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.y, zBooleanValue);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str4);
            com.facebook.appevents.c.z0(this.z, zBooleanValue2);
            in.swiggy.android.commonsui.bindingadapters.u.y(str3, this.z, str2);
            com.bumptech.glide.d.y0(this.H, str);
        }
        if ((j2 & 2) != 0) {
            this.z.setIsInForeground(true);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 2L;
        }
        C();
    }
}
