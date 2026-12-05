package in.swiggy.android.widget.menu.header.compose.kit;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f75602a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75603c;

    public s0(String str, String str2, ArrayList arrayList) {
        this.f75602a = arrayList;
        this.b = str;
        this.f75603c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f75602a.equals(s0Var.f75602a) && Intrinsics.e(this.b, s0Var.b) && Intrinsics.e(this.f75603c, s0Var.f75603c);
    }

    public final int hashCode() {
        int iHashCode = this.f75602a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75603c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenBadgeInfo(badges=");
        sb.append(this.f75602a);
        sb.append(", restaurantId=");
        sb.append(this.b);
        sb.append(", requestId=");
        return androidx.camera.camera2.internal.l.v(sb, this.f75603c, ")");
    }
}
