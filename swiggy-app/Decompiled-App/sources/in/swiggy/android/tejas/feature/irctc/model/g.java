package in.swiggy.android.tejas.feature.irctc.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/irctc/model/g;", "", "Lin/swiggy/android/tejas/feature/irctc/model/f;", "irctcMetaInfoHeader", "Lin/swiggy/android/tejas/feature/irctc/model/f;", "b", "()Lin/swiggy/android/tejas/feature/irctc/model/f;", "", "Lin/swiggy/android/tejas/feature/irctc/model/e;", "irctcMetaInfoDataList", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("irctc_order_details")
    private final List<e> irctcMetaInfoDataList;

    @SerializedName("metainfo_header")
    private final f irctcMetaInfoHeader;

    public g(f fVar, ArrayList arrayList) {
        this.irctcMetaInfoHeader = fVar;
        this.irctcMetaInfoDataList = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getIrctcMetaInfoDataList() {
        return this.irctcMetaInfoDataList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final f getIrctcMetaInfoHeader() {
        return this.irctcMetaInfoHeader;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.irctcMetaInfoHeader, gVar.irctcMetaInfoHeader) && Intrinsics.e(this.irctcMetaInfoDataList, gVar.irctcMetaInfoDataList);
    }

    public final int hashCode() {
        f fVar = this.irctcMetaInfoHeader;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        List<e> list = this.irctcMetaInfoDataList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "IrctcOrderMetaData(irctcMetaInfoHeader=" + this.irctcMetaInfoHeader + ", irctcMetaInfoDataList=" + this.irctcMetaInfoDataList + ")";
    }

    public g() {
        this(null, null);
    }
}
