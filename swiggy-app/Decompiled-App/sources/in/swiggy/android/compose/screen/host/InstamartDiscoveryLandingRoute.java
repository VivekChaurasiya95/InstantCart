package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/InstamartDiscoveryLandingRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/y4", "in/swiggy/android/compose/screen/host/z4", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class InstamartDiscoveryLandingRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartDiscoveryLandingEntity f33951a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33952c;

    @NotNull
    public static final z4 Companion = new z4();

    @NotNull
    public static final Parcelable.Creator<InstamartDiscoveryLandingRoute> CREATOR = new a(10);

    public /* synthetic */ InstamartDiscoveryLandingRoute(int i2, InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity, String str, String str2) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, y4.f35929a.getDescriptor());
            throw null;
        }
        this.f33951a = instamartDiscoveryLandingEntity;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f33952c = androidx.compose.ui.unit.a.g();
        } else {
            this.f33952c = str2;
        }
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getF33929c() {
        return this.f33952c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstamartDiscoveryLandingRoute)) {
            return false;
        }
        InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute = (InstamartDiscoveryLandingRoute) obj;
        return Intrinsics.e(this.f33951a, instamartDiscoveryLandingRoute.f33951a) && Intrinsics.e(this.b, instamartDiscoveryLandingRoute.b) && Intrinsics.e(this.f33952c, instamartDiscoveryLandingRoute.f33952c);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = this.f33951a.hashCode() * 31;
        String str = this.b;
        return this.f33952c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = this.f33951a;
        instamartDiscoveryLandingEntity.getClass();
        String str2 = this.f33952c;
        str2.getClass();
        return new InstamartDiscoveryLandingRoute(instamartDiscoveryLandingEntity, str, str2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstamartDiscoveryLandingRoute(entity=");
        sb.append(this.f33951a);
        sb.append(", requestId=");
        sb.append(this.b);
        sb.append(", contentKey=");
        return androidx.camera.camera2.internal.l.v(sb, this.f33952c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        this.f33951a.writeToParcel(parcel, i2);
        parcel.writeString(this.b);
        parcel.writeString(this.f33952c);
    }

    public /* synthetic */ InstamartDiscoveryLandingRoute(InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity) {
        this(instamartDiscoveryLandingEntity, null, androidx.compose.ui.unit.a.g());
    }

    public InstamartDiscoveryLandingRoute(InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity, String str, String str2) {
        instamartDiscoveryLandingEntity.getClass();
        str2.getClass();
        this.f33951a = instamartDiscoveryLandingEntity;
        this.b = str;
        this.f33952c = str2;
    }
}
