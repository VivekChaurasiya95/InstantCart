package in.swiggy.android.mvvm.home;

import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EdmPostableRating f57589a;

    public k0(EdmPostableRating edmPostableRating) {
        this.f57589a = edmPostableRating;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && Intrinsics.e(this.f57589a, ((k0) obj).f57589a);
    }

    public final int hashCode() {
        EdmPostableRating edmPostableRating = this.f57589a;
        if (edmPostableRating == null) {
            return 0;
        }
        return edmPostableRating.hashCode();
    }

    public final String toString() {
        return "PostEdmFeedbackDismiss(edmPostableRating=" + this.f57589a + ")";
    }
}
