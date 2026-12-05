package in.swiggy.android.tejas.print.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlinx.io.a;
import okhttp3.RequestBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JV\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00022\u0016\b\u0003\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH§@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/print/api/IS3UploadApi;", "", "", "preSignedUrl", "Lokhttp3/RequestBody;", "file", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, AnalyticsAttribute.USER_ID_ATTRIBUTE, "", "additionalHeaders", "Lretrofit2/Response;", "", "uploadMedia", "(Ljava/lang/String;Lokhttp3/RequestBody;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IS3UploadApi {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object uploadMedia$default(IS3UploadApi iS3UploadApi, String str, RequestBody requestBody, String str2, String str3, Map map, d dVar, int i2, Object obj) {
        if (obj != null) {
            a.y("Super calls with default arguments not supported in this target, function: uploadMedia");
            return null;
        }
        if ((i2 & 16) != 0) {
            map = null;
        }
        return iS3UploadApi.uploadMedia(str, requestBody, str2, str3, map, dVar);
    }

    @PUT
    Object uploadMedia(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @Header(Constants.Network.CONTENT_TYPE_HEADER) @NotNull String str2, @Header("x-amz-meta-user_id") @NotNull String str3, @HeaderMap Map<String, String> map, @NotNull d<? super Response<Unit>> dVar);
}
