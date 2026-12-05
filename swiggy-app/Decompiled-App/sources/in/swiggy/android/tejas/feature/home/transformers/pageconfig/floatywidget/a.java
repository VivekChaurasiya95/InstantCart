package in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget;

import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DismissButton;
import com.swiggy.gandalf.widgets.v2.FloatyWidget;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreative;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.home.transformers.pageconfig.floatywidget.FloatyWidgetPositionTransformer;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.FloatyWidgetPosition;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.egregiouscart.transformer.h;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativeTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dismissButtonTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicInfoV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c floatyWidgetPositionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c lottieStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c paddingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c periodicFrequencyCappingInfoTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c cVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b bVar, f fVar, FloatyWidgetPositionTransformer floatyWidgetPositionTransformer, in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f fVar2, h hVar, k kVar) {
        this.ctaTransformer = aVar;
        this.dismissButtonTransformer = cVar;
        this.creativeTypeTransformer = bVar;
        this.periodicFrequencyCappingInfoTransformer = fVar;
        this.floatyWidgetPositionTransformer = floatyWidgetPositionTransformer;
        this.paddingTransformer = fVar2;
        this.lottieStyleTransformer = hVar;
        this.dynamicInfoV2Transformer = kVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpWidget.CrossButtonPosition position;
        Padding padding;
        FloatyWidget floatyWidget = (FloatyWidget) obj;
        floatyWidget.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.dismissButtonTransformer;
        DismissButton dismiss_button = floatyWidget.getDismiss_button();
        if (dismiss_button == null || (position = dismiss_button.getPosition()) == null) {
            position = PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE;
        }
        CrossButtonPosition crossButtonPosition = (CrossButtonPosition) cVar.transform(position);
        if (crossButtonPosition == null) {
            crossButtonPosition = CrossButtonPosition.Invalid;
        }
        DismissButton dismiss_button2 = floatyWidget.getDismiss_button();
        if (dismiss_button2 == null || (padding = dismiss_button2.getPadding()) == null) {
            padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        PaddingInfo paddingInfo = (PaddingInfo) this.paddingTransformer.transform(padding);
        DismissButton dismiss_button3 = floatyWidget.getDismiss_button();
        String creative_id = dismiss_button3 != null ? dismiss_button3.getCreative_id() : null;
        if (creative_id == null) {
            creative_id = "";
        }
        CrossButton crossButton = new CrossButton(crossButtonPosition, creative_id, paddingInfo);
        FloatyWidgetPosition floatyWidgetPosition = (FloatyWidgetPosition) this.floatyWidgetPositionTransformer.transform(floatyWidget.getPosition());
        if (floatyWidgetPosition == null) {
            floatyWidgetPosition = FloatyWidgetPosition.Invalid;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.lottieStyleTransformer;
        LotteInfoLayoutCard.LotteStyle lotte_style = floatyWidget.getLotte_style();
        if (lotte_style == null) {
            lotte_style = new LotteInfoLayoutCard.LotteStyle(0L, null, null, 7, null);
        }
        LottieStyle lottieStyle = (LottieStyle) cVar2.transform(lotte_style);
        if (lottieStyle == null) {
            lottieStyle = new LottieStyle(0);
        }
        LottieStyle lottieStyle2 = lottieStyle;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = floatyWidget.getDynamic_info().iterator();
        while (it.hasNext()) {
            DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) this.dynamicInfoV2Transformer.transform((com.swiggy.gandalf.widgets.v2.DynamicInfoV2) it.next());
            if (dynamicInfoV2 != null) {
                arrayList.add(dynamicInfoV2);
            }
        }
        ContainerStyle style = floatyWidget.getStyle();
        int width = style != null ? style.getWidth() : 0;
        ContainerStyle style2 = floatyWidget.getStyle();
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar = new in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a(width, style2 != null ? style2.getHeight() : 0);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta action = floatyWidget.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        Object objTransform = cVar3.transform(action);
        objTransform.getClass();
        CTAInfo cTAInfo = (CTAInfo) objTransform;
        String creative_id2 = floatyWidget.getCreative_id();
        String str = creative_id2 != null ? creative_id2 : "";
        MediaCreativeType mediaCreativeType = (MediaCreativeType) this.creativeTypeTransformer.transform(floatyWidget.getCreative_type());
        if (mediaCreativeType == null) {
            mediaCreativeType = MediaCreativeType.Invalid;
        }
        MediaCreative mediaCreative = new MediaCreative(str, mediaCreativeType);
        String widget_id = floatyWidget.getWidget_id();
        String id = floatyWidget.getId();
        String offer_id = floatyWidget.getOffer_id();
        long delay_time_seconds = floatyWidget.getDelay_time_seconds();
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.periodicFrequencyCappingInfoTransformer;
        PeriodicFrequencyCappingInfo periodic_frequency_capping = floatyWidget.getPeriodic_frequency_capping();
        if (periodic_frequency_capping == null) {
            periodic_frequency_capping = new PeriodicFrequencyCappingInfo(null, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b(crossButton, floatyWidgetPosition, aVar, cTAInfo, mediaCreative, lottieStyle2, widget_id, id, offer_id, delay_time_seconds, (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo) cVar4.transform(periodic_frequency_capping), arrayList, floatyWidget.getIs_auto_open_allowed());
    }
}
