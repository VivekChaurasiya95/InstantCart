package in.swiggy.android.compose.screen.host;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.b f35534a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f35539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f35540h;

    public s(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, HashMap map, String str, String str2, String str3, String str4, String str5, Map map2) {
        bVar.getClass();
        str2.getClass();
        this.f35534a = bVar;
        this.b = map;
        this.f35535c = str;
        this.f35536d = str2;
        this.f35537e = str3;
        this.f35538f = str4;
        this.f35539g = str5;
        this.f35540h = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f35534a, sVar.f35534a) && this.b.equals(sVar.b) && Intrinsics.e(this.f35535c, sVar.f35535c) && Intrinsics.e(this.f35536d, sVar.f35536d) && Intrinsics.e(this.f35537e, sVar.f35537e) && Intrinsics.e(this.f35538f, sVar.f35538f) && Intrinsics.e(this.f35539g, sVar.f35539g) && Intrinsics.e(this.f35540h, sVar.f35540h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f35534a.hashCode() * 31)) * 31;
        String str = this.f35535c;
        int iB = defpackage.w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f35536d);
        String str2 = this.f35537e;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35538f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f35539g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map map = this.f35540h;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectionDiscoveryFacetPopupRequest(entity=");
        sb.append(this.f35534a);
        sb.append(", selectedFacets=");
        sb.append(this.b);
        sb.append(", sortAttribute=");
        androidx.compose.ui.unit.a.z(sb, this.f35535c, ", screenName=", this.f35536d, ", collectionId=");
        androidx.compose.ui.unit.a.z(sb, this.f35537e, ", collectionTags=", this.f35538f, ", theme=");
        sb.append(this.f35539g);
        sb.append(", analyticsExtraData=");
        sb.append(this.f35540h);
        sb.append(")");
        return sb.toString();
    }
}
