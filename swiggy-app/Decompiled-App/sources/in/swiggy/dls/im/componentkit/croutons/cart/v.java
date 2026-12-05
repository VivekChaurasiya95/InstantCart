package in.swiggy.dls.im.componentkit.croutons.cart;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83591a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f83592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f83593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f83594e;

    public v(int i2, int i3, int i4, float f2, float f3) {
        this.f83591a = i2;
        this.b = f2;
        this.f83592c = f3;
        this.f83593d = i3;
        this.f83594e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f83591a == vVar.f83591a && Float.compare(this.b, vVar.b) == 0 && Float.compare(this.f83592c, vVar.f83592c) == 0 && this.f83593d == vVar.f83593d && this.f83594e == vVar.f83594e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f83594e) + androidx.camera.camera2.internal.l.b(this.f83593d, a1.c(this.f83592c, a1.c(this.b, Integer.hashCode(this.f83591a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressConfig(count=");
        sb.append(this.f83591a);
        sb.append(", activeBarWeight=");
        sb.append(this.b);
        sb.append(", inactiveBarWeight=");
        sb.append(this.f83592c);
        sb.append(", progressColor=");
        sb.append(this.f83593d);
        sb.append(", colorWithOpacity=");
        return androidx.camera.camera2.internal.l.r(sb, this.f83594e, ")");
    }
}
