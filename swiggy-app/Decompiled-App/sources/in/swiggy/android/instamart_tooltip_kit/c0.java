package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54324a;

    public c0(ToolTipTargetData toolTipTargetData) {
        toolTipTargetData.getClass();
        this.f54324a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && Intrinsics.e(this.f54324a, ((c0) obj).f54324a);
    }

    public final int hashCode() {
        return this.f54324a.hashCode();
    }

    public final String toString() {
        return "ShowToolTip(toolTipTargetData=" + this.f54324a + ")";
    }
}
