package in.swiggy.android.tejas.oldapi.models.listing.cards;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/listing/cards/MenuStoryElementImageCard;", "Lin/swiggy/android/tejas/commons/feature/listing/base/BaseCard;", "Lin/swiggy/android/tejas/oldapi/models/listing/cards/b;", "data", "Lin/swiggy/android/tejas/oldapi/models/listing/cards/b;", "getData", "()Lin/swiggy/android/tejas/oldapi/models/listing/cards/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuStoryElementImageCard extends BaseCard {

    @SerializedName("data")
    @NotNull
    private final b data;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MenuStoryElementImageCard) && Intrinsics.e(this.data, ((MenuStoryElementImageCard) obj).data);
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.base.BaseCard
    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
