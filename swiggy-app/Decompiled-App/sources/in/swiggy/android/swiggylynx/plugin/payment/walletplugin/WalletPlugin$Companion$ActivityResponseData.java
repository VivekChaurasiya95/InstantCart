package in.swiggy.android.swiggylynx.plugin.payment.walletplugin;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/walletplugin/WalletPlugin$Companion$ActivityResponseData", "Landroid/os/Parcelable;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class WalletPlugin$Companion$ActivityResponseData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<WalletPlugin$Companion$ActivityResponseData> CREATOR = new com.google.android.material.internal.f(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65661a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65664e;

    public /* synthetic */ WalletPlugin$Companion$ActivityResponseData(String str, String str2, String str3, String str4, int i2) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 16) == 0, (i2 & 8) != 0 ? null : str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WalletPlugin$Companion$ActivityResponseData)) {
            return false;
        }
        WalletPlugin$Companion$ActivityResponseData walletPlugin$Companion$ActivityResponseData = (WalletPlugin$Companion$ActivityResponseData) obj;
        return Intrinsics.e(this.f65661a, walletPlugin$Companion$ActivityResponseData.f65661a) && Intrinsics.e(this.b, walletPlugin$Companion$ActivityResponseData.b) && Intrinsics.e(this.f65662c, walletPlugin$Companion$ActivityResponseData.f65662c) && Intrinsics.e(this.f65663d, walletPlugin$Companion$ActivityResponseData.f65663d) && this.f65664e == walletPlugin$Companion$ActivityResponseData.f65664e;
    }

    public final int hashCode() {
        int iB = w.b(this.f65661a.hashCode() * 31, 31, this.b);
        String str = this.f65662c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65663d;
        return Boolean.hashCode(this.f65664e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ActivityResponseData(process=", this.f65661a, ", internalPaymentCode=", this.b, ", mobileNumber=");
        androidx.compose.ui.unit.a.z(sbW, this.f65662c, ", corporateEmail=", this.f65663d, ", isCorporateWallet=");
        return w.q(sbW, this.f65664e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f65661a);
        parcel.writeString(this.b);
        parcel.writeString(this.f65662c);
        parcel.writeString(this.f65663d);
        parcel.writeInt(this.f65664e ? 1 : 0);
    }

    public WalletPlugin$Companion$ActivityResponseData(String str, String str2, String str3, boolean z, String str4) {
        str.getClass();
        str2.getClass();
        this.f65661a = str;
        this.b = str2;
        this.f65662c = str3;
        this.f65663d = str4;
        this.f65664e = z;
    }
}
