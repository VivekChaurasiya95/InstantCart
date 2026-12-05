package in.swiggy.android.rive;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62926a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f62929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f62930f;

    public k(String str, String str2, String str3, String str4, String str5, String str6) {
        str6.getClass();
        this.f62926a = str;
        this.b = str2;
        this.f62927c = str3;
        this.f62928d = str4;
        this.f62929e = str5;
        this.f62930f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f62926a, kVar.f62926a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f62927c, kVar.f62927c) && Intrinsics.e(this.f62928d, kVar.f62928d) && Intrinsics.e(this.f62929e, kVar.f62929e) && Intrinsics.e(this.f62930f, kVar.f62930f);
    }

    public final int hashCode() {
        String str = this.f62926a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f62927c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f62928d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f62929e;
        return this.f62930f.hashCode() + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RiveConfig(animationName=", this.f62926a, ", artboardName=", this.b, ", stateMachineName=");
        androidx.compose.ui.unit.a.z(sbW, this.f62927c, ", loopMode=", this.f62928d, ", autoBind=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f62929e, ", cleanRiveUrl=", this.f62930f, ")");
    }
}
