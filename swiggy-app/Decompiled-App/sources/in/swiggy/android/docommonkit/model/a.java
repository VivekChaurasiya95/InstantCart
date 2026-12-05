package in.swiggy.android.docommonkit.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/docommonkit/model/a;", "", "", "a", "Ljava/lang/String;", "getAttributeName", "()Ljava/lang/String;", "attributeName", "", "b", "Ljava/util/List;", "getAttributeValues", "()Ljava/util/List;", "attributeValues", "mndutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("attributeName")
    private final String attributeName = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("attributeValues")
    private final List<String> attributeValues = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.attributeName, aVar.attributeName) && Intrinsics.e(this.attributeValues, aVar.attributeValues);
    }

    public final int hashCode() {
        String str = this.attributeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.attributeValues;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return androidx.activity.a.j("ProfileAttributeDetail(attributeName=", this.attributeName, ", attributeValues=", this.attributeValues, ")");
    }
}
