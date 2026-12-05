package in.swiggy.android.tejas;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends f {

    @NotNull
    private final in.swiggy.android.tejas.commons.error.s error;
    private final String errorMessage;
    private final Integer httpStatusCode;
    private final Boolean isCached;
    private final Object response;

    public /* synthetic */ g(in.swiggy.android.tejas.commons.error.s sVar, Integer num, String str, int i2) {
        this(sVar, null, null, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : str);
    }

    public final in.swiggy.android.tejas.commons.error.s a() {
        return this.error;
    }

    public final String b() {
        return this.errorMessage;
    }

    public final Integer c() {
        return this.httpStatusCode;
    }

    public final Object d() {
        return this.response;
    }

    public final Boolean e() {
        return this.isCached;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.error, gVar.error) && Intrinsics.e(this.isCached, gVar.isCached) && Intrinsics.e(this.response, gVar.response) && Intrinsics.e(this.httpStatusCode, gVar.httpStatusCode) && Intrinsics.e(this.errorMessage, gVar.errorMessage);
    }

    public final int hashCode() {
        int iHashCode = this.error.hashCode() * 31;
        Boolean bool = this.isCached;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Object obj = this.response;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num = this.httpStatusCode;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.errorMessage;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @Override // in.swiggy.android.tejas.f
    public final String toString() {
        in.swiggy.android.tejas.commons.error.s sVar = this.error;
        Boolean bool = this.isCached;
        Object obj = this.response;
        Integer num = this.httpStatusCode;
        String str = this.errorMessage;
        StringBuilder sb = new StringBuilder("Failure(error=");
        sb.append(sVar);
        sb.append(", isCached=");
        sb.append(bool);
        sb.append(", response=");
        sb.append(obj);
        sb.append(", httpStatusCode=");
        sb.append(num);
        sb.append(", errorMessage=");
        return androidx.camera.camera2.internal.l.v(sb, str, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(in.swiggy.android.tejas.commons.error.s sVar, Boolean bool, Object obj, Integer num, String str) {
        super(0);
        sVar.getClass();
        this.error = sVar;
        this.isCached = bool;
        this.response = obj;
        this.httpStatusCode = num;
        this.errorMessage = str;
    }
}
