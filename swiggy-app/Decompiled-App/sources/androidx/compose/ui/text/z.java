package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8709a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8714g;

    public z(a aVar, int i2, int i3, int i4, int i5, float f2, float f3) {
        this.f8709a = aVar;
        this.b = i2;
        this.f8710c = i3;
        this.f8711d = i4;
        this.f8712e = i5;
        this.f8713f = f2;
        this.f8714g = f3;
    }

    public final androidx.compose.ui.geometry.c a(androidx.compose.ui.geometry.c cVar) {
        return cVar.i((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(this.f8713f)) & 4294967295L));
    }

    public final long b(long j2, boolean z) {
        if (z) {
            long j3 = a1.b;
            if (a1.b(j2, j3)) {
                return j3;
            }
        }
        int i2 = a1.f8308c;
        int i3 = this.b;
        return com.facebook.appevents.j.e(((int) (j2 >> 32)) + i3, ((int) (j2 & 4294967295L)) + i3);
    }

    public final androidx.compose.ui.geometry.c c(androidx.compose.ui.geometry.c cVar) {
        float f2 = -this.f8713f;
        return cVar.i((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
    }

    public final int d(int i2) {
        int i3 = this.f8710c;
        int i4 = this.b;
        return kotlin.ranges.r.d(i2, i4, i3) - i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f8709a == zVar.f8709a && this.b == zVar.b && this.f8710c == zVar.f8710c && this.f8711d == zVar.f8711d && this.f8712e == zVar.f8712e && Float.compare(this.f8713f, zVar.f8713f) == 0 && Float.compare(this.f8714g, zVar.f8714g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8714g) + androidx.appcompat.widget.a1.c(this.f8713f, androidx.camera.camera2.internal.l.b(this.f8712e, androidx.camera.camera2.internal.l.b(this.f8711d, androidx.camera.camera2.internal.l.b(this.f8710c, androidx.camera.camera2.internal.l.b(this.b, this.f8709a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.f8709a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        sb.append(this.f8710c);
        sb.append(", startLineIndex=");
        sb.append(this.f8711d);
        sb.append(", endLineIndex=");
        sb.append(this.f8712e);
        sb.append(", top=");
        sb.append(this.f8713f);
        sb.append(", bottom=");
        return androidx.appcompat.widget.a1.k(sb, this.f8714g, ')');
    }
}
