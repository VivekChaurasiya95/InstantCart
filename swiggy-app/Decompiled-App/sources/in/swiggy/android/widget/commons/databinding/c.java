package in.swiggy.android.widget.commons.databinding;

import android.graphics.drawable.ColorDrawable;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.databinding.y;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z M;
    public final ConstraintLayout A;
    public final ImageView B;
    public final ImageView C;
    public Integer D;
    public Boolean E;
    public Boolean F;
    public Boolean G;
    public in.swiggy.android.widget.commons.cardheader.g H;
    public in.swiggy.android.widget.commons.cardheader.b I;
    public final View J;
    public y K;
    public long L;
    public final ConstraintLayout w;
    public final a x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        M = zVar;
        zVar.Q(0, new String[]{"card_header_action"}, new int[]{7}, new int[]{in.swiggy.android.widget.commons.g.card_header_action});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, M, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        a aVar = (a) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        ImageView imageView = (ImageView) objArrX[1];
        ImageView imageView2 = (ImageView) objArrX[6];
        this.w = constraintLayout;
        this.x = aVar;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = constraintLayout2;
        this.B = imageView;
        this.C = imageView2;
        this.L = -1L;
        constraintLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        constraintLayout2.setTag(null);
        imageView.setTag(null);
        View view2 = (View) objArrX[4];
        this.J = view2;
        view2.setTag(null);
        imageView2.setTag(null);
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
            this.L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (21 == i2) {
            a0((Integer) obj);
            return true;
        }
        if (225 == i2) {
            f0((in.swiggy.android.widget.commons.cardheader.g) obj);
            return true;
        }
        if (176 == i2) {
            e0((Boolean) obj);
            return true;
        }
        if (57 == i2) {
            c0((Boolean) obj);
            return true;
        }
        if (3 == i2) {
            Z((in.swiggy.android.widget.commons.cardheader.b) obj);
            return true;
        }
        if (169 != i2) {
            return false;
        }
        d0((Boolean) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.b bVar) {
        this.I = bVar;
        synchronized (this) {
            this.L |= 32;
        }
        c(3);
        C();
    }

    public final void a0(Integer num) {
        this.D = num;
        synchronized (this) {
            this.L |= 2;
        }
        c(21);
        C();
    }

    public final void c0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.L |= 16;
        }
        c(57);
        C();
    }

    public final void d0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.L |= 64;
        }
        c(169);
        C();
    }

    public final void e0(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.L |= 8;
        }
        c(176);
        C();
    }

    public final void f0(in.swiggy.android.widget.commons.cardheader.g gVar) {
        this.H = gVar;
        synchronized (this) {
            this.L |= 4;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        long j4;
        int i2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        TextColor textColor;
        TextColor textColor2;
        LabelFont labelFont;
        LabelFont labelFont2;
        Spanned spanned;
        ThemeType themeType;
        Spanned spanned2;
        in.swiggy.android.mvvm.utils.e eVar;
        String str;
        String str2;
        y yVar;
        int iF;
        boolean z8;
        boolean z9;
        int i9;
        int i10;
        int placeHolderImageRes;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        String str3;
        in.swiggy.android.mvvm.utils.e eVar2;
        ThemeType themeType2;
        Spanned spanned3;
        TextColor textColor3;
        LabelFont labelFont3;
        Spanned spanned4;
        String strL;
        LabelFont labelFont4;
        TextColor textColor4;
        synchronized (this) {
            j2 = this.L;
            j3 = 0;
            this.L = 0L;
        }
        Integer num = this.D;
        in.swiggy.android.widget.commons.cardheader.g gVar = this.H;
        Boolean bool = this.E;
        Boolean bool2 = this.F;
        in.swiggy.android.widget.commons.cardheader.b bVar = this.I;
        Boolean bool3 = this.G;
        long j5 = 134;
        long j6 = j2 & 134;
        long j7 = 256;
        if (j6 != 0) {
            z = num != null;
            if (j6 != 0) {
                j2 = z ? j2 | 512 : j2 | 256;
            }
        } else {
            z = false;
        }
        long j8 = j2 & 140;
        if (j8 != 0) {
            if ((j2 & 132) == 0 || gVar == null) {
                num = num;
                z9 = false;
                i5 = 0;
                i6 = 0;
                i9 = 0;
                i10 = 0;
                placeHolderImageRes = 0;
                z10 = false;
                i11 = 0;
                z11 = false;
                z4 = false;
                i12 = 0;
                z12 = false;
                str3 = null;
                eVar2 = null;
                themeType2 = null;
                spanned3 = null;
                textColor3 = null;
                labelFont3 = null;
                spanned4 = null;
                strL = null;
                labelFont4 = null;
                textColor4 = null;
            } else {
                ThemeType themeType3 = gVar.f69553i;
                Spanned spanned5 = (Spanned) gVar.x.getF87262a();
                boolean z13 = gVar.v;
                int i13 = gVar.f69550f;
                int i14 = gVar.f69549e;
                String strL2 = gVar.y ? in.swiggy.android.commons.utils.contextservice.c.l(gVar.b, gVar.o, -1, gVar.f69546a.b(), gVar.f69551g, 48) : null;
                int i15 = gVar.f69547c;
                String str4 = strL2;
                textColor3 = gVar.I;
                i10 = gVar.G;
                LabelFont labelFont5 = gVar.f69556l;
                placeHolderImageRes = gVar.getPlaceHolderImageRes();
                labelFont3 = labelFont5;
                spanned4 = (Spanned) gVar.t.getF87262a();
                strL = gVar.z ? in.swiggy.android.commons.utils.contextservice.c.l(gVar.b, gVar.p, -1, gVar.f69546a.k(), gVar.f69551g, 48) : null;
                z10 = gVar.u;
                i11 = gVar.o;
                z11 = gVar.y;
                z4 = gVar.f69554j;
                i12 = gVar.f69548d;
                labelFont4 = gVar.f69557m;
                textColor4 = gVar.H;
                z12 = gVar.z;
                eVar2 = gVar.J;
                str3 = str4;
                i9 = i15;
                i6 = i14;
                i5 = i13;
                z9 = z13;
                spanned3 = spanned5;
                themeType2 = themeType3;
            }
            String str5 = str3;
            boolean z14 = gVar != null ? gVar.n : false;
            if (j8 != 0) {
                j2 = z14 ? j2 | 2048 : j2 | FileUtils.ONE_KB;
            }
            int i16 = i9;
            z3 = z14;
            i2 = i16;
            i4 = i12;
            z5 = z11;
            i8 = i11;
            i7 = placeHolderImageRes;
            labelFont2 = labelFont3;
            spanned = spanned4;
            z2 = z9;
            str2 = strL;
            z6 = z10;
            z7 = z12;
            str = str5;
            eVar = eVar2;
            spanned2 = spanned3;
            i3 = i10;
            themeType = themeType2;
            labelFont = labelFont4;
            textColor2 = textColor3;
            j4 = j2;
            textColor = textColor4;
        } else {
            num = num;
            j3 = 0;
            j5 = 134;
            j7 = 256;
            j4 = j2;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z2 = false;
            i5 = 0;
            i6 = 0;
            z3 = false;
            i7 = 0;
            i8 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            textColor = null;
            textColor2 = null;
            labelFont = null;
            labelFont2 = null;
            spanned = null;
            themeType = null;
            spanned2 = null;
            eVar = null;
            str = null;
            str2 = null;
        }
        long j9 = j4 & 144;
        long j10 = j4 & 160;
        if (j10 == j3 || bVar == null) {
            labelFont2 = labelFont2;
            yVar = null;
        } else {
            yVar = this.K;
            if (yVar == null) {
                yVar = new y(5);
                this.K = yVar;
            }
            yVar.b = bVar;
        }
        long j11 = j4 & 192;
        Integer num2 = ((j4 & j7) == j3 || gVar == null) ? null : gVar.f69555k;
        boolean zG = (j4 & FileUtils.ONE_KB) != j3 ? z.G(bool) : false;
        long j12 = j4 & j5;
        if (j12 != j3) {
            if (!z) {
                num = num2;
            }
            iF = z.F(num);
        } else {
            iF = 0;
        }
        long j13 = j4 & 140;
        if (j13 != j3) {
            z8 = z3 ? true : zG;
        } else {
            z8 = false;
        }
        y yVar2 = yVar;
        if (j12 != j3) {
            this.w.setBackgroundColor(iF);
        }
        if ((j4 & 132) != j3) {
            v.E(this.w, i4);
            v.F(this.w, i6);
            v.B(this.w, i5);
            v.A(this.w, i2);
            float f2 = i3;
            m.j0(this.y, f2);
            com.bumptech.glide.d.y0(this.y, spanned2);
            com.facebook.appevents.c.z0(this.y, z2);
            o.l(this.y, labelFont);
            o.T(this.y, textColor2, themeType);
            com.bumptech.glide.d.y0(this.z, spanned);
            o.l(this.z, labelFont2);
            DlsTextView dlsTextView = this.z;
            dlsTextView.getClass();
            ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = z4 ? -2 : 0;
                dlsTextView.setLayoutParams(layoutParams);
            }
            DlsTextView dlsTextView2 = this.z;
            dlsTextView2.getClass();
            ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
            androidx.constraintlayout.widget.e eVar3 = layoutParams2 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams2 : null;
            if (eVar3 != null) {
                eVar3.v = z4 ? -1 : 0;
                dlsTextView2.setLayoutParams(eVar3);
            }
            o.T(this.z, textColor, themeType);
            com.facebook.appevents.c.z0(this.B, z5);
            com.facebook.appevents.c.l0(this.B, i8);
            ImageView imageView = this.B;
            ColorDrawable colorDrawable = new ColorDrawable(i7);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_LOW;
            l.J(imageView, str, colorDrawable, bucketKey$BucketKeyValue);
            in.swiggy.android.widget.griddishfirst.view.di.a.R(this.J, eVar);
            com.facebook.appevents.c.z0(this.J, z6);
            m.j0(this.C, f2);
            com.facebook.appevents.c.z0(this.C, z7);
            l.K(this.C, str2, bucketKey$BucketKeyValue);
        }
        if (j13 != j3) {
            com.facebook.appevents.c.z0(this.w, z8);
        }
        if (j11 != j3) {
            this.x.a0(bool3);
        }
        if (j10 != j3) {
            this.x.c0(bVar);
            com.facebook.appevents.c.o0(this.A, yVar2);
        }
        if (j9 != j3) {
            this.x.Z(bool2);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 128L;
        }
        this.x.t();
        C();
    }
}
