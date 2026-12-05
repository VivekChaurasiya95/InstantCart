package in.swiggy.address.formV2.repository.addressImages;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\rJ\u008e\u0001\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0017H§@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lin/swiggy/address/formV2/repository/addressImages/a;", "", "", "clientId", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "tId", "Lin/swiggy/android/tejas/feature/voiceDirections/model/d;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/tejas/feature/voiceDirections/model/b;", "getS3FileDownloadRequestData", "Lin/swiggy/android/tejas/feature/voiceDirections/model/c;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/voiceDirections/model/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", PaymentConstants.URL, "Lokhttp3/RequestBody;", "bucket", PayU3DS2Constants.KEY, "policy", "xAmzAlgorithm", "xAmzCredential", "xAmzDate", "xAmzSignature", "Lokhttp3/MultipartBody$Part;", "file", "Lretrofit2/Response;", "", "c", "(Ljava/lang/String;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/d;)Ljava/lang/Object;", "address"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface a {
    @GET("signed-url/upload/address-images")
    Object a(@Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String str, @Header("content-type") @NotNull String str2, @Header("tid") @NotNull String str3, @NotNull d<? super in.swiggy.android.tejas.feature.voiceDirections.model.d> dVar);

    @POST("signed-url/download")
    Object b(@Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String str, @Header("content-type") @NotNull String str2, @Header("tid") @NotNull String str3, @Body @NotNull in.swiggy.android.tejas.feature.voiceDirections.model.b bVar, @NotNull d<? super in.swiggy.android.tejas.feature.voiceDirections.model.c> dVar);

    @POST
    @Multipart
    Object c(@Url String str, @Part(Constants.Network.CONTENT_TYPE_HEADER) RequestBody requestBody, @Part("bucket") RequestBody requestBody2, @Part(PayU3DS2Constants.KEY) RequestBody requestBody3, @Part("policy") RequestBody requestBody4, @Part("x-amz-algorithm") RequestBody requestBody5, @Part("x-amz-credential") RequestBody requestBody6, @Part("x-amz-date") RequestBody requestBody7, @Part("x-amz-signature") RequestBody requestBody8, @Part MultipartBody.Part part, @NotNull d<? super Response<Unit>> dVar);
}
