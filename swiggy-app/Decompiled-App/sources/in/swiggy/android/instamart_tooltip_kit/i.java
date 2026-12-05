package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54360a;

    public i(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f54360a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f54360a, ((i) obj).f54360a);
    }

    public final int hashCode() {
        return this.f54360a.hashCode();
    }

    public final String toString() {
        return "ShowToolTip(toolTipTargetData=" + this.f54360a + ")";
    }
}
