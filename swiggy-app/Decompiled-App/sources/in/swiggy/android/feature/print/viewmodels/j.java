package in.swiggy.android.feature.print.viewmodels;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f49812a;

    public j(List list) {
        list.getClass();
        this.f49812a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.f49812a, ((j) obj).f49812a);
    }

    public final int hashCode() {
        return this.f49812a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("MultipleOptions(options=", ")", this.f49812a);
    }
}
