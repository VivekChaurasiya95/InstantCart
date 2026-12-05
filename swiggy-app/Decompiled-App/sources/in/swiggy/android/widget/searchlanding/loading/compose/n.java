package in.swiggy.android.widget.searchlanding.loading.compose;

import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.RepeatMode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RepeatMode f78173a;
    public final List b;

    public n(RepeatMode repeatMode, List list) {
        repeatMode.getClass();
        list.getClass();
        this.f78173a = repeatMode;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(20.0f, 20.0f) == 0 && this.f78173a == nVar.f78173a && Float.compare(0.29803923f, 0.29803923f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(0.5f, 0.5f) == 0 && Intrinsics.e(this.b, nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + a1.c(0.5f, a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a1.c(1.0f, a1.c(0.29803923f, (this.f78173a.hashCode() + androidx.camera.camera2.internal.l.b(0, androidx.camera.camera2.internal.l.b(1000, Float.hashCode(20.0f) * 31, 31), 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "SearchLandingShimmerSpec(tiltDegrees=20.0, durationMillis=1000, repeatDelayMillis=0, repeatMode=" + this.f78173a + ", baseAlpha=0.29803923, highlightAlpha=1.0, intensity=0.0, dropOff=0.5, positions=" + this.b + ")";
    }
}
