package in.swiggy.android.menu.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends androidx.databinding.z {
    public final DLSLottieAnimationView A;
    public final DlsTextView B;
    public in.swiggy.android.menu.header.a0 C;
    public long D;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = appCompatImageView3;
        this.z = constraintLayout;
        this.A = dLSLottieAnimationView;
        this.B = dlsTextView;
        this.D = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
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
        Z((in.swiggy.android.menu.header.a0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.a0 a0Var) {
        this.C = a0Var;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00bf  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.android.menu.header.w wVar;
        RxPersonalisationMarker rxPersonalisationMarker;
        Drawable drawable;
        String text;
        String str;
        String str2;
        String str3;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        Restaurant restaurant;
        String str4;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.menu.header.a0 a0Var = this.C;
        long j4 = 3;
        long j5 = j2 & 3;
        int i6 = 0;
        if (j5 != 0) {
            if (a0Var != null) {
                str = (String) a0Var.h0.getF87262a();
                z = a0Var.g0;
                str2 = (String) a0Var.i0.getF87262a();
                restaurant = a0Var.f55830l;
                drawable = a0Var.f0;
                str4 = (String) a0Var.j0.getF87262a();
                i3 = a0Var.k0;
                wVar = a0Var.l0;
            } else {
                wVar = null;
                restaurant = null;
                drawable = null;
                str4 = null;
                str = null;
                str2 = null;
                i3 = 0;
                z = false;
            }
            if (j5 != 0) {
                j2 |= z ? 672L : 336L;
            }
            i4 = z ? 0 : 8;
            int i7 = z ? 8 : 0;
            boolean z3 = str4 != null;
            if ((j2 & j4) != j3) {
                j2 |= z3 ? 8L : 4L;
            }
            rxPersonalisationMarker = restaurant != null ? restaurant.rxPersonalisationMarker : null;
            i5 = z3 ? 0 : 8;
            text = rxPersonalisationMarker != null ? rxPersonalisationMarker.getText() : null;
            str3 = str4;
            i2 = i7;
        } else {
            j3 = 0;
            j4 = 3;
            wVar = null;
            rxPersonalisationMarker = null;
            drawable = null;
            text = null;
            str = null;
            str2 = null;
            str3 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z = false;
        }
        if ((j2 & 512) == j3) {
            z2 = false;
        } else {
            if ((rxPersonalisationMarker != null ? rxPersonalisationMarker.getLeftIconId() : null) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        long j6 = j2 & j4;
        if (j6 != j3) {
            if (!z) {
                z2 = false;
            }
            if (j6 != j3) {
                j2 |= z2 ? 2048L : FileUtils.ONE_KB;
            }
            i6 = z2 ? 0 : 8;
        }
        if ((j2 & j4) != j3) {
            this.w.setImageDrawable(drawable);
            kotlin.jvm.internal.m.d(this.w, i2);
            com.facebook.appevents.c.o0(this.x, wVar);
            kotlin.jvm.internal.m.d(this.x, i4);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str2);
            kotlin.jvm.internal.m.d(this.y, i6);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str);
            kotlin.jvm.internal.m.Y(this.z, i3);
            kotlin.jvm.internal.m.d(this.A, i5);
            in.swiggy.android.commonsui.bindingadapters.u.v(this.A, str3, -1, 0, null, null, null, null, null, null, null, null);
            com.bumptech.glide.d.y0(this.B, text);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2L;
        }
        C();
    }
}
