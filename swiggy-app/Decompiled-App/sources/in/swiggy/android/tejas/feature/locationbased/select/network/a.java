package in.swiggy.android.tejas.feature.locationbased.select.network;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR6\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/locationbased/select/network/a;", "", "", "header", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "setHeader", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/locationbased/select/network/c;", "Lkotlin/collections/ArrayList;", "descriptions", "Ljava/util/ArrayList;", "getDescriptions", "()Ljava/util/ArrayList;", "setDescriptions", "(Ljava/util/ArrayList;)V", "waterMarkUrl", "getWaterMarkUrl", "setWaterMarkUrl", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("header")
    private String header = null;

    @SerializedName("descriptions")
    private ArrayList<c> descriptions = null;

    @SerializedName("waterMarkUrl")
    private String waterMarkUrl = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.header, aVar.header) && Intrinsics.e(this.descriptions, aVar.descriptions) && Intrinsics.e(this.waterMarkUrl, aVar.waterMarkUrl);
    }

    public final int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<c> arrayList = this.descriptions;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.waterMarkUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.header;
        ArrayList<c> arrayList = this.descriptions;
        String str2 = this.waterMarkUrl;
        StringBuilder sb = new StringBuilder("CollectionFeature(header=");
        sb.append(str);
        sb.append(", descriptions=");
        sb.append(arrayList);
        sb.append(", waterMarkUrl=");
        return l.v(sb, str2, ")");
    }
}
