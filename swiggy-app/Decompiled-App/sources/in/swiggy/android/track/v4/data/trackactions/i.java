package in.swiggy.android.track.v4.data.trackactions;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66740a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66743e;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f66740a = str;
        this.b = str2;
        this.f66741c = str3;
        this.f66742d = str4;
        this.f66743e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f66740a.equals(iVar.f66740a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f66741c, iVar.f66741c) && Intrinsics.e(this.f66742d, iVar.f66742d) && Intrinsics.e(this.f66743e, iVar.f66743e);
    }

    public final int hashCode() {
        int iHashCode = this.f66740a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66741c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66742d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66743e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StylizedTextUIState(body=", this.f66740a, ", highlightPreString=", this.b, ", highlightPostString=");
        androidx.compose.ui.unit.a.z(sbW, this.f66741c, ", highlightedTextColor=", this.f66742d, ", normalTextColor=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f66743e, ")");
    }
}
