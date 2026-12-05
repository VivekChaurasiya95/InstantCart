package in.swiggy.android.donetwork.api;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001Je\u0010\u000e\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\b\u0012\u0004\u0012\u00020\f`\r2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0002H'¢\u0006\u0004\b\u000e\u0010\u000fJe\u0010\u0010\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\b\u0012\u0004\u0012\u00020\f`\r2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lin/swiggy/android/donetwork/api/b;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "subPage", "brandId", "voucherItemIds", "", "isNative", "source", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lkotlinx/coroutines/flow/g;", "a", "do-network"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface b {
    @GET("/api/v1/dinersone-restaurant/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> a(@NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @NotNull @Query("subPage") String subPage, @Query("brandId") String brandId, @Query("voucherItemIds") String voucherItemIds, @Header("is_native") boolean isNative, @Header("source") @NotNull String source);

    @k
    @GET("/api/v1/dinersone-restaurant")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> b(@NotNull @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String restaurantId, @NotNull @Query("subPage") String subPage, @Query("brandId") String brandId, @Query("voucherItemIds") String voucherItemIds, @Header("is_native") boolean isNative, @Header("source") @NotNull String source);
}
