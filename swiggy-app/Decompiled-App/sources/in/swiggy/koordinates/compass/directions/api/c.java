package in.swiggy.koordinates.compass.directions.api;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f84894a;
    public final in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f84895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f84896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DirectionsDataOwner f84897e;

    public c(in.swiggy.koordinates.core.e eVar, in.swiggy.koordinates.core.e eVar2, List list, ArrayList arrayList, DirectionsDataOwner directionsDataOwner) {
        directionsDataOwner.getClass();
        this.f84894a = eVar;
        this.b = eVar2;
        this.f84895c = list;
        this.f84896d = arrayList;
        this.f84897e = directionsDataOwner;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f84894a.equals(cVar.f84894a) && this.b.equals(cVar.b) && this.f84895c.equals(cVar.f84895c) && this.f84896d.equals(cVar.f84896d) && this.f84897e == cVar.f84897e;
    }

    public final int hashCode() {
        return this.f84897e.hashCode() + androidx.activity.a.c(this.f84896d, l.d((this.b.hashCode() + (this.f84894a.hashCode() * 31)) * 31, 31, this.f84895c), 31);
    }

    public final String toString() {
        return "Success(origin=" + this.f84894a + ", destination=" + this.b + ", wayPoints=" + this.f84895c + ", polyLines=" + this.f84896d + ", apiSource=" + this.f84897e + ')';
    }
}
