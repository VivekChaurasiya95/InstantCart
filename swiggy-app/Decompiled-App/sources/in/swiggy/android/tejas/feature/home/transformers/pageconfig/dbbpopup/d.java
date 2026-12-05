package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c autoscrollTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bannerTypeEnumTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bottomBarPopupCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c businessLineInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cardSizeTypeEnumTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c crossButtonPositionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c paddingTransformer;

    public d(in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.f fVar, in.swiggy.android.tejas.commons.transformers.c cVar, c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, e eVar, b bVar, f fVar2, in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f fVar3) {
        cVar.getClass();
        cVar3.getClass();
        this.crossButtonPositionTransformer = fVar;
        this.autoscrollTransformer = cVar;
        this.bottomBarPopupCardTransformer = cVar2;
        this.frequencyTransformer = cVar3;
        this.businessLineInfoTransformer = eVar;
        this.bannerTypeEnumTransformer = bVar;
        this.cardSizeTypeEnumTransformer = fVar2;
        this.paddingTransformer = fVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a transform(CPPopupWidget cPPopupWidget) {
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.d dVar;
        cPPopupWidget.getClass();
        CPPopupWidget.CrossButtonInfo cross_button_info = cPPopupWidget.getCross_button_info();
        if (cross_button_info == null || cross_button_info.getCreative_id().length() <= 0) {
            popUpWidgetCrossButtonPosition = (PopUpWidgetCrossButtonPosition) this.crossButtonPositionTransformer.transform(cPPopupWidget.getPosition());
            dVar = null;
        } else {
            popUpWidgetCrossButtonPosition = (PopUpWidgetCrossButtonPosition) this.crossButtonPositionTransformer.transform(cross_button_info.getPosition());
            String creative_id = cross_button_info.getCreative_id();
            int width = cross_button_info.getWidth();
            int height = cross_button_info.getHeight();
            in.swiggy.android.tejas.commons.transformers.c cVar = this.paddingTransformer;
            Padding padding = cross_button_info.getPadding();
            if (padding == null) {
                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
            }
            dVar = new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.d(creative_id, width, height, (PaddingInfo) cVar.transform(padding));
        }
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition2 = popUpWidgetCrossButtonPosition;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.d dVar2 = dVar;
        String id = cPPopupWidget.getId();
        popUpWidgetCrossButtonPosition2.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.autoscrollTransformer;
        Layout.AutoScrollConfig scroll_config = cPPopupWidget.getScroll_config();
        if (scroll_config == null) {
            scroll_config = new Layout.AutoScrollConfig(false, 0, 0, null, null, 31, null);
        }
        AutoscrollConfig autoscrollConfig = (AutoscrollConfig) cVar2.transform(scroll_config);
        List<CPPopupWidget.MultiTypeCreative> info = cPPopupWidget.getInfo();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = info.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) this.bottomBarPopupCardTransformer.transform((CPPopupWidget.MultiTypeCreative) it.next());
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.frequencyTransformer;
        CPPopupWidget.CPPopupFrequencyCapping cp_popup_frequency_capping = cPPopupWidget.getCp_popup_frequency_capping();
        if (cp_popup_frequency_capping == null) {
            cp_popup_frequency_capping = new CPPopupWidget.CPPopupFrequencyCapping(0, 0, null, 7, null);
        }
        Object objTransform = cVar3.transform(cp_popup_frequency_capping);
        objTransform.getClass();
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.e eVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.e) objTransform;
        String background_colour = cPPopupWidget.getBackground_colour();
        int auto_close_time = cPPopupWidget.getAuto_close_time();
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.businessLineInfoTransformer;
        CPPopupWidget.BLInfo bl_info = cPPopupWidget.getBl_info();
        if (bl_info == null) {
            bl_info = new CPPopupWidget.BLInfo(null, null, null, 7, null);
        }
        Object objTransform2 = cVar4.transform(bl_info);
        objTransform2.getClass();
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.c cVar5 = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.c) objTransform2;
        BannerType bannerType = (BannerType) this.bannerTypeEnumTransformer.transform(cPPopupWidget.getBanner_type());
        Object objTransform3 = this.cardSizeTypeEnumTransformer.transform(cPPopupWidget.getCard_size());
        objTransform3.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a(id, popUpWidgetCrossButtonPosition2, autoscrollConfig, arrayList, eVar, background_colour, auto_close_time, cVar5, bannerType, (BottomToolTipCardType) objTransform3, cPPopupWidget.getDisabled_business_line_check(), cPPopupWidget.getDisabled_frequency_capping(), dVar2, Float.valueOf(cPPopupWidget.getAspect_ratio()), cPPopupWidget.getIs_sticky());
    }
}
