package in.swiggy.android.compose.search.result;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f36886a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f36888d;

    public i(b0 b0Var, Map map, String str, in.swiggy.android.widget.compose.kit.h0 h0Var) {
        this.f36886a = b0Var;
        this.b = map;
        this.f36887c = str;
        this.f36888d = h0Var;
    }

    public final b0 a() {
        return this.f36886a;
    }

    public final Map b() {
        return this.b;
    }

    public final String c() {
        return this.f36887c;
    }

    public final in.swiggy.android.widget.compose.kit.h0 d() {
        return this.f36888d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return this.f36886a.equals(iVar.f36886a) && this.b.equals(iVar.b) && Intrinsics.e(this.f36887c, iVar.f36887c) && this.f36888d == iVar.f36888d;
        }
        return false;
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.b, this.f36886a.hashCode() * 31, 31);
        String str = this.f36887c;
        return this.f36888d.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PendingGuidedRollback(failedRequest=" + this.f36886a + ", previousGuidedFacets=" + this.b + ", previousSelectedFacetId=" + this.f36887c + ", primarySlot=" + this.f36888d + ")";
    }
}
