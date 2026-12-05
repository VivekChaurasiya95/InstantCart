package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/SearchRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/lh", "in/swiggy/android/compose/screen/host/mh", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class SearchRoute implements ComposeHostRoute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34585a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SearchResultDeeplinkData f34589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f34592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f34593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f34594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f34595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f34596m;
    public final boolean n;

    @NotNull
    public static final mh Companion = new mh();

    @NotNull
    public static final Parcelable.Creator<SearchRoute> CREATOR = new a(26);

    public /* synthetic */ SearchRoute(int i2, String str, String str2, String str3, boolean z, boolean z2, SearchResultDeeplinkData searchResultDeeplinkData, String str4, String str5, String str6, boolean z3, boolean z4, String str7, String str8, boolean z5) {
        if ((i2 & 1) == 0) {
            this.f34585a = "";
        } else {
            this.f34585a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "food";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f34586c = "";
        } else {
            this.f34586c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f34587d = false;
        } else {
            this.f34587d = z;
        }
        if ((i2 & 16) == 0) {
            this.f34588e = false;
        } else {
            this.f34588e = z2;
        }
        if ((i2 & 32) == 0) {
            this.f34589f = null;
        } else {
            this.f34589f = searchResultDeeplinkData;
        }
        if ((i2 & 64) == 0) {
            this.f34590g = androidx.compose.ui.unit.a.g();
        } else {
            this.f34590g = str4;
        }
        if ((i2 & 128) == 0) {
            this.f34591h = this.f34590g;
        } else {
            this.f34591h = str5;
        }
        if ((i2 & 256) == 0) {
            this.f34592i = null;
        } else {
            this.f34592i = str6;
        }
        if ((i2 & 512) == 0) {
            this.f34593j = false;
        } else {
            this.f34593j = z3;
        }
        if ((i2 & 1024) == 0) {
            this.f34594k = false;
        } else {
            this.f34594k = z4;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f34595l = null;
        } else {
            this.f34595l = str7;
        }
        if ((i2 & 4096) == 0) {
            this.f34596m = null;
        } else {
            this.f34596m = str8;
        }
        if ((i2 & 8192) == 0) {
            this.n = false;
        } else {
            this.n = z5;
        }
    }

    public static SearchRoute a(SearchRoute searchRoute, SearchResultDeeplinkData searchResultDeeplinkData, String str, String str2, String str3, int i2) {
        String str4 = searchRoute.f34585a;
        String str5 = searchRoute.b;
        String str6 = searchRoute.f34586c;
        boolean z = searchRoute.f34587d;
        boolean z2 = searchRoute.f34588e;
        SearchResultDeeplinkData searchResultDeeplinkData2 = (i2 & 32) != 0 ? searchRoute.f34589f : searchResultDeeplinkData;
        String str7 = (i2 & 64) != 0 ? searchRoute.f34590g : str;
        String str8 = (i2 & 128) != 0 ? searchRoute.f34591h : str2;
        String str9 = (i2 & 256) != 0 ? searchRoute.f34592i : str3;
        boolean z3 = (i2 & 512) != 0 ? searchRoute.f34593j : false;
        boolean z4 = searchRoute.f34594k;
        String str10 = searchRoute.f34595l;
        String str11 = searchRoute.f34596m;
        boolean z5 = searchRoute.n;
        searchRoute.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        return new SearchRoute(str4, str5, str6, z, z2, searchResultDeeplinkData2, str7, str8, str9, z3, z4, str10, str11, z5);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getF34591h() {
        return this.f34591h;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF34585a() {
        return this.f34585a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF34588e() {
        return this.f34588e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchRoute)) {
            return false;
        }
        SearchRoute searchRoute = (SearchRoute) obj;
        return Intrinsics.e(this.f34585a, searchRoute.f34585a) && Intrinsics.e(this.b, searchRoute.b) && Intrinsics.e(this.f34586c, searchRoute.f34586c) && this.f34587d == searchRoute.f34587d && this.f34588e == searchRoute.f34588e && Intrinsics.e(this.f34589f, searchRoute.f34589f) && Intrinsics.e(this.f34590g, searchRoute.f34590g) && Intrinsics.e(this.f34591h, searchRoute.f34591h) && Intrinsics.e(this.f34592i, searchRoute.f34592i) && this.f34593j == searchRoute.f34593j && this.f34594k == searchRoute.f34594k && Intrinsics.e(this.f34595l, searchRoute.f34595l) && Intrinsics.e(this.f34596m, searchRoute.f34596m) && this.n == searchRoute.n;
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getF34592i() {
        return this.f34592i;
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute h0(String str, String str2) {
        str.getClass();
        return a(this, null, null, str, str2, 15999);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(this.f34585a.hashCode() * 31, 31, this.b), 31, this.f34586c), 31, this.f34587d), 31, this.f34588e);
        SearchResultDeeplinkData searchResultDeeplinkData = this.f34589f;
        int iB = defpackage.w.b(defpackage.w.b((iC + (searchResultDeeplinkData == null ? 0 : searchResultDeeplinkData.hashCode())) * 31, 31, this.f34590g), 31, this.f34591h);
        String str = this.f34592i;
        int iC2 = defpackage.w.c(defpackage.w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f34593j), 31, this.f34594k);
        String str2 = this.f34595l;
        int iHashCode = (iC2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34596m;
        return Boolean.hashCode(this.n) + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        return a(this, null, null, null, str, 16127);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchRoute(query=", this.f34585a, ", screenSource=", this.b, ", launchReferrer=");
        androidx.compose.ui.unit.a.A(sbW, this.f34586c, ", keyboardRequested=", this.f34587d, ", isPreSearchRemovalEnabled=");
        sbW.append(this.f34588e);
        sbW.append(", resultDeeplink=");
        sbW.append(this.f34589f);
        sbW.append(", launchId=");
        androidx.compose.ui.unit.a.z(sbW, this.f34590g, ", contentKey=", this.f34591h, ", requestId=");
        androidx.compose.ui.unit.a.A(sbW, this.f34592i, ", showSubmitFeedbackToast=", this.f34593j, ", showSubmitFeedbackScreen=");
        androidx.compose.ui.unit.a.B(sbW, this.f34594k, ", cartScope=", this.f34595l, ", autoSuggestLimit=");
        return com.swiggy.assure.v1.x0.n(sbW, this.f34596m, ", isWarmSearchLaunch=", this.n, ")");
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final String u() {
        String str = this.f34595l;
        if (str != null) {
            return str;
        }
        String str2 = this.b;
        if (!Intrinsics.e(str2, "irctc_food_screen")) {
            str2 = null;
        }
        if (str2 != null) {
            return "irctc";
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34585a);
        parcel.writeString(this.b);
        parcel.writeString(this.f34586c);
        parcel.writeInt(this.f34587d ? 1 : 0);
        parcel.writeInt(this.f34588e ? 1 : 0);
        SearchResultDeeplinkData searchResultDeeplinkData = this.f34589f;
        if (searchResultDeeplinkData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            searchResultDeeplinkData.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.f34590g);
        parcel.writeString(this.f34591h);
        parcel.writeString(this.f34592i);
        parcel.writeInt(this.f34593j ? 1 : 0);
        parcel.writeInt(this.f34594k ? 1 : 0);
        parcel.writeString(this.f34595l);
        parcel.writeString(this.f34596m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public SearchRoute(String str, String str2, String str3, boolean z, boolean z2, SearchResultDeeplinkData searchResultDeeplinkData, String str4, String str5, String str6, boolean z3, boolean z4, String str7, String str8, boolean z5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f34585a = str;
        this.b = str2;
        this.f34586c = str3;
        this.f34587d = z;
        this.f34588e = z2;
        this.f34589f = searchResultDeeplinkData;
        this.f34590g = str4;
        this.f34591h = str5;
        this.f34592i = str6;
        this.f34593j = z3;
        this.f34594k = z4;
        this.f34595l = str7;
        this.f34596m = str8;
        this.n = z5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SearchRoute(String str, String str2, String str3, boolean z, SearchResultDeeplinkData searchResultDeeplinkData, boolean z2, boolean z3, String str4, String str5, boolean z4) {
        String strG = androidx.compose.ui.unit.a.g();
        this(str, str2, str3, z, true, searchResultDeeplinkData, strG, strG, null, z2, z3, str4, str5, z4);
    }
}
