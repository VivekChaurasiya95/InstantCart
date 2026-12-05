package in.swiggy.android.tejas.feature.voiceDirections.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import in.swiggy.android.tejas.feature.voiceDirections.model.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\rJ\u008e\u0001\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0018H§@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a2\b\b\u0001\u0010\u001e\u001a\u00020\u0002H§@¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/voiceDirections/api/a;", "", "", "clientId", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "tId", "Lin/swiggy/android/tejas/feature/voiceDirections/model/d;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/tejas/feature/voiceDirections/model/b;", "getS3FileDownloadRequestData", "Lin/swiggy/android/tejas/feature/voiceDirections/model/c;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/voiceDirections/model/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", PaymentConstants.URL, "Lokhttp3/RequestBody;", "contentTypeP", "bucket", PayU3DS2Constants.KEY, "policy", "xAmzAlgorithm", "xAmzCredential", "xAmzDate", "xAmzSignature", "Lokhttp3/MultipartBody$Part;", "file", "Lretrofit2/Response;", "", "c", "(Ljava/lang/String;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/d;)Ljava/lang/Object;", "fileUrl", "Lokhttp3/ResponseBody;", "a", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @Streaming
    @GET
    Object a(@Url @NotNull String str, @NotNull d<? super Response<ResponseBody>> dVar);

    @POST("signed-url/download")
    Object b(@Header(b.CLIENT_ID) @NotNull String str, @Header("content-type") @NotNull String str2, @Header("tid") @NotNull String str3, @Body @NotNull in.swiggy.android.tejas.feature.voiceDirections.model.b bVar, @NotNull d<? super c> dVar);

    @POST
    @Multipart
    Object c(@Url String str, @Part(Constants.Network.CONTENT_TYPE_HEADER) RequestBody requestBody, @Part("bucket") RequestBody requestBody2, @Part(PayU3DS2Constants.KEY) RequestBody requestBody3, @Part("policy") RequestBody requestBody4, @Part("x-amz-algorithm") RequestBody requestBody5, @Part("x-amz-credential") RequestBody requestBody6, @Part("x-amz-date") RequestBody requestBody7, @Part("x-amz-signature") RequestBody requestBody8, @Part MultipartBody.Part part, @NotNull d<? super Response<Unit>> dVar);

    @GET("signed-url/upload/voice-directions")
    Object d(@Header(b.CLIENT_ID) @NotNull String str, @Header("content-type") @NotNull String str2, @Header("tid") @NotNull String str3, @NotNull d<? super in.swiggy.android.tejas.feature.voiceDirections.model.d> dVar);
}
