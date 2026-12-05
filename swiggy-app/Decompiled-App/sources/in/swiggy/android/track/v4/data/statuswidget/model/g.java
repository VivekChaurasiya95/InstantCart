package in.swiggy.android.track.v4.data.statuswidget.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66615a;

    public g(ArrayList arrayList) {
        this.f66615a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f66615a.equals(((g) obj).f66615a);
    }

    public final int hashCode() {
        return this.f66615a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("StatusChestOfDrawerCard(items=", ")", this.f66615a);
    }
}
