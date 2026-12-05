package in.swiggy.android.swiggylocation.helpers;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64732a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f64734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f64735e;

    public a(String str, String str2, String str3, String str4, String str5) {
        this.f64732a = str;
        this.b = str2;
        this.f64733c = str3;
        this.f64734d = str4;
        this.f64735e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f64732a, aVar.f64732a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f64733c, aVar.f64733c) && Intrinsics.e(this.f64734d, aVar.f64734d) && Intrinsics.e(this.f64735e, aVar.f64735e);
    }

    public final int hashCode() {
        String str = this.f64732a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f64733c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f64734d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f64735e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LocationInfo(annotation=", this.f64732a, ", annotationTag=", this.b, ", displayableName=");
        androidx.compose.ui.unit.a.z(sbW, this.f64733c, ", contentDescription=", this.f64734d, ", cityName=");
        return l.v(sbW, this.f64735e, ")");
    }
}
