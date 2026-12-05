package in.swiggy.android.tejas.payment;

import in.swiggy.android.tejas.commons.api.models.b;
import io.reactivex.d;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.DELETE;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/payment/IRefundsAPI;", "", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/b;", "removeRefundsNotification", "()Lio/reactivex/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRefundsAPI {
    @DELETE("/payment/presentation/v1/refunds/clearNotification")
    @NotNull
    d<Response<b>> removeRefundsNotification();
}
