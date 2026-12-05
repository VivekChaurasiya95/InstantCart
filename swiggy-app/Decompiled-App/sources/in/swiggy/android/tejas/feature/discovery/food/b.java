package in.swiggy.android.tejas.feature.discovery.food;

import in.swiggy.android.tejas.e;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String FOOD_DISCOVERY_API_JSON_PATH = "/api/v1/json/food";

    @NotNull
    public static final String FOOD_DISCOVERY_API_JSON_PATH_V2 = "/api/v2/json/food";

    @NotNull
    public static final String FOOD_DISCOVERY_API_PATH = "/api/v1/food";

    @NotNull
    public static final String FOOD_DISCOVERY_API_PATH_V2 = "/api/v2/food";

    @NotNull
    public static final String TOING_FOOD_DISCOVERY_API_JSON_PATH = "/api/v1/json/shell/toing-app";

    @NotNull
    public static final String TOING_FOOD_DISCOVERY_API_PATH = "/api/v1/shell/toing-app";

    @NotNull
    private final Map<String, in.swiggy.android.tejas.commons.transformers.c> discoveryTransformersMap;

    @NotNull
    private final in.swiggy.android.tejas.api.c errorChecker;
    public d foodDiscoveryStoreManager;

    public b(in.swiggy.android.tejas.api.c cVar, Map map) {
        cVar.getClass();
        map.getClass();
        this.errorChecker = cVar;
        this.discoveryTransformersMap = map;
    }

    public final Object a(in.swiggy.android.tejas.feature.home.model.configs.b bVar, ContinuationImpl continuationImpl) {
        in.swiggy.android.tejas.feature.discovery.utils.a aVar = in.swiggy.android.tejas.feature.discovery.utils.a.INSTANCE;
        FoodDiscoveryManager$getFoodListing$2 foodDiscoveryManager$getFoodListing$2 = new FoodDiscoveryManager$getFoodListing$2(this, bVar, null);
        in.swiggy.android.tejas.api.c cVar = this.errorChecker;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.discoveryTransformersMap.get("ListingTransformer");
        cVar2.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar3 = cVar2;
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.discoveryTransformersMap.get(in.swiggy.android.tejas.feature.listing.error.b.TAG);
        cVar4.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.discoveryTransformersMap.get(e.TAG);
        cVar5.getClass();
        return aVar.a(foodDiscoveryManager$getFoodListing$2, cVar, cVar3, cVar4, cVar5, continuationImpl);
    }
}
