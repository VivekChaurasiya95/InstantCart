package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.data.mapwidget.model.c f66857a;

    public c1(in.swiggy.android.track.v4.data.mapwidget.model.c cVar) {
        cVar.getClass();
        this.f66857a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c1) && Intrinsics.e(this.f66857a, ((c1) obj).f66857a);
    }

    public final int hashCode() {
        return this.f66857a.hashCode();
    }

    public final String toString() {
        return "ShowRiderPolyline(mapWidgetData=" + this.f66857a + ")";
    }
}
