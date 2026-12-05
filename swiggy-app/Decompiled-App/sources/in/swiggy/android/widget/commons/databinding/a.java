package in.swiggy.android.widget.commons.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.databinding.y;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public Boolean A;
    public Boolean B;
    public in.swiggy.android.widget.commons.cardheader.b C;
    public final ConstraintLayout D;
    public y E;
    public y F;
    public long G;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = appCompatImageView3;
        this.z = dlsTextView;
        this.G = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        this.D = constraintLayout2;
        constraintLayout2.setTag(null);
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
        if (57 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (225 == i2) {
            c0((in.swiggy.android.widget.commons.cardheader.b) obj);
            return true;
        }
        if (169 != i2) {
            return false;
        }
        a0((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.G |= 1;
        }
        c(57);
        C();
    }

    public final void a0(Boolean bool) {
        this.A = bool;
        synchronized (this) {
            this.G |= 4;
        }
        c(169);
        C();
    }

    public final void c0(in.swiggy.android.widget.commons.cardheader.b bVar) {
        this.C = bVar;
        synchronized (this) {
            this.G |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e A[PHI: r2
  0x002e: PHI (r2v1 long) = (r2v0 long), (r2v30 long) binds: [B:7:0x0017, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        boolean z;
        boolean z2;
        TextColor textColor;
        TextColor textColor2;
        String str;
        y yVar;
        y yVar2;
        ThemeType themeType;
        String str2;
        LabelFont labelFont;
        int iF;
        LabelFont labelFont2;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        Boolean bool = this.B;
        in.swiggy.android.widget.commons.cardheader.b bVar = this.C;
        Boolean bool2 = this.A;
        long j4 = 9;
        long j5 = j2 & 9;
        boolean z3 = false;
        if (j5 != 0) {
            boolean zG = z.G(bool);
            if (j5 != 0) {
                j2 |= zG ? 32L : 16L;
            }
            if (zG) {
                i2 = 0;
            } else {
                i2 = 180;
            }
        } else {
            i2 = 0;
        }
        long j6 = 10 & j2;
        Integer num = null;
        if (j6 != 0) {
            if (bVar != null) {
                LabelFont labelFont3 = bVar.y;
                TextColor textColor3 = (TextColor) bVar.x.getF87262a();
                themeType = bVar.f69538m;
                str2 = (String) bVar.t.getF87262a();
                boolean zBooleanValue = ((Boolean) bVar.v.getF87262a()).booleanValue();
                Integer num2 = bVar.z;
                z2 = bVar.A;
                yVar = this.E;
                if (yVar == null) {
                    yVar = new y(4);
                    this.E = yVar;
                }
                yVar.b = bVar;
                yVar2 = this.F;
                if (yVar2 == null) {
                    yVar2 = new y(3);
                    this.F = yVar2;
                }
                yVar2.b = bVar;
                ThemeType themeType2 = bVar.f69538m;
                textColor2 = (themeType2 == null || !in.swiggy.android.foodcartcommons.services.c.F(themeType2)) ? (TextColor) bVar.x.getF87262a() : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                labelFont2 = labelFont3;
                num = num2;
                str = bVar.s;
                textColor = textColor3;
                z3 = zBooleanValue;
            } else {
                j2 = j2;
                z2 = false;
                labelFont2 = null;
                textColor = null;
                textColor2 = null;
                str = null;
                yVar = null;
                yVar2 = null;
                themeType = null;
                str2 = null;
            }
            iF = z.F(num);
            labelFont = labelFont2;
            z = z3;
            z3 = !z3;
        } else {
            j2 = j2;
            j3 = 0;
            j4 = 9;
            z = false;
            z2 = false;
            textColor = null;
            textColor2 = null;
            str = null;
            yVar = null;
            yVar2 = null;
            themeType = null;
            str2 = null;
            labelFont = null;
            iF = 0;
        }
        long j7 = j2 & 12;
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str2);
            o.S(this.w, textColor2, themeType);
            com.facebook.appevents.c.z0(this.x, z);
            o.S(this.x, textColor, themeType);
            this.y.setImageResource(iF);
            com.facebook.appevents.c.z0(this.y, z2);
            o.S(this.y, textColor2, themeType);
            androidx.transition.h.S(this.y, Haptic.Weak, yVar2);
            com.facebook.appevents.c.o0(this.D, yVar);
            com.bumptech.glide.d.y0(this.z, str);
            o.l(this.z, labelFont);
            o.T(this.z, textColor, themeType);
        }
        if ((j2 & j4) != j3 && z.p >= 11) {
            this.y.setRotation(i2);
        }
        if (j7 != j3) {
            m.e(this.D, bool2);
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
            this.G = 8L;
        }
        C();
    }
}
