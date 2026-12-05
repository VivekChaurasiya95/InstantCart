package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010-\u001a\u00020\rJ\u0006\u0010.\u001a\u00020\rJ\u0006\u0010/\u001a\u00020\rJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010C\u001a\u00020\u0014HÆ\u0003J\u0015\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0016HÆ\u0003J£\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0016HÆ\u0001J\u0006\u0010F\u001a\u00020GJ\u0013\u0010H\u001a\u00020\r2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020GHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001J\u0016\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020GR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010#R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R!\u00100\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u0006R"}, d2 = {"Lin/swiggy/android/addresskit/models/AddressFormConfig;", "Landroid/os/Parcelable;", "addressJson", "", "addressId", "businessLine", "Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "source", "googlePlaceId", "searchedLocationUiDataConfiguration", "Lin/swiggy/android/addresskit/models/SearchedLocationUiDataConfiguration;", "placeType", "isEditMode", "", "uuid", "movieBeamContext", "Lin/swiggy/android/addresskit/models/MovieBeamAddressContext;", "initialFocusField", "Lin/swiggy/android/addresskit/models/AddressFormFocusField;", "formConfiguration", "Lin/swiggy/android/addresskit/models/AddressFormConfiguration;", "extraParams", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/commons/utils/imageutil/BusinessLine;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/addresskit/models/SearchedLocationUiDataConfiguration;Ljava/lang/String;ZLjava/lang/String;Lin/swiggy/android/addresskit/models/MovieBeamAddressContext;Lin/swiggy/android/addresskit/models/AddressFormFocusField;Lin/swiggy/android/addresskit/models/AddressFormConfiguration;Ljava/util/Map;)V", "getAddressJson", "()Ljava/lang/String;", "getAddressId", "getBusinessLine", "()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", "getSource", "getGooglePlaceId", "getSearchedLocationUiDataConfiguration", "()Lin/swiggy/android/addresskit/models/SearchedLocationUiDataConfiguration;", "getPlaceType", "()Z", "getUuid", "getMovieBeamContext", "()Lin/swiggy/android/addresskit/models/MovieBeamAddressContext;", "getInitialFocusField", "()Lin/swiggy/android/addresskit/models/AddressFormFocusField;", "getFormConfiguration", "()Lin/swiggy/android/addresskit/models/AddressFormConfiguration;", "getExtraParams", "()Ljava/util/Map;", "isPostOrderJourney", "isOFOJourney", "isMovieBeamFlow", "address", "Lin/swiggy/android/tejas/feature/address/model/Address;", "getAddress$annotations", "()V", "getAddress", "()Lin/swiggy/android/tejas/feature/address/model/Address;", "address$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddressFormConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressFormConfig> CREATOR = new Creator();

    /* JADX INFO: renamed from: address$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy address;
    private final String addressId;

    @NotNull
    private final String addressJson;

    @NotNull
    private final BusinessLine businessLine;

    @NotNull
    private final Map<String, String> extraParams;

    @NotNull
    private final AddressFormConfiguration formConfiguration;
    private final String googlePlaceId;
    private final AddressFormFocusField initialFocusField;
    private final boolean isEditMode;
    private final MovieBeamAddressContext movieBeamContext;
    private final String placeType;
    private final SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration;

    @NotNull
    private final String source;

    @NotNull
    private final String uuid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<AddressFormConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressFormConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            BusinessLine businessLineValueOf = BusinessLine.valueOf(parcel.readString());
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            SearchedLocationUiDataConfiguration searchedLocationUiDataConfigurationCreateFromParcel = parcel.readInt() == 0 ? null : SearchedLocationUiDataConfiguration.CREATOR.createFromParcel(parcel);
            AddressFormFocusField addressFormFocusFieldValueOf = null;
            String string5 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            String string6 = parcel.readString();
            MovieBeamAddressContext movieBeamAddressContextCreateFromParcel = parcel.readInt() == 0 ? null : MovieBeamAddressContext.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                addressFormFocusFieldValueOf = AddressFormFocusField.valueOf(parcel.readString());
            }
            AddressFormConfiguration addressFormConfigurationCreateFromParcel = AddressFormConfiguration.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            int i3 = 0;
            LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
            while (i3 != i2) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
                i3++;
                string = string;
            }
            return new AddressFormConfig(string, string2, businessLineValueOf, string3, string4, searchedLocationUiDataConfigurationCreateFromParcel, string5, z, string6, movieBeamAddressContextCreateFromParcel, addressFormFocusFieldValueOf, addressFormConfigurationCreateFromParcel, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AddressFormConfig[] newArray(int i2) {
            return new AddressFormConfig[i2];
        }
    }

    public /* synthetic */ AddressFormConfig(String str, String str2, BusinessLine businessLine, String str3, String str4, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str5, boolean z, String str6, MovieBeamAddressContext movieBeamAddressContext, AddressFormFocusField addressFormFocusField, AddressFormConfiguration addressFormConfiguration, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? BusinessLine.Food : businessLine, str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : searchedLocationUiDataConfiguration, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? androidx.compose.ui.unit.a.g() : str6, (i2 & 512) != 0 ? null : movieBeamAddressContext, (i2 & 1024) != 0 ? null : addressFormFocusField, (i2 & Barcode.FORMAT_PDF417) != 0 ? new AddressFormConfiguration(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null) : addressFormConfiguration, (i2 & 4096) != 0 ? p0.c() : map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Address address_delegate$lambda$0(AddressFormConfig addressFormConfig) {
        return (Address) m.t().a(addressFormConfig.addressJson, Address.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressFormConfig copy$default(AddressFormConfig addressFormConfig, String str, String str2, BusinessLine businessLine, String str3, String str4, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str5, boolean z, String str6, MovieBeamAddressContext movieBeamAddressContext, AddressFormFocusField addressFormFocusField, AddressFormConfiguration addressFormConfiguration, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = addressFormConfig.addressJson;
        }
        return addressFormConfig.copy(str, (i2 & 2) != 0 ? addressFormConfig.addressId : str2, (i2 & 4) != 0 ? addressFormConfig.businessLine : businessLine, (i2 & 8) != 0 ? addressFormConfig.source : str3, (i2 & 16) != 0 ? addressFormConfig.googlePlaceId : str4, (i2 & 32) != 0 ? addressFormConfig.searchedLocationUiDataConfiguration : searchedLocationUiDataConfiguration, (i2 & 64) != 0 ? addressFormConfig.placeType : str5, (i2 & 128) != 0 ? addressFormConfig.isEditMode : z, (i2 & 256) != 0 ? addressFormConfig.uuid : str6, (i2 & 512) != 0 ? addressFormConfig.movieBeamContext : movieBeamAddressContext, (i2 & 1024) != 0 ? addressFormConfig.initialFocusField : addressFormFocusField, (i2 & Barcode.FORMAT_PDF417) != 0 ? addressFormConfig.formConfiguration : addressFormConfiguration, (i2 & 4096) != 0 ? addressFormConfig.extraParams : map);
    }

    public static /* synthetic */ void getAddress$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressJson() {
        return this.addressJson;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MovieBeamAddressContext getMovieBeamContext() {
        return this.movieBeamContext;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AddressFormFocusField getInitialFocusField() {
        return this.initialFocusField;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AddressFormConfiguration getFormConfiguration() {
        return this.formConfiguration;
    }

    @NotNull
    public final Map<String, String> component13() {
        return this.extraParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BusinessLine getBusinessLine() {
        return this.businessLine;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGooglePlaceId() {
        return this.googlePlaceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SearchedLocationUiDataConfiguration getSearchedLocationUiDataConfiguration() {
        return this.searchedLocationUiDataConfiguration;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlaceType() {
        return this.placeType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsEditMode() {
        return this.isEditMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    public final AddressFormConfig copy(@NotNull String addressJson, String addressId, @NotNull BusinessLine businessLine, @NotNull String source, String googlePlaceId, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String placeType, boolean isEditMode, @NotNull String uuid, MovieBeamAddressContext movieBeamContext, AddressFormFocusField initialFocusField, @NotNull AddressFormConfiguration formConfiguration, @NotNull Map<String, String> extraParams) {
        addressJson.getClass();
        businessLine.getClass();
        source.getClass();
        uuid.getClass();
        formConfiguration.getClass();
        extraParams.getClass();
        return new AddressFormConfig(addressJson, addressId, businessLine, source, googlePlaceId, searchedLocationUiDataConfiguration, placeType, isEditMode, uuid, movieBeamContext, initialFocusField, formConfiguration, extraParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressFormConfig)) {
            return false;
        }
        AddressFormConfig addressFormConfig = (AddressFormConfig) other;
        return Intrinsics.e(this.addressJson, addressFormConfig.addressJson) && Intrinsics.e(this.addressId, addressFormConfig.addressId) && this.businessLine == addressFormConfig.businessLine && Intrinsics.e(this.source, addressFormConfig.source) && Intrinsics.e(this.googlePlaceId, addressFormConfig.googlePlaceId) && Intrinsics.e(this.searchedLocationUiDataConfiguration, addressFormConfig.searchedLocationUiDataConfiguration) && Intrinsics.e(this.placeType, addressFormConfig.placeType) && this.isEditMode == addressFormConfig.isEditMode && Intrinsics.e(this.uuid, addressFormConfig.uuid) && Intrinsics.e(this.movieBeamContext, addressFormConfig.movieBeamContext) && this.initialFocusField == addressFormConfig.initialFocusField && Intrinsics.e(this.formConfiguration, addressFormConfig.formConfiguration) && Intrinsics.e(this.extraParams, addressFormConfig.extraParams);
    }

    @NotNull
    public final Address getAddress() {
        Object f87262a = this.address.getF87262a();
        f87262a.getClass();
        return (Address) f87262a;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    @NotNull
    public final String getAddressJson() {
        return this.addressJson;
    }

    @NotNull
    public final BusinessLine getBusinessLine() {
        return this.businessLine;
    }

    @NotNull
    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    @NotNull
    public final AddressFormConfiguration getFormConfiguration() {
        return this.formConfiguration;
    }

    public final String getGooglePlaceId() {
        return this.googlePlaceId;
    }

    public final AddressFormFocusField getInitialFocusField() {
        return this.initialFocusField;
    }

    public final MovieBeamAddressContext getMovieBeamContext() {
        return this.movieBeamContext;
    }

    public final String getPlaceType() {
        return this.placeType;
    }

    public final SearchedLocationUiDataConfiguration getSearchedLocationUiDataConfiguration() {
        return this.searchedLocationUiDataConfiguration;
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
        int iHashCode = this.addressJson.hashCode() * 31;
        String str = this.addressId;
        int iB = w.b((this.businessLine.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.source);
        String str2 = this.googlePlaceId;
        int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.searchedLocationUiDataConfiguration;
        int iHashCode3 = (iHashCode2 + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31;
        String str3 = this.placeType;
        int iB2 = w.b(w.c((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.isEditMode), 31, this.uuid);
        MovieBeamAddressContext movieBeamAddressContext = this.movieBeamContext;
        int iHashCode4 = (iB2 + (movieBeamAddressContext == null ? 0 : movieBeamAddressContext.hashCode())) * 31;
        AddressFormFocusField addressFormFocusField = this.initialFocusField;
        int iHashCode5 = addressFormFocusField != null ? addressFormFocusField.hashCode() : 0;
        return this.extraParams.hashCode() + ((this.formConfiguration.hashCode() + ((iHashCode4 + iHashCode5) * 31)) * 31);
    }

    public final boolean isEditMode() {
        return this.isEditMode;
    }

    public final boolean isMovieBeamFlow() {
        return this.movieBeamContext != null;
    }

    public final boolean isOFOJourney() {
        return Intrinsics.e(this.source, "ofo-add-shared-address");
    }

    public final boolean isPostOrderJourney() {
        return Intrinsics.e(this.source, "track");
    }

    @NotNull
    public String toString() {
        String str = this.addressJson;
        String str2 = this.addressId;
        BusinessLine businessLine = this.businessLine;
        String str3 = this.source;
        String str4 = this.googlePlaceId;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.searchedLocationUiDataConfiguration;
        String str5 = this.placeType;
        boolean z = this.isEditMode;
        String str6 = this.uuid;
        MovieBeamAddressContext movieBeamAddressContext = this.movieBeamContext;
        AddressFormFocusField addressFormFocusField = this.initialFocusField;
        AddressFormConfiguration addressFormConfiguration = this.formConfiguration;
        Map<String, String> map = this.extraParams;
        StringBuilder sbW = w.w("AddressFormConfig(addressJson=", str, ", addressId=", str2, ", businessLine=");
        sbW.append(businessLine);
        sbW.append(", source=");
        sbW.append(str3);
        sbW.append(", googlePlaceId=");
        sbW.append(str4);
        sbW.append(", searchedLocationUiDataConfiguration=");
        sbW.append(searchedLocationUiDataConfiguration);
        sbW.append(", placeType=");
        androidx.compose.ui.unit.a.A(sbW, str5, ", isEditMode=", z, ", uuid=");
        sbW.append(str6);
        sbW.append(", movieBeamContext=");
        sbW.append(movieBeamAddressContext);
        sbW.append(", initialFocusField=");
        sbW.append(addressFormFocusField);
        sbW.append(", formConfiguration=");
        sbW.append(addressFormConfiguration);
        sbW.append(", extraParams=");
        return a1.n(sbW, map, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.addressJson);
        dest.writeString(this.addressId);
        dest.writeString(this.businessLine.name());
        dest.writeString(this.source);
        dest.writeString(this.googlePlaceId);
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.searchedLocationUiDataConfiguration;
        if (searchedLocationUiDataConfiguration == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            searchedLocationUiDataConfiguration.writeToParcel(dest, flags);
        }
        dest.writeString(this.placeType);
        dest.writeInt(this.isEditMode ? 1 : 0);
        dest.writeString(this.uuid);
        MovieBeamAddressContext movieBeamAddressContext = this.movieBeamContext;
        if (movieBeamAddressContext == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            movieBeamAddressContext.writeToParcel(dest, flags);
        }
        AddressFormFocusField addressFormFocusField = this.initialFocusField;
        if (addressFormFocusField == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(addressFormFocusField.name());
        }
        this.formConfiguration.writeToParcel(dest, flags);
        Map<String, String> map = this.extraParams;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public AddressFormConfig(@NotNull String str, String str2, @NotNull BusinessLine businessLine, @NotNull String str3, String str4, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str5, boolean z, @NotNull String str6, MovieBeamAddressContext movieBeamAddressContext, AddressFormFocusField addressFormFocusField, @NotNull AddressFormConfiguration addressFormConfiguration, @NotNull Map<String, String> map) {
        str.getClass();
        businessLine.getClass();
        str3.getClass();
        str6.getClass();
        addressFormConfiguration.getClass();
        map.getClass();
        this.addressJson = str;
        this.addressId = str2;
        this.businessLine = businessLine;
        this.source = str3;
        this.googlePlaceId = str4;
        this.searchedLocationUiDataConfiguration = searchedLocationUiDataConfiguration;
        this.placeType = str5;
        this.isEditMode = z;
        this.uuid = str6;
        this.movieBeamContext = movieBeamAddressContext;
        this.initialFocusField = addressFormFocusField;
        this.formConfiguration = addressFormConfiguration;
        this.extraParams = map;
        this.address = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 3));
    }
}
