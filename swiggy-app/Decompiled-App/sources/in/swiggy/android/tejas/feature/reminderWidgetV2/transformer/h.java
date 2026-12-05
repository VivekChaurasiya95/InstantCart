package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget;
import com.swiggy.gandalf.widgets.v2.WelcomeWidget;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.MediaCreativeTypeInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2DataInfo$ViewType;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.CreativePositionTransformer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a analyticsDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativePositionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.f frequencyCappingInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c timerTransformer;

    public h(e eVar, c cVar, CreativePositionTransformer creativePositionTransformer, a aVar, k kVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.f fVar) {
        this.headerInfoTransformer = eVar;
        this.creativeTransformer = cVar;
        this.creativePositionTransformer = creativePositionTransformer;
        this.analyticsDataTransformer = aVar;
        this.timerTransformer = kVar;
        this.frequencyCappingInfoTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ReminderNudgeWidget reminderNudgeWidget = (ReminderNudgeWidget) obj;
        reminderNudgeWidget.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.headerInfoTransformer;
        Header header_ = reminderNudgeWidget.getHeader_();
        if (header_ == null) {
            header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVar2 = (in.swiggy.android.tejas.commons.reminderWidgetV2.models.c) cVar.transform(header_);
        String creative_id = reminderNudgeWidget.getCreative_id();
        MediaCreativeTypeInfo mediaCreativeTypeInfo = (MediaCreativeTypeInfo) this.creativeTransformer.transform(reminderNudgeWidget.getCreative_type());
        CreativePositionInfo creativePositionInfo = (CreativePositionInfo) this.creativePositionTransformer.transform(reminderNudgeWidget.getCreative_position());
        String background_color = reminderNudgeWidget.getBackground_color();
        a aVar = this.analyticsDataTransformer;
        ReminderNudgeWidget.Analytics analytics_details = reminderNudgeWidget.getAnalytics_details();
        if (analytics_details == null) {
            analytics_details = new ReminderNudgeWidget.Analytics(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.a aVarTransform = aVar.transform(analytics_details);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.timerTransformer;
        WelcomeWidget.Timer timer = reminderNudgeWidget.getTimer();
        if (timer == null) {
            timer = new WelcomeWidget.Timer(false, 0L, null, null, null, null, null, null, 255, null);
        }
        Timer timer2 = (Timer) cVar3.transform(timer);
        in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.f fVar = this.frequencyCappingInfoTransformer;
        FrequencyCappingInfo frequency_capping_info = reminderNudgeWidget.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.commons.reminderWidgetV2.models.f(cVar2, creative_id, mediaCreativeTypeInfo, creativePositionInfo, background_color, aVarTransform, timer2, fVar.transform(frequency_capping_info), Intrinsics.e(reminderNudgeWidget.getView_type(), ReminderNudgeWidget.ViewType.VIEW_TYPE_COMPACT.INSTANCE) ? ReminderWidgetV2DataInfo$ViewType.VIEW_TYPE_COMPACT : ReminderWidgetV2DataInfo$ViewType.VIEW_TYPE_INVALID);
    }
}
