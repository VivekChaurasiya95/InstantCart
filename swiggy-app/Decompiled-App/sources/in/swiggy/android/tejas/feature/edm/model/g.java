package in.swiggy.android.tejas.feature.edm.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/g;", "", "", "Lin/swiggy/android/tejas/feature/edm/model/a;", "dispositions", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "type", "I", "b", "()I", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("dispositions")
    private final List<a> dispositions;

    @SerializedName("type")
    private final int type;

    public g(int i2, ArrayList arrayList) {
        this.dispositions = arrayList;
        this.type = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDispositions() {
        return this.dispositions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.dispositions, gVar.dispositions) && this.type == gVar.type;
    }

    public final int hashCode() {
        List<a> list = this.dispositions;
        return Integer.hashCode(this.type) + ((list == null ? 0 : list.hashCode()) * 31);
    }

    public final String toString() {
        return "RatingDisposition(dispositions=" + this.dispositions + ", type=" + this.type + ")";
    }
}
