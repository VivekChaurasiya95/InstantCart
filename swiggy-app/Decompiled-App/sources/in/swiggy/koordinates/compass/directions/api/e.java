package in.swiggy.koordinates.compass.directions.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84898a;
    public final List b;

    public e(String str, List list) {
        str.getClass();
        list.getClass();
        this.f84898a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f84898a, eVar.f84898a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84898a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PolylineMeta(id=");
        sb.append(this.f84898a);
        sb.append(", points=");
        return androidx.activity.a.p(sb, this.b, ')');
    }
}
