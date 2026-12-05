package in.swiggy.android.track.v4.data.fyiscrollablebanner.model;

import com.appsflyer.internal.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66473a;

    public a(ArrayList arrayList) {
        this.f66473a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f66473a.equals(((a) obj).f66473a);
    }

    public final int hashCode() {
        return this.f66473a.hashCode();
    }

    public final String toString() {
        return k.i("FyiScrollableBannerData(banners=", ")", this.f66473a);
    }
}
