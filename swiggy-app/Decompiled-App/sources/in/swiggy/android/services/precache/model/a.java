package in.swiggy.android.services.precache.model;

import com.appsflyer.internal.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f64430a;

    public a(ArrayList arrayList) {
        this.f64430a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f64430a.equals(((a) obj).f64430a);
    }

    public final int hashCode() {
        return this.f64430a.hashCode();
    }

    public final String toString() {
        return k.i("AssetPreCacheJob(requests=", ")", this.f64430a);
    }
}
