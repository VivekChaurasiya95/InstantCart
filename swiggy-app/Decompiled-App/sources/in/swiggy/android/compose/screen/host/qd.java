package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class qd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35481a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35485f;

    public qd(String str, String str2, String str3, String str4, boolean z, String str5) {
        this.f35481a = str;
        this.b = str2;
        this.f35482c = str3;
        this.f35483d = z;
        this.f35484e = str4;
        this.f35485f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd)) {
            return false;
        }
        qd qdVar = (qd) obj;
        return Intrinsics.e(this.f35481a, qdVar.f35481a) && Intrinsics.e(this.b, qdVar.b) && Intrinsics.e(this.f35482c, qdVar.f35482c) && this.f35483d == qdVar.f35483d && Intrinsics.e(this.f35484e, qdVar.f35484e) && Intrinsics.e(this.f35485f, qdVar.f35485f);
    }

    public final int hashCode() {
        String str = this.f35481a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35482c;
        int iC = defpackage.w.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f35483d);
        String str4 = this.f35484e;
        int iHashCode3 = (iC + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f35485f;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuListingRequest(restaurantId=", this.f35481a, ", previousRestaurantId=", this.b, ", subSource=");
        androidx.compose.ui.unit.a.A(sbW, this.f35482c, ", isPromoted=", this.f35483d, ", pageOffset=");
        return androidx.camera.camera2.internal.l.w(sbW, this.f35484e, ", groupCartId=", this.f35485f, ")");
    }
}
