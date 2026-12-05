package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f57363a;

    public q3(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f57363a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q3) && Intrinsics.e(this.f57363a, ((q3) obj).f57363a);
    }

    public final int hashCode() {
        return this.f57363a.hashCode();
    }

    public final String toString() {
        return "ShowInstamartLabelTooltip(tooltipData=" + this.f57363a + ")";
    }
}
