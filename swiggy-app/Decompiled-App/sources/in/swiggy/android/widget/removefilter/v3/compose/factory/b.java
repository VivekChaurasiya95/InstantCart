package in.swiggy.android.widget.removefilter.v3.compose.factory;

import com.google.gson.internal.c;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.removefilter.model.RemoveFilterType;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.instamart.item.component.l0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f76752a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76753c;

    public b(k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.analytics.interfaces.a aVar) {
        kVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        this.f76752a = kVar;
        this.b = kVar2;
        this.f76753c = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(i.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        i iVar = listingCardEntity instanceof i ? (i) listingCardEntity : null;
        if (iVar != null && iVar.a().c() == RemoveFilterType.FILTER_TYPE_DEFAULT) {
            return e(iVar, hVar, new l0(25));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final h0 e(i iVar, h hVar, Function0 function0) {
        int i2 = hVar.f69877a;
        function0.getClass();
        Object objCopyWithExtraParams = null;
        if (iVar.a().c() != RemoveFilterType.FILTER_TYPE_DEFAULT) {
            c.t("RemoveFilter V3 Compose only supports FILTER_TYPE_DEFAULT");
            return null;
        }
        AnalyticsData analyticsData = iVar.getAnalyticsData();
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2 + 1));
            RequestContextMetadata contextMetadata = iVar.getContextMetadata();
            Map<String, String> extraData = AnalyticsData.getMapForExtraData$default(analyticsData, contextMetadata != null ? contextMetadata.getRequestId() : null, iVar.getWidgetId(), null, null, 4, null).getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(extraData);
            Map<? extends String, ? extends String> mapC = hVar.f69881f;
            if (mapC == null) {
                mapC = p0.c();
            }
            linkedHashMap.putAll(mapC);
            Map<String, String> extraData2 = analyticsData.getExtraData();
            if (extraData2 == null) {
                extraData2 = p0.c();
            }
            linkedHashMap.putAll(extraData2);
            objCopyWithExtraParams = analyticsData.copyWithExtraParams(linkedHashMap);
        }
        AnalyticsData analyticsData2 = objCopyWithExtraParams;
        String strI = hVar.f69883h;
        if (StringsKt.T(strI)) {
            strI = androidx.compose.ui.unit.a.i(i2, iVar.getWidgetId(), ":");
        }
        a aVar = new a(iVar, strI, analyticsData2, this.f76752a, this.b, this.f76753c, function0);
        return new h0(aVar.f76751f, new RemoveFilterV3ComposeWidgetFactory$createItemSlot$2(1, aVar, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RemoveFilterV3ComposeWidgetFactory$createItemSlot$3(0, aVar, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
