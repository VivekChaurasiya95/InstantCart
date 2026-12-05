package in.swiggy.android.tejas.feature.orderhelp;

import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.orderhelp.model.network.j;
import in.swiggy.android.tejas.oldapi.models.help.n;
import io.reactivex.d;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J7\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u00060\u0005H'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/IOrderHelpAPI;", "", "", PaymentConstants.URL, "orderId", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/feature/orderhelp/a;", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/j;", "getOrderIssues", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/d;", "Lin/swiggy/android/tejas/oldapi/models/help/n;", "getHelpSupport", "()Lio/reactivex/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOrderHelpAPI {
    @GET("/api/v2/help/issues")
    @NotNull
    d<Response<a<n>>> getHelpSupport();

    @GET
    @NotNull
    d<Response<a<j>>> getOrderIssues(@Url @NotNull String url, @Query("orderId") String orderId);
}
