package in.swiggy.android.tejas.feature.order.model.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR(\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b/\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/DashStoreInfo;", "Landroid/os/Parcelable;", "", "name", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", EntityTileTextContainer.AREA, "b", "setArea", "address", "a", "setAddress", "imageId", "getImageId", "setImageId", "", "id", "Ljava/lang/Long;", "e", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, "f", "setLocality", "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "g", "()Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;", "setLocation", "(Lin/swiggy/android/tejas/feature/order/model/network/DashLocation;)V", "storeType", "i", "setStoreType", "", "Lin/swiggy/android/tejas/feature/order/model/network/DashStoreCategoryInfo;", in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, "Ljava/util/List;", "c", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "", "isPartner", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setPartner", "(Ljava/lang/Boolean;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DashStoreInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DashStoreInfo> CREATOR = new a();

    @SerializedName("address")
    private String address;

    @SerializedName(EntityTileTextContainer.AREA)
    private String area;

    @SerializedName(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY)
    @NotNull
    private List<DashStoreCategoryInfo> categories;

    @SerializedName("id")
    private Long id;

    @SerializedName("imageId")
    private String imageId;

    @SerializedName("partner")
    private Boolean isPartner;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY)
    private String locality;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private DashLocation location;

    @SerializedName("name")
    private String name;

    @SerializedName("storeType")
    private String storeType;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            Boolean boolValueOf = null;
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string5 = parcel.readString();
            DashLocation dashLocationCreateFromParcel = parcel.readInt() == 0 ? null : DashLocation.CREATOR.createFromParcel(parcel);
            String string6 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = com.swiggy.gandalf.widgets.v2.h.a(DashStoreCategoryInfo.CREATOR, parcel, arrayList, iA, 1);
            }
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new DashStoreInfo(string, string2, string3, string4, lValueOf, string5, dashLocationCreateFromParcel, string6, arrayList, boolValueOf);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DashStoreInfo[i2];
        }
    }

    public DashStoreInfo(String str, String str2, String str3, String str4, Long l2, String str5, DashLocation dashLocation, String str6, ArrayList arrayList, Boolean bool) {
        this.name = str;
        this.area = str2;
        this.address = str3;
        this.imageId = str4;
        this.id = l2;
        this.locality = str5;
        this.location = dashLocation;
        this.storeType = str6;
        this.categories = arrayList;
        this.isPartner = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getCategories() {
        return this.categories;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DashStoreInfo)) {
            return false;
        }
        DashStoreInfo dashStoreInfo = (DashStoreInfo) obj;
        return Intrinsics.e(this.name, dashStoreInfo.name) && Intrinsics.e(this.area, dashStoreInfo.area) && Intrinsics.e(this.address, dashStoreInfo.address) && Intrinsics.e(this.imageId, dashStoreInfo.imageId) && Intrinsics.e(this.id, dashStoreInfo.id) && Intrinsics.e(this.locality, dashStoreInfo.locality) && Intrinsics.e(this.location, dashStoreInfo.location) && Intrinsics.e(this.storeType, dashStoreInfo.storeType) && Intrinsics.e(this.categories, dashStoreInfo.categories) && Intrinsics.e(this.isPartner, dashStoreInfo.isPartner);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLocality() {
        return this.locality;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final DashLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.area;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.address;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.id;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.locality;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        DashLocation dashLocation = this.location;
        int iHashCode7 = (iHashCode6 + (dashLocation == null ? 0 : dashLocation.hashCode())) * 31;
        String str6 = this.storeType;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.categories);
        Boolean bool = this.isPartner;
        return iD + (bool != null ? bool.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getStoreType() {
        return this.storeType;
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.area;
        String str3 = this.address;
        String str4 = this.imageId;
        Long l2 = this.id;
        String str5 = this.locality;
        DashLocation dashLocation = this.location;
        String str6 = this.storeType;
        List<DashStoreCategoryInfo> list = this.categories;
        Boolean bool = this.isPartner;
        StringBuilder sbW = w.w("DashStoreInfo(name=", str, ", area=", str2, ", address=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", imageId=", str4, ", id=");
        sbW.append(l2);
        sbW.append(", locality=");
        sbW.append(str5);
        sbW.append(", location=");
        sbW.append(dashLocation);
        sbW.append(", storeType=");
        sbW.append(str6);
        sbW.append(", categories=");
        sbW.append(list);
        sbW.append(", isPartner=");
        sbW.append(bool);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.name);
        parcel.writeString(this.area);
        parcel.writeString(this.address);
        parcel.writeString(this.imageId);
        Long l2 = this.id;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        parcel.writeString(this.locality);
        DashLocation dashLocation = this.location;
        if (dashLocation == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dashLocation.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.storeType);
        Iterator itR = x0.r(this.categories, parcel);
        while (itR.hasNext()) {
            ((DashStoreCategoryInfo) itR.next()).writeToParcel(parcel, i2);
        }
        Boolean bool = this.isPartner;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
    }

    public DashStoreInfo() {
        this(null, null, null, null, null, null, null, null, new ArrayList(), null);
    }
}
