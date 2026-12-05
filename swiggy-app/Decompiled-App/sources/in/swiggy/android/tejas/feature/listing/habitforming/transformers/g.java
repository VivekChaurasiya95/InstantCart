package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import com.swiggy.presentation.food.v2.AnimationInfo;
import com.swiggy.presentation.food.v2.Callout;
import com.swiggy.presentation.food.v2.Milestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.MilestoneState;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c animationInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c calloutInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c milestoneStateTransformer;

    public g(f fVar, a aVar, c cVar) {
        this.milestoneStateTransformer = fVar;
        this.animationInfoTransformer = aVar;
        this.calloutInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Milestone milestone = (Milestone) obj;
        milestone.getClass();
        if (milestone.equals(new Milestone(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        MilestoneState milestoneState = (MilestoneState) this.milestoneStateTransformer.transform(milestone.getState());
        if (milestoneState == null) {
            milestoneState = MilestoneState.MILESTONE_STATE_INVALID;
        }
        MilestoneState milestoneState2 = milestoneState;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.animationInfoTransformer;
        AnimationInfo animation_info = milestone.getAnimation_info();
        if (animation_info == null) {
            animation_info = new AnimationInfo(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationInfo animationInfo = (in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationInfo) cVar.transform(animation_info);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.calloutInfoTransformer;
        Callout callout = milestone.getCallout();
        if (callout == null) {
            callout = new Callout(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout callout2 = (in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout) cVar2.transform(callout);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.calloutInfoTransformer;
        Callout additional_callout = milestone.getAdditional_callout();
        if (additional_callout == null) {
            additional_callout = new Callout(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout callout3 = (in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout) cVar3.transform(additional_callout);
        if (milestoneState2 == MilestoneState.MILESTONE_STATE_INVALID || animationInfo == null || callout2 == null) {
            return null;
        }
        int iHashCode = milestone.hashCode();
        Random.f87473a.getClass();
        return new DiscoverMilestone(milestoneState2, animationInfo, callout2, callout3, Random.b.b() + iHashCode);
    }
}
