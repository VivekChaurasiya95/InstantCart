package in.swiggy.android.tejas.commons.oldapi.models.offers.restaurantOffers;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.l;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/offers/restaurantOffers/a;", "", "", "cacheExpiryTime", "I", "getCacheExpiryTime", "()I", "setCacheExpiryTime", "(I)V", "pages", "getPages", "setPages", "pageIndex", "getPageIndex", "setPageIndex", "scrubber", "getScrubber", "setScrubber", "totalSize", "getTotalSize", "setTotalSize", "currentOffset", "getCurrentOffset", "setCurrentOffset", "", "Lin/swiggy/android/tejas/commons/oldapi/models/listing/cards/a;", "cards", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "setCards", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/l;", "mRestauranListingConfiguration", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/l;", "getMRestauranListingConfiguration", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/l;", "setMRestauranListingConfiguration", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/l;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @SerializedName("cacheExpiryTime")
    private int cacheExpiryTime;

    @SerializedName("cards")
    private List<? extends in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a> cards;

    @SerializedName("currentOffset")
    private int currentOffset;

    @SerializedName("configs")
    private l mRestauranListingConfiguration;

    @SerializedName("pageIndex")
    private int pageIndex;

    @SerializedName("pages")
    private int pages;

    @SerializedName("scrubber")
    private int scrubber;

    @SerializedName("totalSize")
    private int totalSize;
}
