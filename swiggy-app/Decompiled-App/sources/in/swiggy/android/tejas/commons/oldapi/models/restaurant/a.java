package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/a;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "", "imageMaxDuration", "Ljava/lang/Long;", "a", "()Ljava/lang/Long;", "lottieMaxDuration", "b", "", "", "info", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a extends GridWidgetItem {

    @SerializedName("image_max_duration")
    private final Long imageMaxDuration;

    @SerializedName("info")
    private final List<Object> info;

    @SerializedName("lottie_max_duration")
    private final Long lottieMaxDuration;

    public a(Long l2, Long l3, ArrayList arrayList) {
        this.imageMaxDuration = l2;
        this.lottieMaxDuration = l3;
        this.info = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getImageMaxDuration() {
        return this.imageMaxDuration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getLottieMaxDuration() {
        return this.lottieMaxDuration;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.imageMaxDuration, aVar.imageMaxDuration) && Intrinsics.e(this.lottieMaxDuration, aVar.lottieMaxDuration) && Intrinsics.e(this.info, aVar.info);
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        List<Object> list = this.info;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final int hashCode() {
        Long l2 = this.imageMaxDuration;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.lottieMaxDuration;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<Object> list = this.info;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        Long l2 = this.imageMaxDuration;
        Long l3 = this.lottieMaxDuration;
        List<Object> list = this.info;
        StringBuilder sb = new StringBuilder("BrandPagesSection(imageMaxDuration=");
        sb.append(l2);
        sb.append(", lottieMaxDuration=");
        sb.append(l3);
        sb.append(", info=");
        return a1.m(sb, list, ")");
    }
}
