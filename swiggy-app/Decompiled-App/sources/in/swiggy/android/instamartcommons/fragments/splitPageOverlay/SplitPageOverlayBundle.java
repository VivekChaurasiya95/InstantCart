package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/instamartcommons/fragments/splitPageOverlay/SplitPageOverlayBundle;", "Landroid/os/Parcelable;", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SplitPageOverlayBundle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SplitPageOverlayBundle> CREATOR = new com.google.android.material.internal.f(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55065a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f55068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f55069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f55070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f55071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f55072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f55073j;

    public SplitPageOverlayBundle(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, String str7, String str8, HashMap map) {
        androidx.compose.ui.unit.a.u(str, str7, str8);
        this.f55065a = str;
        this.b = str2;
        this.f55066c = str3;
        this.f55067d = str4;
        this.f55068e = str5;
        this.f55069f = str6;
        this.f55070g = arrayList;
        this.f55071h = str7;
        this.f55072i = str8;
        this.f55073j = map;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF55071h() {
        return this.f55071h;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitPageOverlayBundle)) {
            return false;
        }
        SplitPageOverlayBundle splitPageOverlayBundle = (SplitPageOverlayBundle) obj;
        return Intrinsics.e(this.f55065a, splitPageOverlayBundle.f55065a) && Intrinsics.e(this.b, splitPageOverlayBundle.b) && Intrinsics.e(this.f55066c, splitPageOverlayBundle.f55066c) && Intrinsics.e(this.f55067d, splitPageOverlayBundle.f55067d) && Intrinsics.e(this.f55068e, splitPageOverlayBundle.f55068e) && Intrinsics.e(this.f55069f, splitPageOverlayBundle.f55069f) && Intrinsics.e(this.f55070g, splitPageOverlayBundle.f55070g) && Intrinsics.e(this.f55071h, splitPageOverlayBundle.f55071h) && Intrinsics.e(this.f55072i, splitPageOverlayBundle.f55072i) && Intrinsics.e(this.f55073j, splitPageOverlayBundle.f55073j);
    }

    public final int hashCode() {
        int iHashCode = this.f55065a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f55066c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f55067d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f55068e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f55069f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ArrayList arrayList = this.f55070g;
        int iB = w.b(w.b((iHashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31, 31, this.f55071h), 31, this.f55072i);
        HashMap map = this.f55073j;
        return iB + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SplitPageOverlayBundle(pageType=", this.f55065a, ", themeId=", this.b, ", query=");
        androidx.compose.ui.unit.a.z(sbW, this.f55066c, ", categoryId=", this.f55067d, ", enrichedUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f55068e, ", ygtiTabVal=", this.f55069f, ", parentData=");
        sbW.append(this.f55070g);
        sbW.append(", screenName=");
        sbW.append(this.f55071h);
        sbW.append(", source=");
        sbW.append(this.f55072i);
        sbW.append(", parentAnalyticsData=");
        sbW.append(this.f55073j);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f55065a);
        parcel.writeString(this.b);
        parcel.writeString(this.f55066c);
        parcel.writeString(this.f55067d);
        parcel.writeString(this.f55068e);
        parcel.writeString(this.f55069f);
        ArrayList<HashMap> arrayList = this.f55070g;
        if (arrayList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(arrayList.size());
            for (HashMap map : arrayList) {
                parcel.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    parcel.writeString((String) entry.getKey());
                    parcel.writeString((String) entry.getValue());
                }
            }
        }
        parcel.writeString(this.f55071h);
        parcel.writeString(this.f55072i);
        HashMap map2 = this.f55073j;
        if (map2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map2.size());
        for (Map.Entry entry2 : map2.entrySet()) {
            parcel.writeString((String) entry2.getKey());
            parcel.writeString((String) entry2.getValue());
        }
    }

    public /* synthetic */ SplitPageOverlayBundle(String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, String str7, String str8, HashMap map, int i2) {
        this(str, (i2 & 2) != 0 ? null : str2, str3, (i2 & 8) != 0 ? null : str4, str5, (i2 & 32) != 0 ? null : str6, arrayList, str7, str8, (i2 & 512) != 0 ? null : map);
    }
}
