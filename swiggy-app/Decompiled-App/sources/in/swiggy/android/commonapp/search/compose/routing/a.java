package in.swiggy.android.commonapp.search.compose.routing;

import defpackage.w;
import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.compose.screen.host.ih;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31731a;
    public final SearchResultDeeplinkData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31732c;

    static {
        ih ihVar = SearchResultDeeplinkData.Companion;
    }

    public a(String str, SearchResultDeeplinkData searchResultDeeplinkData, boolean z) {
        this.f31731a = str;
        this.b = searchResultDeeplinkData;
        this.f31732c = z;
    }

    public final SearchResultDeeplinkData a() {
        return this.b;
    }

    public final String b() {
        return this.f31731a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f31731a.equals(aVar.f31731a) && this.b.equals(aVar.b) && this.f31732c == aVar.f31732c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31732c) + ((this.b.hashCode() + (this.f31731a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedSearchResultDeeplink(query=");
        sb.append(this.f31731a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", hasExplicitFoodMarketplace=");
        return w.q(sb, this.f31732c, ")");
    }
}
