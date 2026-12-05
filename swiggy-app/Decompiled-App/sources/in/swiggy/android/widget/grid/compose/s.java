package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71744a;
    public final /* synthetic */ w b;

    public /* synthetic */ s(w wVar, int i2) {
        this.f71744a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f71744a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                AnalyticsData analyticsData = wVar.f71765a;
                GridEntity gridEntity = wVar.b;
                Map<String, String> extraData = analyticsData.getExtraData();
                if (extraData != null && !extraData.isEmpty()) {
                    Map<String, String> extraData2 = analyticsData.getExtraData();
                    return extraData2 == null ? kotlin.collections.p0.c() : extraData2;
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = gridEntity.getWidgetId();
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            default:
                return Boolean.valueOf(!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue());
        }
    }
}
