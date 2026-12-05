package in.swiggy.android.widget.commons.databinding;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z I;
    public final AppCompatTextView A;
    public Integer B;
    public Boolean C;
    public Boolean D;
    public in.swiggy.android.widget.commons.cardheader.g E;
    public in.swiggy.android.widget.commons.cardheader.b F;
    public final ConstraintLayout G;
    public long H;
    public final a w;
    public final DlsTextView x;
    public final ImageView y;
    public final AppCompatTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        I = zVar;
        zVar.Q(0, new String[]{"card_header_action"}, new int[]{5}, new int[]{in.swiggy.android.widget.commons.g.card_header_action});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, I, null);
        a aVar = (a) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        ImageView imageView = (ImageView) objArrX[2];
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[4];
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX[3];
        this.w = aVar;
        this.x = dlsTextView;
        this.y = imageView;
        this.z = appCompatTextView;
        this.A = appCompatTextView2;
        this.H = -1L;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        imageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        appCompatTextView.setTag(null);
        appCompatTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (176 == i2) {
            d0((Boolean) obj);
            return true;
        }
        if (17 == i2) {
            a0((Integer) obj);
            return true;
        }
        if (225 == i2) {
            e0((in.swiggy.android.widget.commons.cardheader.g) obj);
            return true;
        }
        if (32 == i2) {
            return true;
        }
        if (3 == i2) {
            Z((in.swiggy.android.widget.commons.cardheader.b) obj);
            return true;
        }
        if (169 != i2) {
            return false;
        }
        c0((Boolean) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.b bVar) {
        this.F = bVar;
        synchronized (this) {
            this.H |= 16;
        }
        c(3);
        C();
    }

    public final void a0(Integer num) {
        this.B = num;
        synchronized (this) {
            this.H |= 2;
        }
        c(17);
        C();
    }

    public final void c0(Boolean bool) {
        this.D = bool;
        synchronized (this) {
            this.H |= 32;
        }
        c(169);
        C();
    }

    public final void d0(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.H |= 1;
        }
        c(176);
        C();
    }

    public final void e0(in.swiggy.android.widget.commons.cardheader.g gVar) {
        this.E = gVar;
        synchronized (this) {
            this.H |= 4;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int placeHolderImageRes;
        boolean z;
        String str;
        int i3;
        int i4;
        Spanned spanned;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        Spanned spanned2;
        int i9;
        LabelFont labelFont;
        Spanned spanned3;
        int i10;
        boolean z3;
        int iIntValue;
        int i11;
        Enum enumZ;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.C;
        Integer num = this.B;
        in.swiggy.android.widget.commons.cardheader.g gVar = this.E;
        in.swiggy.android.widget.commons.cardheader.b bVar = this.F;
        Boolean bool2 = this.D;
        long j3 = 65 & j2;
        long j4 = 66 & j2;
        int iF = j4 != 0 ? z.F(num) : 0;
        int i12 = ((68 & j2) > 0L ? 1 : ((68 & j2) == 0L ? 0 : -1));
        if (i12 == 0 || gVar == null) {
            i2 = i12;
            placeHolderImageRes = 0;
            z = false;
            str = null;
            i3 = 0;
            i4 = 0;
            spanned = null;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            z2 = false;
            spanned2 = null;
            i9 = 0;
            labelFont = null;
            spanned3 = null;
            i10 = 0;
            z3 = false;
            iIntValue = 0;
            i11 = 0;
        } else {
            int i13 = gVar.C;
            Spanned spanned4 = (Spanned) gVar.t.getF87262a();
            Spanned spanned5 = (Spanned) gVar.w.getF87262a();
            int iIntValue2 = ((Number) gVar.D.getF87262a()).intValue();
            int i14 = gVar.o;
            Spanned spanned6 = (Spanned) gVar.x.getF87262a();
            boolean z4 = gVar.y;
            int i15 = gVar.f69548d;
            boolean z5 = gVar.v;
            int i16 = gVar.B;
            int i17 = gVar.f69550f;
            boolean z6 = gVar.A;
            int i18 = gVar.f69549e;
            String strL = z4 ? in.swiggy.android.commons.utils.contextservice.c.l(gVar.b, gVar.o, -1, gVar.f69546a.b(), gVar.f69551g, 48) : null;
            int i19 = gVar.f69547c;
            int i20 = gVar.G;
            LabelFont labelFont2 = gVar.f69556l;
            placeHolderImageRes = gVar.getPlaceHolderImageRes();
            iIntValue = ((Number) gVar.E.getF87262a()).intValue();
            i5 = i17;
            z2 = z4;
            str = strL;
            spanned3 = spanned4;
            i3 = i15;
            i7 = i14;
            i8 = i19;
            i10 = i16;
            i2 = i12;
            i11 = iIntValue2;
            spanned2 = spanned6;
            i6 = i13;
            i9 = i20;
            z3 = z5;
            labelFont = labelFont2;
            z = z6;
            spanned = spanned5;
            i4 = i18;
        }
        long j5 = j2 & 80;
        if ((j2 & 96) != 0) {
            this.w.a0(bool2);
        }
        if (j5 != r4) {
            this.w.c0(bVar);
        }
        if (i2 != 0) {
            com.facebook.appevents.c.z0(this.x, z);
            com.bumptech.glide.d.y0(this.x, spanned);
            com.facebook.appevents.c.z0(this.y, z2);
            com.facebook.appevents.c.l0(this.y, i7);
            com.facebook.appevents.c.k0(this.y, i7);
            l.J(this.y, str, new ColorDrawable(placeHolderImageRes), BucketKey$BucketKeyValue.MODERATE_LOW);
            v.E(this.G, i3);
            v.F(this.G, i4);
            v.B(this.G, i5);
            v.A(this.G, i8);
            com.bumptech.glide.d.y0(this.z, spanned2);
            this.z.setTextSize(0, i6);
            m.j0(this.z, i9);
            this.z.setTextColor(iIntValue);
            com.facebook.appevents.c.z0(this.z, z3);
            this.A.setTextSize(0, i10);
            AppCompatTextView appCompatTextView = this.A;
            appCompatTextView.getClass();
            labelFont.getClass();
            Context context = appCompatTextView.getContext();
            switch (in.swiggy.android.widget.commons.bindingadapters.c.b[labelFont.ordinal()]) {
                case 1:
                    enumZ = Font.Black;
                    break;
                case 2:
                    enumZ = Font.Bold;
                    break;
                case 3:
                    enumZ = Font.ExtraBold;
                    break;
                case 4:
                    enumZ = Font.Light;
                    break;
                case 5:
                    enumZ = Font.Medium;
                    break;
                case 6:
                    enumZ = Font.Regular;
                    break;
                case 7:
                    enumZ = Font.SemiBold;
                    break;
                case 8:
                    enumZ = DlsFont.ButtonBT2;
                    break;
                case 9:
                    enumZ = DlsFont.Header1;
                    break;
                case 10:
                    enumZ = DlsFont.Header2;
                    break;
                case 11:
                    enumZ = DlsFont.Header3;
                    break;
                case 12:
                    enumZ = DlsFont.Header4;
                    break;
                case 13:
                    enumZ = DlsFont.Header5;
                    break;
                case 14:
                    enumZ = DlsFont.AC1;
                    break;
                default:
                    enumZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, null);
                    break;
            }
            if (enumZ instanceof Font) {
                com.moengage.core.internal.repository.e eVar = in.swiggy.android.commonsui.view.fonts.d.b;
                context.getClass();
                appCompatTextView.setTypeface(eVar.e(context, (Font) enumZ));
            } else if (enumZ instanceof DlsFont) {
                Resources.Theme theme = appCompatTextView.getContext().getTheme();
                theme.getClass();
                appCompatTextView.setTextAppearance(m.O(theme, in.swiggy.android.widget.clustercard.di.a.L((DlsFont) enumZ).getStyleAttr()));
            }
            this.A.setTextColor(i11);
            com.bumptech.glide.d.y0(this.A, spanned3);
        }
        if (j4 != 0) {
            this.G.setBackgroundColor(iF);
        }
        if (j3 != 0) {
            m.e(this.G, bool);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.w.p();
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
        this.w.t();
        C();
    }
}
