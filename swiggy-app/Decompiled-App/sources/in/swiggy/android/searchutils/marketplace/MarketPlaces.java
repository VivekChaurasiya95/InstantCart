package in.swiggy.android.searchutils.marketplace;

import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/searchutils/marketplace/MarketPlaces;", "", "marketplace", "Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "<init>", "(Ljava/lang/String;ILin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;)V", "getMarketplace", "()Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "FOOD", OrderInfo.JOB_TYPE_INSTAMART, "GENIE", VoucherItemKt.DINEOUT, "EVENTS", "GIFTING", "searchutils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum MarketPlaces {
    FOOD(new MarketPlace("SWIGGY", "FOOD")),
    INSTAMART(new MarketPlace("SWIGGY", OrderInfo.JOB_TYPE_INSTAMART)),
    GENIE(new MarketPlace("SWIGGY", "GENIE")),
    DINEOUT(new MarketPlace("SWIGGY", VoucherItemKt.DINEOUT)),
    EVENTS(new MarketPlace("SWIGGY", "EVENTS")),
    GIFTING(new MarketPlace("SWIGGY", "GIFTING"));

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final MarketPlace marketplace;

    MarketPlaces(MarketPlace marketPlace) {
        this.marketplace = marketPlace;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final MarketPlace getMarketplace() {
        return this.marketplace;
    }
}
