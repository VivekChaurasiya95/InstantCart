package in.swiggy.android.compose.search.result;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36898a;
    public final Map b;

    public k(String str, Map map) {
        str.getClass();
        this.f36898a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f36898a, kVar.f36898a) && this.b.equals(kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36898a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchResultCacheKey(tabId=" + this.f36898a + ", guidedFacets=" + this.b + ")";
    }
}
