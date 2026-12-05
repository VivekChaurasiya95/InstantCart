package in.swiggy.android.cappingsdk.data.entity;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30874a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f30875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f30879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f30881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f30882j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f30883k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f30884l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f30885m;

    public a(String str, String str2, String str3, int i2, String str4, boolean z, long j2, boolean z2, boolean z3, String str5, String str6, String str7, String str8) {
        androidx.compose.ui.unit.a.u(str, str2, str4);
        this.f30874a = str;
        this.b = str2;
        this.f30875c = str3;
        this.f30876d = i2;
        this.f30877e = str4;
        this.f30878f = z;
        this.f30879g = j2;
        this.f30880h = z2;
        this.f30881i = z3;
        this.f30882j = str5;
        this.f30883k = str6;
        this.f30884l = str7;
        this.f30885m = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f30874a, aVar.f30874a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f30875c, aVar.f30875c) && this.f30876d == aVar.f30876d && Intrinsics.e(this.f30877e, aVar.f30877e) && this.f30878f == aVar.f30878f && this.f30879g == aVar.f30879g && this.f30880h == aVar.f30880h && this.f30881i == aVar.f30881i && Intrinsics.e(this.f30882j, aVar.f30882j) && Intrinsics.e(this.f30883k, aVar.f30883k) && Intrinsics.e(this.f30884l, aVar.f30884l) && Intrinsics.e(this.f30885m, aVar.f30885m);
    }

    public final int hashCode() {
        int iB = w.b(this.f30874a.hashCode() * 31, 31, this.b);
        String str = this.f30875c;
        int iC = w.c(w.c(l.c(w.c(w.b(l.b(this.f30876d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f30877e), 31, this.f30878f), 31, this.f30879g), 31, this.f30880h), 31, this.f30881i);
        String str2 = this.f30882j;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f30883k;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f30884l;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f30885m;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f30875c;
        int i2 = this.f30876d;
        boolean z = this.f30878f;
        boolean z2 = this.f30880h;
        StringBuilder sbW = w.w("CappedDataEntity(widgetId=", this.f30874a, ", entityType=", this.b, ", journeyId=");
        androidx.compose.ui.unit.a.y(sbW, str, ", currentCount=", i2, ", cappingMode=");
        androidx.compose.ui.unit.a.A(sbW, this.f30877e, ", isRealtime=", z, ", timestamp=");
        sbW.append(this.f30879g);
        sbW.append(", isSynced=");
        sbW.append(z2);
        sbW.append(", isDiscarded=");
        sbW.append(this.f30881i);
        sbW.append(", anyData=");
        sbW.append(this.f30882j);
        androidx.compose.ui.unit.a.z(sbW, ", extraCol1=", this.f30883k, ", extraCol2=", this.f30884l);
        return w.p(sbW, ", extraCol3=", this.f30885m, ")");
    }
}
