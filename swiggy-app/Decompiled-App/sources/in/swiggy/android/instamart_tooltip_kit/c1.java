package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToolTipType f54325a;
    public final String b;

    public c1(ToolTipType toolTipType, String str) {
        toolTipType.getClass();
        str.getClass();
        this.f54325a = toolTipType;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f54325a == c1Var.f54325a && Intrinsics.e(this.b, c1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f54325a.hashCode() * 31);
    }

    public final String toString() {
        return "CandidateKey(toolTipType=" + this.f54325a + ", id=" + this.b + ")";
    }
}
