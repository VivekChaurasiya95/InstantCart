package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReadReviewsCta;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarkerType;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 {
    public final ObservableField A;
    public boolean B;
    public final String C;
    public final ObservableField D;
    public final ObservableBoolean E;
    public final ObservableInt F;
    public final ObservableInt G;
    public final String H;
    public final String I;
    public MenuHeaderViewModelV4$MenuHeaderActions J;
    public MenuHeaderViewModelV5$MenuHeaderActions K;
    public boolean L;
    public final ObservableBoolean M;
    public final ObservableField N;
    public final ObservableInt O;
    public final ObservableInt P;
    public final ObservableInt Q;
    public final ObservableInt R;
    public final ObservableBoolean S;
    public LambdaSubscriber T;
    public final io.reactivex.android.schedulers.e U;
    public final ObservableBoolean V;
    public final String W;
    public final boolean X;
    public final Lazy Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f55820a;
    public final Lazy a0;
    public final in.swiggy.android.mvvm.services.k b;
    public final w b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f55821c;
    public final w c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f55822d;
    public final w d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f55823e;
    public final w e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f55824f;
    public final Drawable f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55825g;
    public final boolean g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f55826h;
    public final Lazy h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.restaurant.commons.services.i f55827i;
    public final Lazy i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f55828j;
    public final Lazy j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f55829k;
    public final int k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Restaurant f55830l;
    public final w l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f55831m;
    public final w m0;
    public final ObservableInt n;
    public final Lazy o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableBoolean r;
    public final String s;
    public final Lazy t;
    public final ObservableField u;
    public final ObservableFloat v;
    public final ObservableBoolean w;
    public final ObservableInt x;
    public final ObservableField y;
    public final ObservableField z;

    /* JADX WARN: Code duplicated, block: B:100:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:101:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:103:0x0408  */
    /* JADX WARN: Code duplicated, block: B:106:0x040d  */
    /* JADX WARN: Code duplicated, block: B:109:0x041d  */
    /* JADX WARN: Code duplicated, block: B:58:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x0320  */
    /* JADX WARN: Code duplicated, block: B:76:0x0324  */
    /* JADX WARN: Code duplicated, block: B:79:0x032e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0337  */
    /* JADX WARN: Code duplicated, block: B:84:0x0340  */
    /* JADX WARN: Code duplicated, block: B:85:0x0346  */
    /* JADX WARN: Code duplicated, block: B:88:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:89:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:92:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:93:0x03be  */
    /* JADX WARN: Code duplicated, block: B:96:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:98:0x03f6  */
    /* JADX WARN: Multi-variable type inference failed */
    public a0(RestaurantEntity restaurantEntity, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.listingkit.handlers.a aVar, in.swiggy.android.menu.impl.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.repositories.saveablecontexts.d dVar, in.swiggy.android.analytics.interfaces.a aVar4, io.reactivex.internal.disposables.a aVar5, in.swiggy.android.widget.restaurant.commons.services.i iVar, in.swiggy.android.apputils.configurablerating.b bVar2, String str) {
        ObservableField observableField;
        String strF;
        ObservableField observableField2;
        Restaurant restaurant;
        ObservableField observableField3;
        int i2;
        String strO;
        boolean z;
        boolean zT;
        String str2;
        String str3;
        String[] strArr;
        String strF2;
        int i3;
        boolean z2;
        String backgroundColor;
        int iLongValue;
        int i4;
        String str4;
        String strX;
        int length;
        Long lS0;
        restaurantEntity.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        aVar5.getClass();
        bVar2.getClass();
        this.f55820a = restaurantEntity;
        this.b = kVar;
        this.f55821c = cVar;
        this.f55822d = aVar;
        this.f55823e = aVar2;
        this.f55824f = aVar3;
        this.f55825g = aVar4;
        this.f55826h = aVar5;
        this.f55827i = iVar;
        this.f55828j = bVar2;
        this.f55829k = str;
        Restaurant data = restaurantEntity.getData();
        this.f55830l = data;
        String widgetId = restaurantEntity.getWidgetId();
        ObservableField observableField4 = new ObservableField("");
        this.f55831m = observableField4;
        this.n = new ObservableInt();
        this.o = LazyKt.lazy(new w(this, 0));
        ObservableField observableField5 = new ObservableField("");
        this.p = observableField5;
        ObservableField observableField6 = new ObservableField("");
        this.q = observableField6;
        ObservableField observableField7 = new ObservableField("");
        String str5 = data.externalRatingsImageUrl;
        ObservableBoolean observableBoolean = new ObservableBoolean(!(str5 == null || StringsKt.T(str5)));
        this.r = observableBoolean;
        HashMap mapE = kotlin.collections.p0.e(new Pair("widgetId", widgetId));
        if (observableBoolean.b) {
            observableField = observableField6;
            strF = in.swiggy.android.commons.utils.contextservice.c.f(cVar, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp), 0, data.externalRatingsImageUrl, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        } else {
            observableField = observableField6;
            strF = "";
        }
        this.s = strF;
        this.t = LazyKt.lazy(new w(this, 9));
        ObservableField observableField8 = new ObservableField("");
        this.u = observableField8;
        this.v = new ObservableFloat(1.0f);
        this.w = new ObservableBoolean(false);
        ObservableInt observableInt = new ObservableInt(in.swiggy.android.menu.d.ic_heart_unselected);
        this.x = observableInt;
        this.y = new ObservableField("");
        this.z = new ObservableField("");
        this.A = new ObservableField("");
        this.C = "";
        this.D = new ObservableField("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/reviews_lottie.lottie");
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.E = observableBoolean2;
        ObservableInt observableInt2 = new ObservableInt(4);
        this.F = observableInt2;
        ObservableInt observableInt3 = new ObservableInt(4);
        this.G = observableInt3;
        this.H = data.b();
        this.I = data.mTotalRatingsString;
        this.J = MenuHeaderViewModelV4$MenuHeaderActions.INVALID;
        this.K = MenuHeaderViewModelV5$MenuHeaderActions.INVALID;
        this.L = true;
        ObservableField observableField9 = observableField;
        this.M = new ObservableBoolean(false);
        this.N = new ObservableField("");
        this.O = new ObservableInt();
        this.P = new ObservableInt();
        this.Q = new ObservableInt();
        this.R = new ObservableInt();
        this.S = new ObservableBoolean(false);
        io.reactivex.android.schedulers.e eVarA = io.reactivex.android.schedulers.b.a();
        this.U = eVarA;
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        ObservableBoolean observableBoolean3 = new ObservableBoolean(false);
        this.V = observableBoolean3;
        String string = sharedPreferences.getString("android_menu_rating_info_text", "Ratings are verified and based on recent orders, to ensure you receive accurate feedback.");
        this.W = string != null ? string : "Ratings are verified and based on recent orders, to ensure you receive accurate feedback.";
        boolean zP = data.p();
        this.X = zP;
        this.Y = LazyKt.lazy(new w(this, 10));
        this.Z = LazyKt.lazy(new w(this, 11));
        Lazy lazy = LazyKt.lazy(new w(this, 12));
        this.a0 = lazy;
        if (((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("menu_header", "menuHeaderWidget_UX4").equals("menuHeaderWidget_UX4_WithReviews")) {
            observableBoolean2.f(true);
            ReadReviewsCta readReviewsCta = data.readReviewsCta;
            String link = (readReviewsCta == null || (link = readReviewsCta.getLink()) == null) ? "" : link;
            this.C = link;
            if (link.length() == 0) {
                observableField2 = observableField4;
                restaurant = data;
                observableField3 = observableField5;
                i2 = 0;
            } else {
                observableInt2.f(0);
                if (zP) {
                    observableInt3.f(8);
                } else {
                    observableInt3.f(0);
                }
                i2 = 0;
                observableField3 = observableField5;
                aVar4.a(aVar4.i("menu", "impression-reviews", data.mId, "9999", this.C, (Map) lazy.getF87262a()));
                observableField2 = observableField4;
                restaurant = data;
            }
        } else {
            observableField2 = observableField4;
            restaurant = data;
            observableField3 = observableField5;
            i2 = 0;
            observableBoolean2.f(false);
        }
        observableField2.f(restaurant.mName);
        String str6 = restaurant.mAvgRatingString;
        if (str6 == null || str6.length() == 0 || Intrinsics.e(restaurant.mAvgRatingString, "--")) {
            strO = restaurant.mTotalRatingsString;
        } else {
            String str7 = restaurant.mAvgRatingString;
            String str8 = restaurant.mTotalRatingsString;
            strO = androidx.camera.camera2.internal.l.o(str7, (str8 == null || StringsKt.T(str8)) ? "" : defpackage.w.k(" ", kVar.d(in.swiggy.android.menu.h.enclosing_brackets, restaurant.mTotalRatingsString)));
        }
        observableField9.f(strO);
        observableField7.f(restaurant.mAvgRatingString);
        String str9 = restaurant.mAvgRatingString;
        if (str9 != null && str9.length() != 0) {
            z = true;
            zT = kotlin.text.x.q(restaurant.mAvgRatingString, "new", true) ? i2 : zT;
            observableBoolean3.f(zT);
            str2 = restaurant.mCostForTwoMessage;
            if (str2 != null || StringsKt.T(str2) || restaurant.mCostForTwoString == null) {
                str3 = restaurant.mCostForTwoMessage;
                if (str3 == null) {
                    str3 = "";
                }
            } else {
                String string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.rupee_symbol);
                String str10 = restaurant.mCostForTwoString;
                str10.getClass();
                str3 = string2 + ((int) (Double.parseDouble(str10) / 100.0d)) + " " + kVar.getString(in.swiggy.android.menu.h.for_two);
            }
            observableField8.f(str3);
            strArr = restaurant.mCuisinesList;
            if (strArr != null) {
                strF2 = kotlin.collections.x.F(strArr, null, 39);
            } else {
                strF2 = null;
            }
            observableField3.f(strF2);
            if (restaurant.isFavourite) {
                observableInt.f(in.swiggy.android.menu.d.ic_heart_selected);
            } else {
                observableInt.f(in.swiggy.android.menu.d.ic_heart_unselected);
            }
            c();
            aVar5.b(iVar.f77246f.subscribeOn(sVar).observeOn(eVarA).subscribe(new i(1, new x(this, i2)), new i(2, new r1(15))));
            this.b0 = new w(this, 13);
            this.c0 = new w(this, 1);
            this.d0 = new w(this, 2);
            this.e0 = new w(this, 3);
            if (restaurant.rxPersonalisationMarker.getMarkerType() == RxPersonalisationMarkerType.MARKER_TYPE_HIGHLY_RATED) {
                i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_star;
            } else {
                i3 = in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp;
            }
            this.f0 = kVar.f(i3);
            if (restaurant.rxPersonalisationMarker.getMarkerType() == RxPersonalisationMarkerType.MARKER_TYPE_EARN_BENEFIT) {
                z2 = 1;
            } else {
                z2 = i2;
            }
            this.g0 = z2;
            this.h0 = LazyKt.lazy(new w(this, 4));
            this.i0 = LazyKt.lazy(new w(this, 5));
            this.j0 = LazyKt.lazy(new w(this, 6));
            backgroundColor = restaurant.rxPersonalisationMarker.getBackgroundColor();
            iLongValue = -986891;
            if (backgroundColor == null) {
                i4 = 8;
            } else {
                str4 = StringsKt.T(backgroundColor) ? null : backgroundColor;
                if (str4 == null) {
                    i4 = 8;
                } else {
                    strX = StringsKt.X(str4, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
                    length = strX.length();
                    if (length != 6) {
                        i4 = 8;
                        if (length == 8) {
                        }
                    } else {
                        i4 = 8;
                        strX = "FF".concat(strX);
                    }
                    lS0 = StringsKt.s0(16, strX);
                    if (lS0 != null) {
                        iLongValue = (int) lS0.longValue();
                    }
                }
            }
            this.k0 = iLongValue;
            this.l0 = new w(this, 7);
            this.m0 = new w(this, i4);
        }
        z = true;
        if (!kotlin.text.x.l("new", (CharSequence) observableField9.b, z) && !kotlin.text.x.l("too few ratings", (CharSequence) observableField9.b, z)) {
            zT = in.swiggy.android.network.interceptors.v.t(sharedPreferences, "android_menu_rating_info_enable", "true");
        }
        observableBoolean3.f(zT);
        str2 = restaurant.mCostForTwoMessage;
        if (str2 != null) {
            str3 = restaurant.mCostForTwoMessage;
            if (str3 == null) {
                str3 = "";
            }
        } else {
            str3 = restaurant.mCostForTwoMessage;
            if (str3 == null) {
                str3 = "";
            }
        }
        observableField8.f(str3);
        strArr = restaurant.mCuisinesList;
        if (strArr != null) {
            strF2 = kotlin.collections.x.F(strArr, null, 39);
        } else {
            strF2 = null;
        }
        observableField3.f(strF2);
        if (restaurant.isFavourite) {
            observableInt.f(in.swiggy.android.menu.d.ic_heart_selected);
        } else {
            observableInt.f(in.swiggy.android.menu.d.ic_heart_unselected);
        }
        c();
        aVar5.b(iVar.f77246f.subscribeOn(sVar).observeOn(eVarA).subscribe(new i(1, new x(this, i2)), new i(2, new r1(15))));
        this.b0 = new w(this, 13);
        this.c0 = new w(this, 1);
        this.d0 = new w(this, 2);
        this.e0 = new w(this, 3);
        if (restaurant.rxPersonalisationMarker.getMarkerType() == RxPersonalisationMarkerType.MARKER_TYPE_HIGHLY_RATED) {
            i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_star;
        } else {
            i3 = in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp;
        }
        this.f0 = kVar.f(i3);
        if (restaurant.rxPersonalisationMarker.getMarkerType() == RxPersonalisationMarkerType.MARKER_TYPE_EARN_BENEFIT) {
            z2 = 1;
        } else {
            z2 = i2;
        }
        this.g0 = z2;
        this.h0 = LazyKt.lazy(new w(this, 4));
        this.i0 = LazyKt.lazy(new w(this, 5));
        this.j0 = LazyKt.lazy(new w(this, 6));
        backgroundColor = restaurant.rxPersonalisationMarker.getBackgroundColor();
        iLongValue = -986891;
        if (backgroundColor == null) {
            i4 = 8;
        } else {
            if (StringsKt.T(backgroundColor)) {
            }
            if (str4 == null) {
                i4 = 8;
            } else {
                strX = StringsKt.X(str4, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
                length = strX.length();
                if (length != 6) {
                    i4 = 8;
                    if (length == 8) {
                    }
                } else {
                    i4 = 8;
                    strX = "FF".concat(strX);
                }
                lS0 = StringsKt.s0(16, strX);
                if (lS0 != null) {
                    iLongValue = (int) lS0.longValue();
                }
            }
        }
        this.k0 = iLongValue;
        this.l0 = new w(this, 7);
        this.m0 = new w(this, i4);
    }

    public final m a() {
        return (m) this.o.getF87262a();
    }

    public final in.swiggy.dls.componentkit.rating.b b() {
        Restaurant restaurant = this.f55830l;
        restaurant.l();
        in.swiggy.android.apputils.configurablerating.b bVar = this.f55828j;
        bVar.getClass();
        RatingAssetBracket ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
        RatingAssetBracket ratingAssetBracketA = bVar.a(restaurant.l());
        int i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp;
        String str = restaurant.mAvgRatingString;
        if (str == null) {
            str = "--";
        }
        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket, ConfigurableRatingType.FILLED, str, i2);
    }

    public final void c() {
        boolean zD = d();
        ObservableField observableField = this.z;
        ObservableField observableField2 = this.y;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (zD) {
            observableField.f(kVar.getString(in.swiggy.android.mxn.n.remove_favourite_icon_content_description));
            observableField2.f(kVar.getString(in.swiggy.android.menu.h.action_remove_fav_content_description));
            this.B = true;
        } else if (this.B) {
            observableField.f(kVar.getString(in.swiggy.android.menu.h.removed_as_favorite));
            observableField2.f(kVar.getString(in.swiggy.android.mxn.n.action_add_fav_content_description));
            this.B = false;
        } else {
            observableField.f(kVar.getString(in.swiggy.android.menu.h.favourite));
            observableField2.f(kVar.getString(in.swiggy.android.mxn.n.action_add_fav_content_description));
        }
        this.A.f(this.f55830l.mName + " " + this.q.b + " " + this.u.b + " " + kVar.getString(in.swiggy.android.menu.h.serves) + " " + this.p.b);
    }

    public final boolean d() {
        return this.x.b == in.swiggy.android.menu.d.ic_heart_selected;
    }

    public final void e(in.swiggy.android.apputils.models.d dVar) {
        dVar.getClass();
        if (!Intrinsics.e(dVar.f30364a, this.f55830l.mId) || dVar.b == d()) {
            return;
        }
        boolean zD = d();
        ObservableInt observableInt = this.x;
        if (zD) {
            observableInt.f(in.swiggy.android.menu.d.ic_heart_unselected);
            return;
        }
        observableInt.f(in.swiggy.android.menu.d.ic_heart_selected);
        ObservableFloat observableFloat = this.v;
        observableFloat.f(1.5f);
        this.w.f(true);
        observableFloat.b();
    }
}
