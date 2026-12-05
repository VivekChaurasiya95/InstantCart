package in.swiggy.android.mndutils.interfaces;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f57135a;

    public d(List list) {
        list.getClass();
        this.f57135a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f57135a, ((d) obj).f57135a);
    }

    public final int hashCode() {
        return this.f57135a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("LaunchMenuGallery(menuImages=", ")", this.f57135a);
    }
}
