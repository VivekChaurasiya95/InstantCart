package in.swiggy.android.rive;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62914a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f62914a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map<String, String> mapR0;
        AnalyticsData analyticsDataCopyWithExtraParams;
        int i2 = this.f62914a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    q0 q0Var = eVar.p1;
                    q0Var.getClass();
                    q0Var.l(null, bool);
                }
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                AnalyticsData analyticsData = eVar.y;
                if (analyticsData == null || (analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(eVar.R0())) == null || (mapR0 = analyticsDataCopyWithExtraParams.getExtraData()) == null) {
                    mapR0 = eVar.R0();
                }
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.putAll(mapR0);
                mapBuilder.put("animation_index", fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? "15" : "-15");
                mapBuilder.put("banner_platform", "rive");
                MapBuilder mapBuilderB = mapBuilder.b();
                in.swiggy.android.analytics.interfaces.a aVar = eVar.f69570a;
                String str = eVar.p;
                String str2 = eVar.f69571c;
                if (str2 == null) {
                    str2 = "-";
                }
                eVar.f69570a.a(aVar.s(str, "banner-motion-sensor-impression", str2, eVar.f69576h + 1, eVar.f69572d, mapBuilderB));
                break;
            default:
                eVar.c0 = ((Boolean) obj).booleanValue();
                eVar.m(null);
                break;
        }
        return Unit.f87273a;
    }
}
