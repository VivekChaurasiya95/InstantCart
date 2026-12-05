package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipTargetData f54328a;
    public final in.swiggy.android.listingkit.interfaces.t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f54329c;

    public d1(ToolTipTargetData toolTipTargetData, in.swiggy.android.listingkit.interfaces.t tVar, Function2 function2) {
        tVar.getClass();
        this.f54328a = toolTipTargetData;
        this.b = tVar;
        this.f54329c = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return this.f54328a.equals(d1Var.f54328a) && Intrinsics.e(this.b, d1Var.b) && this.f54329c.equals(d1Var.f54329c);
    }

    public final int hashCode() {
        return this.f54329c.hashCode() + ((this.b.hashCode() + (this.f54328a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TooltipCandidate(target=" + this.f54328a + ", callbacks=" + this.b + ", onReady=" + this.f54329c + ")";
    }
}
