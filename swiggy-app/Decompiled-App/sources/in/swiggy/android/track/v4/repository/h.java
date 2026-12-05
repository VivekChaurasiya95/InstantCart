package in.swiggy.android.track.v4.repository;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66971a;

    public h(List list) {
        list.getClass();
        this.f66971a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f66971a, ((h) obj).f66971a);
    }

    public final int hashCode() {
        return this.f66971a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("Widgets(results=", ")", this.f66971a);
    }
}
