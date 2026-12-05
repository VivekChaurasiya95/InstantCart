package in.swiggy.android.track.v4.api;

import com.swiggy.sf.foundation.gateway.v1.GetWidgetsByIDResponse;
import in.swiggy.android.track.v4.network.PostableTrackWidgetsRequest;
import in.swiggy.android.track.v4.network.TrackWidgetPollingRequestV2;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007JJ\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\bH§@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lin/swiggy/android/track/v4/api/c;", "", "Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;", "postRequest", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "b", "(Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "pageType", "orderId", "widgetIds", "previousDisplayState", "previousTrackPageState", "Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;", "requestV2", "a", "(Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface c {
    @POST("/api/v1/json/poll-widgets")
    Object a(@Body @NotNull TrackWidgetPollingRequestV2 trackWidgetPollingRequestV2, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v2/json/track/card")
    Object b(@Body @NotNull PostableTrackWidgetsRequest postableTrackWidgetsRequest, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @GET("/api/v1/widgets")
    Object c(@NotNull @Query("page_type") String str, @NotNull @Query("order_id") String str2, @NotNull @Query("widget_ids") String str3, @NotNull @Query("previous_display_state") String str4, @Query("previous_track_page_state") String str5, @NotNull d<? super Response<GetWidgetsByIDResponse>> dVar);
}
