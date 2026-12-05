package in.swiggy.android.tejas.feature.floatingprogressbutton.model;

import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final BackgroundDetailsV2 completeProgress;
    private final BackgroundDetailsV2 incompleteProgress;

    public d(BackgroundDetailsV2 backgroundDetailsV2, BackgroundDetailsV2 backgroundDetailsV3) {
        this.incompleteProgress = backgroundDetailsV2;
        this.completeProgress = backgroundDetailsV3;
    }

    public final BackgroundDetailsV2 a() {
        return this.completeProgress;
    }

    public final BackgroundDetailsV2 b() {
        return this.incompleteProgress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.incompleteProgress, dVar.incompleteProgress) && Intrinsics.e(this.completeProgress, dVar.completeProgress);
    }

    public final int hashCode() {
        BackgroundDetailsV2 backgroundDetailsV2 = this.incompleteProgress;
        int iHashCode = (backgroundDetailsV2 == null ? 0 : backgroundDetailsV2.hashCode()) * 31;
        BackgroundDetailsV2 backgroundDetailsV3 = this.completeProgress;
        return iHashCode + (backgroundDetailsV3 != null ? backgroundDetailsV3.hashCode() : 0);
    }

    public final String toString() {
        return "IconBackgroundConfig(incompleteProgress=" + this.incompleteProgress + ", completeProgress=" + this.completeProgress + ")";
    }
}
