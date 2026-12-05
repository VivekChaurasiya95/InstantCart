package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33704a;

    public l(List list) {
        this.f33704a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f33704a.equals(((l) obj).f33704a);
    }

    public final int hashCode() {
        return this.f33704a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("AllFailed(statuses=", ")", this.f33704a);
    }
}
