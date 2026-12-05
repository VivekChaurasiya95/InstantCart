package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54470a;

    public y0(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f54470a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y0) && Intrinsics.e(this.f54470a, ((y0) obj).f54470a);
    }

    public final int hashCode() {
        return this.f54470a.hashCode();
    }

    public final String toString() {
        return "ShowToolTip(tooltipTargetData=" + this.f54470a + ")";
    }
}
