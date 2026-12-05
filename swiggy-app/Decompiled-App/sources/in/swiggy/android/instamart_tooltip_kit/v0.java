package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54456a;

    public v0(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f54456a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && Intrinsics.e(this.f54456a, ((v0) obj).f54456a);
    }

    public final int hashCode() {
        return this.f54456a.hashCode();
    }

    public final String toString() {
        return "ShowToolTip(toolTipTargetData=" + this.f54456a + ")";
    }
}
