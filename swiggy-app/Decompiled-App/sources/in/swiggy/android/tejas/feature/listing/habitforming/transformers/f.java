package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import androidx.work.impl.model.p;
import com.swiggy.presentation.food.v2.Milestone;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.MilestoneState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Milestone.MilestoneState milestoneState = (Milestone.MilestoneState) obj;
        milestoneState.getClass();
        if (Intrinsics.e(milestoneState, Milestone.MilestoneState.MILESTONE_STATE_INVALID.INSTANCE)) {
            return MilestoneState.MILESTONE_STATE_INVALID;
        }
        if (Intrinsics.e(milestoneState, Milestone.MilestoneState.MILESTONE_STATE_LOCKED.INSTANCE)) {
            return MilestoneState.MILESTONE_STATE_LOCKED;
        }
        if (Intrinsics.e(milestoneState, Milestone.MilestoneState.MILESTONE_STATE_UNLOCKED.INSTANCE)) {
            return MilestoneState.MILESTONE_STATE_UNLOCKED;
        }
        if (Intrinsics.e(milestoneState, Milestone.MilestoneState.MILESTONE_STATE_INTERMEDIATE.INSTANCE)) {
            return MilestoneState.MILESTONE_STATE_INTERMEDIATE;
        }
        if (Intrinsics.e(milestoneState, Milestone.MilestoneState.MILESTONE_STATE_USED.INSTANCE)) {
            return MilestoneState.MILESTONE_STATE_USED;
        }
        if (Intrinsics.e(milestoneState, Milestone.MilestoneState.MILESTONE_STATE_EXPIRED.INSTANCE)) {
            return MilestoneState.MILESTONE_STATE_EXPIRED;
        }
        if (milestoneState instanceof Milestone.MilestoneState.Unrecognized) {
            return MilestoneState.MILESTONE_STATE_INVALID;
        }
        p.j();
        return null;
    }
}
