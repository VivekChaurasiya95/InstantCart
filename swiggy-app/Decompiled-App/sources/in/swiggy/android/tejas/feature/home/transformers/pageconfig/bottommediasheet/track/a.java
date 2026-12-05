package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.track;

import com.swiggy.gandalf.widgets.v2.CreativeType;
import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c creativeTransformer;

    @NotNull
    private final c crossButtonPositionTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b bVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c cVar) {
        this.creativeTransformer = bVar;
        this.crossButtonPositionTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String position;
        String creativeId;
        String entityId;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.a aVar = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.a) obj;
        aVar.getClass();
        c cVar = this.crossButtonPositionTransformer;
        PopUpWidget.CrossButtonPosition.Companion companion = PopUpWidget.CrossButtonPosition.b;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.b dismissButton = aVar.getDismissButton();
        if (dismissButton == null || (position = dismissButton.getPosition()) == null) {
            position = "UNRECOGNIZED";
        }
        Object objTransform = cVar.transform(in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.b.valueOf(companion, position));
        objTransform.getClass();
        CrossButtonPosition crossButtonPosition = (CrossButtonPosition) objTransform;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.b dismissButton2 = aVar.getDismissButton();
        if (dismissButton2 == null || (creativeId = dismissButton2.getCreativeId()) == null) {
            creativeId = "";
        }
        CrossButton crossButton = new CrossButton(crossButtonPosition, creativeId, (PaddingInfo) null, 4, (DefaultConstructorMarker) null);
        String creativeId2 = aVar.getCreativeId();
        if (creativeId2 == null) {
            creativeId2 = "";
        }
        c cVar2 = this.creativeTransformer;
        CreativeType.Companion companion2 = CreativeType.b;
        String creativeType = aVar.getCreativeType();
        Object objTransform2 = cVar2.transform(b.valueOf(companion2, creativeType != null ? creativeType : "UNRECOGNIZED"));
        objTransform2.getClass();
        MediaCreative mediaCreative = new MediaCreative(creativeId2, (MediaCreativeType) objTransform2);
        FrequencyCappingInfo frequencyCappingInfo = aVar.getFrequencyCappingInfo();
        String str = (frequencyCappingInfo == null || (entityId = frequencyCappingInfo.getEntityId()) == null) ? "" : entityId;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b engagement = aVar.getEngagement();
        CTAInfo action = aVar.getAction();
        action.getClass();
        Float aspectRatio = aVar.getAspectRatio();
        aspectRatio.getClass();
        float fFloatValue = aspectRatio.floatValue();
        FrequencyCappingInfo frequencyCappingInfo2 = aVar.getFrequencyCappingInfo();
        frequencyCappingInfo2.getClass();
        String widgetId = aVar.getWidgetId();
        if (widgetId == null) {
            widgetId = "null";
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a(str, engagement, crossButton, action, mediaCreative, fFloatValue, frequencyCappingInfo2, widgetId);
    }
}
