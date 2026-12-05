package in.swiggy.android.tejas.apiinterface;

import in.swiggy.android.tejas.oldapi.models.cart.b0;
import in.swiggy.android.tejas.oldapi.models.cart.d;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J2\u0010\b\u001a\u00020\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0004\b\b\u0010\tJ0\u0010\f\u001a\u00020\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/apiinterface/ICheckoutClientCartApi;", "", "", "", "headers", "Lin/swiggy/android/tejas/oldapi/models/cart/d;", "cartItems", "Lokhttp3/ResponseBody;", "updateCart", "(Ljava/util/Map;Lin/swiggy/android/tejas/oldapi/models/cart/d;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/tejas/oldapi/models/cart/b0;", "mroCartItems", "updateCartMro", "(Ljava/util/Map;Lin/swiggy/android/tejas/oldapi/models/cart/b0;Lkotlin/coroutines/d;)Ljava/lang/Object;", "updateGuestCartMro", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ICheckoutClientCartApi {
    @POST("api/v2/cart/client/update")
    Object updateCart(@HeaderMap @NotNull Map<String, String> map, @Body d dVar, @NotNull kotlin.coroutines.d<? super ResponseBody> dVar2);

    @POST("api/v2/cart/client/update")
    Object updateCartMro(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull b0 b0Var, @NotNull kotlin.coroutines.d<? super ResponseBody> dVar);

    @POST("api/v2/cart/client/check_totals")
    Object updateGuestCartMro(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull b0 b0Var, @NotNull kotlin.coroutines.d<? super ResponseBody> dVar);
}
