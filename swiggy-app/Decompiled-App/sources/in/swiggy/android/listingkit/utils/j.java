package in.swiggy.android.listingkit.utils;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55482a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55484d;

    public j(String str, String str2, String str3, String str4) {
        this.f55482a = str;
        this.b = str2;
        this.f55483c = str3;
        this.f55484d = str4;
    }

    public static j a(j jVar, String str, String str2, int i2) {
        String str3 = jVar.f55482a;
        String str4 = jVar.b;
        if ((i2 & 4) != 0) {
            str = jVar.f55483c;
        }
        if ((i2 & 8) != 0) {
            str2 = jVar.f55484d;
        }
        return new j(str3, str4, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f55482a, jVar.f55482a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f55483c, jVar.f55483c) && Intrinsics.e(this.f55484d, jVar.f55484d);
    }

    public final int hashCode() {
        String str = this.f55482a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f55483c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f55484d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(w.w("AlertContext(widgetId=", this.f55482a, ", collectionId=", this.b, ", colorHex="), this.f55483c, ", colorDls=", this.f55484d, ")");
    }
}
