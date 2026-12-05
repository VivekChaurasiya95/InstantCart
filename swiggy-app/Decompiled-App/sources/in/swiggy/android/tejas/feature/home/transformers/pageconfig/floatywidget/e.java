package in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget;

import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.PopupConfig;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativeTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicInfoV2Transformer;
    private final in.swiggy.android.tejas.commons.transformers.g textInfoV2Transformer;

    public e(in.swiggy.android.tejas.commons.transformers.g gVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b bVar, k kVar) {
        this.textInfoV2Transformer = gVar;
        this.creativeTypeTransformer = bVar;
        this.dynamicInfoV2Transformer = kVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e transform(PopupConfig popupConfig) {
        TextInfoV2 textInfoV2Transform;
        TextInfoV2 textInfoV2Transform2;
        popupConfig.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = popupConfig.getSix_expand_text().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = popupConfig.getConsecutive_six_hit_expand_text().iterator();
        while (it2.hasNext()) {
            arrayList2.add((String) it2.next());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = popupConfig.getMatch_hours_expand_text().iterator();
        while (it3.hasNext()) {
            arrayList3.add((String) it3.next());
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it4 = popupConfig.getTime_up_expand_text().iterator();
        while (it4.hasNext()) {
            arrayList4.add((String) it4.next());
        }
        TextInfo expanded_text_style = popupConfig.getExpanded_text_style();
        if (expanded_text_style != null) {
            in.swiggy.android.tejas.commons.transformers.g gVar = this.textInfoV2Transformer;
            textInfoV2Transform = gVar != null ? gVar.transform(expanded_text_style) : null;
        } else {
            textInfoV2Transform = null;
        }
        TextInfo collapse_text_style = popupConfig.getCollapse_text_style();
        if (collapse_text_style != null) {
            in.swiggy.android.tejas.commons.transformers.g gVar2 = this.textInfoV2Transformer;
            textInfoV2Transform2 = gVar2 != null ? gVar2.transform(collapse_text_style) : null;
        } else {
            textInfoV2Transform2 = null;
        }
        List<DynamicInfoV2> dynamic_info_v2 = popupConfig.getDynamic_info_v2();
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it5 = dynamic_info_v2.iterator();
        while (it5.hasNext()) {
            in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2 dynamicInfoV2 = (in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it5.next());
            if (dynamicInfoV2 != null) {
                arrayList5.add(dynamicInfoV2);
            }
        }
        String collapse_text = popupConfig.getCollapse_text();
        Long lValueOf = Long.valueOf(popupConfig.getAnimation_duration());
        String anchor_asset_id = popupConfig.getAnchor_asset_id();
        String bottom_strip_asset_id = popupConfig.getBottom_strip_asset_id();
        String slide_out_strip_asset_id = popupConfig.getSlide_out_strip_asset_id();
        String close_icon_id = popupConfig.getClose_icon_id();
        MediaCreativeType mediaCreativeType = (MediaCreativeType) this.creativeTypeTransformer.transform(popupConfig.getAnchor_asset_media_type());
        ArrayList arrayList6 = null;
        String timer_text_color = popupConfig.getTimer_text_color();
        String timer_text_shadow_color = popupConfig.getTimer_text_shadow_color();
        if (!arrayList5.isEmpty()) {
            arrayList6 = arrayList5;
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e(collapse_text, arrayList, arrayList2, arrayList3, arrayList4, lValueOf, anchor_asset_id, bottom_strip_asset_id, slide_out_strip_asset_id, close_icon_id, textInfoV2Transform, textInfoV2Transform2, mediaCreativeType, timer_text_color, timer_text_shadow_color, arrayList6);
    }
}
