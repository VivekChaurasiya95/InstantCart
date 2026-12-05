package in.swiggy.android.tejas.feature.menu;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001Jl\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0014\b\u0001\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\fH§@¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0015J@\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\u0016\u0010\u0015JN\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u001b\u0010\u001cJN\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u001d\u0010\u001cJd\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\u0016\b\u0003\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fH§@¢\u0006\u0004\b\u001e\u0010\u001fJx\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010 \u001a\u00020\u00042\u0016\b\u0003\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fH§@¢\u0006\u0004\b!\u0010\"JT\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0001\u0010#\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0004\b$\u0010%¨\u0006&À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/IMenuListingAPI;", "", "", "restId", "", "completeMenu", "", "lat", "lng", "groupCartId", "Lin/swiggy/android/tejas/feature/menu/PostableMenuRequest;", "postableMenuRequest", "", "headerMap", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getMenuListing", "(Ljava/lang/String;ZDDLjava/lang/String;Lin/swiggy/android/tejas/feature/menu/PostableMenuRequest;Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/tejas/feature/menu/search/PostableSearchRequest;", "postableSearchRequest", "getSearchListing", "(Lin/swiggy/android/tejas/feature/menu/search/PostableSearchRequest;DDLjava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getSearchJsonListing", "sectionId", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "requestBody", "getCrossSellItems", "(Ljava/lang/String;DDLjava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getCrossSellJsonItems", "getStaticMenuListing", "(Ljava/lang/String;ZDDLjava/lang/String;Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "loadFullMenu", "getDynamicMenuListing", "(Ljava/lang/String;ZDDLjava/lang/String;Lin/swiggy/android/tejas/feature/menu/PostableMenuRequest;ZLjava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", EntityTileTextContainer.RX_NAME, "getResolveMenuListing", "(Ljava/lang/String;ZDDLjava/lang/String;Lin/swiggy/android/tejas/feature/menu/PostableMenuRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IMenuListingAPI {
    static /* synthetic */ Object getCrossSellItems$default(IMenuListingAPI iMenuListingAPI, String str, double d2, double d3, String str2, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getCrossSellItems");
            return null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            obj = null;
        }
        return iMenuListingAPI.getCrossSellItems(str, d2, d3, str2, obj, dVar);
    }

    static /* synthetic */ Object getCrossSellJsonItems$default(IMenuListingAPI iMenuListingAPI, String str, double d2, double d3, String str2, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getCrossSellJsonItems");
            return null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            obj = null;
        }
        return iMenuListingAPI.getCrossSellJsonItems(str, d2, d3, str2, obj, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getDynamicMenuListing$default(IMenuListingAPI iMenuListingAPI, String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, boolean z2, Map map, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getDynamicMenuListing");
            return null;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 64) != 0) {
            z2 = false;
        }
        if ((i2 & 128) != 0) {
            map = null;
        }
        return iMenuListingAPI.getDynamicMenuListing(str, z, d2, d3, str2, postableMenuRequest, z2, map, dVar);
    }

    static /* synthetic */ Object getMenuListing$default(IMenuListingAPI iMenuListingAPI, String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, Map map, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj == null) {
            return iMenuListingAPI.getMenuListing(str, z, d2, d3, (i2 & 16) != 0 ? null : str2, postableMenuRequest, map, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getMenuListing");
        return null;
    }

    static /* synthetic */ Object getResolveMenuListing$default(IMenuListingAPI iMenuListingAPI, String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj == null) {
            return iMenuListingAPI.getResolveMenuListing(str, z, d2, d3, (i2 & 16) != 0 ? null : str2, postableMenuRequest, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getResolveMenuListing");
        return null;
    }

    static /* synthetic */ Object getSearchJsonListing$default(IMenuListingAPI iMenuListingAPI, PostableSearchRequest postableSearchRequest, double d2, double d3, String str, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSearchJsonListing");
            return null;
        }
        if ((i2 & 8) != 0) {
            str = null;
        }
        return iMenuListingAPI.getSearchJsonListing(postableSearchRequest, d2, d3, str, dVar);
    }

    static /* synthetic */ Object getSearchListing$default(IMenuListingAPI iMenuListingAPI, PostableSearchRequest postableSearchRequest, double d2, double d3, String str, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getSearchListing");
            return null;
        }
        if ((i2 & 8) != 0) {
            str = null;
        }
        return iMenuListingAPI.getSearchListing(postableSearchRequest, d2, d3, str, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getStaticMenuListing$default(IMenuListingAPI iMenuListingAPI, String str, boolean z, double d2, double d3, String str2, Map map, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getStaticMenuListing");
            return null;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            map = null;
        }
        return iMenuListingAPI.getStaticMenuListing(str, z, d2, d3, str2, map, dVar);
    }

    @k
    @POST("/api/v1/layout-section/{sectionId}")
    Object getCrossSellItems(@Path("sectionId") String str, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str2, @Body Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/json/layout-section/{sectionId}")
    @l
    Object getCrossSellJsonItems(@Path("sectionId") String str, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str2, @Body Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v2/dynamicmenu/{restaurantId}")
    @l
    Object getDynamicMenuListing(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String str, @Query("complete-menu") boolean z, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str2, @Body @NotNull PostableMenuRequest postableMenuRequest, @Header("load-full-menu") boolean z2, @HeaderMap Map<String, String> map, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v2/menu/{restaurantId}")
    @l
    Object getMenuListing(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String str, @Query("complete-menu") boolean z, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str2, @Body @NotNull PostableMenuRequest postableMenuRequest, @HeaderMap @NotNull Map<String, String> map, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v2/resolve/menu/{restaurantName}")
    @l
    Object getResolveMenuListing(@Path(EntityTileTextContainer.RX_NAME) @NotNull String str, @Query("complete-menu") boolean z, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str2, @Body @NotNull PostableMenuRequest postableMenuRequest, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/menu/search/json")
    Object getSearchJsonListing(@Body @NotNull PostableSearchRequest postableSearchRequest, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/menu/search")
    Object getSearchListing(@Body @NotNull PostableSearchRequest postableSearchRequest, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @GET("/api/v2/staticmenu/{restaurantId}")
    @l
    Object getStaticMenuListing(@Path(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String str, @Query("complete-menu") boolean z, @Query("lat") double d2, @Query("lng") double d3, @Query("group_cart_id") String str2, @HeaderMap Map<String, String> map, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
