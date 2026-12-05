package in.swiggy.android.doeventdetail.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J9\u0010\t\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ9\u0010\u000b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\u000b\u0010\n¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/doeventdetail/api/a;", "", "", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "entityId", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "b", "do-event-detail"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @k
    @GET("/api/v1/entity/{entityType}/{entityId}")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> a(@Path("entityType") @NotNull String eventType, @Path("entityId") @NotNull String entityId);

    @GET("/api/v1/entity/{entityType}/{entityId}/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> b(@Path("entityType") @NotNull String eventType, @Path("entityId") @NotNull String entityId);
}
