package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import com.swiggy.presentation.food.v2.Callout;
import com.swiggy.presentation.food.v2.HabitMilestoneInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c calloutInfoTransformer;

    public e(c cVar) {
        this.calloutInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HabitMilestoneInfo habitMilestoneInfo = (HabitMilestoneInfo) obj;
        habitMilestoneInfo.getClass();
        if (Intrinsics.e(habitMilestoneInfo, new HabitMilestoneInfo(null, null, 3, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.calloutInfoTransformer;
        Callout callout = habitMilestoneInfo.getCallout();
        if (callout == null) {
            callout = new Callout(null, null, null, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.feature.listing.habitforming.models.HabitMilestoneInfo((in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout) cVar.transform(callout));
    }
}
