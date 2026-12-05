package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.nudgeFramework.Nudge;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nudge f56069a;

    public i(Nudge nudge) {
        nudge.getClass();
        this.f56069a = nudge;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f56069a, ((i) obj).f56069a);
    }

    public final int hashCode() {
        return this.f56069a.hashCode();
    }

    public final String toString() {
        return "HandleSmartNudgeAction(nudge=" + this.f56069a + ")";
    }
}
