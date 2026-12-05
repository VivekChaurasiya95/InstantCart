package in.swiggy.android.mndutils.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57220a;

    public l(ArrayList arrayList) {
        this.f57220a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f57220a.equals(((l) obj).f57220a);
    }

    public final int hashCode() {
        return this.f57220a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("TabConfig(tabs=", ")", this.f57220a);
    }
}
