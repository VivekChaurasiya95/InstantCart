package in.swiggy.android.tejas.feature.menu.outletselector.model;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/outletselector/model/OutletSelectorBundle;", "Ljava/io/Serializable;", "", "lat", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "lng", "c", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "restaurant", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "", "screenName", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "", "extras", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OutletSelectorBundle implements Serializable {
    private final Map<String, String> extras;
    private final Double lat;
    private final Double lng;

    @NotNull
    private final Restaurant restaurant;

    @NotNull
    private final String screenName;

    public OutletSelectorBundle(Double d2, Double d3, Restaurant restaurant, String str, Map map) {
        restaurant.getClass();
        str.getClass();
        this.lat = d2;
        this.lng = d3;
        this.restaurant = restaurant;
        this.screenName = str;
        this.extras = map;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Double getLng() {
        return this.lng;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }
}
