package in.swiggy.koordinates.core;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f85047a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f85050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f85051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f85052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.koordinates.core.geocoding.a f85054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f85055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f85056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f85057l;

    public c(e eVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, in.swiggy.koordinates.core.geocoding.a aVar, List list, List list2, List list3) {
        str2.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f85047a = eVar;
        this.b = str;
        this.f85048c = str2;
        this.f85049d = str3;
        this.f85050e = str4;
        this.f85051f = str5;
        this.f85052g = str6;
        this.f85053h = str7;
        this.f85054i = aVar;
        this.f85055j = list;
        this.f85056k = list2;
        this.f85057l = list3;
    }

    public final String a() {
        return this.f85052g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f85047a.equals(cVar.f85047a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f85048c, cVar.f85048c) && this.f85049d.equals(cVar.f85049d) && this.f85050e.equals(cVar.f85050e) && Intrinsics.e(this.f85051f, cVar.f85051f) && Intrinsics.e(this.f85052g, cVar.f85052g) && Intrinsics.e(this.f85053h, cVar.f85053h) && Intrinsics.e(this.f85054i, cVar.f85054i) && Intrinsics.e(this.f85055j, cVar.f85055j) && Intrinsics.e(this.f85056k, cVar.f85056k) && Intrinsics.e(this.f85057l, cVar.f85057l);
    }

    public final int hashCode() {
        int iHashCode = this.f85047a.hashCode() * 31;
        String str = this.b;
        int iB = w.b(w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f85048c), 31, this.f85049d), 31, this.f85050e);
        String str2 = this.f85051f;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f85052g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f85053h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        in.swiggy.koordinates.core.geocoding.a aVar = this.f85054i;
        return this.f85057l.hashCode() + l.d(l.d((iHashCode4 + (aVar != null ? aVar.hashCode() : 0)) * 31, 31, this.f85055j), 31, this.f85056k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GeocodedAddress(latLng=");
        sb.append(this.f85047a);
        sb.append(", placeId=");
        sb.append(this.b);
        sb.append(", headerText=");
        sb.append(this.f85048c);
        sb.append(", displayableAddress=");
        sb.append(this.f85049d);
        sb.append(", contentDescription=");
        sb.append(this.f85050e);
        sb.append(", area=");
        sb.append(this.f85051f);
        sb.append(", city=");
        sb.append(this.f85052g);
        sb.append(", postalCode=");
        sb.append(this.f85053h);
        sb.append(", geometry=");
        sb.append(this.f85054i);
        sb.append(", nearByPolygons=");
        sb.append(this.f85055j);
        sb.append(", premisePolygons=");
        sb.append(this.f85056k);
        sb.append(", components=");
        return androidx.activity.a.p(sb, this.f85057l, ')');
    }
}
