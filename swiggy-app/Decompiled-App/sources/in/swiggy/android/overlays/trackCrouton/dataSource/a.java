package in.swiggy.android.overlays.trackCrouton.dataSource;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import defpackage.w;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61458a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CroutonOrderStatus f61462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f61463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CroutonSource f61464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f61465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f61466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f61467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinearGradientWithOrientation f61468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f61469m;
    public final String n;

    public a(String str, String str2, String str3, String str4, String str5, CroutonOrderStatus croutonOrderStatus, BusinessLine businessLine, CroutonSource croutonSource, String str6, long j2, String str7, LinearGradientWithOrientation linearGradientWithOrientation, String str8, String str9) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        croutonOrderStatus.getClass();
        croutonSource.getClass();
        str6.getClass();
        this.f61458a = str;
        this.b = str2;
        this.f61459c = str3;
        this.f61460d = str4;
        this.f61461e = str5;
        this.f61462f = croutonOrderStatus;
        this.f61463g = businessLine;
        this.f61464h = croutonSource;
        this.f61465i = str6;
        this.f61466j = j2;
        this.f61467k = str7;
        this.f61468l = linearGradientWithOrientation;
        this.f61469m = str8;
        this.n = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f61458a, aVar.f61458a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f61459c, aVar.f61459c) && Intrinsics.e(this.f61460d, aVar.f61460d) && Intrinsics.e(this.f61461e, aVar.f61461e) && this.f61462f == aVar.f61462f && this.f61463g.equals(aVar.f61463g) && this.f61464h == aVar.f61464h && Intrinsics.e(this.f61465i, aVar.f61465i) && this.f61466j == aVar.f61466j && Intrinsics.e(this.f61467k, aVar.f61467k) && Intrinsics.e(this.f61468l, aVar.f61468l) && Intrinsics.e(this.f61469m, aVar.f61469m) && Intrinsics.e(this.n, aVar.n);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f61458a.hashCode() * 31, 31, this.b), 31, this.f61459c);
        String str = this.f61460d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61461e;
        int iC = l.c(w.b((this.f61464h.hashCode() + ((this.f61463g.hashCode() + ((this.f61462f.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31)) * 31, 31, this.f61465i), 31, this.f61466j);
        String str3 = this.f61467k;
        int iHashCode2 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        LinearGradientWithOrientation linearGradientWithOrientation = this.f61468l;
        int iHashCode3 = (iHashCode2 + (linearGradientWithOrientation == null ? 0 : linearGradientWithOrientation.hashCode())) * 31;
        String str4 = this.f61469m;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackCrouton(orderId=", this.f61458a, ", title=", this.b, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f61459c, ", eta=", this.f61460d, ", image=");
        sbW.append(this.f61461e);
        sbW.append(", status=");
        sbW.append(this.f61462f);
        sbW.append(", businessLine=");
        sbW.append(this.f61463g);
        sbW.append(", source=");
        sbW.append(this.f61464h);
        sbW.append(", orderStatus=");
        k.r(this.f61466j, this.f61465i, ", pollingDuration=", sbW);
        sbW.append(", header=");
        sbW.append(this.f61467k);
        sbW.append(", etaPillBgColor=");
        sbW.append(this.f61468l);
        androidx.compose.ui.unit.a.z(sbW, ", titleTrailingIcon=", this.f61469m, ", returnId=", this.n);
        sbW.append(")");
        return sbW.toString();
    }
}
