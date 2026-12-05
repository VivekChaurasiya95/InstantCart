package in.swiggy.android.apputils;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/apputils/AddressTwoStepScreen1Configuration;", "Lin/swiggy/android/apputils/ScreenConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddressTwoStepScreen1Configuration extends ScreenConfiguration {

    @NotNull
    public static final Parcelable.Creator<AddressTwoStepScreen1Configuration> CREATOR = new com.google.android.material.internal.e(8);
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SearchedLocationUiDataConfiguration f30222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f30223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f30224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f30225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AddressFormConfiguration f30226k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f30227l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f30228m;

    public /* synthetic */ AddressTwoStepScreen1Configuration(boolean z, boolean z2, boolean z3, String str, String str2, AddressFormConfiguration addressFormConfiguration, int i2) {
        this(z, z2, z3, str, null, null, null, (i2 & 128) == 0, (i2 & 256) != 0 ? null : str2, (i2 & 512) != 0 ? new AddressFormConfiguration(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null) : addressFormConfiguration);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: a, reason: from getter */
    public final AddressFormConfiguration getB() {
        return this.f30226k;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF30211f() {
        return this.f30221f;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: c */
    public final boolean getF30249g() {
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressTwoStepScreen1Configuration)) {
            return false;
        }
        AddressTwoStepScreen1Configuration addressTwoStepScreen1Configuration = (AddressTwoStepScreen1Configuration) obj;
        return this.b == addressTwoStepScreen1Configuration.b && this.f30218c == addressTwoStepScreen1Configuration.f30218c && this.f30219d == addressTwoStepScreen1Configuration.f30219d && Intrinsics.e(this.f30220e, addressTwoStepScreen1Configuration.f30220e) && Intrinsics.e(this.f30221f, addressTwoStepScreen1Configuration.f30221f) && Intrinsics.e(this.f30222g, addressTwoStepScreen1Configuration.f30222g) && Intrinsics.e(this.f30223h, addressTwoStepScreen1Configuration.f30223h) && this.f30224i == addressTwoStepScreen1Configuration.f30224i && Intrinsics.e(this.f30225j, addressTwoStepScreen1Configuration.f30225j) && Intrinsics.e(this.f30226k, addressTwoStepScreen1Configuration.f30226k);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchedLocationUiDataConfiguration getF30212g() {
        return this.f30222g;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getF30217l() {
        return this.f30228m;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getF30216k() {
        return this.f30227l;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.b) * 31, 31, this.f30218c), 31, this.f30219d), 31, this.f30220e);
        String str = this.f30221f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.f30222g;
        int iHashCode2 = (iHashCode + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31;
        String str2 = this.f30223h;
        int iC = defpackage.w.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f30224i);
        String str3 = this.f30225j;
        return this.f30226k.hashCode() + ((iC + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF30210e() {
        return this.f30220e;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getF30208c() {
        return this.f30218c;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: l */
    public final boolean getF30253f() {
        return false;
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("AddressTwoStepScreen1Configuration(fireGpsRequest=", ", isEditAddress=", ", checkServiceability=", this.b, this.f30218c);
        androidx.compose.ui.unit.a.B(sbQ, this.f30219d, ", source=", this.f30220e, ", googlePlaceId=");
        sbQ.append(this.f30221f);
        sbQ.append(", searchedLocationUiDataConfiguration=");
        sbQ.append(this.f30222g);
        sbQ.append(", searchedString=");
        androidx.compose.ui.unit.a.A(sbQ, this.f30223h, ", isFromDash=", this.f30224i, ", dashStoreId=");
        sbQ.append(this.f30225j);
        sbQ.append(", formConfiguration=");
        sbQ.append(this.f30226k);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.f30218c ? 1 : 0);
        parcel.writeInt(this.f30219d ? 1 : 0);
        parcel.writeString(this.f30220e);
        parcel.writeString(this.f30221f);
        parcel.writeParcelable(this.f30222g, i2);
        parcel.writeString(this.f30223h);
        parcel.writeInt(this.f30224i ? 1 : 0);
        parcel.writeString(this.f30225j);
        parcel.writeParcelable(this.f30226k, i2);
    }

    public AddressTwoStepScreen1Configuration(boolean z, boolean z2, boolean z3, String str, String str2, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str3, boolean z4, String str4, AddressFormConfiguration addressFormConfiguration) {
        str.getClass();
        addressFormConfiguration.getClass();
        this.b = z;
        this.f30218c = z2;
        this.f30219d = z3;
        this.f30220e = str;
        this.f30221f = str2;
        this.f30222g = searchedLocationUiDataConfiguration;
        this.f30223h = str3;
        this.f30224i = z4;
        this.f30225j = str4;
        this.f30226k = addressFormConfiguration;
        this.f30227l = true;
        this.f30228m = true;
    }
}
