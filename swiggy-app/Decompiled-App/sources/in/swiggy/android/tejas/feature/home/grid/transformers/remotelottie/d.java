package in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FooterOverlay;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.multicreative.LottieBehaviour;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.SLAText;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final c Companion = new c(0);

    @NotNull
    private static final String PLACEHOLDER_INT_TEXT = "%int%";

    @NotNull
    private static final String PLACEHOLDER_UNIT_TEXT = "&unit&";

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c accessibilityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analytics;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c clusterThemeTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicInfoV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.gradient.a gradientStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c lottieBehaviourTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaInfoOverlayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a riveEventActionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c thirdPartyAdsTrackerTransformer;

    public d(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar, a aVar2, f fVar, k kVar, in.swiggy.android.tejas.feature.scenes.grid.transformers.e eVar, in.swiggy.android.tejas.commons.gradient.a aVar3, in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a aVar4) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.analytics = cVar;
        this.ctaTransformer = cVar2;
        this.accessibilityTransformer = cVar3;
        this.frequencyCappingTransformer = cVar4;
        this.thirdPartyAdsTrackerTransformer = aVar;
        this.lottieBehaviourTransformer = aVar2;
        this.clusterThemeTypeTransformer = fVar;
        this.dynamicInfoV2Transformer = kVar;
        this.mediaInfoOverlayTransformer = eVar;
        this.gradientStyleTransformer = aVar3;
        this.riveEventActionTransformer = aVar4;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RemoteLottieProperties remoteLottieProperties;
        SLAText sLAText;
        Cta cta;
        BottomOverlay bottomOverlay;
        ThemeType theme;
        TextInfo subtitle;
        TextInfo title;
        String slaUnit;
        String slaTime;
        SLAText sLAText2;
        String sla_text;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = (LotteInfoLayoutCard.LotteCardInfo) obj;
        lotteCardInfo.getClass();
        String info = null;
        if (lotteCardInfo.equals(new LotteInfoLayoutCard.LotteCardInfo(null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, -1, 1, null))) {
            return null;
        }
        List<GradientStyle> gradient_config = lotteCardInfo.getGradient_config();
        ArrayList arrayList = new ArrayList();
        for (GradientStyle gradientStyle : gradient_config) {
            this.gradientStyleTransformer.getClass();
            in.swiggy.android.tejas.commons.gradient.GradientStyle gradientStyleA = in.swiggy.android.tejas.commons.gradient.a.a(gradientStyle);
            Pair pair = gradientStyleA != null ? new Pair(Integer.valueOf(gradientStyleA.getType()), gradientStyleA) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapN = p0.n(arrayList);
        RemoteLottieProperties remoteLottieProperties2 = new RemoteLottieProperties(-1, RemoteLottieRepeatMode.valueOf("LOTTE_REPEAT_MODE_RESTART"));
        LotteInfoLayoutCard.LotteStyle lotte_style = lotteCardInfo.getLotte_style();
        if (lotte_style == null) {
            lotte_style = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
        }
        if (lotte_style.equals(new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null))) {
            remoteLottieProperties = remoteLottieProperties2;
        } else {
            int repeat_count = (int) lotte_style.getRepeat_count();
            if (repeat_count > 0) {
                repeat_count--;
            }
            LotteInfoLayoutCard.LotteRepeatMode repeat_mode = lotte_style.getRepeat_mode();
            repeat_mode.getClass();
            boolean z = repeat_mode instanceof LotteInfoLayoutCard.LotteRepeatMode.Unrecognized;
            String string = z ? "UNRECOGNIZED" : repeat_mode.toString();
            LotteInfoLayoutCard.LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE.getClass();
            remoteLottieProperties = new RemoteLottieProperties(repeat_count, (Intrinsics.e(string, "LOTTE_REPEAT_MODE_INVALID") || z) ? RemoteLottieRepeatMode.valueOf("LOTTE_REPEAT_MODE_RESTART") : RemoteLottieRepeatMode.valueOf(z ? "UNRECOGNIZED" : repeat_mode.toString()));
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analytics;
        Analytics analytics = lotteCardInfo.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaTransformer;
        Cta action = lotteCardInfo.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar2.transform(action);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.accessibilityTransformer;
        ImageInfoLayoutCard.Accessibility accessibility = lotteCardInfo.getAccessibility();
        if (accessibility == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        AccessibilityData accessibilityData = (AccessibilityData) cVar3.transform(accessibility);
        LotteInfoLayoutCard.SlaDetails sla_details = lotteCardInfo.getSla_details();
        List listSplit$default = (sla_details == null || (sla_text = sla_details.getSla_text()) == null) ? null : StringsKt__StringsKt.split$default(sla_text, new String[]{" "}, false, 0, 6, null);
        if (listSplit$default != null) {
            if (listSplit$default.size() == 2) {
                String str = (String) listSplit$default.get(0);
                String str2 = (String) listSplit$default.get(1);
                LotteInfoLayoutCard.SlaDetails sla_details2 = lotteCardInfo.getSla_details();
                sLAText2 = new SLAText(str, str2, sla_details2 != null ? sla_details2.getSla_text() : null);
            } else {
                LotteInfoLayoutCard.SlaDetails sla_details3 = lotteCardInfo.getSla_details();
                sLAText2 = new SLAText(null, null, sla_details3 != null ? sla_details3.getSla_text() : null, 3, null);
            }
            sLAText = sLAText2;
        } else {
            sLAText = null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = lotteCardInfo.getDynamic_info_v2().iterator();
        while (it.hasNext()) {
            DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) this.dynamicInfoV2Transformer.transform((com.swiggy.gandalf.widgets.v2.DynamicInfoV2) it.next());
            if (dynamicInfoV2 != null) {
                arrayList2.add(dynamicInfoV2);
            }
        }
        if (sLAText != null && (slaTime = sLAText.getSlaTime()) != null) {
            arrayList2.add(new DynamicInfoV2(PLACEHOLDER_INT_TEXT, new DynamicValue.Value(slaTime)));
        }
        if (sLAText != null && (slaUnit = sLAText.getSlaUnit()) != null) {
            arrayList2.add(new DynamicInfoV2(PLACEHOLDER_UNIT_TEXT, new DynamicValue.Value(slaUnit)));
        }
        String id = lotteCardInfo.getId();
        String lotte_url = lotteCardInfo.getLotte_url();
        String entity_type = lotteCardInfo.getEntity_type();
        boolean is_frequency_capping_enabled = lotteCardInfo.getIs_frequency_capping_enabled();
        String thumbnail = lotteCardInfo.getThumbnail();
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = lotteCardInfo.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar4.transform(frequency_capping);
        String lotte_fallback = lotteCardInfo.getLotte_fallback();
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.thirdPartyAdsTrackerTransformer;
        ExternalMarketing external_marketing = lotteCardInfo.getExternal_marketing();
        if (external_marketing == null) {
            external_marketing = new ExternalMarketing(null, null, null, 7, null);
        }
        ThirdPartyAdsTracker thirdPartyAdsTracker = (ThirdPartyAdsTracker) cVar5.transform(external_marketing);
        LottieBehaviour lottieBehaviour = (LottieBehaviour) this.lottieBehaviourTransformer.transform(lotteCardInfo.getLotte_behaviour());
        ClusterThemeType clusterThemeType = (ClusterThemeType) this.clusterThemeTypeTransformer.transform(lotteCardInfo.getTheme_type());
        MediaInfoOverlay overlay = lotteCardInfo.getOverlay();
        MediaInfoOverlayEntity mediaInfoOverlayEntity = overlay != null ? (MediaInfoOverlayEntity) this.mediaInfoOverlayTransformer.transform(overlay) : null;
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.ctaTransformer;
        FooterOverlay footer_overlay = lotteCardInfo.getFooter_overlay();
        if (footer_overlay == null || (cta = footer_overlay.getCta()) == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta3 = (CTA) cVar6.transform(cta);
        if (cta3 != null) {
            FooterOverlay footer_overlay2 = lotteCardInfo.getFooter_overlay();
            if (footer_overlay2 == null || (theme = footer_overlay2.getTheme()) == null) {
                theme = ThemeType.THEME_TYPE_INVALID.INSTANCE;
            }
            in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType = Intrinsics.e(theme, ThemeType.THEME_TYPE_DARK.INSTANCE) ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK : in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT;
            FooterOverlay footer_overlay3 = lotteCardInfo.getFooter_overlay();
            String info2 = (footer_overlay3 == null || (title = footer_overlay3.getTitle()) == null) ? null : title.getInfo();
            if (info2 == null) {
                info2 = "";
            }
            FooterOverlay footer_overlay4 = lotteCardInfo.getFooter_overlay();
            if (footer_overlay4 != null && (subtitle = footer_overlay4.getSubtitle()) != null) {
                info = subtitle.getInfo();
            }
            bottomOverlay = new BottomOverlay(cta3, themeType, info2, info != null ? info : "");
        } else {
            bottomOverlay = null;
        }
        return new RemoteLottieEntity(new RemoteLottieItem(id, lotte_url, remoteLottieProperties, cta2, analyticsData, entity_type, sLAText, is_frequency_capping_enabled, thumbnail, accessibilityData, frequencyCapping, lotte_fallback, thirdPartyAdsTracker, lottieBehaviour, clusterThemeType, arrayList2, mediaInfoOverlayEntity, mapN, bottomOverlay, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.R(lotteCardInfo.getRive_event_actions(), this.riveEventActionTransformer)), lotteCardInfo.getId());
    }
}
