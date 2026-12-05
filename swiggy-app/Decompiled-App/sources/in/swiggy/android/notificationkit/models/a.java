package in.swiggy.android.notificationkit.models;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60368a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f60372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f60373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f60374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f60375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f60376j;

    public a(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f60368a = str;
        this.b = str2;
        this.f60369c = str3;
        this.f60370d = str4;
        this.f60371e = str5;
        this.f60372f = str6;
        this.f60373g = bool;
        this.f60374h = str7;
        this.f60375i = jCurrentTimeMillis;
        this.f60376j = str8;
    }

    public final String a() {
        return this.f60371e;
    }

    public final String b() {
        return this.f60376j;
    }

    public final String c() {
        return this.f60370d;
    }

    public final String d() {
        return this.f60369c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f60368a, aVar.f60368a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f60369c, aVar.f60369c) && Intrinsics.e(this.f60370d, aVar.f60370d) && Intrinsics.e(this.f60371e, aVar.f60371e) && Intrinsics.e(this.f60372f, aVar.f60372f) && Intrinsics.e(this.f60373g, aVar.f60373g) && Intrinsics.e(this.f60374h, aVar.f60374h) && this.f60375i == aVar.f60375i && Intrinsics.e(this.f60376j, aVar.f60376j);
    }

    public final int hashCode() {
        String str = this.f60368a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f60369c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f60370d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f60371e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f60372f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.f60373g;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.f60374h;
        int iC = l.c((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.f60375i);
        String str8 = this.f60376j;
        return iC + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BadFoodOrderData(restId=", this.f60368a, ", restName=", this.b, ", restImage=");
        androidx.compose.ui.unit.a.z(sbW, this.f60369c, ", orderId=", this.f60370d, ", apologyMessage=");
        androidx.compose.ui.unit.a.z(sbW, this.f60371e, ", deeplinkUrl=", this.f60372f, ", showCrouton=");
        k.A(sbW, this.f60373g, ", userId=", this.f60374h, ", timestamp=");
        sbW.append(this.f60375i);
        sbW.append(", eventContext=");
        sbW.append(this.f60376j);
        sbW.append(")");
        return sbW.toString();
    }
}
