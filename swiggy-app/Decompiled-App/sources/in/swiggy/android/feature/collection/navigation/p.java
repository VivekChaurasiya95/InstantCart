package in.swiggy.android.feature.collection.navigation;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f48116a;

    public p(List list) {
        this.f48116a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f48116a.equals(((p) obj).f48116a);
    }

    public final int hashCode() {
        return this.f48116a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("MakeHelpCall(phoneNos=", ")", this.f48116a);
    }
}
