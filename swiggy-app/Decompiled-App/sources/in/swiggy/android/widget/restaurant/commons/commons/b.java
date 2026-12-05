package in.swiggy.android.widget.restaurant.commons.commons;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.d;
import com.facebook.appevents.j;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.discovery.datamanager.c;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.widget.restaurant.commons.g;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.menuitem.z;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public final String A;
    public final String B;
    public final boolean C;
    public final boolean D;
    public final String E;
    public final boolean F;
    public final Lazy G;
    public final in.swiggy.dls.componentkit.rating.b H;
    public final in.swiggy.dls.componentkit.rating.b I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f77191a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f77192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f77193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f77194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f77195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f77196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f77197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.model.a f77198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f77199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f77200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f77201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f77202m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final ObservableField r;
    public final TextStyleV2 s;
    public final Integer t;
    public final String u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final Lazy z;

    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:65:0x013f  */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Restaurant restaurant, k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.repositories.interfaces.b bVar2, SharedPreferences sharedPreferences, in.swiggy.android.apputils.configurablerating.b bVar3, boolean z, TextColor textColor, in.swiggy.android.widget.restaurant.commons.model.a aVar) {
        Integer numValueOf;
        String strConcat;
        boolean z2;
        boolean z3;
        String str;
        TextStyleV2 textStyleV2;
        restaurant.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        bVar3.getClass();
        textColor.getClass();
        this.f77191a = restaurant;
        this.b = kVar;
        this.f77192c = bVar;
        this.f77193d = bVar2;
        this.f77194e = sharedPreferences;
        this.f77195f = bVar3;
        this.f77196g = z;
        this.f77197h = textColor;
        this.f77198i = aVar;
        this.f77199j = new ObservableField(restaurant.t() ? TextColor.COLOR_SECONDARY_ONE_BLCK : textColor);
        this.f77200k = new ObservableInt(restaurant.t() ? TextColor.COLOR_SECONDARY_ONE_BLCK.getColorAttr() : textColor.getColorAttr());
        boolean z4 = false;
        z4 = false;
        final int i2 = z4 ? 1 : 0;
        this.f77201l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.commons.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue;
                int i3 = i2;
                b bVar4 = this.b;
                switch (i3) {
                    case 0:
                        Restaurant restaurant2 = bVar4.f77191a;
                        return new z(j.R(-1.0f, restaurant2.l()), null, false, true, restaurant2.l(), null, 0, null, null, null, 0, 4064);
                    case 1:
                        boolean z5 = bVar4.f77202m;
                        k kVar2 = bVar4.b;
                        if (z5) {
                            if (kVar2 != null) {
                                return Integer.valueOf(kVar2.n(e.dls_ck_dimen_3dp));
                            }
                            return null;
                        }
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(e.dls_ck_dimen_0dp));
                        }
                        return null;
                    case 2:
                        boolean z6 = bVar4.f77202m;
                        k kVar3 = bVar4.b;
                        if (z6) {
                            if (kVar3 != null) {
                                return Integer.valueOf(kVar3.n(e.dls_ck_dimen_6dp));
                            }
                            return null;
                        }
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(e.dls_ck_dimen_4dp));
                        }
                        return null;
                    case 3:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = bVar4.f77198i;
                        if ((aVar2 != null ? aVar2.f77234d : null) == null) {
                            return (Integer) bVar4.n.getF87262a();
                        }
                        k kVar4 = bVar4.b;
                        if (kVar4 != null) {
                            return Integer.valueOf(kVar4.n(aVar2.f77234d.intValue()));
                        }
                        return null;
                    case 4:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar3 = bVar4.f77198i;
                        if ((aVar3 != null ? aVar3.f77235e : null) == null) {
                            return (Integer) bVar4.o.getF87262a();
                        }
                        k kVar5 = bVar4.b;
                        if (kVar5 != null) {
                            return Integer.valueOf(kVar5.n(aVar3.f77235e.intValue()));
                        }
                        return null;
                    case 5:
                        return Integer.valueOf(bVar4.x ? Icon.ONE_BLCK_EXPRESS_12_DP.getResId() : i.dls_ic_bolt_12dp);
                    default:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar4 = bVar4.f77198i;
                        if (aVar4 != null) {
                            iIntValue = aVar4.f77236f.intValue();
                        } else {
                            iIntValue = bVar4.f77196g ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_14dp;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.f77202m = restaurant.isPromoted;
        final int i3 = 1;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.commons.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue;
                int i4 = i3;
                b bVar4 = this.b;
                switch (i4) {
                    case 0:
                        Restaurant restaurant2 = bVar4.f77191a;
                        return new z(j.R(-1.0f, restaurant2.l()), null, false, true, restaurant2.l(), null, 0, null, null, null, 0, 4064);
                    case 1:
                        boolean z5 = bVar4.f77202m;
                        k kVar2 = bVar4.b;
                        if (z5) {
                            if (kVar2 != null) {
                                return Integer.valueOf(kVar2.n(e.dls_ck_dimen_3dp));
                            }
                            return null;
                        }
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(e.dls_ck_dimen_0dp));
                        }
                        return null;
                    case 2:
                        boolean z6 = bVar4.f77202m;
                        k kVar3 = bVar4.b;
                        if (z6) {
                            if (kVar3 != null) {
                                return Integer.valueOf(kVar3.n(e.dls_ck_dimen_6dp));
                            }
                            return null;
                        }
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(e.dls_ck_dimen_4dp));
                        }
                        return null;
                    case 3:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = bVar4.f77198i;
                        if ((aVar2 != null ? aVar2.f77234d : null) == null) {
                            return (Integer) bVar4.n.getF87262a();
                        }
                        k kVar4 = bVar4.b;
                        if (kVar4 != null) {
                            return Integer.valueOf(kVar4.n(aVar2.f77234d.intValue()));
                        }
                        return null;
                    case 4:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar3 = bVar4.f77198i;
                        if ((aVar3 != null ? aVar3.f77235e : null) == null) {
                            return (Integer) bVar4.o.getF87262a();
                        }
                        k kVar5 = bVar4.b;
                        if (kVar5 != null) {
                            return Integer.valueOf(kVar5.n(aVar3.f77235e.intValue()));
                        }
                        return null;
                    case 5:
                        return Integer.valueOf(bVar4.x ? Icon.ONE_BLCK_EXPRESS_12_DP.getResId() : i.dls_ic_bolt_12dp);
                    default:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar4 = bVar4.f77198i;
                        if (aVar4 != null) {
                            iIntValue = aVar4.f77236f.intValue();
                        } else {
                            iIntValue = bVar4.f77196g ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_14dp;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i4 = 2;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.commons.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue;
                int i5 = i4;
                b bVar4 = this.b;
                switch (i5) {
                    case 0:
                        Restaurant restaurant2 = bVar4.f77191a;
                        return new z(j.R(-1.0f, restaurant2.l()), null, false, true, restaurant2.l(), null, 0, null, null, null, 0, 4064);
                    case 1:
                        boolean z5 = bVar4.f77202m;
                        k kVar2 = bVar4.b;
                        if (z5) {
                            if (kVar2 != null) {
                                return Integer.valueOf(kVar2.n(e.dls_ck_dimen_3dp));
                            }
                            return null;
                        }
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(e.dls_ck_dimen_0dp));
                        }
                        return null;
                    case 2:
                        boolean z6 = bVar4.f77202m;
                        k kVar3 = bVar4.b;
                        if (z6) {
                            if (kVar3 != null) {
                                return Integer.valueOf(kVar3.n(e.dls_ck_dimen_6dp));
                            }
                            return null;
                        }
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(e.dls_ck_dimen_4dp));
                        }
                        return null;
                    case 3:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = bVar4.f77198i;
                        if ((aVar2 != null ? aVar2.f77234d : null) == null) {
                            return (Integer) bVar4.n.getF87262a();
                        }
                        k kVar4 = bVar4.b;
                        if (kVar4 != null) {
                            return Integer.valueOf(kVar4.n(aVar2.f77234d.intValue()));
                        }
                        return null;
                    case 4:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar3 = bVar4.f77198i;
                        if ((aVar3 != null ? aVar3.f77235e : null) == null) {
                            return (Integer) bVar4.o.getF87262a();
                        }
                        k kVar5 = bVar4.b;
                        if (kVar5 != null) {
                            return Integer.valueOf(kVar5.n(aVar3.f77235e.intValue()));
                        }
                        return null;
                    case 5:
                        return Integer.valueOf(bVar4.x ? Icon.ONE_BLCK_EXPRESS_12_DP.getResId() : i.dls_ic_bolt_12dp);
                    default:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar4 = bVar4.f77198i;
                        if (aVar4 != null) {
                            iIntValue = aVar4.f77236f.intValue();
                        } else {
                            iIntValue = bVar4.f77196g ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_14dp;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i5 = 3;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.commons.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue;
                int i6 = i5;
                b bVar4 = this.b;
                switch (i6) {
                    case 0:
                        Restaurant restaurant2 = bVar4.f77191a;
                        return new z(j.R(-1.0f, restaurant2.l()), null, false, true, restaurant2.l(), null, 0, null, null, null, 0, 4064);
                    case 1:
                        boolean z5 = bVar4.f77202m;
                        k kVar2 = bVar4.b;
                        if (z5) {
                            if (kVar2 != null) {
                                return Integer.valueOf(kVar2.n(e.dls_ck_dimen_3dp));
                            }
                            return null;
                        }
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(e.dls_ck_dimen_0dp));
                        }
                        return null;
                    case 2:
                        boolean z6 = bVar4.f77202m;
                        k kVar3 = bVar4.b;
                        if (z6) {
                            if (kVar3 != null) {
                                return Integer.valueOf(kVar3.n(e.dls_ck_dimen_6dp));
                            }
                            return null;
                        }
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(e.dls_ck_dimen_4dp));
                        }
                        return null;
                    case 3:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = bVar4.f77198i;
                        if ((aVar2 != null ? aVar2.f77234d : null) == null) {
                            return (Integer) bVar4.n.getF87262a();
                        }
                        k kVar4 = bVar4.b;
                        if (kVar4 != null) {
                            return Integer.valueOf(kVar4.n(aVar2.f77234d.intValue()));
                        }
                        return null;
                    case 4:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar3 = bVar4.f77198i;
                        if ((aVar3 != null ? aVar3.f77235e : null) == null) {
                            return (Integer) bVar4.o.getF87262a();
                        }
                        k kVar5 = bVar4.b;
                        if (kVar5 != null) {
                            return Integer.valueOf(kVar5.n(aVar3.f77235e.intValue()));
                        }
                        return null;
                    case 5:
                        return Integer.valueOf(bVar4.x ? Icon.ONE_BLCK_EXPRESS_12_DP.getResId() : i.dls_ic_bolt_12dp);
                    default:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar4 = bVar4.f77198i;
                        if (aVar4 != null) {
                            iIntValue = aVar4.f77236f.intValue();
                        } else {
                            iIntValue = bVar4.f77196g ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_14dp;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i6 = 4;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.commons.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue;
                int i7 = i6;
                b bVar4 = this.b;
                switch (i7) {
                    case 0:
                        Restaurant restaurant2 = bVar4.f77191a;
                        return new z(j.R(-1.0f, restaurant2.l()), null, false, true, restaurant2.l(), null, 0, null, null, null, 0, 4064);
                    case 1:
                        boolean z5 = bVar4.f77202m;
                        k kVar2 = bVar4.b;
                        if (z5) {
                            if (kVar2 != null) {
                                return Integer.valueOf(kVar2.n(e.dls_ck_dimen_3dp));
                            }
                            return null;
                        }
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(e.dls_ck_dimen_0dp));
                        }
                        return null;
                    case 2:
                        boolean z6 = bVar4.f77202m;
                        k kVar3 = bVar4.b;
                        if (z6) {
                            if (kVar3 != null) {
                                return Integer.valueOf(kVar3.n(e.dls_ck_dimen_6dp));
                            }
                            return null;
                        }
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(e.dls_ck_dimen_4dp));
                        }
                        return null;
                    case 3:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = bVar4.f77198i;
                        if ((aVar2 != null ? aVar2.f77234d : null) == null) {
                            return (Integer) bVar4.n.getF87262a();
                        }
                        k kVar4 = bVar4.b;
                        if (kVar4 != null) {
                            return Integer.valueOf(kVar4.n(aVar2.f77234d.intValue()));
                        }
                        return null;
                    case 4:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar3 = bVar4.f77198i;
                        if ((aVar3 != null ? aVar3.f77235e : null) == null) {
                            return (Integer) bVar4.o.getF87262a();
                        }
                        k kVar5 = bVar4.b;
                        if (kVar5 != null) {
                            return Integer.valueOf(kVar5.n(aVar3.f77235e.intValue()));
                        }
                        return null;
                    case 5:
                        return Integer.valueOf(bVar4.x ? Icon.ONE_BLCK_EXPRESS_12_DP.getResId() : i.dls_ic_bolt_12dp);
                    default:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar4 = bVar4.f77198i;
                        if (aVar4 != null) {
                            iIntValue = aVar4.f77236f.intValue();
                        } else {
                            iIntValue = bVar4.f77196g ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_14dp;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.r = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.s = (aVar == null || (textStyleV2 = aVar.f77232a) == null) ? TextStyleV2.BODY1_NEUTRAL_BOLD : textStyleV2;
        if (kVar != null) {
            numValueOf = Integer.valueOf(kVar.n(aVar != null ? aVar.f77233c : e.dls_ck_dimen_1dp));
        } else {
            numValueOf = null;
        }
        this.t = numValueOf;
        String strL = restaurant.l();
        if (strL == null || strL.length() <= 0) {
            strConcat = "-- ";
        } else {
            strConcat = b().concat((kVar == null || (str = restaurant.mTotalRatingsString) == null || StringsKt.T(str)) ? "" : w.k(" ", kVar.d(g.enclosing_brackets, restaurant.mTotalRatingsString)));
        }
        this.u = strConcat;
        b();
        String strO = restaurant.o();
        if (strO != null ? StringsKt.T(strO) : true) {
            z2 = false;
        } else {
            RestaurantSla restaurantSla = restaurant.sla;
            if (Intrinsics.e(restaurantSla != null ? restaurantSla.serviceability : null, "SERVICEABLE")) {
                RestaurantAvailability restaurantAvailability = restaurant.availability;
                if ((restaurantAvailability != null && restaurantAvailability.isOpen) == true) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        }
        this.v = z2;
        String strI = restaurant.i();
        strI.getClass();
        StringsKt.T(strI);
        if (z2) {
            RestaurantSla restaurantSla2 = restaurant.sla;
            if (restaurantSla2 != null ? restaurantSla2.a() : false) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        this.w = z3;
        RestaurantSla restaurantSla3 = restaurant.sla;
        boolean z5 = (restaurantSla3 != null ? restaurantSla3.iconType : null) == IconType.ICON_TYPE_EXPRESS;
        this.x = z5;
        this.y = z3 || z5;
        final int i7 = 5;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.commons.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue;
                int i8 = i7;
                b bVar4 = this.b;
                switch (i8) {
                    case 0:
                        Restaurant restaurant2 = bVar4.f77191a;
                        return new z(j.R(-1.0f, restaurant2.l()), null, false, true, restaurant2.l(), null, 0, null, null, null, 0, 4064);
                    case 1:
                        boolean z6 = bVar4.f77202m;
                        k kVar2 = bVar4.b;
                        if (z6) {
                            if (kVar2 != null) {
                                return Integer.valueOf(kVar2.n(e.dls_ck_dimen_3dp));
                            }
                            return null;
                        }
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(e.dls_ck_dimen_0dp));
                        }
                        return null;
                    case 2:
                        boolean z7 = bVar4.f77202m;
                        k kVar3 = bVar4.b;
                        if (z7) {
                            if (kVar3 != null) {
                                return Integer.valueOf(kVar3.n(e.dls_ck_dimen_6dp));
                            }
                            return null;
                        }
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(e.dls_ck_dimen_4dp));
                        }
                        return null;
                    case 3:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = bVar4.f77198i;
                        if ((aVar2 != null ? aVar2.f77234d : null) == null) {
                            return (Integer) bVar4.n.getF87262a();
                        }
                        k kVar4 = bVar4.b;
                        if (kVar4 != null) {
                            return Integer.valueOf(kVar4.n(aVar2.f77234d.intValue()));
                        }
                        return null;
                    case 4:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar3 = bVar4.f77198i;
                        if ((aVar3 != null ? aVar3.f77235e : null) == null) {
                            return (Integer) bVar4.o.getF87262a();
                        }
                        k kVar5 = bVar4.b;
                        if (kVar5 != null) {
                            return Integer.valueOf(kVar5.n(aVar3.f77235e.intValue()));
                        }
                        return null;
                    case 5:
                        return Integer.valueOf(bVar4.x ? Icon.ONE_BLCK_EXPRESS_12_DP.getResId() : i.dls_ic_bolt_12dp);
                    default:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar4 = bVar4.f77198i;
                        if (aVar4 != null) {
                            iIntValue = aVar4.f77236f.intValue();
                        } else {
                            iIntValue = bVar4.f77196g ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_14dp;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        String strO2 = restaurant.o();
        this.A = strO2 != null ? z3 ? " ".concat(strO2) : strO2 : "";
        String str2 = d.e0(restaurant.mCostForTwoMessage) ? restaurant.mCostForTwoMessage : restaurant.mCostForTwoString;
        String strO3 = str2 != null ? o6.o(str2) : null;
        this.B = strO3;
        this.C = !(strO3 == null || strO3.length() == 0);
        this.D = z2;
        String strD = restaurant.d(2);
        this.E = strD;
        if (Intrinsics.e(aVar != null ? Boolean.TRUE : null, Boolean.TRUE)) {
            if ((strD == null || StringsKt.T(strD)) == false) {
                z4 = true;
            }
        }
        this.F = z4;
        final int i8 = 6;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.restaurant.commons.commons.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iIntValue;
                int i9 = i8;
                b bVar4 = this.b;
                switch (i9) {
                    case 0:
                        Restaurant restaurant2 = bVar4.f77191a;
                        return new z(j.R(-1.0f, restaurant2.l()), null, false, true, restaurant2.l(), null, 0, null, null, null, 0, 4064);
                    case 1:
                        boolean z6 = bVar4.f77202m;
                        k kVar2 = bVar4.b;
                        if (z6) {
                            if (kVar2 != null) {
                                return Integer.valueOf(kVar2.n(e.dls_ck_dimen_3dp));
                            }
                            return null;
                        }
                        if (kVar2 != null) {
                            return Integer.valueOf(kVar2.n(e.dls_ck_dimen_0dp));
                        }
                        return null;
                    case 2:
                        boolean z7 = bVar4.f77202m;
                        k kVar3 = bVar4.b;
                        if (z7) {
                            if (kVar3 != null) {
                                return Integer.valueOf(kVar3.n(e.dls_ck_dimen_6dp));
                            }
                            return null;
                        }
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(e.dls_ck_dimen_4dp));
                        }
                        return null;
                    case 3:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar2 = bVar4.f77198i;
                        if ((aVar2 != null ? aVar2.f77234d : null) == null) {
                            return (Integer) bVar4.n.getF87262a();
                        }
                        k kVar4 = bVar4.b;
                        if (kVar4 != null) {
                            return Integer.valueOf(kVar4.n(aVar2.f77234d.intValue()));
                        }
                        return null;
                    case 4:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar3 = bVar4.f77198i;
                        if ((aVar3 != null ? aVar3.f77235e : null) == null) {
                            return (Integer) bVar4.o.getF87262a();
                        }
                        k kVar5 = bVar4.b;
                        if (kVar5 != null) {
                            return Integer.valueOf(kVar5.n(aVar3.f77235e.intValue()));
                        }
                        return null;
                    case 5:
                        return Integer.valueOf(bVar4.x ? Icon.ONE_BLCK_EXPRESS_12_DP.getResId() : i.dls_ic_bolt_12dp);
                    default:
                        in.swiggy.android.widget.restaurant.commons.model.a aVar4 = bVar4.f77198i;
                        if (aVar4 != null) {
                            iIntValue = aVar4.f77236f.intValue();
                        } else {
                            iIntValue = bVar4.f77196g ? e.dls_ck_dimen_16dp : e.dls_ck_dimen_14dp;
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.G = lazy;
        restaurant.l();
        RatingAssetBracket ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
        RatingAssetBracket ratingAssetBracketA = bVar3.a(restaurant.l());
        int iIntValue = ((Number) lazy.getF87262a()).intValue();
        String str3 = restaurant.mAvgRatingString;
        String str4 = str3 == null ? "--" : str3;
        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
        this.H = new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket, configurableRatingType, str4, iIntValue);
        restaurant.l();
        RatingAssetBracket ratingAssetBracketA2 = bVar3.a(restaurant.l());
        int i9 = e.dls_ck_dimen_13dp;
        String str5 = restaurant.mAvgRatingString;
        this.I = new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA2, ratingAssetBracket, configurableRatingType, str5 == null ? "--" : str5, i9);
    }

    public final String a() {
        Restaurant restaurant = this.f77191a;
        String strO = restaurant.o();
        if (strO == null || StringsKt.T(strO) || !Intrinsics.e(restaurant.sla.serviceability, "SERVICEABLE")) {
            return "--";
        }
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f77192c;
        if (bVar != null) {
            String str = restaurant.mId;
            str.getClass();
            String strF = ((c) bVar).f(str);
            if (strF != null) {
                return strF;
            }
        }
        return this.A;
    }

    public final String b() {
        TextColor textColor;
        in.swiggy.android.widget.restaurant.commons.model.a aVar = this.f77198i;
        if (aVar == null || (textColor = aVar.b) == null) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        this.r.f(textColor);
        Restaurant restaurant = this.f77191a;
        TextColor textColor2 = restaurant.t() ? TextColor.COLOR_SECONDARY_ONE_BLCK : this.f77197h;
        this.f77199j.f(textColor2);
        this.f77200k.f(textColor2.getColorAttr());
        String strL = restaurant.l();
        this.f77195f.getClass();
        return strL == null ? "--" : strL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f77191a, bVar.f77191a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f77192c, bVar.f77192c) && Intrinsics.e(this.f77193d, bVar.f77193d) && Intrinsics.e(this.f77194e, bVar.f77194e) && Intrinsics.e(this.f77195f, bVar.f77195f) && this.f77196g == bVar.f77196g && this.f77197h == bVar.f77197h && Intrinsics.e(this.f77198i, bVar.f77198i);
    }

    public final int hashCode() {
        int iHashCode = this.f77191a.hashCode() * 31;
        k kVar = this.b;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f77192c;
        int iC = x0.c(this.f77197h, w.c((this.f77195f.hashCode() + ((this.f77194e.hashCode() + ((this.f77193d.hashCode() + ((iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31)) * 31)) * 31, 31, this.f77196g), 31);
        in.swiggy.android.widget.restaurant.commons.model.a aVar = this.f77198i;
        return iC + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "RestaurantRatingViewModel(restaurant=" + this.f77191a + ", resourceService=" + this.b + ", pageSkeletonDataManager=" + this.f77192c + ", xpExperimentContext=" + this.f77193d + ", sharedPreferences=" + this.f77194e + ", configurableRatingUtil=" + this.f77195f + ", optimiseForSpace=" + this.f77196g + ", slaTextColor=" + this.f77197h + ", ratingsViewConfig=" + this.f77198i + ")";
    }
}
