package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f81293a;

    public a(ArrayList arrayList) {
        this.f81293a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f81293a.equals(((a) obj).f81293a);
    }

    public final int hashCode() {
        return this.f81293a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("ChestOfDrawerConfig(items=", ")", this.f81293a);
    }
}
