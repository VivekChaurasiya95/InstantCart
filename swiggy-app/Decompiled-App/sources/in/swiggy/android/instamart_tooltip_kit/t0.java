package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54433a;

    public t0(ToolTipTargetData toolTipTargetData) {
        this.f54433a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t0) && this.f54433a.equals(((t0) obj).f54433a);
    }

    public final int hashCode() {
        return this.f54433a.hashCode();
    }

    public final String toString() {
        return "AddToolTip(toolTipTargetData=" + this.f54433a + ")";
    }
}
