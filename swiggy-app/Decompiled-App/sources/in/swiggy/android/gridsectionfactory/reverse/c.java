package in.swiggy.android.gridsectionfactory.reverse;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f51723a;

    public c(List list) {
        list.getClass();
        this.f51723a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f51723a, ((c) obj).f51723a);
    }

    public final int hashCode() {
        return this.f51723a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ReverseMapper(entries=", ")", this.f51723a);
    }
}
