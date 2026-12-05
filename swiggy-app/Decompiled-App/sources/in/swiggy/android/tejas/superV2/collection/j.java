package in.swiggy.android.tejas.superV2.collection;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/superV2/collection/j;", "", "", "selection", "Ljava/lang/String;", "getSelection", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/superV2/collection/a;", "facetData", "Ljava/util/List;", "getFacetData", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("facetData")
    @NotNull
    private final List<a> facetData;

    @SerializedName("selection")
    private final String selection;

    public j() {
        ArrayList arrayList = new ArrayList();
        this.selection = null;
        this.facetData = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.selection, jVar.selection) && Intrinsics.e(this.facetData, jVar.facetData);
    }

    public final int hashCode() {
        String str = this.selection;
        return this.facetData.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("TAB(selection=", this.selection, ", facetData=", this.facetData, ")");
    }
}
