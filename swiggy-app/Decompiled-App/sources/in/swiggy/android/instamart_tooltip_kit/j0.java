package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54363a;

    public j0(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f54363a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && Intrinsics.e(this.f54363a, ((j0) obj).f54363a);
    }

    public final int hashCode() {
        return this.f54363a.hashCode();
    }

    public final String toString() {
        return "ShowToolTip(toolTipTargetData=" + this.f54363a + ")";
    }
}
