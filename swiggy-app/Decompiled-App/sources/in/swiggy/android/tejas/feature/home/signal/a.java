package in.swiggy.android.tejas.feature.home.signal;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/home/signal/a;", "", "", "profileAttribute", "Ljava/lang/String;", "getProfileAttribute", "()Ljava/lang/String;", "", "attributeValues", "Ljava/util/List;", "getAttributeValues", "()Ljava/util/List;", "operation", "getOperation", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("attributeValues")
    @NotNull
    private final List<String> attributeValues;

    @SerializedName("operation")
    @NotNull
    private final String operation;

    @SerializedName("profileAttribute")
    @NotNull
    private final String profileAttribute;

    public a(String str, List list, String str2) {
        list.getClass();
        this.profileAttribute = str;
        this.attributeValues = list;
        this.operation = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.profileAttribute, aVar.profileAttribute) && Intrinsics.e(this.attributeValues, aVar.attributeValues) && Intrinsics.e(this.operation, aVar.operation);
    }

    public final int hashCode() {
        return this.operation.hashCode() + l.d(this.profileAttribute.hashCode() * 31, 31, this.attributeValues);
    }

    public final String toString() {
        String str = this.profileAttribute;
        List<String> list = this.attributeValues;
        return l.v(a1.q("ProfileAttributes(profileAttribute=", str, ", attributeValues=", list, ", operation="), this.operation, ")");
    }
}
