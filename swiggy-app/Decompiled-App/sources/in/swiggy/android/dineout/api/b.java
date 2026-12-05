package in.swiggy.android.dineout.api;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J{\u0010\u0011\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\bH'¢\u0006\u0004\b\u0011\u0010\u0012J{\u0010\u0013\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\bH'¢\u0006\u0004\b\u0013\u0010\u0012J{\u0010\u0014\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\bH'¢\u0006\u0004\b\u0014\u0010\u0012JY\u0010\u0017\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\u0018JY\u0010\u0019\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0016\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u0018J{\u0010\u001a\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\bH'¢\u0006\u0004\b\u001a\u0010\u0012J{\u0010\u001b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\bH'¢\u0006\u0004\b\u001b\u0010\u0012JO\u0010\u001d\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u001d\u0010\u001eJO\u0010\u001f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u001f\u0010\u001eJq\u0010!\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\bH'¢\u0006\u0004\b!\u0010\"Jq\u0010#\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\b\u0012\u0004\u0012\u00020\u000f`\u00102\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\bH'¢\u0006\u0004\b#\u0010\"¨\u0006$À\u0006\u0003"}, d2 = {"Lin/swiggy/android/dineout/api/b;", "", "", "pageID", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "collectionId", "requestBody", "", "isLocationSaved", "Lin/swiggy/android/tejas/feature/common/a;", in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY, "isTopNavEntry", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;Lin/swiggy/android/tejas/feature/common/a;Z)Lkotlinx/coroutines/flow/g;", "b", "c", "metaMap", "tags", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "e", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "i", "subpage", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "k", "subPage", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;Lin/swiggy/android/tejas/feature/common/a;Z)Lkotlinx/coroutines/flow/g;", "a", "dineout-api"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface b {
    @POST("/api/v1/user/upcoming-bookings/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> a(@NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("subPage") String subPage, @Body Object requestBody, @Header("is_location_saved") Boolean isLocationSaved, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders, @Query("isTopNavEntry") boolean isTopNavEntry);

    @k
    @POST("/api/v1/dineout_item_collection/{pageID}")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> b(@Path("pageID") @NotNull String pageID, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("collection_identifier") String collectionId, @Body Object requestBody, @Header("is_location_saved") Boolean isLocationSaved, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders, @Query("isTopNavEntry") boolean isTopNavEntry);

    @POST("/api/v1/json/{pageID}")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> c(@Path("pageID") @NotNull String pageID, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("collection_identifier") String collectionId, @Body Object requestBody, @Header("is_location_saved") Boolean isLocationSaved, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders, @Query("isTopNavEntry") boolean isTopNavEntry);

    @POST("/api/v1/{pageID}/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> d(@Path("pageID") @NotNull String pageID, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("collection_identifier") String collectionId, @Body Object requestBody, @Header("is_location_saved") Boolean isLocationSaved, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders, @Query("isTopNavEntry") boolean isTopNavEntry);

    @k
    @GET("/api/v1/dineout_collection")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> e(@NotNull @Query("collection_identifier") String collectionId, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("meta_map") String metaMap, @NotNull @Query("tags") String tags);

    @k
    @GET("api/dinersone/{pageID}")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> f(@Path("pageID") @NotNull String pageID, @Header("lat") @NotNull String latitude, @Header("lng") @NotNull String longitude, @Query("subPage") String subpage);

    @GET("/api/v1/json/dineout_collection")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> g(@NotNull @Query("collection_identifier") String collectionId, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("meta_map") String metaMap, @NotNull @Query("tags") String tags);

    @k
    @POST("/api/v1/{pageID}")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> h(@Path("pageID") @NotNull String pageID, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("collection_identifier") String collectionId, @Body Object requestBody, @Header("is_location_saved") Boolean isLocationSaved, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders, @Query("isTopNavEntry") boolean isTopNavEntry);

    @POST("/api/v1/dineout_item_collection/json/{pageID}")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> i(@Path("pageID") @NotNull String pageID, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("collection_identifier") String collectionId, @Body Object requestBody, @Header("is_location_saved") Boolean isLocationSaved, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders, @Query("isTopNavEntry") boolean isTopNavEntry);

    @k
    @POST("/api/v1/user/upcoming-bookings")
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> j(@NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("subPage") String subPage, @Body Object requestBody, @Header("is_location_saved") Boolean isLocationSaved, @Header(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY) @NotNull in.swiggy.android.tejas.feature.common.a commonHeaders, @Query("isTopNavEntry") boolean isTopNavEntry);

    @GET("api/dinersone/{pageID}/json")
    @l
    @NotNull
    g<Response<com.swiggy.gandalf.widgets.v2.Response>> k(@Path("pageID") @NotNull String pageID, @Header("lat") @NotNull String latitude, @Header("lng") @NotNull String longitude, @Query("subPage") String subpage);
}
