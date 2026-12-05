package in.swiggy.android.track.v4.data.mapwidget.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f66487a;
    public final List b;

    public b(e eVar, List list) {
        list.getClass();
        this.f66487a = eVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f66487a, bVar.f66487a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        e eVar = this.f66487a;
        return this.b.hashCode() + ((eVar == null ? 0 : eVar.hashCode()) * 31);
    }

    public final String toString() {
        return "MapOverlayData(title=" + this.f66487a + ", callouts=" + this.b + ")";
    }
}
