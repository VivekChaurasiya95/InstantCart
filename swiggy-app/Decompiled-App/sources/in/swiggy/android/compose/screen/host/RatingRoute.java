package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/RatingRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/wg", "in/swiggy/android/compose/screen/host/xg", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class RatingRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34555a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34558e;

    @NotNull
    public static final xg Companion = new xg();

    @NotNull
    public static final Parcelable.Creator<RatingRoute> CREATOR = new a(19);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f34554f = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new r1(23)), null, null, null};

    public RatingRoute(int i2, String str, String str2, String str3, String str4, List list) {
        if (5 != (i2 & 5)) {
            kotlinx.serialization.internal.a2.b(i2, 5, wg.f35851a.getDescriptor());
            throw null;
        }
        this.f34555a = str;
        if ((i2 & 2) == 0) {
            this.b = EmptyList.f87280a;
        } else {
            this.b = list;
        }
        this.f34556c = str2;
        if ((i2 & 8) == 0) {
            this.f34557d = null;
        } else {
            this.f34557d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f34558e = androidx.compose.ui.unit.a.g();
        } else {
            this.f34558e = str4;
        }
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getF33965g() {
        return this.f34558e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RatingRoute)) {
            return false;
        }
        RatingRoute ratingRoute = (RatingRoute) obj;
        return Intrinsics.e(this.f34555a, ratingRoute.f34555a) && Intrinsics.e(this.b, ratingRoute.b) && Intrinsics.e(this.f34556c, ratingRoute.f34556c) && Intrinsics.e(this.f34557d, ratingRoute.f34557d) && Intrinsics.e(this.f34558e, ratingRoute.f34558e);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getF33964f() {
        return this.f34557d;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(this.f34555a.hashCode() * 31, 31, this.b), 31, this.f34556c);
        String str = this.f34557d;
        return this.f34558e.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        String str2 = this.f34555a;
        str2.getClass();
        List list = this.b;
        list.getClass();
        String str3 = this.f34556c;
        str3.getClass();
        String str4 = this.f34558e;
        str4.getClass();
        return new RatingRoute(str2, str3, str, list, str4);
    }

    public final String toString() {
        StringBuilder sbQ = androidx.appcompat.widget.a1.q("RatingRoute(orderId=", this.f34555a, ", ratingTypes=", this.b, ", source=");
        androidx.compose.ui.unit.a.z(sbQ, this.f34556c, ", requestId=", this.f34557d, ", contentKey=");
        return androidx.camera.camera2.internal.l.v(sbQ, this.f34558e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34555a);
        parcel.writeStringList(this.b);
        parcel.writeString(this.f34556c);
        parcel.writeString(this.f34557d);
        parcel.writeString(this.f34558e);
    }

    public RatingRoute(String str, String str2, String str3, List list, String str4) {
        str.getClass();
        list.getClass();
        str2.getClass();
        str4.getClass();
        this.f34555a = str;
        this.b = list;
        this.f34556c = str2;
        this.f34557d = str3;
        this.f34558e = str4;
    }
}
