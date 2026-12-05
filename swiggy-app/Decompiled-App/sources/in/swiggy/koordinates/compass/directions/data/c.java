package in.swiggy.koordinates.compass.directions.data;

import in.swiggy.koordinates.compass.directions.api.DirectionsDataOwner;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f84921a;
    public final DirectionsDataOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f84922c;

    public c(List list, DirectionsDataOwner directionsDataOwner, Map map) {
        list.getClass();
        directionsDataOwner.getClass();
        map.getClass();
        this.f84921a = list;
        this.b = directionsDataOwner;
        this.f84922c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f84921a, cVar.f84921a) && this.b == cVar.b && Intrinsics.e(this.f84922c, cVar.f84922c);
    }

    public final int hashCode() {
        return this.f84922c.hashCode() + ((this.b.hashCode() + (this.f84921a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Success(points=" + this.f84921a + ", dataSource=" + this.b + ", metaData=" + this.f84922c + ')';
    }
}
