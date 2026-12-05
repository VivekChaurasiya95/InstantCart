package in.swiggy.android.widget.discovery.facets.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70633a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f70636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f70638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70640i;

    public a(String str, String str2, String str3, String str4, Integer num, String str5, Map map, String str6, String str7) {
        str.getClass();
        map.getClass();
        this.f70633a = str;
        this.b = str2;
        this.f70634c = str3;
        this.f70635d = str4;
        this.f70636e = num;
        this.f70637f = str5;
        this.f70638g = map;
        this.f70639h = str6;
        this.f70640i = str7;
    }

    public static a a(a aVar, String str, String str2, String str3, String str4, Map map, String str5, String str6, int i2) {
        String str7 = aVar.f70633a;
        if ((i2 & 2) != 0) {
            str = aVar.b;
        }
        String str8 = str;
        if ((i2 & 4) != 0) {
            str2 = aVar.f70634c;
        }
        String str9 = str2;
        if ((i2 & 8) != 0) {
            str3 = aVar.f70635d;
        }
        String str10 = str3;
        Integer num = (i2 & 16) != 0 ? aVar.f70636e : 9999;
        String str11 = (i2 & 32) != 0 ? aVar.f70637f : str4;
        Map map2 = (i2 & 64) != 0 ? aVar.f70638g : map;
        String str12 = (i2 & 128) != 0 ? aVar.f70639h : str5;
        String str13 = (i2 & 256) != 0 ? aVar.f70640i : str6;
        aVar.getClass();
        str7.getClass();
        map2.getClass();
        return new a(str7, str8, str9, str10, num, str11, map2, str12, str13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f70633a, aVar.f70633a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f70634c, aVar.f70634c) && Intrinsics.e(this.f70635d, aVar.f70635d) && Intrinsics.e(this.f70636e, aVar.f70636e) && Intrinsics.e(this.f70637f, aVar.f70637f) && Intrinsics.e(this.f70638g, aVar.f70638g) && Intrinsics.e(this.f70639h, aVar.f70639h) && Intrinsics.e(this.f70640i, aVar.f70640i);
    }

    public final int hashCode() {
        int iHashCode = this.f70633a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70634c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f70635d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f70636e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f70637f;
        int iD = androidx.activity.a.d(this.f70638g, (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.f70639h;
        int iHashCode6 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f70640i;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryFacetAnalyticsUiModel(screenName=", this.f70633a, ", impressionObjectName=", this.b, ", clickObjectName=");
        androidx.compose.ui.unit.a.z(sbW, this.f70634c, ", value=", this.f70635d, ", position=");
        a1.y(this.f70636e, ", context=", this.f70637f, ", extraData=", sbW);
        sbW.append(this.f70638g);
        sbW.append(", impressionValue=");
        sbW.append(this.f70639h);
        sbW.append(", clickValue=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f70640i, ")");
    }

    public /* synthetic */ a(Integer num, String str, String str2, String str3, String str4, String str5, Map map) {
        this(str, str2, str3, str4, num, str5, map, null, null);
    }
}
