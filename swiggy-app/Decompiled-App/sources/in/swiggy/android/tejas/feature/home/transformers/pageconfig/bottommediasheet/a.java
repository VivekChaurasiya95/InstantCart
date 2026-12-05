package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DiscoveryWidget;
import com.swiggy.gandalf.widgets.v2.DismissButton;
import com.swiggy.gandalf.widgets.v2.Engagement;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dismissButtonTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c engagementTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingInfoTransformer;

    public a(e eVar, d dVar, in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVar, b bVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.engagementTransformer = eVar;
        this.dismissButtonTransformer = dVar;
        this.ctaTransformer = aVar;
        this.creativeTransformer = bVar;
        this.frequencyCappingInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String entityId;
        DiscoveryWidget discoveryWidget = (DiscoveryWidget) obj;
        discoveryWidget.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.frequencyCappingInfoTransformer;
        FrequencyCappingInfo frequency_capping_info = discoveryWidget.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo frequencyCappingInfo = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar.transform(frequency_capping_info);
        if (frequencyCappingInfo == null || (entityId = frequencyCappingInfo.getEntityId()) == null) {
            entityId = "";
        }
        String str = entityId;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.engagementTransformer;
        Engagement engagement = discoveryWidget.getEngagement();
        if (engagement == null) {
            engagement = new Engagement(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b) cVar2.transform(engagement);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.dismissButtonTransformer;
        DismissButton dismiss_button = discoveryWidget.getDismiss_button();
        if (dismiss_button == null) {
            dismiss_button = new DismissButton(null, null, null, null, 15, null);
        }
        Object objTransform = cVar3.transform(dismiss_button);
        objTransform.getClass();
        CrossButton crossButton = (CrossButton) objTransform;
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.ctaTransformer;
        Cta action = discoveryWidget.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        Object objTransform2 = cVar4.transform(action);
        objTransform2.getClass();
        CTAInfo cTAInfo = (CTAInfo) objTransform2;
        String creative_id = discoveryWidget.getCreative_id();
        MediaCreativeType mediaCreativeType = (MediaCreativeType) this.creativeTransformer.transform(discoveryWidget.getCreative_type());
        if (mediaCreativeType == null) {
            mediaCreativeType = MediaCreativeType.Invalid;
        }
        MediaCreative mediaCreative = new MediaCreative(creative_id, mediaCreativeType);
        float aspect_ratio = discoveryWidget.getAspect_ratio();
        frequencyCappingInfo.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a(str, bVar, crossButton, cTAInfo, mediaCreative, aspect_ratio, frequencyCappingInfo, discoveryWidget.getWidget_id());
    }
}
