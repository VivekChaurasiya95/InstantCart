package in.swiggy.android.widget.label.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.instamart.item.component.l0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74584a;
    public final b2 b;

    public b(in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var) {
        aVar.getClass();
        b2Var.getClass();
        this.f74584a = aVar;
        this.b = b2Var;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(LabelEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        LabelEntity labelEntity = listingCardEntity instanceof LabelEntity ? (LabelEntity) listingCardEntity : null;
        if (labelEntity != null) {
            return e(labelEntity, hVar, new c(hVar.f69886k));
        }
        return null;
    }

    public final h0 e(LabelEntity labelEntity, h hVar, c cVar) {
        AnalyticsData analyticsDataCopyWithExtraParams;
        String requestId;
        in.swiggy.android.analytics.attribution.b bVar;
        String screenName;
        String link;
        if (labelEntity.getData().getText().length() == 0) {
            return null;
        }
        SearchLabel data = labelEntity.getData();
        int i2 = hVar.f69877a;
        StringBuilder sb = new StringBuilder("label:");
        sb.append(labelEntity.getWidgetId());
        sb.append(':');
        RequestContextMetadata contextMetadata = labelEntity.getContextMetadata();
        String requestId2 = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId2 == null) {
            requestId2 = "";
        }
        sb.append(requestId2);
        sb.append(':');
        sb.append(i2);
        in.swiggy.android.widget.label.compose.f fVarR = in.swiggy.android.dodineoutwidgets.di.a.R(labelEntity, sb.toString(), cVar.f74585a);
        AnalyticsData analyticsData = labelEntity.getAnalyticsData();
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if ((extraData == null || extraData.isEmpty()) && analyticsData != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata2 = labelEntity.getContextMetadata();
            String requestId3 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
            String widgetId = labelEntity.getWidgetId();
            aVar.getClass();
            analyticsData.setExtraData(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, widgetId));
        }
        if (analyticsData != null) {
            Map<String, String> extraData2 = analyticsData.getExtraData();
            analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(extraData2 != null ? new LinkedHashMap(extraData2) : null);
        } else {
            analyticsDataCopyWithExtraParams = null;
        }
        String str = hVar.f69878c;
        str.getClass();
        CTA cta = labelEntity.getData().getCta();
        if (cta != null && (StringsKt.K(cta.getType(), "menu", true) || ((link = cta.getLink()) != null && x.x(link, "swiggy://menu", false)))) {
            AnalyticsData analyticsData2 = labelEntity.getAnalyticsData();
            String str2 = (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) ? str : screenName;
            String link2 = cta.getLink();
            String widgetId2 = labelEntity.getWidgetId();
            RequestContextMetadata contextMetadata3 = labelEntity.getContextMetadata();
            if (contextMetadata3 == null || (requestId = contextMetadata3.getRequestId()) == null) {
                requestId = "null";
            }
            bVar = new in.swiggy.android.analytics.attribution.b(str2, "restaurant", link2, (String) null, new in.swiggy.android.analytics.attribution.a(null, null, 9999, null, null, null, null, null, null, widgetId2, requestId, null, null, null, 14811), 32);
        } else {
            bVar = null;
        }
        CTA cta2 = data.getCta();
        String type = cta2 != null ? cta2.getType() : null;
        CTA cta3 = data.getCta();
        a aVar2 = new a(fVarR, analyticsDataCopyWithExtraParams, bVar, type, cta3 != null ? cta3.getLink() : null, this.f74584a, this.b);
        h0 h0Var = new h0(aVar2.f74583g, new LabelComposeWidgetFactory$createItemSlot$1(1, aVar2, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new l0(7), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
        aVar2.n();
        return h0Var;
    }
}
