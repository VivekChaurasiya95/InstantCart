package in.swiggy.android.tejas.feature.discovery.pageskeleton;

import com.swiggy.gandalf.widgets.v2.AggregatedResponse;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001Jq\u0010\u0011\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0011\u0010\u0012Jq\u0010\u0013\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/IPageSkeletonAPI;", "", "", "lat", "lng", "", "isPreferredBl", "", "isFoodPageVisit", "isLocationSaved", "pushNotificationsStatus", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/c;", "request", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/AggregatedResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "getAggregatedPageSkeletonDataJSON", "(DDZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/c;)Lkotlinx/coroutines/flow/g;", "getAggregatedPageSkeletonData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IPageSkeletonAPI {
    @k
    @POST("api/v1/unified-entity")
    @NotNull
    g<Response<AggregatedResponse>> getAggregatedPageSkeletonData(@Query("lat") double lat, @Query("lng") double lng, @Query("isPreferredBusinessLine") boolean isPreferredBl, @Header("isfoodpagevisit") String isFoodPageVisit, @Header("is_location_saved") String isLocationSaved, @Header("push_notifications_status") String pushNotificationsStatus, @Body @NotNull in.swiggy.android.tejas.feature.discovery.pageskeleton.model.c request);

    @POST("api/v1/json/unified-entity")
    @l
    @NotNull
    g<Response<AggregatedResponse>> getAggregatedPageSkeletonDataJSON(@Query("lat") double lat, @Query("lng") double lng, @Query("isPreferredBusinessLine") boolean isPreferredBl, @Header("isfoodpagevisit") String isFoodPageVisit, @Header("is_location_saved") String isLocationSaved, @Header("push_notifications_status") String pushNotificationsStatus, @Body @NotNull in.swiggy.android.tejas.feature.discovery.pageskeleton.model.c request);
}
