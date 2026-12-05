package in.swiggy.android.tejas;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.feedback.FeedbackRequestBody;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 +2\u00020\u0001:\u0001\u0015J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u00042\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\nH'¢\u0006\u0004\b\r\u0010\u000eJI\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\f0\u00042\b\b\u0001\u0010\t\u001a\u00020\u00022\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0012H'¢\u0006\u0004\b\u0015\u0010\u0016JS\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\f0\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00022\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0012H'¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\f0\u00050\u00042\b\b\u0001\u0010\u001b\u001a\u00020\u0002H'¢\u0006\u0004\b\u001d\u0010\bJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00042\b\b\u0001\u0010\u001e\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010\bJ+\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\f0\u00050\u00042\b\b\u0001\u0010\"\u001a\u00020!H'¢\u0006\u0004\b$\u0010%J7\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\f0\u00050(2\u0014\b\u0001\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0&H'¢\u0006\u0004\b)\u0010*¨\u0006,À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/c;", "", "", "id", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/c;", "getOrderByJobId", "(Ljava/lang/String;)Lio/reactivex/d;", "orderJobId", "Lin/swiggy/android/tejas/feature/statusupdate/model/a;", "orderStatusUpdateRequest", "Lin/swiggy/android/tejas/commons/api/models/a;", "c", "(Ljava/lang/String;Lin/swiggy/android/tejas/feature/statusupdate/model/a;)Lio/reactivex/d;", "", "updatedAt", "timelineVersion", "", "popupInfoShown", "Lin/swiggy/android/tejas/feature/timeline/model/TimelineResponseData;", "a", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)Lio/reactivex/d;", "timelineUserType", "trackingId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;)Lio/reactivex/d;", "orderId", "Lin/swiggy/android/tejas/feature/tracking/model/network/e;", "f", PaymentConstants.URL, "Lin/swiggy/android/tejas/commons/api/models/b;", "g", "Lin/swiggy/android/tejas/feature/feedback/FeedbackRequestBody;", "feedbackRequestBody", "", "b", "(Lin/swiggy/android/tejas/feature/feedback/FeedbackRequestBody;)Lio/reactivex/d;", "", "dashFeedbackDismissParams", "Lio/reactivex/t;", "e", "(Ljava/util/Map;)Lio/reactivex/t;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DISMISS_RATING_API = "/api/v1/dash/rating/dismiss";

    @NotNull
    public static final String LAUNCH_API = "/api/v1/dash/launch";

    @NotNull
    public static final String OCS_PATH = "/api/v1/dash/oms/order/{id}/context";

    @NotNull
    public static final String ORDER_HISTORY_SERVICE_API = "/api/v1/order/history";

    @NotNull
    public static final String ORDER_STATUS_API = "/api/v1/dash/oms/order-job/{orderjob}/status";

    @NotNull
    public static final String RATING_API = "/api/v1/dash/rating";

    @NotNull
    public static final String SERVICEABILITY_URL = "/api/v1/dash/serviceable/status";

    @NotNull
    public static final String TIMELINE_API = "/api/v1/timeline/orderjob/{orderJobID}";

    @NotNull
    public static final String TIMELINE_BY_USER_TYPE_API = "/api/v1/timeline/{timelineUserType}/tracking/{trackingId}";

    @NotNull
    public static final String TRACKING_API = "/api/v1/tracking/orderjob/{id}";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.c$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DISMISS_RATING_API = "/api/v1/dash/rating/dismiss";

        @NotNull
        public static final String LAUNCH_API = "/api/v1/dash/launch";

        @NotNull
        public static final String OCS_PATH = "/api/v1/dash/oms/order/{id}/context";

        @NotNull
        public static final String ORDER_HISTORY_SERVICE_API = "/api/v1/order/history";

        @NotNull
        public static final String ORDER_STATUS_API = "/api/v1/dash/oms/order-job/{orderjob}/status";

        @NotNull
        public static final String RATING_API = "/api/v1/dash/rating";

        @NotNull
        public static final String SERVICEABILITY_URL = "/api/v1/dash/serviceable/status";

        @NotNull
        public static final String TIMELINE_API = "/api/v1/timeline/orderjob/{orderJobID}";

        @NotNull
        public static final String TIMELINE_BY_USER_TYPE_API = "/api/v1/timeline/{timelineUserType}/tracking/{trackingId}";

        @NotNull
        public static final String TRACKING_API = "/api/v1/tracking/orderjob/{id}";

        private Companion() {
        }
    }

    @GET("/api/v1/timeline/orderjob/{orderJobID}")
    @NotNull
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<TimelineResponseData>> a(@Path("orderJobID") @NotNull String orderJobId, @Query("updatedAt") Long updatedAt, @Query("timelineVersion") String timelineVersion, @Query("popupInfoShown") Boolean popupInfoShown);

    @POST("/api/v1/dash/rating")
    @NotNull
    io.reactivex.d<Response<in.swiggy.android.tejas.commons.api.models.a>> b(@Body @NotNull FeedbackRequestBody feedbackRequestBody);

    @POST("/api/v1/dash/oms/order-job/{orderjob}/status")
    @NotNull
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<Object>> c(@Path("orderjob") String orderJobId, @Body in.swiggy.android.tejas.feature.statusupdate.model.a orderStatusUpdateRequest);

    @GET("/api/v1/timeline/{timelineUserType}/tracking/{trackingId}")
    @NotNull
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<TimelineResponseData>> d(@Path("timelineUserType") @NotNull String timelineUserType, @Path("trackingId") @NotNull String trackingId, @Query("updatedAt") Long updatedAt, @Query("timelineVersion") String timelineVersion, @Query("popupInfoShown") Boolean popupInfoShown);

    @POST("/api/v1/dash/rating/dismiss")
    @NotNull
    io.reactivex.t<Response<in.swiggy.android.tejas.commons.api.models.a>> e(@Body @NotNull Map<String, Long> dashFeedbackDismissParams);

    @GET("/api/v1/tracking/orderjob/{id}")
    @NotNull
    io.reactivex.d<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.tracking.model.network.e>>> f(@Path("id") @NotNull String orderId);

    @GET
    @NotNull
    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> g(@Url @NotNull String url);

    @GET("/api/v1/dash/oms/order/{id}/context/ORDER_JOB")
    @NotNull
    io.reactivex.d<Response<in.swiggy.android.tejas.feature.order.model.network.serialized.c>> getOrderByJobId(@Path("id") @NotNull String id);
}
