package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GroupUserType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class mc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f35264a;
    public final GroupUserType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35265c;

    public mc(Integer num, GroupUserType groupUserType, String str) {
        this.f35264a = num;
        this.b = groupUserType;
        this.f35265c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc)) {
            return false;
        }
        mc mcVar = (mc) obj;
        return Intrinsics.e(this.f35264a, mcVar.f35264a) && this.b == mcVar.b && Intrinsics.e(this.f35265c, mcVar.f35265c);
    }

    public final int hashCode() {
        Integer num = this.f35264a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        GroupUserType groupUserType = this.b;
        int iHashCode2 = (iHashCode + (groupUserType == null ? 0 : groupUserType.hashCode())) * 31;
        String str = this.f35265c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuGroupCartValidationKey(statusCode=");
        sb.append(this.f35264a);
        sb.append(", groupUserType=");
        sb.append(this.b);
        sb.append(", statusMessage=");
        return androidx.camera.camera2.internal.l.v(sb, this.f35265c, ")");
    }
}
