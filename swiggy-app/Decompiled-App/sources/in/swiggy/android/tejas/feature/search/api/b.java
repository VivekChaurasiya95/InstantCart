package in.swiggy.android.tejas.feature.search.api;

import in.swiggy.android.tejas.feature.search.api.results.IAipSearchAPI;
import in.swiggy.android.tejas.feature.search.request.AipSearchRequest;
import io.reactivex.t;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private static final a Companion = new a(0);

    @Deprecated
    @NotNull
    public static final String HEADER_SCREEN_NAME = "screen_name";

    @Deprecated
    @NotNull
    public static final String SCREEN_NAME_AIP_SEARCH = "aip_search";

    @NotNull
    private final IAipSearchAPI api;

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    public b(in.swiggy.android.commons.utils.a aVar, IAipSearchAPI iAipSearchAPI) {
        aVar.getClass();
        this.appBuildDetails = aVar;
        this.api = iAipSearchAPI;
    }

    public final t a(AipSearchRequest aipSearchRequest, double d2, double d3) {
        Map<String, String> mapQ = androidx.compose.ui.unit.a.q("screen_name", SCREEN_NAME_AIP_SEARCH);
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        IAipSearchAPI iAipSearchAPI = this.api;
        return zG ? iAipSearchAPI.getAipSearchResponse(aipSearchRequest, d2, d3, mapQ) : iAipSearchAPI.getAipSearchJsonResponse(aipSearchRequest, d2, d3, mapQ);
    }
}
