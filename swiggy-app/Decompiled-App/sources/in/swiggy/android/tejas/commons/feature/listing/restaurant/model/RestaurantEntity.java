package in.swiggy.android.tejas.commons.feature.listing.restaurant.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010+\u001a\u0004\b\u000f\u0010,\"\u0004\b-\u0010.R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "data", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/CollectionMetadata;", "collectionMetadata", "", "widgetId", "", "trendingRank", "", "isImageLoaded", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/c;", "groupCartData", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "widgetTheme", "<init>", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/CollectionMetadata;Ljava/lang/String;Ljava/lang/Integer;ZLin/swiggy/android/tejas/commons/oldapi/models/restaurant/c;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "getData", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/CollectionMetadata;", "getCollectionMetadata", "()Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/CollectionMetadata;", "setCollectionMetadata", "(Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/CollectionMetadata;)V", "Ljava/lang/String;", "getWidgetId", "()Ljava/lang/String;", "setWidgetId", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getTrendingRank", "()Ljava/lang/Integer;", "setTrendingRank", "(Ljava/lang/Integer;)V", "Z", "()Z", "setImageLoaded", "(Z)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/c;", "getGroupCartData", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/c;", "setGroupCartData", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/c;)V", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "getWidgetTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "setWidgetTheme", "(Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class RestaurantEntity extends ListingCardEntity<Restaurant> {
    private CollectionMetadata collectionMetadata;
    private final CTA cta;

    @NotNull
    private final Restaurant data;
    private c groupCartData;
    private boolean isImageLoaded;
    private Integer trendingRank;

    @NotNull
    private String widgetId;
    private WidgetTheme widgetTheme;

    public /* synthetic */ RestaurantEntity(Restaurant restaurant, AnalyticsData analyticsData, CTA cta, CollectionMetadata collectionMetadata, String str, Integer num, boolean z, c cVar, WidgetTheme widgetTheme, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(restaurant, (i2 & 2) != 0 ? null : analyticsData, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : collectionMetadata, (i2 & 16) != 0 ? "null" : str, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? null : cVar, (i2 & 256) != 0 ? null : widgetTheme);
    }

    public final CollectionMetadata getCollectionMetadata() {
        return this.collectionMetadata;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final c getGroupCartData() {
        return this.groupCartData;
    }

    public final Integer getTrendingRank() {
        return this.trendingRank;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    /* JADX INFO: renamed from: isImageLoaded, reason: from getter */
    public final boolean getIsImageLoaded() {
        return this.isImageLoaded;
    }

    public final void setCollectionMetadata(CollectionMetadata collectionMetadata) {
        this.collectionMetadata = collectionMetadata;
    }

    public final void setGroupCartData(c cVar) {
        this.groupCartData = cVar;
    }

    public final void setImageLoaded(boolean z) {
        this.isImageLoaded = z;
    }

    public final void setTrendingRank(Integer num) {
        this.trendingRank = num;
    }

    public final void setWidgetId(@NotNull String str) {
        str.getClass();
        this.widgetId = str;
    }

    public final void setWidgetTheme(WidgetTheme widgetTheme) {
        this.widgetTheme = widgetTheme;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public Restaurant getData() {
        return this.data;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantEntity(@NotNull Restaurant restaurant, AnalyticsData analyticsData, CTA cta, CollectionMetadata collectionMetadata, @NotNull String str, Integer num, boolean z, c cVar, WidgetTheme widgetTheme) {
        super(analyticsData, null, false, null, 14, null);
        restaurant.getClass();
        str.getClass();
        this.data = restaurant;
        this.cta = cta;
        this.collectionMetadata = collectionMetadata;
        this.widgetId = str;
        this.trendingRank = num;
        this.isImageLoaded = z;
        this.groupCartData = cVar;
        this.widgetTheme = widgetTheme;
    }
}
