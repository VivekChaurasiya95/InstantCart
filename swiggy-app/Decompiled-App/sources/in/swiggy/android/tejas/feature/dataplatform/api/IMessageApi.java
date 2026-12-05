package in.swiggy.android.tejas.feature.dataplatform.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.feature.dataplatform.model.a;
import in.swiggy.android.tejas.feature.dataplatform.model.b;
import io.reactivex.t;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015J+\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\b\u0010\tJ1\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0014\b\u0001\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\nH'¢\u0006\u0004\b\f\u0010\rJ;\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/dataplatform/api/IMessageApi;", "", "Lin/swiggy/android/tejas/feature/dataplatform/model/a;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "message", "Lio/reactivex/t;", "Lretrofit2/Response;", "Ljava/lang/Void;", "sendMessage", "(Lin/swiggy/android/tejas/feature/dataplatform/model/a;)Lio/reactivex/t;", "", "messages", "sendBulkMessage", "(Ljava/util/List;)Lio/reactivex/t;", "", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "", "params", "sendGTMEvent", "(Ljava/lang/String;Ljava/util/Map;)Lio/reactivex/t;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IMessageApi {

    @NotNull
    public static final String ANALYTICS_HOST = "analytics.swiggy.com";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String MESSAGE_API_PATH = "/message";

    @NotNull
    public static final String MESSAGE_SET_API_PATH = "/message-set";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.dataplatform.api.IMessageApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ANALYTICS_HOST = "analytics.swiggy.com";

        @NotNull
        public static final String MESSAGE_API_PATH = "/message";

        @NotNull
        public static final String MESSAGE_SET_API_PATH = "/message-set";

        private Companion() {
        }
    }

    @POST("/message-set")
    @NotNull
    t<Response<Void>> sendBulkMessage(@Body @NotNull List<a<b>> messages);

    @GET("/client/metric/event/gtm")
    @NotNull
    t<Response<Void>> sendGTMEvent(@NotNull @Query("e") String eventType, @QueryMap @NotNull Map<String, String> params);

    @POST("/message")
    @NotNull
    t<Response<Void>> sendMessage(@Body @NotNull a<b> message);
}
