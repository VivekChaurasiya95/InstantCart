package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.CtaBehaviour;
import com.swiggy.gandalf.widgets.v2.CtaBehaviourMeta;
import com.swiggy.gandalf.widgets.v2.Plan;
import com.swiggy.gandalf.widgets.v2.SuperPlanWidget;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.restaurant.model.CtaBehaviourType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c planWidgetTransformer;

    public k(o oVar) {
        this.planWidgetTransformer = oVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SuperPlanWidget superPlanWidget = (SuperPlanWidget) obj;
        superPlanWidget.getClass();
        if (superPlanWidget.equals(new SuperPlanWidget(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 2097151, null)) || superPlanWidget.getPlans().isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = superPlanWidget.getPlans().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.superV2.collection.g gVar = (in.swiggy.android.tejas.superV2.collection.g) this.planWidgetTransformer.transform((Plan) it.next());
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.planWidgetTransformer;
        Plan trial_plan = superPlanWidget.getTrial_plan();
        if (trial_plan == null) {
            trial_plan = new Plan(0, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, 1048575, null);
        }
        in.swiggy.android.tejas.superV2.collection.g gVar2 = (in.swiggy.android.tejas.superV2.collection.g) cVar.transform(trial_plan);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = superPlanWidget.getPlans_v2().iterator();
        while (it2.hasNext()) {
            in.swiggy.android.tejas.superV2.collection.g gVar3 = (in.swiggy.android.tejas.superV2.collection.g) this.planWidgetTransformer.transform((Plan) it2.next());
            if (gVar3 != null) {
                arrayList2.add(gVar3);
            }
        }
        String cta_title = superPlanWidget.getCta_title();
        String cta_subtitle = superPlanWidget.getCta_subtitle();
        String offer_callout = superPlanWidget.getOffer_callout();
        String secondary_offer_callout = superPlanWidget.getSecondary_offer_callout();
        String plans_title = superPlanWidget.getPlans_title();
        String city_id = superPlanWidget.getCity_id();
        Cta cta = superPlanWidget.getCta();
        String link = cta != null ? cta.getLink() : null;
        String str = link == null ? "" : link;
        Cta cta2 = superPlanWidget.getCta();
        String type = cta2 != null ? cta2.getType() : null;
        String str2 = type == null ? "" : type;
        Cta cta3 = superPlanWidget.getCta();
        String text = cta3 != null ? cta3.getText() : null;
        CTA cta4 = new CTA(str, text == null ? "" : text, str2, null, null, null, null, null, null, null, null, null, 4088, null);
        boolean z = (superPlanWidget.getTrial_plan() == null || Intrinsics.e(superPlanWidget.getTrial_plan(), new Plan(0, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, 1048575, null))) ? false : true;
        String offer_callout_text_color = superPlanWidget.getOffer_callout_text_color();
        String secondary_offer_callout_text_color = superPlanWidget.getSecondary_offer_callout_text_color();
        String cta_title_half_card = superPlanWidget.getCta_title_half_card();
        CtaBehaviour behaviour = superPlanWidget.getBehaviour();
        CtaBehaviourType ctaBehaviourType = (!Intrinsics.e(behaviour, CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE) && Intrinsics.e(behaviour, CtaBehaviour.CTA_BEHAVIOUR_ON_SCROLL.INSTANCE)) ? CtaBehaviourType.CTA_BEHAVIOUR_ON_SCROLL : CtaBehaviourType.CTA_BEHAVIOUR_INVALID;
        CtaBehaviourType ctaBehaviourType2 = ctaBehaviourType;
        CtaBehaviourMeta cta_behaviour_meta = superPlanWidget.getCta_behaviour_meta();
        return new in.swiggy.android.tejas.feature.restaurant.model.p(new in.swiggy.android.tejas.feature.restaurant.model.o(cta_title, cta_subtitle, offer_callout, secondary_offer_callout, plans_title, city_id, arrayList, arrayList2, gVar2, z, cta_title_half_card, offer_callout_text_color, secondary_offer_callout_text_color, ctaBehaviourType2, cta_behaviour_meta != null ? Integer.valueOf(cta_behaviour_meta.getVisibility_onscroll_percent()) : null, cta4));
    }
}
