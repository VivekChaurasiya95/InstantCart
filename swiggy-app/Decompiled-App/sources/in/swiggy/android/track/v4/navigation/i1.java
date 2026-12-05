package in.swiggy.android.track.v4.navigation;

import android.os.Parcelable;
import com.squareup.wire.AnyMessage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i1 extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66874a;
    public final AnyMessage b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Parcelable f66875c;

    public i1(String str, AnyMessage anyMessage, Parcelable parcelable) {
        str.getClass();
        this.f66874a = str;
        this.b = anyMessage;
        this.f66875c = parcelable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return Intrinsics.e(this.f66874a, i1Var.f66874a) && Intrinsics.e(this.b, i1Var.b) && Intrinsics.e(this.f66875c, i1Var.f66875c);
    }

    public final int hashCode() {
        int iHashCode = this.f66874a.hashCode() * 31;
        AnyMessage anyMessage = this.b;
        int iHashCode2 = (iHashCode + (anyMessage == null ? 0 : anyMessage.hashCode())) * 31;
        Parcelable parcelable = this.f66875c;
        return iHashCode2 + (parcelable != null ? parcelable.hashCode() : 0);
    }

    public final String toString() {
        return "LaunchDeepLinkWithInfo(uri=" + this.f66874a + ", info=" + this.b + ", extraData=" + this.f66875c + ")";
    }
}
