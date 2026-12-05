package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 extends k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54364a;

    public j1(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f54364a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1) && Intrinsics.e(this.f54364a, ((j1) obj).f54364a);
    }

    public final int hashCode() {
        return this.f54364a.hashCode();
    }

    public final String toString() {
        return "ShowToolTip(toolTipTargetData=" + this.f54364a + ")";
    }
}
