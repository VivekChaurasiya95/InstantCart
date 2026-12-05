package androidx.compose.ui;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f6912a;

    public d(float f2) {
        this.f6912a = f2;
    }

    @Override // androidx.compose.ui.c
    public final long a(long j2, long j3, LayoutDirection layoutDirection) {
        long j4 = (((long) (((int) (j3 >> 32)) - ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j3 & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
        float f2 = (1.0f + this.f6912a) * (((int) (j4 >> 32)) / 2.0f);
        return (((long) Math.round((((int) (j4 & 4294967295L)) / 2.0f) * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Math.round(f2)) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f6912a, ((d) obj).f6912a) == 0 && Float.compare(-1.0f, -1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f6912a) * 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f6912a, ", verticalBias=-1.0)", new StringBuilder("BiasAbsoluteAlignment(horizontalBias="));
    }
}
