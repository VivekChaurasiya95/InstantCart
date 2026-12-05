package in.swiggy.android.compose.search.presearch;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36455a;

    public a(List list) {
        this.f36455a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f36455a.equals(((a) obj).f36455a);
    }

    public final int hashCode() {
        return this.f36455a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("PreSearchRecentWidgetRequest(recents=", ")", this.f36455a);
    }
}
