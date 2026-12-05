package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/rdpmasthead/datamodels/AdditionalInfo;", "Landroid/os/Parcelable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdditionalInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AdditionalInfo> CREATOR = new in.swiggy.android.trackkit.models.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f81583a;
    public final DoTextInfoV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f81584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HalfCardDisplayType f81585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f81586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsDataModel f81587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CtaBlock f81588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f81589h;

    public AdditionalInfo(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3, ArrayList arrayList, HalfCardDisplayType halfCardDisplayType, ThemeType themeType, AnalyticsDataModel analyticsDataModel, CtaBlock ctaBlock, String str) {
        themeType.getClass();
        this.f81583a = doTextInfoV2;
        this.b = doTextInfoV3;
        this.f81584c = arrayList;
        this.f81585d = halfCardDisplayType;
        this.f81586e = themeType;
        this.f81587f = analyticsDataModel;
        this.f81588g = ctaBlock;
        this.f81589h = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdditionalInfo)) {
            return false;
        }
        AdditionalInfo additionalInfo = (AdditionalInfo) obj;
        return Intrinsics.e(this.f81583a, additionalInfo.f81583a) && Intrinsics.e(this.b, additionalInfo.b) && Intrinsics.e(this.f81584c, additionalInfo.f81584c) && this.f81585d == additionalInfo.f81585d && this.f81586e == additionalInfo.f81586e && Intrinsics.e(this.f81587f, additionalInfo.f81587f) && Intrinsics.e(this.f81588g, additionalInfo.f81588g) && Intrinsics.e(this.f81589h, additionalInfo.f81589h);
    }

    public final int hashCode() {
        DoTextInfoV2 doTextInfoV2 = this.f81583a;
        int iHashCode = (doTextInfoV2 == null ? 0 : doTextInfoV2.hashCode()) * 31;
        DoTextInfoV2 doTextInfoV3 = this.b;
        int iHashCode2 = (iHashCode + (doTextInfoV3 == null ? 0 : doTextInfoV3.hashCode())) * 31;
        List list = this.f81584c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        HalfCardDisplayType halfCardDisplayType = this.f81585d;
        int iHashCode4 = (this.f81586e.hashCode() + ((iHashCode3 + (halfCardDisplayType == null ? 0 : halfCardDisplayType.hashCode())) * 31)) * 31;
        AnalyticsDataModel analyticsDataModel = this.f81587f;
        int iHashCode5 = (iHashCode4 + (analyticsDataModel == null ? 0 : analyticsDataModel.hashCode())) * 31;
        CtaBlock ctaBlock = this.f81588g;
        int iHashCode6 = (iHashCode5 + (ctaBlock == null ? 0 : ctaBlock.hashCode())) * 31;
        String str = this.f81589h;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AdditionalInfo(title=" + this.f81583a + ", subTitle=" + this.b + ", contentBlock=" + this.f81584c + ", displayType=" + this.f81585d + ", theme=" + this.f81586e + ", analytics=" + this.f81587f + ", cta=" + this.f81588g + ", type=" + this.f81589h + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f81583a, i2);
        parcel.writeParcelable(this.b, i2);
        List list = this.f81584c;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((ContentBlockV2) itN.next()).writeToParcel(parcel, i2);
            }
        }
        HalfCardDisplayType halfCardDisplayType = this.f81585d;
        if (halfCardDisplayType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(halfCardDisplayType.name());
        }
        parcel.writeString(this.f81586e.name());
        AnalyticsDataModel analyticsDataModel = this.f81587f;
        if (analyticsDataModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            analyticsDataModel.writeToParcel(parcel, i2);
        }
        CtaBlock ctaBlock = this.f81588g;
        if (ctaBlock == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            ctaBlock.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.f81589h);
    }
}
