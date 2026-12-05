package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.localsearch.searchable.h;
import in.swiggy.localsearch.text.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u00012\u00020\u0002BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010(R$\u0010)\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemEntity;", "Lin/swiggy/localsearch/searchable/h;", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "data", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "restaurantAnalyticsData", "", "showRestaurantInfo", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "", "widgetId", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ApplicableFacetsEntity;", "applicableFacets", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;ZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ApplicableFacetsEntity;)V", "getItemId", "()Ljava/lang/String;", "", "Lin/swiggy/localsearch/text/c;", "getProperties", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getRestaurantAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "setRestaurantAnalyticsData", "(Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "Z", "getShowRestaurantInfo", "()Z", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ApplicableFacetsEntity;", "getApplicableFacets", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ApplicableFacetsEntity;", "isLastItem", "setLastItem", "(Z)V", "deeplink", "Ljava/lang/String;", "getDeeplink", "setDeeplink", "(Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuItemV2Entity extends MenuItemEntity implements h {
    private final ApplicableFacetsEntity applicableFacets;
    private final CTA cta;
    private String deeplink;
    private boolean isLastItem;
    private AnalyticsData restaurantAnalyticsData;
    private final boolean showRestaurantInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemV2Entity(@NotNull ListingMenuItem listingMenuItem, AnalyticsData analyticsData, boolean z, AnalyticsData analyticsData2, CTA cta, @NotNull String str, ApplicableFacetsEntity applicableFacetsEntity) {
        super(listingMenuItem, analyticsData2, str, false, null, null, 56, null);
        listingMenuItem.getClass();
        str.getClass();
        this.restaurantAnalyticsData = analyticsData;
        this.showRestaurantInfo = z;
        this.cta = cta;
        this.applicableFacets = applicableFacetsEntity;
    }

    public final ApplicableFacetsEntity getApplicableFacets() {
        return this.applicableFacets;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    @Override // in.swiggy.localsearch.searchable.h
    @NotNull
    public String getItemId() {
        String str = getData().getMenuItem().mId;
        str.getClass();
        return str;
    }

    @Override // in.swiggy.localsearch.searchable.h
    @NotNull
    public List<h> getNestedProperties() {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.localsearch.searchable.h
    @NotNull
    public List<c> getProperties() {
        List<c> properties = getData().getMenuItem().getProperties();
        properties.getClass();
        return properties;
    }

    public final AnalyticsData getRestaurantAnalyticsData() {
        return this.restaurantAnalyticsData;
    }

    public final boolean getShowRestaurantInfo() {
        return this.showRestaurantInfo;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public /* bridge */ float getWeight() {
        return 1.0f;
    }

    /* JADX INFO: renamed from: isLastItem, reason: from getter */
    public final boolean getIsLastItem() {
        return this.isLastItem;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setLastItem(boolean z) {
        this.isLastItem = z;
    }

    public final void setRestaurantAnalyticsData(AnalyticsData analyticsData) {
        this.restaurantAnalyticsData = analyticsData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity, in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public ListingMenuItem getData() {
        return super.getData();
    }

    public /* synthetic */ MenuItemV2Entity(ListingMenuItem listingMenuItem, AnalyticsData analyticsData, boolean z, AnalyticsData analyticsData2, CTA cta, String str, ApplicableFacetsEntity applicableFacetsEntity, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(listingMenuItem, (i2 & 2) != 0 ? null : analyticsData, z, analyticsData2, cta, (i2 & 32) != 0 ? "null" : str, (i2 & 64) != 0 ? null : applicableFacetsEntity);
    }
}
