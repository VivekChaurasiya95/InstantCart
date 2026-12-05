package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReadReviewsCta;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReviewSummary;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f55969a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.menu.impl.a f55970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f55971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f55972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.apputils.configurablerating.b f55973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f55974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f55975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f55976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f55977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f55978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Boolean f55979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f55980m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final a p;
    public final com.google.android.gms.dynamic.d q;
    public final in.swiggy.android.commonapp.navigator.d r;

    public p0(Restaurant restaurant, Map map) {
        restaurant.getClass();
        this.f55969a = restaurant;
        this.b = map;
        this.f55974g = new ObservableInt(1);
        ReadReviewsCta readReviewsCta = restaurant.readReviewsCta;
        String link = readReviewsCta != null ? readReviewsCta.getLink() : null;
        this.f55975h = link;
        this.f55976i = !(link == null || StringsKt.T(link));
        ReviewSummary reviewSummary = restaurant.reviewSummary;
        this.f55977j = reviewSummary != null ? reviewSummary.getReviewSummaryTitle() : null;
        ReviewSummary reviewSummary2 = restaurant.reviewSummary;
        this.f55978k = reviewSummary2 != null ? reviewSummary2.getReviewSummaryText() : null;
        ReviewSummary reviewSummary3 = restaurant.reviewSummary;
        this.f55979l = reviewSummary3 != null ? reviewSummary3.getDisableRating() : null;
        this.f55980m = new ObservableInt(0);
        this.n = new ObservableField("");
        this.o = new ObservableBoolean(false);
        this.p = new a(this, 2);
        this.q = new com.google.android.gms.dynamic.d(this, 28);
        this.r = new in.swiggy.android.commonapp.navigator.d(25);
    }

    public final in.swiggy.android.analytics.interfaces.a a() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f55972e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final String b() {
        Restaurant restaurant = this.f55969a;
        ReviewSummary reviewSummary = restaurant.reviewSummary;
        String strK = androidx.camera.core.impl.utils.executor.i.k("{}", EntityTileTextContainer.TITLE, String.valueOf(reviewSummary != null ? reviewSummary.getReviewSummaryTitle() : null));
        ReviewSummary reviewSummary2 = restaurant.reviewSummary;
        return androidx.camera.core.impl.utils.executor.i.m(strK, in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, String.valueOf(reviewSummary2 != null ? reviewSummary2.getReviewSummaryText() : null));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String strO;
        String strK;
        boolean zE = Intrinsics.e(this.f55979l, Boolean.FALSE);
        Restaurant restaurant = this.f55969a;
        if (zE) {
            String str = restaurant.mAvgRatingString;
            if (str == null || str.length() == 0 || Intrinsics.e(restaurant.mAvgRatingString, "--")) {
                strO = restaurant.mTotalRatingsString;
            } else {
                String str2 = restaurant.mAvgRatingString;
                String str3 = restaurant.mTotalRatingsString;
                if (str3 == null || StringsKt.T(str3)) {
                    strK = "";
                } else {
                    in.swiggy.android.mvvm.services.k kVar = this.f55971d;
                    if (kVar == null) {
                        Intrinsics.l("resourceService");
                        throw null;
                    }
                    strK = defpackage.w.k(" ", kVar.d(in.swiggy.android.menu.h.enclosing_brackets, restaurant.mTotalRatingsString));
                }
                strO = androidx.camera.camera2.internal.l.o(str2, strK);
            }
            this.n.f(strO);
        } else {
            this.f55980m.f(8);
        }
        a().a(a().i("menu", "impression-rnr-widget", restaurant.mId, "", b(), this.b));
    }
}
