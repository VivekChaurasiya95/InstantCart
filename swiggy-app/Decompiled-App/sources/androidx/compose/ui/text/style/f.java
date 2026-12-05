package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f8651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f8652d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8653a;

    static {
        a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        a(0.5f);
        b = 0.5f;
        a(-1.0f);
        f8651c = -1.0f;
        a(1.0f);
        f8652d = 1.0f;
    }

    public static void a(float f2) {
        if ((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO > f2 || f2 > 1.0f) && f2 != -1.0f) {
            androidx.compose.ui.text.internal.a.c("topRatio should be in [0..1] range or -1");
        }
    }

    public static String b(float f2) {
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f2 == b) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f2 == f8651c) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f2 == f8652d) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f2 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return Float.compare(this.f8653a, ((f) obj).f8653a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8653a);
    }

    public final String toString() {
        return b(this.f8653a);
    }
}
