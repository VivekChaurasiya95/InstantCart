package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.rig.compose.kit.y1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77466a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f77466a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map<String, String> mapC;
        Map<String, String> metaData;
        int i2 = this.f77466a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                AnalyticsData analyticsData = eVar.b;
                RIGEntity rIGEntity = eVar.f77478a;
                if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
                    String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                    String widgetId = rIGEntity.getWidgetId();
                    aVar.getClass();
                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(mapC);
                RequestContextMetadata contextMetadata2 = rIGEntity.getContextMetadata();
                if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
                    linkedHashMap.putAll(metaData);
                }
                return linkedHashMap;
            case 1:
                n nVar = (n) obj;
                synchronized (nVar.f77551a) {
                    if (!nVar.f77553d) {
                        nVar.f77552c = null;
                        nVar.b = null;
                        nVar.f77553d = true;
                    }
                    break;
                }
                return Unit.f87273a;
            default:
                ((q0) obj).c(y1.f77850a);
                return Unit.f87273a;
        }
    }
}
