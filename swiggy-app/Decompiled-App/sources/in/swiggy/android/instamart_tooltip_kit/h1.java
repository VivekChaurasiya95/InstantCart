package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 extends k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54359a;

    public h1(ToolTipTargetData toolTipTargetData) {
        this.f54359a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h1) && this.f54359a.equals(((h1) obj).f54359a);
    }

    public final int hashCode() {
        return this.f54359a.hashCode();
    }

    public final String toString() {
        return "AddToolTip(toolTipTargetData=" + this.f54359a + ")";
    }
}
