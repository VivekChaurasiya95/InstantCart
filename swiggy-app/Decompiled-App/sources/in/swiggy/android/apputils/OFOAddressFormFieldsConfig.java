package in.swiggy.android.apputils;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/apputils/OFOAddressFormFieldsConfig;", "Lin/swiggy/android/apputils/ScreenConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OFOAddressFormFieldsConfig extends ScreenConfiguration {

    @NotNull
    public static final Parcelable.Creator<OFOAddressFormFieldsConfig> CREATOR = new com.google.android.material.internal.e(10);
    public final AddressFormConfiguration b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchedLocationUiDataConfiguration f30246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AddressFormFocusField f30248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30249g;

    public OFOAddressFormFieldsConfig(AddressFormConfiguration addressFormConfiguration, String str, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, boolean z, AddressFormFocusField addressFormFocusField) {
        addressFormConfiguration.getClass();
        str.getClass();
        this.b = addressFormConfiguration;
        this.f30245c = str;
        this.f30246d = searchedLocationUiDataConfiguration;
        this.f30247e = z;
        this.f30248f = addressFormFocusField;
        this.f30249g = true;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressFormConfiguration getB() {
        return this.b;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: b */
    public final String getF30221f() {
        return null;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF30249g() {
        return this.f30249g;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: e, reason: from getter */
    public final AddressFormFocusField getF30248f() {
        return this.f30248f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OFOAddressFormFieldsConfig)) {
            return false;
        }
        OFOAddressFormFieldsConfig oFOAddressFormFieldsConfig = (OFOAddressFormFieldsConfig) obj;
        return Intrinsics.e(this.b, oFOAddressFormFieldsConfig.b) && Intrinsics.e(this.f30245c, oFOAddressFormFieldsConfig.f30245c) && Intrinsics.e(this.f30246d, oFOAddressFormFieldsConfig.f30246d) && this.f30247e == oFOAddressFormFieldsConfig.f30247e && this.f30248f == oFOAddressFormFieldsConfig.f30248f;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchedLocationUiDataConfiguration getF30246d() {
        return this.f30246d;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getF30247e() {
        return this.f30247e;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: h */
    public final boolean getF30239d() {
        return false;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.b.hashCode() * 31, 31, this.f30245c);
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.f30246d;
        int iC = defpackage.w.c((iB + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31, 31, this.f30247e);
        AddressFormFocusField addressFormFocusField = this.f30248f;
        return iC + (addressFormFocusField != null ? addressFormFocusField.hashCode() : 0);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF30245c() {
        return this.f30245c;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: j */
    public final boolean getF30243d() {
        return false;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: l */
    public final boolean getF30238c() {
        return false;
    }

    public final String toString() {
        return "OFOAddressFormFieldsConfig(formConfiguration=" + this.b + ", source=" + this.f30245c + ", searchedLocationUiDataConfiguration=" + this.f30246d + ", showChangeButton=" + this.f30247e + ", initialFocusField=" + this.f30248f + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.b, i2);
        parcel.writeString(this.f30245c);
        parcel.writeParcelable(this.f30246d, i2);
        parcel.writeInt(this.f30247e ? 1 : 0);
        AddressFormFocusField addressFormFocusField = this.f30248f;
        if (addressFormFocusField == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(addressFormFocusField.name());
        }
    }
}
