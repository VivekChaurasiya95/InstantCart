package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingConfig;
import com.swiggy.gandalf.widgets.v2.PopUpOnboardingLotteStyle;
import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import com.swiggy.gandalf.widgets.v2.PopupBackground;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpSource;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bannerTypeTransformer;

    @NotNull
    private final e cardTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final b dynamicInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicInfoV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.f periodicFreCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c popUpSourceTransformer;

    @NotNull
    private final i popupwidgetLottieStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c positionTransformer;

    public h(f fVar, e eVar, d dVar, g gVar, in.swiggy.android.tejas.commons.transformers.c cVar, b bVar, in.swiggy.android.tejas.commons.transformers.c cVar2, i iVar, in.swiggy.android.tejas.feature.home.transformers.f fVar2, k kVar) {
        cVar.getClass();
        cVar2.getClass();
        this.positionTransformer = fVar;
        this.cardTypeTransformer = eVar;
        this.bannerTypeTransformer = dVar;
        this.popUpSourceTransformer = gVar;
        this.ctaTransformer = cVar;
        this.dynamicInfoTransformer = bVar;
        this.frequencyCappingTransformer = cVar2;
        this.popupwidgetLottieStyleTransformer = iVar;
        this.periodicFreCappingTransformer = fVar2;
        this.dynamicInfoV2Transformer = kVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f transform(PopUpWidget popUpWidget) {
        popUpWidget.getClass();
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = (PopUpWidgetCrossButtonPosition) this.positionTransformer.transform(popUpWidget.getPosition());
        if (popUpWidgetCrossButtonPosition == null) {
            popUpWidgetCrossButtonPosition = PopUpWidgetCrossButtonPosition.INVALID;
        }
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition2 = popUpWidgetCrossButtonPosition;
        e eVar = this.cardTypeTransformer;
        PopUpWidget.CardType card_type = popUpWidget.getCard_type();
        eVar.getClass();
        CardType cardTypeA = e.a(card_type);
        if (cardTypeA == null) {
            cardTypeA = CardType.POPUP;
        }
        CardType cardType = cardTypeA;
        BannerType bannerType = (BannerType) this.bannerTypeTransformer.transform(popUpWidget.getBanner_type());
        if (bannerType == null) {
            bannerType = BannerType.INVALID;
        }
        BannerType bannerType2 = bannerType;
        PopUpOnboardingLotteStyle lotte_style = popUpWidget.getLotte_style();
        LottieStyle lottieStyleTransform = lotte_style != null ? this.popupwidgetLottieStyleTransformer.transform(lotte_style) : null;
        PopUpSource popUpSource = (PopUpSource) this.popUpSourceTransformer.transform(popUpWidget.getSource());
        if (popUpSource == null) {
            popUpSource = PopUpSource.POPUP_SOURCE_INVALID;
        }
        PopUpSource popUpSource2 = popUpSource;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = popUpWidget.getDynamic_info_v2().iterator();
        while (it.hasNext()) {
            DynamicInfoV2 dynamicInfoV2 = (DynamicInfoV2) this.dynamicInfoV2Transformer.transform((com.swiggy.gandalf.widgets.v2.DynamicInfoV2) it.next());
            if (dynamicInfoV2 != null) {
                arrayList.add(dynamicInfoV2);
            }
        }
        boolean background_transparency = popUpWidget.getBackground_transparency();
        int horizontal_margin = popUpWidget.getHorizontal_margin();
        float aspect_ratio = popUpWidget.getAspect_ratio();
        String url = popUpWidget.getUrl();
        int max_count = popUpWidget.getMax_count();
        boolean dismissible = popUpWidget.getDismissible();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = popUpWidget.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        String entity_id = popUpWidget.getEntity_id();
        String entity_type = popUpWidget.getEntity_type();
        boolean is_frequency_capping_enabled = popUpWidget.getIs_frequency_capping_enabled();
        int auto_close_time = popUpWidget.getAuto_close_time();
        boolean autodismiss = popUpWidget.getAutodismiss();
        List listTransform = this.dynamicInfoTransformer.transform(popUpWidget.getDynamic_info());
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = popUpWidget.getFrequency_capping();
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar2.transform(frequency_capping == null ? new FrequencyCapping(false, null, null, 7, null) : frequency_capping);
        boolean widget_background_transparency = popUpWidget.getWidget_background_transparency();
        in.swiggy.android.tejas.feature.home.transformers.f fVar = this.periodicFreCappingTransformer;
        PeriodicFrequencyCappingConfig periodic_frequency_capping_config = popUpWidget.getPeriodic_frequency_capping_config();
        if (periodic_frequency_capping_config == null) {
            periodic_frequency_capping_config = new PeriodicFrequencyCappingConfig(0, 0, null, null, 15, null);
        }
        fVar.getClass();
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCapA = in.swiggy.android.tejas.feature.home.transformers.f.a(periodic_frequency_capping_config);
        PopupBackground background = popUpWidget.getBackground();
        String image_id = background != null ? background.getImage_id() : null;
        if (image_id == null) {
            image_id = "";
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.f(background_transparency, popUpWidgetCrossButtonPosition2, cardType, bannerType2, horizontal_margin, aspect_ratio, url, max_count, dismissible, cta2, entity_id, entity_type, is_frequency_capping_enabled, auto_close_time, autodismiss, (ArrayList) listTransform, frequencyCapping, widget_background_transparency, lottieStyleTransform, popUpPeriodicFrequencyCapA, arrayList, popUpSource2, image_id);
    }
}
