package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.swiggy.android.nudgeFramework.Nudge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u001fJ\u0006\u0010\"\u001a\u00020\u001fJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0006\u0010,\u001a\u00020-J\u0013\u0010.\u001a\u00020\u001f2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u00020-HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011¨\u00068"}, d2 = {"Lin/swiggy/android/addresskit/models/AddressPageMetaData;", "Landroid/os/Parcelable;", "source", "", "addressId", "address", "googlePlaceId", "searchedLocationData", "Lin/swiggy/android/addresskit/models/SearchedLocationUiDataConfiguration;", "smartNudge", "Lin/swiggy/android/nudgeFramework/Nudge;", "entryPoint", "Lin/swiggy/android/addresskit/models/EntryType;", "uuid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/addresskit/models/SearchedLocationUiDataConfiguration;Lin/swiggy/android/nudgeFramework/Nudge;Lin/swiggy/android/addresskit/models/EntryType;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getAddressId", "getAddress", "getGooglePlaceId", "getSearchedLocationData", "()Lin/swiggy/android/addresskit/models/SearchedLocationUiDataConfiguration;", "getSmartNudge", "()Lin/swiggy/android/nudgeFramework/Nudge;", "getEntryPoint", "()Lin/swiggy/android/addresskit/models/EntryType;", "setEntryPoint", "(Lin/swiggy/android/addresskit/models/EntryType;)V", "getUuid", "isEditMode", "", "isAddMode", "isSelectMode", "isModifyMode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddressPageMetaData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressPageMetaData> CREATOR = new Creator();
    private final String address;
    private final String addressId;

    @NotNull
    private EntryType entryPoint;
    private final String googlePlaceId;
    private final SearchedLocationUiDataConfiguration searchedLocationData;
    private final Nudge smartNudge;

    @NotNull
    private final String source;

    @NotNull
    private final String uuid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<AddressPageMetaData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressPageMetaData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AddressPageMetaData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : SearchedLocationUiDataConfiguration.CREATOR.createFromParcel(parcel), (Nudge) parcel.readParcelable(AddressPageMetaData.class.getClassLoader()), EntryType.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressPageMetaData[] newArray(int i2) {
            return new AddressPageMetaData[i2];
        }
    }

    public /* synthetic */ AddressPageMetaData(String str, String str2, String str3, String str4, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, Nudge nudge, EntryType entryType, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : searchedLocationUiDataConfiguration, (i2 & 32) != 0 ? null : nudge, entryType, (i2 & 128) != 0 ? androidx.compose.ui.unit.a.g() : str5);
    }

    public static /* synthetic */ AddressPageMetaData copy$default(AddressPageMetaData addressPageMetaData, String str, String str2, String str3, String str4, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, Nudge nudge, EntryType entryType, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressPageMetaData.source;
        }
        if ((i2 & 2) != 0) {
            str2 = addressPageMetaData.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = addressPageMetaData.address;
        }
        if ((i2 & 8) != 0) {
            str4 = addressPageMetaData.googlePlaceId;
        }
        if ((i2 & 16) != 0) {
            searchedLocationUiDataConfiguration = addressPageMetaData.searchedLocationData;
        }
        if ((i2 & 32) != 0) {
            nudge = addressPageMetaData.smartNudge;
        }
        if ((i2 & 64) != 0) {
            entryType = addressPageMetaData.entryPoint;
        }
        if ((i2 & 128) != 0) {
            str5 = addressPageMetaData.uuid;
        }
        EntryType entryType2 = entryType;
        String str6 = str5;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration2 = searchedLocationUiDataConfiguration;
        Nudge nudge2 = nudge;
        return addressPageMetaData.copy(str, str2, str3, str4, searchedLocationUiDataConfiguration2, nudge2, entryType2, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGooglePlaceId() {
        return this.googlePlaceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SearchedLocationUiDataConfiguration getSearchedLocationData() {
        return this.searchedLocationData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Nudge getSmartNudge() {
        return this.smartNudge;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final EntryType getEntryPoint() {
        return this.entryPoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    public final AddressPageMetaData copy(@NotNull String source, String addressId, String address, String googlePlaceId, SearchedLocationUiDataConfiguration searchedLocationData, Nudge smartNudge, @NotNull EntryType entryPoint, @NotNull String uuid) {
        source.getClass();
        entryPoint.getClass();
        uuid.getClass();
        return new AddressPageMetaData(source, addressId, address, googlePlaceId, searchedLocationData, smartNudge, entryPoint, uuid);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressPageMetaData)) {
            return false;
        }
        AddressPageMetaData addressPageMetaData = (AddressPageMetaData) other;
        return Intrinsics.e(this.source, addressPageMetaData.source) && Intrinsics.e(this.addressId, addressPageMetaData.addressId) && Intrinsics.e(this.address, addressPageMetaData.address) && Intrinsics.e(this.googlePlaceId, addressPageMetaData.googlePlaceId) && Intrinsics.e(this.searchedLocationData, addressPageMetaData.searchedLocationData) && Intrinsics.e(this.smartNudge, addressPageMetaData.smartNudge) && this.entryPoint == addressPageMetaData.entryPoint && Intrinsics.e(this.uuid, addressPageMetaData.uuid);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    @NotNull
    public final EntryType getEntryPoint() {
        return this.entryPoint;
    }

    public final String getGooglePlaceId() {
        return this.googlePlaceId;
    }

    public final SearchedLocationUiDataConfiguration getSearchedLocationData() {
        return this.searchedLocationData;
    }

    public final Nudge getSmartNudge() {
        return this.smartNudge;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = this.source.hashCode() * 31;
        String str = this.addressId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.address;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.googlePlaceId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.searchedLocationData;
        int iHashCode5 = (iHashCode4 + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31;
        Nudge nudge = this.smartNudge;
        int iHashCode6 = nudge != null ? nudge.hashCode() : 0;
        return this.uuid.hashCode() + ((this.entryPoint.hashCode() + ((iHashCode5 + iHashCode6) * 31)) * 31);
    }

    public final boolean isAddMode() {
        return this.entryPoint == EntryType.ADD_ADDRESS;
    }

    public final boolean isEditMode() {
        return this.entryPoint == EntryType.EDIT_ADDRESS;
    }

    public final boolean isModifyMode() {
        return this.entryPoint == EntryType.MODIFY_ADDRESS;
    }

    public final boolean isSelectMode() {
        return this.entryPoint == EntryType.SELECT_ADDRESS;
    }

    public final void setEntryPoint(@NotNull EntryType entryType) {
        entryType.getClass();
        this.entryPoint = entryType;
    }

    @NotNull
    public String toString() {
        String str = this.source;
        String str2 = this.addressId;
        String str3 = this.address;
        String str4 = this.googlePlaceId;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.searchedLocationData;
        Nudge nudge = this.smartNudge;
        EntryType entryType = this.entryPoint;
        String str5 = this.uuid;
        StringBuilder sbW = w.w("AddressPageMetaData(source=", str, ", addressId=", str2, ", address=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", googlePlaceId=", str4, ", searchedLocationData=");
        sbW.append(searchedLocationUiDataConfiguration);
        sbW.append(", smartNudge=");
        sbW.append(nudge);
        sbW.append(", entryPoint=");
        sbW.append(entryType);
        sbW.append(", uuid=");
        sbW.append(str5);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.source);
        dest.writeString(this.addressId);
        dest.writeString(this.address);
        dest.writeString(this.googlePlaceId);
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.searchedLocationData;
        if (searchedLocationUiDataConfiguration == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            searchedLocationUiDataConfiguration.writeToParcel(dest, flags);
        }
        dest.writeParcelable(this.smartNudge, flags);
        this.entryPoint.writeToParcel(dest, flags);
        dest.writeString(this.uuid);
    }

    public AddressPageMetaData(@NotNull String str, String str2, String str3, String str4, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, Nudge nudge, @NotNull EntryType entryType, @NotNull String str5) {
        str.getClass();
        entryType.getClass();
        str5.getClass();
        this.source = str;
        this.addressId = str2;
        this.address = str3;
        this.googlePlaceId = str4;
        this.searchedLocationData = searchedLocationUiDataConfiguration;
        this.smartNudge = nudge;
        this.entryPoint = entryType;
        this.uuid = str5;
    }
}
