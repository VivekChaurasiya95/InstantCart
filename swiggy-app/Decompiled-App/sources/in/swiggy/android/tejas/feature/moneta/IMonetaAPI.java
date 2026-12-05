package in.swiggy.android.tejas.feature.moneta;

import in.juspay.hypersdk.core.PaymentConstants;
import io.reactivex.d;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/moneta/IMonetaAPI;", "", "", PaymentConstants.URL, "Lin/swiggy/android/tejas/feature/moneta/model/a;", "postableOrderStatus", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "", "updateOrderStatus", "(Ljava/lang/String;Lin/swiggy/android/tejas/feature/moneta/model/a;)Lio/reactivex/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IMonetaAPI {
    @POST
    @NotNull
    d<Response<in.swiggy.android.tejas.commons.api.models.a>> updateOrderStatus(@Url @NotNull String url, @Body @NotNull in.swiggy.android.tejas.feature.moneta.model.a postableOrderStatus);
}
