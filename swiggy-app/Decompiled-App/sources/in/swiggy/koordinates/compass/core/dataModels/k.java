package in.swiggy.koordinates.compass.core.dataModels;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84865a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84867d;

    public k(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.u(str2, str3, str4);
        this.f84865a = str;
        this.b = str2;
        this.f84866c = str3;
        this.f84867d = str4;
    }

    public final String a() {
        return this.f84867d;
    }

    public final String b() {
        return this.f84866c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f84865a.equals(kVar.f84865a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f84866c, kVar.f84866c) && Intrinsics.e(this.f84867d, kVar.f84867d);
    }

    public final int hashCode() {
        return this.f84867d.hashCode() + w.b(w.b(this.f84865a.hashCode() * 31, 31, this.b), 31, this.f84866c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationInfo(shortName=");
        sb.append(this.f84865a);
        sb.append(", longName=");
        sb.append(this.b);
        sb.append(", city=");
        sb.append(this.f84866c);
        sb.append(", area=");
        return androidx.camera.camera2.internal.l.t(sb, this.f84867d, ')');
    }
}
