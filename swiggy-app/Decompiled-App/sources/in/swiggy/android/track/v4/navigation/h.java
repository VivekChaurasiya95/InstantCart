package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b f66869a;

    public h(in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar) {
        bVar.getClass();
        this.f66869a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f66869a, ((h) obj).f66869a);
    }

    public final int hashCode() {
        return this.f66869a.hashCode();
    }

    public final String toString() {
        return "AddFloatingWidget(floatyWidgetModel=" + this.f66869a + ")";
    }
}
