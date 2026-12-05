package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z G;
    public final in.swiggy.android.widget.restaurant.commons.databinding.m A;
    public final DlsTextView B;
    public final DlsIcon C;
    public final DlsTextView D;
    public in.swiggy.android.widget.restaurant.commons.k E;
    public long F;
    public final ImageView w;
    public final FrameLayout x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        G = zVar;
        zVar.Q(5, new String[]{"layout_offers_view_compact"}, new int[]{7}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_offers_view_compact});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, G, null);
        ImageView imageView = (ImageView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        in.swiggy.android.widget.restaurant.commons.databinding.m mVar = (in.swiggy.android.widget.restaurant.commons.databinding.m) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsIcon dlsIcon = (DlsIcon) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = frameLayout;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.A = mVar;
        this.B = dlsTextView2;
        this.C = dlsIcon;
        this.D = dlsTextView3;
        this.F = -1L;
        imageView.setTag(null);
        frameLayout.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        if (mVar != null) {
            mVar.f10148k = this;
        }
        dlsTextView2.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView3.setTag(null);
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
                this.F |= 1;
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
            this.F |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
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
        this.E = kVar;
        synchronized (this) {
            this.F |= 4;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        float dimension;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        TextColor textColor;
        IconColor iconColor;
        Function0 function0;
        TextColor textColor2;
        String str;
        String str2;
        String str3;
        TextColor textColor3;
        IconColor iconColor2;
        Function0 function1;
        TextColor textColor4;
        String strO;
        boolean z6;
        int i3;
        boolean z7;
        boolean z8;
        String str4;
        long j4;
        Resources resources;
        int i4;
        Restaurant restaurant;
        synchronized (this) {
            j2 = this.F;
            j3 = 0;
            this.F = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.E;
        long j5 = 13;
        long j6 = 12;
        if ((j2 & 13) != 0) {
            long j7 = j2 & 12;
            if (j7 != 0) {
                if (kVar != null) {
                    restaurant = kVar.f77207a;
                    RestaurantSla restaurantSla = restaurant.sla;
                    z8 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
                    str4 = kVar.d0;
                    textColor3 = kVar.H;
                    iconColor2 = kVar.I;
                    function1 = kVar.b;
                    textColor4 = kVar.e0;
                    str = kVar.f77218m;
                    z2 = kVar.U;
                    z6 = kVar.f0;
                    i3 = kVar.h0;
                } else {
                    textColor3 = null;
                    iconColor2 = null;
                    function1 = null;
                    textColor4 = null;
                    str = null;
                    z2 = false;
                    z6 = false;
                    i3 = 0;
                    restaurant = null;
                    z8 = false;
                    str4 = null;
                }
                if (j7 != 0) {
                    j2 |= z8 ? 128L : 64L;
                }
                strO = restaurant != null ? restaurant.o() : null;
                z7 = !z6;
            } else {
                j3 = 0;
                j5 = 13;
                j6 = 12;
                textColor3 = null;
                iconColor2 = null;
                function1 = null;
                textColor4 = null;
                strO = null;
                str = null;
                z2 = false;
                z6 = false;
                i3 = 0;
                z7 = false;
                z8 = false;
                str4 = null;
            }
            long j8 = j2;
            ObservableBoolean observableBoolean = kVar != null ? kVar.j0 : null;
            R(0, observableBoolean);
            boolean z9 = observableBoolean != null ? observableBoolean.b : false;
            if ((j8 & j5) != j3) {
                j4 = j8 | (z9 ? 32L : 16L);
            } else {
                j4 = j8;
            }
            FrameLayout frameLayout = this.x;
            if (z9) {
                resources = frameLayout.getResources();
                i4 = in.swiggy.android.commonsui.ui.g.dimen_neg_4dp;
            } else {
                resources = frameLayout.getResources();
                i4 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            }
            TextColor textColor5 = textColor3;
            dimension = resources.getDimension(i4);
            j2 = j4;
            z5 = z8;
            i2 = i3;
            z3 = z6;
            str2 = str4;
            z4 = z7;
            str3 = strO;
            textColor2 = textColor4;
            function0 = function1;
            iconColor = iconColor2;
            textColor = textColor5;
            z = false;
        } else {
            j3 = 0;
            j5 = 13;
            j6 = 12;
            z = false;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z2 = false;
            z3 = false;
            i2 = 0;
            z4 = false;
            z5 = false;
            textColor = null;
            iconColor = null;
            function0 = null;
            textColor2 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j9 = j2 & j6;
        if (j9 != j3 && z5) {
            z = z4;
        }
        long j10 = j2;
        boolean z10 = z;
        if (j9 != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
            kotlin.jvm.internal.m.c0(i2, this.x);
            com.facebook.appevents.c.z0(this.x, z4);
            com.facebook.appevents.c.o0(this.y, function0);
            com.bumptech.glide.d.y0(this.z, str2);
            com.facebook.appevents.c.z0(this.z, z3);
            this.z.setTextColor(textColor2);
            this.A.Z(kVar);
            com.bumptech.glide.d.y0(this.B, str3);
            com.facebook.appevents.c.z0(this.B, z4);
            com.facebook.appevents.c.e0(this.B, textColor);
            com.facebook.appevents.c.d0(this.C, iconColor);
            com.facebook.appevents.c.z0(this.C, z10);
            com.bumptech.glide.d.y0(this.D, str);
            if (androidx.databinding.z.p >= 4) {
                this.D.setContentDescription(str);
            }
        }
        if ((j10 & j5) != j3) {
            kotlin.jvm.internal.m.i0(this.x, dimension);
        }
        this.A.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
                    return true;
                }
                return this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 8L;
        }
        this.A.t();
        C();
    }
}
