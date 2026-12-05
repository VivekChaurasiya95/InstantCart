package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/ValidationRule;", "Landroid/os/Parcelable;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ValidationRule implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ValidationRule> CREATOR = new wh(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34614a;
    public final String b;

    public ValidationRule(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f34614a = str;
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
        if (!(obj instanceof ValidationRule)) {
            return false;
        }
        ValidationRule validationRule = (ValidationRule) obj;
        return Intrinsics.e(this.f34614a, validationRule.f34614a) && Intrinsics.e(this.b, validationRule.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34614a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ValidationRule(pattern=", this.f34614a, ", errorMessage=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34614a);
        parcel.writeString(this.b);
    }
}
