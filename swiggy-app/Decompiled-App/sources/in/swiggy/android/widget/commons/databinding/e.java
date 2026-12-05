package in.swiggy.android.widget.commons.databinding;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderIconConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends z {
    public final ImageView A;
    public final ImageView B;
    public final LinearLayout C;
    public final ImageView D;
    public final ImageView E;
    public in.swiggy.android.widget.commons.cardheader.h F;
    public long G;
    public final ConstraintLayout w;
    public final LinearLayout x;
    public final DlsTextView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        ImageView imageView = (ImageView) objArrX[2];
        ImageView imageView2 = (ImageView) objArrX[4];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[5];
        ImageView imageView3 = (ImageView) objArrX[6];
        ImageView imageView4 = (ImageView) objArrX[8];
        this.w = constraintLayout;
        this.x = linearLayout;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = imageView;
        this.B = imageView2;
        this.C = linearLayout2;
        this.D = imageView3;
        this.E = imageView4;
        this.G = -1L;
        constraintLayout.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        imageView.setTag(null);
        imageView2.setTag(null);
        linearLayout2.setTag(null);
        imageView3.setTag(null);
        imageView4.setTag(null);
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
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.commons.cardheader.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.h hVar) {
        this.F = hVar;
        synchronized (this) {
            this.G |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:114:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:118:0x0312  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x02a7  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        TextColor textColor;
        LabelFont labelFont;
        TextColor textColor2;
        LabelFont labelFont2;
        int i2;
        int i3;
        String str;
        ThemeType themeType;
        boolean z;
        Integer num;
        int placeHolderImageRes;
        String str2;
        int i4;
        int i5;
        int i6;
        String strL;
        String strL2;
        String str3;
        boolean z2;
        boolean z3;
        LabelAlignment labelAlignment;
        String str4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i7;
        LinearLayout linearLayout;
        DlsTextView dlsTextView;
        ViewGroup.LayoutParams layoutParams;
        androidx.constraintlayout.widget.e eVar;
        int i8;
        String str5;
        int i9;
        int i10;
        String strL3;
        String strL4;
        HeaderIconConfig headerIconConfig;
        HeaderIconConfig headerIconConfig2;
        HeaderIconConfig headerIconConfig3;
        HeaderIconConfig headerIconConfig4;
        HeaderIconConfig headerIconConfig5;
        HeaderIconConfig headerIconConfig6;
        HeaderIconConfig headerIconConfig7;
        HeaderIconConfig headerIconConfig8;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.widget.commons.cardheader.h hVar = this.F;
        int i11 = ((7 & j2) > 0L ? 1 : ((7 & j2) == 0L ? 0 : -1));
        long j4 = 6;
        if (i11 != 0) {
            if ((j2 & 6) == 0 || hVar == null) {
                str5 = null;
                str3 = null;
                labelFont2 = null;
                i2 = 0;
                str = null;
                themeType = null;
                z = false;
                z3 = false;
                i3 = 0;
                str2 = null;
                num = null;
                i6 = 0;
                i9 = 0;
                z4 = false;
                z5 = false;
                z6 = false;
                strL2 = null;
                i10 = 0;
                labelAlignment = null;
                textColor2 = null;
                textColor = null;
                strL = null;
                placeHolderImageRes = 0;
                labelFont = null;
            } else {
                i3 = hVar.p;
                str2 = hVar.f69565i;
                num = hVar.f69562f;
                i6 = hVar.o;
                i9 = hVar.f69561e;
                int i12 = hVar.q;
                String str6 = hVar.f69567k;
                ThemeType themeType2 = hVar.f69560d;
                boolean z7 = hVar.n;
                z3 = hVar.s;
                boolean z8 = hVar.f69566j;
                boolean z9 = hVar.t;
                HeaderWidgetEntity headerWidgetEntity = hVar.f69558a;
                HeaderStyling headerStyling = headerWidgetEntity.getData().getHeaderStyling();
                if (com.google.android.play.core.appupdate.b.v0((headerStyling == null || (headerIconConfig8 = headerStyling.getHeaderIconConfig()) == null) ? null : headerIconConfig8.getHeadingPrefixIcon())) {
                    in.swiggy.android.commons.utils.contextservice.c cVar = hVar.b;
                    int i13 = hVar.f69561e;
                    HeaderStyling headerStyling2 = headerWidgetEntity.getData().getHeaderStyling();
                    strL3 = in.swiggy.android.commons.utils.contextservice.c.l(cVar, i13, i13, (headerStyling2 == null || (headerIconConfig7 = headerStyling2.getHeaderIconConfig()) == null) ? null : headerIconConfig7.getHeadingPrefixIcon(), hVar.f69559c, 48);
                } else {
                    strL3 = null;
                }
                LabelFont labelFont3 = hVar.f69564h;
                String str7 = strL3;
                z6 = hVar.u;
                HeaderWidgetEntity headerWidgetEntity2 = hVar.f69558a;
                HeaderStyling headerStyling3 = headerWidgetEntity2.getData().getHeaderStyling();
                if (com.google.android.play.core.appupdate.b.v0((headerStyling3 == null || (headerIconConfig6 = headerStyling3.getHeaderIconConfig()) == null) ? null : headerIconConfig6.getSubHeadingPrefixIcon())) {
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = hVar.b;
                    int i14 = hVar.f69561e;
                    HeaderStyling headerStyling4 = headerWidgetEntity2.getData().getHeaderStyling();
                    strL2 = in.swiggy.android.commons.utils.contextservice.c.l(cVar2, i14, i14, (headerStyling4 == null || (headerIconConfig5 = headerStyling4.getHeaderIconConfig()) == null) ? null : headerIconConfig5.getSubHeadingPrefixIcon(), hVar.f69559c, 48);
                } else {
                    strL2 = null;
                }
                i10 = hVar.r;
                labelAlignment = hVar.f69569m;
                textColor2 = hVar.v;
                textColor = hVar.w;
                HeaderWidgetEntity headerWidgetEntity3 = hVar.f69558a;
                HeaderStyling headerStyling5 = headerWidgetEntity3.getData().getHeaderStyling();
                if (com.google.android.play.core.appupdate.b.v0((headerStyling5 == null || (headerIconConfig4 = headerStyling5.getHeaderIconConfig()) == null) ? null : headerIconConfig4.getSubHeadingSuffixIcon())) {
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = hVar.b;
                    int i15 = hVar.f69561e;
                    HeaderStyling headerStyling6 = headerWidgetEntity3.getData().getHeaderStyling();
                    strL = in.swiggy.android.commons.utils.contextservice.c.l(cVar3, i15, i15, (headerStyling6 == null || (headerIconConfig3 = headerStyling6.getHeaderIconConfig()) == null) ? null : headerIconConfig3.getSubHeadingSuffixIcon(), hVar.f69559c, 48);
                } else {
                    strL = null;
                }
                LabelFont labelFont4 = hVar.f69563g;
                placeHolderImageRes = hVar.getPlaceHolderImageRes();
                labelFont = labelFont4;
                HeaderWidgetEntity headerWidgetEntity4 = hVar.f69558a;
                HeaderStyling headerStyling7 = headerWidgetEntity4.getData().getHeaderStyling();
                if (com.google.android.play.core.appupdate.b.v0((headerStyling7 == null || (headerIconConfig2 = headerStyling7.getHeaderIconConfig()) == null) ? null : headerIconConfig2.getHeadingSuffixIcon())) {
                    in.swiggy.android.commons.utils.contextservice.c cVar4 = hVar.b;
                    int i16 = hVar.f69561e;
                    HeaderStyling headerStyling8 = headerWidgetEntity4.getData().getHeaderStyling();
                    strL4 = in.swiggy.android.commons.utils.contextservice.c.l(cVar4, i16, i16, (headerStyling8 == null || (headerIconConfig = headerStyling8.getHeaderIconConfig()) == null) ? null : headerIconConfig.getHeadingSuffixIcon(), hVar.f69559c, 48);
                } else {
                    strL4 = null;
                }
                str3 = strL4;
                str5 = str7;
                z5 = z9;
                z4 = z8;
                z = z7;
                themeType = themeType2;
                str = str6;
                i2 = i12;
                labelFont2 = labelFont3;
            }
            ObservableBoolean observableBoolean = hVar != null ? hVar.f69568l : null;
            String str8 = str5;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                i4 = i10;
                i5 = i9;
                z2 = observableBoolean.b;
            } else {
                i4 = i10;
                i5 = i9;
                z2 = false;
            }
            str4 = str8;
        } else {
            j2 = j2;
            j3 = 0;
            j4 = 6;
            i11 = i11;
            textColor = null;
            labelFont = null;
            textColor2 = null;
            labelFont2 = null;
            i2 = 0;
            i3 = 0;
            str = null;
            themeType = null;
            z = false;
            num = null;
            placeHolderImageRes = 0;
            str2 = null;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            strL = null;
            strL2 = null;
            str3 = null;
            z2 = false;
            z3 = false;
            labelAlignment = null;
            str4 = null;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (i11 != 0) {
            i7 = placeHolderImageRes;
            ConstraintLayout constraintLayout = this.w;
            constraintLayout.getClass();
            if (z2) {
                constraintLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                constraintLayout.setTranslationY(constraintLayout.getResources().getDisplayMetrics().heightPixels);
                z = z;
                textColor2 = textColor2;
                constraintLayout.getViewTreeObserver().addOnPreDrawListener(new in.swiggy.android.widget.commons.bindingadapters.d(constraintLayout, 0));
            }
            if ((j2 & j4) != j3) {
                v.E(this.w, i6);
                v.F(this.w, i3);
                v.B(this.w, i2);
                v.A(this.w, i4);
                o.R(this.w, num);
                linearLayout = this.x;
                linearLayout.getClass();
                if (labelAlignment != null) {
                    layoutParams = linearLayout.getLayoutParams();
                    if (layoutParams instanceof androidx.constraintlayout.widget.e) {
                        eVar = (androidx.constraintlayout.widget.e) layoutParams;
                        eVar.t = -1;
                        eVar.v = -1;
                        i8 = in.swiggy.android.widget.commons.bindingadapters.c.f69524c[labelAlignment.ordinal()];
                        if (i8 != 1) {
                            eVar.t = 0;
                        } else if (i8 != 2) {
                            eVar.v = 0;
                        } else if (i8 == 3) {
                            p.j();
                            return;
                        } else {
                            eVar.t = 0;
                            eVar.v = 0;
                        }
                        linearLayout.setLayoutParams(layoutParams);
                    }
                }
                com.bumptech.glide.d.y0(this.y, str);
                o.l(this.y, labelFont2);
                dlsTextView = this.y;
                dlsTextView.getClass();
                if (textColor != null) {
                    dlsTextView.setTextColor(textColor);
                }
                this.y.C(themeType);
                com.bumptech.glide.d.y0(this.z, str2);
                o.l(this.z, labelFont);
                this.z.setTextColor(textColor2);
                this.z.C(themeType);
                com.facebook.appevents.c.z0(this.A, z);
                int i17 = i5;
                com.facebook.appevents.c.l0(this.A, i17);
                ImageView imageView = this.A;
                int i18 = i7;
                ColorDrawable colorDrawable = new ColorDrawable(i18);
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_LOW;
                l.J(imageView, str4, colorDrawable, bucketKey$BucketKeyValue);
                com.facebook.appevents.c.z0(this.B, z3);
                com.facebook.appevents.c.l0(this.B, i17);
                l.J(this.B, str3, new ColorDrawable(i18), bucketKey$BucketKeyValue);
                com.facebook.appevents.c.z0(this.C, z4);
                com.facebook.appevents.c.z0(this.D, z5);
                com.facebook.appevents.c.l0(this.D, i17);
                l.J(this.D, strL2, new ColorDrawable(i18), bucketKey$BucketKeyValue);
                com.facebook.appevents.c.z0(this.E, z6);
                com.facebook.appevents.c.l0(this.E, i17);
                l.J(this.E, strL, new ColorDrawable(i18), bucketKey$BucketKeyValue);
            }
        }
        i7 = placeHolderImageRes;
        if ((j2 & j4) != j3) {
            v.E(this.w, i6);
            v.F(this.w, i3);
            v.B(this.w, i2);
            v.A(this.w, i4);
            o.R(this.w, num);
            linearLayout = this.x;
            linearLayout.getClass();
            if (labelAlignment != null) {
                layoutParams = linearLayout.getLayoutParams();
                if (layoutParams instanceof androidx.constraintlayout.widget.e) {
                    eVar = (androidx.constraintlayout.widget.e) layoutParams;
                    eVar.t = -1;
                    eVar.v = -1;
                    i8 = in.swiggy.android.widget.commons.bindingadapters.c.f69524c[labelAlignment.ordinal()];
                    if (i8 != 1) {
                        eVar.t = 0;
                    } else if (i8 != 2) {
                        eVar.v = 0;
                    } else if (i8 == 3) {
                        p.j();
                        return;
                    } else {
                        eVar.t = 0;
                        eVar.v = 0;
                    }
                    linearLayout.setLayoutParams(layoutParams);
                }
            }
            com.bumptech.glide.d.y0(this.y, str);
            o.l(this.y, labelFont2);
            dlsTextView = this.y;
            dlsTextView.getClass();
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
            this.y.C(themeType);
            com.bumptech.glide.d.y0(this.z, str2);
            o.l(this.z, labelFont);
            this.z.setTextColor(textColor2);
            this.z.C(themeType);
            com.facebook.appevents.c.z0(this.A, z);
            int i19 = i5;
            com.facebook.appevents.c.l0(this.A, i19);
            ImageView imageView2 = this.A;
            int i110 = i7;
            ColorDrawable colorDrawable2 = new ColorDrawable(i110);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = BucketKey$BucketKeyValue.MODERATE_LOW;
            l.J(imageView2, str4, colorDrawable2, bucketKey$BucketKeyValue2);
            com.facebook.appevents.c.z0(this.B, z3);
            com.facebook.appevents.c.l0(this.B, i19);
            l.J(this.B, str3, new ColorDrawable(i110), bucketKey$BucketKeyValue2);
            com.facebook.appevents.c.z0(this.C, z4);
            com.facebook.appevents.c.z0(this.D, z5);
            com.facebook.appevents.c.l0(this.D, i19);
            l.J(this.D, strL2, new ColorDrawable(i110), bucketKey$BucketKeyValue2);
            com.facebook.appevents.c.z0(this.E, z6);
            com.facebook.appevents.c.l0(this.E, i19);
            l.J(this.E, strL, new ColorDrawable(i110), bucketKey$BucketKeyValue2);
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
            this.G = 4L;
        }
        C();
    }
}
