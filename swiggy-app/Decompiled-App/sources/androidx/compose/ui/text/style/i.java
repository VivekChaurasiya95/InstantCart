package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f8656d = new i(f.f8651c, 17, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8657a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8658c;

    public i(float f2, int i2, int i3) {
        this.f8657a = f2;
        this.b = i2;
        this.f8658c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        float f2 = iVar.f8657a;
        float f3 = f.b;
        return Float.compare(this.f8657a, f2) == 0 && this.b == iVar.b && this.f8658c == iVar.f8658c;
    }

    public final int hashCode() {
        float f2 = f.b;
        return Integer.hashCode(this.f8658c) + androidx.camera.camera2.internal.l.b(this.b, Float.hashCode(this.f8657a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        sb.append((Object) f.b(this.f8657a));
        sb.append(", trim=");
        String str2 = "Invalid";
        int i2 = this.b;
        if (i2 == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i2 == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i2 == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else {
            str = i2 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(",mode=");
        int i3 = this.f8658c;
        if (i3 == 0) {
            str2 = "LineHeightStyle.Mode.Fixed";
        } else if (i3 == 1) {
            str2 = "LineHeightStyle.Mode.Minimum";
        } else if (i3 == 2) {
            str2 = "LineHeightStyle.Mode.Tight";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
