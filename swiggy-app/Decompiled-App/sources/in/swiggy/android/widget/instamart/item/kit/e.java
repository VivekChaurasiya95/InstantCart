package in.swiggy.android.widget.instamart.item.kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f74371a;

    public e(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f74371a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f74371a, ((e) obj).f74371a);
    }

    public final int hashCode() {
        return this.f74371a.hashCode();
    }

    public final String toString() {
        return "ShowIMTooltip(tooltipData=" + this.f74371a + ")";
    }
}
