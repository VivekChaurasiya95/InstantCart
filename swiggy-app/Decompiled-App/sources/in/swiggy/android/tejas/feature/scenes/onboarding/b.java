package in.swiggy.android.tejas.feature.scenes.onboarding;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/scenes/onboarding/b;", "", "", "attributeName", "Ljava/lang/String;", "getAttributeName", "()Ljava/lang/String;", "", "attributeValues", "Ljava/util/List;", "getAttributeValues", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("attribute_name")
    @NotNull
    private final String attributeName;

    @SerializedName("attribute_values")
    @NotNull
    private final List<String> attributeValues;

    public b(ArrayList arrayList) {
        arrayList.getClass();
        this.attributeName = "PROFILE_ATTRIBUTE_EVENT_INTEREST_TAGS";
        this.attributeValues = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.attributeName, bVar.attributeName) && Intrinsics.e(this.attributeValues, bVar.attributeValues);
    }

    public final int hashCode() {
        return this.attributeValues.hashCode() + (this.attributeName.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("ProfileAttributeDetails(attributeName=", this.attributeName, ", attributeValues=", this.attributeValues, ")");
    }
}
