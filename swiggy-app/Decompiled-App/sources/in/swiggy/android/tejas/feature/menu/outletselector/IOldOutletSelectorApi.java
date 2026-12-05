package in.swiggy.android.tejas.feature.menu.outletselector;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantOutlets;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JJ\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/outletselector/IOldOutletSelectorApi;", "", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "", "lat", "lng", "slug", "", "isSld", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantOutlets;", "getOldOutletSelectorList", "(Ljava/lang/String;DDLjava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOldOutletSelectorApi {
    @GET("/api/v4/restaurant/otheroutlets/{restaurantId}")
    Object getOldOutletSelectorList(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) @NotNull String str, @Query("lat") double d2, @Query("lng") double d3, @Query("slug") String str2, @Query("sld") boolean z, @NotNull d<? super in.swiggy.android.tejas.commons.api.models.a<RestaurantOutlets>> dVar);
}
