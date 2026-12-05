package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.listingkit.actions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54315a;

    public a(ToolTipTargetData toolTipTargetData) {
        this.f54315a = toolTipTargetData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f54315a.equals(((a) obj).f54315a);
    }

    public final int hashCode() {
        return this.f54315a.hashCode();
    }

    public final String toString() {
        return "AddTooltipTarget(tooltipTargetData=" + this.f54315a + ")";
    }
}
