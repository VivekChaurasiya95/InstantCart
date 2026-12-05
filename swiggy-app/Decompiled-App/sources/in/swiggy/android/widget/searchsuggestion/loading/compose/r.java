package in.swiggy.android.widget.searchsuggestion.loading.compose;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f78263a;

    public r(List list) {
        list.getClass();
        this.f78263a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return Float.compare(20.0f, 20.0f) == 0 && Float.compare(0.29803923f, 0.29803923f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Intrinsics.e(this.f78263a, ((r) obj).f78263a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f78263a.hashCode() + a1.c(1.0f, a1.c(0.29803923f, androidx.camera.camera2.internal.l.b(1000, Float.hashCode(20.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.k("SearchSuggestionShimmerSpec(tiltDegrees=20.0, durationMillis=1000, baseAlpha=0.29803923, highlightAlpha=1.0, positions=", ")", this.f78263a);
    }
}
