package in.swiggy.android.searchresults;

import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f63951a;

    public b(HashMap map) {
        this.f63951a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f63951a.equals(((b) obj).f63951a);
    }

    public final int hashCode() {
        return this.f63951a.hashCode();
    }

    public final String toString() {
        return "DeselectedFacetRequest(deselectedFacetRequest=" + this.f63951a + ")";
    }
}
