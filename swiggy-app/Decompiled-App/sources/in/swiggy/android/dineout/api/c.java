package in.swiggy.android.dineout.api;

import com.google.gson.JsonObject;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersOrderPayload;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\nH§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/dineout/api/c;", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersCartPayLoad;", "requestBody", "Lretrofit2/Response;", "Lcom/google/gson/JsonObject;", "a", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersCartPayLoad;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "cartType", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersOrderPayload;", "b", "(Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersOrderPayload;Lkotlin/coroutines/d;)Ljava/lang/Object;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface c {
    @POST("/api/v2/view/DINEOUT")
    Object a(@Body @NotNull DinersCartPayLoad dinersCartPayLoad, @NotNull kotlin.coroutines.d<? super Response<JsonObject>> dVar);

    @POST("/api/v1/checkout/order")
    Object b(@NotNull @Query("cartType") String str, @Body @NotNull DinersOrderPayload dinersOrderPayload, @NotNull kotlin.coroutines.d<? super Response<JsonObject>> dVar);
}
