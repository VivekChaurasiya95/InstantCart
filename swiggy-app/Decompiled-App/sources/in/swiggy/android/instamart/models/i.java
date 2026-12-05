package in.swiggy.android.instamart.models;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f54002a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f54005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f54006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f54007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f54008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f54009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f54010j;

    public i(double d2, double d3, String str, String str2, String str3, String str4, Integer num, Boolean bool, long j2, String str5) {
        this.f54002a = d2;
        this.b = d3;
        this.f54003c = str;
        this.f54004d = str2;
        this.f54005e = str3;
        this.f54006f = str4;
        this.f54007g = num;
        this.f54008h = bool;
        this.f54009i = j2;
        this.f54010j = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f54002a == iVar.f54002a && this.b == iVar.b && Intrinsics.e(this.f54003c, iVar.f54003c) && Intrinsics.e(this.f54004d, iVar.f54004d) && Intrinsics.e(this.f54005e, iVar.f54005e) && Intrinsics.e(this.f54006f, iVar.f54006f) && this.f54009i == iVar.f54009i && Intrinsics.e(this.f54010j, iVar.f54010j);
    }

    public final int hashCode() {
        int iB = a1.b(this.b, Double.hashCode(this.f54002a) * 31, 31);
        String str = this.f54003c;
        int iHashCode = (iB + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f54004d;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f54005e;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f54006f;
        int iC = l.c(w.c((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) - 1224136200) * 31, 31, false), 31, this.f54009i);
        String str5 = this.f54010j;
        return iC + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = a1.p("InstamartSearchRequestParams(lat=", ", long=", this.f54002a);
        sbP.append(this.b);
        sbP.append(", primaryStoreId=");
        sbP.append(this.f54003c);
        androidx.compose.ui.unit.a.z(sbP, ", secondaryStoreId=", this.f54004d, ", metaInfo=", this.f54005e);
        sbP.append(", contextualSearchMetadata=");
        sbP.append(this.f54006f);
        sbP.append(", aiSearchMeta=");
        sbP.append(this.f54007g);
        sbP.append(", isCartPresent=");
        sbP.append(this.f54008h);
        sbP.append(", screenName=store-menu-pre-search-instamart, clearCache=false, ttl=");
        sbP.append(this.f54009i);
        sbP.append(", offset=");
        sbP.append(this.f54010j);
        sbP.append(")");
        return sbP.toString();
    }
}
