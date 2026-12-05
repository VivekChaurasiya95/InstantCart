package in.swiggy.android.apputils;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/apputils/EditAddressFormFieldsConfig;", "Lin/swiggy/android/apputils/ScreenConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EditAddressFormFieldsConfig extends ScreenConfiguration {

    @NotNull
    public static final Parcelable.Creator<EditAddressFormFieldsConfig> CREATOR = new com.google.android.material.internal.f(9);
    public final AddressFormConfiguration b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30244e;

    public EditAddressFormFieldsConfig(AddressFormConfiguration addressFormConfiguration, String str) {
        addressFormConfiguration.getClass();
        str.getClass();
        this.b = addressFormConfiguration;
        this.f30242c = str;
        this.f30243d = true;
        this.f30244e = true;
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
    public final boolean getF30244e() {
        return this.f30244e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditAddressFormFieldsConfig)) {
            return false;
        }
        EditAddressFormFieldsConfig editAddressFormFieldsConfig = (EditAddressFormFieldsConfig) obj;
        return Intrinsics.e(this.b, editAddressFormFieldsConfig.b) && Intrinsics.e(this.f30242c, editAddressFormFieldsConfig.f30242c);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: f */
    public final SearchedLocationUiDataConfiguration getF30222g() {
        return null;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: g */
    public final boolean getF30228m() {
        return false;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: h */
    public final boolean getF30227l() {
        return false;
    }

    public final int hashCode() {
        return this.f30242c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF30242c() {
        return this.f30242c;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getF30243d() {
        return this.f30243d;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    public final boolean l() {
        return false;
    }

    public final String toString() {
        return "EditAddressFormFieldsConfig(formConfiguration=" + this.b + ", source=" + this.f30242c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.b, i2);
        parcel.writeString(this.f30242c);
    }
}
