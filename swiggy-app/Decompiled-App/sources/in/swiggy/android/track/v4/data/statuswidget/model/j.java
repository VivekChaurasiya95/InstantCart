package in.swiggy.android.track.v4.data.statuswidget.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.gradient.b f66632a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f66633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66635e;

    public j(in.swiggy.android.tejas.commons.gradient.b bVar, String str, e eVar, String str2, String str3) {
        this.f66632a = bVar;
        this.b = str;
        this.f66633c = eVar;
        this.f66634d = str2;
        this.f66635e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f66632a, jVar.f66632a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f66633c, jVar.f66633c) && Intrinsics.e(this.f66634d, jVar.f66634d) && Intrinsics.e(this.f66635e, jVar.f66635e);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.commons.gradient.b bVar = this.f66632a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        e eVar = this.f66633c;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str2 = this.f66634d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66635e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatusHeaderSection(gradient=");
        sb.append(this.f66632a);
        sb.append(", startIconId=");
        sb.append(this.b);
        sb.append(", calloutMessage=");
        sb.append(this.f66633c);
        sb.append(", stampImageId=");
        sb.append(this.f66634d);
        sb.append(", stampLottieUrl=");
        return androidx.camera.camera2.internal.l.v(sb, this.f66635e, ")");
    }
}
