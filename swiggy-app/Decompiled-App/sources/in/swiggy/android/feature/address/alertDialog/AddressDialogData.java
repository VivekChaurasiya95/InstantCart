package in.swiggy.android.feature.address.alertDialog;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.e;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/feature/address/alertDialog/AddressDialogData;", "Landroid/os/Parcelable;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddressDialogData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AddressDialogData> CREATOR = new e(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47623a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47625d;

    public AddressDialogData(String str, String str2, String str3, String str4) {
        str.getClass();
        str4.getClass();
        this.f47623a = str;
        this.b = str2;
        this.f47624c = str3;
        this.f47625d = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressDialogData)) {
            return false;
        }
        AddressDialogData addressDialogData = (AddressDialogData) obj;
        return Intrinsics.e(this.f47623a, addressDialogData.f47623a) && Intrinsics.e(this.b, addressDialogData.b) && Intrinsics.e(this.f47624c, addressDialogData.f47624c) && Intrinsics.e(this.f47625d, addressDialogData.f47625d);
    }

    public final int hashCode() {
        int iHashCode = this.f47623a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f47624c;
        return this.f47625d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return l.w(w.w("AddressDialogData(title=", this.f47623a, ", message=", this.b, ", ctaPositive="), this.f47624c, ", ctaNegative=", this.f47625d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f47623a);
        parcel.writeString(this.b);
        parcel.writeString(this.f47624c);
        parcel.writeString(this.f47625d);
    }
}
