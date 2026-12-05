package in.swiggy.android.mvvm.home;

import in.swiggy.android.tejas.oldapi.models.order.Order;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Order f57558a;

    public b0(Order order) {
        this.f57558a = order;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && this.f57558a.equals(((b0) obj).f57558a);
    }

    public final int hashCode() {
        return this.f57558a.hashCode();
    }

    public final String toString() {
        return "LaunchTrack(order=" + this.f57558a + ")";
    }
}
