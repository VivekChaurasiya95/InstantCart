package in.swiggy.android.tejas.im.retryfeedback.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String endColorHexcode;
    private final String midColorHexcode;
    private final String startColorHexcode;

    public a(String str, String str2, String str3) {
        this.startColorHexcode = str;
        this.midColorHexcode = str2;
        this.endColorHexcode = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.startColorHexcode, aVar.startColorHexcode) && Intrinsics.e(this.midColorHexcode, aVar.midColorHexcode) && Intrinsics.e(this.endColorHexcode, aVar.endColorHexcode);
    }

    public final int hashCode() {
        String str = this.startColorHexcode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.midColorHexcode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endColorHexcode;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.startColorHexcode;
        String str2 = this.midColorHexcode;
        return l.v(w.w("FilterTextGradient(startColorHexcode=", str, ", midColorHexcode=", str2, ", endColorHexcode="), this.endColorHexcode, ")");
    }
}
