package in.swiggy.android.tejas.feature.matchhours;

import com.google.gson.annotations.SerializedName;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/matchhours/a;", "", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "businessLine", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getBusinessLine", "()Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("business_line")
    private final BusinessLine businessLine;

    @SerializedName("name")
    @NotNull
    private final String name;

    public a(String str, BusinessLine businessLine) {
        str.getClass();
        this.name = str;
        this.businessLine = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.name, aVar.name) && Intrinsics.e(this.businessLine, aVar.businessLine);
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        BusinessLine businessLine = this.businessLine;
        return iHashCode + (businessLine == null ? 0 : businessLine.hashCode());
    }

    public final String toString() {
        return "Event(name=" + this.name + ", businessLine=" + this.businessLine + ")";
    }
}
