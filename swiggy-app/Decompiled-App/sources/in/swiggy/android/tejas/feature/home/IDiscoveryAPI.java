package in.swiggy.android.tejas.feature.home;

import in.swiggy.android.tejas.network.utils.k;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u008a\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\u0012\u0010\u0013Jt\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u0016\u001a\u00020\u00012\b\b\u0001\u0010\u0017\u001a\u00020\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u0018\u001a\u00020\rH§@¢\u0006\u0004\b\u0019\u0010\u001aJ\u008a\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u0016\u001a\u00020\u00012\b\b\u0001\u0010\u0017\u001a\u00020\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001b\u001a\u00020\r2\b\b\u0003\u0010\u0018\u001a\u00020\r2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0004\b\u001d\u0010\u001eJt\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\r2\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u0016\u001a\u00020\u00012\b\b\u0001\u0010\u0017\u001a\u00020\r2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u0018\u001a\u00020\rH§@¢\u0006\u0004\b\u001f\u0010\u001a¨\u0006 À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/home/IDiscoveryAPI;", "", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "", "pageLimit", "", "pageOffset", "segmentId", "segmentDomain", "userSignalKey", "userSignalValue", "", "isLocationSaved", "pushNotificationsStatus", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getHomeListing", "(DDLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "isFoodPageVisit", "isDefaultPage", "requestBody", "isTopNavEntry", "isFirstCall", "getFoodListing", "(DDZZLjava/lang/Boolean;Ljava/lang/Object;ZLjava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "isPathwaysEnabled", "requestedFoodPathwayTab", "getFoodListingV2", "(DDZZLjava/lang/Boolean;Ljava/lang/Object;ZLjava/lang/String;ZZLjava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getToingFoodListing", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IDiscoveryAPI {
    static /* synthetic */ Object getFoodListing$default(IDiscoveryAPI iDiscoveryAPI, double d2, double d3, boolean z, boolean z2, Boolean bool, Object obj, boolean z3, String str, boolean z4, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 == null) {
            return iDiscoveryAPI.getFoodListing(d2, d3, z, z2, bool, obj, z3, str, (i2 & 256) != 0 ? false : z4, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getFoodListing");
        return null;
    }

    static /* synthetic */ Object getFoodListingV2$default(IDiscoveryAPI iDiscoveryAPI, double d2, double d3, boolean z, boolean z2, Boolean bool, Object obj, boolean z3, String str, boolean z4, boolean z5, String str2, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 == null) {
            return iDiscoveryAPI.getFoodListingV2(d2, d3, z, z2, bool, obj, z3, str, z4, (i2 & 512) != 0 ? false : z5, (i2 & 1024) != 0 ? null : str2, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getFoodListingV2");
        return null;
    }

    static /* synthetic */ Object getToingFoodListing$default(IDiscoveryAPI iDiscoveryAPI, double d2, double d3, boolean z, boolean z2, Boolean bool, Object obj, boolean z3, String str, boolean z4, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 == null) {
            return iDiscoveryAPI.getToingFoodListing(d2, d3, z, z2, bool, obj, z3, str, (i2 & 256) != 0 ? false : z4, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getToingFoodListing");
        return null;
    }

    @k
    @POST(in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_PATH)
    Object getFoodListing(@Query("lat") double d2, @Query("lng") double d3, @Header("isfoodpagevisit") boolean z, @Header("isdefaultpage") boolean z2, @Header("is_location_saved") Boolean bool, @Body @NotNull Object obj, @Query("isTopNavEntry") boolean z3, @Header("push_notifications_status") String str, @Query("isFirstCall") boolean z4, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST(in.swiggy.android.tejas.feature.discovery.food.b.FOOD_DISCOVERY_API_PATH_V2)
    Object getFoodListingV2(@Query("lat") double d2, @Query("lng") double d3, @Header("isfoodpagevisit") boolean z, @Header("isdefaultpage") boolean z2, @Header("is_location_saved") Boolean bool, @Body @NotNull Object obj, @Query("isTopNavEntry") boolean z3, @Header("push_notifications_status") String str, @Header("pathways_enabled") boolean z4, @Query("isFirstCall") boolean z5, @Query("foodPathwaysRequestedTab") String str2, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @GET(in.swiggy.android.tejas.feature.discovery.homev2.b.DISCOVERY_API_PATH)
    Object getHomeListing(@Query("lat") double d2, @Query("lng") double d3, @Query("pageLimit") Integer num, @Query("pageOffset") String str, @Query("segmentId") String str2, @Query("segmentDomain") String str3, @Query("userSignalKey") String str4, @Query("userSignalValue") String str5, @Header("is_location_saved") Boolean bool, @Header("push_notifications_status") String str6, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST(in.swiggy.android.tejas.feature.discovery.food.b.TOING_FOOD_DISCOVERY_API_PATH)
    Object getToingFoodListing(@Query("lat") double d2, @Query("lng") double d3, @Header("isfoodpagevisit") boolean z, @Header("isdefaultpage") boolean z2, @Header("is_location_saved") Boolean bool, @Body @NotNull Object obj, @Query("isTopNavEntry") boolean z3, @Header("push_notifications_status") String str, @Query("isFirstCall") boolean z4, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
