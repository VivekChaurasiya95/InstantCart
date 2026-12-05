package in.swiggy.android.widget.restaurant.commons.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.network.interceptors.v;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends z {
    public static final androidx.work.impl.model.z M;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final ImageView D;
    public final f E;
    public final ImageView F;
    public final r G;
    public final DlsTextView H;
    public final o I;
    public in.swiggy.android.widget.restaurant.commons.k J;
    public final a K;
    public long L;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(14);
        M = zVar;
        zVar.Q(0, new String[]{"layout_view_items_chevron", "search_restaurant_rating_v4", "layout_cashback_and_freedel_offers", "layout_dish_search_v4_swiggy_one"}, new int[]{10, 11, 12, 13}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_view_items_chevron, in.swiggy.android.widget.restaurant.commons.f.search_restaurant_rating_v4, in.swiggy.android.widget.restaurant.commons.f.layout_cashback_and_freedel_offers, in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_swiggy_one});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 14, M, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        ImageView imageView = (ImageView) objArrX[7];
        f fVar = (f) objArrX[13];
        ImageView imageView2 = (ImageView) objArrX[6];
        r rVar = (r) objArrX[11];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[2];
        o oVar = (o) objArrX[10];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.A = appCompatImageView3;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.D = imageView;
        this.E = fVar;
        this.F = imageView2;
        this.G = rVar;
        this.H = dlsTextView4;
        this.I = oVar;
        this.L = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        constraintLayout.setTag(null);
        a aVar = (a) objArrX[12];
        this.K = aVar;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        appCompatImageView3.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        imageView.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
        }
        imageView2.setTag(null);
        if (rVar != null) {
            rVar.f10148k = this;
        }
        dlsTextView4.setTag(null);
        if (oVar != null) {
            oVar.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.K.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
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
        this.J = kVar;
        synchronized (this) {
            this.L |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float f3;
        float f4;
        float f5;
        String str;
        String str2;
        Function0 function0;
        Drawable drawable;
        String str3;
        String str4;
        TextColor textColor;
        String str5;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        String str6;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        float f6;
        float f7;
        float f8;
        float dimension;
        float dimension2;
        in.swiggy.android.widget.restaurant.commons.m mVar2;
        String str7;
        String str8;
        String str9;
        String str10;
        Function0 function1;
        Drawable drawable2;
        TextColor textColor2;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar2;
        String str11;
        boolean z10;
        boolean z11;
        boolean zH;
        boolean zF;
        int iIntValue;
        String str12;
        in.swiggy.android.widget.restaurant.commons.m mVar3;
        String str13;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.J;
        long j6 = 101 & j2;
        long j7 = 97;
        long j8 = 96;
        float f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        String str14 = null;
        if (j6 != 0) {
            if ((j2 & 97) == 0) {
                z9 = false;
            } else {
                ObservableBoolean observableBoolean = kVar != null ? kVar.x : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z9 = observableBoolean.b;
                } else {
                    z9 = false;
                }
            }
            long j9 = j2 & 96;
            if (j9 != 0) {
                if (kVar != null) {
                    drawable2 = (Drawable) kVar.B.getF87262a();
                    str13 = kVar.d0;
                    j4 = 100;
                    f6 = kVar.Y;
                    str8 = kVar.f77218m;
                    j5 = 4096;
                    str9 = kVar.t;
                    z2 = kVar.U;
                    z3 = kVar.f0;
                    z10 = kVar.y.b && !z3;
                    str10 = kVar.r;
                    function1 = kVar.b;
                    TextColor textColor3 = kVar.e0;
                    mVar3 = kVar.u;
                    zH = kVar.h();
                    zF = kVar.f();
                    textColor2 = textColor3;
                    iIntValue = ((Number) kVar.Z.getF87262a()).intValue();
                    f8 = kVar.v;
                    bVar2 = kVar.T;
                    str12 = kVar.q;
                } else {
                    j4 = 100;
                    j5 = 4096;
                    f6 = 0.0f;
                    f8 = 0.0f;
                    str12 = null;
                    mVar3 = null;
                    str13 = null;
                    str8 = null;
                    str9 = null;
                    str10 = null;
                    function1 = null;
                    drawable2 = null;
                    textColor2 = null;
                    bVar2 = null;
                    z2 = false;
                    z3 = false;
                    z10 = false;
                    zH = false;
                    zF = false;
                    iIntValue = 0;
                }
                if (j9 != 0) {
                    j2 |= z2 ? 1280L : 640L;
                }
                if ((j2 & j8) != 0) {
                    j2 |= z3 ? 16384L : 8192L;
                }
                AppCompatImageView appCompatImageView = this.A;
                dimension = z2 ? appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp) : appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_neg_1dp);
                View view = this.f10142e;
                dimension2 = z2 ? view.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp) : view.getResources().getDimension(in.swiggy.android.widget.restaurant.commons.c.dimen_negative_1_5dp);
                ConstraintLayout constraintLayout = this.y;
                float dimension3 = z3 ? constraintLayout.getResources().getDimension(in.swiggy.android.dls.h.spacing_small) : constraintLayout.getResources().getDimension(in.swiggy.android.dls.h.spacing_medium);
                boolean z12 = (str12 != 0 ? str12.length() : 0) > 0;
                if ((j2 & j8) != 0) {
                    j2 = z12 ? j2 | j5 : j2 | 2048;
                }
                str7 = str13;
                mVar2 = mVar3;
                boolean z13 = z12;
                f7 = dimension3;
                j2 = j2;
                z11 = z13;
                str11 = str12;
            } else {
                j7 = 97;
                j8 = 96;
                j4 = 100;
                j5 = 4096;
                f6 = 0.0f;
                f7 = 0.0f;
                f8 = 0.0f;
                dimension = 0.0f;
                dimension2 = 0.0f;
                mVar2 = null;
                str7 = null;
                str8 = null;
                str9 = null;
                str10 = null;
                function1 = null;
                drawable2 = null;
                textColor2 = null;
                bVar2 = null;
                str11 = null;
                z2 = false;
                z3 = false;
                z10 = false;
                z11 = false;
                zH = false;
                zF = false;
                iIntValue = 0;
            }
            long j10 = j2;
            if ((j2 & j4) != 0) {
                ObservableField observableField = kVar != null ? kVar.J : null;
                R(2, observableField);
                if (observableField != null) {
                    str14 = (String) observableField.e();
                }
            }
            str = str9;
            str2 = str10;
            drawable = drawable2;
            str6 = str14;
            bVar = bVar2;
            f9 = dimension;
            z4 = z9;
            str4 = str7;
            function0 = function1;
            f3 = f7;
            textColor = textColor2;
            f5 = f8;
            str5 = str8;
            z6 = z11;
            z7 = zH;
            i2 = iIntValue;
            j3 = j10;
            mVar = mVar2;
            f4 = f6;
            z = zF;
            f2 = dimension2;
            z5 = z10;
            str3 = str11;
        } else {
            j3 = j2;
            j7 = 97;
            j8 = 96;
            j4 = 100;
            j5 = 4096;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
            str = null;
            str2 = null;
            function0 = null;
            drawable = null;
            str3 = null;
            str4 = null;
            textColor = null;
            str5 = null;
            mVar = null;
            bVar = null;
            str6 = null;
            z = false;
            i2 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        }
        boolean z14 = (j3 & j5) != 0 ? !z3 : false;
        long j11 = j3 & j8;
        if (j11 != 0) {
            z8 = z6 ? z14 : false;
        } else {
            z8 = false;
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.google.android.play.core.splitinstall.l.K(this.x, str, BucketKey$BucketKeyValue.PASSIVE);
            v.A(this.y, f3);
            androidx.transition.h.S(this.y, Haptic.Weak, function0);
            kotlin.jvm.internal.m.i0(this.K.f10142e, f2);
            this.K.Z(kVar);
            com.bumptech.glide.d.y0(this.z, str4);
            com.facebook.appevents.c.z0(this.z, z3);
            this.z.setTextColor(textColor);
            com.facebook.appevents.c.v0(this.A, drawable);
            kotlin.jvm.internal.m.i0(this.A, f9);
            com.facebook.appevents.c.z0(this.A, z);
            com.bumptech.glide.d.y0(this.B, str3);
            com.facebook.appevents.c.z0(this.B, z8);
            kotlin.jvm.internal.m.i0(this.C, i2);
            com.facebook.appevents.c.z0(this.C, z);
            com.facebook.appevents.c.z0(this.D, z8);
            ImageView imageView = this.D;
            com.google.android.play.core.splitinstall.l.J(imageView, str2, com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.widget.commons.f.ic_discount_ux4), BucketKey$BucketKeyValue.AGGRESSIVE);
            kotlin.jvm.internal.m.j0(this.E.f10142e, f5);
            com.facebook.appevents.c.z0(this.E.f10142e, z7);
            this.E.Z(mVar);
            com.facebook.appevents.c.z0(this.F, z5);
            kotlin.jvm.internal.m.j0(this.G.f10142e, f4);
            this.G.Z(bVar);
            String str15 = str5;
            in.swiggy.android.notificationkit.processors.b.j(this.H, str15);
            this.I.Z(kVar);
            if (z.p >= 4) {
                this.H.setContentDescription(str15);
            }
        }
        if ((j3 & j7) != 0) {
            com.facebook.appevents.c.z0(this.x, z4);
        }
        if ((j3 & j4) != 0) {
            com.bumptech.glide.d.y0(this.C, str6);
        }
        this.I.h();
        this.G.h();
        this.K.h();
        this.E.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.I.p() || this.G.p() || this.K.p() || this.E.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 64L;
        }
        this.I.t();
        this.G.t();
        this.K.t();
        this.E.t();
        C();
    }
}
