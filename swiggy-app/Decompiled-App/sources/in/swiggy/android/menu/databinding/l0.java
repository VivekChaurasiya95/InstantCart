package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.customisationsheets.sheets.ui.DlsCustomEllipsisTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menu.header.p0;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final DlsTextView A;
    public final LinearLayout B;
    public final DlsCustomEllipsisTextView C;
    public final DlsTextView D;
    public in.swiggy.android.menu.header.h0 E;
    public p0 F;
    public long G;
    public final AppCompatTextView w;
    public final AppCompatImageView x;
    public final RestaurantRatingComponent y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.card_view, 8);
        sparseIntArray.put(in.swiggy.android.menu.e.card_container, 9);
        sparseIntArray.put(in.swiggy.android.menu.e.star_image, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, H);
        AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView = (DlsCustomEllipsisTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        this.w = appCompatTextView;
        this.x = appCompatImageView;
        this.y = restaurantRatingComponent;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = linearLayout;
        this.C = dlsCustomEllipsisTextView;
        this.D = dlsTextView3;
        this.G = -1L;
        appCompatTextView.setTag(null);
        appCompatImageView.setTag(null);
        restaurantRatingComponent.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout.setTag(null);
        dlsCustomEllipsisTextView.setTag(null);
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
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 8;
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
            this.G |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.F = (p0) obj;
            synchronized (this) {
                this.G |= 32;
            }
            c(225);
            C();
            return true;
        }
        if (145 != i2) {
            return false;
        }
        this.E = (in.swiggy.android.menu.header.h0) obj;
        synchronized (this) {
            this.G |= 64;
        }
        c(145);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:105:0x020e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0217  */
    /* JADX WARN: Code duplicated, block: B:108:0x021c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0224  */
    /* JADX WARN: Code duplicated, block: B:114:0x022d  */
    /* JADX WARN: Code duplicated, block: B:117:0x023d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0242  */
    /* JADX WARN: Code duplicated, block: B:122:0x024e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0259  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableInt observableInt;
        long j3;
        long j4;
        long j5;
        long j6;
        String string;
        String str;
        in.swiggy.dls.componentkit.rating.b bVar;
        in.swiggy.android.menu.header.a aVar;
        String str2;
        com.google.android.gms.dynamic.d dVar;
        String str3;
        in.swiggy.android.commonapp.navigator.d dVar2;
        int i2;
        int i3;
        int i4;
        boolean z;
        long j7;
        int i5;
        AppCompatImageView appCompatImageView;
        int i6;
        DlsTextView dlsTextView;
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView;
        in.swiggy.dls.componentkit.rating.b bVar2;
        boolean z2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        p0 p0Var = this.F;
        in.swiggy.android.menu.header.h0 h0Var = this.E;
        if ((187 & j2) != 0) {
            long j8 = j2 & 160;
            observableInt = null;
            if (j8 != 0) {
                if (p0Var != null) {
                    aVar = p0Var.p;
                    j3 = 168;
                    str2 = p0Var.f55977j;
                    if (p0Var.f55973f == null) {
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    }
                    Restaurant restaurant = p0Var.f55969a;
                    restaurant.l();
                    RatingAssetBracket ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                    j5 = 162;
                    in.swiggy.android.apputils.configurablerating.b bVar3 = p0Var.f55973f;
                    if (bVar3 == null) {
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    }
                    RatingAssetBracket ratingAssetBracketA = bVar3.a(restaurant.l());
                    int i7 = in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp;
                    in.swiggy.android.apputils.configurablerating.b bVar4 = p0Var.f55973f;
                    if (bVar4 == null) {
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    }
                    String str4 = restaurant.mAvgRatingString;
                    if (str4 == null) {
                        str4 = "--";
                    }
                    String str5 = str4;
                    if (bVar4 == null) {
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    }
                    bVar2 = new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket, ConfigurableRatingType.FILLED, str5, i7);
                    dVar = p0Var.q;
                    str3 = p0Var.f55978k;
                    z2 = p0Var.f55976i;
                    j4 = 161;
                    dVar2 = p0Var.r;
                } else {
                    j3 = 168;
                    j4 = 161;
                    j5 = 162;
                    z2 = false;
                    aVar = null;
                    str2 = null;
                    dVar = null;
                    str3 = null;
                    dVar2 = null;
                    bVar2 = null;
                }
                if (j8 != 0) {
                    j2 |= z2 ? 512L : 256L;
                }
                i3 = z2 ? 0 : 8;
            } else {
                j3 = 168;
                j4 = 161;
                j5 = 162;
                i3 = 0;
                aVar = null;
                str2 = null;
                dVar = null;
                str3 = null;
                dVar2 = null;
                bVar2 = null;
            }
            if ((j2 & j4) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt2 = p0Var != null ? p0Var.f55974g : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i4 = observableInt2.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j5) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = p0Var != null ? p0Var.o : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & j3) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt3 = p0Var != null ? p0Var.f55980m : null;
                R(3, observableInt3);
                if (observableInt3 != null) {
                    i2 = observableInt3.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 176) != 0) {
                ObservableField observableField = p0Var != null ? p0Var.n : null;
                R(4, observableField);
                String str6 = observableField != null ? (String) observableField.e() : null;
                string = this.z.getResources().getString(in.swiggy.android.menu.h.rating_content_description, str6);
                j6 = j2;
                bVar = bVar2;
                str = str6;
            } else {
                j6 = j2;
                string = null;
                str = null;
                bVar = bVar2;
            }
        } else {
            observableInt = null;
            j3 = 168;
            j4 = 161;
            j5 = 162;
            j6 = j2;
            string = null;
            str = null;
            bVar = null;
            aVar = null;
            str2 = null;
            dVar = null;
            str3 = null;
            dVar2 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
        }
        long j9 = j6 & 196;
        if (j9 != 0) {
            ObservableInt observableInt4 = h0Var != null ? h0Var.e2 : observableInt;
            j7 = j6;
            R(2, observableInt4);
            i5 = observableInt4 != null ? observableInt4.b : 0;
            if ((j7 & 128) != 0) {
                com.facebook.appevents.c.Q(this.w, true);
                DlsTextView dlsTextView2 = this.A;
                com.facebook.appevents.c.W(dlsTextView2, dlsTextView2.getResources().getString(in.swiggy.android.menu.h.go_to_top_reviews_page), this.A.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
                com.facebook.appevents.c.Q(this.C, true);
                DlsCustomEllipsisTextView dlsCustomEllipsisTextView2 = this.C;
                dlsCustomEllipsisTextView2.setCustomEllipsisText(dlsCustomEllipsisTextView2.getResources().getString(in.swiggy.android.menu.h.read_more));
                this.C.setIsNewUI(true);
            }
            if ((j7 & 160) != 0) {
                com.facebook.appevents.c.o0(this.x, aVar);
                kotlin.jvm.internal.m.d(this.x, i3);
                this.y.setDataModel(bVar);
                com.facebook.appevents.c.o0(this.A, aVar);
                kotlin.jvm.internal.m.d(this.A, i3);
                dlsCustomEllipsisTextView = this.C;
                PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
                dlsCustomEllipsisTextView.getClass();
                dlsCustomEllipsisTextView.setOriginalText(str3);
                dlsCustomEllipsisTextView.setText(str3);
                if (com.bumptech.glide.d.a0(str3)) {
                    dlsCustomEllipsisTextView.setNumberOfLines(0);
                }
                this.C.setExpandMoreClickListener(dVar);
                this.C.setMoreStatusListener(dVar2);
                com.bumptech.glide.d.y0(this.D, str2);
                if (androidx.databinding.z.p >= 4) {
                    this.C.setContentDescription(str3);
                    this.D.setContentDescription(str2);
                }
            }
            if ((j7 & j5) != 0) {
                appCompatImageView = this.x;
                PopupWindow popupWindow2 = in.swiggy.android.menu.adapter.h.f55660a;
                appCompatImageView.getClass();
                if (z != 0) {
                    i6 = 1;
                    appCompatImageView.performHapticFeedback(1);
                } else {
                    i6 = 1;
                }
                dlsTextView = this.A;
                dlsTextView.getClass();
                if (z) {
                    dlsTextView.performHapticFeedback(i6);
                }
            }
            if ((j7 & j3) != 0) {
                kotlin.jvm.internal.m.d(this.y, i2);
                kotlin.jvm.internal.m.d(this.z, i2);
            }
            if ((j7 & 176) != 0) {
                if (androidx.databinding.z.p >= 4) {
                    this.z.setContentDescription(string);
                }
                com.bumptech.glide.d.y0(this.z, str);
            }
            if (j9 != 0) {
                kotlin.jvm.internal.m.d(this.B, i5);
            }
            if ((j7 & j4) != 0) {
                this.C.setExpansionMode(i4);
            }
        }
        j7 = j6;
        if ((j7 & 128) != 0) {
            com.facebook.appevents.c.Q(this.w, true);
            DlsTextView dlsTextView3 = this.A;
            com.facebook.appevents.c.W(dlsTextView3, dlsTextView3.getResources().getString(in.swiggy.android.menu.h.go_to_top_reviews_page), this.A.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
            com.facebook.appevents.c.Q(this.C, true);
            DlsCustomEllipsisTextView dlsCustomEllipsisTextView3 = this.C;
            dlsCustomEllipsisTextView3.setCustomEllipsisText(dlsCustomEllipsisTextView3.getResources().getString(in.swiggy.android.menu.h.read_more));
            this.C.setIsNewUI(true);
        }
        if ((j7 & 160) != 0) {
            com.facebook.appevents.c.o0(this.x, aVar);
            kotlin.jvm.internal.m.d(this.x, i3);
            this.y.setDataModel(bVar);
            com.facebook.appevents.c.o0(this.A, aVar);
            kotlin.jvm.internal.m.d(this.A, i3);
            dlsCustomEllipsisTextView = this.C;
            PopupWindow popupWindow3 = in.swiggy.android.menu.adapter.h.f55660a;
            dlsCustomEllipsisTextView.getClass();
            dlsCustomEllipsisTextView.setOriginalText(str3);
            dlsCustomEllipsisTextView.setText(str3);
            if (com.bumptech.glide.d.a0(str3)) {
                dlsCustomEllipsisTextView.setNumberOfLines(0);
            }
            this.C.setExpandMoreClickListener(dVar);
            this.C.setMoreStatusListener(dVar2);
            com.bumptech.glide.d.y0(this.D, str2);
            if (androidx.databinding.z.p >= 4) {
                this.C.setContentDescription(str3);
                this.D.setContentDescription(str2);
            }
        }
        if ((j7 & j5) != 0) {
            appCompatImageView = this.x;
            PopupWindow popupWindow4 = in.swiggy.android.menu.adapter.h.f55660a;
            appCompatImageView.getClass();
            if (z != 0) {
                i6 = 1;
                appCompatImageView.performHapticFeedback(1);
            } else {
                i6 = 1;
            }
            dlsTextView = this.A;
            dlsTextView.getClass();
            if (z) {
                dlsTextView.performHapticFeedback(i6);
            }
        }
        if ((j7 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.y, i2);
            kotlin.jvm.internal.m.d(this.z, i2);
        }
        if ((j7 & 176) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(string);
            }
            com.bumptech.glide.d.y0(this.z, str);
        }
        if (j9 != 0) {
            kotlin.jvm.internal.m.d(this.B, i5);
        }
        if ((j7 & j4) != 0) {
            this.C.setExpansionMode(i4);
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
            this.G = 128L;
        }
        C();
    }
}
