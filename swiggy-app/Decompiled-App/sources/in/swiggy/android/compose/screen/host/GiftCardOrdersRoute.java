package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/GiftCardOrdersRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/i4", "in/swiggy/android/compose/screen/host/j4", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class GiftCardOrdersRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33928a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33929c;

    @NotNull
    public static final j4 Companion = new j4();

    @NotNull
    public static final Parcelable.Creator<GiftCardOrdersRoute> CREATOR = new a(6);

    public /* synthetic */ GiftCardOrdersRoute(int i2, String str, String str2, String str3) {
        this.f33928a = (i2 & 1) == 0 ? "" : str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f33929c = androidx.compose.ui.unit.a.g();
        } else {
            this.f33929c = str3;
        }
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getC0() {
        return this.f33929c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftCardOrdersRoute)) {
            return false;
        }
        GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) obj;
        return Intrinsics.e(this.f33928a, giftCardOrdersRoute.f33928a) && Intrinsics.e(this.b, giftCardOrdersRoute.b) && Intrinsics.e(this.f33929c, giftCardOrdersRoute.f33929c);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getA0() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = this.f33928a.hashCode() * 31;
        String str = this.b;
        return this.f33929c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        String str2 = this.f33928a;
        str2.getClass();
        String str3 = this.f33929c;
        str3.getClass();
        return new GiftCardOrdersRoute(str2, str, str3);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("GiftCardOrdersRoute(orderId=", this.f33928a, ", requestId=", this.b, ", contentKey="), this.f33929c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33928a);
        parcel.writeString(this.b);
        parcel.writeString(this.f33929c);
    }

    public GiftCardOrdersRoute(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.f33928a = str;
        this.b = str2;
        this.f33929c = str3;
    }
}
