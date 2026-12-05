package androidx.camera.core.processing.util;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1824a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1826d;

    public a(String str, String str2, String str3, String str4) {
        this.f1824a = str;
        this.b = str2;
        this.f1825c = str3;
        this.f1826d = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1824a.equals(aVar.f1824a) && this.b.equals(aVar.b) && this.f1825c.equals(aVar.f1825c) && this.f1826d.equals(aVar.f1826d);
    }

    public final int hashCode() {
        return this.f1826d.hashCode() ^ ((((((this.f1824a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f1825c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicDeviceInfo{glVersion=");
        sb.append(this.f1824a);
        sb.append(", eglVersion=");
        sb.append(this.b);
        sb.append(", glExtensions=");
        sb.append(this.f1825c);
        sb.append(", eglExtensions=");
        return l.v(sb, this.f1826d, "}");
    }
}
