package androidx.compose.animation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.animation.core.b0 f2795a;

    public h0(androidx.compose.animation.core.b0 b0Var) {
        this.f2795a = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h0) {
            return Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0 && Intrinsics.e(this.f2795a, ((h0) obj).f2795a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2795a.hashCode() + (Float.hashCode(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.f2795a + ')';
    }
}
