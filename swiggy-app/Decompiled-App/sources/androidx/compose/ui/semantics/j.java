package androidx.compose.ui.semantics;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f8225c = new j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new kotlin.ranges.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8226a;
    public final kotlin.ranges.f b;

    public j(float f2, kotlin.ranges.f fVar) {
        this.f8226a = f2;
        this.b = fVar;
        if (Float.isNaN(f2)) {
            com.google.gson.internal.c.t("current must not be NaN");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f8226a == jVar.f8226a && this.b.equals(jVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + (Float.hashCode(this.f8226a) * 31)) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=" + this.f8226a + ", range=" + this.b + ", steps=0)";
    }
}
