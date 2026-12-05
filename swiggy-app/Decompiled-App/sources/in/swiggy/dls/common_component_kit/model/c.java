package in.swiggy.dls.common_component_kit.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79612a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f79614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f79615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f79616f;

    public c(String str, String str2, String str3, d dVar, String str4, String str5) {
        this.f79612a = str;
        this.b = str2;
        this.f79613c = str3;
        this.f79614d = dVar;
        this.f79615e = str4;
        this.f79616f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f79612a, cVar.f79612a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f79613c, cVar.f79613c) && Intrinsics.e(this.f79614d, cVar.f79614d) && Intrinsics.e(this.f79615e, cVar.f79615e) && Intrinsics.e(this.f79616f, cVar.f79616f);
    }

    public final int hashCode() {
        String str = this.f79612a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f79613c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        d dVar = this.f79614d;
        int iHashCode4 = (iHashCode3 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str4 = this.f79615e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f79616f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CtaItem(link=", this.f79612a, ", text=", this.b, ", type=");
        sbW.append(this.f79613c);
        sbW.append(", metaInfo=");
        sbW.append(this.f79614d);
        sbW.append(", subtext=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f79615e, ", disabledText=", this.f79616f, ")");
    }
}
