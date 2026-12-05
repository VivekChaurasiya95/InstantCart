package in.swiggy.android.tejas.feature.address.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String accountName;

    @NotNull
    private final String accountPhoneNumber;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.accountName = str;
        this.accountPhoneNumber = str2;
    }

    public final String a() {
        return this.accountName;
    }

    public final String b() {
        return this.accountPhoneNumber;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.accountName, bVar.accountName) && Intrinsics.e(this.accountPhoneNumber, bVar.accountPhoneNumber);
    }

    public final int hashCode() {
        return this.accountPhoneNumber.hashCode() + (this.accountName.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("AddressAccountDetails(accountName=", this.accountName, ", accountPhoneNumber=", this.accountPhoneNumber, ")");
    }
}
