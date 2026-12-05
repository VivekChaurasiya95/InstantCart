package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/MobileNumberInput;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MobileNumberInput implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MobileNumberInput> CREATOR = new a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34551a;
    public final String b;

    public MobileNumberInput(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f34551a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobileNumberInput)) {
            return false;
        }
        MobileNumberInput mobileNumberInput = (MobileNumberInput) obj;
        return Intrinsics.e(this.f34551a, mobileNumberInput.f34551a) && Intrinsics.e(this.b, mobileNumberInput.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34551a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("MobileNumberInput(label=", this.f34551a, ", placeholder=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34551a);
        parcel.writeString(this.b);
    }
}
