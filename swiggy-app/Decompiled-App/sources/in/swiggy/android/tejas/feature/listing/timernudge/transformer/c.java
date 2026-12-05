package in.swiggy.android.tejas.feature.listing.timernudge.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DismissButton;
import com.swiggy.gandalf.widgets.v2.Engagement;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.OfferTimerTextInfo;
import com.swiggy.gandalf.widgets.v2.ReminderWidget;
import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.transformers.config.splash.TextInfoTransformer;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.d;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.e;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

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

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerTimerTextInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public c(TextInfoTransformer textInfoTransformer, e eVar, d dVar, in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b bVar, in.swiggy.android.tejas.commons.transformers.c cVar, g gVar) {
        cVar.getClass();
        this.textInfoTransformer = textInfoTransformer;
        this.engagementTransformer = eVar;
        this.dismissButtonTransformer = dVar;
        this.ctaTransformer = aVar;
        this.creativeTransformer = bVar;
        this.frequencyCappingInfoTransformer = cVar;
        this.offerTimerTextInfoTransformer = gVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String entityId;
        ReminderWidget reminderWidget = (ReminderWidget) obj;
        reminderWidget.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.frequencyCappingInfoTransformer;
        FrequencyCappingInfo frequency_capping_info = reminderWidget.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo frequencyCappingInfo = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar.transform(frequency_capping_info);
        if (frequencyCappingInfo == null || (entityId = frequencyCappingInfo.getEntityId()) == null) {
            entityId = "";
        }
        String str = entityId;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textInfoTransformer;
        RichText text_info = reminderWidget.getText_info();
        if (text_info == null) {
            text_info = new RichText(null, null, null, null, null, null, null, 127, null);
        }
        Object objTransform = cVar2.transform(text_info);
        objTransform.getClass();
        TextInfo textInfo = (TextInfo) objTransform;
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.engagementTransformer;
        Engagement engagement = reminderWidget.getEngagement();
        if (engagement == null) {
            engagement = new Engagement(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b) cVar3.transform(engagement);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.dismissButtonTransformer;
        DismissButton dismiss_button = reminderWidget.getDismiss_button();
        if (dismiss_button == null) {
            dismiss_button = new DismissButton(null, null, null, null, 15, null);
        }
        Object objTransform2 = cVar4.transform(dismiss_button);
        objTransform2.getClass();
        CrossButton crossButton = (CrossButton) objTransform2;
        String background_color = reminderWidget.getBackground_color();
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.ctaTransformer;
        Cta action = reminderWidget.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        Object objTransform3 = cVar5.transform(action);
        objTransform3.getClass();
        CTAInfo cTAInfo = (CTAInfo) objTransform3;
        String creative_id = reminderWidget.getCreative_id();
        Object objTransform4 = this.creativeTransformer.transform(reminderWidget.getCreative_type());
        objTransform4.getClass();
        MediaCreative mediaCreative = new MediaCreative(creative_id, (MediaCreativeType) objTransform4);
        long expires_in = reminderWidget.getExpires_in();
        frequencyCappingInfo.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.offerTimerTextInfoTransformer;
        OfferTimerTextInfo offer_timer_text_info = reminderWidget.getOffer_timer_text_info();
        if (offer_timer_text_info == null) {
            offer_timer_text_info = new OfferTimerTextInfo(null, null, null, null, 15, null);
        }
        return new in.swiggy.android.tejas.feature.listing.timernudge.model.a(str, textInfo, bVar, crossButton, background_color, cTAInfo, mediaCreative, expires_in, frequencyCappingInfo, (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.c) cVar6.transform(offer_timer_text_info));
    }
}
