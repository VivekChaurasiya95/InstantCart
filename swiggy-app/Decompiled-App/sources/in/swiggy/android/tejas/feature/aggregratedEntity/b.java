package in.swiggy.android.tejas.feature.aggregratedEntity;

import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final IAggregatedEntityAPI aggregatedEntityAPI;

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    public b(IAggregatedEntityAPI iAggregatedEntityAPI, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.aggregatedEntityAPI = iAggregatedEntityAPI;
        this.appBuildDetails = aVar;
    }

    public final Object a(String str, String str2, String str3, Object obj, d dVar) {
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        IAggregatedEntityAPI iAggregatedEntityAPI = this.aggregatedEntityAPI;
        return zG ? iAggregatedEntityAPI.getAggregatedEntityProto(str3, str, str2, obj, dVar) : iAggregatedEntityAPI.getAggregatedEntityJson(str3, str, str2, obj, dVar);
    }
}
