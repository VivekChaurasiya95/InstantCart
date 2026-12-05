package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f1944c = new w(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f1945d = new w(1, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f1946e = new w(3, 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f1947f = new w(4, 10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w f1948g = new w(5, 10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w f1949h = new w(6, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final w f1950i = new w(6, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1951a;
    public final int b;

    public w(int i2, int i3) {
        this.f1951a = i2;
        this.b = i3;
    }

    public final boolean a() {
        return b() && this.f1951a != 1 && this.b == 10;
    }

    public final boolean b() {
        int i2 = this.f1951a;
        return (i2 == 0 || i2 == 2 || this.b == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f1951a == wVar.f1951a && this.b == wVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.f1951a ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DynamicRange@");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("{encoding=");
        switch (this.f1951a) {
            case 0:
                str = "UNSPECIFIED";
                break;
            case 1:
                str = "SDR";
                break;
            case 2:
                str = "HDR_UNSPECIFIED";
                break;
            case 3:
                str = "HLG";
                break;
            case 4:
                str = "HDR10";
                break;
            case 5:
                str = "HDR10_PLUS";
                break;
            case 6:
                str = "DOLBY_VISION";
                break;
            default:
                str = "<Unknown>";
                break;
        }
        sb.append(str);
        sb.append(", bitDepth=");
        return androidx.camera.camera2.internal.l.r(sb, this.b, "}");
    }
}
