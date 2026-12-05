package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7417f;

    public v(float f2, float f3, float f4, float f5) {
        super(1);
        this.f7414c = f2;
        this.f7415d = f3;
        this.f7416e = f4;
        this.f7417f = f5;
    }

    public final float a() {
        return this.f7414c;
    }

    public final float b() {
        return this.f7416e;
    }

    public final float c() {
        return this.f7415d;
    }

    public final float d() {
        return this.f7417f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f7414c, vVar.f7414c) == 0 && Float.compare(this.f7415d, vVar.f7415d) == 0 && Float.compare(this.f7416e, vVar.f7416e) == 0 && Float.compare(this.f7417f, vVar.f7417f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7417f) + androidx.appcompat.widget.a1.c(this.f7416e, androidx.appcompat.widget.a1.c(this.f7415d, Float.hashCode(this.f7414c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.f7414c);
        sb.append(", dy1=");
        sb.append(this.f7415d);
        sb.append(", dx2=");
        sb.append(this.f7416e);
        sb.append(", dy2=");
        return androidx.appcompat.widget.a1.k(sb, this.f7417f, ')');
    }
}
