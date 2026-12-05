package in.swiggy.android.compose.search.result;

import androidx.appcompat.widget.a1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36892a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f36897g;

    public j0(String str, String str2, String str3, String str4, String str5, int i2, Map map) {
        str.getClass();
        this.f36892a = str;
        this.b = str2;
        this.f36893c = str3;
        this.f36894d = str4;
        this.f36895e = str5;
        this.f36896f = i2;
        this.f36897g = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f36892a, j0Var.f36892a) && Intrinsics.e(this.b, j0Var.b) && Intrinsics.e(this.f36893c, j0Var.f36893c) && Intrinsics.e(this.f36894d, j0Var.f36894d) && Intrinsics.e(this.f36895e, j0Var.f36895e) && this.f36896f == j0Var.f36896f && Intrinsics.e(this.f36897g, j0Var.f36897g);
    }

    public final int hashCode() {
        int iHashCode = this.f36892a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36893c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f36894d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f36895e;
        int iB = androidx.camera.camera2.internal.l.b(this.f36896f, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        Map map = this.f36897g;
        return iB + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchResultTabServerAnalytics(screenName=", this.f36892a, ", value=", this.b, ", context=");
        androidx.compose.ui.unit.a.z(sbW, this.f36893c, ", impressionObjectName=", this.f36894d, ", clickObjectName=");
        androidx.compose.ui.unit.a.y(sbW, this.f36895e, ", position=", this.f36896f, ", extraData=");
        return a1.n(sbW, this.f36897g, ")");
    }
}
