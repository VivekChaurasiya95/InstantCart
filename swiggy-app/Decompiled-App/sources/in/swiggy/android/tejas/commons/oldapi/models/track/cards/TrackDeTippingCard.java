package in.swiggy.android.tejas.commons.oldapi.models.track.cards;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.listing.base.BaseCard;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.TrackDeTippingCardData;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/TrackDeTippingCard;", "Lin/swiggy/android/tejas/commons/feature/listing/base/BaseCard;", "<init>", "()V", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TrackDeTippingCardData;", "data", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TrackDeTippingCardData;", "getData", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/TrackDeTippingCardData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackDeTippingCard extends BaseCard {

    @SerializedName("data")
    private final TrackDeTippingCardData data;
}
