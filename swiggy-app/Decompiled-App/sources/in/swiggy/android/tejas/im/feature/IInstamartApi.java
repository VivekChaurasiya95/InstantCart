package in.swiggy.android.tejas.im.feature;

import com.google.gson.JsonElement;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.PostCartData;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016J-\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\u00050\u0004H'¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0001\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0012J4\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00052\b\b\u0001\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/im/feature/IInstamartApi;", "", "", "incConsents", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "getInstamartCart", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "", "clearInstamartCart", "()Lkotlinx/coroutines/flow/g;", "versionCode", "Lin/swiggy/android/tejas/im/feature/model/cartdata/PostCartData;", "cartData", "source", "updateCart", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/PostCartData;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/google/gson/JsonElement;", "getInstamartCartWithLayoutDetails", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IInstamartApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String INSTAMART_CLEAR_CART_API = "/api/v2/view/clear-cart?cartType=INSTAMART";

    @NotNull
    public static final String INSTAMART_GET_CART_API = "/api/v2/view?cartType=INSTAMART";

    @NotNull
    public static final String INSTAMART_POST_CART_API = "api/v2/view/INSTAMART?pageType=INSTAMART_HOME";

    @NotNull
    public static final String INSTAMART_POST_CART_IMPROVEMENT_API = "api/v2/view/INSTAMART?pageType=INSTAMART_CART";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.im.feature.IInstamartApi$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String INSTAMART_CLEAR_CART_API = "/api/v2/view/clear-cart?cartType=INSTAMART";

        @NotNull
        public static final String INSTAMART_GET_CART_API = "/api/v2/view?cartType=INSTAMART";

        @NotNull
        public static final String INSTAMART_POST_CART_API = "api/v2/view/INSTAMART?pageType=INSTAMART_HOME";

        @NotNull
        public static final String INSTAMART_POST_CART_IMPROVEMENT_API = "api/v2/view/INSTAMART?pageType=INSTAMART_CART";

        private Companion() {
        }
    }

    static /* synthetic */ kotlinx.coroutines.flow.g getInstamartCart$default(IInstamartApi iInstamartApi, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getInstamartCart");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return iInstamartApi.getInstamartCart(str);
    }

    @POST("/api/v2/view/clear-cart?cartType=INSTAMART")
    @NotNull
    kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<Boolean>>> clearInstamartCart();

    @GET("/api/v2/view?cartType=INSTAMART")
    @NotNull
    kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<GetIMCartData>>> getInstamartCart(@Query("incConsents") String incConsents);

    @POST("api/v2/view/INSTAMART?pageType=INSTAMART_CART")
    Object getInstamartCartWithLayoutDetails(@Header("versionCode") @NotNull String str, @Body @NotNull PostCartData postCartData, @NotNull @Query("source") String str2, @NotNull kotlin.coroutines.d<? super Response<JsonElement>> dVar);

    @POST("api/v2/view/INSTAMART?pageType=INSTAMART_HOME")
    Object updateCart(@Header("versionCode") @NotNull String str, @Body @NotNull PostCartData postCartData, @NotNull @Query("source") String str2, @NotNull kotlin.coroutines.d<? super Response<in.swiggy.android.tejas.commons.api.models.a<GetIMCartData>>> dVar);
}
