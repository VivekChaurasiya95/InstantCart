package in.swiggy.android.compose.search.presearch;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36457a;

    public c(List list) {
        list.getClass();
        this.f36457a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f36457a, ((c) obj).f36457a);
    }

    public final int hashCode() {
        return this.f36457a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("Content(slots=", ")", this.f36457a);
    }
}
