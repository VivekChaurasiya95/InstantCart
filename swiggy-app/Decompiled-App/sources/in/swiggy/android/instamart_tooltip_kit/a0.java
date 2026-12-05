package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54316a;

    public a0(ToolTipTargetData toolTipTargetData) {
        this.f54316a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && this.f54316a.equals(((a0) obj).f54316a);
    }

    public final int hashCode() {
        return this.f54316a.hashCode();
    }

    public final String toString() {
        return "AddToolTip(toolTipTargetData=" + this.f54316a + ")";
    }
}
