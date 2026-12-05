package in.swiggy.koordinates.compass.directions.data;

import androidx.camera.camera2.internal.l;
import in.swiggy.koordinates.core.e;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84916a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f84917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f84918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84919e;

    public a(String str, e eVar, e eVar2, List list, String str2) {
        this.f84916a = str;
        this.b = eVar;
        this.f84917c = eVar2;
        this.f84918d = list;
        this.f84919e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f84916a.equals(aVar.f84916a) && this.b.equals(aVar.b) && this.f84917c.equals(aVar.f84917c) && this.f84918d.equals(aVar.f84918d) && this.f84919e.equals(aVar.f84919e);
    }

    public final int hashCode() {
        return this.f84919e.hashCode() + l.d((this.f84917c.hashCode() + ((this.b.hashCode() + (this.f84916a.hashCode() * 31)) * 31)) * 31, 31, this.f84918d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DirectionsRequest(key=");
        sb.append(this.f84916a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", destination=");
        sb.append(this.f84917c);
        sb.append(", waypoints=");
        sb.append(this.f84918d);
        sb.append(", requestTime=");
        return l.t(sb, this.f84919e, ')');
    }
}
