package in.swiggy.android.instamart.models;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53979a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53982e;

    public d(String str, String str2, String str3, String str4, String str5) {
        this.f53979a = str;
        this.b = str2;
        this.f53980c = str3;
        this.f53981d = str4;
        this.f53982e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f53979a, dVar.f53979a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f53980c, dVar.f53980c) && Intrinsics.e(this.f53981d, dVar.f53981d) && Intrinsics.e(this.f53982e, dVar.f53982e);
    }

    public final int hashCode() {
        String str = this.f53979a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f53980c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f53981d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f53982e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InstamartAnalyticsData(entryId=", this.f53979a, ", entryName=", this.b, ", entryContext=");
        androidx.compose.ui.unit.a.z(sbW, this.f53980c, ", vPos=", this.f53981d, ", hPos=");
        return l.v(sbW, this.f53982e, ")");
    }
}
