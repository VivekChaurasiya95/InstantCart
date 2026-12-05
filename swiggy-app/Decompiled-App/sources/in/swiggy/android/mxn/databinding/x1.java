package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.textview.MaterialTextView;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class x1 extends androidx.databinding.z implements in.swiggy.android.mxn.generated.callback.a {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final AppCompatImageView B;
    public in.swiggy.android.mxn.feature.home.timebound.a C;
    public final c1 D;
    public long E;
    public final ConstraintLayout w;
    public final DlsTextView x;
    public final MaterialTextView y;
    public final Guideline z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.linear_layout, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        MaterialTextView materialTextView = (MaterialTextView) objArrX[4];
        Guideline guideline = (Guideline) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.w = constraintLayout;
        this.x = dlsTextView;
        this.y = materialTextView;
        this.z = guideline;
        this.A = dlsTextView2;
        this.B = appCompatImageView;
        this.E = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        materialTextView.setTag(null);
        guideline.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        K(view);
        this.D = new c1(this, 10);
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
        this.C = (in.swiggy.android.mxn.feature.home.timebound.a) obj;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.mxn.generated.callback.a
    public final Unit a() {
        in.swiggy.android.mxn.feature.home.timebound.a aVar = this.C;
        if (aVar != null) {
            aVar.f59050k.d(aVar.f59050k.i(aVar.o, "click-DMWS-store-offer", "-", "-", aVar.f69572d, aVar.y));
            in.swiggy.android.mndutils.interfaces.p.d(aVar.p, "swiggy://stores/instamart?v=1", null, 6);
        }
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float f2;
        String str;
        int i2;
        int i3;
        String str2;
        String strF;
        String str3;
        String str4;
        float f3;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.mxn.feature.home.timebound.a aVar = this.C;
        long j3 = 3 & j2;
        if (j3 == 0 || aVar == null) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            str = null;
            i2 = 0;
            i3 = 0;
            str2 = null;
            strF = null;
            str3 = null;
            str4 = null;
            f3 = 0.0f;
        } else {
            str = aVar.v;
            float f4 = aVar.q;
            String str5 = aVar.x;
            i2 = aVar.f59052m;
            i3 = aVar.f59051l;
            strF = in.swiggy.android.commons.utils.contextservice.c.f(aVar.n, i2, i3, aVar.t.e(), null, aVar.z, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            str3 = aVar.u;
            str4 = aVar.w;
            f2 = aVar.r;
            str2 = str5;
            f3 = f4;
        }
        long j4 = j2 & 2;
        int i4 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceDiscountSubtext : 0;
        if (j3 != 0) {
            kotlin.jvm.internal.m.k0(i3, this.w);
            kotlin.jvm.internal.m.c0(i2, this.w);
            com.bumptech.glide.d.y0(this.x, str);
            com.bumptech.glide.d.y0(this.y, str2);
            MaterialTextView materialTextView = this.y;
            materialTextView.getClass();
            if (str4 != null) {
                try {
                    materialTextView.setTextColor(com.facebook.appevents.internal.e.Q(str4, 0));
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("BindingAdapters", e2);
                }
            }
            Guideline guideline = this.z;
            guideline.getClass();
            ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
            layoutParams.getClass();
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            eVar.b = (int) f3;
            guideline.setLayoutParams(eVar);
            kotlin.jvm.internal.m.i0(this.A, f2);
            com.bumptech.glide.d.y0(this.A, str3);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.B, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.B, i2);
            com.google.android.play.core.splitinstall.l.K(this.B, strF, BucketKey$BucketKeyValue.PASSIVE);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.o0(this.w, this.D);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 2L;
        }
        C();
    }
}
