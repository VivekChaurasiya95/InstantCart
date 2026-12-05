package in.swiggy.android.clusterwidget.datamodel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31170a;
    public final int b;

    public j(List list, int i2) {
        list.getClass();
        this.f31170a = list;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f31170a, jVar.f31170a) && this.b == jVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f31170a.hashCode() * 31);
    }

    public final String toString() {
        return "ContainerInfo(childLayoutsInfo=" + this.f31170a + ", layoutDirection=" + this.b + ")";
    }
}
