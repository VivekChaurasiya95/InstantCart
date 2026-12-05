package in.swiggy.android.instamart.discovery.landing;

import androidx.camera.camera2.internal.l;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.b f53945a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53947d;

    public d(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, HashMap map, String str, String str2) {
        str2.getClass();
        this.f53945a = bVar;
        this.b = map;
        this.f53946c = str;
        this.f53947d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f53945a == dVar.f53945a && this.b.equals(dVar.b) && Intrinsics.e(this.f53946c, dVar.f53946c) && Intrinsics.e(this.f53947d, dVar.f53947d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f53945a.hashCode() * 31)) * 31;
        String str = this.f53946c;
        return this.f53947d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstamartDiscoveryLandingFilterRequest(entity=");
        sb.append(this.f53945a);
        sb.append(", selectedFacets=");
        sb.append(this.b);
        sb.append(", sortAttribute=");
        return l.w(sb, this.f53946c, ", screenName=", this.f53947d, ")");
    }
}
