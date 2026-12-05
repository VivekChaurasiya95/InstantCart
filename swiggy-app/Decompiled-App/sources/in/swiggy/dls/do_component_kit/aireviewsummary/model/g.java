package in.swiggy.dls.do_component_kit.aireviewsummary.model;

import androidx.camera.camera2.internal.l;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82349a;

    public g(List list) {
        this.f82349a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f82349a.equals(((g) obj).f82349a);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + l.b(3, this.f82349a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.k("StackedImagesDataModel(imageIds=", ", maxVisibleImages=3, showCount=true)", this.f82349a);
    }
}
