package in.swiggy.android.tejas.feature.landing;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b%\bf\u0018\u00002\u00020\u0001J|\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00022\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0011\u0010\u0012Jz\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u00012\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0014\u0010\u0015J|\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00022\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0016\u0010\u0012Jz\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u00012\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0017\u0010\u0015JH\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b\u001d\u0010\u001eJH\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b\u001f\u0010\u001eJH\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b \u0010\u001eJH\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b!\u0010\u001eJ4\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b\"\u0010#J4\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b$\u0010#J4\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b%\u0010#J4\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b&\u0010#J4\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b'\u0010#J4\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b(\u0010#JJ\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b*\u0010\u001eJJ\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b+\u0010\u001eJJ\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b,\u0010\u001eJJ\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u001c\u001a\u00020\u0001H§@¢\u0006\u0004\b-\u0010\u001eJX\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0001\u0010.\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010/\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u00100\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u0002H§@¢\u0006\u0004\b2\u00103JX\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0001\u0010.\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010/\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u00100\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u00101\u001a\u00020\u0002H§@¢\u0006\u0004\b4\u00103¨\u00065À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/landing/ILandingAPI;", "", "", "landingScreen", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "", "pageLimit", "pageOffset", "queryParam", "", "deeplinkHeaders", "", "vegFilter", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getFeatureCollection", "(Ljava/lang/String;DDLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Lkotlin/coroutines/d;)Ljava/lang/Object;", "facetRequest", "getFeatureCollectionWithRequestBody", "(Ljava/lang/String;DDLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Ljava/lang/Boolean;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getFeatureCollectionJSON", "getFeatureCollectionJSONWithRequestBody", "id", "lat", "lng", "bitesPrimaryFilter", "collectionRequest", "getCollectionV3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getCollectionV3Json", "getFoodReelsData", "getFoodReelsDataJson", "getIrctcData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getIrctcDataJson", "getFavorites", "getFavoritesJson", "getHiddenRestos", "getHiddenRestoJson", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getItemCollectionV2", "getItemCollectionV2Json", "getMealCollection", "getMealCollectionJson", "collectionId", "restId", "itemId", "tags", "getItemCollectionV1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getItemCollectionV1Json", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ILandingAPI {
    static /* synthetic */ Object getFeatureCollection$default(ILandingAPI iLandingAPI, String str, double d2, double d3, Integer num, String str2, String str3, Map map, Boolean bool, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj == null) {
            return iLandingAPI.getFeatureCollection(str, d2, d3, num, str2, str3, map, (i2 & 128) != 0 ? null : bool, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getFeatureCollection");
        return null;
    }

    static /* synthetic */ Object getFeatureCollectionJSON$default(ILandingAPI iLandingAPI, String str, double d2, double d3, Integer num, String str2, String str3, Map map, Boolean bool, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj == null) {
            return iLandingAPI.getFeatureCollectionJSON(str, d2, d3, num, str2, str3, map, (i2 & 128) != 0 ? null : bool, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getFeatureCollectionJSON");
        return null;
    }

    static /* synthetic */ Object getFeatureCollectionJSONWithRequestBody$default(ILandingAPI iLandingAPI, String str, double d2, double d3, Integer num, String str2, Object obj, Map map, Boolean bool, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 == null) {
            return iLandingAPI.getFeatureCollectionJSONWithRequestBody(str, d2, d3, num, str2, obj, map, (i2 & 128) != 0 ? null : bool, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getFeatureCollectionJSONWithRequestBody");
        return null;
    }

    static /* synthetic */ Object getFeatureCollectionWithRequestBody$default(ILandingAPI iLandingAPI, String str, double d2, double d3, Integer num, String str2, Object obj, Map map, Boolean bool, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 == null) {
            return iLandingAPI.getFeatureCollectionWithRequestBody(str, d2, d3, num, str2, obj, map, (i2 & 128) != 0 ? null : bool, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getFeatureCollectionWithRequestBody");
        return null;
    }

    static /* synthetic */ Object getItemCollectionV2$default(ILandingAPI iLandingAPI, String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getItemCollectionV2");
            return null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        return iLandingAPI.getItemCollectionV2(str, str2, str3, str4, obj, dVar);
    }

    static /* synthetic */ Object getItemCollectionV2Json$default(ILandingAPI iLandingAPI, String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getItemCollectionV2Json");
            return null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        return iLandingAPI.getItemCollectionV2Json(str, str2, str3, str4, obj, dVar);
    }

    static /* synthetic */ Object getMealCollection$default(ILandingAPI iLandingAPI, String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getMealCollection");
            return null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        return iLandingAPI.getMealCollection(str, str2, str3, str4, obj, dVar);
    }

    static /* synthetic */ Object getMealCollectionJson$default(ILandingAPI iLandingAPI, String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getMealCollectionJson");
            return null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        return iLandingAPI.getMealCollectionJson(str, str2, str3, str4, obj, dVar);
    }

    @k
    @POST("/api/v3/collection/restaurant/{collectionId}")
    Object getCollectionV3(@Path("collectionId") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @NotNull @Query("bitesPrimaryFilter") String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v3/collection/restaurant/json/{collectionId}")
    @l
    Object getCollectionV3Json(@Path("collectionId") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @NotNull @Query("bitesPrimaryFilter") String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/favourites")
    Object getFavorites(@NotNull @Query("lat") String str, @NotNull @Query("lng") String str2, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/json/favourites")
    @l
    Object getFavoritesJson(@NotNull @Query("lat") String str, @NotNull @Query("lng") String str2, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @GET("/api/v1/landing-page/{landing}")
    Object getFeatureCollection(@Path("landing") String str, @Query("lat") double d2, @Query("lng") double d3, @Query("pageLimit") Integer num, @Query("pageOffset") String str2, @Query("sourcePage") String str3, @HeaderMap @NotNull Map<String, String> map, @Query("vegFilter") Boolean bool, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @GET("/api/v1/json/landing-page/{landing}")
    @l
    Object getFeatureCollectionJSON(@Path("landing") String str, @Query("lat") double d2, @Query("lng") double d3, @Query("pageLimit") Integer num, @Query("pageOffset") String str2, @Query("sourcePage") String str3, @HeaderMap @NotNull Map<String, String> map, @Query("vegFilter") Boolean bool, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/json/landing-page/{landing}")
    @l
    Object getFeatureCollectionJSONWithRequestBody(@Path("landing") String str, @Query("lat") double d2, @Query("lng") double d3, @Query("pageLimit") Integer num, @Query("pageOffset") String str2, @Body @NotNull Object obj, @HeaderMap @NotNull Map<String, String> map, @Query("vegFilter") Boolean bool, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/landing-page/{landing}")
    Object getFeatureCollectionWithRequestBody(@Path("landing") String str, @Query("lat") double d2, @Query("lng") double d3, @Query("pageLimit") Integer num, @Query("pageOffset") String str2, @Body @NotNull Object obj, @HeaderMap @NotNull Map<String, String> map, @Query("vegFilter") Boolean bool, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/food_bites_page")
    Object getFoodReelsData(@NotNull @Query("collection_identifier") String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @NotNull @Query("bitesPrimaryFilter") String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/json/food_bites_page")
    @l
    Object getFoodReelsDataJson(@NotNull @Query("collection_identifier") String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @NotNull @Query("bitesPrimaryFilter") String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/json/disliked")
    @l
    Object getHiddenRestoJson(@NotNull @Query("lat") String str, @NotNull @Query("lng") String str2, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/disliked")
    Object getHiddenRestos(@NotNull @Query("lat") String str, @NotNull @Query("lng") String str2, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/irctc")
    Object getIrctcData(@NotNull @Query("lat") String str, @NotNull @Query("lng") String str2, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v1/json/irctc")
    @l
    Object getIrctcDataJson(@NotNull @Query("lat") String str, @NotNull @Query("lng") String str2, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @GET("/api/v1/item_collection/{collection_id}")
    Object getItemCollectionV1(@Path("collection_id") String str, @Query(CollectionLinkProcessor.QUERY_PARAM_REST_ID) String str2, @Query("item_id") String str3, @NotNull @Query("lat") String str4, @NotNull @Query("lng") String str5, @NotNull @Query("tags") String str6, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @GET("/api/v1/item_collection/json/{collection_id}")
    @l
    Object getItemCollectionV1Json(@Path("collection_id") String str, @Query(CollectionLinkProcessor.QUERY_PARAM_REST_ID) String str2, @Query("item_id") String str3, @NotNull @Query("lat") String str4, @NotNull @Query("lng") String str5, @NotNull @Query("tags") String str6, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v2/item_collection/{collection_id}")
    Object getItemCollectionV2(@Path("collection_id") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v2/item_collection/json/{collection_id}")
    @l
    Object getItemCollectionV2Json(@Path("collection_id") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v2/meal_collection/{collection_id}")
    Object getMealCollection(@Path("collection_id") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @POST("/api/v2/meal_collection/json/{collection_id}")
    @l
    Object getMealCollectionJson(@Path("collection_id") @NotNull String str, @NotNull @Query("lat") String str2, @NotNull @Query("lng") String str3, @Query(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) String str4, @Body @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
