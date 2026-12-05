package in.swiggy.android.tejas.network.utils;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String endpoint;
    private final String request;
    private final String response;
    private final String time;

    public b(String str, String str2, String str3, String str4) {
        str.getClass();
        this.endpoint = str;
        this.request = str2;
        this.response = str3;
        this.time = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.endpoint, bVar.endpoint) && Intrinsics.e(this.request, bVar.request) && Intrinsics.e(this.response, bVar.response) && Intrinsics.e(this.time, bVar.time);
    }

    public final int hashCode() {
        int iHashCode = this.endpoint.hashCode() * 31;
        String str = this.request;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.response;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.time;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.endpoint;
        String str2 = this.request;
        return androidx.camera.camera2.internal.l.w(w.w("ErrorData(endpoint=", str, ", request=", str2, ", response="), this.response, ", time=", this.time, ")");
    }
}
