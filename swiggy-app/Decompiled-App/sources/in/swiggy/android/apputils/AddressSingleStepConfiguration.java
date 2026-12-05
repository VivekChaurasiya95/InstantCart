package in.swiggy.android.apputils;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/apputils/AddressSingleStepConfiguration;", "Lin/swiggy/android/apputils/ScreenConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddressSingleStepConfiguration extends ScreenConfiguration {

    @NotNull
    public static final Parcelable.Creator<AddressSingleStepConfiguration> CREATOR = new com.google.android.material.internal.f(7);
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SearchedLocationUiDataConfiguration f30212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f30214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f30215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f30216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f30217l;

    public AddressSingleStepConfiguration(boolean z, boolean z2, boolean z3, String str, String str2, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, boolean z4, String str3, String str4) {
        str.getClass();
        this.b = z;
        this.f30208c = z2;
        this.f30209d = z3;
        this.f30210e = str;
        this.f30211f = str2;
        this.f30212g = searchedLocationUiDataConfiguration;
        this.f30213h = z4;
        this.f30214i = str3;
        this.f30215j = str4;
        this.f30216k = true;
        this.f30217l = true;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF30211f() {
        return this.f30211f;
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
        if (!(obj instanceof AddressSingleStepConfiguration)) {
            return false;
        }
        AddressSingleStepConfiguration addressSingleStepConfiguration = (AddressSingleStepConfiguration) obj;
        return this.b == addressSingleStepConfiguration.b && this.f30208c == addressSingleStepConfiguration.f30208c && this.f30209d == addressSingleStepConfiguration.f30209d && Intrinsics.e(this.f30210e, addressSingleStepConfiguration.f30210e) && Intrinsics.e(this.f30211f, addressSingleStepConfiguration.f30211f) && Intrinsics.e(this.f30212g, addressSingleStepConfiguration.f30212g) && this.f30213h == addressSingleStepConfiguration.f30213h && Intrinsics.e(this.f30214i, addressSingleStepConfiguration.f30214i) && Intrinsics.e(this.f30215j, addressSingleStepConfiguration.f30215j);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchedLocationUiDataConfiguration getF30212g() {
        return this.f30212g;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getF30217l() {
        return this.f30217l;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getF30216k() {
        return this.f30216k;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.b) * 31, 31, this.f30208c), 31, this.f30209d), 31, this.f30210e);
        String str = this.f30211f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.f30212g;
        int iC = defpackage.w.c((iHashCode + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31, 31, this.f30213h);
        String str2 = this.f30214i;
        int iHashCode2 = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f30215j;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF30210e() {
        return this.f30210e;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getF30208c() {
        return this.f30208c;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: l */
    public final boolean getF30253f() {
        return false;
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("AddressSingleStepConfiguration(fireGpsRequest=", ", isEditAddress=", ", checkServiceability=", this.b, this.f30208c);
        androidx.compose.ui.unit.a.B(sbQ, this.f30209d, ", source=", this.f30210e, ", googlePlaceId=");
        sbQ.append(this.f30211f);
        sbQ.append(", searchedLocationUiDataConfiguration=");
        sbQ.append(this.f30212g);
        sbQ.append(", isFromDash=");
        androidx.compose.ui.unit.a.B(sbQ, this.f30213h, ", dashStoreId=", this.f30214i, ", searchedString=");
        return androidx.camera.camera2.internal.l.v(sbQ, this.f30215j, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.f30208c ? 1 : 0);
        parcel.writeInt(this.f30209d ? 1 : 0);
        parcel.writeString(this.f30210e);
        parcel.writeString(this.f30211f);
        parcel.writeParcelable(this.f30212g, i2);
        parcel.writeInt(this.f30213h ? 1 : 0);
        parcel.writeString(this.f30214i);
        parcel.writeString(this.f30215j);
    }
}
