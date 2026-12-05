package in.swiggy.android.dodineoutwidgets.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends androidx.databinding.z implements in.swiggy.android.dodineoutwidgets.generated.callback.a {
    public final DlsTextView A;
    public final LinearLayout B;
    public final ImageView C;
    public final DlsTextView D;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b E;
    public final w0 F;
    public long G;
    public final ConstraintLayout w;
    public final FrameLayout x;
    public final ImageView y;
    public final ImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        ImageView imageView = (ImageView) objArrX[4];
        ImageView imageView2 = (ImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        ImageView imageView3 = (ImageView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = constraintLayout;
        this.x = frameLayout;
        this.y = imageView;
        this.z = imageView2;
        this.A = dlsTextView;
        this.B = linearLayout;
        this.C = imageView3;
        this.D = dlsTextView2;
        this.G = -1L;
        constraintLayout.setTag(null);
        frameLayout.setTag(null);
        imageView.setTag(null);
        imageView2.setTag(null);
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
        imageView3.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        this.F = new w0(this, 10);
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
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b bVar) {
        this.E = bVar;
        synchronized (this) {
            this.G |= 1;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.dodineoutwidgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b bVar = this.E;
        if (bVar == null) {
            return null;
        }
        bVar.f46896a.invoke(bVar.f46905k);
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        TextStyleV2 textStyleV2;
        String str;
        TextColor textColor;
        TextStyleV2 textStyleV3;
        String str2;
        String str3;
        long j4;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        TextColor textColor2;
        TextColor textColor3;
        TextStyleV2 textStyleV4;
        String str4;
        String str5;
        boolean z2;
        boolean z3;
        int i13;
        int i14;
        boolean z4;
        boolean z5;
        boolean z6;
        int i15;
        boolean z7;
        int i16;
        boolean z8;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.b bVar = this.E;
        long j5 = 3;
        long j6 = j2 & 3;
        String str6 = null;
        if (j6 != 0) {
            if (bVar != null) {
                str6 = bVar.b;
                boolean z9 = bVar.o;
                boolean z10 = bVar.n;
                textColor3 = bVar.s;
                boolean z11 = bVar.q;
                textStyleV4 = bVar.u;
                i13 = bVar.f46903i;
                str = bVar.f46897c;
                i14 = bVar.f46901g;
                i5 = bVar.f46900f;
                boolean z12 = bVar.f46899e;
                String str7 = bVar.p;
                z3 = bVar.f46907m;
                str4 = str7;
                str5 = bVar.r;
                i15 = bVar.f46902h;
                boolean z13 = bVar.f46898d;
                i16 = bVar.f46904j;
                z8 = bVar.f46906l;
                TextStyleV2 textStyleV5 = bVar.v;
                textColor = bVar.t;
                textStyleV2 = textStyleV5;
                z2 = z13;
                z7 = z11;
                z6 = z10;
                z5 = z9;
                z4 = z12;
            } else {
                textStyleV2 = null;
                str = null;
                textColor = null;
                textColor3 = null;
                textStyleV4 = null;
                str4 = null;
                str5 = null;
                z2 = false;
                z3 = false;
                i13 = 0;
                i14 = 0;
                i5 = 0;
                z4 = false;
                z5 = false;
                z6 = false;
                i15 = 0;
                z7 = false;
                i16 = 0;
                z8 = false;
            }
            if (j6 != 0) {
                j2 |= z5 ? 128L : 64L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z6 ? 512L : 256L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z7 ? 32L : 16L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z4 ? 2048L : FileUtils.ONE_KB;
            }
            if ((j2 & j5) != j3) {
                j2 |= z3 ? 8L : 4L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z2 ? 8192L : 4096L;
            }
            int i17 = z5 ? 0 : 8;
            int i18 = z6 ? 0 : 8;
            int i19 = z7 ? 0 : 8;
            int i20 = z4 ? 0 : 8;
            int i21 = z3 ? 0 : 8;
            int i22 = z2 ? 0 : 8;
            TextStyleV2 textStyleV6 = textStyleV4;
            i11 = i21;
            i2 = i18;
            i10 = i22;
            j4 = j2;
            textColor2 = textColor3;
            i9 = i17;
            i8 = i13;
            i3 = i20;
            i7 = i15;
            str3 = str5;
            str2 = str6;
            str6 = str4;
            textStyleV3 = textStyleV6;
            i6 = i14;
            i12 = i19;
            i4 = i16;
            z = z8;
        } else {
            j3 = 0;
            j5 = 3;
            textStyleV2 = null;
            str = null;
            textColor = null;
            textStyleV3 = null;
            str2 = null;
            str3 = null;
            j4 = j2;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            textColor2 = null;
        }
        if ((j4 & j5) != j3) {
            in.swiggy.android.network.interceptors.v.E(this.w, i5);
            in.swiggy.android.network.interceptors.v.F(this.w, i6);
            in.swiggy.android.network.interceptors.v.B(this.w, i7);
            in.swiggy.android.network.interceptors.v.A(this.w, i8);
            kotlin.jvm.internal.m.d(this.w, i10);
            this.x.setClickable(z);
            this.x.setFocusable(z);
            kotlin.jvm.internal.m.d(this.x, i2);
            kotlin.jvm.internal.m.d(this.y, i9);
            kotlin.jvm.internal.m.d(this.z, i11);
            ImageView imageView = this.z;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_LOW;
            com.google.android.play.core.splitinstall.l.K(imageView, str6, bucketKey$BucketKeyValue);
            com.bumptech.glide.d.y0(this.A, str);
            in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV2);
            com.facebook.appevents.c.e0(this.A, textColor);
            kotlin.jvm.internal.m.j0(this.B, i4);
            kotlin.jvm.internal.m.d(this.B, i3);
            kotlin.jvm.internal.m.d(this.C, i12);
            com.google.android.play.core.splitinstall.l.K(this.C, str3, bucketKey$BucketKeyValue);
            com.bumptech.glide.d.y0(this.D, str2);
            in.swiggy.android.commonsui.bindingadapters.u.p(this.D, textStyleV3);
            com.facebook.appevents.c.e0(this.D, textColor2);
        }
        if ((j4 & 2) != j3) {
            com.facebook.appevents.c.o0(this.x, this.F);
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
            this.G = 2L;
        }
        C();
    }
}
