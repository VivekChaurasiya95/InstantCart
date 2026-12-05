package in.swiggy.android.apputils;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/apputils/PickLocationConfiguration;", "Lin/swiggy/android/apputils/ScreenConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PickLocationConfiguration extends ScreenConfiguration {

    @NotNull
    public static final Parcelable.Creator<PickLocationConfiguration> CREATOR = new com.google.android.material.internal.f(10);
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchedLocationUiDataConfiguration f30251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30253f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30254g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30255h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f30256i = "home";

    public PickLocationConfiguration(boolean z, String str, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str2) {
        this.b = z;
        this.f30250c = str;
        this.f30251d = searchedLocationUiDataConfiguration;
        this.f30252e = str2;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF30250c() {
        return this.f30250c;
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
        if (!(obj instanceof PickLocationConfiguration)) {
            return false;
        }
        PickLocationConfiguration pickLocationConfiguration = (PickLocationConfiguration) obj;
        return this.b == pickLocationConfiguration.b && Intrinsics.e(this.f30250c, pickLocationConfiguration.f30250c) && Intrinsics.e(this.f30251d, pickLocationConfiguration.f30251d) && Intrinsics.e(this.f30252e, pickLocationConfiguration.f30252e);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchedLocationUiDataConfiguration getF30251d() {
        return this.f30251d;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getF30255h() {
        return this.f30255h;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getF30254g() {
        return this.f30254g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        String str = this.f30250c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.f30251d;
        int iHashCode3 = (iHashCode2 + (searchedLocationUiDataConfiguration == null ? 0 : searchedLocationUiDataConfiguration.hashCode())) * 31;
        String str2 = this.f30252e;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF30256i() {
        return this.f30256i;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: j */
    public final boolean getF30243d() {
        return false;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getF30253f() {
        return this.f30253f;
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("PickLocationConfiguration(fireGpsRequest=", ", googlePlaceId=", this.f30250c, this.b, ", searchedLocationUiDataConfiguration=");
        sbH.append(this.f30251d);
        sbH.append(", searchedString=");
        sbH.append(this.f30252e);
        sbH.append(")");
        return sbH.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeString(this.f30250c);
        parcel.writeParcelable(this.f30251d, i2);
        parcel.writeString(this.f30252e);
    }
}
