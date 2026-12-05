package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/SearchResultRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/jh", "in/swiggy/android/compose/screen/host/kh", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class SearchResultRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34582a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34584d;

    @NotNull
    public static final kh Companion = new kh();

    @NotNull
    public static final Parcelable.Creator<SearchResultRoute> CREATOR = new a(25);

    public /* synthetic */ SearchResultRoute(int i2, String str, String str2, String str3, String str4) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, jh.f35139a.getDescriptor());
            throw null;
        }
        this.f34582a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f34583c = null;
        } else {
            this.f34583c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f34584d = androidx.camera.camera2.internal.l.o(str, "/search-result");
        } else {
            this.f34584d = str4;
        }
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getC0() {
        return this.f34584d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchResultRoute)) {
            return false;
        }
        SearchResultRoute searchResultRoute = (SearchResultRoute) obj;
        return Intrinsics.e(this.f34582a, searchResultRoute.f34582a) && Intrinsics.e(this.b, searchResultRoute.b) && Intrinsics.e(this.f34583c, searchResultRoute.f34583c);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getA0() {
        return this.f34583c;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f34582a.hashCode() * 31, 31, this.b);
        String str = this.f34583c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        String str2 = this.f34582a;
        str2.getClass();
        String str3 = this.b;
        str3.getClass();
        return new SearchResultRoute(str2, str3, str);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("SearchResultRoute(parentContentKey=", this.f34582a, ", query=", this.b, ", requestId="), this.f34583c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34582a);
        parcel.writeString(this.b);
        parcel.writeString(this.f34583c);
    }

    public SearchResultRoute(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f34582a = str;
        this.b = str2;
        this.f34583c = str3;
        this.f34584d = androidx.camera.camera2.internal.l.o(str, "/search-result");
    }
}
