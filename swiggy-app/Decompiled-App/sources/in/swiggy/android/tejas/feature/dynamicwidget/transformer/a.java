package in.swiggy.android.tejas.feature.dynamicwidget.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicCreativeInfoCard;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analytics;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicWidgetConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c thirdPartyAdsTrackerTransformer;

    public a(b bVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.dynamicWidgetConfigTransformer = bVar;
        this.analytics = cVar;
        this.frequencyCappingTransformer = cVar2;
        this.thirdPartyAdsTrackerTransformer = aVar;
        this.ctaTransformer = cVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DynamicCreativeInfoCard dynamicCreativeInfoCard = (DynamicCreativeInfoCard) obj;
        dynamicCreativeInfoCard.getClass();
        if (!Intrinsics.e(dynamicCreativeInfoCard, new DynamicCreativeInfoCard(0 == true ? 1 : 0, null, false, false, null, null, null, null, null, null, null, null, 0, null, null, null, null, 131071, null))) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.dynamicWidgetConfigTransformer;
            DynamicWidget dynamic_widget = dynamicCreativeInfoCard.getDynamic_widget();
            if (dynamic_widget == null) {
                dynamic_widget = new DynamicWidget(null, null, null, null, null, null, 63, null);
            }
            DynamicWidgetConfig dynamicWidgetConfig = (DynamicWidgetConfig) cVar.transform(dynamic_widget);
            if (dynamicWidgetConfig != null) {
                in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analytics;
                Analytics analytics = dynamicCreativeInfoCard.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
                Cta action = dynamicCreativeInfoCard.getAction();
                if (action == null) {
                    action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
                }
                CTA cta = (CTA) this.ctaTransformer.transform(action);
                if (cta == null) {
                    String link = action.getLink();
                    String str = link == null ? "" : link;
                    String text = action.getText();
                    String str2 = text == null ? "" : text;
                    String type = action.getType();
                    cta = new CTA(str, str2, type == null ? "" : type, null, null, null, null, null, null, null, null, null, 4088, null);
                }
                boolean is_frequency_capping_enabled = dynamicCreativeInfoCard.getIs_frequency_capping_enabled();
                in.swiggy.android.tejas.commons.transformers.c cVar3 = this.frequencyCappingTransformer;
                FrequencyCapping frequency_capping = dynamicCreativeInfoCard.getFrequency_capping();
                if (frequency_capping == null) {
                    frequency_capping = new FrequencyCapping(false, null, null, 7, null);
                }
                in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar3.transform(frequency_capping);
                boolean is_manual_ads = dynamicCreativeInfoCard.getIs_manual_ads();
                in.swiggy.android.tejas.commons.transformers.c cVar4 = this.thirdPartyAdsTrackerTransformer;
                ExternalMarketing external_marketing = dynamicCreativeInfoCard.getExternal_marketing();
                if (external_marketing == null) {
                    external_marketing = new ExternalMarketing(null, null, null, 7, null);
                }
                ThirdPartyAdsTracker thirdPartyAdsTracker = (ThirdPartyAdsTracker) cVar4.transform(external_marketing);
                ImageInfoLayoutCard.Accessibility accessibility = dynamicCreativeInfoCard.getAccessibility();
                String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
                if (alt_text == null) {
                    alt_text = "";
                }
                ImageInfoLayoutCard.Accessibility accessibility2 = dynamicCreativeInfoCard.getAccessibility();
                String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
                return new DynamicCreativeConfig(dynamicWidgetConfig, cta, analyticsData, is_frequency_capping_enabled, frequencyCapping, is_manual_ads, thirdPartyAdsTracker, new AccessibilityData(alt_text, alt_text_cta != null ? alt_text_cta : ""));
            }
        }
        return null;
    }
}
