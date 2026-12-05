package in.swiggy.android.dodineoutwidgets.databinding;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import kotlin.Unit;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends androidx.databinding.z implements in.swiggy.android.dodineoutwidgets.generated.callback.a {
    public static final SparseIntArray M;
    public final LinearLayout A;
    public final ImageView B;
    public final DlsTextView C;
    public final LinearLayout D;
    public final RestaurantRatingComponent E;
    public final DlsTextView F;
    public final ImageView G;
    public final DlsTextView H;
    public final DlsTextView I;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.r J;
    public final w0 K;
    public long L;
    public final AppCompatImageView w;
    public final LinearLayout x;
    public final FrameLayout y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.content_container, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, M);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[12];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[10];
        ImageView imageView = (ImageView) objArrX[11];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[5];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        ImageView imageView2 = (ImageView) objArrX[2];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[4];
        this.w = appCompatImageView;
        this.x = linearLayout;
        this.y = frameLayout;
        this.z = dlsTextView;
        this.A = linearLayout2;
        this.B = imageView;
        this.C = dlsTextView2;
        this.D = linearLayout3;
        this.E = restaurantRatingComponent;
        this.F = dlsTextView3;
        this.G = imageView2;
        this.H = dlsTextView4;
        this.I = dlsTextView5;
        this.L = -1L;
        appCompatImageView.setTag(null);
        linearLayout.setTag(null);
        frameLayout.setTag(null);
        dlsTextView.setTag(null);
        linearLayout2.setTag(null);
        imageView.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout3.setTag(null);
        restaurantRatingComponent.setTag(null);
        dlsTextView3.setTag(null);
        imageView2.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        K(view);
        this.K = new w0(this, 10);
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
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.r) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.r rVar) {
        this.J = rVar;
        synchronized (this) {
            this.L |= 1;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.dodineoutwidgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.r rVar = this.J;
        if (rVar == null) {
            return null;
        }
        rVar.onClick();
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        float f3;
        TextColor textColor;
        String str;
        String str2;
        int i2;
        TextColor textColor2;
        int i3;
        String str3;
        int i4;
        String str4;
        int i5;
        String str5;
        TextColor textColor3;
        in.swiggy.dls.componentkit.rating.b bVar;
        String str6;
        int i6;
        boolean z;
        boolean z2;
        int i7;
        int i8;
        String str7;
        boolean z3;
        CornerRadius cornerRadius;
        TextColor textColor4;
        int i9;
        int iL;
        float f4;
        TextColor textColor5;
        TextColor textColor6;
        boolean z4;
        int i10;
        boolean z5;
        String str8;
        TextColor textColor7;
        in.swiggy.dls.componentkit.rating.b bVar2;
        boolean z6;
        CornerRadius cornerRadius2;
        String str9;
        boolean z7;
        String str10;
        String str11;
        String str12;
        String str13;
        synchronized (this) {
            j2 = this.L;
            j3 = 0;
            this.L = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.r rVar = this.J;
        long j4 = 3;
        long j5 = j2 & 3;
        if (j5 != 0) {
            if (rVar != null) {
                String str14 = rVar.f46996i;
                boolean z8 = rVar.v;
                boolean z9 = rVar.w;
                int i11 = rVar.f46994g;
                boolean z10 = rVar.x;
                float f5 = rVar.f46995h;
                String str15 = rVar.f46997j;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                TextColor textColor8 = rVar.q;
                in.swiggy.dls.componentkit.rating.b bVar3 = rVar.z;
                boolean z11 = rVar.n;
                CornerRadius cornerRadius3 = rVar.u;
                TextColor textColor9 = rVar.p;
                boolean z12 = rVar.y;
                str10 = rVar.f46998k;
                i7 = rVar.f46993f;
                str11 = rVar.o;
                str12 = rVar.f47000m;
                str7 = rVar.t;
                str13 = rVar.f46999l;
                TextColor textColor10 = rVar.s;
                textColor = rVar.r;
                textColor6 = textColor10;
                textColor5 = textColor9;
                z = z9;
                z7 = z8;
                str9 = str14;
                cornerRadius2 = cornerRadius3;
                z6 = z11;
                bVar2 = bVar3;
                textColor7 = textColor8;
                str8 = str15;
                f4 = f5;
                z5 = z10;
                i10 = i11;
                z4 = z12;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f4 = 0.0f;
                textColor = null;
                textColor5 = null;
                textColor6 = null;
                z4 = false;
                i10 = 0;
                z5 = false;
                str8 = null;
                textColor7 = null;
                bVar2 = null;
                z6 = false;
                cornerRadius2 = null;
                str9 = null;
                z7 = false;
                z = false;
                str10 = null;
                i7 = 0;
                str11 = null;
                str12 = null;
                str7 = null;
                str13 = null;
            }
            if (j5 != 0) {
                j2 |= z7 ? 544L : 272L;
            }
            if ((j2 & j4) != j3) {
                j2 |= z ? 128L : 64L;
            }
            if ((j2 & j4) != j3) {
                j2 |= z5 ? 32768L : 16384L;
            }
            if ((j2 & j4) != j3) {
                j2 |= z6 ? 2048L : FileUtils.ONE_KB;
            }
            if ((j2 & j4) != j3) {
                j2 |= z4 ? 8L : 4L;
            }
            int i12 = z7 ? 0 : 8;
            int i13 = z ? 0 : 8;
            int i14 = z5 ? 0 : 8;
            int i15 = z6 ? 0 : 8;
            textColor4 = textColor5;
            str = str9;
            str6 = str13;
            z3 = z6;
            textColor3 = textColor7;
            i5 = i12;
            i4 = i14;
            i3 = z4 ? 0 : 8;
            i2 = i15;
            int i16 = i10;
            textColor2 = textColor6;
            str2 = str10;
            z2 = z7;
            i6 = i13;
            cornerRadius = cornerRadius2;
            bVar = bVar2;
            str5 = str8;
            str4 = str12;
            f3 = f4;
            str3 = str11;
            i8 = i16;
        } else {
            j2 = j2;
            j3 = 0;
            j4 = 3;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = 0.0f;
            textColor = null;
            str = null;
            str2 = null;
            i2 = 0;
            textColor2 = null;
            i3 = 0;
            str3 = null;
            i4 = 0;
            str4 = null;
            i5 = 0;
            str5 = null;
            textColor3 = null;
            bVar = null;
            str6 = null;
            i6 = 0;
            z = false;
            z2 = false;
            i7 = 0;
            i8 = 0;
            str7 = null;
            z3 = false;
            cornerRadius = null;
            textColor4 = null;
        }
        long j6 = j2 & j4;
        if (j6 != j3) {
            if (!z2) {
                z = false;
            }
            if (j6 != j3) {
                j2 |= z ? 8192L : 4096L;
            }
            i9 = z ? 0 : 8;
        } else {
            i9 = 0;
        }
        if ((j2 & j4) != j3) {
            int i17 = i6;
            kotlin.jvm.internal.m.d(this.w, i3);
            FrameLayout frameLayout = this.y;
            Integer numValueOf = Integer.valueOf(i7);
            Integer numValueOf2 = Integer.valueOf(i8);
            Float fValueOf = Float.valueOf(f3);
            frameLayout.getClass();
            if (i7 <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : in.swiggy.android.dodineoutwidgets.bindingadapters.c.k(frameLayout, 65);
            if (i8 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : in.swiggy.android.dodineoutwidgets.bindingadapters.c.k(frameLayout, 56);
            String str16 = str;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            TextColor textColor11 = textColor;
            if (layoutParams != null && (layoutParams.width != iIntValue || layoutParams.height != iIntValue2)) {
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
                frameLayout.setLayoutParams(layoutParams);
            }
            if (f3 <= f2) {
                fValueOf = null;
            }
            frameLayout.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(1, frameLayout.getResources().getDisplayMetrics().density * (fValueOf != null ? fValueOf.floatValue() : 12.0f), false));
            frameLayout.setClipToOutline(true);
            com.bumptech.glide.d.y0(this.z, str4);
            DlsTextView dlsTextView = this.z;
            dlsTextView.getClass();
            ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                int iK = z3 ? in.swiggy.android.dodineoutwidgets.bindingadapters.c.k(dlsTextView, 3) : 0;
                if (marginLayoutParams.getMarginStart() != iK) {
                    marginLayoutParams.setMarginStart(iK);
                    dlsTextView.setLayoutParams(marginLayoutParams);
                }
            }
            com.facebook.appevents.c.e0(this.z, textColor2);
            kotlin.jvm.internal.m.d(this.A, i4);
            LinearLayout linearLayout = this.A;
            linearLayout.getClass();
            if ((str7 != null && str7.length() != 0) || cornerRadius != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                if (str7 != null) {
                    String str17 = !StringsKt.T(str7) ? str7 : null;
                    if (str17 != null) {
                        if (in.swiggy.android.dlsutils.e.i(str17)) {
                            Context context = linearLayout.getContext();
                            context.getClass();
                            iL = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dlsutils.e.f(str17, "button_background_primary"));
                        } else {
                            iL = in.swiggy.android.dodineoutwidgets.bindingadapters.c.l(str17);
                        }
                        gradientDrawable.setColor(iL);
                    }
                }
                if (cornerRadius != null) {
                    gradientDrawable.setCornerRadius(linearLayout.getResources().getDisplayMetrics().density * cornerRadius.getTopLeft());
                }
                linearLayout.setBackground(gradientDrawable);
            }
            kotlin.jvm.internal.m.d(this.B, i2);
            ImageView imageView = this.B;
            com.google.android.play.core.splitinstall.l.J(imageView, str3, com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.dodineoutwidgets.c.ic_dineout_collection_offer_12dp), BucketKey$BucketKeyValue.MODERATE_LOW);
            com.bumptech.glide.d.y0(this.C, str2);
            com.facebook.appevents.c.e0(this.C, textColor3);
            kotlin.jvm.internal.m.d(this.D, i5);
            this.E.setDataModel(bVar);
            kotlin.jvm.internal.m.d(this.F, i9);
            com.facebook.appevents.c.e0(this.F, textColor11);
            ImageView imageView2 = this.G;
            com.google.android.play.core.splitinstall.l.J(imageView2, str16, com.bumptech.glide.e.q(imageView2.getContext(), in.swiggy.android.dodineoutwidgets.c.do_restaurant_placeholder), BucketKey$BucketKeyValue.MODERATE_HIGH);
            com.bumptech.glide.d.y0(this.H, str6);
            kotlin.jvm.internal.m.d(this.H, i17);
            com.facebook.appevents.c.e0(this.H, textColor11);
            String str18 = str5;
            com.bumptech.glide.d.y0(this.I, str18);
            com.facebook.appevents.c.e0(this.I, textColor4);
            if (androidx.databinding.z.p >= 4) {
                this.G.setContentDescription(str18);
            }
        }
        if ((j2 & 2) != j3) {
            com.facebook.appevents.c.o0(this.x, this.K);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 2L;
        }
        C();
    }
}
