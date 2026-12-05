package in.swiggy.dls.common_component_kit.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79617a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f79619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f79620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f79621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f79622g;

    public d(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, String str5) {
        this.f79617a = str;
        this.b = str2;
        this.f79618c = str3;
        this.f79619d = bool;
        this.f79620e = bool2;
        this.f79621f = str4;
        this.f79622g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f79617a, dVar.f79617a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f79618c, dVar.f79618c) && Intrinsics.e(this.f79619d, dVar.f79619d) && Intrinsics.e(this.f79620e, dVar.f79620e) && Intrinsics.e(this.f79621f, dVar.f79621f) && Intrinsics.e(this.f79622g, dVar.f79622g);
    }

    public final int hashCode() {
        String str = this.f79617a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f79618c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f79619d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f79620e;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.f79621f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f79622g;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CtaMetaInfo(ctaBgColor=", this.f79617a, ", ctaTextColor=", this.b, ", ctaSubTextColor=");
        com.appsflyer.internal.k.B(sbW, this.f79618c, ", isFloating=", this.f79619d, ", underlined=");
        com.appsflyer.internal.k.A(sbW, this.f79620e, ", ctaBgImage=", this.f79621f, ", ctaImage=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f79622g, ")");
    }
}
