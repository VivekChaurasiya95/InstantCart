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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/apputils/AddressTwoStepScreen2Configuration;", "Lin/swiggy/android/apputils/ScreenConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddressTwoStepScreen2Configuration extends ScreenConfiguration {

    @NotNull
    public static final Parcelable.Creator<AddressTwoStepScreen2Configuration> CREATOR = new com.google.android.material.internal.f(8);
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SearchedLocationUiDataConfiguration f30231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AddressFormConfiguration f30235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f30236j;

    public AddressTwoStepScreen2Configuration(boolean z, String str, String str2, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str3, boolean z2, boolean z3, AddressFormConfiguration addressFormConfiguration) {
        str.getClass();
        addressFormConfiguration.getClass();
        this.b = z;
        this.f30229c = str;
        this.f30230d = str2;
        this.f30231e = searchedLocationUiDataConfiguration;
        this.f30232f = str3;
        this.f30233g = z2;
        this.f30234h = z3;
        this.f30235i = addressFormConfiguration;
        this.f30236j = true;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressFormConfiguration getF30235i() {
        return this.f30235i;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF30230d() {
        return this.f30230d;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF30236j() {
        return this.f30236j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressTwoStepScreen2Configuration)) {
            return false;
        }
        AddressTwoStepScreen2Configuration addressTwoStepScreen2Configuration = (AddressTwoStepScreen2Configuration) obj;
        return this.b == addressTwoStepScreen2Configuration.b && Intrinsics.e(this.f30229c, addressTwoStepScreen2Configuration.f30229c) && Intrinsics.e(this.f30230d, addressTwoStepScreen2Configuration.f30230d) && Intrinsics.e(this.f30231e, addressTwoStepScreen2Configuration.f30231e) && Intrinsics.e(this.f30232f, addressTwoStepScreen2Configuration.f30232f) && this.f30233g == addressTwoStepScreen2Configuration.f30233g && this.f30234h == addressTwoStepScreen2Configuration.f30234h && Intrinsics.e(this.f30235i, addressTwoStepScreen2Configuration.f30235i);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchedLocationUiDataConfiguration getF30231e() {
        return this.f30231e;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getF30233g() {
        return this.f30233g;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: h */
    public final boolean getF30254g() {
        return false;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(Boolean.hashCode(this.b) * 31, 31, this.f30229c);
        String str = this.f30230d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.f30231e;
        int iHashCode2 = (iHashCode + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31;
        String str2 = this.f30232f;
        return this.f30235i.hashCode() + defpackage.w.c(defpackage.w.c((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f30233g), 31, this.f30234h);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF30229c() {
        return this.f30229c;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: l */
    public final boolean getF30253f() {
        return false;
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("AddressTwoStepScreen2Configuration(isEditAddress=", ", source=", this.f30229c, this.b, ", googlePlaceId=");
        sbH.append(this.f30230d);
        sbH.append(", searchedLocationUiDataConfiguration=");
        sbH.append(this.f30231e);
        sbH.append(", searchedString=");
        androidx.compose.ui.unit.a.A(sbH, this.f30232f, ", showChangeButton=", this.f30233g, ", isFromDash=");
        sbH.append(this.f30234h);
        sbH.append(", formConfiguration=");
        sbH.append(this.f30235i);
        sbH.append(")");
        return sbH.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeString(this.f30229c);
        parcel.writeString(this.f30230d);
        parcel.writeParcelable(this.f30231e, i2);
        parcel.writeString(this.f30232f);
        parcel.writeInt(this.f30233g ? 1 : 0);
        parcel.writeInt(this.f30234h ? 1 : 0);
        parcel.writeParcelable(this.f30235i, i2);
    }
}
