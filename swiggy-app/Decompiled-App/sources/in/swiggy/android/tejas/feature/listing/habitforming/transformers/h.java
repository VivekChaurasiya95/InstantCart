package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import com.swiggy.presentation.food.v2.Callout;
import com.swiggy.presentation.food.v2.DiscoverMilestoneWidget;
import com.swiggy.presentation.food.v2.MileStoneEligibilityCriteria;
import com.swiggy.presentation.food.v2.Milestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationType;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.CriteriaUnlockNextMilestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestonesWidget;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.MilestonesWidgetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c animationTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c calloutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c criteriaUnlockNextMilestoneTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c milestoneTransformer;

    public h(g gVar, c cVar, b bVar, d dVar) {
        this.milestoneTransformer = gVar;
        this.calloutTransformer = cVar;
        this.animationTypeTransformer = bVar;
        this.criteriaUnlockNextMilestoneTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DiscoverMilestoneWidget discoverMilestoneWidget = (DiscoverMilestoneWidget) obj;
        discoverMilestoneWidget.getClass();
        if (!discoverMilestoneWidget.equals(new DiscoverMilestoneWidget(null, 0L, null, 0L, null, null, null, null, null, null, 1023, null))) {
            ArrayList arrayList = new ArrayList();
            List<Milestone> milestones = discoverMilestoneWidget.getMilestones();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = milestones.iterator();
            while (it.hasNext()) {
                DiscoverMilestone discoverMilestone = (DiscoverMilestone) this.milestoneTransformer.transform((Milestone) it.next());
                Boolean boolValueOf = discoverMilestone != null ? Boolean.valueOf(arrayList.add(discoverMilestone)) : null;
                if (boolValueOf != null) {
                    arrayList2.add(boolValueOf);
                }
            }
            in.swiggy.android.tejas.commons.transformers.c cVar = this.calloutTransformer;
            Callout callout = discoverMilestoneWidget.getCallout();
            if (callout == null) {
                callout = new Callout(null, null, null, null, null, 31, null);
            }
            in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout callout2 = (in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout) cVar.transform(callout);
            AnimationType animationType = (AnimationType) this.animationTypeTransformer.transform(discoverMilestoneWidget.getAnimation_type());
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.criteriaUnlockNextMilestoneTransformer;
            MileStoneEligibilityCriteria criteria_unlock_next_milestone = discoverMilestoneWidget.getCriteria_unlock_next_milestone();
            if (criteria_unlock_next_milestone == null) {
                criteria_unlock_next_milestone = new MileStoneEligibilityCriteria(0L, null, 3, null);
            }
            CriteriaUnlockNextMilestone criteriaUnlockNextMilestone = (CriteriaUnlockNextMilestone) cVar2.transform(criteria_unlock_next_milestone);
            if (callout2 != null && animationType != null && !arrayList.isEmpty() && arrayList.size() == discoverMilestoneWidget.getMilestones().size()) {
                return new in.swiggy.android.tejas.feature.listing.habitforming.models.a(new DiscoverMilestonesWidget(arrayList, discoverMilestoneWidget.getMilestones().size(), ((int) discoverMilestoneWidget.getCurrent_state_index()) - 1, callout2, criteriaUnlockNextMilestone, animationType, Intrinsics.e(discoverMilestoneWidget.getView_type(), DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_IM_HORIZONTAL.INSTANCE) ? MilestonesWidgetType.VIEW_TYPE_IM_HORIZONTAL : MilestonesWidgetType.VIEW_TYPE_HORIZONTAL), discoverMilestoneWidget.getWidget_id());
            }
        }
        return null;
    }
}
