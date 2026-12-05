package in.swiggy.android.track.editreceiverdetails.repository.api;

import in.swiggy.android.tejas.deliveryInstructions.e;
import in.swiggy.android.tejas.deliveryInstructions.f;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/track/editreceiverdetails/repository/api/b;", "", "Lin/swiggy/android/tejas/deliveryInstructions/e;", "address", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/deliveryInstructions/f;", "a", "(Lin/swiggy/android/tejas/deliveryInstructions/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface b {
    @POST("/api/v4/order/edit")
    Object a(@Body @NotNull e eVar, @NotNull d<? super Response<f>> dVar);
}
