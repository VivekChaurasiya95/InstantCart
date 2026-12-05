package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57366a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f57367c;

    public r0(String str, ArrayList arrayList, HashMap map) {
        str.getClass();
        this.f57366a = str;
        this.b = map;
        this.f57367c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return Intrinsics.e(this.f57366a, r0Var.f57366a) && Intrinsics.e(this.b, r0Var.b) && Intrinsics.e(this.f57367c, r0Var.f57367c);
    }

    public final int hashCode() {
        int iHashCode = this.f57366a.hashCode() * 31;
        HashMap map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        ArrayList arrayList = this.f57367c;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchDeepLink(uri=");
        sb.append(this.f57366a);
        sb.append(", meta=");
        sb.append(this.b);
        sb.append(", parentData=");
        return androidx.activity.a.l(")", sb, this.f57367c);
    }
}
