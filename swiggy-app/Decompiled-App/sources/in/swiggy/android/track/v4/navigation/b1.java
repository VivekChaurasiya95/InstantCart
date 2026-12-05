package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.data.mapwidget.model.c f66854a;

    public b1(in.swiggy.android.track.v4.data.mapwidget.model.c cVar) {
        cVar.getClass();
        this.f66854a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && Intrinsics.e(this.f66854a, ((b1) obj).f66854a);
    }

    public final int hashCode() {
        return this.f66854a.hashCode();
    }

    public final String toString() {
        return "ShowMarkers(mapWidgetData=" + this.f66854a + ")";
    }
}
