package in.swiggy.android.tejas.feature.header.transformer;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.AccountIcon;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.GlobalPmmWidget;
import com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.SurgeWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.header.model.AnimationSequence;
import in.swiggy.android.tejas.feature.header.model.SurgeVariant;
import in.swiggy.android.tejas.feature.header.model.b;
import in.swiggy.android.tejas.feature.header.model.d;
import in.swiggy.android.tejas.feature.header.model.e;
import in.swiggy.android.tejas.feature.header.model.g;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.f;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c dynamicInfoV2Transformer;

    @NotNull
    private final c periodicFrequencyCappingInfoTransformer;

    public a(k kVar, c cVar, f fVar) {
        cVar.getClass();
        this.dynamicInfoV2Transformer = kVar;
        this.ctaTransformer = cVar;
        this.periodicFrequencyCappingInfoTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        e eVar;
        AnimationSequence animationSequence;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        Iterator<T> it = homeConfigData.getPageConfig().getConfig_info().iterator();
        d dVar = null;
        g gVar = null;
        in.swiggy.android.tejas.feature.header.model.a aVar = null;
        while (it.hasNext()) {
            AnyMessage card = ((Card) it.next()).getCard();
            if (card != null) {
                ProtoAdapter<GlobalPmmWidget> protoAdapter = GlobalPmmWidget.ADAPTER;
                if (card.unpackOrNull(protoAdapter) != null) {
                    GlobalPmmWidget globalPmmWidget = (GlobalPmmWidget) card.unpack(protoAdapter);
                    String widget_id = globalPmmWidget.getWidget_id();
                    Cta action = globalPmmWidget.getAction();
                    CTA cta = action != null ? (CTA) this.ctaTransformer.transform(action) : null;
                    GlobalPmmWidget.StoryWidget story_widget = globalPmmWidget.getStory_widget();
                    if (story_widget != null) {
                        String lottie_url = story_widget.getLottie_url();
                        String background_image = story_widget.getBackground_image();
                        List<DynamicInfoV2> dynamic_info_v2 = story_widget.getDynamic_info_v2();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it2 = dynamic_info_v2.iterator();
                        while (it2.hasNext()) {
                            in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2 dynamicInfoV2 = (in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2) this.dynamicInfoV2Transformer.transform((DynamicInfoV2) it2.next());
                            if (dynamicInfoV2 != null) {
                                arrayList.add(dynamicInfoV2);
                            }
                        }
                        eVar = new e(lottie_url, background_image, arrayList);
                    } else {
                        eVar = null;
                    }
                    GlobalPmmWidget.ElongatedLogo elongated_logo_widget = globalPmmWidget.getElongated_logo_widget();
                    b bVar = elongated_logo_widget != null ? new b(elongated_logo_widget.getLogo_url(), elongated_logo_widget.getText()) : null;
                    PeriodicFrequencyCappingInfo periodic_frequency_capping = globalPmmWidget.getPeriodic_frequency_capping();
                    in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = periodic_frequency_capping != null ? (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo) this.periodicFrequencyCappingInfoTransformer.transform(periodic_frequency_capping) : null;
                    GlobalPmmWidget.AnimationSequence animation_sequence = globalPmmWidget.getAnimation_sequence();
                    if (Intrinsics.e(animation_sequence, GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_STORY_LOGO.INSTANCE)) {
                        animationSequence = AnimationSequence.STORY_LOGO;
                    } else if (Intrinsics.e(animation_sequence, GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_LOGO_ELONGATED.INSTANCE)) {
                        animationSequence = AnimationSequence.LOGO_ELONGATED;
                    } else if (Intrinsics.e(animation_sequence, GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED.INSTANCE)) {
                        animationSequence = AnimationSequence.STORY_LOGO_ELONGATED;
                    } else if (Intrinsics.e(animation_sequence, GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_STORY_LOGO_ELONGATED_LOGO.INSTANCE)) {
                        animationSequence = AnimationSequence.STORY_LOGO_ELONGATED_LOGO;
                    } else {
                        animationSequence = Intrinsics.e(animation_sequence, GlobalPmmWidget.AnimationSequence.ANIMATION_SEQUENCE_LOGO_ELONGATED_LOGO.INSTANCE) ? AnimationSequence.LOGO_ELONGATED_LOGO : AnimationSequence.INVALID;
                    }
                    dVar = new d(widget_id, cta, eVar, bVar, periodicFrequencyCappingInfo, animationSequence);
                }
                ProtoAdapter<SurgeWidget> protoAdapter2 = SurgeWidget.ADAPTER;
                if (card.unpackOrNull(protoAdapter2) != null) {
                    SurgeWidget surgeWidget = (SurgeWidget) card.unpack(protoAdapter2);
                    String icon_url = surgeWidget.getIcon_url();
                    String header_text = surgeWidget.getHeader_text();
                    String sub_text = surgeWidget.getSub_text();
                    String surge_type = surgeWidget.getSurge_type();
                    SurgeWidget.BackgroundLottie lottie = surgeWidget.getLottie();
                    gVar = new g(icon_url, header_text, sub_text, surge_type, lottie != null ? new in.swiggy.android.tejas.feature.header.model.f(lottie.getDark(), lottie.getLight()) : null, Intrinsics.e(surgeWidget.getVariant(), SurgeWidget.SurgeVariant.SURGE_VARIANT_DEFAULT.INSTANCE) ? SurgeVariant.DEFAULT : SurgeVariant.INVALID);
                }
                ProtoAdapter<AccountIcon> protoAdapter3 = AccountIcon.ADAPTER;
                if (card.unpackOrNull(protoAdapter3) != null) {
                    aVar = new in.swiggy.android.tejas.feature.header.model.a(((AccountIcon) card.unpack(protoAdapter3)).getIcon());
                }
            }
        }
        if (dVar == null && gVar == null && aVar == null) {
            return EmptyList.f87280a;
        }
        in.swiggy.android.tejas.feature.header.model.c cVar = new in.swiggy.android.tejas.feature.header.model.c(dVar, gVar, aVar);
        Map<String, Object> extraData = homeConfigData.getExtraData();
        Object obj2 = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            str = "null";
        }
        cVar.setRequestId(str);
        return z.c(cVar);
    }
}
