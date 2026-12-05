package in.swiggy.android.widget.stackedDiscovery.animation;

import androidx.appcompat.widget.a1;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class i {
    public static float a(float f2, float f3, float f4) {
        return a1.a(f3, f2, f4, f2);
    }

    public static h b(float f2) {
        float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        return new h(a(20.0f, 18.0f, fC), d(1.0f, 2.0f, 1.0f, fC), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f);
    }

    public static h c(float f2, float f3) {
        float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        return new h(a(18.0f, 16.0f, fC), d(1.0f, 1.125f, 1.0f, fC), d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC), d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC), a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, fC), Math.max(a(48.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC), f3));
    }

    public static float d(float f2, float f3, float f4, float f5) {
        return f5 <= 0.5f ? a(f2, f3, f5 / 0.5f) : a(f3, f4, (f5 - 0.5f) / 0.5f);
    }
}
