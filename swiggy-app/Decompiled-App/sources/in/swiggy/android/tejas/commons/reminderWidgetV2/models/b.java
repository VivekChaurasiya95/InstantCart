package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String bookingId;
    private final String bookingType;

    public b(String str, String str2) {
        this.bookingId = str;
        this.bookingType = str2;
    }

    public final String a() {
        return this.bookingId;
    }

    public final String b() {
        return this.bookingType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.bookingId, bVar.bookingId) && Intrinsics.e(this.bookingType, bVar.bookingType);
    }

    public final int hashCode() {
        String str = this.bookingId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bookingType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("BookingDetailsData(bookingId=", this.bookingId, ", bookingType=", this.bookingType, ")");
    }
}
