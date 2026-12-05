package in.swiggy.android.instamart_widgets.databinding;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54520a;
    public in.swiggy.android.instamart_widgets.pdp.infocard.b b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map<String, String> extraData;
        switch (this.f54520a) {
            case 0:
                ObservableBoolean observableBoolean = this.b.n;
                observableBoolean.f(!observableBoolean.b);
                return null;
            default:
                in.swiggy.android.instamart_widgets.pdp.infocard.b bVar = this.b;
                ObservableBoolean observableBoolean2 = bVar.o;
                observableBoolean2.f(!observableBoolean2.b);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AnalyticsData analyticsData = bVar.f54770e;
                if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                    linkedHashMap.putAll(extraData);
                }
                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(bVar.f54772g));
                String str = (String) bVar.f54777l.b;
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put(EntityTileTextContainer.TITLE, str);
                in.swiggy.android.analytics.interfaces.a aVar = bVar.q;
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarI = aVar.i(bVar.f54769d, "click-show-more", "-", "-", "-", linkedHashMap);
                in.swiggy.android.analytics.interfaces.a aVar2 = bVar.q;
                if (aVar2 != null) {
                    aVar2.d(cVarI);
                    return null;
                }
                Intrinsics.l("eventHandler");
                throw null;
        }
    }
}
