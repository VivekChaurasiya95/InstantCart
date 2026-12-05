package in.swiggy.klytics.model.input;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.klytics.model.common.i;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84623a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f84625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f84626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84628g;

    public b(int i2, String str, boolean z, i iVar, boolean z2, String str2, String str3) {
        this.f84623a = i2;
        this.b = str;
        this.f84624c = z;
        this.f84625d = iVar;
        this.f84626e = z2;
        this.f84627f = str2;
        this.f84628g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f84623a == bVar.f84623a && this.b.equals(bVar.b) && this.f84624c == bVar.f84624c && this.f84625d.equals(bVar.f84625d) && this.f84626e == bVar.f84626e && this.f84627f.equals(bVar.f84627f) && this.f84628g.equals(bVar.f84628g);
    }

    public final int hashCode() {
        return this.f84628g.hashCode() + w.b(w.c((this.f84625d.hashCode() + w.c(w.b(Integer.hashCode(this.f84623a) * 29791, 31, this.b), 31, this.f84624c)) * 31, 31, this.f84626e), 31, this.f84627f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StaticData(osVersion=, appVersion=, appVersionCode=");
        sb.append(this.f84623a);
        sb.append(", device=, deviceIdentifier=, platform=");
        sb.append(this.b);
        sb.append(", isTestData=");
        sb.append(this.f84624c);
        sb.append(", deviceDetails=");
        sb.append(this.f84625d);
        sb.append(", isNonConfigEnabled=");
        sb.append(this.f84626e);
        sb.append(", category=");
        sb.append(this.f84627f);
        sb.append(", applicationName=");
        return l.t(sb, this.f84628g, ')');
    }
}
