package in.swiggy.dls.im.componentkit.items;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83985a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f83987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f83988e;

    public s(List list, String str, String str2, in.swiggy.android.dls.imageloading.g gVar, String str3) {
        list.getClass();
        str.getClass();
        gVar.getClass();
        this.f83985a = list;
        this.b = str;
        this.f83986c = str2;
        this.f83987d = gVar;
        this.f83988e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f83985a, sVar.f83985a) && Intrinsics.e(this.b, sVar.b) && this.f83986c.equals(sVar.f83986c) && Intrinsics.e(this.f83987d, sVar.f83987d) && Intrinsics.e(this.f83988e, sVar.f83988e);
    }

    public final int hashCode() {
        int iHashCode = (this.f83987d.hashCode() + defpackage.w.b(defpackage.w.b(this.f83985a.hashCode() * 31, 31, this.b), 31, this.f83986c)) * 31;
        String str = this.f83988e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("HealthTag(labels=", ", textColor=", this.b, this.f83985a, ", iconUrl=");
        sbK.append(this.f83986c);
        sbK.append(", imageLoader=");
        sbK.append(this.f83987d);
        sbK.append(", backgroundColor=");
        return androidx.camera.camera2.internal.l.v(sbK, this.f83988e, ")");
    }
}
