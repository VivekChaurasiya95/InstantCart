package in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DismissButton;
import com.swiggy.gandalf.widgets.v2.Engagement;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import com.swiggy.gandalf.widgets.v2.PostOrderReminderWidget;
import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.transformers.config.splash.TextInfoTransformer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c crossButtonPositionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c engagementTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public d(in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c cVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.e eVar, in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVar, TextInfoTransformer textInfoTransformer, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.crossButtonPositionTransformer = cVar;
        this.engagementTransformer = eVar;
        this.ctaTransformer = aVar;
        this.textInfoTransformer = textInfoTransformer;
        this.frequencyCappingInfoTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpWidget.CrossButtonPosition position;
        String creative_id;
        PostOrderReminderWidget postOrderReminderWidget = (PostOrderReminderWidget) obj;
        postOrderReminderWidget.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.crossButtonPositionTransformer;
        DismissButton dismiss_button = postOrderReminderWidget.getDismiss_button();
        if (dismiss_button == null || (position = dismiss_button.getPosition()) == null) {
            position = PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE;
        }
        CrossButtonPosition crossButtonPosition = (CrossButtonPosition) cVar.transform(position);
        if (crossButtonPosition == null) {
            crossButtonPosition = CrossButtonPosition.Invalid;
        }
        CrossButtonPosition crossButtonPosition2 = crossButtonPosition;
        DismissButton dismiss_button2 = postOrderReminderWidget.getDismiss_button();
        if (dismiss_button2 == null || (creative_id = dismiss_button2.getCreative_id()) == null) {
            creative_id = "";
        }
        CrossButton crossButton = new CrossButton(crossButtonPosition2, creative_id, (PaddingInfo) null, 4, (DefaultConstructorMarker) null);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.engagementTransformer;
        Engagement engagement = postOrderReminderWidget.getEngagement();
        if (engagement == null) {
            engagement = new Engagement(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b) cVar2.transform(engagement);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta action = postOrderReminderWidget.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        Object objTransform = cVar3.transform(action);
        objTransform.getClass();
        CTAInfo cTAInfo = (CTAInfo) objTransform;
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.textInfoTransformer;
        RichText text_info = postOrderReminderWidget.getText_info();
        if (text_info == null) {
            text_info = new RichText(null, null, null, null, null, null, null, 127, null);
        }
        Object objTransform2 = cVar4.transform(text_info);
        objTransform2.getClass();
        TextInfo textInfo = (TextInfo) objTransform2;
        String timer_text_color = postOrderReminderWidget.getTimer_text_color();
        String product_image_id = postOrderReminderWidget.getProduct_image_id();
        String background_image_id = postOrderReminderWidget.getBackground_image_id();
        long expires_in = postOrderReminderWidget.getExpires_in();
        String widget_id = postOrderReminderWidget.getWidget_id();
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.frequencyCappingInfoTransformer;
        FrequencyCappingInfo frequency_capping_info = postOrderReminderWidget.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.oldapi.models.track.pageconfig.e(bVar, crossButton, cTAInfo, textInfo, timer_text_color, product_image_id, background_image_id, expires_in, widget_id, (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar5.transform(frequency_capping_info));
    }
}
