package in.swiggy.android.tejas.im.stackedDiscovery.data;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JX\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/im/stackedDiscovery/data/StackedDiscoveryItemEntity;", "", "", EntityTileTextContainer.TITLE, "itemId", "assetId", "Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", "collectionItems", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/instamart/grid/models/a;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", "component5", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component6", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/instamart/grid/models/a;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)Lin/swiggy/android/tejas/im/stackedDiscovery/data/StackedDiscoveryItemEntity;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getItemId", "getAssetId", "Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", "getCollectionItems", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAnalyticsData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class StackedDiscoveryItemEntity {
    private final AnalyticsData analyticsData;
    private final String assetId;
    private final in.swiggy.android.tejas.commons.instamart.grid.models.a collectionItems;
    private final CTA cta;
    private final String itemId;
    private final String title;

    public StackedDiscoveryItemEntity(String str, String str2, String str3, in.swiggy.android.tejas.commons.instamart.grid.models.a aVar, CTA cta, AnalyticsData analyticsData) {
        this.title = str;
        this.itemId = str2;
        this.assetId = str3;
        this.collectionItems = aVar;
        this.cta = cta;
        this.analyticsData = analyticsData;
    }

    public static /* synthetic */ StackedDiscoveryItemEntity copy$default(StackedDiscoveryItemEntity stackedDiscoveryItemEntity, String str, String str2, String str3, in.swiggy.android.tejas.commons.instamart.grid.models.a aVar, CTA cta, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stackedDiscoveryItemEntity.title;
        }
        if ((i2 & 2) != 0) {
            str2 = stackedDiscoveryItemEntity.itemId;
        }
        if ((i2 & 4) != 0) {
            str3 = stackedDiscoveryItemEntity.assetId;
        }
        if ((i2 & 8) != 0) {
            aVar = stackedDiscoveryItemEntity.collectionItems;
        }
        if ((i2 & 16) != 0) {
            cta = stackedDiscoveryItemEntity.cta;
        }
        if ((i2 & 32) != 0) {
            analyticsData = stackedDiscoveryItemEntity.analyticsData;
        }
        CTA cta2 = cta;
        AnalyticsData analyticsData2 = analyticsData;
        return stackedDiscoveryItemEntity.copy(str, str2, str3, aVar, cta2, analyticsData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final in.swiggy.android.tejas.commons.instamart.grid.models.a getCollectionItems() {
        return this.collectionItems;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final StackedDiscoveryItemEntity copy(String title, String itemId, String assetId, in.swiggy.android.tejas.commons.instamart.grid.models.a collectionItems, CTA cta, AnalyticsData analyticsData) {
        return new StackedDiscoveryItemEntity(title, itemId, assetId, collectionItems, cta, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StackedDiscoveryItemEntity)) {
            return false;
        }
        StackedDiscoveryItemEntity stackedDiscoveryItemEntity = (StackedDiscoveryItemEntity) other;
        return Intrinsics.e(this.title, stackedDiscoveryItemEntity.title) && Intrinsics.e(this.itemId, stackedDiscoveryItemEntity.itemId) && Intrinsics.e(this.assetId, stackedDiscoveryItemEntity.assetId) && Intrinsics.e(this.collectionItems, stackedDiscoveryItemEntity.collectionItems) && Intrinsics.e(this.cta, stackedDiscoveryItemEntity.cta) && Intrinsics.e(this.analyticsData, stackedDiscoveryItemEntity.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final in.swiggy.android.tejas.commons.instamart.grid.models.a getCollectionItems() {
        return this.collectionItems;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.assetId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = this.collectionItems;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode5 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.itemId;
        String str3 = this.assetId;
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = this.collectionItems;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sbW = w.w("StackedDiscoveryItemEntity(title=", str, ", itemId=", str2, ", assetId=");
        sbW.append(str3);
        sbW.append(", collectionItems=");
        sbW.append(aVar);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }
}
