package in.swiggy.android.tejas.feature.listing.pagination.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR0\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/pagination/model/a;", "", "", "nextOffset", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setNextOffset", "(Ljava/lang/String;)V", "", "extras", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "setExtras", "(Ljava/util/Map;)V", "nextEndPoint", "b", "setNextEndPoint", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("widgetOffset")
    private Map<String, String> extras;

    @SerializedName("nextEndPoint")
    private String nextEndPoint;

    @SerializedName("nextOffset")
    private String nextOffset;

    public /* synthetic */ a(int i2, String str, Map map) {
        this((i2 & 1) != 0 ? null : str, (String) null, (i2 & 2) != 0 ? null : map);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNextEndPoint() {
        return this.nextEndPoint;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNextOffset() {
        return this.nextOffset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.nextOffset, aVar.nextOffset) && Intrinsics.e(this.extras, aVar.extras) && Intrinsics.e(this.nextEndPoint, aVar.nextEndPoint);
    }

    public final int hashCode() {
        String str = this.nextOffset;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.extras;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.nextEndPoint;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.nextOffset;
        Map<String, String> map = this.extras;
        String str2 = this.nextEndPoint;
        StringBuilder sb = new StringBuilder("PageOffset(nextOffset=");
        sb.append(str);
        sb.append(", extras=");
        sb.append(map);
        sb.append(", nextEndPoint=");
        return l.v(sb, str2, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(7, (String) null, (Map) (0 == true ? 1 : 0));
    }

    public a(String str, String str2, Map map) {
        this.nextOffset = str;
        this.extras = map;
        this.nextEndPoint = str2;
    }
}
