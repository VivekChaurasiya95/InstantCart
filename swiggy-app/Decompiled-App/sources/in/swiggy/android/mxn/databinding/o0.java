package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends androidx.databinding.z {
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.mxn.grid.viewmodels.c0 C;
    public long D;
    public final ImageView w;
    public final ImageView x;
    public final FrameLayout y;
    public final LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, null);
        ImageView imageView = (ImageView) objArrX[1];
        ImageView imageView2 = (ImageView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        this.w = imageView;
        this.x = imageView2;
        this.y = frameLayout;
        this.z = linearLayout;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.D = -1L;
        imageView.setTag(null);
        imageView2.setTag(null);
        frameLayout.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.grid.viewmodels.c0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.viewmodels.c0 c0Var) {
        this.C = c0Var;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        TextColor textColor;
        String str2;
        TextColor textColor2;
        int i2;
        ThemeType themeType;
        String str3;
        String str4;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        long j4;
        int i7;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        boolean z3;
        String str5;
        TextColor textColor3;
        int i8;
        ThemeType themeType2;
        String str6;
        String str7;
        TextStyleV2 textStyleV4;
        TextStyleV2 textStyleV5;
        boolean z4;
        int i9;
        String str8;
        TextColor textColor4;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.c0 c0Var = this.C;
        long j5 = 3;
        long j6 = j2 & 3;
        long j7 = 512;
        if (j6 != 0) {
            boolean z5 = c0Var != null;
            boolean z6 = c0Var == null;
            if (j6 != 0) {
                j2 = z5 ? j2 | 512 : j2 | 256;
            }
            if ((j2 & 3) != 0) {
                j2 |= z6 ? 2048L : FileUtils.ONE_KB;
            }
            if (c0Var != null) {
                str7 = c0Var.f59544f;
                str8 = c0Var.f59545g;
                textColor3 = c0Var.f59546h;
                i8 = c0Var.q;
                themeType2 = c0Var.f59543e;
                str6 = (String) c0Var.w.getF87262a();
                textStyleV4 = c0Var.f59548j;
                textStyleV5 = c0Var.f59549k;
                z4 = c0Var.v;
                i9 = c0Var.r;
                TextColor textColor5 = c0Var.f59547i;
                str5 = (String) c0Var.x.getF87262a();
                textColor4 = textColor5;
                z3 = c0Var.s;
            } else {
                z3 = false;
                str5 = null;
                textColor3 = null;
                i8 = 0;
                themeType2 = null;
                str6 = null;
                str7 = null;
                textStyleV4 = null;
                textStyleV5 = null;
                z4 = false;
                i9 = 0;
                str8 = null;
                textColor4 = null;
            }
            if ((j2 & j5) != j3) {
                j2 |= z4 ? 8L : 4L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z3 ? 128L : 64L;
            }
            int i10 = z6 ? 8 : 0;
            int i11 = z4 ? 0 : 8;
            int i12 = z3 ? 0 : 8;
            TextColor textColor6 = textColor3;
            str2 = str5;
            textColor = textColor4;
            z = z5;
            i5 = i10;
            i4 = i9;
            i3 = i11;
            textStyleV3 = textStyleV5;
            textStyleV2 = textStyleV4;
            str4 = str7;
            str3 = str6;
            themeType = themeType2;
            i2 = i8;
            textColor2 = textColor6;
            str = str8;
            i6 = i12;
        } else {
            j3 = 0;
            j5 = 3;
            j7 = 512;
            j2 = j2;
            str = null;
            textColor = null;
            str2 = null;
            textColor2 = null;
            i2 = 0;
            themeType = null;
            str3 = null;
            str4 = null;
            textStyleV2 = null;
            textStyleV3 = null;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z = false;
        }
        boolean z7 = ((j2 & j7) == j3 || c0Var == null) ? false : c0Var.f59542d;
        long j8 = j2 & j5;
        if (j8 != j3) {
            if (!z) {
                z7 = false;
            }
            if (j8 != j3) {
                j4 = j2 | (z7 ? 32L : 16L);
            } else {
                j4 = j2;
            }
            z2 = z7;
            i7 = z7 ? 3 : 2;
        } else {
            j4 = j2;
            i7 = 0;
            z2 = false;
        }
        if ((j4 & j5) != j3) {
            TextStyleV2 textStyleV6 = textStyleV2;
            kotlin.jvm.internal.m.d(this.w, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str2);
            kotlin.jvm.internal.m.d(this.x, i6);
            com.facebook.appevents.c.l0(this.x, i2);
            com.facebook.appevents.c.k0(this.x, i4);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str3);
            kotlin.jvm.internal.m.d(this.y, i5);
            LinearLayout linearLayout = this.z;
            int i13 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            linearLayout.getClass();
            if (z2) {
                linearLayout.setGravity(8388627);
                Object parent = linearLayout.getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.height != -1) {
                    layoutParams.height = -1;
                    view.setLayoutParams(layoutParams);
                }
            } else {
                linearLayout.setGravity(8388659);
            }
            this.A.setMaxLines(i7);
            com.bumptech.glide.d.y0(this.A, str);
            DlsTextView dlsTextView = this.A;
            if (themeType != null && dlsTextView != null) {
                dlsTextView.C(themeType);
            }
            com.facebook.appevents.c.e0(this.A, textColor);
            in.swiggy.android.commons.utils.c.X(this.A, textStyleV3);
            com.bumptech.glide.d.y0(this.B, str4);
            DlsTextView dlsTextView2 = this.B;
            if (themeType != null && dlsTextView2 != null) {
                dlsTextView2.C(themeType);
            }
            com.facebook.appevents.c.e0(this.B, textColor2);
            in.swiggy.android.commons.utils.c.X(this.B, textStyleV6);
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
