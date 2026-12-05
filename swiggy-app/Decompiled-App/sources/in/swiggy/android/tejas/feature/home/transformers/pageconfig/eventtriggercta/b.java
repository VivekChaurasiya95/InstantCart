package in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.EventTriggerCtaConfig;
import com.swiggy.gandalf.widgets.v2.EventTriggerCtaType;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import in.swiggy.android.tejas.commons.gradient.d;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.EventTriggerCtaConfigModel$EventTriggerCtaType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c linearGradientTransformer;

    public b(d dVar, c cVar) {
        cVar.getClass();
        this.linearGradientTransformer = dVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b transform(EventTriggerCtaConfig eventTriggerCtaConfig) {
        in.swiggy.android.tejas.commons.gradient.b bVar;
        in.swiggy.android.tejas.commons.gradient.b bVar2;
        EventTriggerCtaConfigModel$EventTriggerCtaType eventTriggerCtaConfigModel$EventTriggerCtaType;
        eventTriggerCtaConfig.getClass();
        String cta_text = eventTriggerCtaConfig.getCta_text();
        String cta_text_color_token = eventTriggerCtaConfig.getCta_text_color_token();
        String drag_icon_image_id = eventTriggerCtaConfig.getDrag_icon_image_id();
        LinearGradient cta_bg_gradient = eventTriggerCtaConfig.getCta_bg_gradient();
        if (cta_bg_gradient != null) {
            bVar = (in.swiggy.android.tejas.commons.gradient.b) this.linearGradientTransformer.transform(cta_bg_gradient);
            bVar2 = null;
        } else {
            bVar = null;
            bVar2 = null;
        }
        String sub_text = eventTriggerCtaConfig.getSub_text();
        in.swiggy.android.tejas.commons.gradient.b bVar3 = bVar2;
        String sub_text_color_token = eventTriggerCtaConfig.getSub_text_color_token();
        LinearGradient widget_bg_gradient = eventTriggerCtaConfig.getWidget_bg_gradient();
        in.swiggy.android.tejas.commons.gradient.b bVar4 = widget_bg_gradient != null ? (in.swiggy.android.tejas.commons.gradient.b) this.linearGradientTransformer.transform(widget_bg_gradient) : bVar3;
        EventTriggerCtaType cta_type = eventTriggerCtaConfig.getCta_type();
        if (Intrinsics.e(cta_type, EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_SWIPE.INSTANCE)) {
            eventTriggerCtaConfigModel$EventTriggerCtaType = EventTriggerCtaConfigModel$EventTriggerCtaType.SWIPE;
        } else {
            eventTriggerCtaConfigModel$EventTriggerCtaType = Intrinsics.e(cta_type, EventTriggerCtaType.EVENT_TRIGGER_CTA_TYPE_STATIC.INSTANCE) ? EventTriggerCtaConfigModel$EventTriggerCtaType.STATIC : EventTriggerCtaConfigModel$EventTriggerCtaType.INVALID;
        }
        String deeplink = eventTriggerCtaConfig.getDeeplink();
        in.swiggy.android.tejas.commons.gradient.b bVar5 = bVar4;
        EventTriggerCtaConfigModel$EventTriggerCtaType eventTriggerCtaConfigModel$EventTriggerCtaType2 = eventTriggerCtaConfigModel$EventTriggerCtaType;
        String event_name = eventTriggerCtaConfig.getEvent_name();
        String adjoining_text = eventTriggerCtaConfig.getAdjoining_text();
        String adjoining_text_icon = eventTriggerCtaConfig.getAdjoining_text_icon();
        boolean show_separator = eventTriggerCtaConfig.getShow_separator();
        boolean is_disabled = eventTriggerCtaConfig.getIs_disabled();
        Analytics analytics = eventTriggerCtaConfig.getAnalytics();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b(cta_text, cta_text_color_token, drag_icon_image_id, bVar, sub_text, sub_text_color_token, bVar5, eventTriggerCtaConfigModel$EventTriggerCtaType2, deeplink, event_name, adjoining_text_icon, adjoining_text, show_separator, is_disabled, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null);
    }
}
