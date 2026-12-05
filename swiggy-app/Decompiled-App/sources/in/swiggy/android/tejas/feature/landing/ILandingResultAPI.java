package in.swiggy.android.tejas.feature.landing;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.p0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\bf\u0018\u00002\u00020\u0001J\u0094\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H¦@¢\u0006\u0004\b\u0015\u0010\u0016J>\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001H¦@¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001H¦@¢\u0006\u0004\b\u001e\u0010\u001fJ>\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001H¦@¢\u0006\u0004\b \u0010\u001dJ.\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001H¦@¢\u0006\u0004\b!\u0010\u001fJ.\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001H¦@¢\u0006\u0004\b\"\u0010\u001fJB\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010#\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u0001H¦@¢\u0006\u0004\b%\u0010\u001dJB\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010#\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u0001H¦@¢\u0006\u0004\b&\u0010\u001dJJ\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010#\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u00022\b\u0010(\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0002H¦@¢\u0006\u0004\b*\u0010+¨\u0006,À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/landing/ILandingResultAPI;", "", "", "landingScreen", "", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "", "pageLimit", "pageOffset", "requestBody", "sourcePage", "deeplink", "", "headers", "", "vegFilter", "Lin/swiggy/android/tejas/feature/common/a;", d.COMMON_HEADERS_KEY, "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getFeatureCollection", "(Ljava/lang/String;DDLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Lin/swiggy/android/tejas/feature/common/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "id", "lat", "lng", "bitesPrimaryFilter", "collectionRequest", "getCollectionV3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getFavorites", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getFoodReelsData", "getIrctcData", "getHiddenRestaurants", "collectionId", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getItemCollectionV2", "getMealCollection", "restId", "itemId", "tags", "getItemCollectionV1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ILandingResultAPI {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getFeatureCollection$default(ILandingResultAPI iLandingResultAPI, String str, double d2, double d3, Integer num, String str2, Object obj, String str3, String str4, Map map, Boolean bool, in.swiggy.android.tejas.feature.common.a aVar, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 == null) {
            return iLandingResultAPI.getFeatureCollection(str, d2, d3, num, str2, (i2 & 32) != 0 ? null : obj, str3, (i2 & 128) != 0 ? null : str4, (i2 & 256) != 0 ? p0.c() : map, (i2 & 512) != 0 ? null : bool, (i2 & 1024) != 0 ? null : aVar, dVar);
        }
        kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getFeatureCollection");
        return null;
    }

    static /* synthetic */ Object getItemCollectionV2$default(ILandingResultAPI iLandingResultAPI, String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getItemCollectionV2");
            return null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        return iLandingResultAPI.getItemCollectionV2(str, str2, str3, str4, obj, dVar);
    }

    static /* synthetic */ Object getMealCollection$default(ILandingResultAPI iLandingResultAPI, String str, String str2, String str3, String str4, Object obj, kotlin.coroutines.d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getMealCollection");
            return null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        return iLandingResultAPI.getMealCollection(str, str2, str3, str4, obj, dVar);
    }

    Object getCollectionV3(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getFavorites(@NotNull String str, @NotNull String str2, @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getFeatureCollection(String str, double d2, double d3, Integer num, String str2, Object obj, String str3, String str4, @NotNull Map<String, String> map, Boolean bool, in.swiggy.android.tejas.feature.common.a aVar, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getFoodReelsData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getHiddenRestaurants(@NotNull String str, @NotNull String str2, @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getIrctcData(@NotNull String str, @NotNull String str2, @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getItemCollectionV1(@NotNull String str, String str2, String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getItemCollectionV2(@NotNull String str, @NotNull String str2, @NotNull String str3, String str4, @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    Object getMealCollection(@NotNull String str, @NotNull String str2, @NotNull String str3, String str4, @NotNull Object obj, @NotNull kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
