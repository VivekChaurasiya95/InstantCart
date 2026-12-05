package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54354a;

    public g(ToolTipTargetData toolTipTargetData) {
        this.f54354a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f54354a.equals(((g) obj).f54354a);
    }

    public final int hashCode() {
        return this.f54354a.hashCode();
    }

    public final String toString() {
        return "AddToolTip(toolTipTargetData=" + this.f54354a + ")";
    }
}
