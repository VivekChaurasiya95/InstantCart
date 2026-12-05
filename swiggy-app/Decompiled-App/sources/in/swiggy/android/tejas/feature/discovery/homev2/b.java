package in.swiggy.android.tejas.feature.discovery.homev2;

import in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.f;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String DISCOVERY_API_PATH = "/api/v2/home";

    @NotNull
    private final d discoveryStoreManager;

    @NotNull
    private final Map<String, in.swiggy.android.tejas.commons.transformers.c> discoveryTransformersMap;

    @NotNull
    private final in.swiggy.android.tejas.api.c errorChecker;

    public b(in.swiggy.android.tejas.api.c cVar, Map map, d dVar) {
        cVar.getClass();
        map.getClass();
        dVar.getClass();
        this.errorChecker = cVar;
        this.discoveryTransformersMap = map;
        this.discoveryStoreManager = dVar;
    }

    public final Object b(in.swiggy.android.tejas.feature.home.model.configs.a aVar, HomeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1 homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1) {
        in.swiggy.android.tejas.feature.discovery.utils.a aVar2 = in.swiggy.android.tejas.feature.discovery.utils.a.INSTANCE;
        DiscoveryManager$getHomeListing$2 discoveryManager$getHomeListing$2 = new DiscoveryManager$getHomeListing$2(this, aVar, null);
        in.swiggy.android.tejas.api.c cVar = this.errorChecker;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.discoveryTransformersMap.get("ListingTransformer");
        cVar2.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar3 = cVar2;
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.discoveryTransformersMap.get(in.swiggy.android.tejas.feature.listing.error.b.TAG);
        cVar4.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.discoveryTransformersMap.get(e.TAG);
        cVar5.getClass();
        return aVar2.a(discoveryManager$getHomeListing$2, cVar, cVar3, cVar4, cVar5, homeDiscoveryFragmentViewModel$makeAPICall$lambda$0$$inlined$ioScope$1);
    }

    public final f c(Response response) {
        response.getClass();
        in.swiggy.android.tejas.feature.discovery.utils.a aVar = in.swiggy.android.tejas.feature.discovery.utils.a.INSTANCE;
        in.swiggy.android.tejas.api.c cVar = this.errorChecker;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.discoveryTransformersMap.get("ListingTransformer");
        cVar2.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.discoveryTransformersMap.get(in.swiggy.android.tejas.feature.listing.error.b.TAG);
        cVar3.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.discoveryTransformersMap.get(e.TAG);
        cVar4.getClass();
        aVar.getClass();
        return in.swiggy.android.tejas.feature.discovery.utils.a.b(response, cVar, cVar2, cVar3, cVar4);
    }
}
