package androidx.compose.ui.graphics.vector;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7422f;

    public w(float f2, float f3, float f4, float f5) {
        super(2);
        this.f7419c = f2;
        this.f7420d = f3;
        this.f7421e = f4;
        this.f7422f = f5;
    }

    public final float a() {
        return this.f7419c;
    }

    public final float b() {
        return this.f7421e;
    }

    public final float c() {
        return this.f7420d;
    }

    public final float d() {
        return this.f7422f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f7419c, wVar.f7419c) == 0 && Float.compare(this.f7420d, wVar.f7420d) == 0 && Float.compare(this.f7421e, wVar.f7421e) == 0 && Float.compare(this.f7422f, wVar.f7422f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7422f) + androidx.appcompat.widget.a1.c(this.f7421e, androidx.appcompat.widget.a1.c(this.f7420d, Float.hashCode(this.f7419c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f7419c);
        sb.append(", dy1=");
        sb.append(this.f7420d);
        sb.append(", dx2=");
        sb.append(this.f7421e);
        sb.append(", dy2=");
        return androidx.appcompat.widget.a1.k(sb, this.f7422f, ')');
    }
}
