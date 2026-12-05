package in.swiggy.android.widget.text.info.widget.compose.factory;

import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlin.text.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f78826a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78827c;

    public b(b2 b2Var, e eVar, in.swiggy.android.analytics.interfaces.a aVar) {
        b2Var.getClass();
        eVar.getClass();
        aVar.getClass();
        this.f78826a = b2Var;
        this.b = eVar;
        this.f78827c = aVar;
    }

    public static boolean f(TextInfoWidgetEntity textInfoWidgetEntity) {
        String str;
        String str2;
        TextInfoWidgetData data = textInfoWidgetEntity.getData();
        HashMap<String, String> metaInfoMap = data.getMetaInfoMap();
        Double dF = (metaInfoMap == null || (str2 = metaInfoMap.get("lat")) == null) ? null : w.f(str2);
        HashMap<String, String> metaInfoMap2 = data.getMetaInfoMap();
        Double dF2 = (metaInfoMap2 == null || (str = metaInfoMap2.get("lng")) == null) ? null : w.f(str);
        HashMap<String, String> metaInfoMap3 = data.getMetaInfoMap();
        if (Intrinsics.e(metaInfoMap3 != null ? metaInfoMap3.get("showMap") : null, "true") && dF != null && dF.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && dF2 != null && dF2.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return false;
        }
        String imageUrl = data.getImageUrl();
        if (imageUrl != null && !StringsKt.T(imageUrl)) {
            return false;
        }
        List<TextLimiterInternal> textContainers = data.getTextContainers();
        return (textContainers == null || textContainers.isEmpty()) && data.getAdditionalInfo() == null && data.getDescriptionWithLimiter() == null && !data.getHasPadding();
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(TextInfoWidgetEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        int i2 = hVar.f69877a;
        listingCardEntity.getClass();
        TextInfoWidgetEntity textInfoWidgetEntity = listingCardEntity instanceof TextInfoWidgetEntity ? (TextInfoWidgetEntity) listingCardEntity : null;
        if (textInfoWidgetEntity == null) {
            return null;
        }
        AnalyticsData analyticsInfo = textInfoWidgetEntity.getData().getAnalyticsInfo();
        if (analyticsInfo != null) {
            analyticsInfo.setPosition(Integer.valueOf(i2));
        } else {
            analyticsInfo = textInfoWidgetEntity.getAnalyticsData();
            if (analyticsInfo == null) {
                analyticsInfo = (AnalyticsData) this.b.a(i2, textInfoWidgetEntity);
            }
        }
        return e(textInfoWidgetEntity, hVar, analyticsInfo, this.f78826a, new defpackage.h(23));
    }

    public final h0 e(TextInfoWidgetEntity textInfoWidgetEntity, h hVar, AnalyticsData analyticsData, b2 b2Var, Function0 function0) {
        b2Var.getClass();
        String widgetId = textInfoWidgetEntity.getWidgetId();
        RequestContextMetadata contextMetadata = textInfoWidgetEntity.getContextMetadata();
        AnalyticsData analyticsDataCopyWithExtraParams = null;
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        String strO = l.o(widgetId, requestId);
        TextInfoWidgetData data = textInfoWidgetEntity.getData();
        RequestContextMetadata contextMetadata2 = textInfoWidgetEntity.getContextMetadata();
        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
        String widgetId2 = textInfoWidgetEntity.getWidgetId();
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if ((extraData == null || extraData.isEmpty()) && analyticsData != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            analyticsData.setExtraData(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId2));
        }
        if (analyticsData != null) {
            Map<String, String> extraData2 = analyticsData.getExtraData();
            analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(extraData2 != null ? new LinkedHashMap(extraData2) : null);
        }
        a aVar = new a(strO, data, b2Var, this.f78827c, analyticsDataCopyWithExtraParams, function0);
        return new h0(aVar.f78825g, new TextInfoWidgetComposeWidgetFactory$createItemSlot$2(1, aVar, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new TextInfoWidgetComposeWidgetFactory$createItemSlot$3(0, aVar, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
