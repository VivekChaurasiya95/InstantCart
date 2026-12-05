package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f3345a = b.f3342a;

    default float a(float f2, float f3, float f4) {
        f3345a.getClass();
        float f5 = f3 + f2;
        if ((f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f5 <= f4) || (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f5 > f4)) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f6 = f5 - f4;
        return Math.abs(f2) < Math.abs(f6) ? f2 : f6;
    }
}
