package in.swiggy.android.widget.commons.databinding;

import android.graphics.drawable.ColorDrawable;
import android.text.Spanned;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z I;
    public final AppCompatImageView A;
    public final ConstraintLayout B;
    public Integer C;
    public Boolean D;
    public Boolean E;
    public in.swiggy.android.widget.commons.cardheader.g F;
    public in.swiggy.android.widget.commons.cardheader.b G;
    public long H;
    public final ConstraintLayout w;
    public final a x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        I = zVar;
        zVar.Q(0, new String[]{"card_header_action"}, new int[]{5}, new int[]{in.swiggy.android.widget.commons.g.card_header_action});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, I, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        a aVar = (a) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        this.w = constraintLayout;
        this.x = aVar;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = appCompatImageView;
        this.B = constraintLayout2;
        this.H = -1L;
        constraintLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView.setTag(null);
        constraintLayout2.setTag(null);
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
            this.H |= 1;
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
        if (176 == i2) {
            c0((Boolean) obj);
            return true;
        }
        if (21 == i2) {
            this.C = (Integer) obj;
            synchronized (this) {
                this.H |= 4;
            }
            c(21);
            C();
            return true;
        }
        if (225 == i2) {
            d0((in.swiggy.android.widget.commons.cardheader.g) obj);
            return true;
        }
        if (3 == i2) {
            Z((in.swiggy.android.widget.commons.cardheader.b) obj);
            return true;
        }
        if (169 != i2) {
            return false;
        }
        a0((Boolean) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.b bVar) {
        this.G = bVar;
        synchronized (this) {
            this.H |= 16;
        }
        c(3);
        C();
    }

    public final void a0(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.H |= 32;
        }
        c(169);
        C();
    }

    public final void c0(Boolean bool) {
        this.D = bool;
        synchronized (this) {
            this.H |= 2;
        }
        c(176);
        C();
    }

    public final void d0(in.swiggy.android.widget.commons.cardheader.g gVar) {
        this.F = gVar;
        synchronized (this) {
            this.H |= 8;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float dimension;
        float f2;
        Spanned spanned;
        LabelFont labelFont;
        TextColor textColor;
        String str;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        Spanned spanned2;
        TextColor textColor2;
        Spanned spanned3;
        String str2;
        Spanned spanned4;
        TextColor textColor3;
        LabelFont labelFont2;
        TextColor textColor4;
        int i10;
        int i11;
        int i12;
        int placeHolderImageRes;
        int i13;
        boolean z2;
        int i14;
        int i15;
        int i16;
        synchronized (this) {
            j2 = this.H;
            j3 = 0;
            this.H = 0L;
        }
        Boolean bool = this.D;
        Integer num = this.C;
        in.swiggy.android.widget.commons.cardheader.g gVar = this.F;
        in.swiggy.android.widget.commons.cardheader.b bVar = this.G;
        Boolean bool2 = this.E;
        long j5 = 68;
        int iF = (j2 & 68) != 0 ? z.F(num) : 0;
        long j6 = 72;
        long j7 = j2 & 72;
        in.swiggy.android.tejas.feature.home.model.f fVar = null;
        String strL = null;
        if (j7 != 0) {
            if (gVar != null) {
                spanned3 = (Spanned) gVar.t.getF87262a();
                int i17 = gVar.r;
                if (gVar.y) {
                    i16 = i17;
                    strL = in.swiggy.android.commons.utils.contextservice.c.l(gVar.b, gVar.q, i16, gVar.f69546a.b(), gVar.f69551g, 48);
                } else {
                    i16 = i17;
                }
                int i18 = gVar.q;
                Spanned spanned5 = (Spanned) gVar.x.getF87262a();
                i13 = gVar.f69548d;
                z2 = gVar.v;
                in.swiggy.android.tejas.feature.home.model.f fVar2 = gVar.f69546a;
                i9 = gVar.f69550f;
                int i19 = gVar.f69549e;
                TextColor textColor5 = gVar.H;
                i14 = gVar.f69547c;
                textColor4 = gVar.I;
                i15 = gVar.G;
                LabelFont labelFont3 = gVar.f69556l;
                placeHolderImageRes = gVar.getPlaceHolderImageRes();
                labelFont2 = labelFont3;
                i10 = i19;
                int i20 = i16;
                textColor3 = textColor5;
                i11 = i18;
                i12 = i20;
                spanned4 = spanned5;
                str2 = strL;
                fVar = fVar2;
            } else {
                spanned3 = null;
                str2 = null;
                spanned4 = null;
                textColor3 = null;
                labelFont2 = null;
                textColor4 = null;
                i10 = 0;
                i11 = 0;
                i12 = 0;
                placeHolderImageRes = 0;
                i13 = 0;
                z2 = false;
                i9 = 0;
                i14 = 0;
                i15 = 0;
            }
            boolean zE = fVar != null ? fVar.e() : false;
            if (j7 != 0) {
                j2 |= zE ? 1280L : 640L;
            }
            ConstraintLayout constraintLayout = this.B;
            float dimension2 = zE ? constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp) : constraintLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_6dp);
            ConstraintLayout constraintLayout2 = this.B;
            spanned = spanned3;
            labelFont = labelFont2;
            dimension = zE ? constraintLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp) : constraintLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            i2 = i11;
            i3 = placeHolderImageRes;
            str = str2;
            z = z2;
            i5 = i14;
            i4 = i10;
            i7 = i13;
            f2 = dimension2;
            i6 = i15;
            spanned2 = spanned4;
            i8 = i12;
            textColor = textColor3;
            j4 = j2;
            textColor2 = textColor4;
        } else {
            j3 = 0;
            j5 = 68;
            j6 = 72;
            dimension = 0.0f;
            f2 = 0.0f;
            spanned = null;
            labelFont = null;
            textColor = null;
            str = null;
            j4 = j2;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z = false;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            spanned2 = null;
            textColor2 = null;
        }
        long j8 = j4 & 80;
        long j9 = j4 & 96;
        if ((j4 & j5) != j3) {
            this.w.setBackgroundColor(iF);
        }
        if ((j4 & j6) != j3) {
            v.E(this.w, i7);
            v.F(this.w, i4);
            v.B(this.w, i9);
            v.A(this.w, i5);
            m.j0(this.y, i6);
            com.bumptech.glide.d.y0(this.y, spanned2);
            com.facebook.appevents.c.z0(this.y, z);
            this.y.setTextColor(textColor2);
            com.bumptech.glide.d.y0(this.z, spanned);
            this.z.setTextColor(textColor);
            o.l(this.z, labelFont);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.A, i8);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.A, i2);
            com.facebook.appevents.c.k0(this.A, i2);
            com.facebook.appevents.c.l0(this.A, i8);
            l.J(this.A, str, new ColorDrawable(i3), BucketKey$BucketKeyValue.MODERATE_LOW);
            m.i0(this.B, f2);
            m.f0(this.B, dimension);
        }
        if ((j4 & 66) != j3) {
            m.e(this.w, bool);
        }
        if (j9 != j3) {
            this.x.a0(bool2);
        }
        if (j8 != j3) {
            this.x.c0(bVar);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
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
            this.H = 64L;
        }
        this.x.t();
        C();
    }
}
