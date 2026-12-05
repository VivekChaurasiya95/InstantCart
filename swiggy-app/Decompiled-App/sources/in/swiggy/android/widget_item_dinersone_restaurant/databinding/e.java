package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_item_dinersone_restaurant.l;
import in.swiggy.android.widget_item_dinersone_restaurant.w;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends z {
    public static final SparseIntArray L;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final ConstraintLayout F;
    public final DlsTextView G;
    public final AppCompatImageView H;
    public in.swiggy.android.widget_item_dinersone_restaurant.f I;
    public final MaterialCardView J;
    public long K;
    public final View w;
    public final DLSLottieAnimationView x;
    public final AppCompatImageView y;
    public final ImageCard z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(w.iv_top_tag_icon, 14);
        sparseIntArray.put(w.favorite_container, 15);
        sparseIntArray.put(w.rating_icon, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 17, null, L);
        View view2 = (View) objArrX[9];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        ImageCard imageCard = (ImageCard) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[13];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[12];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[11];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[10];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        this.w = view2;
        this.x = dLSLottieAnimationView;
        this.y = appCompatImageView;
        this.z = imageCard;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.D = dlsTextView4;
        this.E = dlsTextView5;
        this.F = constraintLayout;
        this.G = dlsTextView6;
        this.H = appCompatImageView2;
        this.K = -1L;
        view2.setTag(null);
        dLSLottieAnimationView.setTag(null);
        appCompatImageView.setTag(null);
        imageCard.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        this.J = materialCardView;
        materialCardView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView6.setTag(null);
        appCompatImageView2.setTag(null);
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
                this.K |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.widget_item_dinersone_restaurant.f) obj;
        synchronized (this) {
            this.K |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        boolean z;
        boolean z2;
        String str;
        String str2;
        String str3;
        in.swiggy.android.dls.imageloading.h hVar;
        l lVar;
        String str4;
        int i3;
        in.swiggy.android.widget_item_dinersone_restaurant.d dVar;
        boolean z3;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        long j4;
        boolean z4;
        boolean z5;
        String str11;
        String str12;
        String str13;
        String str14;
        int i4;
        String str15;
        String str16;
        in.swiggy.android.widget_item_dinersone_restaurant.d dVar2;
        String str17;
        String str18;
        int i5;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVar;
        String str19;
        String str20;
        boolean zBooleanValue;
        in.swiggy.android.dls.imageloading.h hVar2;
        String str21;
        String str22;
        String str23;
        boolean zBooleanValue2;
        in.swiggy.android.widget_item_dinersone_restaurant.d dVar3;
        String str24;
        String str25;
        String str26;
        String str27;
        l lVar2;
        synchronized (this) {
            j2 = this.K;
            j3 = 0;
            this.K = 0L;
        }
        in.swiggy.android.widget_item_dinersone_restaurant.f fVar = this.I;
        long j5 = 15;
        long j6 = 12;
        if ((j2 & 15) != 0) {
            long j7 = j2 & 12;
            if (j7 != 0) {
                if (fVar != null) {
                    str24 = (String) fVar.g2.getF87262a();
                    str25 = (String) fVar.e2.b;
                    if (str25 == null) {
                        str25 = "";
                    }
                    str19 = (String) fVar.i2.getF87262a();
                    str20 = (String) fVar.d2.b;
                    if (str20 == null) {
                        str20 = "";
                    }
                    zBooleanValue = ((Boolean) fVar.h2.getF87262a()).booleanValue();
                    hVar2 = (in.swiggy.android.dls.imageloading.h) fVar.a2.getF87262a();
                    str22 = (String) fVar.j2.getF87262a();
                    str23 = (String) fVar.l2.getF87262a();
                    dVar3 = new in.swiggy.android.widget_item_dinersone_restaurant.d(fVar, 6);
                    str21 = (String) fVar.f2.getF87262a();
                    in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVarD1 = fVar.d1();
                    zBooleanValue2 = ((Boolean) fVar.k2.getF87262a()).booleanValue();
                    aVar = aVarD1;
                } else {
                    aVar = null;
                    str19 = null;
                    str20 = null;
                    zBooleanValue = false;
                    hVar2 = null;
                    str21 = null;
                    str22 = null;
                    str23 = null;
                    zBooleanValue2 = false;
                    dVar3 = null;
                    str24 = null;
                    str25 = null;
                }
                if (j7 != 0) {
                    j2 |= zBooleanValue ? 32L : 16L;
                }
                boolean zIsEmpty = str24 != null ? str24.isEmpty() : false;
                int i6 = zBooleanValue ? 0 : 4;
                if (aVar != null) {
                    String str28 = aVar.b;
                    String str29 = aVar.f82778a;
                    l lVar3 = aVar.z;
                    str26 = aVar.w;
                    lVar2 = lVar3;
                    str27 = str29;
                    str7 = str28;
                } else {
                    str26 = null;
                    str27 = null;
                    lVar2 = null;
                    str7 = null;
                }
                if ((j2 & j6) != j3) {
                    j2 |= !zIsEmpty ? 128L : 64L;
                }
                String str30 = str19;
                str11 = str26;
                String str31 = str20;
                str12 = str27;
                j2 = j2;
                str18 = str25;
                i5 = zIsEmpty == 0 ? 0 : 4;
                dVar2 = dVar3;
                str17 = str24;
                str16 = str23;
                z3 = zBooleanValue2;
                str4 = str21;
                str15 = str22;
                hVar = hVar2;
                lVar = lVar2;
                str14 = str31;
                i4 = i6;
                str13 = str30;
            } else {
                j3 = 0;
                j5 = 15;
                j6 = 12;
                str11 = null;
                str12 = null;
                str13 = null;
                str14 = null;
                i4 = 0;
                hVar = null;
                lVar = null;
                str4 = null;
                str15 = null;
                str16 = null;
                z3 = false;
                dVar2 = null;
                str17 = null;
                str18 = null;
                i5 = 0;
                str7 = null;
            }
            long j8 = j2;
            if (fVar != null) {
                observableBoolean2 = fVar.c2;
                observableBoolean = fVar.E;
            } else {
                observableBoolean = null;
                observableBoolean2 = null;
            }
            R(0, observableBoolean2);
            R(1, observableBoolean);
            boolean z6 = observableBoolean2 != null ? observableBoolean2.b : false;
            if (observableBoolean != null) {
                str9 = str11;
                str10 = str14;
                str8 = str15;
                str6 = str16;
                dVar = dVar2;
                str5 = str17;
                str2 = str18;
                z = z6;
                i3 = i4;
                j2 = j8;
                str3 = str13;
                str = str12;
                z2 = observableBoolean.b;
                i2 = i5;
            } else {
                str9 = str11;
                str10 = str14;
                str8 = str15;
                str6 = str16;
                dVar = dVar2;
                str5 = str17;
                str2 = str18;
                i2 = i5;
                z = z6;
                i3 = i4;
                j2 = j8;
                str3 = str13;
                str = str12;
                z2 = false;
            }
        } else {
            j3 = 0;
            j5 = 15;
            j6 = 12;
            i2 = 0;
            z = false;
            z2 = false;
            str = null;
            str2 = null;
            str3 = null;
            hVar = null;
            lVar = null;
            str4 = null;
            i3 = 0;
            dVar = null;
            z3 = false;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
            str10 = null;
        }
        if ((j2 & j6) != j3) {
            j4 = j2;
            m.d(this.w, i3);
            com.facebook.appevents.c.o0(this.x, dVar);
            String str32 = str6;
            z4 = z;
            z5 = z2;
            com.facebook.appevents.c.W(this.x, str2, null, null, null, null);
            m.d(this.y, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str5);
            u.f(this.z, str32, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.facebook.appevents.c.o0(this.J, lVar);
            com.bumptech.glide.d.y0(this.A, str4);
            m.d(this.A, i3);
            com.bumptech.glide.d.y0(this.B, str7);
            com.bumptech.glide.d.y0(this.C, str);
            com.bumptech.glide.d.y0(this.D, str3);
            com.bumptech.glide.d.y0(this.E, str8);
            com.facebook.appevents.c.z0(this.F, z3);
            com.bumptech.glide.d.y0(this.G, str9);
            if (z.p >= 4) {
                this.x.setContentDescription(str10);
            }
        } else {
            j4 = j2;
            z4 = z;
            z5 = z2;
        }
        if ((j4 & j5) != j3) {
            in.swiggy.android.nux.loginlimit.h.b0(this.x, z5, z4);
        }
        if ((j4 & 8) != j3) {
            AppCompatImageView appCompatImageView = this.H;
            appCompatImageView.getClass();
            appCompatImageView.post(new com.swiggy.android.dw.renderer.view.utils.video.a(appCompatImageView, 19));
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 8L;
        }
        C();
    }
}
