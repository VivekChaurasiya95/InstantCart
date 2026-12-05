package in.swiggy.android.dodineoutwidgets.viewmodels.offers.details;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.e;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/dodineoutwidgets/viewmodels/offers/details/DineoutOfferDetailsBottomSheetConfig;", "Landroid/os/Parcelable;", "do-dineout-widgets"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutOfferDetailsBottomSheetConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DineoutOfferDetailsBottomSheetConfig> CREATOR = new e(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46828a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f46832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f46833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f46834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BusinessLine f46835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AnalyticsData f46836j;

    public DineoutOfferDetailsBottomSheetConfig(String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, BusinessLine businessLine, AnalyticsData analyticsData) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str6.getClass();
        list.getClass();
        str7.getClass();
        businessLine.getClass();
        this.f46828a = str;
        this.b = str2;
        this.f46829c = str3;
        this.f46830d = str4;
        this.f46831e = str5;
        this.f46832f = str6;
        this.f46833g = list;
        this.f46834h = str7;
        this.f46835i = businessLine;
        this.f46836j = analyticsData;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DineoutOfferDetailsBottomSheetConfig)) {
            return false;
        }
        DineoutOfferDetailsBottomSheetConfig dineoutOfferDetailsBottomSheetConfig = (DineoutOfferDetailsBottomSheetConfig) obj;
        return Intrinsics.e(this.f46828a, dineoutOfferDetailsBottomSheetConfig.f46828a) && Intrinsics.e(this.b, dineoutOfferDetailsBottomSheetConfig.b) && Intrinsics.e(this.f46829c, dineoutOfferDetailsBottomSheetConfig.f46829c) && Intrinsics.e(this.f46830d, dineoutOfferDetailsBottomSheetConfig.f46830d) && Intrinsics.e(this.f46831e, dineoutOfferDetailsBottomSheetConfig.f46831e) && Intrinsics.e(this.f46832f, dineoutOfferDetailsBottomSheetConfig.f46832f) && Intrinsics.e(this.f46833g, dineoutOfferDetailsBottomSheetConfig.f46833g) && Intrinsics.e(this.f46834h, dineoutOfferDetailsBottomSheetConfig.f46834h) && this.f46835i == dineoutOfferDetailsBottomSheetConfig.f46835i && Intrinsics.e(this.f46836j, dineoutOfferDetailsBottomSheetConfig.f46836j);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f46828a.hashCode() * 31, 31, this.b), 31, this.f46829c);
        String str = this.f46830d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f46831e;
        int iHashCode2 = (this.f46835i.hashCode() + w.b(l.d(w.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f46832f), 31, this.f46833g), 31, this.f46834h)) * 31;
        AnalyticsData analyticsData = this.f46836j;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DineoutOfferDetailsBottomSheetConfig(title=", this.f46828a, ", description=", this.b, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f46829c, ", cta=", this.f46830d, ", deeplink=");
        androidx.compose.ui.unit.a.z(sbW, this.f46831e, ", tncTitle=", this.f46832f, ", tnc=");
        androidx.activity.a.B(sbW, this.f46833g, ", screenName=", this.f46834h, ", businessLine=");
        sbW.append(this.f46835i);
        sbW.append(", analyticsData=");
        sbW.append(this.f46836j);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f46828a);
        parcel.writeString(this.b);
        parcel.writeString(this.f46829c);
        parcel.writeString(this.f46830d);
        parcel.writeString(this.f46831e);
        parcel.writeString(this.f46832f);
        parcel.writeStringList(this.f46833g);
        parcel.writeString(this.f46834h);
        parcel.writeString(this.f46835i.name());
        parcel.writeParcelable(this.f46836j, i2);
    }
}
