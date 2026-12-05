package in.swiggy.android.tejas.feature.userConsent.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final d pageDetails;
    private final int statusCode;

    @NotNull
    private final String statusMessage;

    public a(int i2, String str, d dVar) {
        str.getClass();
        this.statusCode = i2;
        this.statusMessage = str;
        this.pageDetails = dVar;
    }

    public final d a() {
        return this.pageDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.statusCode == aVar.statusCode && Intrinsics.e(this.statusMessage, aVar.statusMessage) && Intrinsics.e(this.pageDetails, aVar.pageDetails);
    }

    public final int hashCode() {
        int iB = w.b(Integer.hashCode(this.statusCode) * 31, 31, this.statusMessage);
        d dVar = this.pageDetails;
        return iB + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        int i2 = this.statusCode;
        String str = this.statusMessage;
        d dVar = this.pageDetails;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "GetUserConsentDetails(statusCode=", ", statusMessage=", str, ", pageDetails=");
        sbN.append(dVar);
        sbN.append(")");
        return sbN.toString();
    }
}
