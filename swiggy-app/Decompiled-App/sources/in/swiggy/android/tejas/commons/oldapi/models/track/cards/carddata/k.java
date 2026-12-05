package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/k;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/j;", "card", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/j;", "getCard", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/j;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("card")
    private final j card = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.card, ((k) obj).card);
    }

    public final int hashCode() {
        j jVar = this.card;
        if (jVar == null) {
            return 0;
        }
        return jVar.hashCode();
    }

    public final String toString() {
        return "TrackFYIBannerCardDataItem(card=" + this.card + ")";
    }
}
