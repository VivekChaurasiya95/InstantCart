package in.swiggy.android.blpathways.tutorial;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30648a = in.swiggy.android.blpathways.i.ic_arrow_down;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f30648a == ((j) obj).f30648a && Float.compare(16.0f, 16.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(16.0f) + (Integer.hashCode(this.f30648a) * 31);
    }

    public final String toString() {
        return l.j(this.f30648a, "TutorialMarkerData(drawableRes=", ", marginBottomDp=16.0)");
    }
}
