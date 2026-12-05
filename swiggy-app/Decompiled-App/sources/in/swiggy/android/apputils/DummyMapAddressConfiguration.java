package in.swiggy.android.apputils;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/apputils/DummyMapAddressConfiguration;", "Lin/swiggy/android/apputils/ScreenConfiguration;", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DummyMapAddressConfiguration extends ScreenConfiguration {

    @NotNull
    public static final Parcelable.Creator<DummyMapAddressConfiguration> CREATOR = new com.google.android.material.internal.e(9);
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30238c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30239d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30240e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30241f = "home";

    public DummyMapAddressConfiguration(boolean z) {
        this.b = z;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: b */
    public final String getF30221f() {
        return null;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: c */
    public final boolean getF30244e() {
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
        return (obj instanceof DummyMapAddressConfiguration) && this.b == ((DummyMapAddressConfiguration) obj).b;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: f */
    public final SearchedLocationUiDataConfiguration getF30222g() {
        return null;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getF30240e() {
        return this.f30240e;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getF30239d() {
        return this.f30239d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF30241f() {
        return this.f30241f;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: j */
    public final boolean getF30243d() {
        return false;
    }

    @Override // in.swiggy.android.apputils.ScreenConfiguration
    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getF30238c() {
        return this.f30238c;
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("DummyMapAddressConfiguration(dsNudge=", ")", this.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
    }
}
