package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorBehaviourType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69974a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f69975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScrollAnchorBehaviourType f69976d;

    public v0(String str, String str2, Integer num, ScrollAnchorBehaviourType scrollAnchorBehaviourType) {
        this.f69974a = str;
        this.b = str2;
        this.f69975c = num;
        this.f69976d = scrollAnchorBehaviourType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.e(this.f69974a, v0Var.f69974a) && this.b.equals(v0Var.b) && Intrinsics.e(this.f69975c, v0Var.f69975c) && this.f69976d == v0Var.f69976d;
    }

    public final int hashCode() {
        String str = this.f69974a;
        int iB = defpackage.w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        Integer num = this.f69975c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        ScrollAnchorBehaviourType scrollAnchorBehaviourType = this.f69976d;
        return iHashCode + (scrollAnchorBehaviourType != null ? scrollAnchorBehaviourType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SlotScrollAnchor(anchorId=", this.f69974a, ", anchorName=", this.b, ", anchorItemCount=");
        sbW.append(this.f69975c);
        sbW.append(", behaviourType=");
        sbW.append(this.f69976d);
        sbW.append(")");
        return sbW.toString();
    }
}
