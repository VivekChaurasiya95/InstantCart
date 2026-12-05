package in.swiggy.android.dish.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final in.swiggy.android.widget.restaurant.commons.databinding.q C;
    public final DlsTextView D;
    public final DlsTextView E;
    public in.swiggy.android.widget.restaurant.commons.k F;
    public long G;
    public final ImageView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        H = zVar;
        zVar.Q(0, new String[]{"search_repeat_restaurant_rating"}, new int[]{8}, new int[]{in.swiggy.android.widget.restaurant.commons.f.search_repeat_restaurant_rating});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, H, null);
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        in.swiggy.android.widget.restaurant.commons.databinding.q qVar = (in.swiggy.android.widget.restaurant.commons.databinding.q) objArrX[8];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = appCompatImageView;
        this.B = dlsTextView3;
        this.C = qVar;
        this.D = dlsTextView4;
        this.E = dlsTextView5;
        this.G = -1L;
        imageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView3.setTag(null);
        if (qVar != null) {
            qVar.f10148k = this;
        }
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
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
            this.G |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.F = kVar;
        synchronized (this) {
            this.G |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        String str;
        String str2;
        Function0 function0;
        String str3;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        String strO;
        boolean z2;
        boolean z3;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        Restaurant restaurant;
        boolean z4;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.F;
        long j3 = j2 & 6;
        boolean z5 = false;
        if (j3 != 0) {
            if (kVar != null) {
                z3 = kVar.U;
                str2 = kVar.n;
                function0 = kVar.b;
                str3 = kVar.f77218m;
                bVar = kVar.T;
                restaurant = kVar.f77207a;
                mVar = kVar.u;
            } else {
                z3 = false;
                mVar = null;
                str2 = null;
                function0 = null;
                str3 = null;
                bVar = null;
                restaurant = null;
            }
            int length = str2 != null ? str2.length() : 0;
            strO = restaurant != null ? restaurant.o() : null;
            if (mVar != null) {
                z4 = mVar.f77224f;
                str = mVar.f77223e;
            } else {
                str = null;
                z4 = false;
            }
            boolean z6 = z4;
            z2 = length > 0;
            z5 = z3;
            z = z6;
        } else {
            z = false;
            str = null;
            str2 = null;
            function0 = null;
            str3 = null;
            bVar = null;
            strO = null;
            z2 = false;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z5);
            com.facebook.appevents.c.o0(this.x, function0);
            com.bumptech.glide.d.y0(this.y, str2);
            com.facebook.appevents.c.z0(this.y, z2);
            com.bumptech.glide.d.y0(this.z, str);
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.z0(this.A, z);
            com.facebook.appevents.c.z0(this.B, z2);
            this.C.Z(bVar);
            com.bumptech.glide.d.y0(this.D, strO);
            com.bumptech.glide.d.y0(this.E, str3);
            if (androidx.databinding.z.p >= 4) {
                this.E.setContentDescription(str3);
            }
        }
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.C.p();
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
        this.C.t();
        C();
    }
}
