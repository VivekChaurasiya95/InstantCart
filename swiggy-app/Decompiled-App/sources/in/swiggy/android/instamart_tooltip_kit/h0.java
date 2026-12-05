package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54358a;

    public h0(ToolTipTargetData toolTipTargetData) {
        this.f54358a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && this.f54358a.equals(((h0) obj).f54358a);
    }

    public final int hashCode() {
        return this.f54358a.hashCode();
    }

    public final String toString() {
        return "AddToolTip(toolTipTargetData=" + this.f54358a + ")";
    }
}
