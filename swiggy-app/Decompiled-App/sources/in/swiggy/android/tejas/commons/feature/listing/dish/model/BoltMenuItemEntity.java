package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/BoltMenuItemEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "data", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "deeplink", "", "getDeeplink", "()Ljava/lang/String;", "setDeeplink", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class BoltMenuItemEntity extends ListingCardEntity<ListingMenuItem> {
    private final CTA cta;

    @NotNull
    private final ListingMenuItem data;
    private String deeplink;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoltMenuItemEntity(@NotNull ListingMenuItem listingMenuItem, AnalyticsData analyticsData, CTA cta) {
        super(analyticsData, null, false, null, 14, null);
        listingMenuItem.getClass();
        this.data = listingMenuItem;
        this.cta = cta;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public ListingMenuItem getData() {
        return this.data;
    }

    public /* synthetic */ BoltMenuItemEntity(ListingMenuItem listingMenuItem, AnalyticsData analyticsData, CTA cta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(listingMenuItem, (i2 & 2) != 0 ? null : analyticsData, cta);
    }
}
