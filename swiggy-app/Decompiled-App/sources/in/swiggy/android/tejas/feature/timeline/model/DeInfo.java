package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/DeInfo;", "Landroid/os/Parcelable;", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, "f", "setMobile", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "c", "setImage", "", "eta", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "setEta", "(Ljava/lang/Integer;)V", "altMobile", "a", "setAltMobile", "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "e", "()Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "setLocation", "(Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DeInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DeInfo> CREATOR = new a();

    @SerializedName("alt_mobile")
    private String altMobile;

    @SerializedName("eta")
    private Integer eta;

    @SerializedName("image_url")
    private String image;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private DashLocation location;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    private String mobile;

    @SerializedName("name")
    private String name;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DeInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? DashLocation.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DeInfo[i2];
        }
    }

    public DeInfo(String str, String str2, String str3, Integer num, String str4, DashLocation dashLocation) {
        this.name = str;
        this.mobile = str2;
        this.image = str3;
        this.eta = num;
        this.altMobile = str4;
        this.location = dashLocation;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAltMobile() {
        return this.altMobile;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getEta() {
        return this.eta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final DashLocation getLocation() {
        return this.location;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeInfo)) {
            return false;
        }
        DeInfo deInfo = (DeInfo) obj;
        return Intrinsics.e(this.name, deInfo.name) && Intrinsics.e(this.mobile, deInfo.mobile) && Intrinsics.e(this.image, deInfo.image) && Intrinsics.e(this.eta, deInfo.eta) && Intrinsics.e(this.altMobile, deInfo.altMobile) && Intrinsics.e(this.location, deInfo.location);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mobile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.image;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.eta;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.altMobile;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DashLocation dashLocation = this.location;
        return iHashCode5 + (dashLocation != null ? dashLocation.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.mobile;
        String str3 = this.image;
        Integer num = this.eta;
        String str4 = this.altMobile;
        DashLocation dashLocation = this.location;
        StringBuilder sbW = w.w("DeInfo(name=", str, ", mobile=", str2, ", image=");
        androidx.activity.a.y(num, str3, ", eta=", ", altMobile=", sbW);
        sbW.append(str4);
        sbW.append(", location=");
        sbW.append(dashLocation);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.name);
        parcel.writeString(this.mobile);
        parcel.writeString(this.image);
        Integer num = this.eta;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        parcel.writeString(this.altMobile);
        DashLocation dashLocation = this.location;
        if (dashLocation == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashLocation.writeToParcel(parcel, i2);
        }
    }

    public DeInfo() {
        this(null, null, null, null, null, null);
    }
}
