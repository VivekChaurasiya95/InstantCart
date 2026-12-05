package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0011\n\u0002\b\u000b\u0018\u0000 R2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u00109\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\b\"\u0004\b;\u0010\nR$\u0010<\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0006\u001a\u0004\b=\u0010\b\"\u0004\b>\u0010\nR$\u0010?\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0006\u001a\u0004\b@\u0010\b\"\u0004\bA\u0010\nR$\u0010B\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0006\u001a\u0004\bC\u0010\b\"\u0004\bD\u0010\nR$\u0010E\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\b\"\u0004\bG\u0010\nR*\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010H8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR*\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010H8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010N¨\u0006S"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantBundle;", "Ljava/io/Serializable;", "<init>", "()V", "", "mId", "Ljava/lang/String;", "h", "()Ljava/lang/String;", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "(Ljava/lang/String;)V", "mName", "j", "z", "mUuid", "l", "B", "mArea", "b", "r", "newAreaName", "n", "D", "mLogo", "i", "y", "mCity", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "t", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantSla;", "sla", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantSla;", "p", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantSla;", "F", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantSla;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantAvailability;", "availability", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantAvailability;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantAvailability;", "q", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantAvailability;)V", "", "multiOutlet", "Z", "m", "()Z", "C", "(Z)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarker;", "rxPersonalisationMarker", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarker;", "o", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarker;", "E", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarker;)V", "mCostForTwoMessage", "e", "u", "averageRating", "getAverageRating", "setAverageRating", "totalRatings", "getTotalRatings", "setTotalRatings", "mAvgRatingString", "c", "s", "mTotalRatingsString", "k", "A", "", "mCuisine", "[Ljava/lang/String;", "f", "()[Ljava/lang/String;", "v", "([Ljava/lang/String;)V", "mCuisinesList", "g", "w", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantBundle implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("availability")
    private RestaurantAvailability availability;

    @SerializedName("avgRating")
    private String averageRating;

    @SerializedName(EntityTileTextContainer.AREA)
    private String mArea;

    @SerializedName("avgRatingString")
    private String mAvgRatingString;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    private String mCity;

    @SerializedName("costForTwoMessage")
    private String mCostForTwoMessage;

    @SerializedName("cuisine")
    private String[] mCuisine;

    @SerializedName("cuisines")
    private String[] mCuisinesList;

    @SerializedName("logo")
    private String mLogo;

    @SerializedName("totalRatingsString")
    private String mTotalRatingsString;

    @SerializedName("uuid")
    private String mUuid;

    @SerializedName("multiOutlet")
    private boolean multiOutlet;

    @SerializedName("area_name")
    private String newAreaName;

    @SerializedName("rx_personalized_marker")
    private RxPersonalisationMarker rxPersonalisationMarker;

    @SerializedName("sla")
    private RestaurantSla sla;

    @SerializedName("totalRatings")
    private String totalRatings;

    @SerializedName("id")
    @NotNull
    private String mId = "";

    @SerializedName("name")
    @NotNull
    private String mName = "";

    public final void A(String str) {
        this.mTotalRatingsString = str;
    }

    public final void B(String str) {
        this.mUuid = str;
    }

    public final void C(boolean z) {
        this.multiOutlet = z;
    }

    public final void D(String str) {
        this.newAreaName = str;
    }

    public final void E(RxPersonalisationMarker rxPersonalisationMarker) {
        this.rxPersonalisationMarker = rxPersonalisationMarker;
    }

    public final void F(RestaurantSla restaurantSla) {
        this.sla = restaurantSla;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RestaurantAvailability getAvailability() {
        return this.availability;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMArea() {
        return this.mArea;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMAvgRatingString() {
        return this.mAvgRatingString;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMCity() {
        return this.mCity;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMCostForTwoMessage() {
        return this.mCostForTwoMessage;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String[] getMCuisine() {
        return this.mCuisine;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String[] getMCuisinesList() {
        return this.mCuisinesList;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getMId() {
        return this.mId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getMLogo() {
        return this.mLogo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMName() {
        return this.mName;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getMTotalRatingsString() {
        return this.mTotalRatingsString;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getMUuid() {
        return this.mUuid;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getMultiOutlet() {
        return this.multiOutlet;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getNewAreaName() {
        return this.newAreaName;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final RxPersonalisationMarker getRxPersonalisationMarker() {
        return this.rxPersonalisationMarker;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final RestaurantSla getSla() {
        return this.sla;
    }

    public final void q(RestaurantAvailability restaurantAvailability) {
        this.availability = restaurantAvailability;
    }

    public final void r(String str) {
        this.mArea = str;
    }

    public final void s(String str) {
        this.mAvgRatingString = str;
    }

    public final void t(String str) {
        this.mCity = str;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public final void u(String str) {
        this.mCostForTwoMessage = str;
    }

    public final void v(String[] strArr) {
        this.mCuisine = strArr;
    }

    public final void w(String[] strArr) {
        this.mCuisinesList = strArr;
    }

    public final void x(String str) {
        str.getClass();
        this.mId = str;
    }

    public final void y(String str) {
        this.mLogo = str;
    }

    public final void z(String str) {
        str.getClass();
        this.mName = str;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static String a(Restaurant restaurant) {
            restaurant.getClass();
            RestaurantBundle restaurantBundle = new RestaurantBundle();
            String str = restaurant.mId;
            str.getClass();
            restaurantBundle.x(str);
            String str2 = restaurant.mName;
            str2.getClass();
            restaurantBundle.z(str2);
            restaurantBundle.B(restaurant.mUuid);
            restaurantBundle.r(restaurant.mArea);
            restaurantBundle.D(restaurant.newAreaName);
            restaurantBundle.y(restaurant.mLogo);
            restaurantBundle.u(restaurant.mCostForTwoMessage);
            restaurantBundle.w(restaurant.mCuisinesList);
            restaurantBundle.v(restaurant.mCuisine);
            restaurantBundle.s(restaurant.mAvgRatingString);
            restaurantBundle.A(restaurant.mTotalRatingsString);
            restaurantBundle.t(restaurant.mCity);
            restaurantBundle.F(restaurant.sla);
            restaurantBundle.q(restaurant.availability);
            restaurantBundle.C(restaurant.multiOutlet);
            restaurantBundle.E(restaurant.rxPersonalisationMarker);
            return restaurantBundle.toString();
        }

        public static Restaurant b(String str) {
            RestaurantBundle restaurantBundle;
            str.getClass();
            Restaurant restaurant = new Restaurant();
            try {
                restaurantBundle = (RestaurantBundle) m.t().a(str, RestaurantBundle.class);
            } catch (Exception unused) {
                restaurantBundle = null;
            }
            if (restaurantBundle == null) {
                return null;
            }
            restaurant.mId = restaurantBundle.getMId();
            restaurant.mName = restaurantBundle.getMName();
            restaurant.mUuid = restaurantBundle.getMUuid();
            restaurant.mArea = restaurantBundle.getMArea();
            restaurant.newAreaName = restaurantBundle.getNewAreaName();
            restaurant.mLogo = restaurantBundle.getMLogo();
            restaurant.mCostForTwoMessage = restaurantBundle.getMCostForTwoMessage();
            restaurant.mCuisinesList = restaurantBundle.getMCuisinesList();
            restaurant.mCuisine = restaurantBundle.getMCuisine();
            restaurant.mAvgRatingString = restaurantBundle.getMAvgRatingString();
            restaurant.mTotalRatingsString = restaurantBundle.getMTotalRatingsString();
            restaurant.mCity = restaurantBundle.getMCity();
            restaurant.sla = restaurantBundle.getSla();
            restaurant.availability = restaurantBundle.getAvailability();
            restaurant.multiOutlet = restaurantBundle.getMultiOutlet();
            restaurant.rxPersonalisationMarker = restaurantBundle.getRxPersonalisationMarker();
            return restaurant;
        }

        private Companion() {
        }
    }
}
