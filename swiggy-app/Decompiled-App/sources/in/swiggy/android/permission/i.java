package in.swiggy.android.permission;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f62170a;

    public i(List list) {
        this.f62170a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f62170a.equals(((i) obj).f62170a);
    }

    public final int hashCode() {
        return this.f62170a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ShowRationale(permissions=", ")", this.f62170a);
    }
}
