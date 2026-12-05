package in.swiggy.android.dish.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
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
public final class f0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final DlsTextView A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final in.swiggy.android.widget.restaurant.commons.databinding.q D;
    public final DlsTextView E;
    public final DlsIcon F;
    public final DlsTextView G;
    public in.swiggy.android.widget.restaurant.commons.k H;
    public long I;
    public final ImageView w;
    public final DlsTextView x;
    public final ConstraintLayout y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        J = zVar;
        zVar.Q(0, new String[]{"search_repeat_restaurant_rating"}, new int[]{10}, new int[]{in.swiggy.android.widget.restaurant.commons.f.search_repeat_restaurant_rating});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.offer_one_layout, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, J, K);
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        in.swiggy.android.widget.restaurant.commons.databinding.q qVar = (in.swiggy.android.widget.restaurant.commons.databinding.q) objArrX[10];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[8];
        DlsIcon dlsIcon = (DlsIcon) objArrX[9];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = constraintLayout;
        this.z = appCompatImageView;
        this.A = dlsTextView2;
        this.B = appCompatImageView2;
        this.C = dlsTextView3;
        this.D = qVar;
        this.E = dlsTextView4;
        this.F = dlsIcon;
        this.G = dlsTextView5;
        this.I = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView3.setTag(null);
        if (qVar != null) {
            qVar.f10148k = this;
        }
        dlsTextView4.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView5.setTag(null);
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
                this.I |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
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
        this.H = kVar;
        synchronized (this) {
            this.I |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:65:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x010e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0133  */
    /* JADX WARN: Code duplicated, block: B:83:0x0142  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        float dimension;
        float f2;
        boolean z;
        boolean z2;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        String str;
        String str2;
        Drawable drawable;
        boolean z3;
        boolean z4;
        TextColor textColor;
        IconColor iconColor;
        Function0 function0;
        String str3;
        int i3;
        int i4;
        boolean z5;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar2;
        boolean z6;
        boolean z7;
        long j7;
        int i5;
        int i6;
        ObservableFloat observableFloat;
        ObservableInt observableInt;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar3;
        String str4;
        String str5;
        Drawable drawable2;
        Restaurant restaurant;
        boolean z8;
        TextColor textColor2;
        IconColor iconColor2;
        Function0 function1;
        String str6;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        boolean z9;
        int iG;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.H;
        long j8 = 48;
        if ((59 & j2) != 0) {
            long j9 = j2 & 48;
            if (j9 != 0) {
                if (kVar != null) {
                    iG = kVar.g();
                    j3 = 56;
                    drawable2 = (Drawable) kVar.B.getF87262a();
                    restaurant = kVar.f77207a;
                    j4 = 50;
                    RestaurantSla restaurantSla = restaurant.sla;
                    z8 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
                    textColor2 = kVar.H;
                    j5 = 49;
                    iconColor2 = kVar.I;
                    function1 = kVar.b;
                    str6 = kVar.f77218m;
                    mVar = kVar.u;
                    z9 = kVar.U;
                    str5 = kVar.s;
                    str4 = kVar.n;
                    bVar3 = kVar.T;
                } else {
                    j3 = 56;
                    j4 = 50;
                    j5 = 49;
                    bVar3 = null;
                    str4 = null;
                    str5 = null;
                    drawable2 = null;
                    restaurant = null;
                    z8 = false;
                    textColor2 = null;
                    iconColor2 = null;
                    function1 = null;
                    str6 = null;
                    mVar = null;
                    z9 = false;
                    iG = 0;
                }
                boolean z10 = mVar != null ? mVar.f77228j : false;
                if (j9 != 0) {
                    j2 |= z10 ? 128L : 64L;
                }
                String strO = restaurant != null ? restaurant.o() : null;
                boolean z11 = (str4 != null ? str4.length() : 0) > 0;
                if ((j2 & j8) != 0) {
                    j2 |= z11 ? 512L : 256L;
                }
                function0 = function1;
                textColor = textColor2;
                dimension = this.B.getResources().getDimension(z11 ? in.swiggy.android.commonsui.ui.g.dimen_4dp : in.swiggy.android.commonsui.ui.g.dimen_1dp);
                str2 = strO;
                z6 = z11;
                bVar2 = bVar3;
                String str7 = str5;
                z2 = z10;
                j2 = j2;
                i2 = iG;
                z7 = z9;
                str3 = str6;
                iconColor = iconColor2;
                z4 = z8;
                drawable = drawable2;
                str = str7;
            } else {
                j8 = 48;
                j3 = 56;
                j4 = 50;
                j5 = 49;
                bVar2 = null;
                z2 = false;
                z6 = false;
                str = null;
                str2 = null;
                drawable = null;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z4 = false;
                textColor = null;
                iconColor = null;
                function0 = null;
                str3 = null;
                z7 = false;
                i2 = 0;
            }
            if ((j2 & j5) != 0) {
                j7 = j2;
                ObservableInt observableInt2 = kVar != null ? kVar.F : null;
                i5 = 0;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                }
                if ((j7 & j4) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.E;
                    } else {
                        observableInt = null;
                    }
                    i4 = i6;
                    R(1, observableInt);
                    i3 = observableInt != null ? observableInt.b : 0;
                    if ((j7 & j3) == 0) {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        if (kVar != null) {
                            observableFloat = kVar.G;
                        } else {
                            observableFloat = null;
                        }
                        R(3, observableFloat);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                    }
                    z3 = z6;
                    bVar = bVar2;
                    z = z7;
                    j6 = j7;
                } else {
                    i4 = i6;
                }
                if ((j7 & j3) == 0) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    if (kVar != null) {
                        observableFloat = kVar.G;
                    } else {
                        observableFloat = null;
                    }
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                }
                z3 = z6;
                bVar = bVar2;
                z = z7;
                j6 = j7;
            } else {
                j7 = j2;
                i5 = 0;
            }
            i6 = i5;
            if ((j7 & j4) != 0) {
                if (kVar != null) {
                    observableInt = kVar.E;
                } else {
                    observableInt = null;
                }
                i4 = i6;
                R(1, observableInt);
                if (observableInt != null) {
                }
                if ((j7 & j3) == 0) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    if (kVar != null) {
                        observableFloat = kVar.G;
                    } else {
                        observableFloat = null;
                    }
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                }
                z3 = z6;
                bVar = bVar2;
                z = z7;
                j6 = j7;
            } else {
                i4 = i6;
            }
            if ((j7 & j3) == 0) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (kVar != null) {
                    observableFloat = kVar.G;
                } else {
                    observableFloat = null;
                }
                R(3, observableFloat);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            z3 = z6;
            bVar = bVar2;
            z = z7;
            j6 = j7;
        } else {
            j8 = 48;
            j3 = 56;
            j4 = 50;
            j5 = 49;
            j6 = j2;
            i2 = 0;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            z2 = false;
            bVar = null;
            str = null;
            str2 = null;
            drawable = null;
            z3 = false;
            z4 = false;
            textColor = null;
            iconColor = null;
            function0 = null;
            str3 = null;
            i3 = 0;
            i4 = 0;
        }
        long j10 = j6 & j8;
        if (j10 != 0) {
            z5 = z2 ? z3 : false;
        } else {
            z5 = false;
        }
        if (j10 != 0) {
            String str8 = str3;
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.x, z2);
            com.facebook.appevents.c.o0(this.y, function0);
            com.facebook.appevents.c.v0(this.z, drawable);
            com.facebook.appevents.c.z0(this.z, z3);
            com.bumptech.glide.d.y0(this.A, str);
            com.facebook.appevents.c.z0(this.A, z3);
            kotlin.jvm.internal.m.i0(this.B, dimension);
            com.facebook.appevents.c.z0(this.B, z2);
            com.facebook.appevents.c.i0(this.B, i2);
            com.facebook.appevents.c.z0(this.C, z5);
            this.D.Z(bVar);
            com.bumptech.glide.d.y0(this.E, str2);
            com.facebook.appevents.c.e0(this.E, textColor);
            com.facebook.appevents.c.d0(this.F, iconColor);
            com.facebook.appevents.c.z0(this.F, z4);
            com.bumptech.glide.d.y0(this.G, str8);
            if (androidx.databinding.z.p >= 4) {
                this.G.setContentDescription(str8);
            }
        }
        if ((j6 & j3) != 0) {
            kotlin.jvm.internal.m.j0(this.B, f2);
        }
        if ((j6 & j5) != 0) {
            com.facebook.appevents.c.k0(this.B, i4);
        }
        if ((j6 & j4) != 0) {
            com.facebook.appevents.c.l0(this.B, i3);
        }
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 32L;
        }
        this.D.t();
        C();
    }
}
