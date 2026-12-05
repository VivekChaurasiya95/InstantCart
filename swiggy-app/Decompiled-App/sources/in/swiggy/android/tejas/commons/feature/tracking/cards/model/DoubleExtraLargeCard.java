package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/DoubleExtraLargeCard;", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/ImageCard;", "subImages", "", "", "<init>", "(Ljava/util/List;)V", "getSubImages", "()Ljava/util/List;", "setSubImages", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DoubleExtraLargeCard extends ImageCard {

    @SerializedName("subImages")
    private List<String> subImages;

    public /* synthetic */ DoubleExtraLargeCard(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list);
    }

    public final List<String> getSubImages() {
        return this.subImages;
    }

    public final void setSubImages(List<String> list) {
        this.subImages = list;
    }

    public DoubleExtraLargeCard(List<String> list) {
        super(null, 1, null);
        this.subImages = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DoubleExtraLargeCard() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
