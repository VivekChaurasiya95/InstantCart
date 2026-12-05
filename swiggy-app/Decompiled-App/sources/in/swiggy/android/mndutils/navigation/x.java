package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57419a;

    public x(ArrayList arrayList) {
        this.f57419a = arrayList;
    }

    public final List a() {
        return this.f57419a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f57419a.equals(((x) obj).f57419a);
    }

    public final int hashCode() {
        return this.f57419a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("FetchThemedClusterAssets(data=", ")", this.f57419a);
    }
}
