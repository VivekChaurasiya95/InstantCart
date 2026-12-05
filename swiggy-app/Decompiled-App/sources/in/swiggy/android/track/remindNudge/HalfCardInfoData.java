package in.swiggy.android.track.remindNudge;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/track/remindNudge/HalfCardInfoData;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/HalfCardSectionInfo;", "headerInfo", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/SubHeaderInfo;", "subHeaderInfo", "", "entityId", "ctaText", "deepLink", "", "loaderTimer", "<init>", "(Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/HalfCardSectionInfo;Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/SubHeaderInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HalfCardInfoData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HalfCardInfoData> CREATOR = new com.google.android.material.internal.e(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HalfCardSectionInfo f66388a;
    public final SubHeaderInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f66392f;

    public /* synthetic */ HalfCardInfoData(HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, String str, String str2, String str3, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : halfCardSectionInfo, (i2 & 2) != 0 ? null : subHeaderInfo, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : l2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfCardInfoData)) {
            return false;
        }
        HalfCardInfoData halfCardInfoData = (HalfCardInfoData) obj;
        return Intrinsics.e(this.f66388a, halfCardInfoData.f66388a) && Intrinsics.e(this.b, halfCardInfoData.b) && Intrinsics.e(this.f66389c, halfCardInfoData.f66389c) && Intrinsics.e(this.f66390d, halfCardInfoData.f66390d) && Intrinsics.e(this.f66391e, halfCardInfoData.f66391e) && Intrinsics.e(this.f66392f, halfCardInfoData.f66392f);
    }

    public final int hashCode() {
        HalfCardSectionInfo halfCardSectionInfo = this.f66388a;
        int iHashCode = (halfCardSectionInfo == null ? 0 : halfCardSectionInfo.hashCode()) * 31;
        SubHeaderInfo subHeaderInfo = this.b;
        int iHashCode2 = (iHashCode + (subHeaderInfo == null ? 0 : subHeaderInfo.hashCode())) * 31;
        String str = this.f66389c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66390d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66391e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.f66392f;
        return iHashCode5 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HalfCardInfoData(headerInfo=");
        sb.append(this.f66388a);
        sb.append(", subHeaderInfo=");
        sb.append(this.b);
        sb.append(", entityId=");
        androidx.compose.ui.unit.a.z(sb, this.f66389c, ", ctaText=", this.f66390d, ", deepLink=");
        sb.append(this.f66391e);
        sb.append(", loaderTimer=");
        sb.append(this.f66392f);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f66388a, i2);
        parcel.writeParcelable(this.b, i2);
        parcel.writeString(this.f66389c);
        parcel.writeString(this.f66390d);
        parcel.writeString(this.f66391e);
        Long l2 = this.f66392f;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
    }

    public HalfCardInfoData(HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, String str, String str2, String str3, Long l2) {
        this.f66388a = halfCardSectionInfo;
        this.b = subHeaderInfo;
        this.f66389c = str;
        this.f66390d = str2;
        this.f66391e = str3;
        this.f66392f = l2;
    }

    public HalfCardInfoData() {
        this(null, null, null, null, null, null, 63, null);
    }
}
