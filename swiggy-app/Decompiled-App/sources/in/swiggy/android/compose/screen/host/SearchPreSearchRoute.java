package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/SearchPreSearchRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/fh", "in/swiggy/android/compose/screen/host/gh", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class SearchPreSearchRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34568a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34569c;

    @NotNull
    public static final gh Companion = new gh();

    @NotNull
    public static final Parcelable.Creator<SearchPreSearchRoute> CREATOR = new a(23);

    public /* synthetic */ SearchPreSearchRoute(int i2, String str, String str2, String str3) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, fh.f34942a.getDescriptor());
            throw null;
        }
        this.f34568a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f34569c = androidx.camera.camera2.internal.l.o(str, "/search-pre-search");
        } else {
            this.f34569c = str3;
        }
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getC0() {
        return this.f34569c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchPreSearchRoute)) {
            return false;
        }
        SearchPreSearchRoute searchPreSearchRoute = (SearchPreSearchRoute) obj;
        return Intrinsics.e(this.f34568a, searchPreSearchRoute.f34568a) && Intrinsics.e(this.b, searchPreSearchRoute.b);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getA0() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = this.f34568a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        String str2 = this.f34568a;
        str2.getClass();
        return new SearchPreSearchRoute(str2, str);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("SearchPreSearchRoute(parentContentKey=", this.f34568a, ", requestId=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34568a);
        parcel.writeString(this.b);
    }

    public SearchPreSearchRoute(String str, String str2) {
        str.getClass();
        this.f34568a = str;
        this.b = str2;
        this.f34569c = androidx.camera.camera2.internal.l.o(str, "/search-pre-search");
    }
}
