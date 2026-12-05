package in.swiggy.android.feature.egregiouscart;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/feature/egregiouscart/EgregiousCartFrequencyCapping;", "Landroid/os/Parcelable;", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EgregiousCartFrequencyCapping implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<EgregiousCartFrequencyCapping> CREATOR = new f(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48644a;
    public final long b;

    public EgregiousCartFrequencyCapping(String str, long j2) {
        str.getClass();
        this.f48644a = str;
        this.b = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EgregiousCartFrequencyCapping)) {
            return false;
        }
        EgregiousCartFrequencyCapping egregiousCartFrequencyCapping = (EgregiousCartFrequencyCapping) obj;
        return Intrinsics.e(this.f48644a, egregiousCartFrequencyCapping.f48644a) && this.b == egregiousCartFrequencyCapping.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f48644a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "EgregiousCartFrequencyCapping(restId=", this.f48644a, ", timestamp=");
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f48644a);
        parcel.writeLong(this.b);
    }
}
