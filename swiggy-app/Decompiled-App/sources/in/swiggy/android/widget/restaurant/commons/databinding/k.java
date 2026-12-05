package in.swiggy.android.widget.restaurant.commons.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
import in.swiggy.android.widget.restaurant.commons.RestaurantDetailsDataModel$BadgesPosition;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends z {
    public static final androidx.work.impl.model.z K;
    public static final SparseIntArray L;
    public final AppCompatImageView A;
    public final ConstraintLayout B;
    public final AppCompatImageView C;
    public final DlsTextView D;
    public final d E;
    public final g F;
    public final r G;
    public final DlsTextView H;
    public in.swiggy.android.widget.restaurant.commons.k I;
    public long J;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final BadgeSlotView y;
    public final BadgeSlotView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(14);
        K = zVar;
        zVar.Q(1, new String[]{"search_restaurant_rating_v4", "layout_dish_search_v4_swiggy_one_optimised", "layout_dish_search_v4_offers_optimised_toing"}, new int[]{10, 11, 12}, new int[]{in.swiggy.android.widget.restaurant.commons.f.search_restaurant_rating_v4, in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_swiggy_one_optimised, in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_offers_optimised_toing});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.restaurant.commons.e.rx_name_top_view, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 14, K, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        BadgeSlotView badgeSlotView = (BadgeSlotView) objArrX[3];
        BadgeSlotView badgeSlotView2 = (BadgeSlotView) objArrX[9];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        d dVar = (d) objArrX[12];
        g gVar2 = (g) objArrX[11];
        r rVar = (r) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = badgeSlotView;
        this.z = badgeSlotView2;
        this.A = appCompatImageView3;
        this.B = constraintLayout;
        this.C = appCompatImageView4;
        this.D = dlsTextView;
        this.E = dVar;
        this.F = gVar2;
        this.G = rVar;
        this.H = dlsTextView2;
        this.J = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        badgeSlotView.setTag(null);
        badgeSlotView2.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView4.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        if (rVar != null) {
            rVar.f10148k = this;
        }
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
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
        this.I = kVar;
        synchronized (this) {
            this.J |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:78:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x016a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        String str;
        String str2;
        String str3;
        in.swiggy.dls.componentkit.slot.b bVar2;
        Function0 function0;
        TextColor textColor;
        String str4;
        long j7;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        String str5;
        String str6;
        String str7;
        in.swiggy.dls.componentkit.slot.b bVar3;
        Function0 function1;
        TextColor textColor2;
        in.swiggy.android.widget.restaurant.commons.m mVar2;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar4;
        boolean z8;
        boolean z9;
        int i4;
        long j8;
        boolean z10;
        boolean z11;
        ObservableField observableField;
        long j9;
        String str8;
        String str9;
        String str10;
        in.swiggy.dls.componentkit.slot.b bVar5;
        Function0 function2;
        TextColor textColor3;
        in.swiggy.android.widget.restaurant.commons.m mVar3;
        boolean z12;
        boolean z13;
        boolean z14;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.I;
        String str11 = null;
        if ((399 & j2) != 0) {
            if ((j2 & 385) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = kVar != null ? kVar.x : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            long j10 = j2 & 384;
            if (j10 != 0) {
                if (kVar != null) {
                    str5 = kVar.d0;
                    j3 = 392;
                    str9 = kVar.f77218m;
                    str10 = kVar.t;
                    j4 = 388;
                    z13 = kVar.f0;
                    bVar5 = kVar.f77217l;
                    j5 = 386;
                    function2 = kVar.b;
                    textColor3 = kVar.e0;
                    j6 = 16384;
                    mVar3 = kVar.u;
                    z14 = kVar.W;
                    z12 = kVar.V;
                    str8 = kVar.p;
                    bVar4 = kVar.T;
                } else {
                    j3 = 392;
                    j4 = 388;
                    j5 = 386;
                    j6 = 16384;
                    bVar4 = null;
                    str8 = null;
                    str5 = null;
                    str9 = null;
                    str10 = null;
                    bVar5 = null;
                    function2 = null;
                    textColor3 = null;
                    mVar3 = null;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                }
                if (j10 != 0) {
                    j2 |= z13 ? 4096L : 2048L;
                }
                ConstraintLayout constraintLayout = this.B;
                float dimension = z13 ? constraintLayout.getResources().getDimension(in.swiggy.android.dls.h.spacing_small) : constraintLayout.getResources().getDimension(in.swiggy.android.dls.h.spacing_medium);
                boolean z15 = (str8 != null ? str8.length() : 0) > 0;
                if ((j2 & 384) != 0) {
                    j2 = z15 ? j2 | j6 : j2 | 8192;
                }
                z8 = z15;
                boolean z16 = z12;
                f2 = dimension;
                j2 = j2;
                z9 = z14;
                mVar2 = mVar3;
                textColor2 = textColor3;
                function1 = function2;
                bVar3 = bVar5;
                z4 = z13;
                str7 = str10;
                str6 = str9;
                z3 = z16;
            } else {
                j3 = 392;
                j4 = 388;
                j5 = 386;
                j6 = 16384;
                f2 = 0.0f;
                str5 = null;
                str6 = null;
                str7 = null;
                bVar3 = null;
                function1 = null;
                textColor2 = null;
                mVar2 = null;
                bVar4 = null;
                z8 = false;
                z3 = false;
                z4 = false;
                z9 = false;
            }
            long j11 = j2 & j5;
            long j12 = j2;
            if (j11 != 0) {
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.X : null;
                R(1, observableBoolean2);
                boolean z17 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j11 != 0) {
                    j9 = j12 | (z17 ? FileUtils.ONE_KB : 512L);
                } else {
                    j9 = j12;
                }
                i4 = z17 ? 0 : 8;
                j2 = j9;
            } else {
                i4 = 0;
            }
            if ((j2 & j4) != 0) {
                j8 = j2;
                ObservableBoolean observableBoolean3 = kVar != null ? kVar.n0 : null;
                R(2, observableBoolean3);
                z10 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j8 & j3) != 0) {
                    if (kVar != null) {
                        observableField = kVar.m0;
                    } else {
                        observableField = null;
                    }
                    z11 = z10;
                    R(3, observableField);
                    if (observableField != null) {
                        str11 = (String) observableField.e();
                    }
                } else {
                    z11 = z10;
                }
                mVar = mVar2;
                bVar = bVar4;
                textColor = textColor2;
                str4 = str11;
                z5 = z8;
                function0 = function1;
                z = z9;
                bVar2 = bVar3;
                str3 = str7;
                str2 = str6;
                str = str5;
                i2 = i4;
                j7 = j8;
                z6 = z11;
            } else {
                j8 = j2;
            }
            if ((j8 & j3) != 0) {
                if (kVar != null) {
                    observableField = kVar.m0;
                } else {
                    observableField = null;
                }
                z11 = z10;
                R(3, observableField);
                if (observableField != null) {
                    str11 = (String) observableField.e();
                }
            } else {
                z11 = z10;
            }
            mVar = mVar2;
            bVar = bVar4;
            textColor = textColor2;
            str4 = str11;
            z5 = z8;
            function0 = function1;
            z = z9;
            bVar2 = bVar3;
            str3 = str7;
            str2 = str6;
            str = str5;
            i2 = i4;
            j7 = j8;
            z6 = z11;
        } else {
            j3 = 392;
            j4 = 388;
            j5 = 386;
            j6 = 16384;
            f2 = 0.0f;
            mVar = null;
            bVar = null;
            str = null;
            str2 = null;
            str3 = null;
            bVar2 = null;
            function0 = null;
            textColor = null;
            str4 = null;
            j7 = j2;
            z = false;
            i2 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        boolean z18 = (j7 & j6) != 0 ? !z4 : false;
        long j13 = j7 & 384;
        if (j13 != 0) {
            if (!z5) {
                z18 = false;
            }
            z7 = z18;
        } else {
            z7 = false;
        }
        if (j13 != 0) {
            i3 = i2;
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.x, z);
            BadgeSlotView badgeSlotView = this.y;
            RestaurantDetailsDataModel$BadgesPosition restaurantDetailsDataModel$BadgesPosition = RestaurantDetailsDataModel$BadgesPosition.ABOVE_DISH_NAME;
            badgeSlotView.getClass();
            if (bVar2 == null || restaurantDetailsDataModel$BadgesPosition == null) {
                badgeSlotView.removeAllViews();
                badgeSlotView.setVisibility(8);
            } else {
                bVar2.l(badgeSlotView, restaurantDetailsDataModel$BadgesPosition);
            }
            BadgeSlotView badgeSlotView2 = this.z;
            RestaurantDetailsDataModel$BadgesPosition restaurantDetailsDataModel$BadgesPosition2 = RestaurantDetailsDataModel$BadgesPosition.ABOVE_DISHES_IMAGE_TOP_RIGHT;
            badgeSlotView2.getClass();
            if (bVar2 == null || restaurantDetailsDataModel$BadgesPosition2 == null) {
                badgeSlotView2.removeAllViews();
                badgeSlotView2.setVisibility(8);
            } else {
                bVar2.l(badgeSlotView2, restaurantDetailsDataModel$BadgesPosition2);
            }
            com.google.android.play.core.splitinstall.l.K(this.A, str3, BucketKey$BucketKeyValue.PASSIVE);
            v.A(this.B, f2);
            androidx.transition.h.S(this.B, Haptic.Weak, function0);
            com.bumptech.glide.d.y0(this.D, str);
            com.facebook.appevents.c.z0(this.D, z4);
            this.D.setTextColor(textColor);
            com.facebook.appevents.c.z0(this.E.f10142e, z7);
            this.E.Z(kVar);
            this.F.Z(mVar);
            this.G.Z(bVar);
            in.swiggy.android.notificationkit.processors.b.j(this.H, str2);
            if (z.p >= 4) {
                this.H.setContentDescription(str2);
            }
        } else {
            i3 = i2;
        }
        if ((j7 & j5) != 0) {
            int i5 = i3;
            kotlin.jvm.internal.m.d(this.y, i5);
            kotlin.jvm.internal.m.d(this.z, i5);
        }
        if ((j7 & 385) != 0) {
            com.facebook.appevents.c.z0(this.A, z2);
        }
        if ((j7 & j4) != 0) {
            com.facebook.appevents.c.z0(this.C, z6);
        }
        if ((j7 & j3) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.C, str4, BucketKey$BucketKeyValue.PASSIVE);
        }
        this.G.h();
        this.F.h();
        this.E.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.G.p() || this.F.p() || this.E.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 256L;
        }
        this.G.t();
        this.F.t();
        this.E.t();
        C();
    }
}
