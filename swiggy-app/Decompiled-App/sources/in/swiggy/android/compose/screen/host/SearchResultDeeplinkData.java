package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/SearchResultDeeplinkData;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/compose/screen/host/hh", "in/swiggy/android/compose/screen/host/ih", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class SearchResultDeeplinkData implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34571a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f34576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f34578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f34579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f34580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f34581l;

    @NotNull
    public static final ih Companion = new ih();

    @NotNull
    public static final Parcelable.Creator<SearchResultDeeplinkData> CREATOR = new a(24);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Lazy[] f34570m = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new r1(25)), null, null, null, null, null};

    public /* synthetic */ SearchResultDeeplinkData(int i2, String str, String str2, String str3, String str4, String str5, String str6, Map map, String str7, String str8, String str9, boolean z, String str10) {
        if ((i2 & 1) == 0) {
            this.f34571a = null;
        } else {
            this.f34571a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "DEEPLINK";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f34572c = null;
        } else {
            this.f34572c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f34573d = null;
        } else {
            this.f34573d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f34574e = null;
        } else {
            this.f34574e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f34575f = null;
        } else {
            this.f34575f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f34576g = kotlin.collections.p0.c();
        } else {
            this.f34576g = map;
        }
        if ((i2 & 128) == 0) {
            this.f34577h = null;
        } else {
            this.f34577h = str7;
        }
        if ((i2 & 256) == 0) {
            this.f34578i = null;
        } else {
            this.f34578i = str8;
        }
        if ((i2 & 512) == 0) {
            this.f34579j = null;
        } else {
            this.f34579j = str9;
        }
        if ((i2 & 1024) == 0) {
            this.f34580k = false;
        } else {
            this.f34580k = z;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f34581l = null;
        } else {
            this.f34581l = str10;
        }
    }

    public static SearchResultDeeplinkData a(SearchResultDeeplinkData searchResultDeeplinkData, String str, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            str = searchResultDeeplinkData.f34571a;
        }
        String str2 = searchResultDeeplinkData.b;
        String str3 = searchResultDeeplinkData.f34572c;
        String str4 = searchResultDeeplinkData.f34573d;
        String str5 = searchResultDeeplinkData.f34574e;
        String str6 = searchResultDeeplinkData.f34575f;
        Map map = searchResultDeeplinkData.f34576g;
        String str7 = searchResultDeeplinkData.f34577h;
        String str8 = searchResultDeeplinkData.f34578i;
        String str9 = searchResultDeeplinkData.f34579j;
        String str10 = searchResultDeeplinkData.f34581l;
        searchResultDeeplinkData.getClass();
        str2.getClass();
        map.getClass();
        return new SearchResultDeeplinkData(str, str2, str3, str4, str5, str6, map, str7, str8, str9, z, str10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchResultDeeplinkData)) {
            return false;
        }
        SearchResultDeeplinkData searchResultDeeplinkData = (SearchResultDeeplinkData) obj;
        return Intrinsics.e(this.f34571a, searchResultDeeplinkData.f34571a) && Intrinsics.e(this.b, searchResultDeeplinkData.b) && Intrinsics.e(this.f34572c, searchResultDeeplinkData.f34572c) && Intrinsics.e(this.f34573d, searchResultDeeplinkData.f34573d) && Intrinsics.e(this.f34574e, searchResultDeeplinkData.f34574e) && Intrinsics.e(this.f34575f, searchResultDeeplinkData.f34575f) && Intrinsics.e(this.f34576g, searchResultDeeplinkData.f34576g) && Intrinsics.e(this.f34577h, searchResultDeeplinkData.f34577h) && Intrinsics.e(this.f34578i, searchResultDeeplinkData.f34578i) && Intrinsics.e(this.f34579j, searchResultDeeplinkData.f34579j) && this.f34580k == searchResultDeeplinkData.f34580k && Intrinsics.e(this.f34581l, searchResultDeeplinkData.f34581l);
    }

    public final int hashCode() {
        String str = this.f34571a;
        int iB = defpackage.w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.f34572c;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34573d;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34574e;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f34575f;
        int iD = androidx.activity.a.d(this.f34576g, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.f34577h;
        int iHashCode4 = (iD + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f34578i;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f34579j;
        int iC = defpackage.w.c((iHashCode5 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.f34580k);
        String str9 = this.f34581l;
        return iC + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchResultDeeplinkData(trackingId=", this.f34571a, ", submitAction=", this.b, ", metadata=");
        androidx.compose.ui.unit.a.z(sbW, this.f34572c, ", trySpellCorrection=", this.f34573d, ", category=");
        androidx.compose.ui.unit.a.z(sbW, this.f34574e, ", searchOperation=", this.f34575f, ", metadataMap=");
        sbW.append(this.f34576g);
        sbW.append(", entityType=");
        sbW.append(this.f34577h);
        sbW.append(", tabId=");
        androidx.compose.ui.unit.a.z(sbW, this.f34578i, ", appliedFilters=", this.f34579j, ", aiSearch=");
        sbW.append(this.f34580k);
        sbW.append(", guidedFacets=");
        sbW.append(this.f34581l);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34571a);
        parcel.writeString(this.b);
        parcel.writeString(this.f34572c);
        parcel.writeString(this.f34573d);
        parcel.writeString(this.f34574e);
        parcel.writeString(this.f34575f);
        Map map = this.f34576g;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        }
        parcel.writeString(this.f34577h);
        parcel.writeString(this.f34578i);
        parcel.writeString(this.f34579j);
        parcel.writeInt(this.f34580k ? 1 : 0);
        parcel.writeString(this.f34581l);
    }

    public SearchResultDeeplinkData(String str, String str2, String str3, String str4, String str5, String str6, Map map, String str7, String str8, String str9, boolean z, String str10) {
        str2.getClass();
        this.f34571a = str;
        this.b = str2;
        this.f34572c = str3;
        this.f34573d = str4;
        this.f34574e = str5;
        this.f34575f = str6;
        this.f34576g = map;
        this.f34577h = str7;
        this.f34578i = str8;
        this.f34579j = str9;
        this.f34580k = z;
        this.f34581l = str10;
    }
}
