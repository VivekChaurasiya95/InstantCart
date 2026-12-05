package in.swiggy.android.mndutils.locationhalfcard;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.android.material.internal.f;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/mndutils/locationhalfcard/LocationGPSFragmentDataHolder;", "Landroid/os/Parcelable;", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocationGPSFragmentDataHolder implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LocationGPSFragmentDataHolder> CREATOR = new f(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57176a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f57178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f57179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f57180f;

    public LocationGPSFragmentDataHolder(String str, String str2, int i2, String str3, String str4, boolean z) {
        a.D(str, str2, str3, str4);
        this.f57176a = str;
        this.b = str2;
        this.f57177c = i2;
        this.f57178d = str3;
        this.f57179e = str4;
        this.f57180f = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF57178d() {
        return this.f57178d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF57179e() {
        return this.f57179e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getF57180f() {
        return this.f57180f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationGPSFragmentDataHolder)) {
            return false;
        }
        LocationGPSFragmentDataHolder locationGPSFragmentDataHolder = (LocationGPSFragmentDataHolder) obj;
        return Intrinsics.e(this.f57176a, locationGPSFragmentDataHolder.f57176a) && Intrinsics.e(this.b, locationGPSFragmentDataHolder.b) && this.f57177c == locationGPSFragmentDataHolder.f57177c && Intrinsics.e(this.f57178d, locationGPSFragmentDataHolder.f57178d) && Intrinsics.e(this.f57179e, locationGPSFragmentDataHolder.f57179e) && this.f57180f == locationGPSFragmentDataHolder.f57180f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57180f) + w.b(w.b(l.b(this.f57177c, w.b(this.f57176a.hashCode() * 31, 31, this.b), 31), 31, this.f57178d), 31, this.f57179e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LocationGPSFragmentDataHolder(title=", this.f57176a, ", description=", this.b, ", drawableRes=");
        a.x(sbW, this.f57177c, ", primaryCtaText=", this.f57178d, ", secondaryCtaText=");
        return x0.n(sbW, this.f57179e, ", isCancellable=", this.f57180f, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f57176a);
        parcel.writeString(this.b);
        parcel.writeInt(this.f57177c);
        parcel.writeString(this.f57178d);
        parcel.writeString(this.f57179e);
        parcel.writeInt(this.f57180f ? 1 : 0);
    }
}
