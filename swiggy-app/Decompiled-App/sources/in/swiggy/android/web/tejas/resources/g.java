package in.swiggy.android.web.tejas.resources;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import io.reactivex.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JS\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007H'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/web/tejas/resources/g;", "", "", PaymentConstants.URL, RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, PayU3DS2Constants.HASH, LogCategory.CONTEXT, "", "v", "Lio/reactivex/t;", "Lretrofit2/Response;", "Lin/swiggy/android/web/tejas/resources/m;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lio/reactivex/t;", "web"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface g {
    @in.swiggy.android.tejas.network.utils.c
    @GET
    @NotNull
    t<Response<m>> a(@Url @NotNull String url, @NotNull @Query(Constants.PACKAGE_DIR_NAME) String packageName, @Query(PayU3DS2Constants.HASH) String hash, @Query(LogCategory.CONTEXT) String context, @Query("v") Long v);
}
