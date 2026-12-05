package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class uc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f35720a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35721c;

    public uc(String str, String str2, ArrayList arrayList) {
        this.f35720a = arrayList;
        this.b = str;
        this.f35721c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc)) {
            return false;
        }
        uc ucVar = (uc) obj;
        return this.f35720a.equals(ucVar.f35720a) && Intrinsics.e(this.b, ucVar.b) && Intrinsics.e(this.f35721c, ucVar.f35721c);
    }

    public final int hashCode() {
        int iHashCode = this.f35720a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f35721c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenBadgeInfo(badges=");
        sb.append(this.f35720a);
        sb.append(", restaurantId=");
        sb.append(this.b);
        sb.append(", requestId=");
        return androidx.camera.camera2.internal.l.v(sb, this.f35721c, ")");
    }
}
