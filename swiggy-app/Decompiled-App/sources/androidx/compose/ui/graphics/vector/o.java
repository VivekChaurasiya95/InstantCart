package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7386f;

    public o(float f2, float f3, float f4, float f5) {
        super(2);
        this.f7383c = f2;
        this.f7384d = f3;
        this.f7385e = f4;
        this.f7386f = f5;
    }

    public final float a() {
        return this.f7383c;
    }

    public final float b() {
        return this.f7385e;
    }

    public final float c() {
        return this.f7384d;
    }

    public final float d() {
        return this.f7386f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f7383c, oVar.f7383c) == 0 && Float.compare(this.f7384d, oVar.f7384d) == 0 && Float.compare(this.f7385e, oVar.f7385e) == 0 && Float.compare(this.f7386f, oVar.f7386f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7386f) + androidx.appcompat.widget.a1.c(this.f7385e, androidx.appcompat.widget.a1.c(this.f7384d, Float.hashCode(this.f7383c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f7383c);
        sb.append(", y1=");
        sb.append(this.f7384d);
        sb.append(", x2=");
        sb.append(this.f7385e);
        sb.append(", y2=");
        return androidx.appcompat.widget.a1.k(sb, this.f7386f, ')');
    }
}
