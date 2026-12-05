package in.swiggy.koordinates.compass.directions.api;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f84891a;
    public final in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f84892c;

    public a(in.swiggy.koordinates.core.e eVar, in.swiggy.koordinates.core.e eVar2, List list) {
        this.f84891a = eVar;
        this.b = eVar2;
        this.f84892c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f84891a.equals(aVar.f84891a) && this.b.equals(aVar.b) && this.f84892c.equals(aVar.f84892c);
    }

    public final int hashCode() {
        return this.f84892c.hashCode() + ((this.b.hashCode() + (this.f84891a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DirectionsMetaRequest(origin=");
        sb.append(this.f84891a);
        sb.append(", destination=");
        sb.append(this.b);
        sb.append(", wayPoints=");
        return androidx.activity.a.p(sb, this.f84892c, ')');
    }
}
