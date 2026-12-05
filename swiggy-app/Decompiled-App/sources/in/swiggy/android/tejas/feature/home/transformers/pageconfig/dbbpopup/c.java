package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.Shimmer;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomBarPopupCardType;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c actionScrollToWidgetEnumTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c creativeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicInfoV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textLineTransformer;

    public c(i iVar, in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVar, g gVar, a aVar2, in.swiggy.android.tejas.commons.transformers.c cVar, k kVar) {
        cVar.getClass();
        this.textLineTransformer = iVar;
        this.ctaTransformer = aVar;
        this.creativeTransformer = gVar;
        this.actionScrollToWidgetEnumTransformer = aVar2;
        this.textInfoV2Transformer = cVar;
        this.dynamicInfoV2Transformer = kVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.MultiTypeCreative multiTypeCreative = (CPPopupWidget.MultiTypeCreative) obj;
        multiTypeCreative.getClass();
        String creative_id = multiTypeCreative.getCreative_id();
        String creative_id2 = multiTypeCreative.getCreative_id();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textLineTransformer;
        CPPopupWidget.RenderableInfo top_text = multiTypeCreative.getTop_text();
        if (top_text == null) {
            top_text = new CPPopupWidget.RenderableInfo(null, null, null, 7, null);
        }
        Object objTransform = cVar.transform(top_text);
        objTransform.getClass();
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) objTransform;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textLineTransformer;
        CPPopupWidget.RenderableInfo greeting_text = multiTypeCreative.getGreeting_text();
        if (greeting_text == null) {
            greeting_text = new CPPopupWidget.RenderableInfo(null, null, null, 7, null);
        }
        Object objTransform2 = cVar2.transform(greeting_text);
        objTransform2.getClass();
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) objTransform2;
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta action = multiTypeCreative.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        Object objTransform3 = cVar3.transform(action);
        objTransform3.getClass();
        CTAInfo cTAInfo = (CTAInfo) objTransform3;
        List<CPPopupWidget.RenderableInfo> renderable_info = multiTypeCreative.getRenderable_info();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = renderable_info.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar3 = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) this.textLineTransformer.transform((CPPopupWidget.RenderableInfo) it.next());
            if (gVar3 != null) {
                arrayList.add(gVar3);
            }
        }
        Object objTransform4 = this.creativeTransformer.transform(multiTypeCreative.getCreative_type());
        objTransform4.getClass();
        BottomBarPopupCardType bottomBarPopupCardType = (BottomBarPopupCardType) objTransform4;
        Object objTransform5 = this.actionScrollToWidgetEnumTransformer.transform(multiTypeCreative.getAction_scroll_to_widget());
        objTransform5.getClass();
        ActionScrollToWidgetType actionScrollToWidgetType = (ActionScrollToWidgetType) objTransform5;
        String background_image = multiTypeCreative.getBackground_image();
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.textInfoV2Transformer;
        TextInfo top_text_v2 = multiTypeCreative.getTop_text_v2();
        if (top_text_v2 == null) {
            top_text_v2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar4.transform(top_text_v2);
        Shimmer shimmer = multiTypeCreative.getShimmer();
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar = shimmer != null ? new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f(shimmer.getColor(), shimmer.getRepeat_count()) : null;
        Integer numValueOf = multiTypeCreative.getHeight() == 0 ? null : Integer.valueOf(multiTypeCreative.getHeight());
        Integer numValueOf2 = multiTypeCreative.getWidth() != 0 ? Integer.valueOf(multiTypeCreative.getWidth()) : null;
        List<DynamicInfoV2> dynamic_info_v2 = multiTypeCreative.getDynamic_info_v2();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = dynamic_info_v2.iterator();
        while (it2.hasNext()) {
            Iterator it3 = it2;
            String str = creative_id;
            in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2 dynamicInfoV2 = (in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it2.next());
            if (dynamicInfoV2 != null) {
                arrayList2.add(dynamicInfoV2);
            }
            it2 = it3;
            creative_id = str;
        }
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b(creative_id, creative_id2, gVar, gVar2, cTAInfo, arrayList, bottomBarPopupCardType, actionScrollToWidgetType, background_image, textInfoV2, fVar, numValueOf2, numValueOf, arrayList2);
    }
}
