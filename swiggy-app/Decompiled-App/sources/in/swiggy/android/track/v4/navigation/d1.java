package in.swiggy.android.track.v4.navigation;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class d1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66860a;

    public d1(ArrayList arrayList) {
        this.f66860a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && this.f66860a.equals(((d1) obj).f66860a);
    }

    public final int hashCode() {
        return this.f66860a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("UpdateLocalMapBound(mapBounds=", ")", this.f66860a);
    }
}
