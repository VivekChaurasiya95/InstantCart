package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70483a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f70491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f70492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f70493l;

    public t(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, m mVar) {
        str2.getClass();
        str3.getClass();
        this.f70483a = str;
        this.b = str2;
        this.f70484c = str3;
        this.f70485d = str4;
        this.f70486e = str5;
        this.f70487f = str6;
        this.f70488g = str7;
        this.f70489h = str8;
        this.f70490i = str9;
        this.f70491j = str10;
        this.f70492k = str11;
        this.f70493l = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f70483a.equals(tVar.f70483a) && Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f70484c, tVar.f70484c) && this.f70485d.equals(tVar.f70485d) && this.f70486e.equals(tVar.f70486e) && Intrinsics.e(this.f70487f, tVar.f70487f) && Intrinsics.e(this.f70488g, tVar.f70488g) && Intrinsics.e(this.f70489h, tVar.f70489h) && Intrinsics.e(this.f70490i, tVar.f70490i) && Intrinsics.e(this.f70491j, tVar.f70491j) && Intrinsics.e(this.f70492k, tVar.f70492k) && this.f70493l.equals(tVar.f70493l);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(w.b(this.f70483a.hashCode() * 31, 31, this.b), 31, this.f70484c), 31, this.f70485d), 31, this.f70486e);
        String str = this.f70487f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70488g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f70489h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f70490i;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f70491j;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f70492k;
        return this.f70493l.hashCode() + ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryViewMoreUiModel(id=", this.f70483a, ", imageUrl=", this.b, ", ctaType=");
        androidx.compose.ui.unit.a.z(sbW, this.f70484c, ", ctaLink=", this.f70485d, ", accessibilityLabel=");
        androidx.compose.ui.unit.a.z(sbW, this.f70486e, ", impressionObjectName=", this.f70487f, ", impressionObjectValue=");
        androidx.compose.ui.unit.a.z(sbW, this.f70488g, ", impressionSource=", this.f70489h, ", clickObjectName=");
        androidx.compose.ui.unit.a.z(sbW, this.f70490i, ", clickObjectValue=", this.f70491j, ", clickSource=");
        sbW.append(this.f70492k);
        sbW.append(", cornerRadius=");
        sbW.append(this.f70493l);
        sbW.append(")");
        return sbW.toString();
    }
}
